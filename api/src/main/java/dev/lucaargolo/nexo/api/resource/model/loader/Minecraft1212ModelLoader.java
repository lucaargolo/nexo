package dev.lucaargolo.nexo.api.resource.model.loader;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Loads Minecraft 1.21.2 – 1.21.5 JSON models (adds {@code elements[].light_emission}).
 *
 * <p>{@code light_emission} is accepted here and in later loaders, but ignored because the
 * game-independent vertex format has no per-vertex emission channel.</p>
 */
public final class Minecraft1212ModelLoader extends MinecraftModelLoader {

    @Override
    protected boolean supportsChain(@NotNull List<@NotNull JsonObject> chain) {
        return !hasLegacyOnlyHandDisplay(chain)
                && !hasNonStepAngle(chain)
                && !hasOutOfRangeAngle(chain)
                && !hasOnShelfTransform(chain)
                && !hasMultiAxisRotation(chain)
                && !hasObjectTexture(chain)
                && !hasShadeDirectionOverride(chain);
    }

}
