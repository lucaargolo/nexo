package dev.lucaargolo.nexo.mixin.block;

import dev.lucaargolo.nexo.mixed.ExtractableBlockMixed;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.BlockStateBase.class)
public abstract class BlockStateBaseMixin {

    @Shadow
    public abstract Block getBlock();

    @Shadow
    protected abstract BlockState asState();

    @Inject(method = "requiresCorrectToolForDrops", at = @At("HEAD"), cancellable = true)
    private void nexo$requiresCorrectToolForDrops(CallbackInfoReturnable<Boolean> cir) {
        if (this.getBlock() instanceof ExtractableBlockMixed extractable) {
            cir.setReturnValue(!extractable.nexo$canHarvest(this.asState(), null));
        }
    }

}
