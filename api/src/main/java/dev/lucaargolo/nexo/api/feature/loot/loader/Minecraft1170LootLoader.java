package dev.lucaargolo.nexo.api.feature.loot.loader;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft1170LootLoader extends MinecraftLootLoader {

    public Minecraft1170LootLoader() {
        super(Format.V1_17);
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() >= 2724 && platform.dataVersion() < 3463;
    }

}
