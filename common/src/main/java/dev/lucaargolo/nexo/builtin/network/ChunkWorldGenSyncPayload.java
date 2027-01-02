package dev.lucaargolo.nexo.builtin.network;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.data.ArrayData;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.data.IntegerData;
import dev.lucaargolo.nexo.api.feature.data.SimpleData;
import dev.lucaargolo.nexo.api.feature.packet.PacketBase;
import dev.lucaargolo.nexo.api.unit.entity.EntityUnit;
import dev.lucaargolo.nexo.api.unit.packet.PacketUnit;
import dev.lucaargolo.nexo.mixed.ChunkWorldGenMixed;
import dev.lucaargolo.nexo.unit.entity.MinecraftEntityUnit;
import dev.lucaargolo.nexo.unit.world.ChunkWorldGenStore;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public record ChunkWorldGenSyncPayload(int chunkX, int chunkZ, byte @Nullable [] worldGen) {

    public static final @NotNull ChunkWorldGenSyncPayload INITIAL = new ChunkWorldGenSyncPayload(0, 0, null);

    public static @NotNull DataBase<ChunkWorldGenSyncPayload> data(@NotNull Feature.Identity<?> identity) {
        Nexo nexo = identity.nexo();
        return SimpleData.builder(INITIAL)
                .field("chunk_x", IntegerData.get(nexo), ChunkWorldGenSyncPayload::chunkX)
                .field("chunk_z", IntegerData.get(nexo), ChunkWorldGenSyncPayload::chunkZ)
                .nullableField("world_gen", ArrayData.bytes(nexo), ChunkWorldGenSyncPayload::worldGen)
                .apply(ChunkWorldGenSyncPayload::new)
                .build(identity);
    }

    public static void send(@NotNull NexoMinecraft nexo, @NotNull ServerPlayer player, @NotNull LevelChunk chunk) {
        PacketBase<ChunkWorldGenSyncPayload, EntityUnit> packet = nexo.getBuiltinHandler().chunkWorldGenSync();
        if (packet == null) {
            return;
        }
        ChunkWorldGenSyncPayload payload = of(player.serverLevel(), chunk);
        if (payload != null) {
            var unit = nexo.units().create(packet.identity(), payload);
            if (unit != null) {
                unit.send(nexo.entityToUnit(player));
            }
        }
    }

    public static void sendUpdate(@NotNull NexoMinecraft nexo, @NotNull ServerLevel level, @NotNull LevelChunk chunk) {
        PacketBase<ChunkWorldGenSyncPayload, EntityUnit> packet = nexo.getBuiltinHandler().chunkWorldGenSync();
        if (packet == null) {
            return;
        }
        List<ServerPlayer> players = level.getChunkSource().chunkMap.getPlayers(chunk.getPos(), false);
        if (players.isEmpty()) {
            return;
        }
        ChunkWorldGenStore store = ((ChunkWorldGenMixed) chunk).nexo$getWorldGen();
        List<ChunkWorldGenStore.StructureEntry> structures = collectStructures(level, chunk);
        byte[] bytes = (store != null && store.hasBlocks()) || !structures.isEmpty()
                ? ChunkWorldGenStore.encode(store, structures)
                : new byte[0];
        ChunkPos pos = chunk.getPos();
        ChunkWorldGenSyncPayload payload = new ChunkWorldGenSyncPayload(pos.x, pos.z, bytes);
        for (ServerPlayer player : players) {
            var unit = nexo.units().create(packet.identity(), payload);
            if (unit != null) {
                unit.send(nexo.entityToUnit(player));
            }
        }
    }

    public static @Nullable ChunkWorldGenSyncPayload of(@NotNull ServerLevel level, @NotNull LevelChunk chunk) {
        ChunkWorldGenStore store = ((ChunkWorldGenMixed) chunk).nexo$getWorldGen();
        List<ChunkWorldGenStore.StructureEntry> structures = collectStructures(level, chunk);
        if ((store == null || !store.hasBlocks()) && structures.isEmpty()) {
            return null;
        }
        ChunkPos pos = chunk.getPos();
        return new ChunkWorldGenSyncPayload(pos.x, pos.z, ChunkWorldGenStore.encode(store, structures));
    }

    public static void handle(@NotNull PacketUnit<ChunkWorldGenSyncPayload, EntityUnit> unit, @NotNull EntityUnit receiver) {
        if (!((NexoMinecraft) unit.nexo()).getSide().isClient()) {
            return;
        }
        if (!(receiver instanceof MinecraftEntityUnit<?> entityUnit)) {
            return;
        }
        Level level = entityUnit.get().level();
        ChunkWorldGenSyncPayload payload = unit.value();
        if (!level.hasChunk(payload.chunkX(), payload.chunkZ())) {
            return;
        }
        LevelChunk chunk = level.getChunk(payload.chunkX(), payload.chunkZ());
        ChunkWorldGenMixed mixed = (ChunkWorldGenMixed) chunk;
        byte[] bytes = payload.worldGen();
        if (bytes != null) {
            mixed.nexo$setWorldGen(bytes.length == 0 ? null : ChunkWorldGenStore.readBytes(ByteBuffer.wrap(bytes)));
        }
    }

    private static @NotNull List<ChunkWorldGenStore.@NotNull StructureEntry> collectStructures(@NotNull ServerLevel level, @NotNull LevelChunk chunk) {
        Map<Structure, LongSet> refs = chunk.getAllReferences();
        if (refs.isEmpty()) {
            return List.of();
        }
        StructureManager structureManager = level.structureManager();
        Registry<Structure> registry = level.registryAccess().registryOrThrow(Registries.STRUCTURE);
        Set<StructureStart> starts = new LinkedHashSet<>();
        for (Map.Entry<Structure, LongSet> entry : refs.entrySet()) {
            structureManager.fillStartsForStructure(entry.getKey(), entry.getValue(), starts::add);
        }
        if (starts.isEmpty()) {
            return List.of();
        }
        List<ChunkWorldGenStore.StructureEntry> entries = new ArrayList<>(starts.size());
        for (StructureStart start : starts) {
            if (!start.isValid()) {
                continue;
            }
            Holder<Structure> holder = registry.wrapAsHolder(start.getStructure());
            if (holder.unwrapKey().isEmpty()) {
                continue;
            }
            ResourceLocation id = holder.unwrapKey().get().location();
            ChunkWorldGenStore.StructureEntry entry = ChunkWorldGenStore.StructureEntry.fromStart(id, start);
            if (entry != null) {
                entries.add(entry);
            }
        }
        return entries;
    }

}
