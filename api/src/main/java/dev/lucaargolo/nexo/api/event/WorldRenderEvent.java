package dev.lucaargolo.nexo.api.event;

import dev.lucaargolo.nexo.api.render.Graphics3D;
import dev.lucaargolo.nexo.api.unit.world.WorldUnit;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;

import java.util.Objects;

public final class WorldRenderEvent implements Event<WorldUnit> {

    private final @NotNull WorldUnit world;
    private final @NotNull Graphics3D graphics;
    private final @NotNull Vector3d camera;
    private final float tickDelta;

    public WorldRenderEvent(@NotNull WorldUnit world, @NotNull Graphics3D graphics, @NotNull Vector3d camera, float tickDelta) {
        this.world = Objects.requireNonNull(world, "world");
        this.graphics = Objects.requireNonNull(graphics, "graphics");
        this.camera = new Vector3d(Objects.requireNonNull(camera, "camera"));
        this.tickDelta = tickDelta;
    }

    public @NotNull WorldUnit world() {
        return this.world;
    }

    public @NotNull Graphics3D graphics() {
        return this.graphics;
    }

    public @NotNull Vector3d camera() {
        return new Vector3d(this.camera);
    }

    public float tickDelta() {
        return this.tickDelta;
    }

    @Override
    public @NotNull WorldUnit value() {
        return this.world;
    }

    @Override
    public boolean cancelable() {
        return false;
    }

}
