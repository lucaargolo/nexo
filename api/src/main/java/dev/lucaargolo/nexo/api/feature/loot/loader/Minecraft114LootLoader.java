package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

/**
 * Loads Minecraft 1.14 – 1.16.5 JSON loot tables (adds top-level {@code type}/{@code functions},
 * {@code tag} & composite entries, {@code inverted}/{@code alternative}, {@code limit_count}, {@code binomial}).
 */
public final class Minecraft114LootLoader extends MinecraftLootLoader {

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
