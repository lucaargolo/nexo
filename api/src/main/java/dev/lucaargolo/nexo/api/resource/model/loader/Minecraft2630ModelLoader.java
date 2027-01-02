package dev.lucaargolo.nexo.api.resource.model.loader;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.render.Material;
import dev.lucaargolo.nexo.api.util.Orientation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class Minecraft2630ModelLoader extends MinecraftModelLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 5023;
    }

    @Override
    protected boolean supportsChain(@NotNull List<@NotNull JsonObject> chain) {
        return !hasLegacyOnlyHandDisplay(chain);
    }

    @Override
    protected @Nullable Vector3f parseNormalOverride(@NotNull JsonObject element) {
        if (!element.has("shade_direction_override")) {
            return super.parseNormalOverride(element);
        }
        JsonElement value = element.get("shade_direction_override");
        if (value.isJsonNull()) {
            return null;
        }
        String direction = value.getAsString();
        if (direction.isEmpty()) {
            return null;
        }
        Orientation orientation;
        try {
            orientation = Orientation.valueOf(direction.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw new JsonParseException("Unknown shade direction override: " + direction, e);
        }
        return new Vector3f(orientation.dx(), orientation.dy(), orientation.dz());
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
