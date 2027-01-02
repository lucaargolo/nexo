package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft164Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft161Platform.Blocks blocks();

    @NotNull Minecraft161Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Minecraft161Platform.Entities entities();

    @NotNull Minecraft161Platform.Sounds sounds();

    @NotNull Minecraft146Platform.Particles particles();

    @NotNull Minecraft161Platform.Loots loots();

    @NotNull Minecraft121Platform.Biomes biomes();

    @NotNull Minecraft100Platform.Decorations decorations();

    @NotNull Minecraft142Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft100Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft100Platform.Shaders shaders();

    @NotNull Minecraft161Platform.Images images();

    @NotNull Minecraft161Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft161Platform.Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft150Platform.Keys keys();

    @NotNull Minecraft146Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft161Platform.Commands {

        @NotNull Feature.Identity<CommandBase> setidletimeout();

    }

}
