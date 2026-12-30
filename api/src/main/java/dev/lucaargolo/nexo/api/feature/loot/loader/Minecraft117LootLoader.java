package dev.lucaargolo.nexo.api.feature.loot.loader;

import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

/**
 * Loads Minecraft 1.17 – 1.19.4 JSON loot tables (formalized number providers, {@code set_count.add}, {@code value_check}, {@code set_potion}).
 */
public final class Minecraft117LootLoader extends MinecraftLootLoader {

    @Override
    protected boolean supportsTable(@NotNull JsonObject root) {
        return !has120Features(root)
                && !has1205Features(root)
                && !has1212Features(root)
                && !hasStreamlinedKeys(root);
    }

    @Override
    protected boolean supportsAnyAllOf() {
        return false;
    }

}
