package dev.lucaargolo.nexo.api.resource.model.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

import java.util.List;

/**
 * Loads Minecraft 1.21.11 JSON models (adds multi-axis Euler element rotations {@code x}/{@code y}/{@code z}
 * and lifts the {@code [-45, 45]} range restriction on single-axis rotations).
 */
public final class Minecraft12111ModelLoader extends MinecraftModelLoader {

    @Override
    protected boolean supportsChain(@NotNull List<@NotNull JsonObject> chain) {
        return !hasLegacyOnlyHandDisplay(chain)
                && !hasObjectTexture(chain)
                && !hasShadeDirectionOverride(chain);
    }

    @Override
    protected @NotNull Matrix4f parseRotation(@NotNull JsonObject element) {
        return parseMultiAxisRotation(element);
    }

    @Override
    protected @Nullable Key<Key.ModelTransform> resolveTransformKey(@NotNull Nexo nexo, @NotNull String name) {
        if ("on_shelf".equalsIgnoreCase(name)) {
            return nexo.minecraft().modelTransforms().onShelf();
        }
        return baseModelTransformKey(nexo, name);
    }

}
