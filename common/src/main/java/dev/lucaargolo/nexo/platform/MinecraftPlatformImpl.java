package dev.lucaargolo.nexo.platform;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.MinecraftPlatform;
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
import dev.lucaargolo.nexo.platform.minecraft.color.MinecraftColorsImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.block.MinecraftBlocksImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.data.MinecraftAttributesImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.data.MinecraftDataImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.data.MinecraftPropertiesImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.entity.MinecraftEntitiesImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.fluid.MinecraftFluidsImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.item.MinecraftItemCategoriesImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.item.MinecraftItemsImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.loot.MinecraftLootsImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.particle.MinecraftParticlesImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.sound.MinecraftSoundsImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.world.MinecraftWorldsImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.world.biome.MinecraftBiomesImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.world.decoration.MinecraftDecorationsImpl;
import dev.lucaargolo.nexo.platform.minecraft.feature.world.structure.MinecraftStructuresImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.block.MinecraftBlockColorsImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.block.MinecraftBlockMobilitiesImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.block.MinecraftBlockShapesImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.block.MinecraftBlockSoundsImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.fluid.MinecraftFluidSoundsImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.item.MinecraftItemRaritiesImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.render.MinecraftModelLightsImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.render.MinecraftModelTransformsImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.render.MinecraftRenderLayersImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.sound.MinecraftSoundChannelsImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.world.MinecraftLightLayersImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.world.MinecraftSignalsImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.world.biome.MinecraftBiomeColorsImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.world.biome.MinecraftBiomePrecipitationsImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.world.biome.MinecraftBiomeSoundsImpl;
import dev.lucaargolo.nexo.platform.minecraft.key.world.biome.MinecraftSpawnCategoriesImpl;
import dev.lucaargolo.nexo.platform.minecraft.resource.font.MinecraftFontsImpl;
import dev.lucaargolo.nexo.platform.minecraft.resource.image.MinecraftImagesImpl;
import dev.lucaargolo.nexo.platform.minecraft.resource.language.MinecraftLanguagesImpl;
import dev.lucaargolo.nexo.platform.minecraft.resource.model.MinecraftModelsImpl;
import dev.lucaargolo.nexo.platform.minecraft.resource.shader.MinecraftShadersImpl;
import dev.lucaargolo.nexo.platform.minecraft.tag.block.MinecraftBlockTagsImpl;
import dev.lucaargolo.nexo.platform.minecraft.tag.entity.MinecraftEntityTagsImpl;
import dev.lucaargolo.nexo.platform.minecraft.tag.fluid.MinecraftFluidTagsImpl;
import dev.lucaargolo.nexo.platform.minecraft.tag.item.MinecraftItemTagsImpl;
import dev.lucaargolo.nexo.platform.minecraft.tag.recipe.MinecraftRecipeTagsImpl;
import dev.lucaargolo.nexo.platform.minecraft.tag.world.biome.MinecraftBiomeTagsImpl;
import dev.lucaargolo.nexo.platform.minecraft.tag.world.structure.MinecraftStructureTagsImpl;
import dev.lucaargolo.nexo.platform.minecraft.tool.MinecraftToolsImpl;
import org.jetbrains.annotations.NotNull;

public final class MinecraftPlatformImpl implements MinecraftPlatform {

    private final @NotNull MinecraftBlocks blocks;
    private final @NotNull MinecraftData data;
    private final @NotNull MinecraftAttributes attributes;
    private final @NotNull MinecraftProperties properties;
    private final @NotNull MinecraftItems items;
    private final @NotNull MinecraftFluids fluids;
    private final @NotNull MinecraftItemCategories itemCategories;
    private final @NotNull MinecraftEntities entities;
    private final @NotNull MinecraftSounds sounds;
    private final @NotNull MinecraftParticles particles;
    private final @NotNull MinecraftLoots loots;
    private final @NotNull MinecraftBiomes biomes;
    private final @NotNull MinecraftDecorations decorations;
    private final @NotNull MinecraftStructures structures;
    private final @NotNull MinecraftWorlds worlds;

    private final @NotNull MinecraftBlockShapes blockShapes;
    private final @NotNull MinecraftBlockSounds blockSounds;
    private final @NotNull MinecraftBlockColors blockColors;
    private final @NotNull MinecraftBlockMobilities blockMobilities;
    private final @NotNull MinecraftItemRarities itemRarities;
    private final @NotNull MinecraftFluidSounds fluidSounds;
    private final @NotNull MinecraftSoundChannels soundChannels;
    private final @NotNull MinecraftBiomeColors biomeColors;
    private final @NotNull MinecraftBiomeSounds biomeSounds;
    private final @NotNull MinecraftBiomePrecipitations biomePrecipitations;
    private final @NotNull MinecraftSpawnCategories spawnCategories;
    private final @NotNull MinecraftRenderLayers renderLayers;
    private final @NotNull MinecraftModelTransforms modelTransforms;
    private final @NotNull MinecraftModelLights modelLights;
    private final @NotNull MinecraftLightLayers lightLayers;
    private final @NotNull MinecraftSignals signals;

    private final @NotNull MinecraftShaders shaders;
    private final @NotNull MinecraftImages images;
    private final @NotNull MinecraftModels models;
    private final @NotNull MinecraftFonts fonts;
    private final @NotNull MinecraftLanguages languages;

    private final @NotNull MinecraftBlockTags blockTags;
    private final @NotNull MinecraftItemTags itemTags;
    private final @NotNull MinecraftFluidTags fluidTags;
    private final @NotNull MinecraftEntityTags entityTags;
    private final @NotNull MinecraftRecipeTags recipeTags;
    private final @NotNull MinecraftBiomeTags biomeTags;
    private final @NotNull MinecraftStructureTags structureTags;

    private final @NotNull MinecraftColors colors;
    private final @NotNull MinecraftTools tools;

    public MinecraftPlatformImpl(@NotNull NexoMinecraft nexo) {
        this.blocks = new MinecraftBlocksImpl(nexo);
        this.data = new MinecraftDataImpl(nexo);
        this.attributes = new MinecraftAttributesImpl(nexo);
        this.properties = new MinecraftPropertiesImpl(nexo);
        this.items = new MinecraftItemsImpl(nexo);
        this.fluids = new MinecraftFluidsImpl(nexo);
        this.itemCategories = new MinecraftItemCategoriesImpl(nexo);
        this.entities = new MinecraftEntitiesImpl(nexo);
        this.sounds = new MinecraftSoundsImpl(nexo);
        this.particles = new MinecraftParticlesImpl(nexo);
        this.loots = new MinecraftLootsImpl(nexo);
        this.biomes = new MinecraftBiomesImpl(nexo);
        this.decorations = new MinecraftDecorationsImpl(nexo);
        this.structures = new MinecraftStructuresImpl(nexo);
        this.worlds = new MinecraftWorldsImpl(nexo);
        this.blockShapes = new MinecraftBlockShapesImpl(nexo);
        this.blockSounds = new MinecraftBlockSoundsImpl(nexo);
        this.blockColors = new MinecraftBlockColorsImpl(nexo);
        this.blockMobilities = new MinecraftBlockMobilitiesImpl(nexo);
        this.itemRarities = new MinecraftItemRaritiesImpl(nexo);
        this.fluidSounds = new MinecraftFluidSoundsImpl(nexo);
        this.soundChannels = new MinecraftSoundChannelsImpl(nexo);
        this.biomeColors = new MinecraftBiomeColorsImpl(nexo);
        this.biomeSounds = new MinecraftBiomeSoundsImpl(nexo);
        this.biomePrecipitations = new MinecraftBiomePrecipitationsImpl(nexo);
        this.spawnCategories = new MinecraftSpawnCategoriesImpl(nexo);
        this.renderLayers = new MinecraftRenderLayersImpl(nexo);
        this.modelTransforms = new MinecraftModelTransformsImpl(nexo);
        this.modelLights = new MinecraftModelLightsImpl(nexo);
        this.lightLayers = new MinecraftLightLayersImpl(nexo);
        this.signals = new MinecraftSignalsImpl(nexo);
        this.shaders = new MinecraftShadersImpl(nexo);
        this.images = new MinecraftImagesImpl(nexo);
        this.models = new MinecraftModelsImpl(nexo);
        this.fonts = new MinecraftFontsImpl(nexo);
        this.languages = new MinecraftLanguagesImpl(nexo);
        this.blockTags = new MinecraftBlockTagsImpl();
        this.itemTags = new MinecraftItemTagsImpl();
        this.fluidTags = new MinecraftFluidTagsImpl();
        this.entityTags = new MinecraftEntityTagsImpl();
        this.recipeTags = new MinecraftRecipeTagsImpl();
        this.biomeTags = new MinecraftBiomeTagsImpl();
        this.structureTags = new MinecraftStructureTagsImpl();
        this.colors = new MinecraftColorsImpl(nexo);
        this.tools = new MinecraftToolsImpl(nexo);
    }

    @Override
    public @NotNull MinecraftBlocks blocks() {
        return this.blocks;
    }

    @Override
    public @NotNull MinecraftData data() {
        return this.data;
    }

    @Override
    public @NotNull MinecraftAttributes attributes() {
        return this.attributes;
    }

    @Override
    public @NotNull MinecraftProperties properties() {
        return this.properties;
    }

    @Override
    public @NotNull MinecraftItems items() {
        return this.items;
    }

    @Override
    public @NotNull MinecraftFluids fluids() {
        return this.fluids;
    }

    @Override
    public @NotNull MinecraftItemCategories itemCategories() {
        return this.itemCategories;
    }

    @Override
    public @NotNull MinecraftEntities entities() {
        return this.entities;
    }

    @Override
    public @NotNull MinecraftSounds sounds() {
        return this.sounds;
    }

    @Override
    public @NotNull MinecraftParticles particles() {
        return this.particles;
    }

    @Override
    public @NotNull MinecraftLoots loots() {
        return this.loots;
    }

    @Override
    public @NotNull MinecraftBiomes biomes() {
        return this.biomes;
    }

    @Override
    public @NotNull MinecraftDecorations decorations() {
        return this.decorations;
    }

    @Override
    public @NotNull MinecraftStructures structures() {
        return this.structures;
    }

    @Override
    public @NotNull MinecraftWorlds worlds() {
        return this.worlds;
    }

    @Override
    public @NotNull MinecraftBlockShapes blockShapes() {
        return this.blockShapes;
    }

    @Override
    public @NotNull MinecraftBlockSounds blockSounds() {
        return this.blockSounds;
    }

    @Override
    public @NotNull MinecraftBlockColors blockColors() {
        return this.blockColors;
    }

    @Override
    public @NotNull MinecraftBlockMobilities blockMobilities() {
        return this.blockMobilities;
    }

    @Override
    public @NotNull MinecraftItemRarities itemRarities() {
        return this.itemRarities;
    }

    @Override
    public @NotNull MinecraftFluidSounds fluidSounds() {
        return this.fluidSounds;
    }

    @Override
    public @NotNull MinecraftSoundChannels soundChannels() {
        return this.soundChannels;
    }

    @Override
    public @NotNull MinecraftBiomeColors biomeColors() {
        return this.biomeColors;
    }

    @Override
    public @NotNull MinecraftBiomeSounds biomeSounds() {
        return this.biomeSounds;
    }

    @Override
    public @NotNull MinecraftBiomePrecipitations biomePrecipitations() {
        return this.biomePrecipitations;
    }

    @Override
    public @NotNull MinecraftSpawnCategories spawnCategories() {
        return this.spawnCategories;
    }

    @Override
    public @NotNull MinecraftRenderLayers renderLayers() {
        return this.renderLayers;
    }

    @Override
    public @NotNull MinecraftModelTransforms modelTransforms() {
        return this.modelTransforms;
    }

    @Override
    public @NotNull MinecraftModelLights modelLights() {
        return this.modelLights;
    }

    @Override
    public @NotNull MinecraftLightLayers lightLayers() {
        return this.lightLayers;
    }

    @Override
    public @NotNull MinecraftSignals signals() {
        return this.signals;
    }

    @Override
    public @NotNull MinecraftShaders shaders() {
        return this.shaders;
    }

    @Override
    public @NotNull MinecraftImages images() {
        return this.images;
    }

    @Override
    public @NotNull MinecraftModels models() {
        return this.models;
    }

    @Override
    public @NotNull MinecraftFonts fonts() {
        return this.fonts;
    }

    @Override
    public @NotNull MinecraftLanguages languages() {
        return this.languages;
    }

    @Override
    public @NotNull MinecraftBlockTags blockTags() {
        return this.blockTags;
    }

    @Override
    public @NotNull MinecraftItemTags itemTags() {
        return this.itemTags;
    }

    @Override
    public @NotNull MinecraftFluidTags fluidTags() {
        return this.fluidTags;
    }

    @Override
    public @NotNull MinecraftEntityTags entityTags() {
        return this.entityTags;
    }

    @Override
    public @NotNull MinecraftRecipeTags recipeTags() {
        return this.recipeTags;
    }

    @Override
    public @NotNull MinecraftBiomeTags biomeTags() {
        return this.biomeTags;
    }

    @Override
    public @NotNull MinecraftStructureTags structureTags() {
        return this.structureTags;
    }

    @Override
    public @NotNull MinecraftColors colors() {
        return this.colors;
    }

    @Override
    public @NotNull MinecraftTools tools() {
        return this.tools;
    }

}
