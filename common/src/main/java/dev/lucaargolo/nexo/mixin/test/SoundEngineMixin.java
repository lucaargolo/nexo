package dev.lucaargolo.nexo.mixin.test;

import net.minecraft.client.sounds.SoundEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SoundEngine.class)
public abstract class SoundEngineMixin {

    @Inject(method = "loadLibrary", at = @At("HEAD"), cancellable = true)
    private void nexo$disableAudioInHeadlessMode(CallbackInfo ci) {
        ci.cancel();
    }

}
