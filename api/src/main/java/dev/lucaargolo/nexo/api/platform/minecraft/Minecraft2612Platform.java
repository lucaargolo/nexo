package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft2612Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft2610Platform.Blocks blocks();

    @NotNull Minecraft2610Platform.Items items();

    @NotNull Minecraft1130Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Minecraft12111Platform.Entities entities();

    @NotNull Minecraft2610Platform.Sounds sounds();

    @NotNull Minecraft2610Platform.Particles particles();

    @NotNull Minecraft2610Platform.Loots loots();

    @NotNull Minecraft1214Platform.Biomes biomes();

    @NotNull Minecraft1215Platform.Decorations decorations();

    @NotNull Minecraft1210Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft2610Platform.Commands commands();

    @NotNull Minecraft2610Platform.Data data();

    @NotNull Minecraft1216Platform.Attributes attributes();

    @NotNull Minecraft1219Platform.Properties properties();

    @NotNull Minecraft2610Platform.Shaders shaders();

    @NotNull Minecraft2610Platform.Images images();

    @NotNull Minecraft2610Platform.Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1193Platform.Languages languages();

    @NotNull Minecraft2610Platform.BlockTags blockTags();

    @NotNull Minecraft2610Platform.ItemTags itemTags();

    @NotNull Minecraft2610Platform.FluidTags fluidTags();

    @NotNull Minecraft2610Platform.EntityTags entityTags();

    @NotNull Minecraft1160Platform.RecipeTags recipeTags();

    @NotNull Minecraft12111Platform.BiomeTags biomeTags();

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

    @NotNull Minecraft2610Platform.RenderLayers renderLayers();

    @NotNull Minecraft1219Platform.ModelTransforms modelTransforms();

    @NotNull Minecraft100Platform.ModelLights modelLights();

    @NotNull Minecraft100Platform.LightLayers lightLayers();

    @NotNull Minecraft150Platform.Signals signals();

    @NotNull Minecraft1170Platform.Colors colors();

}
