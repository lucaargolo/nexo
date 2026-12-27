package dev.lucaargolo.nexo.mixin.world;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.lucaargolo.nexo.mixed.ChunkWorldGenMixed;
import dev.lucaargolo.nexo.mixed.WorldGenCaptureMixed;
import dev.lucaargolo.nexo.unit.world.WorldGenCapture;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.ImposterProtoChunk;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(WorldGenRegion.class)
public abstract class WorldGenRegionMixin implements WorldGenCaptureMixed {

    @Unique
    private final WorldGenCapture nexo$capture = new WorldGenCapture();

    @Override
    public @NotNull WorldGenCapture nexo$capture() {
        return this.nexo$capture;
    }

    @WrapOperation(
            method = "setBlock",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/chunk/ChunkAccess;setBlockState(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Z)Lnet/minecraft/world/level/block/state/BlockState;"
            )
    )
    private BlockState nexo$captureBlock(
            ChunkAccess chunk,
            BlockPos pos,
            BlockState state,
            boolean isMoving,
            Operation<BlockState> original
    ) {
        if (!this.nexo$capture.isActive()) {
            return original.call(chunk, pos, state, isMoving);
        }
        ChunkAccess target = chunk instanceof ImposterProtoChunk imposter ? imposter.getWrapped() : chunk;
        ChunkWorldGenMixed mixed = (ChunkWorldGenMixed) target;
        mixed.nexo$setRestoring(true);
        BlockState previous;
        try {
            previous = original.call(chunk, pos, state, isMoving);
        } finally {
            mixed.nexo$setRestoring(false);
        }
        this.nexo$capture.record(target, pos.getX(), pos.getY(), pos.getZ(), previous, state);
        return previous;
    }

}
