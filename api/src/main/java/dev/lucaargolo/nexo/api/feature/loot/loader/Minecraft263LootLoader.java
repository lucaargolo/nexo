package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

/**
 * Loads Minecraft 26.3 – 26.4.1 JSON loot tables (adds streamlined {@code modifier} and {@code condition} keys
 * accepting single objects or lists alongside {@code functions}/{@code conditions}).
 */
public final class Minecraft263LootLoader extends MinecraftLootLoader {

    @Override
    protected boolean supportsTable(@NotNull JsonObject root) {
        return true;
    }

    @Override
    protected boolean supportsStreamlinedKeys() {
        return true;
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
