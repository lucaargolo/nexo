package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.language.Language;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1710Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft172Platform.Blocks blocks();

    @NotNull Minecraft172Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Minecraft172Platform.Entities entities();

    @NotNull Minecraft172Platform.Sounds sounds();

    @NotNull Minecraft172Platform.Particles particles();

    @NotNull Minecraft172Platform.Loots loots();

    @NotNull Minecraft172Platform.Biomes biomes();

    @NotNull Minecraft172Platform.Decorations decorations();

    @NotNull Minecraft142Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft172Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft172Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft174Platform.Shaders shaders();

    @NotNull Minecraft174Platform.Images images();

    @NotNull Minecraft172Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft172Platform.Keys keys();

    @NotNull Minecraft172Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Languages extends Minecraft174Platform.Languages {

        @Nullable Resource<Language> azAz();

    }

}
