package dev.lucaargolo.nexo.mixin.block;

import dev.lucaargolo.nexo.mixed.ExtractableBlockMixed;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerMixin {

    @Inject(method = "hasCorrectToolForDrops", at = @At("HEAD"), cancellable = true)
    private void nexo$hasCorrectToolForDrops(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (state.getBlock() instanceof ExtractableBlockMixed extractable) {
            cir.setReturnValue(extractable.nexo$canHarvest(state, Player.class.cast(this)));
        }
    }

}
