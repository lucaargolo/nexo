package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1212LootLoader extends MinecraftLootLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 4080 && platform.dataVersion() < 5023;
    }

    @Override
    protected boolean supportsTable(@NotNull JsonObject root) {
        return !hasStreamlinedKeys(root);
    }

    @Override
    protected boolean supportsInlineLootTableValue() {
        return true;
    }

    @Override
    protected boolean supportsSetItemFunction() {
        return true;
    }

}
