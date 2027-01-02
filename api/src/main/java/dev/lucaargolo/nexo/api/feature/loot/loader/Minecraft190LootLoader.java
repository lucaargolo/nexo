package dev.lucaargolo.nexo.api.feature.loot.loader;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.NotNull;

public final class Minecraft190LootLoader extends MinecraftLootLoader {

    public Minecraft190LootLoader() {
        super(Format.V1_9);
    }

    @Override
    public boolean supports(@NotNull MinecraftPlatform.Versioned platform) {
        return platform.dataVersion() < 1952;
    }

}
