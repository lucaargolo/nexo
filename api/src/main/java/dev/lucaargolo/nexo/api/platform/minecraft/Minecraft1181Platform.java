package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft1181Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1170Platform.Blocks blocks();

    @NotNull Minecraft1180Platform.Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Minecraft1170Platform.Entities entities();

    @NotNull Minecraft1180Platform.Sounds sounds();

    @NotNull Minecraft1180Platform.Particles particles();

    @NotNull Minecraft1170Platform.Loots loots();

    @NotNull Minecraft1180Platform.Biomes biomes();

    @NotNull Minecraft1180Platform.Decorations decorations();

    @NotNull Minecraft1162Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1180Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Minecraft1170Platform.Properties properties();

    @NotNull Minecraft1170Platform.Shaders shaders();

    @NotNull Minecraft1180Platform.Images images();

    @NotNull Minecraft1180Platform.Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1180Platform.Languages languages();

    @NotNull Minecraft1180Platform.Tags tags();

    @NotNull Minecraft1180Platform.Keys keys();

    @NotNull Minecraft1170Platform.Colors colors();

}
