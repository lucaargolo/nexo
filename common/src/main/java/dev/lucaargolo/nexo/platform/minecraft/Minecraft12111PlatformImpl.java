package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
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

public final class Minecraft12111PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft12111Platform {

    private @Nullable Minecraft1219Platform.Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1219Platform.Particles particles;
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

    public Minecraft12111PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21.11";
    }

    @Override
    public int dataVersion() {
        return 4671;
    }

    @Override
    public int assetVersion() {
        return 75;
    }

    @Override
    public @NotNull Minecraft1219Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1219PlatformImpl.BlocksImpl(this.nexo);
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
    public @NotNull Minecraft1219Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1219PlatformImpl.ParticlesImpl(this.nexo);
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
        private @Nullable Minecraft1219Platform.SoundsBlock block;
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
        public @NotNull Minecraft1219Platform.SoundsBlock block() {
            if (this.block == null) {
                this.block = new Minecraft1219PlatformImpl.SoundsBlockImpl(this.nexo);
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
        private @Nullable Minecraft1219Platform.LootsBlock block;
        private @Nullable Minecraft1219Platform.LootsBrush brush;
        private @Nullable Minecraft1219Platform.LootsCarve carve;
        private @Nullable Minecraft1219Platform.LootsChargedCreeper chargedCreeper;
        private @Nullable Minecraft1205Platform.LootsChest chest;
        private @Nullable Minecraft1203Platform.LootsDispenser dispenser;
        private @Nullable LootsEntity entity;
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
        public @NotNull Minecraft1219Platform.LootsBlock block() {
            if (this.block == null) {
                this.block = new Minecraft1219PlatformImpl.LootsBlockImpl(this.nexo);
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
        private @Nullable Minecraft1219Platform.ImagesBlock block;
        private @Nullable Minecraft1215Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable ImagesEntity entity;
        private @Nullable ImagesEnvironment environment;
        private @Nullable Minecraft1200Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft1205Platform.ImagesMap map;
        private @Nullable Minecraft1219Platform.ImagesMisc misc;
        private @Nullable ImagesMobEffect mobEffect;
        private @Nullable Minecraft1217Platform.ImagesPainting painting;
        private @Nullable Minecraft1219Platform.ImagesParticle particle;
        private @Nullable Minecraft1219Platform.ImagesTrims trims;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1219Platform.ImagesBlock block() {
            if (this.block == null) {
                this.block = new Minecraft1219PlatformImpl.ImagesBlockImpl(this.nexo);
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
        public @NotNull ImagesEnvironment environment() {
            if (this.environment == null) {
                this.environment = new ImagesEnvironmentImpl(this.nexo);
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
        public @NotNull Minecraft1219Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft1219PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull ImagesMobEffect mobEffect() {
            if (this.mobEffect == null) {
                this.mobEffect = new ImagesMobEffectImpl(this.nexo);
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
        private @Nullable Minecraft1219Platform.ModelsBlock block;
        private @Nullable ModelsItem item;

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1219Platform.ModelsBlock block() {
            if (this.block == null) {
                this.block = new Minecraft1219PlatformImpl.ModelsBlockImpl(this.nexo);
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
        private @Nullable BiomeTags biome;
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
        public @NotNull BiomeTags biome() {
            if (this.biome == null) {
                this.biome = new BiomeTagsImpl();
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

    static class ItemsImpl extends Minecraft1219PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> camelHuskSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "camel_husk_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperNautilusArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_nautilus_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondNautilusArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_nautilus_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "diamond_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenNautilusArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_nautilus_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "golden_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironNautilusArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_nautilus_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "iron_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> nautilusSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "nautilus_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteHorseArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_horse_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteNautilusArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_nautilus_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netheriteSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "netherite_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> parchedSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "parched_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stone_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> woodenSpear() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wooden_spear"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> zombieNautilusSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "zombie_nautilus_spawn_egg"));
        }

    }

    static class EntitiesImpl extends Minecraft1219PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> camelHusk() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "camel_husk"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> nautilus() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "nautilus"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> parched() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "parched"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> zombieNautilus() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "zombie_nautilus"));
        }

    }

    static class SoundsEntityImpl extends Minecraft1219PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyNautilusAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyNautilusAmbientLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.ambient_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyNautilusDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyNautilusDeathLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.death_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyNautilusEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyNautilusHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyNautilusHurtLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.hurt_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> babyNautilusSwim() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.baby_nautilus.swim"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelHuskAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelHuskDash() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.dash"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelHuskDashReady() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.dash_ready"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelHuskDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelHuskEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelHuskHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelHuskSaddle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.saddle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelHuskSit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.sit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelHuskStand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.stand"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelHuskStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> camelHuskStepSand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.camel_husk.step_sand"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusAmbientLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.ambient_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusDash() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.dash"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusDashLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.dash_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusDashReady() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.dash_ready"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusDashReadyLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.dash_ready_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusDeathLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.death_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusHurtLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.hurt_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusRiding() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.riding"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusSwim() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.nautilus.swim"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parchedAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parched.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parchedDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parched.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parchedHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parched.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parchedStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parched.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateCamelHusk() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parrot.imitate.camel_husk"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateParched() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parrot.imitate.parched"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateZombieHorse() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parrot.imitate.zombie_horse"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateZombieNautilus() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parrot.imitate.zombie_nautilus"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieHorseAngry() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_horse.angry"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieHorseEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_horse.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieNautilusAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieNautilusAmbientLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.ambient_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieNautilusDash() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.dash"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieNautilusDashLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.dash_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieNautilusDashReady() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.dash_ready"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieNautilusDashReadyLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.dash_ready_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieNautilusDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieNautilusDeathLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.death_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieNautilusEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieNautilusHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieNautilusHurtLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.hurt_land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieNautilusSwim() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.swim"));
        }

    }

    static class SoundsItemImpl extends Minecraft1219PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorEquipNautilus() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.armor.equip_nautilus"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorUnequipNautilus() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.armor.unequip_nautilus"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusSaddleEquip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.nautilus_saddle_equip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> nautilusSaddleUnderwaterEquip() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.nautilus_saddle_underwater_equip"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spearAttack() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear.attack"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spearHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spearLunge1() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear.lunge_1"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spearLunge2() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear.lunge_2"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spearLunge3() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear.lunge_3"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spearUse() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear.use"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spearWoodAttack() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear_wood.attack"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spearWoodHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear_wood.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spearWoodUse() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.spear_wood.use"));
        }

    }

    static class LootsEntityImpl extends Minecraft1219PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> camelHusk() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/camel_husk"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> nautilus() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/nautilus"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> parched() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/parched"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> zombieNautilus() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/zombie_nautilus"));
        }

    }

    static class CommandsImpl extends Minecraft1219PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> stopwatch() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "stopwatch"));
        }

    }

    static class DataImpl extends Minecraft1215PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> attackRange() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "attack_range"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> damageType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "damage_type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> kineticWeapon() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "kinetic_weapon"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> minimumAttackCharge() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "minimum_attack_charge"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> piercingWeapon() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "piercing_weapon"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> swingAnimation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "swing_animation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> useEffects() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "use_effects"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> zombieNautilusVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "zombie_nautilus/variant"));
        }

    }

    static class ShadersImpl extends Minecraft1219PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> animateSprite() {
            return get("shaders/core/animate_sprite");
        }

        @Override
        public @Nullable Resource<Shader> animateSpriteBlit() {
            return get("shaders/core/animate_sprite_blit");
        }

        @Override
        public @Nullable Resource<Shader> animateSpriteInterpolate() {
            return get("shaders/core/animate_sprite_interpolate");
        }

        @Override
        public @Nullable Resource<Shader> debugPoint() {
            return get("shaders/core/debug_point");
        }

    }

    static class ImagesEntityImpl extends Minecraft1219PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> camelCamelHusk() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentCamelHuskSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHorseBodyLeatherOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHorseBodyNetherite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentNautilusBodyCopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentNautilusBodyDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentNautilusBodyGold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentNautilusBodyIron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentNautilusBodyNetherite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentNautilusSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> nautilusNautilus() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> nautilusNautilusBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> nautilusZombieNautilus() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> nautilusZombieNautilusCoral() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> skeletonParched() {
            return null;
        }

    }

    static class ImagesEnvironmentImpl extends Minecraft1219PlatformImpl.ImagesEnvironmentImpl implements ImagesEnvironment {

        public ImagesEnvironmentImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> celestialEndFlash() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> celestialMoonFirstQuarter() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> celestialMoonFullMoon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> celestialMoonNewMoon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> celestialMoonThirdQuarter() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> celestialMoonWaningCrescent() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> celestialMoonWaningGibbous() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> celestialMoonWaxingCrescent() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> celestialMoonWaxingGibbous() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> celestialSun() {
            return get("textures/environment/sun.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft1216PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> containerNautilus() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerInventoryEffectBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerInventoryEffectBackgroundAmbient() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotNautilusArmorInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotSpear() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft1219PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> camelHuskSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> diamondNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> diamondSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> diamondSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> goldenNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> goldenSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> goldenSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> ironNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> ironSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> ironSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leatherHorseArmorOverlay() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> nautilusSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> netheriteHorseArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> netheriteNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> netheriteSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> netheriteSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> parchedSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> stoneSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> stoneSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> woodenSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> woodenSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieNautilusSpawnEgg() {
            return null;
        }

    }

    static class ImagesMobEffectImpl extends Minecraft1210PlatformImpl.ImagesMobEffectImpl implements ImagesMobEffect {

        public ImagesMobEffectImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> breathOfTheNautilus() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft1219PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> camelHuskSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> diamondNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> diamondSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> diamondSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> nautilusSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netheriteHorseArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netheriteNautilusArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netheriteSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netheriteSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> parchedSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> stoneSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> stoneSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenSpear() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodenSpearInHand() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> zombieNautilusSpawnEgg() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft1219PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag canGlideThrough() {
            return Feature.Tag.of("minecraft", "can_glide_through");
        }

    }

    static class ItemTagsImpl extends Minecraft1219PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag camelHuskFood() {
            return Feature.Tag.of("minecraft", "camel_husk_food");
        }

        @Override
        public @NotNull Feature.Tag enchantableLunge() {
            return Feature.Tag.of("minecraft", "enchantable/lunge");
        }

        @Override
        public @NotNull Feature.Tag enchantableMeleeWeapon() {
            return Feature.Tag.of("minecraft", "enchantable/melee_weapon");
        }

        @Override
        public @NotNull Feature.Tag enchantableSweeping() {
            return Feature.Tag.of("minecraft", "enchantable/sweeping");
        }

        @Override
        public @NotNull Feature.Tag nautilusBucketFood() {
            return Feature.Tag.of("minecraft", "nautilus_bucket_food");
        }

        @Override
        public @NotNull Feature.Tag nautilusFood() {
            return Feature.Tag.of("minecraft", "nautilus_food");
        }

        @Override
        public @NotNull Feature.Tag nautilusTamingItems() {
            return Feature.Tag.of("minecraft", "nautilus_taming_items");
        }

        @Override
        public @NotNull Feature.Tag spears() {
            return Feature.Tag.of("minecraft", "spears");
        }

        @Override
        public @NotNull Feature.Tag zombieHorseFood() {
            return Feature.Tag.of("minecraft", "zombie_horse_food");
        }

    }

    static class EntityTagsImpl extends Minecraft1219PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag burnInDaylight() {
            return Feature.Tag.of("minecraft", "burn_in_daylight");
        }

        @Override
        public @NotNull Feature.Tag canFloatWhileRidden() {
            return Feature.Tag.of("minecraft", "can_float_while_ridden");
        }

        @Override
        public @NotNull Feature.Tag canWearNautilusArmor() {
            return Feature.Tag.of("minecraft", "can_wear_nautilus_armor");
        }

        @Override
        public @NotNull Feature.Tag nautilusHostiles() {
            return Feature.Tag.of("minecraft", "nautilus_hostiles");
        }

    }

    static class BiomeTagsImpl extends Minecraft1215PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag spawnsCoralVariantZombieNautilus() {
            return Feature.Tag.of("minecraft", "spawns_coral_variant_zombie_nautilus");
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

        @Override
        public @NotNull Key<Key.RenderLayer> tripwire() {
            return this.nexo.createKey("minecraft", "tripwire");
        }

    }

}
