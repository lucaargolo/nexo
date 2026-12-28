package dev.lucaargolo.nexo.api.platform.minecraft.color;

import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.util.Color;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface MinecraftColor {

    @NotNull String name();

    int id();

    @NotNull Color color();

    @NotNull Color text();

    @NotNull Color firework();

    @NotNull Color map();

    @Nullable ItemBase dye();

}
