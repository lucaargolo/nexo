package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft181Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft180Platform.Blocks blocks();

    @NotNull Minecraft180Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Minecraft180Platform.Entities entities();

    @NotNull Minecraft180Platform.Sounds sounds();

    @NotNull Minecraft180Platform.Particles particles();

    @NotNull Minecraft180Platform.Loots loots();

    @NotNull Minecraft180Platform.Biomes biomes();

    @NotNull Minecraft172Platform.Decorations decorations();

    @NotNull Minecraft180Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft180Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft172Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Minecraft180Platform.Images images();

    @NotNull Minecraft180Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft180Platform.Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft180Platform.Keys keys();

    @NotNull Minecraft172Platform.Colors colors();

}
