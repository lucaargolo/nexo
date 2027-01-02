package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft1101Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft190Platform.Blocks blocks();

    @NotNull Minecraft1100Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Minecraft190Platform.Entities entities();

    @NotNull Minecraft1100Platform.Sounds sounds();

    @NotNull Minecraft1100Platform.Particles particles();

    @NotNull Minecraft1100Platform.Loots loots();

    @NotNull Minecraft190Platform.Biomes biomes();

    @NotNull Minecraft1100Platform.Decorations decorations();

    @NotNull Minecraft1100Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1100Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft191Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Minecraft1100Platform.Images images();

    @NotNull Minecraft1100Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft1100Platform.Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft190Platform.Keys keys();

    @NotNull Minecraft190Platform.Colors colors();

}
