package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Minecraft1217Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1216Platform.Blocks blocks();

    @NotNull Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Minecraft1216Platform.Entities entities();

    @NotNull Sounds sounds();

    @NotNull Minecraft1215Platform.Particles particles();

    @NotNull Minecraft1216Platform.Loots loots();

    @NotNull Minecraft1214Platform.Biomes biomes();

    @NotNull Minecraft1215Platform.Decorations decorations();

    @NotNull Minecraft1210Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1216Platform.Commands commands();

    @NotNull Minecraft1215Platform.Data data();

    @NotNull Minecraft1216Platform.Attributes attributes();

    @NotNull Minecraft1216Platform.Properties properties();

    @NotNull Minecraft1216Platform.Shaders shaders();

    @NotNull Images images();

    @NotNull Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1193Platform.Languages languages();

    @NotNull Minecraft1216Platform.Tags tags();

    @NotNull Minecraft1216Platform.Keys keys();

    @NotNull Minecraft1170Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Sounds {

        @NotNull Minecraft1160Platform.SoundsAmbient ambient();

        @NotNull Minecraft1216Platform.SoundsBlock block();

        @NotNull Minecraft190Platform.SoundsEnchant enchant();

        @NotNull Minecraft1216Platform.SoundsEntity entity();

        @NotNull Minecraft1205Platform.SoundsEvent event();

        @NotNull Minecraft1216Platform.SoundsItem item();

        @NotNull Minecraft1200Platform.SoundsMusic music();

        @NotNull SoundsMusicDisc musicDisc();

        @NotNull Minecraft1160Platform.SoundsParticle particle();

        @NotNull Minecraft1212Platform.SoundsUi ui();

        @NotNull Minecraft190Platform.SoundsWeather weather();

        @NotNull Feature.Identity<SoundBase> intentionallyEmpty();

    }

    @ApiStatus.NonExtendable
    interface Images {

        @NotNull Minecraft1216Platform.ImagesBlock block();

        @NotNull Minecraft1215Platform.ImagesColormap colormap();

        @NotNull Minecraft174Platform.ImagesEffect effect();

        @NotNull Minecraft1216Platform.ImagesEntity entity();

        @NotNull Minecraft161Platform.ImagesEnvironment environment();

        @NotNull Minecraft1200Platform.ImagesFont font();

        @NotNull Minecraft1216Platform.ImagesGui gui();

        @NotNull ImagesItem item();

        @NotNull Minecraft1205Platform.ImagesMap map();

        @NotNull Minecraft1215Platform.ImagesMisc misc();

        @NotNull Minecraft1210Platform.ImagesMobEffect mobEffect();

        @NotNull ImagesPainting painting();

        @NotNull Minecraft1215Platform.ImagesParticle particle();

        @NotNull Minecraft1214Platform.ImagesTrims trims();

    }

    @ApiStatus.NonExtendable
    interface Models {

        @NotNull Minecraft1216Platform.ModelsBlock block();

        @NotNull ModelsItem item();

    }

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1216Platform.Items {

        @NotNull Feature.Identity<ItemBase> musicDiscLavaChicken();

    }

    @ApiStatus.NonExtendable
    interface SoundsMusicDisc extends Minecraft1216Platform.SoundsMusicDisc {

        @NotNull Feature.Identity<SoundBase> lavaChicken();

    }

    @ApiStatus.NonExtendable
    interface ImagesItem extends Minecraft1216Platform.ImagesItem {

        @Nullable Resource<Image> musicDiscLavaChicken();

    }

    @ApiStatus.NonExtendable
    interface ImagesPainting extends Minecraft1210Platform.ImagesPainting {

        @Nullable Resource<Image> dennis();

    }

    @ApiStatus.NonExtendable
    interface ModelsItem extends Minecraft1216Platform.ModelsItem {

        @Nullable Resource<Model> musicDiscLavaChicken();

    }

}
