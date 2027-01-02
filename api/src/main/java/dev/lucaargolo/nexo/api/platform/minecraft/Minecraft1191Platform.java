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

    @NotNull Minecraft1190Platform.BlockTags blockTags();

    @NotNull Minecraft1190Platform.ItemTags itemTags();

    @NotNull Minecraft1130Platform.FluidTags fluidTags();

    @NotNull Minecraft1190Platform.EntityTags entityTags();

    @NotNull Minecraft1160Platform.RecipeTags recipeTags();

    @NotNull Minecraft1190Platform.BiomeTags biomeTags();

    @NotNull Minecraft1190Platform.StructureTags structureTags();

    @NotNull Minecraft1160Platform.BlockShapes blockShapes();

    @NotNull Minecraft190Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft1120Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft190Platform.FluidSounds fluidSounds();

    @NotNull Minecraft190Platform.SoundChannels soundChannels();

    @NotNull Minecraft1130Platform.BiomeColors biomeColors();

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
    interface Images extends Minecraft1190Platform.Images {

        @Nullable Resource<Image> guiChatTags();

        @Nullable Resource<Image> guiReportButton();

    }

}
