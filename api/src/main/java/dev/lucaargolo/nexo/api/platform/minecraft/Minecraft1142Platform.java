package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft1142Platform extends MinecraftPlatform.Versioned {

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

    @NotNull Minecraft1140Platform.Colors colors();

}
