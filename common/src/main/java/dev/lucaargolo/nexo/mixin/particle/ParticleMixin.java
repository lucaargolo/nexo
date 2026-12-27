package dev.lucaargolo.nexo.mixin.particle;

import dev.lucaargolo.nexo.mixed.ParticleTypeMixed;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.particles.ParticleType;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Particle.class)
public abstract class ParticleMixin implements ParticleTypeMixed {

    @Unique
    private @Nullable ParticleType<?> nexo$particleType;

    @Override
    public @Nullable ParticleType<?> nexo$getParticleType() {
        return this.nexo$particleType;
    }

    @Override
    public void nexo$setParticleType(@Nullable ParticleType<?> type) {
        this.nexo$particleType = type;
    }

}
