package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft1121Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1120Platform.Blocks blocks();

    @NotNull Minecraft1120Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Minecraft1120Platform.Entities entities();

    @NotNull Minecraft1120Platform.Sounds sounds();

    @NotNull Minecraft1110Platform.Particles particles();

    @NotNull Minecraft1120Platform.Loots loots();

    @NotNull Minecraft190Platform.Biomes biomes();

    @NotNull Minecraft1120Platform.Decorations decorations();

    @NotNull Minecraft1110Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1120Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1120Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Minecraft1120Platform.Images images();

    @NotNull Minecraft1120Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft1120Platform.Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft1120Platform.Keys keys();

    @NotNull Minecraft1120Platform.Colors colors();

}
