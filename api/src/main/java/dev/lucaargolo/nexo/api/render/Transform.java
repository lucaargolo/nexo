package dev.lucaargolo.nexo.api.render;

import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import java.util.Objects;

public record Transform(
        @NotNull Vector3f rotation,
        @NotNull Vector3f translation,
        @NotNull Vector3f scale
) {

    public Transform {
        rotation = new Vector3f(Objects.requireNonNull(rotation, "rotation"));
        translation = new Vector3f(Objects.requireNonNull(translation, "translation"));
        scale = new Vector3f(Objects.requireNonNull(scale, "scale"));
    }

    @Override
    public @NotNull Vector3f rotation() {
        return new Vector3f(rotation);
    }

    @Override
    public @NotNull Vector3f translation() {
        return new Vector3f(translation);
    }

    @Override
    public @NotNull Vector3f scale() {
        return new Vector3f(scale);
    }
}