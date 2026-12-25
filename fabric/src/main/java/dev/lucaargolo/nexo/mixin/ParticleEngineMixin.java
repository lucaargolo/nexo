package dev.lucaargolo.nexo.mixin;

import dev.lucaargolo.nexo.particle.ClientMinecraftParticleHandler;
import net.minecraft.client.Camera;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.renderer.LightTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ParticleEngine.class)
public abstract class ParticleEngineMixin {

    @Inject(method = "render", at = @At("TAIL"))
    private void nexo$renderParticles(LightTexture lightTexture, Camera camera, float partialTick, CallbackInfo ci) {
        ClientMinecraftParticleHandler handler = ClientMinecraftParticleHandler.instance();
        if (handler != null) {
            handler.render(camera, partialTick);
        }
    }

}
