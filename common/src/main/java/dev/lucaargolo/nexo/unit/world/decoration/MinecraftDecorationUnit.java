package dev.lucaargolo.nexo.unit.world.decoration;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.block.BlockUnit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.unit.world.decoration.DecorationUnit;
import dev.lucaargolo.nexo.builtin.network.ChunkWorldGenSyncPayload;
import dev.lucaargolo.nexo.mixed.ChunkWorldGenMixed;
import dev.lucaargolo.nexo.unit.world.ChunkWorldGenStore;
import dev.lucaargolo.nexo.unit.world.MinecraftWorldUnit;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3i;

public final class MinecraftDecorationUnit extends DecorationUnit {

    private final @NotNull NexoMinecraft nexo;
    private final @Nullable WorldUnit world;
    private final @Nullable Vector3i position;

    public MinecraftDecorationUnit(
            @NotNull NexoMinecraft nexo,
            @NotNull DecorationBase feature,
            @Nullable Role role,
            @Nullable WorldUnit world,
            @Nullable Vector3i position
    ) {
        super(nexo.minecraft(), feature, role);
        this.nexo = nexo;
        this.world = world;
        this.position = position != null ? new Vector3i(position) : null;
    }

    @Override
    public @Nullable WorldUnit world() {
        return this.world;
    }

    @Override
    public @Nullable Vector3i position() {
        return this.position != null ? new Vector3i(this.position) : null;
    }

    @Override
    public @Nullable BlockUnit previous() {
        if (!(this.world instanceof MinecraftWorldUnit mcWorld) || this.position == null) {
            return null;
        }
        Level live = mcWorld.liveLevel();
        if (live instanceof ServerLevel server && !server.getServer().isSameThread()) {
            return server.getServer().submit(this::previous).join();
        }
        if (live == null) {
            return null;
        }
        int cx = SectionPos.blockToSectionCoord(this.position.x);
        int cz = SectionPos.blockToSectionCoord(this.position.z);
        if (!(live instanceof ServerLevel) && !live.hasChunk(cx, cz)) {
            return null;
        }
        ChunkWorldGenStore store = ((ChunkWorldGenMixed) live.getChunk(cx, cz)).nexo$getWorldGen();
        if (store == null) {
            return null;
        }
        BlockState prev = store.previousBlockForDecoration(NexoMinecraft.rl(feature().location()), this.position.x, this.position.y, this.position.z);
        return prev != null ? this.nexo.stateToUnit(prev) : null;
    }

    @Override
    public boolean restore() {
        if (!(this.world instanceof MinecraftWorldUnit mcWorld) || this.position == null) {
            return false;
        }
        Level live = mcWorld.liveLevel();
        if (live instanceof ServerLevel server && !server.getServer().isSameThread()) {
            return server.getServer().submit(this::restore).join();
        }
        if (live == null) {
            return false;
        }
        int cx = SectionPos.blockToSectionCoord(this.position.x);
        int cz = SectionPos.blockToSectionCoord(this.position.z);
        if (!(live instanceof ServerLevel) && !live.hasChunk(cx, cz)) {
            return false;
        }
        LevelChunk chunk = live.getChunk(cx, cz);
        ChunkWorldGenStore store = ((ChunkWorldGenMixed) chunk).nexo$getWorldGen();
        if (store == null) {
            return false;
        }
        ChunkWorldGenStore.RestoreResult result = store.restoreDecoration(NexoMinecraft.rl(feature().location()), this.position.x, this.position.y, this.position.z);
        if (!result.modified()) {
            return false;
        }
        if (result.worldState() != null) {
            ChunkWorldGenMixed mixed = (ChunkWorldGenMixed) chunk;
            mixed.nexo$setRestoring(true);
            try {
                live.setBlock(new BlockPos(this.position.x, this.position.y, this.position.z), result.worldState(), Block.UPDATE_ALL);
            } finally {
                mixed.nexo$setRestoring(false);
            }
        }
        chunk.setUnsaved(true);
        if (live instanceof ServerLevel server) {
            ChunkWorldGenSyncPayload.sendUpdate(this.nexo, server, chunk);
        }
        return true;
    }

}
