package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft1213Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft1212Platform.Blocks blocks();

    @NotNull Minecraft1212Platform.Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Minecraft1212Platform.Entities entities();

    @NotNull Minecraft1212Platform.Sounds sounds();

    @NotNull Minecraft1212Platform.Particles particles();

    @NotNull Minecraft1212Platform.Loots loots();

    @NotNull Minecraft1200Platform.Biomes biomes();

    @NotNull Minecraft1212Platform.Decorations decorations();

    @NotNull Minecraft1210Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft1212Platform.Commands commands();

    @NotNull Minecraft1212Platform.Data data();

    @NotNull Minecraft1212Platform.Attributes attributes();

    @NotNull Minecraft1212Platform.Properties properties();

    @NotNull Minecraft1212Platform.Shaders shaders();

    @NotNull Minecraft1212Platform.Images images();

    @NotNull Minecraft1212Platform.Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1193Platform.Languages languages();

    @NotNull Minecraft1212Platform.BlockTags blockTags();

    @NotNull Minecraft1212Platform.ItemTags itemTags();

    @NotNull Minecraft1130Platform.FluidTags fluidTags();

    @NotNull Minecraft1212Platform.EntityTags entityTags();

    @NotNull Minecraft1160Platform.RecipeTags recipeTags();

    @NotNull Minecraft1210Platform.BiomeTags biomeTags();

    @NotNull Minecraft1210Platform.StructureTags structureTags();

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

}
