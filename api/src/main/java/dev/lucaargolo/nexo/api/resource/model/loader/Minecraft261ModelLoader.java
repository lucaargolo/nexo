package dev.lucaargolo.nexo.api.resource.model.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

import java.util.List;
import java.util.Map;

/**
 * Loads Minecraft 26.1 – 26.2 JSON models (adds {@code {"sprite": "...", "force_translucent": true}} texture objects).
 */
public final class Minecraft261ModelLoader extends MinecraftModelLoader {

    @Override
    protected boolean supportsChain(@NotNull List<@NotNull JsonObject> chain) {
        return !hasLegacyOnlyHandDisplay(chain)
                && !hasShadeDirectionOverride(chain);
    }

    @Override
    protected void parseMaterials(@NotNull Nexo nexo, @NotNull List<@NotNull JsonObject> chain, @NotNull Map<@NotNull String, @NotNull Material<?>> materials) {
        parseObjectMaterials(nexo, chain, materials);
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
