package dev.lucaargolo.nexo.api.resource.model.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class Minecraft1152ModelLoader extends MinecraftModelLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 2227 && platform.dataVersion() < 4080;
    }

    @Override
    protected boolean supportsChain(@NotNull List<@NotNull JsonObject> chain) {
        return !hasLegacyOnlyHandDisplay(chain)
                && !hasLightEmission(chain)
                && !hasNonStepAngle(chain)
                && !hasOutOfRangeAngle(chain)
                && !hasOnShelfTransform(chain)
                && !hasMultiAxisRotation(chain)
                && !hasObjectTexture(chain)
                && !hasShadeDirectionOverride(chain);
    }

}
