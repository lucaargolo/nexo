package dev.lucaargolo.nexo.api.platform.minecraft.color;

import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Palette;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

@ApiStatus.NonExtendable
public interface MinecraftColors {

    @NotNull MinecraftColor white();

    @NotNull MinecraftColor orange();

    @NotNull MinecraftColor magenta();

    @NotNull MinecraftColor lightBlue();

    @NotNull MinecraftColor yellow();

    @NotNull MinecraftColor lime();

    @NotNull MinecraftColor pink();

    @NotNull MinecraftColor gray();

    @NotNull MinecraftColor lightGray();

    @NotNull MinecraftColor cyan();

    @NotNull MinecraftColor purple();

    @NotNull MinecraftColor blue();

    @NotNull MinecraftColor brown();

    @NotNull MinecraftColor green();

    @NotNull MinecraftColor red();

    @NotNull MinecraftColor black();

    @NotNull List<@NotNull MinecraftColor> all();

    @NotNull Palette palette();

    @Nullable MinecraftColor byName(@NotNull String name);

    @Nullable MinecraftColor byId(int id);

    @Nullable MinecraftColor fromDye(@Nullable ItemBase item);

    @NotNull MinecraftColor nearest(@NotNull Color target);

}
