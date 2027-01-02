package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft12111Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1212Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1214Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1215Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1216Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1217Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1219Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2610Platform;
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

public final class Minecraft2610PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft2610Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Minecraft12111Platform.Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1214Platform.Biomes biomes;
    private @Nullable Minecraft1215Platform.Decorations decorations;
    private @Nullable Minecraft1210Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Data data;
    private @Nullable Minecraft1216Platform.Attributes attributes;
    private @Nullable Minecraft1219Platform.Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable Tags tags;
    private @Nullable Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft2610PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "26.1";
    }

    @Override
    public int dataVersion() {
        return 4786;
    }

    @Override
    public int assetVersion() {
        return 84;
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
    public @NotNull Minecraft12111Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft12111PlatformImpl.EntitiesImpl(this.nexo);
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
    public @NotNull Particles particles() {
        if (this.particles == null) {
            this.particles = new ParticlesImpl(this.nexo);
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
    public @NotNull Data data() {
        if (this.data == null) {
            this.data = new DataImpl(this.nexo);
        }
        return this.data;
    }

    @Override
    public @NotNull Minecraft1216Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1216PlatformImpl.AttributesImpl(this.nexo);
        }
        return this.attributes;
    }

    @Override
    public @NotNull Minecraft1219Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1219PlatformImpl.PropertiesImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(1060, Minecraft1219PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1333, Minecraft1219PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(127, Minecraft1215PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1605, Minecraft1216PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(109, Minecraft1205PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1219PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(229, Minecraft1215PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1811, Minecraft1219PlatformImpl::applyDataMap));
        return Map.copyOf(result);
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
        private @Nullable Minecraft1217Platform.SoundsMusicDisc musicDisc;
        private @Nullable Minecraft1160Platform.SoundsParticle particle;
        private @Nullable Minecraft1212Platform.SoundsUi ui;
        private @Nullable Minecraft1219Platform.SoundsWeather weather;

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
        public @NotNull Minecraft1217Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft1217PlatformImpl.SoundsMusicDiscImpl(this.nexo);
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
        public @NotNull Minecraft1219Platform.SoundsWeather weather() {
            if (this.weather == null) {
                this.weather = new Minecraft1219PlatformImpl.SoundsWeatherImpl(this.nexo);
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
        private @Nullable Minecraft1219Platform.LootsBrush brush;
        private @Nullable Minecraft1219Platform.LootsCarve carve;
        private @Nullable Minecraft1219Platform.LootsChargedCreeper chargedCreeper;
        private @Nullable Minecraft1205Platform.LootsChest chest;
        private @Nullable Minecraft1203Platform.LootsDispenser dispenser;
        private @Nullable Minecraft12111Platform.LootsEntity entity;
        private @Nullable Minecraft1205Platform.LootsEquipment equipment;
        private @Nullable Minecraft1219Platform.LootsGameplay gameplay;
        private @Nullable Minecraft1219Platform.LootsHarvest harvest;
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
        public @NotNull Minecraft1219Platform.LootsBrush brush() {
            if (this.brush == null) {
                this.brush = new Minecraft1219PlatformImpl.LootsBrushImpl(this.nexo);
            }
            return this.brush;
        }

        @Override
        public @NotNull Minecraft1219Platform.LootsCarve carve() {
            if (this.carve == null) {
                this.carve = new Minecraft1219PlatformImpl.LootsCarveImpl(this.nexo);
            }
            return this.carve;
        }

        @Override
        public @NotNull Minecraft1219Platform.LootsChargedCreeper chargedCreeper() {
            if (this.chargedCreeper == null) {
                this.chargedCreeper = new Minecraft1219PlatformImpl.LootsChargedCreeperImpl(this.nexo);
            }
            return this.chargedCreeper;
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
        public @NotNull Minecraft12111Platform.LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft12111PlatformImpl.LootsEntityImpl(this.nexo);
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
        public @NotNull Minecraft1219Platform.LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new Minecraft1219PlatformImpl.LootsGameplayImpl(this.nexo);
            }
            return this.gameplay;
        }

        @Override
        public @NotNull Minecraft1219Platform.LootsHarvest harvest() {
            if (this.harvest == null) {
                this.harvest = new Minecraft1219PlatformImpl.LootsHarvestImpl(this.nexo);
            }
            return this.harvest;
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

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ImagesBlock block;
        private @Nullable Minecraft1215Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable ImagesEntity entity;
        private @Nullable Minecraft12111Platform.ImagesEnvironment environment;
        private @Nullable Minecraft1200Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable Minecraft12111Platform.ImagesItem item;
        private @Nullable Minecraft1205Platform.ImagesMap map;
        private @Nullable Minecraft1219Platform.ImagesMisc misc;
        private @Nullable Minecraft12111Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1217Platform.ImagesPainting painting;
        private @Nullable Minecraft1219Platform.ImagesParticle particle;
        private @Nullable Minecraft1219Platform.ImagesTrims trims;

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
        public @NotNull Minecraft12111Platform.ImagesEnvironment environment() {
            if (this.environment == null) {
                this.environment = new Minecraft12111PlatformImpl.ImagesEnvironmentImpl(this.nexo);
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
        public @NotNull Minecraft12111Platform.ImagesItem item() {
            if (this.item == null) {
                this.item = new Minecraft12111PlatformImpl.ImagesItemImpl(this.nexo);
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
        public @NotNull Minecraft1219Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft1219PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull Minecraft12111Platform.ImagesMobEffect mobEffect() {
            if (this.mobEffect == null) {
                this.mobEffect = new Minecraft12111PlatformImpl.ImagesMobEffectImpl(this.nexo);
            }
            return this.mobEffect;
        }

        @Override
        public @NotNull Minecraft1217Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft1217PlatformImpl.ImagesPaintingImpl(this.nexo);
            }
            return this.painting;
        }

        @Override
        public @NotNull Minecraft1219Platform.ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft1219PlatformImpl.ImagesParticleImpl(this.nexo);
            }
            return this.particle;
        }

        @Override
        public @NotNull Minecraft1219Platform.ImagesTrims trims() {
            if (this.trims == null) {
                this.trims = new Minecraft1219PlatformImpl.ImagesTrimsImpl(this.nexo);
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
        private @Nullable FluidTags fluid;
        private @Nullable EntityTags entity;
        private @Nullable Minecraft1160Platform.RecipeTags recipe;
        private @Nullable Minecraft12111Platform.BiomeTags biome;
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
        public @NotNull FluidTags fluid() {
            if (this.fluid == null) {
                this.fluid = new FluidTagsImpl();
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
        public @NotNull Minecraft12111Platform.BiomeTags biome() {
            if (this.biome == null) {
                this.biome = new Minecraft12111PlatformImpl.BiomeTagsImpl();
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
        private @Nullable Minecraft1216Platform.SoundChannels soundChannel;
        private @Nullable Minecraft1215Platform.BiomeColors biomeColor;
        private @Nullable Minecraft1160Platform.BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable Minecraft1180Platform.SpawnCategories spawnCategory;
        private @Nullable RenderLayers renderLayer;
        private @Nullable Minecraft1219Platform.ModelTransforms modelTransform;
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
        public @NotNull Minecraft1216Platform.SoundChannels soundChannel() {
            if (this.soundChannel == null) {
                this.soundChannel = new Minecraft1216PlatformImpl.SoundChannelsImpl(this.nexo);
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
        public @NotNull RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new RenderLayersImpl(this.nexo);
            }
            return this.renderLayer;
        }

        @Override
        public @NotNull Minecraft1219Platform.ModelTransforms modelTransform() {
            if (this.modelTransform == null) {
                this.modelTransform = new Minecraft1219PlatformImpl.ModelTransformsImpl(this.nexo);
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

    static class BlocksImpl extends Minecraft1219PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> goldenDandelion() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "golden_dandelion"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedGoldenDandelion() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_golden_dandelion"));
        }

    }

    static class ItemsImpl extends Minecraft12111PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenDandelion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_dandelion"));
        }

    }

    static class SoundsBlockImpl extends Minecraft1219PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockTrumpet() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.note_block.trumpet"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockTrumpetExposed() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.note_block.trumpet_exposed"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockTrumpetOxidized() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.note_block.trumpet_oxidized"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockTrumpetWeathered() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.note_block.trumpet_weathered"));
        }

    }

    static class SoundsEntityImpl extends Minecraft12111PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyCatAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyCatBegForFood() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.beg_for_food"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyCatDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyCatEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyCatHiss() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.hiss"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyCatHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyCatPurr() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.purr"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyCatPurreow() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.purreow"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyCatStrayAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_cat.stray_ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyChickenAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_chicken.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyChickenDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_chicken.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyChickenHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_chicken.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyChickenStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_chicken.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyHorseAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyHorseAngry() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.angry"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyHorseBreathe() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.breathe"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyHorseDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyHorseEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyHorseHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyHorseLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyHorseStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_horse.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyPigAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_pig.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyPigDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_pig.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyPigEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_pig.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyPigHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_pig.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyPigStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_pig.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyWolfAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyWolfDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyWolfGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyWolfHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyWolfPant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyWolfStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyWolfWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_wolf.whine"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catRoyalAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catRoyalBegForFood() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.beg_for_food"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catRoyalDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catRoyalEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catRoyalHiss() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.hiss"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catRoyalHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catRoyalPurr() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.purr"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catRoyalPurreow() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.purreow"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catRoyalStrayAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cat_royal.stray_ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chickenPickyAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.chicken_picky.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chickenPickyDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.chicken_picky.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chickenPickyHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.chicken_picky.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cowMoodyAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cow_moody.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cowMoodyDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cow_moody.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cowMoodyHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cow_moody.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cowMoodyStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cow_moody.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigBigAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_big.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigBigDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_big.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigBigEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_big.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigBigHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_big.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigMiniAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_mini.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigMiniDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_mini.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigMiniEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_mini.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigMiniHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.pig_mini.hurt"));
        }

    }

    static class SoundsItemImpl extends Minecraft12111PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goldenDandelionUnuse() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.golden_dandelion.unuse"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goldenDandelionUse() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.golden_dandelion.use"));
        }

    }

    static class ParticlesImpl extends Minecraft1219PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> pauseMobGrowth() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "pause_mob_growth"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> resetMobGrowth() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "reset_mob_growth"));
        }

    }

    static class LootsBlockImpl extends Minecraft1219PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> goldenDandelion() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/golden_dandelion"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedGoldenDandelion() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/potted_golden_dandelion"));
        }

    }

    static class CommandsImpl extends Minecraft12111PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> swing() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "swing"));
        }

    }

    static class DataImpl extends Minecraft12111PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> additionalTradeCost() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "additional_trade_cost"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> catSoundVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cat/sound_variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> chickenSoundVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chicken/sound_variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> cowSoundVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cow/sound_variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> dye() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dye"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> pigSoundVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pig/sound_variant"));
        }

    }

    static class ShadersImpl extends Minecraft12111PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> item() {
            return get("shaders/core/item");
        }

    }

    static class ImagesBlockImpl extends Minecraft1219PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> goldenDandelion() {
            return null;
        }

    }

    static class ImagesEntityImpl extends Minecraft12111PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> armadilloArmadillo() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> armadilloArmadilloBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> armorstandArmorstand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> axolotlAxolotlBlueBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> axolotlAxolotlCyanBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> axolotlAxolotlGoldBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> axolotlAxolotlLucyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> axolotlAxolotlWildBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bannerBannerBase() {
            return get("textures/entity/banner_base.png");
        }

        @Override
        public @Nullable Resource<Image> batBat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> beaconBeaconBeam() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bearPolarbearBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> beeBeeAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> beeBeeAngryNectarBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> beeBeeBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> beeBeeNectarBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blazeBlaze() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> camelCamelBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catCatAllBlack() {
            return get("textures/entity/cat/all_black.png");
        }

        @Override
        public @Nullable Resource<Image> catCatAllBlackBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catCatBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catCatBlackBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catCatBritishShorthair() {
            return get("textures/entity/cat/british_shorthair.png");
        }

        @Override
        public @Nullable Resource<Image> catCatBritishShorthairBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catCatCalico() {
            return get("textures/entity/cat/calico.png");
        }

        @Override
        public @Nullable Resource<Image> catCatCalicoBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catCatCollarBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catCatJellie() {
            return get("textures/entity/cat/jellie.png");
        }

        @Override
        public @Nullable Resource<Image> catCatJellieBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catCatPersian() {
            return get("textures/entity/cat/persian.png");
        }

        @Override
        public @Nullable Resource<Image> catCatPersianBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catCatRagdoll() {
            return get("textures/entity/cat/ragdoll.png");
        }

        @Override
        public @Nullable Resource<Image> catCatRagdollBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catCatRed() {
            return get("textures/entity/cat/red.png");
        }

        @Override
        public @Nullable Resource<Image> catCatRedBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catCatSiamese() {
            return get("textures/entity/cat/siamese.png");
        }

        @Override
        public @Nullable Resource<Image> catCatSiameseBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catCatTabby() {
            return get("textures/entity/cat/tabby.png");
        }

        @Override
        public @Nullable Resource<Image> catCatTabbyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catCatWhite() {
            return get("textures/entity/cat/white.png");
        }

        @Override
        public @Nullable Resource<Image> catCatWhiteBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catOcelotBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chickenChickenCold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chickenChickenColdBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chickenChickenTemperate() {
            return get("textures/entity/chicken.png");
        }

        @Override
        public @Nullable Resource<Image> chickenChickenTemperateBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chickenChickenWarm() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chickenChickenWarmBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemCopperGolemExposed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemCopperGolemEyesExposed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemCopperGolemEyesOxidized() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemCopperGolemEyesWeathered() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemCopperGolemOxidized() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemCopperGolemWeathered() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cowCowCold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cowCowColdBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cowCowTemperate() {
            return get("textures/entity/cow/cow.png");
        }

        @Override
        public @Nullable Resource<Image> cowCowTemperateBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cowCowWarm() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cowCowWarmBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cowMooshroomBrown() {
            return get("textures/entity/cow/brown_mooshroom.png");
        }

        @Override
        public @Nullable Resource<Image> cowMooshroomBrownBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cowMooshroomRed() {
            return get("textures/entity/cow/red_mooshroom.png");
        }

        @Override
        public @Nullable Resource<Image> cowMooshroomRedBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> dolphinDolphin() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> dolphinDolphinBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> enchantmentEnchantingTableBook() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> endPortalEndGatewayBeam() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> endPortalEndPortal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> endermiteEndermite() {
            return get("textures/entity/endermite.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidBabyChainmail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidBabyCopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidBabyDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidBabyGold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidBabyIron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidBabyLeather() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidBabyLeatherOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidBabyNetherite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidBabyTurtleScute() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentLlamaBodyTraderLlamaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> experienceExperienceOrb() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fishingFishingHook() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> foxFoxBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> foxFoxSleepBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> foxFoxSnow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> foxFoxSnowBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> foxFoxSnowSleep() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> foxFoxSnowSleepBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> frogFrogCold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> frogFrogTemperate() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> frogFrogWarm() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> goatGoatBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guardianGuardian() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guardianGuardianBeam() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guardianGuardianElder() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> hoglinHoglinBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> hoglinZoglinBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseDonkeyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseHorseBlackBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseHorseBrownBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseHorseChestnutBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseHorseCreamyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseHorseDarkbrownBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseHorseGrayBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseHorseMarkingsBlackdotsBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseHorseMarkingsWhiteBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseHorseMarkingsWhitedotsBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseHorseMarkingsWhitefieldBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseHorseSkeletonBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseHorseWhiteBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseHorseZombieBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseMuleBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leadKnotLeadKnot() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> llamaLlamaBrownBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> llamaLlamaCreamyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> llamaLlamaGrayBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> llamaLlamaSpit() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> llamaLlamaWhiteBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> minecartMinecart() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaAggressivePandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaBrownPandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaLazyPandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaPandaAggressive() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaPandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaPandaBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaPandaLazy() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaPandaPlayful() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaPandaWeak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaPandaWorried() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaPlayfulPandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaWeakPandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaWorriedPandaBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> phantomPhantom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> phantomPhantomEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pigPigCold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pigPigColdBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pigPigTemperate() {
            return get("textures/entity/pig/pig.png");
        }

        @Override
        public @Nullable Resource<Image> pigPigTemperateBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pigPigWarm() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pigPigWarmBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> piglinPiglinBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> piglinZombifiedPiglinBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> projectilesArrowSpectral() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> projectilesArrowTipped() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitBlack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitBlackBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitBrown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitBrownBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitCaerbannog() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitCaerbannogBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitGold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitGoldBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitSalt() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitSaltBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitToast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitToastBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitWhiteBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitWhiteSplotched() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitRabbitWhiteSplotchedBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sheepSheepBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sheepSheepWoolBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> shieldShieldBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> shieldShieldBaseNopattern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> silverfishSilverfish() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> snifferSnifflet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> snowGolemSnowGolem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spiderSpiderEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> squidGlowSquidBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> squidSquidBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> striderStriderBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> striderStriderColdBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> tridentTrident() {
            return get("textures/entity/trident.png");
        }

        @Override
        public @Nullable Resource<Image> tridentTridentRiptide() {
            return get("textures/entity/trident_riptide.png");
        }

        @Override
        public @Nullable Resource<Image> turtleTurtle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> turtleTurtleBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> villagerBabyDesert() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> villagerBabyJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> villagerBabyPlains() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> villagerBabySavanna() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> villagerBabySnow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> villagerBabySwamp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> villagerBabyTaiga() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> villagerVillagerBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wanderingTraderWanderingTrader() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> witchWitch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfAshenAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfAshenBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfAshenTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfBlackAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfBlackBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfBlackTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfChestnutAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfChestnutBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfChestnutTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfCollarBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfRustyAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfRustyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfRustyTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfSnowyAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfSnowyBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfSnowyTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfSpottedAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfSpottedBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfSpottedTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfStripedAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfStripedBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfStripedTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfWoodsAngryBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfWoodsBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfWolfWoodsTameBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieDrownedBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieDrownedOuterLayerBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieHuskBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieZombieBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerBabyDesert() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerBabyJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerBabyPlains() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerBabySavanna() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerBabySnow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerBabySwamp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerBabyTaiga() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerZombieVillagerBaby() {
            return null;
        }

    }

    static class ImagesGuiImpl extends Minecraft12111PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetPreedit() {
            return null;
        }

    }

    static class ModelsBlockImpl extends Minecraft1219PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> goldenDandelion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pottedGoldenDandelion() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft12111PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> goldenDandelion() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft12111PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag beneathBambooPodzolReplaceable() {
            return Feature.Tag.of("minecraft", "beneath_bamboo_podzol_replaceable");
        }

        @Override
        public @NotNull Feature.Tag beneathTreePodzolReplaceable() {
            return Feature.Tag.of("minecraft", "beneath_tree_podzol_replaceable");
        }

        @Override
        public @NotNull Feature.Tag cannotReplaceBelowTreeTrunk() {
            return Feature.Tag.of("minecraft", "cannot_replace_below_tree_trunk");
        }

        @Override
        public @NotNull Feature.Tag cannotSupportKelp() {
            return Feature.Tag.of("minecraft", "cannot_support_kelp");
        }

        @Override
        public @NotNull Feature.Tag cannotSupportSeagrass() {
            return Feature.Tag.of("minecraft", "cannot_support_seagrass");
        }

        @Override
        public @NotNull Feature.Tag cannotSupportSnowLayer() {
            return Feature.Tag.of("minecraft", "cannot_support_snow_layer");
        }

        @Override
        public @NotNull Feature.Tag enablesBubbleColumnDragDown() {
            return Feature.Tag.of("minecraft", "enables_bubble_column_drag_down");
        }

        @Override
        public @NotNull Feature.Tag enablesBubbleColumnPushUp() {
            return Feature.Tag.of("minecraft", "enables_bubble_column_push_up");
        }

        @Override
        public @NotNull Feature.Tag forestRockCanPlaceOn() {
            return Feature.Tag.of("minecraft", "forest_rock_can_place_on");
        }

        @Override
        public @NotNull Feature.Tag grassBlocks() {
            return Feature.Tag.of("minecraft", "grass_blocks");
        }

        @Override
        public @NotNull Feature.Tag growsCrops() {
            return Feature.Tag.of("minecraft", "grows_crops");
        }

        @Override
        public @NotNull Feature.Tag hugeBrownMushroomCanPlaceOn() {
            return Feature.Tag.of("minecraft", "huge_brown_mushroom_can_place_on");
        }

        @Override
        public @NotNull Feature.Tag hugeRedMushroomCanPlaceOn() {
            return Feature.Tag.of("minecraft", "huge_red_mushroom_can_place_on");
        }

        @Override
        public @NotNull Feature.Tag iceSpikeReplaceable() {
            return Feature.Tag.of("minecraft", "ice_spike_replaceable");
        }

        @Override
        public @NotNull Feature.Tag mossBlocks() {
            return Feature.Tag.of("minecraft", "moss_blocks");
        }

        @Override
        public @NotNull Feature.Tag mud() {
            return Feature.Tag.of("minecraft", "mud");
        }

        @Override
        public @NotNull Feature.Tag overridesMushroomLightRequirement() {
            return Feature.Tag.of("minecraft", "overrides_mushroom_light_requirement");
        }

        @Override
        public @NotNull Feature.Tag preventsNearbyLeafDecay() {
            return Feature.Tag.of("minecraft", "prevents_nearby_leaf_decay");
        }

        @Override
        public @NotNull Feature.Tag substrateOverworld() {
            return Feature.Tag.of("minecraft", "substrate_overworld");
        }

        @Override
        public @NotNull Feature.Tag supportOverrideCactusFlower() {
            return Feature.Tag.of("minecraft", "support_override_cactus_flower");
        }

        @Override
        public @NotNull Feature.Tag supportOverrideSnowLayer() {
            return Feature.Tag.of("minecraft", "support_override_snow_layer");
        }

        @Override
        public @NotNull Feature.Tag supportsAzalea() {
            return Feature.Tag.of("minecraft", "supports_azalea");
        }

        @Override
        public @NotNull Feature.Tag supportsBamboo() {
            return Feature.Tag.of("minecraft", "supports_bamboo");
        }

        @Override
        public @NotNull Feature.Tag supportsBigDripleaf() {
            return Feature.Tag.of("minecraft", "supports_big_dripleaf");
        }

        @Override
        public @NotNull Feature.Tag supportsCactus() {
            return Feature.Tag.of("minecraft", "supports_cactus");
        }

        @Override
        public @NotNull Feature.Tag supportsChorusFlower() {
            return Feature.Tag.of("minecraft", "supports_chorus_flower");
        }

        @Override
        public @NotNull Feature.Tag supportsChorusPlant() {
            return Feature.Tag.of("minecraft", "supports_chorus_plant");
        }

        @Override
        public @NotNull Feature.Tag supportsCocoa() {
            return Feature.Tag.of("minecraft", "supports_cocoa");
        }

        @Override
        public @NotNull Feature.Tag supportsCrimsonFungus() {
            return Feature.Tag.of("minecraft", "supports_crimson_fungus");
        }

        @Override
        public @NotNull Feature.Tag supportsCrimsonRoots() {
            return Feature.Tag.of("minecraft", "supports_crimson_roots");
        }

        @Override
        public @NotNull Feature.Tag supportsCrops() {
            return Feature.Tag.of("minecraft", "supports_crops");
        }

        @Override
        public @NotNull Feature.Tag supportsDryVegetation() {
            return Feature.Tag.of("minecraft", "supports_dry_vegetation");
        }

        @Override
        public @NotNull Feature.Tag supportsFrogspawn() {
            return Feature.Tag.of("minecraft", "supports_frogspawn");
        }

        @Override
        public @NotNull Feature.Tag supportsHangingMangrovePropagule() {
            return Feature.Tag.of("minecraft", "supports_hanging_mangrove_propagule");
        }

        @Override
        public @NotNull Feature.Tag supportsLilyPad() {
            return Feature.Tag.of("minecraft", "supports_lily_pad");
        }

        @Override
        public @NotNull Feature.Tag supportsMangrovePropagule() {
            return Feature.Tag.of("minecraft", "supports_mangrove_propagule");
        }

        @Override
        public @NotNull Feature.Tag supportsMelonStem() {
            return Feature.Tag.of("minecraft", "supports_melon_stem");
        }

        @Override
        public @NotNull Feature.Tag supportsMelonStemFruit() {
            return Feature.Tag.of("minecraft", "supports_melon_stem_fruit");
        }

        @Override
        public @NotNull Feature.Tag supportsNetherSprouts() {
            return Feature.Tag.of("minecraft", "supports_nether_sprouts");
        }

        @Override
        public @NotNull Feature.Tag supportsNetherWart() {
            return Feature.Tag.of("minecraft", "supports_nether_wart");
        }

        @Override
        public @NotNull Feature.Tag supportsPumpkinStem() {
            return Feature.Tag.of("minecraft", "supports_pumpkin_stem");
        }

        @Override
        public @NotNull Feature.Tag supportsPumpkinStemFruit() {
            return Feature.Tag.of("minecraft", "supports_pumpkin_stem_fruit");
        }

        @Override
        public @NotNull Feature.Tag supportsSmallDripleaf() {
            return Feature.Tag.of("minecraft", "supports_small_dripleaf");
        }

        @Override
        public @NotNull Feature.Tag supportsStemCrops() {
            return Feature.Tag.of("minecraft", "supports_stem_crops");
        }

        @Override
        public @NotNull Feature.Tag supportsStemFruit() {
            return Feature.Tag.of("minecraft", "supports_stem_fruit");
        }

        @Override
        public @NotNull Feature.Tag supportsSugarCane() {
            return Feature.Tag.of("minecraft", "supports_sugar_cane");
        }

        @Override
        public @NotNull Feature.Tag supportsSugarCaneAdjacently() {
            return Feature.Tag.of("minecraft", "supports_sugar_cane_adjacently");
        }

        @Override
        public @NotNull Feature.Tag supportsVegetation() {
            return Feature.Tag.of("minecraft", "supports_vegetation");
        }

        @Override
        public @NotNull Feature.Tag supportsWarpedFungus() {
            return Feature.Tag.of("minecraft", "supports_warped_fungus");
        }

        @Override
        public @NotNull Feature.Tag supportsWarpedRoots() {
            return Feature.Tag.of("minecraft", "supports_warped_roots");
        }

        @Override
        public @NotNull Feature.Tag supportsWitherRose() {
            return Feature.Tag.of("minecraft", "supports_wither_rose");
        }

    }

    static class ItemTagsImpl extends Minecraft12111PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag catCollarDyes() {
            return Feature.Tag.of("minecraft", "cat_collar_dyes");
        }

        @Override
        public @NotNull Feature.Tag cauldronCanRemoveDye() {
            return Feature.Tag.of("minecraft", "cauldron_can_remove_dye");
        }

        @Override
        public @NotNull Feature.Tag dyes() {
            return Feature.Tag.of("minecraft", "dyes");
        }

        @Override
        public @NotNull Feature.Tag grassBlocks() {
            return Feature.Tag.of("minecraft", "grass_blocks");
        }

        @Override
        public @NotNull Feature.Tag loomDyes() {
            return Feature.Tag.of("minecraft", "loom_dyes");
        }

        @Override
        public @NotNull Feature.Tag loomPatterns() {
            return Feature.Tag.of("minecraft", "loom_patterns");
        }

        @Override
        public @NotNull Feature.Tag metalNuggets() {
            return Feature.Tag.of("minecraft", "metal_nuggets");
        }

        @Override
        public @NotNull Feature.Tag mossBlocks() {
            return Feature.Tag.of("minecraft", "moss_blocks");
        }

        @Override
        public @NotNull Feature.Tag mud() {
            return Feature.Tag.of("minecraft", "mud");
        }

        @Override
        public @NotNull Feature.Tag wolfCollarDyes() {
            return Feature.Tag.of("minecraft", "wolf_collar_dyes");
        }

    }

    static class FluidTagsImpl extends Minecraft1130PlatformImpl.FluidTagsImpl implements FluidTags {

        @Override
        public @NotNull Feature.Tag bubbleColumnCanOccupy() {
            return Feature.Tag.of("minecraft", "bubble_column_can_occupy");
        }

        @Override
        public @NotNull Feature.Tag supportsFrogspawn() {
            return Feature.Tag.of("minecraft", "supports_frogspawn");
        }

        @Override
        public @NotNull Feature.Tag supportsLilyPad() {
            return Feature.Tag.of("minecraft", "supports_lily_pad");
        }

        @Override
        public @NotNull Feature.Tag supportsSugarCaneAdjacently() {
            return Feature.Tag.of("minecraft", "supports_sugar_cane_adjacently");
        }

    }

    static class EntityTagsImpl extends Minecraft12111PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag cannotBeAgeLocked() {
            return Feature.Tag.of("minecraft", "cannot_be_age_locked");
        }

    }

    static class RenderLayersImpl implements RenderLayers {

        protected final @NotNull NexoMinecraft nexo;

        public RenderLayersImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.RenderLayer> cutout() {
            return this.nexo.createKey("minecraft", "cutout");
        }

        @Override
        public @NotNull Key<Key.RenderLayer> solid() {
            return this.nexo.createKey("minecraft", "solid");
        }

        @Override
        public @NotNull Key<Key.RenderLayer> translucent() {
            return this.nexo.createKey("minecraft", "translucent");
        }

    }

}
