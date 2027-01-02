package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft151Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft150Platform.Blocks blocks();

    @NotNull Minecraft150Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Minecraft150Platform.Entities entities();

    @NotNull Minecraft146Platform.Sounds sounds();

    @NotNull Minecraft146Platform.Particles particles();

    @NotNull Minecraft150Platform.Loots loots();

    @NotNull Minecraft121Platform.Biomes biomes();

    @NotNull Minecraft100Platform.Decorations decorations();

    @NotNull Minecraft142Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft150Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft100Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft100Platform.Shaders shaders();

    @NotNull Minecraft150Platform.Images images();

    @NotNull Minecraft150Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft150Platform.Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft150Platform.Keys keys();

    @NotNull Minecraft146Platform.Colors colors();

}
