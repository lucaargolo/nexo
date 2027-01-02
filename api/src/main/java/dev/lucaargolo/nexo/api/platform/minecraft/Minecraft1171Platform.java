package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft1171Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1170Platform.Blocks blocks();

    @NotNull Minecraft1170Platform.Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Minecraft1170Platform.Entities entities();

    @NotNull Minecraft1170Platform.Sounds sounds();

    @NotNull Minecraft1170Platform.Particles particles();

    @NotNull Minecraft1170Platform.Loots loots();

    @NotNull Minecraft1170Platform.Biomes biomes();

    @NotNull Minecraft1170Platform.Decorations decorations();

    @NotNull Minecraft1162Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1170Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Minecraft1170Platform.Properties properties();

    @NotNull Minecraft1170Platform.Shaders shaders();

    @NotNull Minecraft1170Platform.Images images();

    @NotNull Minecraft1170Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft1170Platform.Languages languages();

    @NotNull Minecraft1170Platform.Tags tags();

    @NotNull Minecraft1170Platform.Keys keys();

    @NotNull Minecraft1170Platform.Colors colors();

}
