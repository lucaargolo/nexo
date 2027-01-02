package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft1201Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1200Platform.Blocks blocks();

    @NotNull Minecraft1200Platform.Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Minecraft1194Platform.Entities entities();

    @NotNull Minecraft1200Platform.Sounds sounds();

    @NotNull Minecraft1200Platform.Particles particles();

    @NotNull Minecraft1200Platform.Loots loots();

    @NotNull Minecraft1200Platform.Biomes biomes();

    @NotNull Minecraft1194Platform.Decorations decorations();

    @NotNull Minecraft1200Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1200Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Minecraft1200Platform.Properties properties();

    @NotNull Minecraft1200Platform.Shaders shaders();

    @NotNull Minecraft1200Platform.Images images();

    @NotNull Minecraft1200Platform.Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1193Platform.Languages languages();

    @NotNull Minecraft1200Platform.Tags tags();

    @NotNull Minecraft1180Platform.Keys keys();

    @NotNull Minecraft1170Platform.Colors colors();

}
