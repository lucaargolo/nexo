package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

/**
 * Loads Minecraft 1.20 – 1.20.4 JSON loot tables (adds {@code random_sequence}, {@code any_of}, and {@code all_of}).
 */
public final class Minecraft120LootLoader extends MinecraftLootLoader {

    @Override
    protected boolean supportsTable(@NotNull JsonObject root) {
        return !has1205Features(root)
                && !has1212Features(root)
                && !hasStreamlinedKeys(root);
    }

}
