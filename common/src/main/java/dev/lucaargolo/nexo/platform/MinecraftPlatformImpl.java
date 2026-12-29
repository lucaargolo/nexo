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
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.platform.minecraft.color.MinecraftColorsImpl;
import dev.lucaargolo.nexo.platform.minecraft.tool.MinecraftToolsImpl;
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
        this.blockShapes = new BlockShapes(nexo);
        this.blockSounds = new BlockSounds(nexo);
        this.blockColors = new BlockColors(nexo);
        this.blockMobilities = new BlockMobilities(nexo);
        this.fluidSounds = new FluidSounds(nexo);
        this.soundChannels = new SoundChannels(nexo);
        this.biomeColors = new BiomeColors(nexo);
        this.biomeSounds = new BiomeSounds(nexo);
        this.biomePrecipitations = new BiomePrecipitations(nexo);
        this.spawnCategories = new SpawnCategories(nexo);
        this.renderLayers = new RenderLayers(nexo);
        this.modelTransforms = new ModelTransforms(nexo);
        this.modelLights = new ModelLights(nexo);
        this.lightLayers = new LightLayers(nexo);
        this.signals = new Signals(nexo);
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

    private static final class BlockShapes implements MinecraftBlockShapes {

        private final @NotNull Key<Key.BlockShape> outline;
        private final @NotNull Key<Key.BlockShape> collision;
        private final @NotNull Key<Key.BlockShape> occlusion;
        private final @NotNull Key<Key.BlockShape> support;
        private final @NotNull Key<Key.BlockShape> visual;
        private final @NotNull Key<Key.BlockShape> interaction;

        private BlockShapes(@NotNull NexoMinecraft nexo) {
            this.outline = nexo.createKey("minecraft", "outline");
            this.collision = nexo.createKey("minecraft", "collision");
            this.occlusion = nexo.createKey("minecraft", "occlusion");
            this.support = nexo.createKey("minecraft", "support");
            this.visual = nexo.createKey("minecraft", "visual");
            this.interaction = nexo.createKey("minecraft", "interaction");
        }

        @Override
        public @NotNull Key<Key.BlockShape> outline() {
            return this.outline;
        }

        @Override
        public @NotNull Key<Key.BlockShape> collision() {
            return this.collision;
        }

        @Override
        public @NotNull Key<Key.BlockShape> occlusion() {
            return this.occlusion;
        }

        @Override
        public @NotNull Key<Key.BlockShape> support() {
            return this.support;
        }

        @Override
        public @NotNull Key<Key.BlockShape> visual() {
            return this.visual;
        }

        @Override
        public @NotNull Key<Key.BlockShape> interaction() {
            return this.interaction;
        }

    }

    private static final class BlockSounds implements MinecraftBlockSounds {

        private final @NotNull Key<Key.BlockSound> breakSound;
        private final @NotNull Key<Key.BlockSound> step;
        private final @NotNull Key<Key.BlockSound> place;
        private final @NotNull Key<Key.BlockSound> hit;
        private final @NotNull Key<Key.BlockSound> fall;

        private BlockSounds(@NotNull NexoMinecraft nexo) {
            this.breakSound = nexo.createKey("minecraft", "break");
            this.step = nexo.createKey("minecraft", "step");
            this.place = nexo.createKey("minecraft", "place");
            this.hit = nexo.createKey("minecraft", "hit");
            this.fall = nexo.createKey("minecraft", "fall");
        }

        @Override
        public @NotNull Key<Key.BlockSound> breakSound() {
            return this.breakSound;
        }

        @Override
        public @NotNull Key<Key.BlockSound> step() {
            return this.step;
        }

        @Override
        public @NotNull Key<Key.BlockSound> place() {
            return this.place;
        }

        @Override
        public @NotNull Key<Key.BlockSound> hit() {
            return this.hit;
        }

        @Override
        public @NotNull Key<Key.BlockSound> fall() {
            return this.fall;
        }

    }

    private static final class BlockColors implements MinecraftBlockColors {

        private final @NotNull Key<Key.BlockColor> map;

        private BlockColors(@NotNull NexoMinecraft nexo) {
            this.map = nexo.createKey("minecraft", "map");
        }

        @Override
        public @NotNull Key<Key.BlockColor> map() {
            return this.map;
        }

    }

    private static final class BlockMobilities implements MinecraftBlockMobilities {

        private final @NotNull Key<Key.BlockMobility> normal;
        private final @NotNull Key<Key.BlockMobility> destroy;
        private final @NotNull Key<Key.BlockMobility> block;
        private final @NotNull Key<Key.BlockMobility> ignore;
        private final @NotNull Key<Key.BlockMobility> pushOnly;

        private BlockMobilities(@NotNull NexoMinecraft nexo) {
            this.normal = nexo.createKey("minecraft", "normal");
            this.destroy = nexo.createKey("minecraft", "destroy");
            this.block = nexo.createKey("minecraft", "block");
            this.ignore = nexo.createKey("minecraft", "ignore");
            this.pushOnly = nexo.createKey("minecraft", "push_only");
        }

        @Override
        public @NotNull Key<Key.BlockMobility> normal() {
            return this.normal;
        }

        @Override
        public @NotNull Key<Key.BlockMobility> destroy() {
            return this.destroy;
        }

        @Override
        public @NotNull Key<Key.BlockMobility> block() {
            return this.block;
        }

        @Override
        public @NotNull Key<Key.BlockMobility> ignore() {
            return this.ignore;
        }

        @Override
        public @NotNull Key<Key.BlockMobility> pushOnly() {
            return this.pushOnly;
        }

    }

    private static final class FluidSounds implements MinecraftFluidSounds {

        private final @NotNull Key<Key.FluidSound> fill;
        private final @NotNull Key<Key.FluidSound> empty;
        private final @NotNull Key<Key.FluidSound> vaporize;

        private FluidSounds(@NotNull NexoMinecraft nexo) {
            this.fill = nexo.createKey("minecraft", "fill");
            this.empty = nexo.createKey("minecraft", "empty");
            this.vaporize = nexo.createKey("minecraft", "vaporize");
        }

        @Override
        public @NotNull Key<Key.FluidSound> fill() {
            return this.fill;
        }

        @Override
        public @NotNull Key<Key.FluidSound> empty() {
            return this.empty;
        }

        @Override
        public @NotNull Key<Key.FluidSound> vaporize() {
            return this.vaporize;
        }

    }

    private static final class SoundChannels implements MinecraftSoundChannels {

        private final @NotNull Key<Key.SoundChannel> master;
        private final @NotNull Key<Key.SoundChannel> music;
        private final @NotNull Key<Key.SoundChannel> records;
        private final @NotNull Key<Key.SoundChannel> weather;
        private final @NotNull Key<Key.SoundChannel> blocks;
        private final @NotNull Key<Key.SoundChannel> hostile;
        private final @NotNull Key<Key.SoundChannel> neutral;
        private final @NotNull Key<Key.SoundChannel> players;
        private final @NotNull Key<Key.SoundChannel> ambient;
        private final @NotNull Key<Key.SoundChannel> voice;

        private SoundChannels(@NotNull NexoMinecraft nexo) {
            this.master = nexo.createKey("minecraft", "master");
            this.music = nexo.createKey("minecraft", "music");
            this.records = nexo.createKey("minecraft", "records");
            this.weather = nexo.createKey("minecraft", "weather");
            this.blocks = nexo.createKey("minecraft", "blocks");
            this.hostile = nexo.createKey("minecraft", "hostile");
            this.neutral = nexo.createKey("minecraft", "neutral");
            this.players = nexo.createKey("minecraft", "players");
            this.ambient = nexo.createKey("minecraft", "ambient");
            this.voice = nexo.createKey("minecraft", "voice");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> master() {
            return this.master;
        }

        @Override
        public @NotNull Key<Key.SoundChannel> music() {
            return this.music;
        }

        @Override
        public @NotNull Key<Key.SoundChannel> records() {
            return this.records;
        }

        @Override
        public @NotNull Key<Key.SoundChannel> weather() {
            return this.weather;
        }

        @Override
        public @NotNull Key<Key.SoundChannel> blocks() {
            return this.blocks;
        }

        @Override
        public @NotNull Key<Key.SoundChannel> hostile() {
            return this.hostile;
        }

        @Override
        public @NotNull Key<Key.SoundChannel> neutral() {
            return this.neutral;
        }

        @Override
        public @NotNull Key<Key.SoundChannel> players() {
            return this.players;
        }

        @Override
        public @NotNull Key<Key.SoundChannel> ambient() {
            return this.ambient;
        }

        @Override
        public @NotNull Key<Key.SoundChannel> voice() {
            return this.voice;
        }

    }

    private static final class BiomeColors implements MinecraftBiomeColors {

        private final @NotNull Key<Key.BiomeColor> fog;
        private final @NotNull Key<Key.BiomeColor> water;
        private final @NotNull Key<Key.BiomeColor> waterFog;
        private final @NotNull Key<Key.BiomeColor> sky;
        private final @NotNull Key<Key.BiomeColor> foliage;
        private final @NotNull Key<Key.BiomeColor> grass;

        private BiomeColors(@NotNull NexoMinecraft nexo) {
            this.fog = nexo.createKey("minecraft", "fog");
            this.water = nexo.createKey("minecraft", "water");
            this.waterFog = nexo.createKey("minecraft", "water_fog");
            this.sky = nexo.createKey("minecraft", "sky");
            this.foliage = nexo.createKey("minecraft", "foliage");
            this.grass = nexo.createKey("minecraft", "grass");
        }

        @Override
        public @NotNull Key<Key.BiomeColor> fog() {
            return this.fog;
        }

        @Override
        public @NotNull Key<Key.BiomeColor> water() {
            return this.water;
        }

        @Override
        public @NotNull Key<Key.BiomeColor> waterFog() {
            return this.waterFog;
        }

        @Override
        public @NotNull Key<Key.BiomeColor> sky() {
            return this.sky;
        }

        @Override
        public @NotNull Key<Key.BiomeColor> foliage() {
            return this.foliage;
        }

        @Override
        public @NotNull Key<Key.BiomeColor> grass() {
            return this.grass;
        }

    }

    private static final class BiomeSounds implements MinecraftBiomeSounds {

        private final @NotNull Key<Key.BiomeSound> ambient;
        private final @NotNull Key<Key.BiomeSound> mood;
        private final @NotNull Key<Key.BiomeSound> additions;
        private final @NotNull Key<Key.BiomeSound> music;

        private BiomeSounds(@NotNull NexoMinecraft nexo) {
            this.ambient = nexo.createKey("minecraft", "ambient");
            this.mood = nexo.createKey("minecraft", "mood");
            this.additions = nexo.createKey("minecraft", "additions");
            this.music = nexo.createKey("minecraft", "music");
        }

        @Override
        public @NotNull Key<Key.BiomeSound> ambient() {
            return this.ambient;
        }

        @Override
        public @NotNull Key<Key.BiomeSound> mood() {
            return this.mood;
        }

        @Override
        public @NotNull Key<Key.BiomeSound> additions() {
            return this.additions;
        }

        @Override
        public @NotNull Key<Key.BiomeSound> music() {
            return this.music;
        }

    }

    private static final class BiomePrecipitations implements MinecraftBiomePrecipitations {

        private final @NotNull Key<Key.BiomePrecipitation> none;
        private final @NotNull Key<Key.BiomePrecipitation> rain;
        private final @NotNull Key<Key.BiomePrecipitation> snow;

        private BiomePrecipitations(@NotNull NexoMinecraft nexo) {
            this.none = nexo.createKey("minecraft", "none");
            this.rain = nexo.createKey("minecraft", "rain");
            this.snow = nexo.createKey("minecraft", "snow");
        }

        @Override
        public @NotNull Key<Key.BiomePrecipitation> none() {
            return this.none;
        }

        @Override
        public @NotNull Key<Key.BiomePrecipitation> rain() {
            return this.rain;
        }

        @Override
        public @NotNull Key<Key.BiomePrecipitation> snow() {
            return this.snow;
        }

    }

    private static final class SpawnCategories implements MinecraftSpawnCategories {

        private final @NotNull Key<Key.SpawnCategory> monster;
        private final @NotNull Key<Key.SpawnCategory> creature;
        private final @NotNull Key<Key.SpawnCategory> ambient;
        private final @NotNull Key<Key.SpawnCategory> axolotls;
        private final @NotNull Key<Key.SpawnCategory> undergroundWaterCreature;
        private final @NotNull Key<Key.SpawnCategory> waterCreature;
        private final @NotNull Key<Key.SpawnCategory> waterAmbient;
        private final @NotNull Key<Key.SpawnCategory> misc;

        private SpawnCategories(@NotNull NexoMinecraft nexo) {
            this.monster = nexo.createKey("minecraft", "monster");
            this.creature = nexo.createKey("minecraft", "creature");
            this.ambient = nexo.createKey("minecraft", "ambient");
            this.axolotls = nexo.createKey("minecraft", "axolotls");
            this.undergroundWaterCreature = nexo.createKey("minecraft", "underground_water_creature");
            this.waterCreature = nexo.createKey("minecraft", "water_creature");
            this.waterAmbient = nexo.createKey("minecraft", "water_ambient");
            this.misc = nexo.createKey("minecraft", "misc");
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> monster() {
            return this.monster;
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> creature() {
            return this.creature;
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> ambient() {
            return this.ambient;
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> axolotls() {
            return this.axolotls;
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> undergroundWaterCreature() {
            return this.undergroundWaterCreature;
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> waterCreature() {
            return this.waterCreature;
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> waterAmbient() {
            return this.waterAmbient;
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> misc() {
            return this.misc;
        }

    }

    private static final class RenderLayers implements MinecraftRenderLayers {

        private final @NotNull Key<Key.RenderLayer> solid;
        private final @NotNull Key<Key.RenderLayer> cutout;
        private final @NotNull Key<Key.RenderLayer> cutoutMipped;
        private final @NotNull Key<Key.RenderLayer> translucent;
        private final @NotNull Key<Key.RenderLayer> tripwire;

        private RenderLayers(@NotNull NexoMinecraft nexo) {
            this.solid = nexo.createKey("minecraft", "solid");
            this.cutout = nexo.createKey("minecraft", "cutout");
            this.cutoutMipped = nexo.createKey("minecraft", "cutout_mipped");
            this.translucent = nexo.createKey("minecraft", "translucent");
            this.tripwire = nexo.createKey("minecraft", "tripwire");
        }

        @Override
        public @NotNull Key<Key.RenderLayer> solid() {
            return this.solid;
        }

        @Override
        public @NotNull Key<Key.RenderLayer> cutout() {
            return this.cutout;
        }

        @Override
        public @NotNull Key<Key.RenderLayer> cutoutMipped() {
            return this.cutoutMipped;
        }

        @Override
        public @NotNull Key<Key.RenderLayer> translucent() {
            return this.translucent;
        }

        @Override
        public @NotNull Key<Key.RenderLayer> tripwire() {
            return this.tripwire;
        }

    }

    private static final class ModelTransforms implements MinecraftModelTransforms {

        private final @NotNull Key<Key.ModelTransform> none;
        private final @NotNull Key<Key.ModelTransform> thirdpersonLefthand;
        private final @NotNull Key<Key.ModelTransform> thirdpersonRighthand;
        private final @NotNull Key<Key.ModelTransform> firstpersonLefthand;
        private final @NotNull Key<Key.ModelTransform> firstpersonRighthand;
        private final @NotNull Key<Key.ModelTransform> head;
        private final @NotNull Key<Key.ModelTransform> gui;
        private final @NotNull Key<Key.ModelTransform> ground;
        private final @NotNull Key<Key.ModelTransform> fixed;

        private ModelTransforms(@NotNull NexoMinecraft nexo) {
            this.none = nexo.createKey("minecraft", "none");
            this.thirdpersonLefthand = nexo.createKey("minecraft", "thirdperson_lefthand");
            this.thirdpersonRighthand = nexo.createKey("minecraft", "thirdperson_righthand");
            this.firstpersonLefthand = nexo.createKey("minecraft", "firstperson_lefthand");
            this.firstpersonRighthand = nexo.createKey("minecraft", "firstperson_righthand");
            this.head = nexo.createKey("minecraft", "head");
            this.gui = nexo.createKey("minecraft", "gui");
            this.ground = nexo.createKey("minecraft", "ground");
            this.fixed = nexo.createKey("minecraft", "fixed");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> none() {
            return this.none;
        }

        @Override
        public @NotNull Key<Key.ModelTransform> thirdpersonLefthand() {
            return this.thirdpersonLefthand;
        }

        @Override
        public @NotNull Key<Key.ModelTransform> thirdpersonRighthand() {
            return this.thirdpersonRighthand;
        }

        @Override
        public @NotNull Key<Key.ModelTransform> firstpersonLefthand() {
            return this.firstpersonLefthand;
        }

        @Override
        public @NotNull Key<Key.ModelTransform> firstpersonRighthand() {
            return this.firstpersonRighthand;
        }

        @Override
        public @NotNull Key<Key.ModelTransform> head() {
            return this.head;
        }

        @Override
        public @NotNull Key<Key.ModelTransform> gui() {
            return this.gui;
        }

        @Override
        public @NotNull Key<Key.ModelTransform> ground() {
            return this.ground;
        }

        @Override
        public @NotNull Key<Key.ModelTransform> fixed() {
            return this.fixed;
        }

    }

    private static final class ModelLights implements MinecraftModelLights {

        private final @NotNull Key<Key.ModelLight> gui;
        private final @NotNull Key<Key.ModelLight> block;

        private ModelLights(@NotNull NexoMinecraft nexo) {
            this.gui = nexo.createKey("minecraft", "gui");
            this.block = nexo.createKey("minecraft", "block");
        }

        @Override
        public @NotNull Key<Key.ModelLight> gui() {
            return this.gui;
        }

        @Override
        public @NotNull Key<Key.ModelLight> block() {
            return this.block;
        }

    }

    private static final class LightLayers implements MinecraftLightLayers {

        private final @NotNull Key<Key.LightLayer> block;
        private final @NotNull Key<Key.LightLayer> sky;

        private LightLayers(@NotNull NexoMinecraft nexo) {
            this.block = nexo.createKey("minecraft", "block");
            this.sky = nexo.createKey("minecraft", "sky");
        }

        @Override
        public @NotNull Key<Key.LightLayer> block() {
            return this.block;
        }

        @Override
        public @NotNull Key<Key.LightLayer> sky() {
            return this.sky;
        }

    }

    private static final class Signals implements MinecraftSignals {

        private final @NotNull Key<Key.Signal> redstoneWeak;
        private final @NotNull Key<Key.Signal> redstoneStrong;
        private final @NotNull Key<Key.Signal> analog;

        private Signals(@NotNull NexoMinecraft nexo) {
            this.redstoneWeak = nexo.createKey("minecraft", "redstone_weak");
            this.redstoneStrong = nexo.createKey("minecraft", "redstone_strong");
            this.analog = nexo.createKey("minecraft", "analog");
        }

        @Override
        public @NotNull Key<Key.Signal> redstoneWeak() {
            return this.redstoneWeak;
        }

        @Override
        public @NotNull Key<Key.Signal> redstoneStrong() {
            return this.redstoneStrong;
        }

        @Override
        public @NotNull Key<Key.Signal> analog() {
            return this.analog;
        }

    }

}
