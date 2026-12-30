package dev.lucaargolo.nexo.api.resource.model.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.util.Key;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Locale;

/**
 * Loads Minecraft 1.8 – 1.8.9 JSON models (single {@code thirdperson}/{@code firstperson} display keys,
 * 22.5°-step single-axis rotations, string textures).
 */
public final class Minecraft18ModelLoader extends MinecraftModelLoader {

    @Override
    protected boolean supportsChain(@NotNull List<@NotNull JsonObject> chain) {
        return !hasHandedDisplay(chain)
                && !hasGuiLight(chain)
                && !hasLightEmission(chain)
                && !hasNonStepAngle(chain)
                && !hasOutOfRangeAngle(chain)
                && !hasOnShelfTransform(chain)
                && !hasMultiAxisRotation(chain)
                && !hasObjectTexture(chain)
                && !hasShadeDirectionOverride(chain);
    }

    @Override
    protected boolean supportsGuiLight() {
        return false;
    }

    @Override
    protected @Nullable Key<Key.ModelTransform> resolveTransformKey(@NotNull Nexo nexo, @NotNull String name) {
        return switch (name.toLowerCase(Locale.ROOT)) {
            case "thirdperson" -> nexo.minecraft().modelTransforms().thirdpersonRighthand();
            case "firstperson" -> nexo.minecraft().modelTransforms().firstpersonRighthand();
            default -> baseModelTransformKey(nexo, name);
        };
    }

}
