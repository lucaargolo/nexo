package dev.lucaargolo.nexo.api.resource.model.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class Minecraft180ModelLoader extends MinecraftModelLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() < 169;
    }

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

}
