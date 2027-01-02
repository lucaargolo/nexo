package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft1192Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1190Platform.Blocks blocks();

    @NotNull Minecraft1190Platform.Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Minecraft1190Platform.Entities entities();

    @NotNull Minecraft1190Platform.Sounds sounds();

    @NotNull Minecraft1190Platform.Particles particles();

    @NotNull Minecraft1190Platform.Loots loots();

    @NotNull Minecraft1190Platform.Biomes biomes();

    @NotNull Minecraft1190Platform.Decorations decorations();

    @NotNull Minecraft1190Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1190Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Minecraft1190Platform.Properties properties();

    @NotNull Minecraft1190Platform.Shaders shaders();

    @NotNull Minecraft1191Platform.Images images();

    @NotNull Minecraft1190Platform.Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1180Platform.Languages languages();

    @NotNull Minecraft1190Platform.Tags tags();

    @NotNull Minecraft1180Platform.Keys keys();

    @NotNull Minecraft1170Platform.Colors colors();

}
