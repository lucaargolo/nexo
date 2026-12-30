package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

/**
 * Loads Minecraft 1.9 – 1.13.2 JSON loot tables ({@code pools} with {@code item}/{@code empty}/{@code loot_table}
 * entries; no top-level {@code type}/{@code functions}, no composite or tag entries).
 */
public final class Minecraft19LootLoader extends MinecraftLootLoader {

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
