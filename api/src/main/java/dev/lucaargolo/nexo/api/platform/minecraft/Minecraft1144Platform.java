package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.util.Color;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1144Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1140Platform.Blocks blocks();

    @NotNull Minecraft1140Platform.Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Minecraft1140Platform.Entities entities();

    @NotNull Minecraft1140Platform.Sounds sounds();

    @NotNull Minecraft1140Platform.Particles particles();

    @NotNull Minecraft1140Platform.Loots loots();

    @NotNull Minecraft1140Platform.Biomes biomes();

    @NotNull Minecraft1140Platform.Decorations decorations();

    @NotNull Minecraft1140Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1140Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Minecraft1140Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Minecraft1140Platform.Images images();

    @NotNull Minecraft1140Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft1140Platform.Languages languages();

    @NotNull Minecraft1140Platform.Tags tags();

    @NotNull Minecraft1140Platform.Keys keys();

    @NotNull Colors colors();

    @ApiStatus.NonExtendable
    interface Colors {

        @NotNull Minecraft1130Platform.ColorsDye dye();

        @NotNull Minecraft1130Platform.ColorsFirework firework();

        @NotNull ColorsMap map();

        @NotNull Minecraft1140Platform.ColorsSign sign();

        @NotNull Minecraft100Platform.ColorsText text();

    }

    @ApiStatus.NonExtendable
    interface ColorsMap {

        @Nullable Color clay();

        @Nullable Color colorBlack();

        @Nullable Color colorBlue();

        @Nullable Color colorBrown();

        @Nullable Color colorCyan();

        @Nullable Color colorGray();

        @Nullable Color colorGreen();

        @Nullable Color colorLightBlue();

        @Nullable Color colorLightGray();

        @Nullable Color colorLightGreen();

        @Nullable Color colorMagenta();

        @Nullable Color colorOrange();

        @Nullable Color colorPink();

        @Nullable Color colorPurple();

        @Nullable Color colorRed();

        @Nullable Color colorYellow();

        @Nullable Color diamond();

        @Nullable Color dirt();

        @Nullable Color emerald();

        @Nullable Color fire();

        @Nullable Color gold();

        @Nullable Color grass();

        @Nullable Color ice();

        @Nullable Color lapis();

        @Nullable Color metal();

        @Nullable Color nether();

        @Nullable Color plant();

        @Nullable Color podzol();

        @Nullable Color quartz();

        @Nullable Color sand();

        @Nullable Color snow();

        @Nullable Color stone();

        @Nullable Color terracottaBlack();

        @Nullable Color terracottaBlue();

        @Nullable Color terracottaBrown();

        @Nullable Color terracottaCyan();

        @Nullable Color terracottaGray();

        @Nullable Color terracottaGreen();

        @Nullable Color terracottaLightBlue();

        @Nullable Color terracottaLightGray();

        @Nullable Color terracottaLightGreen();

        @Nullable Color terracottaMagenta();

        @Nullable Color terracottaOrange();

        @Nullable Color terracottaPink();

        @Nullable Color terracottaPurple();

        @Nullable Color terracottaRed();

        @Nullable Color terracottaWhite();

        @Nullable Color terracottaYellow();

        @Nullable Color water();

        @Nullable Color wood();

        @Nullable Color wool();

    }

}
