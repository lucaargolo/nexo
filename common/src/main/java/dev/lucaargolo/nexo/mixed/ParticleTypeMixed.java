package dev.lucaargolo.nexo.mixed;

import net.minecraft.core.particles.ParticleType;
import org.jetbrains.annotations.Nullable;

public interface ParticleTypeMixed {

    @Nullable ParticleType<?> nexo$getParticleType();

    void nexo$setParticleType(@Nullable ParticleType<?> type);

}
