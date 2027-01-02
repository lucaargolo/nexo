package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft132Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft131Platform.Blocks blocks();

    @NotNull Minecraft131Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Minecraft121Platform.Entities entities();

    @NotNull Minecraft131Platform.Sounds sounds();

    @NotNull Minecraft100Platform.Particles particles();

    @NotNull Minecraft131Platform.Loots loots();

    @NotNull Minecraft121Platform.Biomes biomes();

    @NotNull Minecraft100Platform.Decorations decorations();

    @NotNull Minecraft131Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft100Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft100Platform.Shaders shaders();

    @NotNull Minecraft131Platform.Images images();

    @NotNull Minecraft131Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft131Platform.Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft100Platform.Keys keys();

    @NotNull Minecraft100Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Commands extends Minecraft131Platform.Commands {

        @NotNull Feature.Identity<CommandBase> msg();

        @NotNull Feature.Identity<CommandBase> tell();

        @NotNull Feature.Identity<CommandBase> w();

    }

}
