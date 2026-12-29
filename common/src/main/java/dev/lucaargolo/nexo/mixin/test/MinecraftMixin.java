package dev.lucaargolo.nexo.mixin.test;

import dev.lucaargolo.nexo.MinecraftTestHandler;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {

    @Inject(method = "runTick", at = @At("RETURN"))
    private void nexo$afterRenderTick(boolean renderLevel, CallbackInfo ci) {
        MinecraftTestHandler.onFrameRendered(Minecraft.class.cast(this));
    }

    @Inject(method = "isWindowActive", at = @At("HEAD"), cancellable = true)
    private void nexo$keepHeadlessWindowActive(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }

}
