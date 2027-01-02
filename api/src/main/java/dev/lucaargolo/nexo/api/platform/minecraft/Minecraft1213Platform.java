package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft1213Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1212Platform.Blocks blocks();

    @NotNull Minecraft1212Platform.Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Minecraft1212Platform.Entities entities();

    @NotNull Minecraft1212Platform.Sounds sounds();

    @NotNull Minecraft1212Platform.Particles particles();

    @NotNull Minecraft1212Platform.Loots loots();

    @NotNull Minecraft1200Platform.Biomes biomes();

    @NotNull Minecraft1212Platform.Decorations decorations();

    @NotNull Minecraft1210Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1212Platform.Commands commands();

    @NotNull Minecraft1212Platform.Data data();

    @NotNull Minecraft1212Platform.Attributes attributes();

    @NotNull Minecraft1212Platform.Properties properties();

    @NotNull Minecraft1212Platform.Shaders shaders();

    @NotNull Minecraft1212Platform.Images images();

    @NotNull Minecraft1212Platform.Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1193Platform.Languages languages();

    @NotNull Minecraft1212Platform.Tags tags();

    @NotNull Minecraft1180Platform.Keys keys();

    @NotNull Minecraft1170Platform.Colors colors();

}
