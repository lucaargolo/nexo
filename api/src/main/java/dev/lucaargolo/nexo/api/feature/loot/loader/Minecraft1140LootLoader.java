package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1140LootLoader extends MinecraftLootLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 1952 && platform.dataVersion() < 2724;
    }

    @Override
    protected boolean supportsTable(@NotNull JsonObject root) {
        return !has117Features(root)
                && !has120Features(root)
                && !has1205Features(root)
                && !has1212Features(root)
                && !hasStreamlinedKeys(root);
    }

    @Override
    protected boolean supportsAnyAllOf() {
        return false;
    }

}
