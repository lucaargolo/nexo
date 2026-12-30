package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

/**
 * Loads Minecraft 1.20.5 – 1.21.1 JSON loot tables (item components, {@code loot_table} entry {@code value}
 * with inline tables, {@code set_item}, {@code set_components}/{@code copy_components}).
 */
public final class Minecraft1205LootLoader extends MinecraftLootLoader {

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
