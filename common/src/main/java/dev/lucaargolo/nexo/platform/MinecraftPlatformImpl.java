package dev.lucaargolo.nexo.platform;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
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
import net.minecraft.SharedConstants;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public abstract class MinecraftPlatformImpl implements MinecraftPlatform {

    protected final @NotNull NexoMinecraft nexo;
    private MinecraftBlocks blocks;
    private MinecraftData data;
    private MinecraftAttributes attributes;
    private MinecraftProperties properties;
    private MinecraftItems items;
    private MinecraftFluids fluids;
    private MinecraftItemCategories itemCategories;
    private MinecraftEntities entities;
    private MinecraftSounds sounds;
    private MinecraftParticles particles;
    private MinecraftLoots loots;
    private MinecraftBiomes biomes;
    private MinecraftDecorations decorations;
    private MinecraftStructures structures;
    private MinecraftWorlds worlds;

    private MinecraftBlockShapes blockShapes;
    private MinecraftBlockSounds blockSounds;
    private MinecraftBlockColors blockColors;
    private MinecraftBlockMobilities blockMobilities;
    private MinecraftItemRarities itemRarities;
    private MinecraftFluidSounds fluidSounds;
    private MinecraftSoundChannels soundChannels;
    private MinecraftBiomeColors biomeColors;
    private MinecraftBiomeSounds biomeSounds;
    private MinecraftBiomePrecipitations biomePrecipitations;
    private MinecraftSpawnCategories spawnCategories;
    private MinecraftRenderLayers renderLayers;
    private MinecraftModelTransforms modelTransforms;
    private MinecraftModelLights modelLights;
    private MinecraftLightLayers lightLayers;
    private MinecraftSignals signals;

    private MinecraftShaders shaders;
    private MinecraftImages images;
    private MinecraftModels models;
    private MinecraftFonts fonts;
    private MinecraftLanguages languages;

    private MinecraftBlockTags blockTags;
    private MinecraftItemTags itemTags;
    private MinecraftFluidTags fluidTags;
    private MinecraftEntityTags entityTags;
    private MinecraftRecipeTags recipeTags;
    private MinecraftBiomeTags biomeTags;
    private MinecraftStructureTags structureTags;

    private MinecraftColors colors;
    private MinecraftTools tools;

    protected MinecraftPlatformImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = Objects.requireNonNull(nexo, "nexo");
    }

    @Override
    public @NotNull Nexo nexo() {
        return this.nexo;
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

    @Override
    public @NotNull String id() {
        return "minecraft";
    }

    @Override
    public @NotNull String name() {
        return "Minecraft";
    }

    @Override
    public @NotNull String version() {
        return SharedConstants.getCurrentVersion().getName();
    }

    @Override
    public @NotNull String toString() {
        return name() + " " + version() + " (" + loader() + " " + loaderVersion() + ")";
    }

    public final void init() {
        this.blocks = new MinecraftBlocksImpl(this.nexo);
        this.data = new MinecraftDataImpl(this.nexo);
        this.attributes = new MinecraftAttributesImpl(this.nexo);
        this.properties = new MinecraftPropertiesImpl(this.nexo);
        this.items = new MinecraftItemsImpl(this.nexo);
        this.fluids = new MinecraftFluidsImpl(this.nexo);
        this.itemCategories = new MinecraftItemCategoriesImpl(this.nexo);
        this.entities = new MinecraftEntitiesImpl(this.nexo);
        this.sounds = new MinecraftSoundsImpl(this.nexo);
        this.particles = new MinecraftParticlesImpl(this.nexo);
        this.loots = new MinecraftLootsImpl(this.nexo);
        this.biomes = new MinecraftBiomesImpl(this.nexo);
        this.decorations = new MinecraftDecorationsImpl(this.nexo);
        this.structures = new MinecraftStructuresImpl(this.nexo);
        this.worlds = new MinecraftWorldsImpl(this.nexo);
        this.blockShapes = new MinecraftBlockShapesImpl(this.nexo);
        this.blockSounds = new MinecraftBlockSoundsImpl(this.nexo);
        this.blockColors = new MinecraftBlockColorsImpl(this.nexo);
        this.blockMobilities = new MinecraftBlockMobilitiesImpl(this.nexo);
        this.itemRarities = new MinecraftItemRaritiesImpl(this.nexo);
        this.fluidSounds = new MinecraftFluidSoundsImpl(this.nexo);
        this.soundChannels = new MinecraftSoundChannelsImpl(this.nexo);
        this.biomeColors = new MinecraftBiomeColorsImpl(this.nexo);
        this.biomeSounds = new MinecraftBiomeSoundsImpl(this.nexo);
        this.biomePrecipitations = new MinecraftBiomePrecipitationsImpl(this.nexo);
        this.spawnCategories = new MinecraftSpawnCategoriesImpl(this.nexo);
        this.renderLayers = new MinecraftRenderLayersImpl(this.nexo);
        this.modelTransforms = new MinecraftModelTransformsImpl(this.nexo);
        this.modelLights = new MinecraftModelLightsImpl(this.nexo);
        this.lightLayers = new MinecraftLightLayersImpl(this.nexo);
        this.signals = new MinecraftSignalsImpl(this.nexo);
        this.shaders = new MinecraftShadersImpl(this.nexo);
        this.images = new MinecraftImagesImpl(this.nexo);
        this.models = new MinecraftModelsImpl(this.nexo);
        this.fonts = new MinecraftFontsImpl(this.nexo);
        this.languages = new MinecraftLanguagesImpl(this.nexo);
        this.blockTags = new MinecraftBlockTagsImpl();
        this.itemTags = new MinecraftItemTagsImpl();
        this.fluidTags = new MinecraftFluidTagsImpl();
        this.entityTags = new MinecraftEntityTagsImpl();
        this.recipeTags = new MinecraftRecipeTagsImpl();
        this.biomeTags = new MinecraftBiomeTagsImpl();
        this.structureTags = new MinecraftStructureTagsImpl();
        this.colors = new MinecraftColorsImpl(this.nexo);
        this.tools = new MinecraftToolsImpl(this.nexo);
    }

}
