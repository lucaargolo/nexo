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
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1215Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1217Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1219Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2610Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2620Platform;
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

public final class Minecraft2620PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft2620Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1210Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Data data;
    private @Nullable Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable Tags tags;
    private @Nullable Minecraft2610Platform.Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft2620PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "26.2";
    }

    @Override
    public int dataVersion() {
        return 4903;
    }

    @Override
    public int assetVersion() {
        return 88;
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
    public @NotNull Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new BiomesImpl(this.nexo);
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
    public @NotNull Minecraft2610Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft2610PlatformImpl.KeysImpl(this.nexo);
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
        private @Nullable SoundsMusic music;
        private @Nullable SoundsMusicDisc musicDisc;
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
        public @NotNull SoundsMusic music() {
            if (this.music == null) {
                this.music = new SoundsMusicImpl(this.nexo);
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
        private @Nullable Minecraft12111Platform.ImagesEnvironment environment;
        private @Nullable Minecraft1200Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft1205Platform.ImagesMap map;
        private @Nullable Minecraft1219Platform.ImagesMisc misc;
        private @Nullable Minecraft12111Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1217Platform.ImagesPainting painting;
        private @Nullable ImagesParticle particle;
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
        public @NotNull ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new ImagesParticleImpl(this.nexo);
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
        private @Nullable Minecraft2610Platform.FluidTags fluid;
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
        public @NotNull Minecraft2610Platform.FluidTags fluid() {
            if (this.fluid == null) {
                this.fluid = new Minecraft2610PlatformImpl.FluidTagsImpl();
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

    static class BlocksImpl extends Minecraft2610PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledCinnabar() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledSulfur() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabar() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarBrickWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cinnabarWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cinnabar_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCinnabar() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCinnabarSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_cinnabar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCinnabarStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_cinnabar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCinnabarWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_cinnabar_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedSulfur() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedSulfurSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_sulfur_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedSulfurStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_sulfur_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedSulfurWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_sulfur_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> potentSulfur() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potent_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfur() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurBrickWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurSpike() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_spike"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sulfurWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "sulfur_wall"));
        }

    }

    static class ItemsImpl extends Minecraft2610PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledCinnabar() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledSulfur() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabar() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarBrickWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cinnabarWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cinnabar_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscBounce() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_bounce"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCinnabar() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCinnabarSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_cinnabar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCinnabarStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_cinnabar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCinnabarWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_cinnabar_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedSulfur() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedSulfurSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_sulfur_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedSulfurStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_sulfur_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedSulfurWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_sulfur_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> potentSulfur() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "potent_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfur() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurBrickWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurCubeBucket() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_cube_bucket"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurCubeSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_cube_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurSpike() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_spike"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sulfurWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "sulfur_wall"));
        }

    }

    static class EntitiesImpl extends Minecraft12111PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> sulfurCube() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "sulfur_cube"));
        }

    }

    static class SoundsBlockImpl extends Minecraft2610PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cinnabarBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cinnabar.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cinnabarFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cinnabar.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cinnabarHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cinnabar.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cinnabarPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cinnabar.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cinnabarStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.cinnabar.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> potentSulfurBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> potentSulfurFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> potentSulfurGeyserContinuousEruption() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.geyser_continuous_eruption"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> potentSulfurGeyserContinuousEruptionActive() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.geyser_continuous_eruption_active"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> potentSulfurGeyserEruption() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.geyser_eruption"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> potentSulfurGeyserEruptionActive() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.geyser_eruption_active"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> potentSulfurHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> potentSulfurNoxiousGas() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.noxious_gas"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> potentSulfurPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> potentSulfurStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.potent_sulfur.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurSpikeBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur_spike.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurSpikeFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur_spike.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurSpikeHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur_spike.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurSpikeLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur_spike.land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurSpikePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur_spike.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurSpikeStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.sulfur_spike.step"));
        }

    }

    static class SoundsEntityImpl extends Minecraft2610PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smallSulfurCubeDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.small_sulfur_cube.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smallSulfurCubeEat() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.small_sulfur_cube.eat"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smallSulfurCubeHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.small_sulfur_cube.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smallSulfurCubeJump() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.small_sulfur_cube.jump"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smallSulfurCubeSquish() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.small_sulfur_cube.squish"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeAbsorb() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.absorb"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeBounce() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.bounce"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeBouncyHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.bouncy.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeBouncyPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.bouncy.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeEject() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.eject"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeExplosiveHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.explosive.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeExplosivePush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.explosive.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeFastFlatHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.fast_flat.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeFastFlatPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.fast_flat.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeFastSlidingHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.fast_sliding.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeFastSlidingPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.fast_sliding.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeHighResistanceHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.high_resistance.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeHighResistancePush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.high_resistance.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeHotHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.hot.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeHotPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.hot.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeJump() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.jump"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeLightHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.light.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeLightPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.light.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeRegularHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.regular.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeRegularPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.regular.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeSlowBouncyHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.slow_bouncy.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeSlowBouncyPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.slow_bouncy.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeSlowFlatHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.slow_flat.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeSlowFlatPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.slow_flat.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeSlowSlidingHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.slow_sliding.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeSlowSlidingPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.slow_sliding.push"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeSquish() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.squish"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeStickyHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.sticky.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sulfurCubeStickyPush() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.sulfur_cube.sticky.push"));
        }

    }

    static class SoundsItemImpl extends Minecraft2610PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketEmptySulfurCube() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.bucket.empty_sulfur_cube"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketFillSulfurCube() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.bucket.fill_sulfur_cube"));
        }

    }

    static class SoundsMusicImpl extends Minecraft1200PlatformImpl.SoundsMusicImpl implements SoundsMusic {

        public SoundsMusicImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldSulfurCaves() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music.overworld.sulfur_caves"));
        }

    }

    static class SoundsMusicDiscImpl extends Minecraft1217PlatformImpl.SoundsMusicDiscImpl implements SoundsMusicDisc {

        public SoundsMusicDiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bounce() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc.bounce"));
        }

    }

    static class ParticlesImpl extends Minecraft2610PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> geyser() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "geyser"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> geyserBase() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "geyser_base"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> geyserPlume() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "geyser_plume"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> geyserPoof() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "geyser_poof"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> noxiousGas() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "noxious_gas"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> noxiousGasCloud() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "noxious_gas_cloud"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> sulfurBubbles() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "sulfur_bubbles"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> sulfurCubeGoo() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "sulfur_cube_goo"));
        }

    }

    static class LootsBlockImpl extends Minecraft2610PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledCinnabar() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/chiseled_cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledSulfur() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/chiseled_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cinnabar() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cinnabarBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cinnabarBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cinnabarBrickWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cinnabarBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cinnabarSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cinnabarStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cinnabarWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cinnabar_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedCinnabar() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_cinnabar"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedCinnabarSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_cinnabar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedCinnabarStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_cinnabar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedCinnabarWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_cinnabar_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedSulfur() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedSulfurSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_sulfur_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedSulfurStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_sulfur_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedSulfurWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_sulfur_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> potentSulfur() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/potent_sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sulfur() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sulfurBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sulfurBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sulfurBrickWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sulfurBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sulfurSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sulfurSpike() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_spike"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sulfurStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sulfurWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/sulfur_wall"));
        }

    }

    static class LootsEntityImpl extends Minecraft12111PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sulfurCube() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/sulfur_cube"));
        }

    }

    static class BiomesImpl extends Minecraft1214PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> sulfurCaves() {
            return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "sulfur_caves"));
        }

    }

    static class DecorationsImpl extends Minecraft1215PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> rootedSulfurSpring() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "rooted_sulfur_spring"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> sulfurPool() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "sulfur_pool"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> sulfurSpike() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "sulfur_spike"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> sulfurSpikeCluster() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "sulfur_spike_cluster"));
        }

    }

    static class CommandsImpl extends Minecraft2610PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> unpublish() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "unpublish"));
        }

    }

    static class DataImpl extends Minecraft2610PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> sulfurCubeContent() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_cube_content"));
        }

    }

    static class AttributesImpl extends Minecraft1216PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> airDragModifier() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "air_drag_modifier"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> belowNameDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "below_name_distance"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> bounciness() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bounciness"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> frictionModifier() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "friction_modifier"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> nameTagDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "name_tag_distance"));
        }

    }

    static class PropertiesBlockImpl extends Minecraft1219PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> potentSulfurPotentSulfurState() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "potent_sulfur/potent_sulfur_state"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeThickness() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_spike/thickness"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeVerticalDirection() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_spike/vertical_direction"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_spike/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall/west"));
        }

    }

    static class ShadersImpl extends Minecraft2610PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> text() {
            return get("shaders/core/text");
        }

        @Override
        public @Nullable Resource<Shader> textBackground() {
            return get("shaders/core/text_background");
        }

    }

    static class ImagesBlockImpl extends Minecraft2610PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> acaciaHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> acaciaSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bambooHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bambooSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bedDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bedHeadNorth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> birchHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> birchSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blackBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blackBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blackBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blackBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blackBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blackBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blackBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blueBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blueBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blueBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blueBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blueBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blueBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blueBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brownBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brownBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brownBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brownBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brownBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brownBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brownBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cherryHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cherrySign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chiseledCinnabar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chiseledSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cinnabar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cinnabarBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> crimsonHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> crimsonSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cyanBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cyanBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cyanBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cyanBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cyanBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cyanBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cyanBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> darkOakHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> darkOakSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> grayBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> grayBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> grayBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> grayBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> grayBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> grayBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> grayBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> greenBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> greenBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> greenBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> greenBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> greenBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> greenBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> greenBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> jungleHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> jungleSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightBlueBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightBlueBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightBlueBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightBlueBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightBlueBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightBlueBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightBlueBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightGrayBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightGrayBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightGrayBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightGrayBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightGrayBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightGrayBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightGrayBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> limeBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> limeBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> limeBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> limeBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> limeBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> limeBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> limeBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> magentaBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> magentaBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> magentaBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> magentaBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> magentaBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> magentaBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> magentaBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mangroveHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mangroveSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> oakHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> oakSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangeBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangeBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangeBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangeBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangeBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangeBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangeBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pinkBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pinkBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pinkBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pinkBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pinkBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pinkBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pinkBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> polishedCinnabar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> polishedSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> potentSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> purpleBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> purpleBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> purpleBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> purpleBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> purpleBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> purpleBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> purpleBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> purpurPillarSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> quartzPillarSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spruceHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spruceSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurSpikeDownBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurSpikeDownFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurSpikeDownMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurSpikeDownTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurSpikeDownTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurSpikeUpBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurSpikeUpFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurSpikeUpMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurSpikeUpTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurSpikeUpTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> warpedHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> warpedSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> whiteBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> whiteBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> whiteBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> whiteBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> whiteBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> whiteBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> whiteBedHeadWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowBedFootEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowBedFootSouth() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowBedFootUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowBedFootWest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowBedHeadEast() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowBedHeadUp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowBedHeadWest() {
            return null;
        }

    }

    static class ImagesEntityImpl extends Minecraft2610PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> sulfurCubeSulfurCubeInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurCubeSulfurCubeInnerSmall() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurCubeSulfurCubeOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurCubeSulfurCubeOuterSmall() {
            return null;
        }

    }

    static class ImagesGuiImpl extends Minecraft2610PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> signsAcacia() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> signsBamboo() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> signsBirch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> signsCherry() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> signsCrimson() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> signsDarkOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> signsJungle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> signsMangrove() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> signsOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> signsPaleOak() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> signsSpruce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> signsWarped() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsAccept() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsAcceptHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsBackgroundDark() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsButtonDisabled() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsButtonHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsCancel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsFriends() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsIllustrations00() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsListSeparatorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsLoading() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsReject() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsRejectHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsRemove() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsSendRequest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsToastBackground() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesPauseMenuBug() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesPauseMenuPlayerReporting() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesPauseMenuSocialInteractions() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft12111PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> musicDiscBounce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurCubeBucket() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurCubeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurSpike() {
            return null;
        }

    }

    static class ImagesParticleImpl extends Minecraft1219PlatformImpl.ImagesParticleImpl implements ImagesParticle {

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> bubbleWhite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserBase01() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserBase02() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserBase03() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserBase04() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserBase05() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserBase06() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserBase07() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserBase08() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPlume01() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPlume02() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPlume03() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPlume04() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPlume05() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPlume06() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPlume07() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPlume08() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPoof01() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPoof02() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPoof03() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPoof04() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPoof05() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPoof06() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPoof07() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> geyserPoof08() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> noxiousGas01() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> noxiousGas02() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> noxiousGas03() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> noxiousGas04() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> noxiousGas05() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> noxiousGas06() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> noxiousGas07() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> noxiousGas08() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sulfurCubeGoo() {
            return null;
        }

    }

    static class ModelsBlockImpl extends Minecraft2610PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherrySignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherrySignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherrySignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherrySignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> chiseledCinnabar() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> chiseledSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabar() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarBrickSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarBrickSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarBrickStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarBrickStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarBrickStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarBrickWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarBrickWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarBrickWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarBrickWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cinnabarWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCinnabar() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCinnabarSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCinnabarSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCinnabarStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCinnabarStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCinnabarStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCinnabarWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCinnabarWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCinnabarWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCinnabarWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedSulfurSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedSulfurSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedSulfurStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedSulfurStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedSulfurStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedSulfurWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedSulfurWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedSulfurWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedSulfurWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> potentSulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfur() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurBrickSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurBrickSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurBrickStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurBrickStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurBrickStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurBrickWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurBrickWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurBrickWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurBrickWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurSpikeDownBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurSpikeDownFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurSpikeDownMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurSpikeDownTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurSpikeDownTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurSpikeUpBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurSpikeUpFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurSpikeUpMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurSpikeUpTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurSpikeUpTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateAttachedHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateAttachedHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateAttachedHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateAttachedHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateBed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowBedHead() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft2610PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> musicDiscBounce() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurCubeBucket() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurCubeSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> sulfurSpike() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft2610PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag causesContinuousGeyserEruptions() {
            return Feature.Tag.of("minecraft", "causes_continuous_geyser_eruptions");
        }

        @Override
        public @NotNull Feature.Tag causesPeriodicGeyserEruptions() {
            return Feature.Tag.of("minecraft", "causes_periodic_geyser_eruptions");
        }

        @Override
        public @NotNull Feature.Tag concrete() {
            return Feature.Tag.of("minecraft", "concrete");
        }

        @Override
        public @NotNull Feature.Tag concretePowders() {
            return Feature.Tag.of("minecraft", "concrete_powders");
        }

        @Override
        public @NotNull Feature.Tag defaultImmuneTo() {
            return Feature.Tag.of("minecraft", "default_immune_to");
        }

        @Override
        public @NotNull Feature.Tag foxImmuneTo() {
            return Feature.Tag.of("minecraft", "fox_immune_to");
        }

        @Override
        public @NotNull Feature.Tag glazedTerracotta() {
            return Feature.Tag.of("minecraft", "glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Tag polarBearImmuneTo() {
            return Feature.Tag.of("minecraft", "polar_bear_immune_to");
        }

        @Override
        public @NotNull Feature.Tag shearsExtremeBreakingSpeed() {
            return Feature.Tag.of("minecraft", "shears_extreme_breaking_speed");
        }

        @Override
        public @NotNull Feature.Tag shearsMajorBreakingSpeed() {
            return Feature.Tag.of("minecraft", "shears_major_breaking_speed");
        }

        @Override
        public @NotNull Feature.Tag shearsMinorBreakingSpeed() {
            return Feature.Tag.of("minecraft", "shears_minor_breaking_speed");
        }

        @Override
        public @NotNull Feature.Tag snowGolemImmuneTo() {
            return Feature.Tag.of("minecraft", "snow_golem_immune_to");
        }

        @Override
        public @NotNull Feature.Tag speleothems() {
            return Feature.Tag.of("minecraft", "speleothems");
        }

        @Override
        public @NotNull Feature.Tag strayImmuneTo() {
            return Feature.Tag.of("minecraft", "stray_immune_to");
        }

        @Override
        public @NotNull Feature.Tag sulfurSpikeReplaceableBlocks() {
            return Feature.Tag.of("minecraft", "sulfur_spike_replaceable_blocks");
        }

        @Override
        public @NotNull Feature.Tag suppressesBounce() {
            return Feature.Tag.of("minecraft", "suppresses_bounce");
        }

        @Override
        public @NotNull Feature.Tag witherImmuneTo() {
            return Feature.Tag.of("minecraft", "wither_immune_to");
        }

        @Override
        public @NotNull Feature.Tag witherSkeletonImmuneTo() {
            return Feature.Tag.of("minecraft", "wither_skeleton_immune_to");
        }

    }

    static class ItemTagsImpl extends Minecraft2610PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag concrete() {
            return Feature.Tag.of("minecraft", "concrete");
        }

        @Override
        public @NotNull Feature.Tag concretePowders() {
            return Feature.Tag.of("minecraft", "concrete_powders");
        }

        @Override
        public @NotNull Feature.Tag glazedTerracotta() {
            return Feature.Tag.of("minecraft", "glazed_terracotta");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeBouncy() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/bouncy");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeExplosive() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/explosive");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeFastFlat() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/fast_flat");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeFastSliding() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/fast_sliding");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeHighResistance() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/high_resistance");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeHot() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/hot");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeLight() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/light");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeRegular() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/regular");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeSlowBouncy() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/slow_bouncy");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeSlowFlat() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/slow_flat");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeSlowSliding() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/slow_sliding");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeSticky() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/sticky");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeFood() {
            return Feature.Tag.of("minecraft", "sulfur_cube_food");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeSwallowable() {
            return Feature.Tag.of("minecraft", "sulfur_cube_swallowable");
        }

    }

    static class EntityTagsImpl extends Minecraft2610PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag notAffectedByGeysers() {
            return Feature.Tag.of("minecraft", "not_affected_by_geysers");
        }

    }

}
