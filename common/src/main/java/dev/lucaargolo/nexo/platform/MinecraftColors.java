package dev.lucaargolo.nexo.platform;

import dev.lucaargolo.nexo.api.util.Color;
import net.minecraft.ChatFormatting;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.material.MapColor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class MinecraftColors {

    private static final @NotNull Map<@NotNull String, @NotNull Color> COLORS = buildColors();

    private MinecraftColors() {}

    public static @Nullable Color resolve(@NotNull String id) {
        return COLORS.get(id);
    }

    private static @NotNull Map<@NotNull String, @NotNull Color> buildColors() {
        Map<String, Color> colors = new HashMap<>();
        for (ChatFormatting formatting : ChatFormatting.values()) {
            Integer rgb = formatting.getColor();
            if (formatting.isColor() && rgb != null) {
                colors.put(formatting.getName() + "_text", Color.ofRgb(rgb));
            }
        }
        for (DyeColor dye : DyeColor.values()) {
            String name = dye.getName();
            colors.put(name + "_dye", Color.ofRgb(dye.getTextureDiffuseColor()));
            colors.put(name + "_firework", Color.ofRgb(dye.getFireworkColor()));
            colors.put(name + "_sign", Color.ofRgb(dye.getTextColor()));
        }
        putMapColor(colors, "grass", MapColor.GRASS);
        putMapColor(colors, "sand", MapColor.SAND);
        putMapColor(colors, "wool", MapColor.WOOL);
        putMapColor(colors, "fire", MapColor.FIRE);
        putMapColor(colors, "ice", MapColor.ICE);
        putMapColor(colors, "metal", MapColor.METAL);
        putMapColor(colors, "plant", MapColor.PLANT);
        putMapColor(colors, "snow", MapColor.SNOW);
        putMapColor(colors, "clay", MapColor.CLAY);
        putMapColor(colors, "dirt", MapColor.DIRT);
        putMapColor(colors, "stone", MapColor.STONE);
        putMapColor(colors, "water", MapColor.WATER);
        putMapColor(colors, "wood", MapColor.WOOD);
        putMapColor(colors, "quartz", MapColor.QUARTZ);
        putMapColor(colors, "color_orange", MapColor.COLOR_ORANGE);
        putMapColor(colors, "color_magenta", MapColor.COLOR_MAGENTA);
        putMapColor(colors, "color_light_blue", MapColor.COLOR_LIGHT_BLUE);
        putMapColor(colors, "color_yellow", MapColor.COLOR_YELLOW);
        putMapColor(colors, "color_light_green", MapColor.COLOR_LIGHT_GREEN);
        putMapColor(colors, "color_pink", MapColor.COLOR_PINK);
        putMapColor(colors, "color_gray", MapColor.COLOR_GRAY);
        putMapColor(colors, "color_light_gray", MapColor.COLOR_LIGHT_GRAY);
        putMapColor(colors, "color_cyan", MapColor.COLOR_CYAN);
        putMapColor(colors, "color_purple", MapColor.COLOR_PURPLE);
        putMapColor(colors, "color_blue", MapColor.COLOR_BLUE);
        putMapColor(colors, "color_brown", MapColor.COLOR_BROWN);
        putMapColor(colors, "color_green", MapColor.COLOR_GREEN);
        putMapColor(colors, "color_red", MapColor.COLOR_RED);
        putMapColor(colors, "color_black", MapColor.COLOR_BLACK);
        putMapColor(colors, "gold", MapColor.GOLD);
        putMapColor(colors, "diamond", MapColor.DIAMOND);
        putMapColor(colors, "lapis", MapColor.LAPIS);
        putMapColor(colors, "emerald", MapColor.EMERALD);
        putMapColor(colors, "podzol", MapColor.PODZOL);
        putMapColor(colors, "nether", MapColor.NETHER);
        putMapColor(colors, "terracotta_white", MapColor.TERRACOTTA_WHITE);
        putMapColor(colors, "terracotta_orange", MapColor.TERRACOTTA_ORANGE);
        putMapColor(colors, "terracotta_magenta", MapColor.TERRACOTTA_MAGENTA);
        putMapColor(colors, "terracotta_light_blue", MapColor.TERRACOTTA_LIGHT_BLUE);
        putMapColor(colors, "terracotta_yellow", MapColor.TERRACOTTA_YELLOW);
        putMapColor(colors, "terracotta_light_green", MapColor.TERRACOTTA_LIGHT_GREEN);
        putMapColor(colors, "terracotta_pink", MapColor.TERRACOTTA_PINK);
        putMapColor(colors, "terracotta_gray", MapColor.TERRACOTTA_GRAY);
        putMapColor(colors, "terracotta_light_gray", MapColor.TERRACOTTA_LIGHT_GRAY);
        putMapColor(colors, "terracotta_cyan", MapColor.TERRACOTTA_CYAN);
        putMapColor(colors, "terracotta_purple", MapColor.TERRACOTTA_PURPLE);
        putMapColor(colors, "terracotta_blue", MapColor.TERRACOTTA_BLUE);
        putMapColor(colors, "terracotta_brown", MapColor.TERRACOTTA_BROWN);
        putMapColor(colors, "terracotta_green", MapColor.TERRACOTTA_GREEN);
        putMapColor(colors, "terracotta_red", MapColor.TERRACOTTA_RED);
        putMapColor(colors, "terracotta_black", MapColor.TERRACOTTA_BLACK);
        putMapColor(colors, "crimson_nylium", MapColor.CRIMSON_NYLIUM);
        putMapColor(colors, "crimson_stem", MapColor.CRIMSON_STEM);
        putMapColor(colors, "crimson_hyphae", MapColor.CRIMSON_HYPHAE);
        putMapColor(colors, "warped_nylium", MapColor.WARPED_NYLIUM);
        putMapColor(colors, "warped_stem", MapColor.WARPED_STEM);
        putMapColor(colors, "warped_hyphae", MapColor.WARPED_HYPHAE);
        putMapColor(colors, "warped_wart_block", MapColor.WARPED_WART_BLOCK);
        putMapColor(colors, "deepslate", MapColor.DEEPSLATE);
        putMapColor(colors, "raw_iron", MapColor.RAW_IRON);
        putMapColor(colors, "glow_lichen", MapColor.GLOW_LICHEN);
        return Map.copyOf(colors);
    }

    private static void putMapColor(@NotNull Map<@NotNull String, @NotNull Color> colors, @NotNull String name, @NotNull MapColor mapColor) {
        colors.put(name + "_map", Color.ofRgb(mapColor.col));
    }

}
