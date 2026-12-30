package dev.lucaargolo.nexo.unit.world.structure;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.unit.world.structure.StructureUnit;
import dev.lucaargolo.nexo.builtin.network.ChunkWorldGenSyncPayload;
import dev.lucaargolo.nexo.mixed.ChunkWorldGenMixed;
import dev.lucaargolo.nexo.unit.world.ChunkWorldGenStore;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class MinecraftStructureUnit extends StructureUnit {

    private final @NotNull NexoMinecraft nexo;
    private final @Nullable WorldUnit world;
    private final @NotNull Vector3i min;
    private final @NotNull Vector3i max;
    private final @NotNull List<@NotNull Piece> pieces;

    public MinecraftStructureUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull StructureBase feature,
            @Nullable Role role,
            @Nullable WorldUnit world,
            @NotNull Vector3i min,
            @NotNull Vector3i max,
            @NotNull List<@NotNull Piece> pieces
    ) {
        super(nexo.minecraft(), feature, role);
        this.nexo = nexo;
        this.world = world;
        this.min = new Vector3i(min);
        this.max = new Vector3i(max);
        this.pieces = List.copyOf(pieces);
    }

    @Override
    public @Nullable WorldUnit world() {
        return this.world;
    }

    @Override
    public @NotNull Vector3i min() {
        return new Vector3i(this.min);
    }

    @Override
    public @NotNull Vector3i max() {
        return new Vector3i(this.max);
    }

    @Override
    public @NotNull List<@NotNull Piece> pieces() {
        return this.pieces;
    }

    @Override
    public @NotNull Map<@NotNull Vector3i, @NotNull BlockUnit> previous() {
        if (!(this.world instanceof MinecraftWorldUnit mcWorld)) {
            return Map.of();
        }
        Level live = mcWorld.liveLevel();
        if (live instanceof ServerLevel server && !server.getServer().isSameThread()) {
            return server.getServer().submit(this::previous).join();
        }
        if (live == null) {
            return Map.of();
        }
        ResourceLocation structureId = NexoMinecraft.rl(feature().location());
        int minChunkX = SectionPos.blockToSectionCoord(this.min.x);
        int minChunkZ = SectionPos.blockToSectionCoord(this.min.z);
        int maxChunkX = SectionPos.blockToSectionCoord(this.max.x);
        int maxChunkZ = SectionPos.blockToSectionCoord(this.max.z);
        Map<Vector3i, BlockUnit> result = new LinkedHashMap<>();
        for (int cx = minChunkX; cx <= maxChunkX; cx++) {
            for (int cz = minChunkZ; cz <= maxChunkZ; cz++) {
                if (!(live instanceof ServerLevel) && !live.hasChunk(cx, cz)) {
                    continue;
                }
                ChunkWorldGenStore store = ((ChunkWorldGenMixed) live.getChunk(cx, cz)).nexo$getWorldGen();
                if (store == null) {
                    continue;
                }
                store.forEachStructurePreviousInBox(
                        structureId,
                        cx,
                        cz,
                        this.min.x,
                        this.min.y,
                        this.min.z,
                        this.max.x,
                        this.max.y,
                        this.max.z,
                        (x, y, z, state) -> result.put(new Vector3i(x, y, z), this.nexo.stateToUnit(state))
                );
            }
        }
        return Collections.unmodifiableMap(result);
    }

    @Override
    public boolean restore() {
        if (!(this.world instanceof MinecraftWorldUnit mcWorld)) {
            return false;
        }
        Level live = mcWorld.liveLevel();
        if (live instanceof ServerLevel server && !server.getServer().isSameThread()) {
            return server.getServer().submit(this::restore).join();
        }
        if (live == null) {
            return false;
        }
        ResourceLocation structureId = NexoMinecraft.rl(feature().location());
        int minChunkX = SectionPos.blockToSectionCoord(this.min.x);
        int minChunkZ = SectionPos.blockToSectionCoord(this.min.z);
        int maxChunkX = SectionPos.blockToSectionCoord(this.max.x);
        int maxChunkZ = SectionPos.blockToSectionCoord(this.max.z);
        boolean anyModified = false;
        for (int cx = minChunkX; cx <= maxChunkX; cx++) {
            for (int cz = minChunkZ; cz <= maxChunkZ; cz++) {
                if (!(live instanceof ServerLevel) && !live.hasChunk(cx, cz)) {
                    continue;
                }
                LevelChunk chunk = live.getChunk(cx, cz);
                ChunkWorldGenMixed mixed = (ChunkWorldGenMixed) chunk;
                ChunkWorldGenStore store = mixed.nexo$getWorldGen();
                if (store == null) {
                    continue;
                }
                boolean modified;
                mixed.nexo$setRestoring(true);
                try {
                    modified = store.restoreStructureInBox(
                            structureId,
                            cx,
                            cz,
                            this.min.x,
                            this.min.y,
                            this.min.z,
                            this.max.x,
                            this.max.y,
                            this.max.z,
                            (x, y, z, state) -> live.setBlock(new BlockPos(x, y, z), state, Block.UPDATE_ALL)
                    );
                } finally {
                    mixed.nexo$setRestoring(false);
                }
                if (modified) {
                    anyModified = true;
                    chunk.setUnsaved(true);
                    if (live instanceof ServerLevel server) {
                        ChunkWorldGenSyncPayload.sendUpdate(this.nexo, server, chunk);
                    }
                }
            }
        }
        return anyModified;
    }

}
