package dev.lucaargolo.nexo.mixin.particle;

import dev.lucaargolo.nexo.mixed.ParticleTypeMixed;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ParticleEngine.class)
public abstract class ParticleEngineTypeMixin {

    @Inject(method = "createParticle", at = @At("RETURN"))
    private void nexo$recordParticleType(
            ParticleOptions particleData,
            double x,
            double y,
            double z,
            double xSpeed,
            double ySpeed,
            double zSpeed,
            CallbackInfoReturnable<Particle> cir
    ) {
        Particle particle = cir.getReturnValue();
        if (particle != null) {
            ((ParticleTypeMixed) particle).nexo$setParticleType(particleData.getType());
        }
    }

}
