package dev.lucaargolo.nexo.unit.world;

import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.mixed.ChunkWorldGenMixed;
import net.minecraft.core.SectionPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ImposterProtoChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.GenerationStep;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class WorldGenCapture {

    private boolean active;
    private boolean structure;
    private @Nullable ResourceLocation featureId;
    private @Nullable DecorationBase.Stage stage;
    private @Nullable LevelChunkSection lastSection;
    private @Nullable ChunkAccess lastSectionChunk;
    private @Nullable SectionPos lastSectionPos;
    private @Nullable ChunkAccess lastRecordChunk;
    private @Nullable ChunkWorldGenStore lastRecordStore;
    private int lastRecordFeatIdx = -1;
    private @Nullable BlockState lastPrevState;
    private int lastPrevStateIdx = -1;

    public WorldGenCapture() {

    }

    public boolean isActive() {
        return this.active;
    }

    public void beginDecoration(@NotNull ResourceLocation featureId, @NotNull DecorationBase.Stage stage) {
        begin(false, featureId, stage);
    }

    public void beginStructure(@NotNull ResourceLocation structureId) {
        begin(true, structureId, DecorationBase.Stage.SURFACE);
    }

    public void end() {
        this.active = false;
        this.structure = false;
        this.featureId = null;
        this.stage = null;
        this.lastSection = null;
        this.lastSectionChunk = null;
        this.lastSectionPos = null;
        this.lastRecordChunk = null;
        this.lastRecordStore = null;
        this.lastRecordFeatIdx = -1;
        this.lastPrevState = null;
        this.lastPrevStateIdx = -1;
    }

    public void trackSection(@NotNull LevelChunkSection section, @NotNull ChunkAccess chunk, @NotNull SectionPos sectionPos) {
        if (this.active) {
            this.lastSection = section;
            this.lastSectionChunk = chunk;
            this.lastSectionPos = sectionPos;
        }
    }

    public void record(
            @NotNull ChunkAccess chunk,
            int x,
            int y,
            int z,
            @Nullable BlockState previous,
            @NotNull BlockState current
    ) {
        if (!this.active || this.featureId == null || this.stage == null || previous == null) {
            return;
        }
        if (previous.equals(current)) {
            return;
        }
        if (!this.structure && current.isAir()) {
            return;
        }
        ChunkAccess target = chunk instanceof ImposterProtoChunk imposter ? imposter.getWrapped() : chunk;
        ChunkWorldGenStore store;
        int featIdx;
        if (target == this.lastRecordChunk && this.lastRecordStore != null && this.lastRecordFeatIdx >= 0) {
            store = this.lastRecordStore;
            featIdx = this.lastRecordFeatIdx;
        } else {
            store = ((ChunkWorldGenMixed) target).nexo$getOrCreateWorldGen();
            featIdx = this.structure
                    ? store.resolveStructure(this.featureId)
                    : store.resolveDecoration(this.featureId, this.stage);
            this.lastRecordChunk = target;
            this.lastRecordStore = store;
            this.lastRecordFeatIdx = featIdx;
            this.lastPrevState = null;
            this.lastPrevStateIdx = -1;
        }
        int prevStateIdx;
        if (previous == this.lastPrevState && this.lastPrevStateIdx >= 0) {
            prevStateIdx = this.lastPrevStateIdx;
        } else {
            prevStateIdx = store.resolveState(previous);
            this.lastPrevState = previous;
            this.lastPrevStateIdx = prevStateIdx;
        }
        store.recordEntry(featIdx, prevStateIdx, x, y, z);
    }

    public void recordSectionBlock(
            @NotNull LevelChunkSection section,
            int localX,
            int localY,
            int localZ,
            @Nullable BlockState previous,
            @NotNull BlockState current
    ) {
        if (!this.active || this.lastSection != section || this.lastSectionChunk == null || this.lastSectionPos == null) {
            return;
        }
        int worldX = this.lastSectionPos.minBlockX() + localX;
        int worldY = this.lastSectionPos.minBlockY() + localY;
        int worldZ = this.lastSectionPos.minBlockZ() + localZ;
        record(this.lastSectionChunk, worldX, worldY, worldZ, previous, current);
    }

    private void begin(boolean structure, @NotNull ResourceLocation featureId, @NotNull DecorationBase.Stage stage) {
        this.active = true;
        this.structure = structure;
        this.featureId = featureId;
        this.stage = stage;
        this.lastSection = null;
        this.lastSectionChunk = null;
        this.lastSectionPos = null;
        this.lastRecordChunk = null;
        this.lastRecordStore = null;
        this.lastRecordFeatIdx = -1;
        this.lastPrevState = null;
        this.lastPrevStateIdx = -1;
    }

    public static @NotNull DecorationBase.Stage toStage(int stepIndex) {
        if (stepIndex <= GenerationStep.Decoration.UNDERGROUND_DECORATION.ordinal()) {
            return DecorationBase.Stage.UNDERGROUND;
        }
        if (stepIndex == GenerationStep.Decoration.VEGETAL_DECORATION.ordinal()) {
            return DecorationBase.Stage.VEGETATION;
        }
        if (stepIndex >= GenerationStep.Decoration.TOP_LAYER_MODIFICATION.ordinal()) {
            return DecorationBase.Stage.TOP;
        }
        return DecorationBase.Stage.SURFACE;
    }

}
