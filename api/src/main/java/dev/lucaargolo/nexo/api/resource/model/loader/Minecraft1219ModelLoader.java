package dev.lucaargolo.nexo.api.resource.model.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class Minecraft1219ModelLoader extends MinecraftModelLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 4554 && platform.dataVersion() < 4671;
    }

    @Override
    protected boolean supportsChain(@NotNull List<@NotNull JsonObject> chain) {
        return !hasLegacyOnlyHandDisplay(chain)
                && !hasOutOfRangeAngle(chain)
                && !hasMultiAxisRotation(chain)
                && !hasObjectTexture(chain)
                && !hasShadeDirectionOverride(chain);
    }

}
