package dev.lucaargolo.nexo.api.resource.model.loader;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Loads Minecraft 1.21.6 – 1.21.8 JSON models (lifts the 22.5°-step restriction on single-axis
 * {@code rotation.angle} while keeping it within {@code [-45, 45]}).
 */
public final class Minecraft1216ModelLoader extends MinecraftModelLoader {

    @Override
    protected boolean supportsChain(@NotNull List<@NotNull JsonObject> chain) {
        return !hasLegacyOnlyHandDisplay(chain)
                && !hasOutOfRangeAngle(chain)
                && !hasOnShelfTransform(chain)
                && !hasMultiAxisRotation(chain)
                && !hasObjectTexture(chain)
                && !hasShadeDirectionOverride(chain);
    }

}
