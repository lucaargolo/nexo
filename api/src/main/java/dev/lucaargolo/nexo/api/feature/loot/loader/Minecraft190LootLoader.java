package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonObject;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft190LootLoader extends MinecraftLootLoader {

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() < 1952;
    }

    @Override
    protected boolean supportsTable(@NotNull JsonObject root) {
        return !has114Features(root)
                && !has117Features(root)
                && !has120Features(root)
                && !has1205Features(root)
                && !has1212Features(root)
                && !hasStreamlinedKeys(root);
    }

    @Override
    protected boolean supportsCompositeEntries() {
        return false;
    }

    @Override
    protected boolean supportsTagEntries() {
        return false;
    }

    @Override
    protected boolean supportsTopLevelFunctions() {
        return false;
    }

    @Override
    protected boolean supportsTableType() {
        return false;
    }

    @Override
    protected boolean supportsAnyAllOf() {
        return false;
    }

}
