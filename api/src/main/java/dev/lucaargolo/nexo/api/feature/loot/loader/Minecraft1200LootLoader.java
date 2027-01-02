package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1200LootLoader extends MinecraftLootLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 3463 && platform.dataVersion() < 3837;
    }

    @Override
    protected boolean supportsTable(@NotNull JsonObject root) {
        return !has1205Features(root)
                && !has1212Features(root)
                && !hasStreamlinedKeys(root);
    }

}
