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

    @NotNull Minecraft1216Platform.BlockTags blockTags();

    @NotNull Minecraft1216Platform.ItemTags itemTags();

    @NotNull Minecraft1130Platform.FluidTags fluidTags();

    @NotNull Minecraft1216Platform.EntityTags entityTags();

    @NotNull Minecraft1160Platform.RecipeTags recipeTags();

    @NotNull Minecraft1215Platform.BiomeTags biomeTags();

    @NotNull Minecraft1215Platform.StructureTags structureTags();

    @NotNull Minecraft1160Platform.BlockShapes blockShapes();

    @NotNull Minecraft190Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft1120Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft190Platform.FluidSounds fluidSounds();

    @NotNull Minecraft1216Platform.SoundChannels soundChannels();

    @NotNull Minecraft1215Platform.BiomeColors biomeColors();

    @NotNull Minecraft1160Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft1180Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft1160Platform.RenderLayers renderLayers();

    @NotNull Minecraft190Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Minecraft1170Platform.Colors colors();

    @ApiStatus.NonExtendable
    interface Items extends Minecraft1216Platform.Items {

        @NotNull Feature.Identity<ItemBase> musicDiscLavaChicken();

    }

    @ApiStatus.NonExtendable
    interface Sounds extends Minecraft1216Platform.Sounds {

        @NotNull Feature.Identity<SoundBase> musicDiscLavaChicken();

    }

    @ApiStatus.NonExtendable
    interface Images extends Minecraft1216Platform.Images {

        @Nullable Resource<Image> itemMusicDiscLavaChicken();

        @Nullable Resource<Image> paintingDennis();

    }

    @ApiStatus.NonExtendable
    interface Models extends Minecraft1216Platform.Models {

        @Nullable Resource<Model> itemMusicDiscLavaChicken();

    }

}
