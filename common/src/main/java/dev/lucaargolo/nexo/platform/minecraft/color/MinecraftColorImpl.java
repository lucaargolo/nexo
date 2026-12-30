package dev.lucaargolo.nexo.platform.minecraft.color;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.platform.minecraft.color.MinecraftColor;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.item.MinecraftItems;
import dev.lucaargolo.nexo.api.util.Color;
import net.minecraft.world.item.DyeColor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.function.Function;

public final class MinecraftColorImpl implements MinecraftColor {

    private final @NotNull NexoMinecraft nexo;
    private final @NotNull DyeColor dyeColor;
    private final @NotNull Color color;
    private final @NotNull Color text;
    private final @NotNull Color firework;
    private final @NotNull Color map;
    private final @NotNull Function<MinecraftItems, Feature.@NotNull Identity<ItemBase>> dyeLookup;

    public MinecraftColorImpl(
            @NotNull NexoMinecraft nexo,
            @NotNull DyeColor dyeColor,
            @NotNull Function<MinecraftItems, Feature.@NotNull Identity<ItemBase>> dyeLookup
    ) {
        this.nexo = nexo;
        this.dyeColor = dyeColor;
        this.color = Color.ofRgb(dyeColor.getTextureDiffuseColor());
        this.text = Color.ofRgb(dyeColor.getTextColor());
        this.firework = Color.ofRgb(dyeColor.getFireworkColor());
        this.map = Color.ofRgb(dyeColor.getMapColor().col);
        this.dyeLookup = dyeLookup;
    }

    @Override
    public @NotNull Color color() {
        return this.color;
    }

    @Override
    public @NotNull Color text() {
        return this.text;
    }

    @Override
    public @NotNull Color firework() {
        return this.firework;
    }

    @Override
    public @NotNull Color map() {
        return this.map;
    }

    @Override
    public @NotNull String name() {
        return this.dyeColor.getName();
    }

    @Override
    public int id() {
        return this.dyeColor.getId();
    }

    @Override
    public @Nullable ItemBase dye() {
        return this.dyeLookup.apply(this.nexo.minecraft().items()).orElse(null);
    }

    @Override
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MinecraftColorImpl other)) {
            return false;
        }
        return this.dyeColor == other.dyeColor;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.dyeColor);
    }

    @Override
    public @NotNull String toString() {
        return "MinecraftColor[" + this.dyeColor.getName() + "]";
    }

}
