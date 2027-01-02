package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Minecraft2641Platform extends MinecraftPlatform.Versioned {

    @NotNull Minecraft2640Platform.Blocks blocks();

    @NotNull Minecraft2640Platform.Items items();

    @NotNull Minecraft2640Platform.Fluids fluids();

    @NotNull Minecraft1193Platform.ItemCategories itemCategories();

    @NotNull Minecraft2640Platform.Entities entities();

    @NotNull Minecraft2640Platform.Sounds sounds();

    @NotNull Minecraft2640Platform.Particles particles();

    @NotNull Minecraft2640Platform.Loots loots();

    @NotNull Minecraft2640Platform.Biomes biomes();

    @NotNull Minecraft2640Platform.Decorations decorations();

    @NotNull Minecraft2630Platform.Structures structures();

    @NotNull Minecraft100Platform.Worlds worlds();

    @NotNull Minecraft2630Platform.Commands commands();

    @NotNull Minecraft2640Platform.Data data();

    @NotNull Minecraft2620Platform.Attributes attributes();

    @NotNull Minecraft2640Platform.Properties properties();

    @NotNull Minecraft2640Platform.Shaders shaders();

    @NotNull Minecraft2640Platform.Images images();

    @NotNull Minecraft2640Platform.Models models();

    @NotNull Minecraft1180Platform.Fonts fonts();

    @NotNull Minecraft1211Platform.Languages languages();

    @NotNull Minecraft2640Platform.BlockTags blockTags();

    @NotNull Minecraft2640Platform.ItemTags itemTags();

    @NotNull Minecraft2640Platform.FluidTags fluidTags();

    @NotNull Minecraft2640Platform.EntityTags entityTags();

    @NotNull Minecraft2630Platform.RecipeTags recipeTags();

    @NotNull Minecraft2640Platform.BiomeTags biomeTags();

    @NotNull Minecraft2630Platform.StructureTags structureTags();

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

    @NotNull Minecraft2640Platform.Colors colors();

}
