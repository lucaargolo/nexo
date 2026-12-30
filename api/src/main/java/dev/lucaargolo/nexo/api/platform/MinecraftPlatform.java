package dev.lucaargolo.nexo.api.platform;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.platform.minecraft.color.MinecraftColors;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.block.MinecraftBlocks;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.data.MinecraftAttributes;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.data.MinecraftData;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.data.MinecraftProperties;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.entity.MinecraftEntities;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.fluid.MinecraftFluids;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.item.MinecraftItemCategories;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.item.MinecraftItems;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.loot.MinecraftLoots;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.particle.MinecraftParticles;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.sound.MinecraftSounds;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.MinecraftWorlds;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.biome.MinecraftBiomes;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.decoration.MinecraftDecorations;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.structure.MinecraftStructures;
import dev.lucaargolo.nexo.api.platform.minecraft.key.block.MinecraftBlockColors;
import dev.lucaargolo.nexo.api.platform.minecraft.key.block.MinecraftBlockMobilities;
import dev.lucaargolo.nexo.api.platform.minecraft.key.block.MinecraftBlockShapes;
import dev.lucaargolo.nexo.api.platform.minecraft.key.block.MinecraftBlockSounds;
import dev.lucaargolo.nexo.api.platform.minecraft.key.fluid.MinecraftFluidSounds;
import dev.lucaargolo.nexo.api.platform.minecraft.key.item.MinecraftItemRarities;
import dev.lucaargolo.nexo.api.platform.minecraft.key.render.MinecraftModelLights;
import dev.lucaargolo.nexo.api.platform.minecraft.key.render.MinecraftModelTransforms;
import dev.lucaargolo.nexo.api.platform.minecraft.key.render.MinecraftRenderLayers;
import dev.lucaargolo.nexo.api.platform.minecraft.key.sound.MinecraftSoundChannels;
import dev.lucaargolo.nexo.api.platform.minecraft.key.world.MinecraftLightLayers;
import dev.lucaargolo.nexo.api.platform.minecraft.key.world.MinecraftSignals;
import dev.lucaargolo.nexo.api.platform.minecraft.key.world.biome.MinecraftBiomeColors;
import dev.lucaargolo.nexo.api.platform.minecraft.key.world.biome.MinecraftBiomePrecipitations;
import dev.lucaargolo.nexo.api.platform.minecraft.key.world.biome.MinecraftBiomeSounds;
import dev.lucaargolo.nexo.api.platform.minecraft.key.world.biome.MinecraftSpawnCategories;
import dev.lucaargolo.nexo.api.platform.minecraft.resource.font.MinecraftFonts;
import dev.lucaargolo.nexo.api.platform.minecraft.resource.image.MinecraftImages;
import dev.lucaargolo.nexo.api.platform.minecraft.resource.language.MinecraftLanguages;
import dev.lucaargolo.nexo.api.platform.minecraft.resource.model.MinecraftModels;
import dev.lucaargolo.nexo.api.platform.minecraft.resource.shader.MinecraftShaders;
import dev.lucaargolo.nexo.api.platform.minecraft.tag.block.MinecraftBlockTags;
import dev.lucaargolo.nexo.api.platform.minecraft.tag.entity.MinecraftEntityTags;
import dev.lucaargolo.nexo.api.platform.minecraft.tag.fluid.MinecraftFluidTags;
import dev.lucaargolo.nexo.api.platform.minecraft.tag.item.MinecraftItemTags;
import dev.lucaargolo.nexo.api.platform.minecraft.tag.recipe.MinecraftRecipeTags;
import dev.lucaargolo.nexo.api.platform.minecraft.tag.world.biome.MinecraftBiomeTags;
import dev.lucaargolo.nexo.api.platform.minecraft.tag.world.structure.MinecraftStructureTags;
import dev.lucaargolo.nexo.api.platform.minecraft.tool.MinecraftTools;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftPlatform extends Nexo.Platform {

    @NotNull String loader();

    @NotNull String loaderVersion();

    default boolean isLoader(@NotNull String loader) {
        return loader().equalsIgnoreCase(loader);
    }

    @NotNull MinecraftBlocks blocks();

    @NotNull MinecraftData data();

    @NotNull MinecraftAttributes attributes();

    @NotNull MinecraftProperties properties();

    @NotNull MinecraftItems items();

    @NotNull MinecraftFluids fluids();

    @NotNull MinecraftItemCategories itemCategories();

    @NotNull MinecraftEntities entities();

    @NotNull MinecraftSounds sounds();

    @NotNull MinecraftParticles particles();

    @NotNull MinecraftLoots loots();

    @NotNull MinecraftBiomes biomes();

    @NotNull MinecraftDecorations decorations();

    @NotNull MinecraftStructures structures();

    @NotNull MinecraftWorlds worlds();

    @NotNull MinecraftBlockShapes blockShapes();

    @NotNull MinecraftBlockSounds blockSounds();

    @NotNull MinecraftBlockColors blockColors();

    @NotNull MinecraftBlockMobilities blockMobilities();

    @NotNull MinecraftItemRarities itemRarities();

    @NotNull MinecraftFluidSounds fluidSounds();

    @NotNull MinecraftSoundChannels soundChannels();

    @NotNull MinecraftBiomeColors biomeColors();

    @NotNull MinecraftBiomeSounds biomeSounds();

    @NotNull MinecraftBiomePrecipitations biomePrecipitations();

    @NotNull MinecraftSpawnCategories spawnCategories();

    @NotNull MinecraftRenderLayers renderLayers();

    @NotNull MinecraftModelTransforms modelTransforms();

    @NotNull MinecraftModelLights modelLights();

    @NotNull MinecraftLightLayers lightLayers();

    @NotNull MinecraftSignals signals();

    @NotNull MinecraftShaders shaders();

    @NotNull MinecraftImages images();

    @NotNull MinecraftModels models();

    @NotNull MinecraftFonts fonts();

    @NotNull MinecraftLanguages languages();

    @NotNull MinecraftBlockTags blockTags();

    @NotNull MinecraftItemTags itemTags();

    @NotNull MinecraftFluidTags fluidTags();

    @NotNull MinecraftEntityTags entityTags();

    @NotNull MinecraftRecipeTags recipeTags();

    @NotNull MinecraftBiomeTags biomeTags();

    @NotNull MinecraftStructureTags structureTags();

    @NotNull MinecraftColors colors();

    @NotNull MinecraftTools tools();

}
