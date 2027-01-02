package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.language.Language;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1211Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1205Platform.Blocks blocks();

    @NotNull Minecraft1210Platform.Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Minecraft1205Platform.Entities entities();

    @NotNull Minecraft1210Platform.Sounds sounds();

    @NotNull Minecraft1205Platform.Particles particles();

    @NotNull Minecraft1205Platform.Loots loots();

    @NotNull Minecraft1200Platform.Biomes biomes();

    @NotNull Minecraft1210Platform.Decorations decorations();

    @NotNull Minecraft1210Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1205Platform.Commands commands();

    @NotNull Minecraft1210Platform.Data data();

    @NotNull Minecraft1210Platform.Attributes attributes();

    @NotNull Minecraft1205Platform.Properties properties();

    @NotNull Minecraft1210Platform.Shaders shaders();

    @NotNull Minecraft1210Platform.Images images();

    @NotNull Minecraft1210Platform.Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Languages languages();

    @NotNull Minecraft1210Platform.Tags tags();

    @NotNull Minecraft1180Platform.Keys keys();

    @NotNull Minecraft1170Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Languages extends Minecraft1193Platform.Languages {

        @Nullable Resource<Language> enUs();

    }

}
