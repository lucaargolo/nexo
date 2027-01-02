package dev.lucaargolo.nexo.api.feature.loot.loader;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1205LootLoader extends MinecraftLootLoader {

    public Minecraft1205LootLoader() {
        super(Format.V1_20_5);
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 3837 && platform.dataVersion() < 4080;
    }

}
