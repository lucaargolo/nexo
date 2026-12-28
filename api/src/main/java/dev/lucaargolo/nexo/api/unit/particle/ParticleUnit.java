package dev.lucaargolo.nexo.api.unit.particle;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.DataProvider;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.role.Role;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import dev.lucaargolo.nexo.api.util.Color;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3d;
import org.joml.Vector3f;

import java.util.List;

@ApiStatus.NonExtendable
public abstract class ParticleUnit extends Unit<ParticleBase> implements DataProvider<ParticleUnit> {

    @ApiStatus.Internal
    protected ParticleUnit(@NotNull Nexo nexo, @NotNull ParticleBase feature, @Nullable Role role) {
        super(nexo, feature, role);
    }

    public abstract @Nullable WorldUnit world();

    public abstract @NotNull Vector3d position();

    public abstract void position(@NotNull Vector3d position);

    public abstract @NotNull Vector3d prevPosition();

    public @NotNull Vector3d renderPosition(float partialTick) {
        Vector3d prev = prevPosition();
        Vector3d curr = position();
        return new Vector3d(
                prev.x + (curr.x - prev.x) * partialTick,
                prev.y + (curr.y - prev.y) * partialTick,
                prev.z + (curr.z - prev.z) * partialTick
        );
    }

    public abstract @NotNull Vector3d velocity();

    public abstract void velocity(@NotNull Vector3d velocity);

    public abstract @NotNull Vector3f rotation();

    public abstract void rotation(@NotNull Vector3f rotation);

    public abstract @NotNull Vector3f angularVelocity();

    public abstract void angularVelocity(@NotNull Vector3f angularVelocity);

    public abstract @NotNull Vector3f scale();

    public abstract void scale(@NotNull Vector3f scale);

    public float size() {
        return scale().x;
    }

    public void size(float size) {
        scale(new Vector3f(size, size, size));
    }

    public abstract @NotNull Color color();

    public abstract void color(@NotNull Color color);

    public abstract int age();

    public abstract int lifetime();

    public abstract void lifetime(int lifetime);

    public float progress() {
        int life = lifetime();
        if (life <= 0) {
            return 1.0F;
        }
        return Math.clamp((age() + partialTick()) / (float) life, 0.0F, 1.0F);
    }

    public abstract float partialTick();

    public abstract long seed();

    public abstract boolean alive();

    public abstract void remove();

    public abstract boolean collided();

    public abstract @NotNull List<@NotNull TrailPoint> trail();

    public record TrailPoint(@NotNull Vector3d position, float width, @NotNull Color color, int age) {

    }

}
