package dev.lucaargolo.nexo.api.platform.minecraft.tool;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftTools {

    @NotNull MinecraftTool pickaxe();

    @NotNull MinecraftTool axe();

    @NotNull MinecraftTool shovel();

    @NotNull MinecraftTool hoe();

    enum Tier {
        WOOD,
        STONE,
        IRON,
        DIAMOND,
        NETHERITE
    }

}
