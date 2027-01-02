package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1164Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1160Platform.Blocks blocks();

    @NotNull Minecraft1162Platform.Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Minecraft1162Platform.Entities entities();

    @NotNull Minecraft1162Platform.Sounds sounds();

    @NotNull Minecraft1160Platform.Particles particles();

    @NotNull Minecraft1162Platform.Loots loots();

    @NotNull Minecraft1160Platform.Biomes biomes();

    @NotNull Minecraft1160Platform.Decorations decorations();

    @NotNull Minecraft1162Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1160Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Minecraft1162Platform.Properties properties();

    @NotNull Minecraft1160Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Minecraft1162Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft1160Platform.Languages languages();

    @NotNull Minecraft1162Platform.Tags tags();

    @NotNull Minecraft1160Platform.Keys keys();

    @NotNull Minecraft1160Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft1160Platform.ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull Minecraft1162Platform.ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft1130Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull Minecraft1160Platform.ImagesItem item();

        @NotNull Minecraft1150Platform.ImagesMap map();

        @NotNull Minecraft1162Platform.ImagesMisc misc();

        @NotNull Minecraft1140Platform.ImagesMobEffect mobEffect();

        @NotNull Minecraft1160Platform.ImagesModels models();

        @NotNull Minecraft1140Platform.ImagesPainting painting();

        @NotNull Minecraft1160Platform.ImagesParticle particle();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui extends Minecraft1160Platform.ImagesGui {

        @Nullable Resource<Image> socialInteractions();

    }

}
