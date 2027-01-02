package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft12111Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1212Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1215Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1217Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1219Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2610Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2620Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2630Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft2640Platform;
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

public final class Minecraft2640PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft2640Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft2630Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Minecraft2630Platform.Commands commands;
    private @Nullable Data data;
    private @Nullable Minecraft2620Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable Tags tags;
    private @Nullable Minecraft2610Platform.Keys keys;
    private @Nullable Colors colors;

    public Minecraft2640PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "26.4";
    }

    @Override
    public int dataVersion() {
        return 5136;
    }

    @Override
    public int assetVersion() {
        return 104;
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
    public @NotNull Fluids fluids() {
        if (this.fluids == null) {
            this.fluids = new FluidsImpl(this.nexo);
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
    public @NotNull Minecraft2630Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft2630PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft2630Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft2630PlatformImpl.CommandsImpl(this.nexo);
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
    public @NotNull Minecraft2620Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft2620PlatformImpl.AttributesImpl(this.nexo);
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
    public @NotNull Colors colors() {
        if (this.colors == null) {
            this.colors = new ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(1060, Minecraft1219PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1333, Minecraft1219PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(3, Minecraft2640PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(127, Minecraft1215PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1604, Minecraft2640PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(108, Minecraft2640PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1219PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(229, Minecraft1215PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1798, Minecraft2640PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyFluidsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyFluidsMap(map);
        removeAll(map, "flowing_lava", "flowing_water");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1216PlatformImpl.applySoundsMap(map);
        removeAll(map, "intentionally_empty");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applyParticlesMap(map);
        removeAll(map, "item_snowball");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft2630PlatformImpl.applyDataMap(map);
        removeAll(map,
                "flowing_lava/falling", "flowing_lava/level", "flowing_water/falling", "flowing_water/level", "fluid/flowing_lava/falling", "fluid/flowing_lava/level", "fluid/flowing_water/falling", "fluid/flowing_water/level",
                "fluid/lava/falling", "fluid/water/falling", "lava/falling", "water/falling"
        );
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable SoundsEvent event;
        private @Nullable Minecraft2620Platform.SoundsItem item;
        private @Nullable Minecraft2620Platform.SoundsMusic music;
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
        public @NotNull SoundsEvent event() {
            if (this.event == null) {
                this.event = new SoundsEventImpl(this.nexo);
            }
            return this.event;
        }

        @Override
        public @NotNull Minecraft2620Platform.SoundsItem item() {
            if (this.item == null) {
                this.item = new Minecraft2620PlatformImpl.SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft2620Platform.SoundsMusic music() {
            if (this.music == null) {
                this.music = new Minecraft2620PlatformImpl.SoundsMusicImpl(this.nexo);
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

    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1200Platform.LootsArchaeology archaeology;
        private @Nullable Minecraft2630Platform.LootsBarrels barrels;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft1219Platform.LootsBrush brush;
        private @Nullable Minecraft1219Platform.LootsCarve carve;
        private @Nullable Minecraft1219Platform.LootsChargedCreeper chargedCreeper;
        private @Nullable Minecraft2630Platform.LootsChest chest;
        private @Nullable Minecraft1203Platform.LootsDispenser dispenser;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft1205Platform.LootsEquipment equipment;
        private @Nullable Minecraft1219Platform.LootsGameplay gameplay;
        private @Nullable Minecraft1219Platform.LootsHarvest harvest;
        private @Nullable Minecraft1203Platform.LootsPot pot;
        private @Nullable Minecraft1212Platform.LootsShearing shearing;
        private @Nullable Minecraft1205Platform.LootsSpawner spawner;
        private @Nullable Minecraft2630Platform.LootsTill till;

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
        public @NotNull Minecraft2630Platform.LootsBarrels barrels() {
            if (this.barrels == null) {
                this.barrels = new Minecraft2630PlatformImpl.LootsBarrelsImpl(this.nexo);
            }
            return this.barrels;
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
        public @NotNull Minecraft2630Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft2630PlatformImpl.LootsChestImpl(this.nexo);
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

        @Override
        public @NotNull Minecraft2630Platform.LootsTill till() {
            if (this.till == null) {
                this.till = new Minecraft2630PlatformImpl.LootsTillImpl(this.nexo);
            }
            return this.till;
        }

    }

    static class PropertiesImpl implements Properties {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable PropertiesBlock block;
        private @Nullable PropertiesFluid fluid;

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
        public @NotNull PropertiesFluid fluid() {
            if (this.fluid == null) {
                this.fluid = new PropertiesFluidImpl(this.nexo);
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
        private @Nullable Minecraft2630Platform.ImagesMap map;
        private @Nullable Minecraft1219Platform.ImagesMisc misc;
        private @Nullable ImagesMobEffect mobEffect;
        private @Nullable Minecraft1217Platform.ImagesPainting painting;
        private @Nullable Minecraft2630Platform.ImagesPalettes palettes;
        private @Nullable ImagesParticle particle;
        private @Nullable Minecraft2630Platform.ImagesTrims trims;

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
        public @NotNull Minecraft2630Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft2630PlatformImpl.ImagesMapImpl(this.nexo);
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
        public @NotNull Minecraft2630Platform.ImagesPalettes palettes() {
            if (this.palettes == null) {
                this.palettes = new Minecraft2630PlatformImpl.ImagesPalettesImpl(this.nexo);
            }
            return this.palettes;
        }

        @Override
        public @NotNull ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new ImagesParticleImpl(this.nexo);
            }
            return this.particle;
        }

        @Override
        public @NotNull Minecraft2630Platform.ImagesTrims trims() {
            if (this.trims == null) {
                this.trims = new Minecraft2630PlatformImpl.ImagesTrimsImpl(this.nexo);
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
        private @Nullable Minecraft2630Platform.RecipeTags recipe;
        private @Nullable BiomeTags biome;
        private @Nullable Minecraft2630Platform.StructureTags structure;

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
        public @NotNull Minecraft2630Platform.RecipeTags recipe() {
            if (this.recipe == null) {
                this.recipe = new Minecraft2630PlatformImpl.RecipeTagsImpl();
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
        public @NotNull Minecraft2630Platform.StructureTags structure() {
            if (this.structure == null) {
                this.structure = new Minecraft2630PlatformImpl.StructureTagsImpl();
            }
            return this.structure;
        }

    }

    static class ColorsImpl implements Colors {

        private @Nullable Minecraft1130Platform.ColorsDye dye;
        private @Nullable Minecraft1130Platform.ColorsFirework firework;
        private @Nullable Minecraft1170Platform.ColorsMap map;
        private @Nullable Minecraft100Platform.ColorsText text;

        @Override
        public @NotNull Minecraft1130Platform.ColorsDye dye() {
            if (this.dye == null) {
                this.dye = new Minecraft1130PlatformImpl.ColorsDyeImpl();
            }
            return this.dye;
        }

        @Override
        public @NotNull Minecraft1130Platform.ColorsFirework firework() {
            if (this.firework == null) {
                this.firework = new Minecraft1130PlatformImpl.ColorsFireworkImpl();
            }
            return this.firework;
        }

        @Override
        public @NotNull Minecraft1170Platform.ColorsMap map() {
            if (this.map == null) {
                this.map = new Minecraft1170PlatformImpl.ColorsMapImpl();
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft100Platform.ColorsText text() {
            if (this.text == null) {
                this.text = new Minecraft100PlatformImpl.ColorsTextImpl();
            }
            return this.text;
        }

    }

    static class BlocksImpl extends Minecraft2630PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brittleIce() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brittle_ice"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> calcitePillar() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calcite_pillar"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> calciteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calcite_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> calciteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calcite_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> calciteWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "calcite_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledPackedIce() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_packed_ice"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledSoulshale() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_soulshale"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> iceCrystal() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "ice_crystal"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> icicle() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "icicle"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> packedIceBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_ice_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> packedIceBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_ice_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> packedIceBrickWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_ice_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> packedIceBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "packed_ice_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalcite() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteBrickWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedCalciteWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "polished_calcite_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> snowBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> snowBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> snowBrickWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> snowBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "snow_bricks"));
        }

    }

    static class ItemsImpl extends Minecraft2630PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brittleIce() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brittle_ice"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> calcitePillar() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calcite_pillar"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> calciteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calcite_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> calciteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calcite_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> calciteWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "calcite_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledPackedIce() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_packed_ice"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledSoulshale() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_soulshale"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> frostbiteSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "frostbite_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> iceBall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ice_ball"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> iceCrystal() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ice_crystal"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> icicle() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "icicle"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscFlurry() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "music_disc_flurry"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> packedIceBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_ice_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> packedIceBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_ice_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> packedIceBrickWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_ice_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> packedIceBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "packed_ice_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalcite() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteBrickWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedCalciteWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "polished_calcite_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowBrickWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snow_bricks"));
        }

    }

    static class FluidsImpl extends Minecraft1130PlatformImpl.FluidsImpl implements Fluids {

        public FluidsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class EntitiesImpl extends Minecraft2630PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> frostbite() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "frostbite"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> iceBall() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "ice_ball"));
        }

    }

    static class SoundsBlockImpl extends Minecraft2630PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blueIceBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.blue_ice.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blueIceFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.blue_ice.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blueIceHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.blue_ice.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blueIcePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.blue_ice.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blueIceStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.blue_ice.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brittleIceBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.brittle_ice.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brittleIceCrack() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.brittle_ice.crack"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brittleIceFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.brittle_ice.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brittleIceHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.brittle_ice.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brittleIcePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.brittle_ice.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> brittleIceStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.brittle_ice.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledSoulshaleBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.chiseled_soulshale.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledSoulshaleFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.chiseled_soulshale.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledSoulshaleHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.chiseled_soulshale.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledSoulshalePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.chiseled_soulshale.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chiseledSoulshaleStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.chiseled_soulshale.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frostedIceBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.frosted_ice.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frostedIceFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.frosted_ice.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frostedIceHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.frosted_ice.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frostedIcePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.frosted_ice.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frostedIceStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.frosted_ice.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iceAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iceBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iceFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iceHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> icePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iceStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iceCrystalAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice_crystal.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iceCrystalBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice_crystal.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iceCrystalFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice_crystal.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iceCrystalHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice_crystal.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iceCrystalPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice_crystal.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iceCrystalStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.ice_crystal.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> icicleBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.icicle.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> icicleFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.icicle.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> icicleHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.icicle.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> icicleLand() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.icicle.land"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iciclePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.icicle.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> icicleStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.icicle.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> packedIceBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.packed_ice.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> packedIceFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.packed_ice.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> packedIceHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.packed_ice.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> packedIcePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.packed_ice.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> packedIceStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.packed_ice.step"));
        }

    }

    static class SoundsEntityImpl extends Minecraft2630PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chickenPickyStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.chicken_picky.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> drownedConvertedToZombie() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.drowned.converted_to_zombie"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frostbiteAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.frostbite.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frostbiteConvertedToZombie() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.frostbite.converted_to_zombie"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frostbiteDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.frostbite.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frostbiteHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.frostbite.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frostbiteStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.frostbite.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> frostbiteThrow() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.frostbite.throw"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iceBallBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.ice_ball.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> iceBallThrow() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.ice_ball.throw"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateFrostbite() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.parrot.imitate.frostbite"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieConvertedToFrostbite() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie.converted_to_frostbite"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieNautilusRiding() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.zombie_nautilus.riding"));
        }

    }

    static class SoundsEventImpl extends Minecraft1205PlatformImpl.SoundsEventImpl implements SoundsEvent {

        public SoundsEventImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mobEffectFreezing() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "event.mob_effect.freezing"));
        }

    }

    static class SoundsMusicDiscImpl extends Minecraft2620PlatformImpl.SoundsMusicDiscImpl implements SoundsMusicDisc {

        public SoundsMusicDiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> flurry() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc.flurry"));
        }

    }

    static class ParticlesImpl extends Minecraft2630PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> freezing() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "freezing"));
        }

    }

    static class LootsBlockImpl extends Minecraft2630PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brittleIce() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brittle_ice"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> calcitePillar() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/calcite_pillar"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> calciteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/calcite_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> calciteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/calcite_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> calciteWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/calcite_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledPackedIce() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/chiseled_packed_ice"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledSoulshale() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/chiseled_soulshale"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> iceCrystal() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/ice_crystal"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> icicle() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/icicle"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> packedIceBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/packed_ice_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> packedIceBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/packed_ice_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> packedIceBrickWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/packed_ice_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> packedIceBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/packed_ice_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedCalcite() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedCalciteBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedCalciteBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedCalciteBrickWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedCalciteBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedCalciteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedCalciteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedCalciteWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/polished_calcite_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> snowBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/snow_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> snowBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/snow_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> snowBrickWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/snow_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> snowBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/snow_bricks"));
        }

    }

    static class LootsEntityImpl extends Minecraft2620PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> frostbite() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/frostbite"));
        }

    }

    static class BiomesImpl extends Minecraft2630PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> iceCaves() {
            return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "ice_caves"));
        }

    }

    static class DecorationsImpl extends Minecraft2630PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreAndesiteLower() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_andesite_lower"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreAndesiteUpper() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_andesite_upper"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreCoalLower() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_coal_lower"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreCoalUpper() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_coal_upper"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreCopper() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_copper"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamond() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diamond"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondBuried() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diamond_buried"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondLarge() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diamond_large"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondMedium() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diamond_medium"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreDioriteLower() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diorite_lower"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreDioriteUpper() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diorite_upper"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreGold() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_gold"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreGoldLower() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_gold_lower"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreGravel() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_gravel"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreIronMiddle() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_iron_middle"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreIronSmall() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_iron_small"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreIronUpper() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_iron_upper"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreLapis() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_lapis"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreLapisBuried() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_lapis_buried"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreRedstone() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_redstone"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCaveOreRedstoneLower() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_redstone_lower"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCrevasse() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_crevasse"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceCrystals() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_crystals"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> icicleCluster() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "icicle_cluster"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> largeIcicle() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "large_icicle"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> snowLayers() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "snow_layers"));
        }

    }

    static class DataImpl extends Minecraft2630PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> dispenseBehavior() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dispense_behavior"));
        }

    }

    static class PropertiesBlockImpl extends Minecraft2630PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brittleIceAge() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brittle_ice/age"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calcitePillarAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_pillar/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> iceCrystalFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "ice_crystal/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> iceCrystalWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "ice_crystal/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> icicleAttached() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "icicle/attached"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> icicleThickness() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "icicle/thickness"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> icicleVerticalDirection() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "icicle/vertical_direction"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> icicleWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "icicle/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jukeboxPlaylistMode() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jukebox/playlist_mode"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lavaSource() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lava/source"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waterSource() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "water/source"));
        }

    }

    static class PropertiesFluidImpl extends Minecraft1130PlatformImpl.PropertiesFluidImpl implements PropertiesFluid {

        public PropertiesFluidImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lavaLevel() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fluid/lava/level"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lavaSource() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fluid/lava/source"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waterLevel() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fluid/water/level"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waterSource() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fluid/water/source"));
        }

    }

    static class ShadersImpl extends Minecraft2630PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> blitClouds() {
            return get("shaders/core/blit_clouds");
        }

        @Override
        public @Nullable Resource<Shader> blitDepthBounds() {
            return get("shaders/core/blit_depth_bounds");
        }

        @Override
        public @Nullable Resource<Shader> screentriangle() {
            return get("shaders/core/screentriangle");
        }

        @Override
        public @Nullable Resource<Shader> skyOccluder() {
            return get("shaders/core/sky_occluder");
        }

    }

    static class ImagesBlockImpl extends Minecraft2630PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> brittleIce0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brittleIce1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brittleIce2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brittleIce3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> calcitePillarSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> calcitePillarTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chiseledPackedIce() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chiseledSoulshale() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> iceCrystal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> icicleBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> icicleFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> icicleMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> icicleSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> icicleTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> icicleTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> icicleTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> jukeboxBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> packedIceBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> polishedCalcite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> polishedCalciteBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> polishedCalciteSlabSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> snowBricks() {
            return null;
        }

    }

    static class ImagesEntityImpl extends Minecraft2630PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> zombieFrostbite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieFrostbiteBaby() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> zombieFrostbiteOuterLayer() {
            return null;
        }

    }

    static class ImagesGuiImpl extends Minecraft2630PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsBackgroundLight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsPresenceAll() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsPresenceLimited() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsPresenceNone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsProfile() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsProfileHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsSortAlphabetical() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsSortPresence() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsTab() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsTabFocused() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsTabHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesFriendsTabSelected() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesPauseMenuFeedback() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesPauseMenuOtherPlayers() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookSlotHighlightBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookSlotHighlightFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetLoading() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft2630PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> frostbiteSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> iceBall() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> iceCrystal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> icicle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> musicDiscFlurry() {
            return null;
        }

    }

    static class ImagesMobEffectImpl extends Minecraft12111PlatformImpl.ImagesMobEffectImpl implements ImagesMobEffect {

        public ImagesMobEffectImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> freezing() {
            return null;
        }

    }

    static class ImagesParticleImpl extends Minecraft2630PlatformImpl.ImagesParticleImpl implements ImagesParticle {

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> freezing0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> freezing1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> freezing2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> freezing3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> freezing4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> freezing5() {
            return null;
        }

    }

    static class ModelsBlockImpl extends Minecraft2630PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> brittleIce0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brittleIce1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brittleIce2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brittleIce3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> calcitePillar() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> calcitePillarHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> calciteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> calciteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> calciteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> calciteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> calciteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> calciteWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> calciteWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> calciteWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> calciteWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> chiseledPackedIce() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> chiseledSoulshale() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> iceCrystal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> icicleBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> icicleBaseBase() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> icicleBaseFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> icicleBaseMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> icicleBaseTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> icicleBaseTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> icicleFrustum() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> icicleMiddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> icicleTip() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> icicleTipMerge() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> packedIceBrickSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> packedIceBrickSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> packedIceBrickStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> packedIceBrickStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> packedIceBrickStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> packedIceBrickWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> packedIceBrickWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> packedIceBrickWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> packedIceBrickWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> packedIceBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalcite() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteBrickSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteBrickSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteBrickStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteBrickStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteBrickStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteBrickWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteBrickWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteBrickWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteBrickWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteSlabDouble() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> polishedCalciteWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> snowBrickSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> snowBrickSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> snowBrickStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> snowBrickStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> snowBrickStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> snowBrickWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> snowBrickWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> snowBrickWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> snowBrickWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> snowBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateIcicle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateIcicleBase() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft2630PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> frostbiteSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> iceBall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> iceCrystal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> icicle() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> musicDiscFlurry() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft2630PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag faceOccludingIceBlocks() {
            return Feature.Tag.of("minecraft", "face_occluding_ice_blocks");
        }

        @Override
        public @NotNull Feature.Tag iceCaveOreReplaceables() {
            return Feature.Tag.of("minecraft", "ice_cave_ore_replaceables");
        }

        @Override
        public @NotNull Feature.Tag iceCrevasseReplaceables() {
            return Feature.Tag.of("minecraft", "ice_crevasse_replaceables");
        }

        @Override
        public @NotNull Feature.Tag jukeboxContainers() {
            return Feature.Tag.of("minecraft", "jukebox_containers");
        }

        @Override
        public @NotNull Feature.Tag largeIcicleReplaceable() {
            return Feature.Tag.of("minecraft", "large_icicle_replaceable");
        }

        @Override
        public @NotNull Feature.Tag meltsIcicleAbove() {
            return Feature.Tag.of("minecraft", "melts_icicle_above");
        }

        @Override
        public @NotNull Feature.Tag pathfindingAvoidInAir() {
            return Feature.Tag.of("minecraft", "pathfinding/avoid_in_air");
        }

        @Override
        public @NotNull Feature.Tag pathfindingDamageCautious() {
            return Feature.Tag.of("minecraft", "pathfinding/damage_cautious");
        }

        @Override
        public @NotNull Feature.Tag pathfindingDamaging() {
            return Feature.Tag.of("minecraft", "pathfinding/damaging");
        }

        @Override
        public @NotNull Feature.Tag pathfindingDropDown() {
            return Feature.Tag.of("minecraft", "pathfinding/drop_down");
        }

        @Override
        public @NotNull Feature.Tag pathfindingLeaves() {
            return Feature.Tag.of("minecraft", "pathfinding/leaves");
        }

        @Override
        public @NotNull Feature.Tag pathfindingOpen() {
            return Feature.Tag.of("minecraft", "pathfinding/open");
        }

        @Override
        public @NotNull Feature.Tag pathfindingPowderSnow() {
            return Feature.Tag.of("minecraft", "pathfinding/powder_snow");
        }

        @Override
        public @NotNull Feature.Tag pathfindingRails() {
            return Feature.Tag.of("minecraft", "pathfinding/rails");
        }

        @Override
        public @NotNull Feature.Tag pathfindingSticky() {
            return Feature.Tag.of("minecraft", "pathfinding/sticky");
        }

        @Override
        public @NotNull Feature.Tag triggersAmbientIceBlockSounds() {
            return Feature.Tag.of("minecraft", "triggers_ambient_ice_block_sounds");
        }

        @Override
        public @NotNull Feature.Tag triggersAmbientIceCrystalSounds() {
            return Feature.Tag.of("minecraft", "triggers_ambient_ice_crystal_sounds");
        }

        @Override
        public @NotNull Feature.Tag wallSideShapeOverride() {
            return Feature.Tag.of("minecraft", "wall_side_shape_override");
        }

    }

    static class ItemTagsImpl extends Minecraft2630PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag frostbitePreferredWeapons() {
            return Feature.Tag.of("minecraft", "frostbite_preferred_weapons");
        }

        @Override
        public @NotNull Feature.Tag jukeboxContainers() {
            return Feature.Tag.of("minecraft", "jukebox_containers");
        }

        @Override
        public @NotNull Feature.Tag knocksBackPlayersEvenWithZeroDamage() {
            return Feature.Tag.of("minecraft", "knocks_back_players_even_with_zero_damage");
        }

        @Override
        public @NotNull Feature.Tag sheepWoolDyes() {
            return Feature.Tag.of("minecraft", "sheep_wool_dyes");
        }

        @Override
        public @NotNull Feature.Tag sulfurCubeArchetypeCold() {
            return Feature.Tag.of("minecraft", "sulfur_cube_archetype/cold");
        }

    }

    static class FluidTagsImpl extends Minecraft2630PlatformImpl.FluidTagsImpl implements FluidTags {

        @Override
        public @NotNull Feature.Tag swimmable() {
            return Feature.Tag.of("minecraft", "swimmable");
        }

    }

    static class EntityTagsImpl extends Minecraft2630PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag doesNotBreakBrittleIce() {
            return Feature.Tag.of("minecraft", "does_not_break_brittle_ice");
        }

        @Override
        public @NotNull Feature.Tag immuneToFreezing() {
            return Feature.Tag.of("minecraft", "immune_to_freezing");
        }

        @Override
        public @NotNull Feature.Tag immuneToPoison() {
            return Feature.Tag.of("minecraft", "immune_to_poison");
        }

        @Override
        public @NotNull Feature.Tag immuneToRegeneration() {
            return Feature.Tag.of("minecraft", "immune_to_regeneration");
        }

        @Override
        public @NotNull Feature.Tag immuneToWeakness() {
            return Feature.Tag.of("minecraft", "immune_to_weakness");
        }

        @Override
        public @NotNull Feature.Tag immuneToWither() {
            return Feature.Tag.of("minecraft", "immune_to_wither");
        }

    }

    static class BiomeTagsImpl extends Minecraft2630PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag generatedInBelowZeroRetrogen() {
            return Feature.Tag.of("minecraft", "generated_in_below_zero_retrogen");
        }

        @Override
        public @NotNull Feature.Tag isCave() {
            return Feature.Tag.of("minecraft", "is_cave");
        }

        @Override
        public @NotNull Feature.Tag spawnsColdVariantsUnderground() {
            return Feature.Tag.of("minecraft", "spawns_cold_variants_underground");
        }

    }

}
