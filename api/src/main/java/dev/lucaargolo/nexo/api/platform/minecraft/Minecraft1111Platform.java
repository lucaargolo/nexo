package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1111Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1110Platform.Blocks blocks();

    @NotNull Minecraft1110Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft131Platform.ItemCategories itemCategories();

    @NotNull Minecraft1110Platform.Entities entities();

    @NotNull Minecraft1110Platform.Sounds sounds();

    @NotNull Minecraft1110Platform.Particles particles();

    @NotNull Minecraft1110Platform.Loots loots();

    @NotNull Minecraft190Platform.Biomes biomes();

    @NotNull Minecraft1102Platform.Decorations decorations();

    @NotNull Minecraft1110Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1110Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft191Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft1110Platform.Languages languages();

    @NotNull Minecraft100Platform.Tags tags();

    @NotNull Minecraft190Platform.Keys keys();

    @NotNull Minecraft190Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft1110Platform.ImagesBlock block();

        @NotNull Minecraft161Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull Minecraft1110Platform.ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft161Platform.ImagesFont font();

        @NotNull Minecraft1110Platform.ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft161Platform.ImagesMap map();

        @NotNull Minecraft180Platform.ImagesMisc misc();

        @NotNull Minecraft161Platform.ImagesModels models();

        @NotNull Minecraft161Platform.ImagesPainting painting();

        @NotNull Minecraft161Platform.ImagesParticle particle();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull Minecraft1110Platform.ModelsBlock block();

        @NotNull ModelsItem item();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem extends Minecraft1110Platform.ImagesItem {

        @Nullable Resource<Image> ironNugget();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft1110Platform.ModelsItem {

        @Nullable Resource<Model> ironNugget();

    }

}
