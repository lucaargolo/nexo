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
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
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

public final class Minecraft1215PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1215Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1214Platform.Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1210Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Data data;
    private @Nullable Minecraft1212Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable Tags tags;
    private @Nullable Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1215PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21.5";
    }

    @Override
    public int dataVersion() {
        return 4325;
    }

    @Override
    public int assetVersion() {
        return 55;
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
    public @NotNull Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new DecorationsImpl(this.nexo);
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
    public @NotNull Minecraft1212Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1212PlatformImpl.AttributesImpl(this.nexo);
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
        result.put(Feature.Type.SOUND, buildMap(1608, Minecraft1215PlatformImpl::applySoundsMap));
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

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1212PlatformImpl.applyEntitiesMap(map);
        removeAll(map, "potion");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1212PlatformImpl.applySoundsMap(map);
        removeAll(map, "entity.wolf.howl");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1212PlatformImpl.applyDecorationsMap(map);
        removeAll(map, "fancy_oak_bees_0002", "oak_bees_0002", "trees_birch_and_oak");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1212PlatformImpl.applyDataMap(map);
        removeAll(map, "hide_additional_tooltip", "hide_tooltip");
        map.put("tooltip_display", "hide_tooltip");
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft1205Platform.SoundsEvent event;
        private @Nullable Minecraft1212Platform.SoundsItem item;
        private @Nullable Minecraft1200Platform.SoundsMusic music;
        private @Nullable Minecraft1210Platform.SoundsMusicDisc musicDisc;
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
        public @NotNull Minecraft1212Platform.SoundsItem item() {
            if (this.item == null) {
                this.item = new Minecraft1212PlatformImpl.SoundsItemImpl(this.nexo);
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
        public @NotNull Minecraft1210Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft1210PlatformImpl.SoundsMusicDiscImpl(this.nexo);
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
        private @Nullable Minecraft1214Platform.LootsEntity entity;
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
        public @NotNull Minecraft1214Platform.LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1214PlatformImpl.LootsEntityImpl(this.nexo);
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
        private @Nullable ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft1200Platform.ImagesFont font;
        private @Nullable Minecraft1214Platform.ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft1205Platform.ImagesMap map;
        private @Nullable ImagesMisc misc;
        private @Nullable Minecraft1210Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1210Platform.ImagesPainting painting;
        private @Nullable ImagesParticle particle;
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
        public @NotNull ImagesColormap colormap() {
            if (this.colormap == null) {
                this.colormap = new ImagesColormapImpl(this.nexo);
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
        public @NotNull Minecraft1214Platform.ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new Minecraft1214PlatformImpl.ImagesGuiImpl(this.nexo);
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
        public @NotNull ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new ImagesMiscImpl(this.nexo);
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
        public @NotNull ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new ImagesParticleImpl(this.nexo);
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
        private @Nullable BiomeTags biome;
        private @Nullable StructureTags structure;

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
        public @NotNull StructureTags structure() {
            if (this.structure == null) {
                this.structure = new StructureTagsImpl();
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
        private @Nullable Minecraft190Platform.SoundChannels soundChannel;
        private @Nullable BiomeColors biomeColor;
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
        public @NotNull Minecraft190Platform.SoundChannels soundChannel() {
            if (this.soundChannel == null) {
                this.soundChannel = new Minecraft190PlatformImpl.SoundChannelsImpl(this.nexo);
            }
            return this.soundChannel;
        }

        @Override
        public @NotNull BiomeColors biomeColor() {
            if (this.biomeColor == null) {
                this.biomeColor = new BiomeColorsImpl(this.nexo);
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

    static class BlocksImpl extends Minecraft1214PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bush() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bush"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cactusFlower() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cactus_flower"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> fireflyBush() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "firefly_bush"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> leafLitter() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> shortDryGrass() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "short_dry_grass"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tallDryGrass() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "tall_dry_grass"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> testBlock() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "test_block"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> testInstanceBlock() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "test_instance_block"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> wildflowers() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "wildflowers"));
        }

    }

    static class ItemsImpl extends Minecraft1214PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bush() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bush"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cactusFlower() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cactus_flower"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fireflyBush() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "firefly_bush"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> leafLitter() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shortDryGrass() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "short_dry_grass"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tallDryGrass() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "tall_dry_grass"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> testBlock() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "test_block"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> testInstanceBlock() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "test_instance_block"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wildflowers() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "wildflowers"));
        }

    }

    static class EntitiesImpl extends Minecraft1214PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> lingeringPotion() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "lingering_potion"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> splashPotion() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "splash_potion"));
        }

    }

    static class SoundsBlockImpl extends Minecraft1214PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cactusFlowerBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cactus_flower.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cactusFlowerPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cactus_flower.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deadbushIdle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.deadbush.idle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fireflyBushIdle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.firefly_bush.idle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.iron.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.iron.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.iron.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.iron.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.iron.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> leafLitterBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.leaf_litter.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> leafLitterFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.leaf_litter.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> leafLitterHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.leaf_litter.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> leafLitterPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.leaf_litter.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> leafLitterStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.leaf_litter.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sandIdle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sand.idle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sandWind() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sand.wind"));
        }

    }

    static class SoundsEntityImpl extends Minecraft1214PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfAngryAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_angry.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfAngryDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_angry.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfAngryGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_angry.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfAngryHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_angry.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfAngryPant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_angry.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfAngryWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_angry.whine"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfBigAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_big.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfBigDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_big.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfBigGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_big.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfBigHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_big.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfBigPant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_big.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfBigWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_big.whine"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfCuteAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_cute.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfCuteDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_cute.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfCuteGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_cute.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfCuteHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_cute.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfCutePant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_cute.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfCuteWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_cute.whine"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfGrumpyAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_grumpy.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfGrumpyDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_grumpy.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfGrumpyGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_grumpy.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfGrumpyHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_grumpy.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfGrumpyPant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_grumpy.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfGrumpyWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_grumpy.whine"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfPuglinAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_puglin.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfPuglinDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_puglin.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfPuglinGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_puglin.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfPuglinHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_puglin.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfPuglinPant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_puglin.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfPuglinWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_puglin.whine"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfSadAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_sad.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfSadDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_sad.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfSadGrowl() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_sad.growl"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfSadHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_sad.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfSadPant() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_sad.pant"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfSadWhine() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.wolf_sad.whine"));
        }

    }

    static class ParticlesImpl extends Minecraft1214PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> firefly() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "firefly"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> tintedLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "tinted_leaves"));
        }

    }

    static class LootsBlockImpl extends Minecraft1214PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bush() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/bush"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cactusFlower() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cactus_flower"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> fireflyBush() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/firefly_bush"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> leafLitter() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shortDryGrass() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/short_dry_grass"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tallDryGrass() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/tall_dry_grass"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> wildflowers() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/wildflowers"));
        }

    }

    static class DecorationsImpl extends Minecraft1214PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> birchBees0002LeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "birch_bees_0002_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> birchLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "birch_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> darkOakLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "dark_oak_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fallenBirchTree() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_birch_tree"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fallenJungleTree() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_jungle_tree"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fallenOakTree() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_oak_tree"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fallenSpruceTree() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_spruce_tree"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fallenSuperBirchTree() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_super_birch_tree"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fancyOakBees0002LeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fancy_oak_bees_0002_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fancyOakLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fancy_oak_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oakBees0002LeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "oak_bees_0002_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oakLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "oak_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchBush() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_bush"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchDryGrassBadlands() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_dry_grass_badlands"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchDryGrassDesert() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_dry_grass_desert"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchFireflyBushNearWater() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_firefly_bush_near_water"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchFireflyBushNearWaterSwamp() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_firefly_bush_near_water_swamp"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchFireflyBushSwamp() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_firefly_bush_swamp"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassMeadow() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_grass_meadow"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesBirchAndOakLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_birch_and_oak_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> wildflowersBirchForest() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "wildflowers_birch_forest"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> wildflowersMeadow() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "wildflowers_meadow"));
        }

    }

    static class CommandsImpl extends Minecraft1212PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> test() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "test"));
        }

    }

    static class DataImpl extends Minecraft1212PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> axolotlVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "axolotl/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> blocksAttacks() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blocks_attacks"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> breakSound() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "break_sound"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> catCollar() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cat/collar"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> catVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cat/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> chickenVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chicken/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> cowVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cow/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> foxVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fox/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> frogVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "frog/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> horseVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "horse/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> llamaVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "llama/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> mooshroomVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mooshroom/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> paintingVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "painting/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> parrotVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "parrot/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> pigVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pig/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> potionDurationScale() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "potion_duration_scale"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> providesBannerPatterns() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "provides_banner_patterns"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> providesTrimMaterial() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "provides_trim_material"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> rabbitVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "rabbit/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> salmonSize() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "salmon/size"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> sheepColor() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sheep/color"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> shulkerColor() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "shulker/color"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> tooltipDisplay() {
            return get("hide_tooltip");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> tropicalFishBaseColor() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tropical_fish/base_color"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> tropicalFishPattern() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tropical_fish/pattern"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> tropicalFishPatternColor() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tropical_fish/pattern_color"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> villagerVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "villager/variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> weapon() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weapon"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> wolfCollar() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wolf/collar"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> wolfSoundVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wolf/sound_variant"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> wolfVariant() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wolf/variant"));
        }

    }

    static class PropertiesBlockImpl extends Minecraft1214PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartCreakingHeartState() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creaking_heart/creaking_heart_state"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> leafLitterFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "leaf_litter/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> leafLitterSegmentAmount() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "leaf_litter/segment_amount"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> testBlockMode() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "test_block/mode"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> wildflowersFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wildflowers/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> wildflowersFlowerAmount() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wildflowers/flower_amount"));
        }

    }

    static class ShadersImpl extends Minecraft1212PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> rendertypeWorldBorder() {
            return get("shaders/core/rendertype_world_border");
        }

    }

    static class ImagesBlockImpl extends Minecraft1214PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> bush() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cactusFlower() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> creakingHeartAwake() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> creakingHeartDormant() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> creakingHeartTopAwake() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> creakingHeartTopDormant() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fireflyBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fireflyBushEmissive() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leafLitter() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> shortDryGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> tallDryGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> testBlockAccept() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> testBlockFail() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> testBlockLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> testBlockStart() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> testInstanceBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wildflowers() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wildflowersStem() {
            return null;
        }

    }

    static class ImagesColormapImpl extends Minecraft161PlatformImpl.ImagesColormapImpl implements ImagesColormap {

        public ImagesColormapImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> dryFoliage() {
            return null;
        }

    }

    static class ImagesEntityImpl extends Minecraft1212PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> chickenColdChicken() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chickenTemperateChicken() {
            return get("textures/entity/chicken.png");
        }

        @Override
        public @Nullable Resource<Image> chickenWarmChicken() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cowColdCow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cowTemperateCow() {
            return get("textures/entity/cow/cow.png");
        }

        @Override
        public @Nullable Resource<Image> cowWarmCow() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentCamelSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentDonkeySaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHorseSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentMuleSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentPigSaddleSaddle() {
            return get("textures/entity/pig/pig_saddle.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentSkeletonHorseSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentStriderSaddleSaddle() {
            return get("textures/entity/strider/strider_saddle.png");
        }

        @Override
        public @Nullable Resource<Image> equipmentZombieHorseSaddleSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pigColdPig() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pigTemperatePig() {
            return get("textures/entity/pig/pig.png");
        }

        @Override
        public @Nullable Resource<Image> pigWarmPig() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sheepSheepWool() {
            return get("textures/entity/sheep/sheep_fur.png");
        }

        @Override
        public @Nullable Resource<Image> sheepSheepWoolUndercoat() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft1214PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> allaySpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> armadilloSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> axolotlSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> batSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> beeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blazeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blueEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> boggedSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> breezeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brownEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> camelSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> catSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> caveSpiderSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chickenSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> codSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cowSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> creakingSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> creeperSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> dolphinSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> donkeySpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> drownedSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> elderGuardianSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> enderDragonSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> endermanSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> endermiteSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> evokerSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> fireflyBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> foxSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> frogSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> ghastSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glowSquidSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> goatSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> guardianSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> hoglinSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> horseSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> huskSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> ironGolemSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leafLitter() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> llamaSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> magmaCubeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mooshroomSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> muleSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> ocelotSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pandaSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> parrotSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> phantomSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pigSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> piglinBruteSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> piglinSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pillagerSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> polarBearSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pufferfishSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rabbitSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> ravagerSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> salmonSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sheepSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> shulkerSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> silverfishSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> skeletonHorseSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> skeletonSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> slimeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> snifferSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> snowGolemSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spiderSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> squidSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> straySpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> striderSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> tadpoleSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> traderLlamaSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> tropicalFishSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> turtleSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> vexSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> villagerSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> vindicatorSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wanderingTraderSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wardenSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wildflowers() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> witchSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> witherSkeletonSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> witherSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> wolfSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zoglinSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieHorseSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombifiedPiglinSpawnEgg() {
            return null;
        }

    }

    static class ImagesMiscImpl extends Minecraft1205PlatformImpl.ImagesMiscImpl implements ImagesMisc {

        public ImagesMiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> enchantedGlintArmor() {
            return get("textures/misc/enchanted_glint_entity.png");
        }

    }

    static class ImagesParticleImpl extends Minecraft1214PlatformImpl.ImagesParticleImpl implements ImagesParticle {

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> firefly() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leaf0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leaf1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leaf10() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leaf11() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leaf2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leaf3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leaf4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leaf5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leaf6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leaf7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leaf8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> leaf9() {
            return null;
        }

    }

    static class ModelsBlockImpl extends Minecraft1214PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> bush() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cactusFlower() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> creakingHeartAwake() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> creakingHeartAwakeHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> creakingHeartDormant() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> creakingHeartDormantHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireflyBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> leafLitter1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> leafLitter2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> leafLitter3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> leafLitter4() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> shortDryGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tallDryGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateLeafLitter1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateLeafLitter2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateLeafLitter3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateLeafLitter4() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> testBlockAccept() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> testBlockFail() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> testBlockLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> testBlockStart() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> testInstanceBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wildflowers1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wildflowers2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wildflowers3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wildflowers4() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft1214PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blueEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bush() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cactusFlower() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> fireflyBush() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> leafLitter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> shortDryGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> tallDryGrass() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wildflowers() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft1214PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag camelsSpawnableOn() {
            return Feature.Tag.of("minecraft", "camels_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag dryVegetationMayPlaceOn() {
            return Feature.Tag.of("minecraft", "dry_vegetation_may_place_on");
        }

        @Override
        public @NotNull Feature.Tag edibleForSheep() {
            return Feature.Tag.of("minecraft", "edible_for_sheep");
        }

        @Override
        public @NotNull Feature.Tag playsAmbientDesertBlockSounds() {
            return Feature.Tag.of("minecraft", "plays_ambient_desert_block_sounds");
        }

        @Override
        public @NotNull Feature.Tag replaceableByMushrooms() {
            return Feature.Tag.of("minecraft", "replaceable_by_mushrooms");
        }

        @Override
        public @NotNull Feature.Tag swordInstantlyMines() {
            return Feature.Tag.of("minecraft", "sword_instantly_mines");
        }

    }

    static class ItemTagsImpl extends Minecraft1214PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag bookCloningTarget() {
            return Feature.Tag.of("minecraft", "book_cloning_target");
        }

        @Override
        public @NotNull Feature.Tag eggs() {
            return Feature.Tag.of("minecraft", "eggs");
        }

    }

    static class EntityTagsImpl extends Minecraft1212PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag canEquipSaddle() {
            return Feature.Tag.of("minecraft", "can_equip_saddle");
        }

        @Override
        public @NotNull Feature.Tag canWearHorseArmor() {
            return Feature.Tag.of("minecraft", "can_wear_horse_armor");
        }

    }

    static class BiomeTagsImpl extends Minecraft1210PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag spawnsColdVariantFarmAnimals() {
            return Feature.Tag.of("minecraft", "spawns_cold_variant_farm_animals");
        }

        @Override
        public @NotNull Feature.Tag spawnsWarmVariantFarmAnimals() {
            return Feature.Tag.of("minecraft", "spawns_warm_variant_farm_animals");
        }

    }

    static class StructureTagsImpl extends Minecraft1210PlatformImpl.StructureTagsImpl implements StructureTags {

        @Override
        public @NotNull Feature.Tag onDesertVillageMaps() {
            return Feature.Tag.of("minecraft", "on_desert_village_maps");
        }

        @Override
        public @NotNull Feature.Tag onJungleExplorerMaps() {
            return Feature.Tag.of("minecraft", "on_jungle_explorer_maps");
        }

        @Override
        public @NotNull Feature.Tag onPlainsVillageMaps() {
            return Feature.Tag.of("minecraft", "on_plains_village_maps");
        }

        @Override
        public @NotNull Feature.Tag onSavannaVillageMaps() {
            return Feature.Tag.of("minecraft", "on_savanna_village_maps");
        }

        @Override
        public @NotNull Feature.Tag onSnowyVillageMaps() {
            return Feature.Tag.of("minecraft", "on_snowy_village_maps");
        }

        @Override
        public @NotNull Feature.Tag onSwampExplorerMaps() {
            return Feature.Tag.of("minecraft", "on_swamp_explorer_maps");
        }

        @Override
        public @NotNull Feature.Tag onTaigaVillageMaps() {
            return Feature.Tag.of("minecraft", "on_taiga_village_maps");
        }

    }

    static class BiomeColorsImpl extends Minecraft1130PlatformImpl.BiomeColorsImpl implements BiomeColors {

        public BiomeColorsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Key<Key.BiomeColor> dryFoliage() {
            return null;
        }

    }

}
