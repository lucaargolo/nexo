package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1200Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1203Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1205Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1210Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1212Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1214Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1215Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1216Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1216PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1216Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1215Platform.Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1214Platform.Biomes biomes;
    private @Nullable Minecraft1215Platform.Decorations decorations;
    private @Nullable Minecraft1210Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft1215Platform.Data data;
    private @Nullable Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable Tags tags;
    private @Nullable Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1216PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21.6";
    }

    @Override
    public int dataVersion() {
        return 4435;
    }

    @Override
    public int assetVersion() {
        return 63;
    }

    @Override
    public @NotNull Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new BlocksImpl(this.nexo);
        }
        return this.blocks;
    }

    @Override
    public @NotNull Items items() {
        if (this.items == null) {
            this.items = new ItemsImpl(this.nexo);
        }
        return this.items;
    }

    @Override
    public @NotNull Minecraft1130Platform.Fluids fluids() {
        if (this.fluids == null) {
            this.fluids = new Minecraft1130PlatformImpl.FluidsImpl(this.nexo);
        }
        return this.fluids;
    }

    @Override
    public @NotNull Minecraft1193Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft1193PlatformImpl.ItemCategoriesImpl(this.nexo);
        }
        return this.itemCategories;
    }

    @Override
    public @NotNull Entities entities() {
        if (this.entities == null) {
            this.entities = new EntitiesImpl(this.nexo);
        }
        return this.entities;
    }

    @Override
    public @NotNull Sounds sounds() {
        if (this.sounds == null) {
            this.sounds = new SoundsImpl(this.nexo);
        }
        return this.sounds;
    }

    @Override
    public @NotNull Minecraft1215Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1215PlatformImpl.ParticlesImpl(this.nexo);
        }
        return this.particles;
    }

    @Override
    public @NotNull Loots loots() {
        if (this.loots == null) {
            this.loots = new LootsImpl(this.nexo);
        }
        return this.loots;
    }

    @Override
    public @NotNull Minecraft1214Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1214PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1215Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1215PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1210Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1210PlatformImpl.StructuresImpl(this.nexo);
        }
        return this.structures;
    }

    @Override
    public @NotNull Minecraft100Platform.Worlds worlds() {
        if (this.worlds == null) {
            this.worlds = new Minecraft100PlatformImpl.WorldsImpl(this.nexo);
        }
        return this.worlds;
    }

    @Override
    public @NotNull Commands commands() {
        if (this.commands == null) {
            this.commands = new CommandsImpl(this.nexo);
        }
        return this.commands;
    }

    @Override
    public @NotNull Minecraft1215Platform.Data data() {
        if (this.data == null) {
            this.data = new Minecraft1215PlatformImpl.DataImpl(this.nexo);
        }
        return this.data;
    }

    @Override
    public @NotNull Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new AttributesImpl(this.nexo);
        }
        return this.attributes;
    }

    @Override
    public @NotNull Properties properties() {
        if (this.properties == null) {
            this.properties = new PropertiesImpl(this.nexo);
        }
        return this.properties;
    }

    @Override
    public @NotNull Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new ShadersImpl(this.nexo);
        }
        return this.shaders;
    }

    @Override
    public @NotNull Images images() {
        if (this.images == null) {
            this.images = new ImagesImpl(this.nexo);
        }
        return this.images;
    }

    @Override
    public @NotNull Models models() {
        if (this.models == null) {
            this.models = new ModelsImpl(this.nexo);
        }
        return this.models;
    }

    @Override
    public @NotNull Minecraft1180Platform.Fonts fonts() {
        if (this.fonts == null) {
            this.fonts = new Minecraft1180PlatformImpl.FontsImpl(this.nexo);
        }
        return this.fonts;
    }

    @Override
    public @NotNull Minecraft1193Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft1193PlatformImpl.LanguagesImpl(this.nexo);
        }
        return this.languages;
    }

    @Override
    public @NotNull Tags tags() {
        if (this.tags == null) {
            this.tags = new TagsImpl();
        }
        return this.tags;
    }

    @Override
    public @NotNull Keys keys() {
        if (this.keys == null) {
            this.keys = new KeysImpl(this.nexo);
        }
        return this.keys;
    }

    @Override
    public @NotNull Minecraft1170Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft1170PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(1060, Minecraft1205PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1333, Minecraft1210PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(127, Minecraft1215PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1605, Minecraft1216PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(109, Minecraft1205PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1205PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(229, Minecraft1215PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1811, Minecraft1215PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1215PlatformImpl.applySoundsMap(map);
        removeAll(map, "entity.leash_knot.break", "entity.leash_knot.place", "entity.puffer_fish.ambient");
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft1205Platform.SoundsEvent event;
        private @Nullable SoundsItem item;
        private @Nullable Minecraft1200Platform.SoundsMusic music;
        private @Nullable SoundsMusicDisc musicDisc;
        private @Nullable Minecraft1160Platform.SoundsParticle particle;
        private @Nullable Minecraft1212Platform.SoundsUi ui;
        private @Nullable Minecraft190Platform.SoundsWeather weather;

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1160Platform.SoundsAmbient ambient() {
            if (this.ambient == null) {
                this.ambient = new Minecraft1160PlatformImpl.SoundsAmbientImpl(this.nexo);
            }
            return this.ambient;
        }

        @Override
        public @NotNull SoundsBlock block() {
            if (this.block == null) {
                this.block = new SoundsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft190Platform.SoundsEnchant enchant() {
            if (this.enchant == null) {
                this.enchant = new Minecraft190PlatformImpl.SoundsEnchantImpl(this.nexo);
            }
            return this.enchant;
        }

        @Override
        public @NotNull SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new SoundsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft1205Platform.SoundsEvent event() {
            if (this.event == null) {
                this.event = new Minecraft1205PlatformImpl.SoundsEventImpl(this.nexo);
            }
            return this.event;
        }

        @Override
        public @NotNull SoundsItem item() {
            if (this.item == null) {
                this.item = new SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft1200Platform.SoundsMusic music() {
            if (this.music == null) {
                this.music = new Minecraft1200PlatformImpl.SoundsMusicImpl(this.nexo);
            }
            return this.music;
        }

        @Override
        public @NotNull SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new SoundsMusicDiscImpl(this.nexo);
            }
            return this.musicDisc;
        }

        @Override
        public @NotNull Minecraft1160Platform.SoundsParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft1160PlatformImpl.SoundsParticleImpl(this.nexo);
            }
            return this.particle;
        }

        @Override
        public @NotNull Minecraft1212Platform.SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new Minecraft1212PlatformImpl.SoundsUiImpl(this.nexo);
            }
            return this.ui;
        }

        @Override
        public @NotNull Minecraft190Platform.SoundsWeather weather() {
            if (this.weather == null) {
                this.weather = new Minecraft190PlatformImpl.SoundsWeatherImpl(this.nexo);
            }
            return this.weather;
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> intentionallyEmpty() {
            return get("intentionally_empty");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
        }

    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1200Platform.LootsArchaeology archaeology;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft1205Platform.LootsChest chest;
        private @Nullable Minecraft1203Platform.LootsDispenser dispenser;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft1205Platform.LootsEquipment equipment;
        private @Nullable Minecraft1212Platform.LootsGameplay gameplay;
        private @Nullable Minecraft1203Platform.LootsPot pot;
        private @Nullable Minecraft1212Platform.LootsShearing shearing;
        private @Nullable Minecraft1205Platform.LootsSpawner spawner;

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1200Platform.LootsArchaeology archaeology() {
            if (this.archaeology == null) {
                this.archaeology = new Minecraft1200PlatformImpl.LootsArchaeologyImpl(this.nexo);
            }
            return this.archaeology;
        }

        @Override
        public @NotNull LootsBlock block() {
            if (this.block == null) {
                this.block = new LootsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft1205Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft1205PlatformImpl.LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull Minecraft1203Platform.LootsDispenser dispenser() {
            if (this.dispenser == null) {
                this.dispenser = new Minecraft1203PlatformImpl.LootsDispenserImpl(this.nexo);
            }
            return this.dispenser;
        }

        @Override
        public @NotNull LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft1205Platform.LootsEquipment equipment() {
            if (this.equipment == null) {
                this.equipment = new Minecraft1205PlatformImpl.LootsEquipmentImpl(this.nexo);
            }
            return this.equipment;
        }

        @Override
        public @NotNull Minecraft1212Platform.LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new Minecraft1212PlatformImpl.LootsGameplayImpl(this.nexo);
            }
            return this.gameplay;
        }

        @Override
        public @NotNull Minecraft1203Platform.LootsPot pot() {
            if (this.pot == null) {
                this.pot = new Minecraft1203PlatformImpl.LootsPotImpl(this.nexo);
            }
            return this.pot;
        }

        @Override
        public @NotNull Minecraft1212Platform.LootsShearing shearing() {
            if (this.shearing == null) {
                this.shearing = new Minecraft1212PlatformImpl.LootsShearingImpl(this.nexo);
            }
            return this.shearing;
        }

        @Override
        public @NotNull Minecraft1205Platform.LootsSpawner spawner() {
            if (this.spawner == null) {
                this.spawner = new Minecraft1205PlatformImpl.LootsSpawnerImpl(this.nexo);
            }
            return this.spawner;
        }

    }

    static class PropertiesImpl implements Properties {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable PropertiesBlock block;
        private @Nullable Minecraft1130Platform.PropertiesFluid fluid;

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull PropertiesBlock block() {
            if (this.block == null) {
                this.block = new PropertiesBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft1130Platform.PropertiesFluid fluid() {
            if (this.fluid == null) {
                this.fluid = new Minecraft1130PlatformImpl.PropertiesFluidImpl(this.nexo);
            }
            return this.fluid;
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ImagesBlock block;
        private @Nullable Minecraft1215Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft1200Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft1205Platform.ImagesMap map;
        private @Nullable Minecraft1215Platform.ImagesMisc misc;
        private @Nullable Minecraft1210Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1210Platform.ImagesPainting painting;
        private @Nullable Minecraft1215Platform.ImagesParticle particle;
        private @Nullable Minecraft1214Platform.ImagesTrims trims;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull ImagesBlock block() {
            if (this.block == null) {
                this.block = new ImagesBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft1215Platform.ImagesColormap colormap() {
            if (this.colormap == null) {
                this.colormap = new Minecraft1215PlatformImpl.ImagesColormapImpl(this.nexo);
            }
            return this.colormap;
        }

        @Override
        public @NotNull Minecraft174Platform.ImagesEffect effect() {
            if (this.effect == null) {
                this.effect = new Minecraft174PlatformImpl.ImagesEffectImpl(this.nexo);
            }
            return this.effect;
        }

        @Override
        public @NotNull ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new ImagesEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesEnvironment environment() {
            if (this.environment == null) {
                this.environment = new Minecraft161PlatformImpl.ImagesEnvironmentImpl(this.nexo);
            }
            return this.environment;
        }

        @Override
        public @NotNull Minecraft1200Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft1200PlatformImpl.ImagesFontImpl(this.nexo);
            }
            return this.font;
        }

        @Override
        public @NotNull ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new ImagesGuiImpl(this.nexo);
            }
            return this.gui;
        }

        @Override
        public @NotNull ImagesItem item() {
            if (this.item == null) {
                this.item = new ImagesItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft1205Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft1205PlatformImpl.ImagesMapImpl(this.nexo);
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft1215Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft1215PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull Minecraft1210Platform.ImagesMobEffect mobEffect() {
            if (this.mobEffect == null) {
                this.mobEffect = new Minecraft1210PlatformImpl.ImagesMobEffectImpl(this.nexo);
            }
            return this.mobEffect;
        }

        @Override
        public @NotNull Minecraft1210Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft1210PlatformImpl.ImagesPaintingImpl(this.nexo);
            }
            return this.painting;
        }

        @Override
        public @NotNull Minecraft1215Platform.ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft1215PlatformImpl.ImagesParticleImpl(this.nexo);
            }
            return this.particle;
        }

        @Override
        public @NotNull Minecraft1214Platform.ImagesTrims trims() {
            if (this.trims == null) {
                this.trims = new Minecraft1214PlatformImpl.ImagesTrimsImpl(this.nexo);
            }
            return this.trims;
        }

    }

    static class ModelsImpl implements Models {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ModelsBlock block;
        private @Nullable ModelsItem item;

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull ModelsBlock block() {
            if (this.block == null) {
                this.block = new ModelsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull ModelsItem item() {
            if (this.item == null) {
                this.item = new ModelsItemImpl(this.nexo);
            }
            return this.item;
        }

    }

    static class TagsImpl implements Tags {

        private @Nullable BlockTags block;
        private @Nullable ItemTags item;
        private @Nullable Minecraft1130Platform.FluidTags fluid;
        private @Nullable EntityTags entity;
        private @Nullable Minecraft1160Platform.RecipeTags recipe;
        private @Nullable Minecraft1215Platform.BiomeTags biome;
        private @Nullable Minecraft1215Platform.StructureTags structure;

        @Override
        public @NotNull BlockTags block() {
            if (this.block == null) {
                this.block = new BlockTagsImpl();
            }
            return this.block;
        }

        @Override
        public @NotNull ItemTags item() {
            if (this.item == null) {
                this.item = new ItemTagsImpl();
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft1130Platform.FluidTags fluid() {
            if (this.fluid == null) {
                this.fluid = new Minecraft1130PlatformImpl.FluidTagsImpl();
            }
            return this.fluid;
        }

        @Override
        public @NotNull EntityTags entity() {
            if (this.entity == null) {
                this.entity = new EntityTagsImpl();
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft1160Platform.RecipeTags recipe() {
            if (this.recipe == null) {
                this.recipe = new Minecraft1160PlatformImpl.RecipeTagsImpl();
            }
            return this.recipe;
        }

        @Override
        public @NotNull Minecraft1215Platform.BiomeTags biome() {
            if (this.biome == null) {
                this.biome = new Minecraft1215PlatformImpl.BiomeTagsImpl();
            }
            return this.biome;
        }

        @Override
        public @NotNull Minecraft1215Platform.StructureTags structure() {
            if (this.structure == null) {
                this.structure = new Minecraft1215PlatformImpl.StructureTagsImpl();
            }
            return this.structure;
        }

    }

    static class KeysImpl implements Keys {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.BlockShapes blockShape;
        private @Nullable Minecraft190Platform.BlockSounds blockSound;
        private @Nullable Minecraft100Platform.BlockColors blockColor;
        private @Nullable Minecraft1120Platform.BlockMobilities blockMobility;
        private @Nullable Minecraft100Platform.ItemRarities itemRarity;
        private @Nullable Minecraft190Platform.FluidSounds fluidSound;
        private @Nullable SoundChannels soundChannel;
        private @Nullable Minecraft1215Platform.BiomeColors biomeColor;
        private @Nullable Minecraft1160Platform.BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable Minecraft1180Platform.SpawnCategories spawnCategory;
        private @Nullable Minecraft1160Platform.RenderLayers renderLayer;
        private @Nullable Minecraft190Platform.ModelTransforms modelTransform;
        private @Nullable Minecraft100Platform.ModelLights modelLight;
        private @Nullable Minecraft100Platform.LightLayers lightLayer;
        private @Nullable Minecraft150Platform.Signals signal;

        public KeysImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1160Platform.BlockShapes blockShape() {
            if (this.blockShape == null) {
                this.blockShape = new Minecraft1160PlatformImpl.BlockShapesImpl(this.nexo);
            }
            return this.blockShape;
        }

        @Override
        public @NotNull Minecraft190Platform.BlockSounds blockSound() {
            if (this.blockSound == null) {
                this.blockSound = new Minecraft190PlatformImpl.BlockSoundsImpl(this.nexo);
            }
            return this.blockSound;
        }

        @Override
        public @NotNull Minecraft100Platform.BlockColors blockColor() {
            if (this.blockColor == null) {
                this.blockColor = new Minecraft100PlatformImpl.BlockColorsImpl(this.nexo);
            }
            return this.blockColor;
        }

        @Override
        public @NotNull Minecraft1120Platform.BlockMobilities blockMobility() {
            if (this.blockMobility == null) {
                this.blockMobility = new Minecraft1120PlatformImpl.BlockMobilitiesImpl(this.nexo);
            }
            return this.blockMobility;
        }

        @Override
        public @NotNull Minecraft100Platform.ItemRarities itemRarity() {
            if (this.itemRarity == null) {
                this.itemRarity = new Minecraft100PlatformImpl.ItemRaritiesImpl(this.nexo);
            }
            return this.itemRarity;
        }

        @Override
        public @NotNull Minecraft190Platform.FluidSounds fluidSound() {
            if (this.fluidSound == null) {
                this.fluidSound = new Minecraft190PlatformImpl.FluidSoundsImpl(this.nexo);
            }
            return this.fluidSound;
        }

        @Override
        public @NotNull SoundChannels soundChannel() {
            if (this.soundChannel == null) {
                this.soundChannel = new SoundChannelsImpl(this.nexo);
            }
            return this.soundChannel;
        }

        @Override
        public @NotNull Minecraft1215Platform.BiomeColors biomeColor() {
            if (this.biomeColor == null) {
                this.biomeColor = new Minecraft1215PlatformImpl.BiomeColorsImpl(this.nexo);
            }
            return this.biomeColor;
        }

        @Override
        public @NotNull Minecraft1160Platform.BiomeSounds biomeSound() {
            if (this.biomeSound == null) {
                this.biomeSound = new Minecraft1160PlatformImpl.BiomeSoundsImpl(this.nexo);
            }
            return this.biomeSound;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitation() {
            if (this.biomePrecipitation == null) {
                this.biomePrecipitation = new Minecraft100PlatformImpl.BiomePrecipitationsImpl(this.nexo);
            }
            return this.biomePrecipitation;
        }

        @Override
        public @NotNull Minecraft1180Platform.SpawnCategories spawnCategory() {
            if (this.spawnCategory == null) {
                this.spawnCategory = new Minecraft1180PlatformImpl.SpawnCategoriesImpl(this.nexo);
            }
            return this.spawnCategory;
        }

        @Override
        public @NotNull Minecraft1160Platform.RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new Minecraft1160PlatformImpl.RenderLayersImpl(this.nexo);
            }
            return this.renderLayer;
        }

        @Override
        public @NotNull Minecraft190Platform.ModelTransforms modelTransform() {
            if (this.modelTransform == null) {
                this.modelTransform = new Minecraft190PlatformImpl.ModelTransformsImpl(this.nexo);
            }
            return this.modelTransform;
        }

        @Override
        public @NotNull Minecraft100Platform.ModelLights modelLight() {
            if (this.modelLight == null) {
                this.modelLight = new Minecraft100PlatformImpl.ModelLightsImpl(this.nexo);
            }
            return this.modelLight;
        }

        @Override
        public @NotNull Minecraft100Platform.LightLayers lightLayer() {
            if (this.lightLayer == null) {
                this.lightLayer = new Minecraft100PlatformImpl.LightLayersImpl(this.nexo);
            }
            return this.lightLayer;
        }

        @Override
        public @NotNull Minecraft150Platform.Signals signal() {
            if (this.signal == null) {
                this.signal = new Minecraft150PlatformImpl.SignalsImpl(this.nexo);
            }
            return this.signal;
        }

    }

    static class BlocksImpl extends Minecraft1215PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> driedGhast() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dried_ghast"));
        }

    }

    static class ItemsImpl extends Minecraft1215PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> driedGhast() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dried_ghast"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> happyGhastSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "happy_ghast_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscTears() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_tears"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_harness"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowHarness() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_harness"));
        }

    }

    static class EntitiesImpl extends Minecraft1215PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> happyGhast() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "happy_ghast"));
        }

    }

    static class SoundsBlockImpl extends Minecraft1215PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> driedGhastAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> driedGhastAmbientWater() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.ambient_water"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> driedGhastBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> driedGhastFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> driedGhastPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> driedGhastPlaceInWater() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.place_in_water"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> driedGhastStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> driedGhastTransition() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dried_ghast.transition"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dryGrassAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.dry_grass.ambient"));
        }

    }

    static class SoundsEntityImpl extends Minecraft1215PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ghastlingAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.ghastling.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ghastlingDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.ghastling.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ghastlingHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.ghastling.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ghastlingSpawn() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.ghastling.spawn"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> happyGhastAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> happyGhastDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> happyGhastEquip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.equip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> happyGhastHarnessGogglesDown() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.harness_goggles_down"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> happyGhastHarnessGogglesUp() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.harness_goggles_up"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> happyGhastHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> happyGhastRiding() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.riding"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> happyGhastUnequip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.happy_ghast.unequip"));
        }

    }

    static class SoundsItemImpl extends Minecraft1212PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> horseArmorUnequip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.horse_armor.unequip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> leadBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.lead.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> leadTied() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.lead.tied"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> leadUntied() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.lead.untied"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> llamaCarpetUnequip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.llama_carpet.unequip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> saddleUnequip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.saddle.unequip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shearsSnip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.shears.snip"));
        }

    }

    static class SoundsMusicDiscImpl extends Minecraft1210PlatformImpl.SoundsMusicDiscImpl implements SoundsMusicDisc {

        public SoundsMusicDiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tears() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc.tears"));
        }

    }

    static class LootsBlockImpl extends Minecraft1215PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> driedGhast() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dried_ghast"));
        }

    }

    static class LootsEntityImpl extends Minecraft1214PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> happyGhast() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/happy_ghast"));
        }

    }

    static class CommandsImpl extends Minecraft1215PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> dialog() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "dialog"));
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> version() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "version"));
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> waypoint() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "waypoint"));
        }

    }

    static class AttributesImpl extends Minecraft1212PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> cameraDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "camera_distance"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> waypointReceiveRange() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waypoint_receive_range"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> waypointTransmitRange() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waypoint_transmit_range"));
        }

    }

    static class PropertiesBlockImpl extends Minecraft1215PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dried_ghast/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastHydration() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dried_ghast/hydration"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dried_ghast/waterlogged"));
        }

    }

    static class ShadersImpl extends Minecraft1215PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> panorama() {
            return get("shaders/core/panorama");
        }

        @Override
        public @Nullable Resource<Shader> sky() {
            return get("shaders/core/sky");
        }

        @Override
        public @Nullable Resource<Shader> stars() {
            return get("shaders/core/stars");
        }

    }

    static class ImagesBlockImpl extends Minecraft1215PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration0Bottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration0East() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration0North() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration0South() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration0Tentacles() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration0Top() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration0West() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration1Bottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration1East() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration1North() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration1South() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration1Tentacles() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration1Top() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration1West() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration2Bottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration2East() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration2North() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration2South() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration2Tentacles() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration2Top() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration2West() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration3Bottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration3East() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration3North() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration3South() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration3Tentacles() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration3Top() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> driedGhastHydration3West() {
            return null;
        }

    }

    static class ImagesEntityImpl extends Minecraft1215PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyBlackHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyBlueHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyBrownHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyCyanHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyGrayHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyGreenHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyLightBlueHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyLightGrayHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyLimeHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyMagentaHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyOrangeHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyPinkHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyPurpleHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyRedHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyWhiteHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHappyGhastBodyYellowHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> ghastHappyGhast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> ghastHappyGhastBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> ghastHappyGhastRopes() {
            return null;
        }

    }

    static class ImagesGuiImpl extends Minecraft1214PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> spritesDialogWarningButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesDialogWarningButtonDisabled() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesDialogWarningButtonHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesHudLocatorBarArrowDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesHudLocatorBarArrowUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesHudLocatorBarBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesHudLocatorBarDotBowtie() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesHudLocatorBarDotDefault0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesHudLocatorBarDotDefault1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesHudLocatorBarDotDefault2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesHudLocatorBarDotDefault3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesIconMusicNotes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesToastNowPlaying() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft1215PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blackHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blueHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brownHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cyanHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> grayHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> greenHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> happyGhastSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightBlueHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightGrayHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> limeHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> magentaHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> musicDiscTears() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangeHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pinkHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> purpleHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> whiteHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowHarness() {
            return null;
        }

    }

    static class ModelsBlockImpl extends Minecraft1215PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> driedGhast() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> driedGhastHydration0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> driedGhastHydration1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> driedGhastHydration2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> driedGhastHydration3() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft1215PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blackHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> happyGhastSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> musicDiscTears() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteHarness() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowHarness() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft1215PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag happyGhastAvoids() {
            return Feature.Tag.of("minecraft", "happy_ghast_avoids");
        }

        @Override
        public @NotNull Feature.Tag triggersAmbientDesertDryVegetationBlockSounds() {
            return Feature.Tag.of("minecraft", "triggers_ambient_desert_dry_vegetation_block_sounds");
        }

        @Override
        public @NotNull Feature.Tag triggersAmbientDesertSandBlockSounds() {
            return Feature.Tag.of("minecraft", "triggers_ambient_desert_sand_block_sounds");
        }

        @Override
        public @NotNull Feature.Tag triggersAmbientDriedGhastBlockSounds() {
            return Feature.Tag.of("minecraft", "triggers_ambient_dried_ghast_block_sounds");
        }

    }

    static class ItemTagsImpl extends Minecraft1215PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag happyGhastFood() {
            return Feature.Tag.of("minecraft", "happy_ghast_food");
        }

        @Override
        public @NotNull Feature.Tag happyGhastTemptItems() {
            return Feature.Tag.of("minecraft", "happy_ghast_tempt_items");
        }

        @Override
        public @NotNull Feature.Tag harnesses() {
            return Feature.Tag.of("minecraft", "harnesses");
        }

    }

    static class EntityTagsImpl extends Minecraft1215PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag canEquipHarness() {
            return Feature.Tag.of("minecraft", "can_equip_harness");
        }

        @Override
        public @NotNull Feature.Tag followableFriendlyMobs() {
            return Feature.Tag.of("minecraft", "followable_friendly_mobs");
        }

    }

    static class SoundChannelsImpl extends Minecraft190PlatformImpl.SoundChannelsImpl implements SoundChannels {

        public SoundChannelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Key<Key.SoundChannel> ui() {
            return null;
        }

    }

}
