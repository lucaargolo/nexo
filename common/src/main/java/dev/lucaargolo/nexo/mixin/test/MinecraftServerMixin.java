package dev.lucaargolo.nexo.mixin.test;

import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftServer.class)
public abstract class MinecraftServerMixin {

    @Shadow
    public abstract boolean isRunning();

    @Inject(method = "saveEverything", at = @At("HEAD"), cancellable = true)
    private void nexo$skipShutdownSaveInTestMode(boolean suppressLog, boolean flush, boolean forced, CallbackInfoReturnable<Boolean> cir) {
        if (!this.isRunning()) {
            cir.setReturnValue(true);
        }
    }

}
