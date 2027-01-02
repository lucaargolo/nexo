package dev.lucaargolo.nexo.api.feature.particle;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.packet.PacketReceiver;
import dev.lucaargolo.nexo.api.unit.particle.EmitterUnit;
import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;

import java.util.function.Consumer;

@ApiStatus.NonExtendable
public interface Particles {

    @NotNull Particles to(@NotNull PacketReceiver receiver);

    @Nullable ParticleUnit spawn(
            @NotNull Feature.Identity<? extends ParticleBase> particle,
            @NotNull Vector3d pos,
            @NotNull Vector3d velocity,
            int count,
            @NotNull Vector3d spread,
            boolean force,
            @Nullable Consumer<ParticleUnit> configurator
    );

    default @Nullable ParticleUnit spawn(@NotNull Feature.Identity<? extends ParticleBase> particle, @NotNull Vector3d pos, @NotNull Vector3d velocity) {
        return spawn(particle, pos, velocity, 1, new Vector3d(), false, null);
    }

    default @Nullable ParticleUnit spawn(@NotNull Feature.Identity<? extends ParticleBase> particle, @NotNull Vector3d pos) {
        return spawn(particle, pos, new Vector3d(), 1, new Vector3d(), false, null);
    }

    @Nullable EmitterUnit spawnEmitter(@NotNull Feature.Identity<? extends EmitterBase> emitter, @NotNull Vector3d pos, boolean force);

    default @Nullable EmitterUnit spawnEmitter(@NotNull Feature.Identity<? extends EmitterBase> emitter, @NotNull Vector3d pos) {
        return spawnEmitter(emitter, pos, false);
    }

    void clear();

}
