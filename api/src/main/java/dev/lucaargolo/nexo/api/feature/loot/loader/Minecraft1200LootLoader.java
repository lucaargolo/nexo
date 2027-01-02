package dev.lucaargolo.nexo.api.feature.loot.loader;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1200LootLoader extends MinecraftLootLoader {

    public Minecraft1200LootLoader() {
        super(Format.V1_20);
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 3463 && platform.dataVersion() < 3837;
    }

}
