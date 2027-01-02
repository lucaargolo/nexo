package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1191Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1190Platform.Blocks blocks();

    @NotNull Minecraft1190Platform.Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Minecraft1190Platform.Entities entities();

    @NotNull Minecraft1190Platform.Sounds sounds();

    @NotNull Minecraft1190Platform.Particles particles();

    @NotNull Minecraft1190Platform.Loots loots();

    @NotNull Minecraft1190Platform.Biomes biomes();

    @NotNull Minecraft1190Platform.Decorations decorations();

    @NotNull Minecraft1190Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1190Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Minecraft1190Platform.Properties properties();

    @NotNull Minecraft1190Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Minecraft1190Platform.Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1180Platform.Languages languages();

    @NotNull Minecraft1190Platform.Tags tags();

    @NotNull Minecraft1180Platform.Keys keys();

    @NotNull Minecraft1170Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft1190Platform.ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull Minecraft1190Platform.ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft1180Platform.ImagesFont font();

        @NotNull ImagesGui gui();

        @NotNull Minecraft1190Platform.ImagesItem item();

        @NotNull Minecraft1150Platform.ImagesMap map();

        @NotNull Minecraft1170Platform.ImagesMisc misc();

        @NotNull Minecraft1190Platform.ImagesMobEffect mobEffect();

        @NotNull Minecraft1170Platform.ImagesModels models();

        @NotNull Minecraft1190Platform.ImagesPainting painting();

        @NotNull Minecraft1190Platform.ImagesParticle particle();

    }

    @ApiStatus.NonExtendable
    interface ImagesGui extends Minecraft1170Platform.ImagesGui {

        @Nullable Resource<Image> chatTags();

        @Nullable Resource<Image> reportButton();

    }

}
