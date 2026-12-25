package dev.lucaargolo.nexo.mixin.particle;

import dev.lucaargolo.nexo.feature.particle.MinecraftParticle;
import dev.lucaargolo.nexo.particle.ClientMinecraftParticleHandler;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ParticleEngine.class)
public abstract class ParticleEngineMixin {

    @Inject(method = "createParticle", at = @At("HEAD"), cancellable = true)
    private void nexo$createParticle(
            ParticleOptions particleData,
            double x,
            double y,
            double z,
            double xSpeed,
            double ySpeed,
            double zSpeed,
            CallbackInfoReturnable<Particle> cir
    ) {
        if (particleData instanceof MinecraftParticle.NexoSimpleParticleType nexoType) {
            ClientMinecraftParticleHandler handler = ClientMinecraftParticleHandler.instance();
            if (handler != null) {
                handler.spawnFromMinecraft(nexoType.particle(), x, y, z, xSpeed, ySpeed, zSpeed);
            }
            cir.setReturnValue(null);
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void nexo$tickParticles(CallbackInfo ci) {
        ClientMinecraftParticleHandler handler = ClientMinecraftParticleHandler.instance();
        if (handler != null) {
            handler.tick();
        }
    }

    @Inject(method = "setLevel", at = @At("HEAD"))
    private void nexo$clearParticles(@Nullable ClientLevel level, CallbackInfo ci) {
        ClientMinecraftParticleHandler handler = ClientMinecraftParticleHandler.instance();
        if (handler != null) {
            handler.clear();
        }
    }

}
