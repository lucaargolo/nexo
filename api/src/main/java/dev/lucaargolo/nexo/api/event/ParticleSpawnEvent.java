package dev.lucaargolo.nexo.api.event;

import dev.lucaargolo.nexo.api.unit.particle.ParticleUnit;
import dev.lucaargolo.nexo.api.util.Color;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;

import java.util.Objects;

public final class ParticleSpawnEvent implements Event<ParticleUnit> {

    private final @NotNull ParticleUnit particle;

    public ParticleSpawnEvent(@NotNull ParticleUnit particle) {
        this.particle = Objects.requireNonNull(particle, "particle");
    }

    public @NotNull ParticleUnit particle() {
        return particle;
    }

    @Override
    public @NotNull ParticleUnit value() {
        return particle;
    }

    @Override
    public boolean cancelable() {
        return true;
    }

    public @NotNull Vector3d position() {
        return particle.position();
    }

    public void position(@NotNull Vector3d position) {
        particle.position(Objects.requireNonNull(position, "position"));
    }

    public @NotNull Vector3d velocity() {
        return particle.velocity();
    }

    public void velocity(@NotNull Vector3d velocity) {
        particle.velocity(Objects.requireNonNull(velocity, "velocity"));
    }

    public float size() {
        return particle.size();
    }

    public void size(float size) {
        particle.size(Math.max(0.0F, size));
    }

    public @NotNull Color color() {
        return particle.color();
    }

    public void color(@NotNull Color color) {
        particle.color(Objects.requireNonNull(color, "color"));
    }

    public int lifetime() {
        return particle.lifetime();
    }

    public void lifetime(int lifetime) {
        particle.lifetime(Math.max(1, lifetime));
    }

}
