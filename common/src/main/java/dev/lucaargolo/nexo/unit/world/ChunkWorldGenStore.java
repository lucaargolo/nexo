package dev.lucaargolo.nexo.unit.world;

import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.unit.world.structure.StructureUnit;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.shorts.Short2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.shorts.Short2ShortMap;
import it.unimi.dsi.fastutil.shorts.Short2ShortOpenHashMap;
import it.unimi.dsi.fastutil.shorts.ShortArrayList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderGetter;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

public final class ChunkWorldGenStore {

    private static final int MISSING = -1;
    private static final short SINGLE_MISSING = (short) 0xFFFE;
    private static final short MULTI_SENTINEL = (short) 0xFFFF;
    private static final int MAX_NARROW = 255;

    private final @NotNull List<@NotNull FeatureEntry> features = new ArrayList<>();
    private final @NotNull Map<@NotNull ResourceLocation, @NotNull Integer> decorationLookup = new HashMap<>();
    private final @NotNull Map<@NotNull ResourceLocation, @NotNull Integer> structureLookup = new HashMap<>();
    private final @NotNull List<@NotNull BlockState> states = new ArrayList<>();
    private final @NotNull IdentityHashMap<@NotNull BlockState, @NotNull Integer> stateLookup = new IdentityHashMap<>();
    private final @NotNull Int2ObjectOpenHashMap<Section> sections = new Int2ObjectOpenHashMap<>();
    private @NotNull List<@NotNull StructureEntry> structures = List.of();

    public ChunkWorldGenStore() {

    }

    public @NotNull List<@NotNull StructureEntry> structures() {
        return this.structures;
    }

    public boolean isEmpty() {
        return this.sections.isEmpty() && this.structures.isEmpty();
    }

    public boolean hasBlocks() {
        return !this.sections.isEmpty();
    }

    public int resolveDecoration(@NotNull ResourceLocation featureId, @NotNull DecorationBase.Stage stage) {
        Integer existing = this.decorationLookup.get(featureId);
        if (existing != null) {
            return existing;
        }
        int idx = this.features.size();
        this.features.add(new FeatureEntry(false, featureId, stage));
        this.decorationLookup.put(featureId, idx);
        return idx;
    }

    public int resolveStructure(@NotNull ResourceLocation structureId) {
        Integer existing = this.structureLookup.get(structureId);
        if (existing != null) {
            return existing;
        }
        int idx = this.features.size();
        this.features.add(new FeatureEntry(true, structureId, DecorationBase.Stage.SURFACE));
        this.structureLookup.put(structureId, idx);
        return idx;
    }

    public int resolveState(@NotNull BlockState state) {
        Integer existing = this.stateLookup.get(state);
        if (existing != null) {
            return existing;
        }
        int idx = this.states.size();
        this.states.add(state);
        this.stateLookup.put(state, idx);
        return idx;
    }

    public void recordEntry(int featureIdx, int prevStateIdx, int x, int y, int z) {
        int sectionY = y >> 4;
        Section section = this.sections.get(sectionY);
        if (section == null) {
            section = new Section();
            this.sections.put(sectionY, section);
        }
        section.push(packSectionLocal(x, y, z), featureIdx, prevStateIdx);
    }

    public boolean contains(int x, int y, int z) {
        Section section = this.sections.get(y >> 4);
        return section != null && section.contains(packSectionLocal(x, y, z));
    }

    public boolean contains(@NotNull BlockPos pos) {
        return contains(pos.getX(), pos.getY(), pos.getZ());
    }

    public int paletteIndex(int x, int y, int z) {
        Section section = this.sections.get(y >> 4);
        if (section == null) {
            return MISSING;
        }
        int featIdx = section.topFeature(packSectionLocal(x, y, z));
        if (featIdx < 0 || featIdx >= this.features.size()) {
            return MISSING;
        }
        return this.features.get(featIdx).structure() ? MISSING : featIdx;
    }

    public int paletteIndex(@NotNull BlockPos pos) {
        return paletteIndex(pos.getX(), pos.getY(), pos.getZ());
    }

    public @NotNull ResourceLocation featureId(int index) {
        return this.features.get(index).id();
    }

    public @NotNull DecorationBase.Stage stage(int index) {
        return this.features.get(index).stage();
    }

    public @Nullable BlockState previousBlockForDecoration(@NotNull ResourceLocation decorationId, int x, int y, int z) {
        Integer featIdx = this.decorationLookup.get(decorationId);
        if (featIdx == null) {
            return null;
        }
        Section section = this.sections.get(y >> 4);
        if (section == null) {
            return null;
        }
        int prevStateIdx = section.previousStateForFeature(packSectionLocal(x, y, z), featIdx);
        return prevStateIdx >= 0 && prevStateIdx < this.states.size() ? this.states.get(prevStateIdx) : null;
    }

    public void forEachStructurePreviousInBox(
            @NotNull ResourceLocation structureId,
            int chunkX,
            int chunkZ,
            int minX,
            int minY,
            int minZ,
            int maxX,
            int maxY,
            int maxZ,
            @NotNull StateBlockConsumer consumer
    ) {
        Integer featIdx = this.structureLookup.get(structureId);
        if (featIdx == null) {
            return;
        }
        int targetFeature = featIdx;
        int baseX = chunkX << 4;
        int baseZ = chunkZ << 4;
        int minSectionY = minY >> 4;
        int maxSectionY = maxY >> 4;
        for (Int2ObjectMap.Entry<Section> entry : this.sections.int2ObjectEntrySet()) {
            int sectionY = entry.getIntKey();
            if (sectionY < minSectionY || sectionY > maxSectionY) {
                continue;
            }
            int baseY = sectionY << 4;
            entry.getValue().forEachFeature(targetFeature, (local, prevStateIdx) -> {
                if (prevStateIdx >= 0 && prevStateIdx < this.states.size()) {
                    int x = baseX + unpackLocalX(local);
                    int y = baseY + unpackLocalY(local);
                    int z = baseZ + unpackLocalZ(local);
                    if (x >= minX && x <= maxX && y >= minY && y <= maxY && z >= minZ && z <= maxZ) {
                        consumer.accept(x, y, z, this.states.get(prevStateIdx));
                    }
                }
            });
        }
    }

    public @NotNull RestoreResult restoreDecoration(@NotNull ResourceLocation decorationId, int x, int y, int z) {
        Integer featIdx = this.decorationLookup.get(decorationId);
        if (featIdx == null) {
            return RestoreResult.NONE;
        }
        int sectionY = y >> 4;
        Section section = this.sections.get(sectionY);
        if (section == null) {
            return RestoreResult.NONE;
        }
        RestoreResult result = section.restoreFeature(packSectionLocal(x, y, z), featIdx, this.states);
        if (result.modified() && section.isEmpty()) {
            this.sections.remove(sectionY);
        }
        return result;
    }

    public boolean restoreStructureInBox(
            @NotNull ResourceLocation structureId,
            int chunkX,
            int chunkZ,
            int minX,
            int minY,
            int minZ,
            int maxX,
            int maxY,
            int maxZ,
            @NotNull StateBlockConsumer worldSetter
    ) {
        Integer featIdx = this.structureLookup.get(structureId);
        if (featIdx == null) {
            return false;
        }
        int targetFeature = featIdx;
        int baseX = chunkX << 4;
        int baseZ = chunkZ << 4;
        int minSectionY = minY >> 4;
        int maxSectionY = maxY >> 4;
        boolean anyModified = false;
        IntArrayList emptySections = null;

        for (Int2ObjectMap.Entry<Section> entry : this.sections.int2ObjectEntrySet()) {
            int sectionY = entry.getIntKey();
            if (sectionY < minSectionY || sectionY > maxSectionY) {
                continue;
            }
            int baseY = sectionY << 4;
            Section section = entry.getValue();
            ShortArrayList locals = section.collectLocalsForFeature(targetFeature);
            if (locals == null) {
                continue;
            }
            for (int i = 0; i < locals.size(); i++) {
                short local = locals.getShort(i);
                int x = baseX + unpackLocalX(local);
                int y = baseY + unpackLocalY(local);
                int z = baseZ + unpackLocalZ(local);
                if (x < minX || x > maxX || y < minY || y > maxY || z < minZ || z > maxZ) {
                    continue;
                }
                RestoreResult result = section.restoreFeature(local, targetFeature, this.states);
                if (result.modified()) {
                    anyModified = true;
                    if (result.worldState() != null) {
                        worldSetter.accept(x, y, z, result.worldState());
                    }
                }
            }
            if (section.isEmpty()) {
                if (emptySections == null) {
                    emptySections = new IntArrayList(4);
                }
                emptySections.add(sectionY);
            }
        }
        if (emptySections != null) {
            for (int i = 0; i < emptySections.size(); i++) {
                this.sections.remove(emptySections.getInt(i));
            }
        }
        return anyModified;
    }

    public void remove(int x, int y, int z) {
        int sectionY = y >> 4;
        Section section = this.sections.get(sectionY);
        if (section != null) {
            section.remove(packSectionLocal(x, y, z));
            if (section.isEmpty()) {
                this.sections.remove(sectionY);
            }
        }
    }

    public void remove(@NotNull BlockPos pos) {
        remove(pos.getX(), pos.getY(), pos.getZ());
    }

    public void forEachBlockInYRange(@NotNull BlockConsumer consumer, int chunkX, int chunkZ, int minY, int maxY) {
        int baseX = chunkX << 4;
        int baseZ = chunkZ << 4;
        int minSectionY = minY >> 4;
        int maxSectionY = maxY >> 4;
        for (Int2ObjectMap.Entry<Section> entry : this.sections.int2ObjectEntrySet()) {
            int sectionY = entry.getIntKey();
            if (sectionY < minSectionY || sectionY > maxSectionY) {
                continue;
            }
            int baseY = sectionY << 4;
            entry.getValue().forEachTop((local, featIdx) -> {
                if (featIdx >= 0 && featIdx < this.features.size()) {
                    FeatureEntry feat = this.features.get(featIdx);
                    if (!feat.structure()) {
                        int y = baseY + unpackLocalY(local);
                        if (y >= minY && y <= maxY) {
                            consumer.accept(baseX + unpackLocalX(local), y, baseZ + unpackLocalZ(local), feat.id(), feat.stage());
                        }
                    }
                }
            });
        }
    }

    public @NotNull CompoundTag toTag() {
        CompoundTag tag = new CompoundTag();
        ListTag paletteTag = new ListTag();
        byte[] kinds = new byte[this.features.size()];
        byte[] stageData = new byte[this.features.size()];
        for (int i = 0; i < this.features.size(); i++) {
            FeatureEntry feat = this.features.get(i);
            paletteTag.add(StringTag.valueOf(feat.id().toString()));
            kinds[i] = feat.structure() ? (byte) 1 : (byte) 0;
            stageData[i] = (byte) feat.stage().ordinal();
        }
        tag.put("palette", paletteTag);
        tag.putByteArray("kinds", kinds);
        tag.putByteArray("stages", stageData);

        ListTag statesTag = new ListTag();
        for (BlockState state : this.states) {
            statesTag.add(NbtUtils.writeBlockState(state));
        }
        tag.put("states", statesTag);

        ByteBuffer sectionBuf = ByteBuffer.allocate(sectionsByteSize());
        writeSections(sectionBuf);
        tag.putByteArray("sections", sectionBuf.array());
        return tag;
    }

    public int byteSize(@NotNull List<@NotNull StructureEntry> syncedStructures) {
        int size = 4;
        if (!this.sections.isEmpty()) {
            for (FeatureEntry feat : this.features) {
                size += 1 + 4 + utf8ByteLength(feat.id().toString()) + (feat.structure() ? 0 : 1);
            }
            size += 4 + this.states.size() * 4;
            size += sectionsByteSize();
        }
        size += 4;
        for (StructureEntry entry : syncedStructures) {
            size += 4 + utf8ByteLength(entry.id().toString()) + 4 + entry.pieces().size() * 24;
        }
        return size;
    }

    public void writeBytes(@NotNull ByteBuffer out, @NotNull List<@NotNull StructureEntry> syncedStructures) {
        if (this.sections.isEmpty()) {
            out.putInt(0);
        } else {
            out.putInt(this.features.size());
            for (FeatureEntry feat : this.features) {
                out.put(feat.structure() ? (byte) 1 : (byte) 0);
                byte[] utf = feat.id().toString().getBytes(StandardCharsets.UTF_8);
                out.putInt(utf.length);
                out.put(utf);
                if (!feat.structure()) {
                    out.put((byte) feat.stage().ordinal());
                }
            }
            out.putInt(this.states.size());
            for (BlockState state : this.states) {
                out.putInt(Block.getId(state));
            }
            writeSections(out);
        }
        out.putInt(syncedStructures.size());
        for (StructureEntry entry : syncedStructures) {
            byte[] utf = entry.id().toString().getBytes(StandardCharsets.UTF_8);
            out.putInt(utf.length);
            out.put(utf);
            out.putInt(entry.pieces().size());
            for (StructureUnit.Piece piece : entry.pieces()) {
                out.putInt(piece.min().x);
                out.putInt(piece.min().y);
                out.putInt(piece.min().z);
                out.putInt(piece.max().x);
                out.putInt(piece.max().y);
                out.putInt(piece.max().z);
            }
        }
    }

    private int sectionsByteSize() {
        int size = 4;
        for (Section section : this.sections.values()) {
            size += section.byteSize();
        }
        return size;
    }

    private void writeSections(@NotNull ByteBuffer out) {
        out.putInt(this.sections.size());
        for (Int2ObjectMap.Entry<Section> entry : this.sections.int2ObjectEntrySet()) {
            out.putShort((short) entry.getIntKey());
            entry.getValue().write(out);
        }
    }

    public static byte @NotNull [] encode(@Nullable ChunkWorldGenStore store, @NotNull List<@NotNull StructureEntry> syncedStructures) {
        ChunkWorldGenStore target = store != null ? store : new ChunkWorldGenStore();
        ByteBuffer buf = ByteBuffer.allocate(target.byteSize(syncedStructures));
        target.writeBytes(buf, syncedStructures);
        return buf.array();
    }

    public static @Nullable ChunkWorldGenStore fromTag(@NotNull HolderGetter<Block> blockLookup, @NotNull CompoundTag tag) {
        ListTag paletteTag = tag.getList("palette", Tag.TAG_STRING);
        if (paletteTag.isEmpty()) {
            return null;
        }
        byte[] kinds = tag.getByteArray("kinds");
        byte[] stageData = tag.getByteArray("stages");
        ChunkWorldGenStore store = new ChunkWorldGenStore();
        DecorationBase.Stage[] allStages = DecorationBase.Stage.values();
        for (int i = 0; i < paletteTag.size(); i++) {
            ResourceLocation id = ResourceLocation.tryParse(paletteTag.getString(i));
            if (id == null) {
                id = ResourceLocation.withDefaultNamespace("unknown");
            }
            boolean isStructure = i < kinds.length && kinds[i] != 0;
            int stageOrd = i < stageData.length ? (stageData[i] & 0xFF) : 0;
            DecorationBase.Stage stage = stageOrd < allStages.length ? allStages[stageOrd] : DecorationBase.Stage.SURFACE;
            int idx = store.features.size();
            store.features.add(new FeatureEntry(isStructure, id, isStructure ? DecorationBase.Stage.SURFACE : stage));
            if (isStructure) {
                store.structureLookup.putIfAbsent(id, idx);
            } else {
                store.decorationLookup.putIfAbsent(id, idx);
            }
        }

        ListTag statesTag = tag.getList("states", Tag.TAG_COMPOUND);
        for (int i = 0; i < statesTag.size(); i++) {
            BlockState state = NbtUtils.readBlockState(blockLookup, statesTag.getCompound(i));
            int idx = store.states.size();
            store.states.add(state);
            store.stateLookup.putIfAbsent(state, idx);
        }
        if (tag.contains("sections", Tag.TAG_BYTE_ARRAY)) {
            byte[] sectionBytes = tag.getByteArray("sections");
            if (sectionBytes.length >= 4) {
                readSections(store, ByteBuffer.wrap(sectionBytes));
            }
        }
        return store.hasBlocks() ? store : null;
    }

    public static @Nullable ChunkWorldGenStore readBytes(@NotNull ByteBuffer in) {
        if (!in.hasRemaining()) {
            return null;
        }
        ChunkWorldGenStore store = new ChunkWorldGenStore();
        int featureCount = in.getInt();
        if (featureCount > 0) {
            DecorationBase.Stage[] allStages = DecorationBase.Stage.values();
            for (int i = 0; i < featureCount; i++) {
                boolean isStructure = in.get() != 0;
                int len = in.getInt();
                byte[] utf = new byte[len];
                in.get(utf);
                ResourceLocation id = ResourceLocation.tryParse(new String(utf, StandardCharsets.UTF_8));
                if (id == null) {
                    id = ResourceLocation.withDefaultNamespace("unknown");
                }
                int idx = store.features.size();
                if (isStructure) {
                    store.features.add(new FeatureEntry(true, id, DecorationBase.Stage.SURFACE));
                    store.structureLookup.putIfAbsent(id, idx);
                } else {
                    int stageOrd = in.get() & 0xFF;
                    DecorationBase.Stage stage = stageOrd < allStages.length ? allStages[stageOrd] : DecorationBase.Stage.SURFACE;
                    store.features.add(new FeatureEntry(false, id, stage));
                    store.decorationLookup.putIfAbsent(id, idx);
                }
            }
            int stateCount = in.getInt();
            for (int i = 0; i < stateCount; i++) {
                BlockState state = Block.stateById(in.getInt());
                int idx = store.states.size();
                store.states.add(state);
                store.stateLookup.putIfAbsent(state, idx);
            }
            readSections(store, in);
        }
        if (in.hasRemaining()) {
            int structCount = in.getInt();
            if (structCount > 0) {
                List<StructureEntry> entries = new ArrayList<>(structCount);
                for (int i = 0; i < structCount; i++) {
                    int len = in.getInt();
                    byte[] utf = new byte[len];
                    in.get(utf);
                    ResourceLocation id = ResourceLocation.tryParse(new String(utf, StandardCharsets.UTF_8));
                    if (id == null) {
                        id = ResourceLocation.withDefaultNamespace("unknown");
                    }
                    int pieceCount = in.getInt();
                    List<StructureUnit.Piece> pieces = new ArrayList<>(pieceCount);
                    for (int p = 0; p < pieceCount; p++) {
                        Vector3i pMin = new Vector3i(in.getInt(), in.getInt(), in.getInt());
                        Vector3i pMax = new Vector3i(in.getInt(), in.getInt(), in.getInt());
                        pieces.add(new StructureUnit.Piece(pMin, pMax));
                    }
                    StructureEntry entry = StructureEntry.fromPieces(id, pieces);
                    if (entry != null) {
                        entries.add(entry);
                    }
                }
                store.structures = List.copyOf(entries);
            }
        }
        return store.isEmpty() ? null : store;
    }

    private static void readSections(@NotNull ChunkWorldGenStore store, @NotNull ByteBuffer in) {
        int sectionCount = in.getInt();
        for (int s = 0; s < sectionCount; s++) {
            int sectionY = in.getShort();
            Section section = Section.read(in);
            if (!section.isEmpty()) {
                store.sections.put(sectionY, section);
            }
        }
    }

    private static short packSectionLocal(int x, int y, int z) {
        return (short) (((y & 15) << 8) | ((z & 15) << 4) | (x & 15));
    }

    private static int unpackLocalX(short local) {
        return local & 15;
    }

    private static int unpackLocalZ(short local) {
        return (local >>> 4) & 15;
    }

    private static int unpackLocalY(short local) {
        return (local >>> 8) & 15;
    }

    private static int packLayer(int featureIdx, int prevStateIdx) {
        return ((prevStateIdx & 0xFFFF) << 16) | (featureIdx & 0xFFFF);
    }

    private static int unpackLayerFeature(int layer) {
        return layer & 0xFFFF;
    }

    private static int unpackLayerPrevState(int layer) {
        return (layer >>> 16) & 0xFFFF;
    }

    private static int utf8ByteLength(@NotNull String s) {
        int len = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < 0x80) {
                len++;
            } else if (c < 0x800) {
                len += 2;
            } else if (Character.isHighSurrogate(c) && i + 1 < s.length() && Character.isLowSurrogate(s.charAt(i + 1))) {
                len += 4;
                i++;
            } else {
                len += 3;
            }
        }
        return len;
    }

    @FunctionalInterface
    public interface BlockConsumer {

        void accept(int x, int y, int z, @NotNull ResourceLocation featureId, @NotNull DecorationBase.Stage stage);

    }

    @FunctionalInterface
    public interface StateBlockConsumer {

        void accept(int x, int y, int z, @NotNull BlockState state);

    }

    public record RestoreResult(boolean modified, @Nullable BlockState worldState) {

        public static final @NotNull RestoreResult NONE = new RestoreResult(false, null);
        public static final @NotNull RestoreResult SPLICED = new RestoreResult(true, null);

    }

    public record StructureEntry(
            @NotNull ResourceLocation id,
            @NotNull Vector3i min,
            @NotNull Vector3i max,
            @NotNull List<StructureUnit.@NotNull Piece> pieces
    ) {

        public static @Nullable StructureEntry fromStart(@NotNull ResourceLocation id, @NotNull StructureStart start) {
            List<StructurePiece> mcPieces = start.getPieces();
            if (mcPieces.isEmpty()) {
                return null;
            }
            List<StructureUnit.Piece> pieces = new ArrayList<>(mcPieces.size());
            for (StructurePiece piece : mcPieces) {
                BoundingBox box = piece.getBoundingBox();
                pieces.add(new StructureUnit.Piece(
                        new Vector3i(box.minX(), box.minY(), box.minZ()),
                        new Vector3i(box.maxX(), box.maxY(), box.maxZ())
                ));
            }
            return fromPieces(id, pieces);
        }

        public static @Nullable StructureEntry fromPieces(
                @NotNull ResourceLocation id,
                @NotNull List<StructureUnit.@NotNull Piece> pieces
        ) {
            if (pieces.isEmpty()) {
                return null;
            }
            int minX = Integer.MAX_VALUE;
            int minY = Integer.MAX_VALUE;
            int minZ = Integer.MAX_VALUE;
            int maxX = Integer.MIN_VALUE;
            int maxY = Integer.MIN_VALUE;
            int maxZ = Integer.MIN_VALUE;
            for (StructureUnit.Piece piece : pieces) {
                Vector3i pMin = piece.min();
                Vector3i pMax = piece.max();
                if (pMin.x < minX) {
                    minX = pMin.x;
                }
                if (pMin.y < minY) {
                    minY = pMin.y;
                }
                if (pMin.z < minZ) {
                    minZ = pMin.z;
                }
                if (pMax.x > maxX) {
                    maxX = pMax.x;
                }
                if (pMax.y > maxY) {
                    maxY = pMax.y;
                }
                if (pMax.z > maxZ) {
                    maxZ = pMax.z;
                }
            }
            return new StructureEntry(id, new Vector3i(minX, minY, minZ), new Vector3i(maxX, maxY, maxZ), List.copyOf(pieces));
        }

    }

    @FunctionalInterface
    private interface LocalIntConsumer {

        void accept(short local, int value);

    }

    private record FeatureEntry(boolean structure, @NotNull ResourceLocation id, @NotNull DecorationBase.Stage stage) {

    }

    private static final class Section {

        private final @NotNull Short2ShortOpenHashMap single;
        private @Nullable Short2ObjectOpenHashMap<int[]> multi;

        private Section() {
            this.single = new Short2ShortOpenHashMap();
            this.single.defaultReturnValue(SINGLE_MISSING);
        }

        private Section(int expectedSize) {
            this.single = new Short2ShortOpenHashMap(expectedSize);
            this.single.defaultReturnValue(SINGLE_MISSING);
        }

        private boolean isEmpty() {
            return this.single.isEmpty();
        }

        private void push(short local, int featureIdx, int prevStateIdx) {
            short existing = this.single.get(local);
            if (existing == SINGLE_MISSING) {
                if (featureIdx < MAX_NARROW && prevStateIdx < MAX_NARROW) {
                    this.single.put(local, (short) ((prevStateIdx << 8) | featureIdx));
                } else {
                    this.single.put(local, MULTI_SENTINEL);
                    getOrCreateMulti().put(local, new int[]{packLayer(featureIdx, prevStateIdx)});
                }
                return;
            }
            if (existing != MULTI_SENTINEL) {
                int oldFeat = existing & 0xFF;
                if (oldFeat == featureIdx) {
                    return;
                }
                int oldPrev = (existing >>> 8) & 0xFF;
                this.single.put(local, MULTI_SENTINEL);
                getOrCreateMulti().put(local, new int[]{
                        packLayer(oldFeat, oldPrev),
                        packLayer(featureIdx, prevStateIdx)
                });
                return;
            }
            Short2ObjectOpenHashMap<int[]> multiMap = getOrCreateMulti();
            int[] layers = multiMap.get(local);
            if (layers == null || layers.length == 0) {
                multiMap.put(local, new int[]{packLayer(featureIdx, prevStateIdx)});
                return;
            }
            if (unpackLayerFeature(layers[layers.length - 1]) == featureIdx) {
                return;
            }
            int[] next = Arrays.copyOf(layers, layers.length + 1);
            next[layers.length] = packLayer(featureIdx, prevStateIdx);
            multiMap.put(local, next);
        }

        private boolean contains(short local) {
            return this.single.containsKey(local);
        }

        private int topFeature(short local) {
            short packed = this.single.get(local);
            if (packed == SINGLE_MISSING) {
                return MISSING;
            }
            if (packed != MULTI_SENTINEL) {
                return packed & 0xFF;
            }
            if (this.multi == null) {
                return MISSING;
            }
            int[] layers = this.multi.get(local);
            return layers != null && layers.length > 0 ? unpackLayerFeature(layers[layers.length - 1]) : MISSING;
        }

        private int previousStateForFeature(short local, int targetFeature) {
            short packed = this.single.get(local);
            if (packed == SINGLE_MISSING) {
                return MISSING;
            }
            if (packed != MULTI_SENTINEL) {
                return (packed & 0xFF) == targetFeature ? ((packed >>> 8) & 0xFF) : MISSING;
            }
            if (this.multi == null) {
                return MISSING;
            }
            int[] layers = this.multi.get(local);
            if (layers == null) {
                return MISSING;
            }
            for (int i = layers.length - 1; i >= 0; i--) {
                if (unpackLayerFeature(layers[i]) == targetFeature) {
                    return unpackLayerPrevState(layers[i]);
                }
            }
            return MISSING;
        }

        private void remove(short local) {
            short removed = this.single.remove(local);
            if (removed == MULTI_SENTINEL && this.multi != null) {
                this.multi.remove(local);
                if (this.multi.isEmpty()) {
                    this.multi = null;
                }
            }
        }

        private @NotNull RestoreResult restoreFeature(short local, int targetFeature, @NotNull List<@NotNull BlockState> states) {
            short packed = this.single.get(local);
            if (packed == SINGLE_MISSING) {
                return RestoreResult.NONE;
            }
            if (packed != MULTI_SENTINEL) {
                if ((packed & 0xFF) != targetFeature) {
                    return RestoreResult.NONE;
                }
                int prevIdx = (packed >>> 8) & 0xFF;
                this.single.remove(local);
                BlockState prev = prevIdx < states.size() ? states.get(prevIdx) : Blocks.AIR.defaultBlockState();
                return new RestoreResult(true, prev);
            }
            if (this.multi == null) {
                return RestoreResult.NONE;
            }
            int[] layers = this.multi.get(local);
            if (layers == null || layers.length == 0) {
                return RestoreResult.NONE;
            }
            int foundIdx = -1;
            for (int i = layers.length - 1; i >= 0; i--) {
                if (unpackLayerFeature(layers[i]) == targetFeature) {
                    foundIdx = i;
                    break;
                }
            }
            if (foundIdx < 0) {
                return RestoreResult.NONE;
            }
            int foundPrevIdx = unpackLayerPrevState(layers[foundIdx]);
            if (layers.length == 1) {
                this.single.remove(local);
                this.multi.remove(local);
                if (this.multi.isEmpty()) {
                    this.multi = null;
                }
                BlockState prev = foundPrevIdx < states.size() ? states.get(foundPrevIdx) : Blocks.AIR.defaultBlockState();
                return new RestoreResult(true, prev);
            }
            int[] next = new int[layers.length - 1];
            System.arraycopy(layers, 0, next, 0, foundIdx);
            System.arraycopy(layers, foundIdx + 1, next, foundIdx, layers.length - foundIdx - 1);
            boolean wasTop = foundIdx == layers.length - 1;
            if (!wasTop) {
                int aboveFeat = unpackLayerFeature(next[foundIdx]);
                next[foundIdx] = packLayer(aboveFeat, foundPrevIdx);
            }
            if (next.length == 1) {
                int remFeat = unpackLayerFeature(next[0]);
                int remPrev = unpackLayerPrevState(next[0]);
                if (remFeat < MAX_NARROW && remPrev < MAX_NARROW) {
                    this.single.put(local, (short) ((remPrev << 8) | remFeat));
                    this.multi.remove(local);
                    if (this.multi.isEmpty()) {
                        this.multi = null;
                    }
                } else {
                    this.multi.put(local, next);
                }
            } else {
                this.multi.put(local, next);
            }
            if (wasTop) {
                BlockState prev = foundPrevIdx < states.size() ? states.get(foundPrevIdx) : Blocks.AIR.defaultBlockState();
                return new RestoreResult(true, prev);
            }
            return RestoreResult.SPLICED;
        }

        private void forEachTop(@NotNull LocalIntConsumer consumer) {
            for (Short2ShortMap.Entry e : this.single.short2ShortEntrySet()) {
                short local = e.getShortKey();
                short packed = e.getShortValue();
                if (packed != MULTI_SENTINEL) {
                    consumer.accept(local, packed & 0xFF);
                } else if (this.multi != null) {
                    int[] layers = this.multi.get(local);
                    if (layers != null && layers.length > 0) {
                        consumer.accept(local, unpackLayerFeature(layers[layers.length - 1]));
                    }
                }
            }
        }

        private void forEachFeature(int targetFeature, @NotNull LocalIntConsumer consumer) {
            for (Short2ShortMap.Entry e : this.single.short2ShortEntrySet()) {
                short local = e.getShortKey();
                short packed = e.getShortValue();
                if (packed != MULTI_SENTINEL) {
                    if ((packed & 0xFF) == targetFeature) {
                        consumer.accept(local, (packed >>> 8) & 0xFF);
                    }
                } else if (this.multi != null) {
                    int[] layers = this.multi.get(local);
                    if (layers != null) {
                        for (int i = layers.length - 1; i >= 0; i--) {
                            if (unpackLayerFeature(layers[i]) == targetFeature) {
                                consumer.accept(local, unpackLayerPrevState(layers[i]));
                                break;
                            }
                        }
                    }
                }
            }
        }

        private @Nullable ShortArrayList collectLocalsForFeature(int targetFeature) {
            ShortArrayList locals = null;
            for (Short2ShortMap.Entry e : this.single.short2ShortEntrySet()) {
                short local = e.getShortKey();
                short packed = e.getShortValue();
                boolean matched = false;
                if (packed != MULTI_SENTINEL) {
                    matched = (packed & 0xFF) == targetFeature;
                } else if (this.multi != null) {
                    int[] layers = this.multi.get(local);
                    if (layers != null) {
                        for (int layer : layers) {
                            if (unpackLayerFeature(layer) == targetFeature) {
                                matched = true;
                                break;
                            }
                        }
                    }
                }
                if (matched) {
                    if (locals == null) {
                        locals = new ShortArrayList();
                    }
                    locals.add(local);
                }
            }
            return locals;
        }

        private int byteSize() {
            int multiCount = this.multi != null ? this.multi.size() : 0;
            int singleOnlyCount = this.single.size() - multiCount;
            int size = 2 + 2 + singleOnlyCount * 4 + 2;
            if (this.multi != null) {
                for (int[] layers : this.multi.values()) {
                    size += 2 + 1 + Math.min(layers.length, 255) * 4;
                }
            }
            return size;
        }

        private void write(@NotNull ByteBuffer out) {
            int multiCount = this.multi != null ? this.multi.size() : 0;
            int singleOnlyCount = this.single.size() - multiCount;
            out.putShort((short) singleOnlyCount);
            for (Short2ShortMap.Entry e : this.single.short2ShortEntrySet()) {
                short packed = e.getShortValue();
                if (packed != MULTI_SENTINEL) {
                    out.putShort(e.getShortKey());
                    out.putShort(packed);
                }
            }
            out.putShort((short) multiCount);
            if (this.multi != null) {
                for (var e : this.multi.short2ObjectEntrySet()) {
                    int[] layers = e.getValue();
                    out.putShort(e.getShortKey());
                    out.put((byte) Math.min(layers.length, 255));
                    int count = Math.min(layers.length, 255);
                    for (int i = 0; i < count; i++) {
                        out.putInt(layers[i]);
                    }
                }
            }
        }

        private @NotNull Short2ObjectOpenHashMap<int[]> getOrCreateMulti() {
            if (this.multi == null) {
                this.multi = new Short2ObjectOpenHashMap<>(4);
            }
            return this.multi;
        }

        private static @NotNull Section read(@NotNull ByteBuffer in) {
            int singleCount = in.getShort() & 0xFFFF;
            Section section = new Section(singleCount);
            for (int i = 0; i < singleCount; i++) {
                short local = in.getShort();
                short packed = in.getShort();
                section.single.put(local, packed);
            }
            int multiCount = in.getShort() & 0xFFFF;
            if (multiCount > 0) {
                Short2ObjectOpenHashMap<int[]> multiMap = new Short2ObjectOpenHashMap<>(multiCount);
                for (int i = 0; i < multiCount; i++) {
                    short local = in.getShort();
                    int depth = in.get() & 0xFF;
                    int[] layers = new int[depth];
                    for (int d = 0; d < depth; d++) {
                        layers[d] = in.getInt();
                    }
                    section.single.put(local, MULTI_SENTINEL);
                    multiMap.put(local, layers);
                }
                section.multi = multiMap;
            }
            return section;
        }

    }

}
