package dev.lucaargolo.nexo.api.resource.model.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.render.Material;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

import java.util.List;
import java.util.Map;

public final class Minecraft2610ModelLoader extends MinecraftModelLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 4786 && platform.dataVersion() < 5023;
    }

    @Override
    protected boolean supportsChain(@NotNull List<@NotNull JsonObject> chain) {
        return !hasLegacyOnlyHandDisplay(chain)
                && !hasShadeDirectionOverride(chain);
    }

    @Override
    protected void parseMaterials(
            @NotNull Nexo nexo,
            @NotNull MinecraftPlatform.Versioned platform,
            @NotNull List<@NotNull JsonObject> chain,
            @NotNull Map<@NotNull String, @NotNull Material<?>> materials
    ) {
        parseObjectMaterials(nexo, platform, chain, materials);
    }

    @Override
    protected @NotNull Matrix4f parseRotation(@NotNull JsonObject element) {
        return parseMultiAxisRotation(element);
    }

}
