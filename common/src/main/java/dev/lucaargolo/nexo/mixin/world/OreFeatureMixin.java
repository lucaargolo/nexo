package dev.lucaargolo.nexo.mixin.world;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.lucaargolo.nexo.mixed.WorldGenCaptureMixed;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(OreFeature.class)
public abstract class OreFeatureMixin {

    @WrapOperation(
            method = "doPlace",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/chunk/LevelChunkSection;setBlockState(IIILnet/minecraft/world/level/block/state/BlockState;Z)Lnet/minecraft/world/level/block/state/BlockState;"
            )
    )
    private BlockState nexo$recordOreBlock(
            LevelChunkSection section,
            int x,
            int y,
            int z,
            BlockState state,
            boolean useLocks,
            Operation<BlockState> original,
            @Local(argsOnly = true) WorldGenLevel level
    ) {
        BlockState prev = original.call(section, x, y, z, state, useLocks);
        if (level instanceof WorldGenCaptureMixed mixed && mixed.nexo$capture().isActive()) {
            mixed.nexo$capture().recordSectionBlock(section, x, y, z, prev, state);
        }
        return prev;
    }

}
