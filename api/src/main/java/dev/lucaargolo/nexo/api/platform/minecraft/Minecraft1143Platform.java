package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft1143Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1140Platform.Blocks blocks();

    @NotNull Minecraft1140Platform.Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1120Platform.ItemCategories itemCategories();

    @NotNull Minecraft1140Platform.Entities entities();

    @NotNull Minecraft1140Platform.Sounds sounds();

    @NotNull Minecraft1140Platform.Particles particles();

    @NotNull Minecraft1140Platform.Loots loots();

    @NotNull Minecraft1140Platform.Biomes biomes();

    @NotNull Minecraft1140Platform.Decorations decorations();

    @NotNull Minecraft1140Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1140Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft1140Platform.Attributes attributes();

    @NotNull Minecraft1140Platform.Properties properties();

    @NotNull Minecraft180Platform.Shaders shaders();

    @NotNull Minecraft1140Platform.Images images();

    @NotNull Minecraft1140Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft1140Platform.Languages languages();

    @NotNull Minecraft1140Platform.BlockTags blockTags();

    @NotNull Minecraft1140Platform.ItemTags itemTags();

    @NotNull Minecraft1130Platform.FluidTags fluidTags();

    @NotNull Minecraft1140Platform.EntityTags entityTags();

    @NotNull Minecraft1140Platform.RecipeTags recipeTags();

    @NotNull Minecraft100Platform.BiomeTags biomeTags();

    @NotNull Minecraft100Platform.StructureTags structureTags();

    @NotNull Minecraft1130Platform.BlockShapes blockShapes();

    @NotNull Minecraft190Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft1120Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft190Platform.FluidSounds fluidSounds();

    @NotNull Minecraft190Platform.SoundChannels soundChannels();

    @NotNull Minecraft1130Platform.BiomeColors biomeColors();

    @NotNull Minecraft172Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft1140Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft180Platform.RenderLayers renderLayers();

    @NotNull Minecraft190Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Minecraft1140Platform.Colors colors();

}
