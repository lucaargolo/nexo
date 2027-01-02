package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1205LootLoader extends MinecraftLootLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 3837 && platform.dataVersion() < 4080;
    }

    @Override
    protected boolean supportsTable(@NotNull JsonObject root) {
        return !has1212Features(root)
                && !hasStreamlinedKeys(root);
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
