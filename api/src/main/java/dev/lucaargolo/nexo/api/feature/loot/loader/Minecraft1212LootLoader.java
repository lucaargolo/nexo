package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

/**
 * Loads Minecraft 1.21.2 – 26.2.x JSON loot tables (adds {@code enchanted_count_increase} and {@code enchantment_active_check}).
 */
public final class Minecraft1212LootLoader extends MinecraftLootLoader {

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
