package dev.lucaargolo.nexo.api.render;

import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import org.joml.Vector3f;

import java.util.Map;

@FunctionalInterface
public interface Renderer<G extends Graphics2D, U> {

    void render(@NotNull U u, @NotNull G g);

    default @NotNull Map<@NotNull String, @NotNull Material<?>> materials() {
        return Map.of();
    }

    default @Nullable Material<?> material(@NotNull String name) {
        return materials().get(name);
    }

    default @NotNull Transform transform(@NotNull Key<Key.ModelTransform> key) {
        return new Transform(new Vector3f(), new Vector3f(), new Vector3f(1.0F, 1.0F, 1.0F));
    }

    default boolean resolved() {
        return true;
    }

    default boolean shaded() {
        return true;
    }

    default @Nullable Vector3f light(@NotNull Key<Key.ModelLight> key) {
        return null;
    }

}
