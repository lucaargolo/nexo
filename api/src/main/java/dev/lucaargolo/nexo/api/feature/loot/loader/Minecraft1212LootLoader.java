package dev.lucaargolo.nexo.api.feature.loot.loader;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1212LootLoader extends MinecraftLootLoader {

    public Minecraft1212LootLoader() {
        super(Format.V1_21_2);
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 4080 && platform.dataVersion() < 5023;
    }

}
