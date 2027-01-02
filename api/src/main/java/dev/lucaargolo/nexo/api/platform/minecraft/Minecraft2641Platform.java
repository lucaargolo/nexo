package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft2641Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft2640Platform.Blocks blocks();

    @NotNull Minecraft2640Platform.Items items();

    @NotNull Minecraft2640Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Minecraft2640Platform.Entities entities();

    @NotNull Minecraft2640Platform.Sounds sounds();

    @NotNull Minecraft2640Platform.Particles particles();

    @NotNull Minecraft2640Platform.Loots loots();

    @NotNull Minecraft2640Platform.Biomes biomes();

    @NotNull Minecraft2640Platform.Decorations decorations();

    @NotNull Minecraft2630Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft2630Platform.Commands commands();

    @NotNull Minecraft2640Platform.Data data();

    @NotNull Minecraft2620Platform.Attributes attributes();

    @NotNull Minecraft2640Platform.Properties properties();

    @NotNull Minecraft2640Platform.Shaders shaders();

    @NotNull Minecraft2640Platform.Images images();

    @NotNull Minecraft2640Platform.Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1211Platform.Languages languages();

    @NotNull Minecraft2640Platform.Tags tags();

    @NotNull Minecraft2610Platform.Keys keys();

    @NotNull Minecraft2640Platform.Colors colors();

}
