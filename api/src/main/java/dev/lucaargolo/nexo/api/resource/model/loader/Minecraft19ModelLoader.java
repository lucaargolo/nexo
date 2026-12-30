package dev.lucaargolo.nexo.api.resource.model.loader;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Loads Minecraft 1.9 – 1.15.1 JSON models (adds left/right hand display transforms).
 */
public final class Minecraft19ModelLoader extends MinecraftModelLoader {

    @Override
    protected boolean supportsChain(@NotNull List<@NotNull JsonObject> chain) {
        return !hasLegacyOnlyHandDisplay(chain)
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

}
