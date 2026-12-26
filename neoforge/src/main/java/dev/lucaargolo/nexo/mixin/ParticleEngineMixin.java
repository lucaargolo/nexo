package dev.lucaargolo.nexo.mixin;

import dev.lucaargolo.nexo.event.ParticleEngineEvent;
import dev.lucaargolo.nexo.feature.particle.MinecraftParticle;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import net.neoforged.neoforge.common.NeoForge;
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
            NeoForge.EVENT_BUS.post(new ParticleEngineEvent.Create(nexoType.particle(), x, y, z, xSpeed, ySpeed, zSpeed));
            cir.setReturnValue(null);
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void nexo$tickParticles(CallbackInfo ci) {
        NeoForge.EVENT_BUS.post(new ParticleEngineEvent.Tick());
    }

    @Inject(method = "setLevel", at = @At("HEAD"))
    private void nexo$clearParticles(@Nullable ClientLevel level, CallbackInfo ci) {
        NeoForge.EVENT_BUS.post(new ParticleEngineEvent.Clear());
    }

}
