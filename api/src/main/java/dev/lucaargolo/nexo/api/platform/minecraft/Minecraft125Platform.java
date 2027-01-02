package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft125Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft124Platform.Blocks blocks();

    @NotNull Minecraft124Platform.Items items();

    @NotNull Minecraft100Platform.Fluids fluids();

    @NotNull Minecraft100Platform.ItemCategories itemCategories();

    @NotNull Minecraft121Platform.Entities entities();

    @NotNull Minecraft121Platform.Sounds sounds();

    @NotNull Minecraft100Platform.Particles particles();

    @NotNull Minecraft124Platform.Loots loots();

    @NotNull Minecraft121Platform.Biomes biomes();

    @NotNull Minecraft100Platform.Decorations decorations();

    @NotNull Minecraft100Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft100Platform.Commands commands();

    @NotNull Minecraft100Platform.Data data();

    @NotNull Minecraft100Platform.Attributes attributes();

    @NotNull Minecraft100Platform.Properties properties();

    @NotNull Minecraft100Platform.Shaders shaders();

    @NotNull Minecraft121Platform.Images images();

    @NotNull Minecraft124Platform.Models models();

    @NotNull Minecraft110Platform.Fonts fonts();

    @NotNull Minecraft121Platform.Languages languages();

    @NotNull Minecraft100Platform.BlockTags blockTags();

    @NotNull Minecraft100Platform.ItemTags itemTags();

    @NotNull Minecraft100Platform.FluidTags fluidTags();

    @NotNull Minecraft100Platform.EntityTags entityTags();

    @NotNull Minecraft100Platform.RecipeTags recipeTags();

    @NotNull Minecraft100Platform.BiomeTags biomeTags();

    @NotNull Minecraft100Platform.StructureTags structureTags();

    @NotNull Minecraft100Platform.BlockShapes blockShapes();

    @NotNull Minecraft100Platform.BlockSounds blockSounds();

    @NotNull Minecraft100Platform.BlockColors blockColors();

    @NotNull Minecraft100Platform.BlockMobilities blockMobilities();

    @NotNull Minecraft100Platform.ItemRarities itemRarities();

    @NotNull Minecraft100Platform.FluidSounds fluidSounds();

    @NotNull Minecraft100Platform.SoundChannels soundChannels();

    @NotNull Minecraft100Platform.BiomeColors biomeColors();

    @NotNull Minecraft100Platform.BiomeSounds biomeSounds();

    @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations();

    @NotNull Minecraft100Platform.SpawnCategories spawnCategories();

    @NotNull Minecraft100Platform.RenderLayers renderLayers();

    @NotNull Minecraft100Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft100Platform.Signals signals();

    @NotNull Minecraft100Platform.Colors colors();

}
