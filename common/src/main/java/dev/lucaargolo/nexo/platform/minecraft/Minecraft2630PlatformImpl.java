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
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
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
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft2630PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft2630Platform {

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
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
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
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft2630PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "26.3";
    }

    @Override
    public int dataVersion() {
        return 5023;
    }

    @Override
    public int assetVersion() {
        return 97;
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
    public @NotNull Structures structures() {
        if (this.structures == null) {
            this.structures = new StructuresImpl(this.nexo);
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
        result.put(Feature.Type.data(), buildMap(1810, Minecraft2630PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1219PlatformImpl.applyDataMap(map);
        removeAll(map, "map_color");
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft1205Platform.SoundsEvent event;
        private @Nullable Minecraft2620Platform.SoundsItem item;
        private @Nullable Minecraft2620Platform.SoundsMusic music;
        private @Nullable Minecraft2620Platform.SoundsMusicDisc musicDisc;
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
        public @NotNull Minecraft2620Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft2620PlatformImpl.SoundsMusicDiscImpl(this.nexo);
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
        private @Nullable LootsBarrels barrels;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft1219Platform.LootsBrush brush;
        private @Nullable Minecraft1219Platform.LootsCarve carve;
        private @Nullable Minecraft1219Platform.LootsChargedCreeper chargedCreeper;
        private @Nullable LootsChest chest;
        private @Nullable Minecraft1203Platform.LootsDispenser dispenser;
        private @Nullable Minecraft2620Platform.LootsEntity entity;
        private @Nullable Minecraft1205Platform.LootsEquipment equipment;
        private @Nullable Minecraft1219Platform.LootsGameplay gameplay;
        private @Nullable Minecraft1219Platform.LootsHarvest harvest;
        private @Nullable Minecraft1203Platform.LootsPot pot;
        private @Nullable Minecraft1212Platform.LootsShearing shearing;
        private @Nullable Minecraft1205Platform.LootsSpawner spawner;
        private @Nullable LootsTill till;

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
        public @NotNull LootsBarrels barrels() {
            if (this.barrels == null) {
                this.barrels = new LootsBarrelsImpl(this.nexo);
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
        public @NotNull LootsChest chest() {
            if (this.chest == null) {
                this.chest = new LootsChestImpl(this.nexo);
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
        public @NotNull Minecraft2620Platform.LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft2620PlatformImpl.LootsEntityImpl(this.nexo);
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
        public @NotNull LootsTill till() {
            if (this.till == null) {
                this.till = new LootsTillImpl(this.nexo);
            }
            return this.till;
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
        private @Nullable ImagesMap map;
        private @Nullable Minecraft1219Platform.ImagesMisc misc;
        private @Nullable Minecraft12111Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1217Platform.ImagesPainting painting;
        private @Nullable ImagesPalettes palettes;
        private @Nullable ImagesParticle particle;
        private @Nullable ImagesTrims trims;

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
        public @NotNull ImagesMap map() {
            if (this.map == null) {
                this.map = new ImagesMapImpl(this.nexo);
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
        public @NotNull ImagesPalettes palettes() {
            if (this.palettes == null) {
                this.palettes = new ImagesPalettesImpl(this.nexo);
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
        public @NotNull ImagesTrims trims() {
            if (this.trims == null) {
                this.trims = new ImagesTrimsImpl(this.nexo);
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
        private @Nullable RecipeTags recipe;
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
        public @NotNull RecipeTags recipe() {
            if (this.recipe == null) {
                this.recipe = new RecipeTagsImpl();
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

    static class BlocksImpl extends Minecraft2620PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "black_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "blue_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "brown_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cyan_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "gray_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "green_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_blue_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "light_gray_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "lime_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "magenta_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangePoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "orange_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pink_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarButton() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_button"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarDoor() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_door"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarFence() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_fence"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarFenceGate() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_fence_gate"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarHangingSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarLog() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_log"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarPlanks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_planks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarPressurePlate() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_pressure_plate"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarSapling() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarTrapdoor() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_trapdoor"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarWallHangingSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_wall_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarWallSign() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_wall_sign"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poplarWood() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "poplar_wood"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedPoplarSapling() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_poplar_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "purple_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redShrub() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_shrub"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "red_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> shelfMushroom() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "shelf_mushroom"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strawBed() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "straw_bed"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedPoplarLog() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_poplar_log"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> strippedPoplarWood() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "stripped_poplar_wood"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "white_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "yellow_wool_stairs"));
        }

    }

    static class ItemsImpl extends Minecraft2620PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> abandonedCampMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "abandoned_camp_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "black_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "blue_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "brown_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> buriedAncientCityMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "buried_ancient_city_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> buriedMineshaftMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "buried_mineshaft_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> buriedTreasureMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "buried_treasure_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> buriedTrialChambersMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "buried_trial_chambers_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cyan_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> desertPyramidMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "desert_pyramid_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> desertVillageMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "desert_village_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "gray_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "green_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> junglePyramidMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_pyramid_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_blue_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "light_gray_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "lime_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "magenta_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oceanMonumentMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "ocean_monument_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangePoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "orange_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pink_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> plainsVillageMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "plains_village_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarBoat() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_boat"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarButton() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_button"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_chest_boat"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarDoor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_door"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarFence() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_fence"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarFenceGate() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_fence_gate"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarHangingSign() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarLog() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_log"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarPlanks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_planks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarPressurePlate() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_pressure_plate"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarSapling() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarSign() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_sign"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarTrapdoor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_trapdoor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poplarWood() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "poplar_wood"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "purple_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redShrub() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_shrub"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "red_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> savannaVillageMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "savanna_village_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shelfMushroom() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "shelf_mushroom"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowyVillageMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "snowy_village_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strawBed() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "straw_bed"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedPoplarLog() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_poplar_log"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> strippedPoplarWood() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "stripped_poplar_wood"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> swampHutMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "swamp_hut_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> taigaVillageMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "taiga_village_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warmOceanRuinsMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warm_ocean_ruins_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "white_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> woodlandMansionMap() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "woodland_mansion_map"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowCushion() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_cushion"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "yellow_wool_stairs"));
        }

    }

    static class EntitiesImpl extends Minecraft2620PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> cushion() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "cushion"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> poplarBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "poplar_boat"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> poplarChestBoat() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "poplar_chest_boat"));
        }

    }

    static class SoundsBlockImpl extends Minecraft2620PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> poplarLeavesAmbient() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.poplar_leaves.ambient"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> poplarLeavesBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.poplar_leaves.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> poplarLeavesFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.poplar_leaves.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> poplarLeavesHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.poplar_leaves.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> poplarLeavesPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.poplar_leaves.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> poplarLeavesStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.poplar_leaves.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> redShrubBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.red_shrub.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> redShrubPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.red_shrub.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfMushroomBounce() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf_mushroom.bounce"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfMushroomBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf_mushroom.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfMushroomFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf_mushroom.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfMushroomPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf_mushroom.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfMushroomStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf_mushroom.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> strawBedBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.straw_bed.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> strawBedBreakLeave() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.straw_bed.break_leave"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> strawBedFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.straw_bed.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> strawBedHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.straw_bed.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> strawBedPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.straw_bed.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> strawBedStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.straw_bed.step"));
        }

    }

    static class SoundsEntityImpl extends Minecraft2620PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cushionBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cushion.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cushionGetUp() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cushion.get_up"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cushionPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cushion.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cushionSit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.cushion.sit"));
        }

    }

    static class ParticlesImpl extends Minecraft2620PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> orangePoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "orange_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> redPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "red_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> yellowPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "yellow_poplar_leaves"));
        }

    }

    static class LootsBarrelsImpl implements LootsBarrels {

        protected final @NotNull NexoMinecraft nexo;

        public LootsBarrelsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> abandonedCampBarrel() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "barrels/abandoned_camp_barrel"));
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class LootsBlockImpl extends Minecraft2620PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/black_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/black_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/black_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/black_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/blue_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/blue_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/blue_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/blue_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brown_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brown_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brown_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/brown_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cyan_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cyan_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cyan_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cyan_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/gray_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/gray_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/gray_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/gray_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/green_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/green_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/green_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/green_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_blue_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_blue_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_blue_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_blue_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_gray_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_gray_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_gray_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/light_gray_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/lime_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/lime_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/lime_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/lime_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/magenta_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/magenta_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/magenta_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/magenta_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/orange_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/orange_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangePoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/orange_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/orange_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/orange_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pink_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pink_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pink_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pink_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarButton() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_button"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarDoor() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_door"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarFence() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_fence"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarFenceGate() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_fence_gate"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarHangingSign() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_hanging_sign"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarLog() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_log"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarPlanks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_planks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarPressurePlate() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_pressure_plate"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarSapling() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarSign() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_sign"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarTrapdoor() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_trapdoor"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poplarWood() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/poplar_wood"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedPoplarSapling() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/potted_poplar_sapling"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/purple_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/purple_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/purple_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/purple_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redShrub() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_shrub"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/red_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shelfMushroom() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/shelf_mushroom"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strawBed() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/straw_bed"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedPoplarLog() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/stripped_poplar_log"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strippedPoplarWood() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/stripped_poplar_wood"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/white_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/white_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/white_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/white_wool_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowConcreteSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/yellow_concrete_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowConcreteStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/yellow_concrete_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowPoplarLeaves() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/yellow_poplar_leaves"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowWoolSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/yellow_wool_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowWoolStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/yellow_wool_stairs"));
        }

    }

    static class LootsChestImpl extends Minecraft1205PlatformImpl.LootsChestImpl implements LootsChest {

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> abandonedCampCommonChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests/abandoned_camp_common_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> abandonedCampSecretChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests/abandoned_camp_secret_chest"));
        }

    }

    static class LootsTillImpl implements LootsTill {

        protected final @NotNull NexoMinecraft nexo;

        public LootsTillImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> rootedDirt() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "till/rooted_dirt"));
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class BiomesImpl extends Minecraft2620PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> dappledForest() {
            return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "dappled_forest"));
        }

    }

    static class DecorationsImpl extends Minecraft2620PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> bambooInStructure() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "bamboo_in_structure"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> brownMushroomDappledForest() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "brown_mushroom_dappled_forest"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fallenPoplarTree() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_poplar_tree"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> orangePoplar() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "orange_poplar"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> orangePoplarLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "orange_poplar_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchRedShrub() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_red_shrub"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redPoplar() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "red_poplar"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redPoplarLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "red_poplar_leaf_litter"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesDappledForest() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_dappled_forest"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> yellowPoplar() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "yellow_poplar"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> yellowPoplarLeafLitter() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "yellow_poplar_leaf_litter"));
        }

    }

    static class StructuresImpl extends Minecraft1210PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampBambooJungle() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_bamboo_jungle"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampBirchForest() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_birch_forest"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampCherryGrove() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_cherry_grove"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampDappledForest() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_dappled_forest"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampFlowerForest() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_flower_forest"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampForest() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_forest"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampMeadow() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_meadow"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampOldGrowthBirchForest() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_old_growth_birch_forest"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampOldGrowthPineTaiga() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_old_growth_pine_taiga"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampOldGrowthSpruceTaiga() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_old_growth_spruce_taiga"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampPaleGarden() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_pale_garden"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampSavanna() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_savanna"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampSnowyTaiga() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_snowy_taiga"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampSparseJungle() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_sparse_jungle"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampSwamp() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_swamp"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampTaiga() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_taiga"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampWindsweptForest() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_windswept_forest"));
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> abandonedCampWoodedBadlands() {
            return Feature.Identity.unbound(Feature.Type.STRUCTURE, Location.of("minecraft", "abandoned_camp_wooded_badlands"));
        }

    }

    static class CommandsImpl extends Minecraft2620PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> compute() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "compute"));
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> posteffect() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "posteffect"));
        }

    }

    static class DataImpl extends Minecraft2620PlatformImpl.DataImpl implements Data {

        public DataImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> attackAnimation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "attack_animation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> blockTransformer() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "block_transformer"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> brewingFuel() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brewing_fuel"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> compostable() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "compostable"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> cookingFuel() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cooking_fuel"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> cushionColor() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cushion/color"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> interactAnimation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "interact_animation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> mobVisibility() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mob_visibility"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> providesPotteryPattern() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "provides_pottery_pattern"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> signTextBack() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sign_text_back"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> signTextFront() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sign_text_front"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> villagerFood() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "villager_food"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase<?>> waxed() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed"));
        }

    }

    static class PropertiesBlockImpl extends Minecraft2620PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_poplar_leaves/distance"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesPersistent() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_poplar_leaves/persistent"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_poplar_leaves/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonFace() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_button/face"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_button/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_button/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorHinge() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door/hinge"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorOpen() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door/open"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_gate/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateInWall() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_gate/in_wall"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateOpen() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_gate/open"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGatePowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_gate/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignAttached() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_hanging_sign/attached"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignRotation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_hanging_sign/rotation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_hanging_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarLogAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_log/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarPressurePlatePowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_pressure_plate/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSaplingStage() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_sapling/stage"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSignRotation() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_sign/rotation"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorOpen() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor/open"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallHangingSignFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wall_hanging_sign/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallHangingSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wall_hanging_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallSignFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wall_sign/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallSignWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wall_sign/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWoodAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wood/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_poplar_leaves/distance"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesPersistent() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_poplar_leaves/persistent"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_poplar_leaves/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> shelfMushroomAge() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "shelf_mushroom/age"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> shelfMushroomFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "shelf_mushroom/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "straw_bed/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedOccupied() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "straw_bed/occupied"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedPart() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "straw_bed/part"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPoplarLogAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_poplar_log/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPoplarWoodAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_poplar_wood/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesDistance() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_poplar_leaves/distance"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesPersistent() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_poplar_leaves/persistent"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_poplar_leaves/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_stairs/waterlogged"));
        }

    }

    static class ShadersImpl extends Minecraft2620PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> blitDepth() {
            return get("shaders/core/blit_depth");
        }

        @Override
        public @Nullable Resource<Shader> clouds() {
            return get("shaders/core/clouds");
        }

        @Override
        public @Nullable Resource<Shader> integrateDepth() {
            return get("shaders/core/integrate_depth");
        }

        @Override
        public @Nullable Resource<Shader> oitComposite() {
            return get("shaders/core/oit_composite");
        }

        @Override
        public @Nullable Resource<Shader> oitDepthBoundsCull() {
            return get("shaders/core/oit_depth_bounds_cull");
        }

        @Override
        public @Nullable Resource<Shader> worldBorder() {
            return get("shaders/core/world_border");
        }

    }

    static class ImagesBlockImpl extends Minecraft2620PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> destroyOitStage0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> destroyOitStage1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> destroyOitStage2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> destroyOitStage3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> destroyOitStage4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> destroyOitStage5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> destroyOitStage6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> destroyOitStage7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> destroyOitStage8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> destroyOitStage9() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangePoplarLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarDoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarDoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarLogTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarPlanks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarTrapdoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redPoplarLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redShrub() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> shelfMushroomParticle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> shelfMushroomStage0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> shelfMushroomStage1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> strawBed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> strawBedParticle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> strippedPoplarLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> strippedPoplarLogTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowPoplarLeaves() {
            return null;
        }

    }

    static class ImagesEntityImpl extends Minecraft2620PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> boatPoplar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestBoatPoplar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionBlackCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionBlueCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionBrownCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionCyanCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionGrayCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionGreenCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionLightBlueCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionLightGrayCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionLimeCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionMagentaCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionOrangeCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionPinkCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionPurpleCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionRedCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionWhiteCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cushionYellowCushion() {
            return null;
        }

    }

    static class ImagesGuiImpl extends Minecraft2620PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> hangingSignsPoplar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> realmsFriends() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> realmsMinigames() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> realmsPrivateServer() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> signsPoplar() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetRealmsButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetRealmsButtonDisabled() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetRealmsButtonHighlighted() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft2620PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> abandonedCampMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blackCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> blueCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> brownCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> buriedAncientCityMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> buriedMineshaftMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> buriedTreasureMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> buriedTrialChambersMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cyanCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> desertPyramidMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> desertVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> grayCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> greenCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> junglePyramidMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightBlueCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> lightGrayCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> limeCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> magentaCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> oceanMonumentMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangeCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pinkCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> plainsVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarChestBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarDoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> poplarSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> purpleCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> savannaVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> snowyVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> swampHutMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> taigaVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> warmOceanRuinsMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> whiteCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> woodlandMansionMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowCushion() {
            return null;
        }

    }

    static class ImagesMapImpl extends Minecraft1205PlatformImpl.ImagesMapImpl implements ImagesMap {

        public ImagesMapImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> decorationsAbandonedCamp() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> decorationsAncientCity() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> decorationsDesertPyramid() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> decorationsMineshaft() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> decorationsWarmOceanRuins() {
            return null;
        }

    }

    static class ImagesPalettesImpl implements ImagesPalettes {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesPalettesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> trimAmethyst() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimCopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimCopperDarker() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimDiamondDarker() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimEmerald() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimGold() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimGoldDarker() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimIron() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimIronDarker() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimLapis() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimNetherite() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimNetheriteDarker() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimQuartz() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimRedstone() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimResin() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trimBase() {
            return null;
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesParticleImpl extends Minecraft2620PlatformImpl.ImagesParticleImpl implements ImagesParticle {

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> orangePoplar1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangePoplar2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangePoplar3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> orangePoplar4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redPoplar1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redPoplar2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redPoplar3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> redPoplar4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowPoplar1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowPoplar2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowPoplar3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> yellowPoplar4() {
            return null;
        }

    }

    static class ImagesTrimsImpl extends Minecraft1219PlatformImpl.ImagesTrimsImpl implements ImagesTrims {

        public ImagesTrimsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class ModelsBlockImpl extends Minecraft2620PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blackConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangePoplarLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarButton() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarButtonInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarButtonPressed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarDoorBottomLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarDoorBottomLeftOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarDoorBottomRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarDoorBottomRightOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarDoorTopLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarDoorTopLeftOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarDoorTopRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarDoorTopRightOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarFenceGate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarFenceGateOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarFenceGateWall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarFenceGateWallOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarFenceInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarFencePost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarFenceSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarHangingSignAttachedRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarHangingSignAttachedRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarHangingSignAttachedRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarHangingSignAttachedRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarHangingSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarHangingSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarHangingSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarHangingSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarLogHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarPlanks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarPressurePlate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarPressurePlateDown() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarSignRot0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarSignRot1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarSignRot2() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarSignRot3() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarTrapdoorBottom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarTrapdoorOpen() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarTrapdoorTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarWallHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pottedPoplarSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redPoplarLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redShrub() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> shelfMushroomStage0() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> shelfMushroomStage1() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> strawBedFoot() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> strawBedHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> strippedPoplarLog() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> strippedPoplarLogHorizontal() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> strippedPoplarWood() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateCubeBottomTopIndented() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteWoolStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowConcreteSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowConcreteSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowConcreteStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowConcreteStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowConcreteStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowPoplarLeaves() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowWoolSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowWoolSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowWoolStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowWoolStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowWoolStairsOuter() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft2620PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> abandonedCampMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blackCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blueCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> brownCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> buriedAncientCityMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> buriedMineshaftMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> buriedTreasureMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> buriedTrialChambersMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> desertPyramidMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> desertVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> grayCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> greenCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> junglePyramidMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightGrayCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> limeCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> magentaCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oceanMonumentMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> orangeCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pinkCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> plainsVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarChestBoat() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarDoor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarHangingSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarSapling() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> poplarSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> purpleCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redShrub() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> savannaVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> snowyVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> swampHutMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> taigaVillageMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warmOceanRuinsMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteCushion() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> woodlandMansionMap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowCushion() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft2620PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag blocksDolphinJump() {
            return Feature.Tag.of("minecraft", "blocks_dolphin_jump");
        }

        @Override
        public @NotNull Feature.Tag blocksFluidFlow() {
            return Feature.Tag.of("minecraft", "blocks_fluid_flow");
        }

        @Override
        public @NotNull Feature.Tag blocksLavaFireSpread() {
            return Feature.Tag.of("minecraft", "blocks_lava_fire_spread");
        }

        @Override
        public @NotNull Feature.Tag blocksMotion() {
            return Feature.Tag.of("minecraft", "blocks_motion");
        }

        @Override
        public @NotNull Feature.Tag blocksMotionInHeightmap() {
            return Feature.Tag.of("minecraft", "blocks_motion_in_heightmap");
        }

        @Override
        public @NotNull Feature.Tag blocksMotionInHeightmapNoLeaves() {
            return Feature.Tag.of("minecraft", "blocks_motion_in_heightmap_no_leaves");
        }

        @Override
        public @NotNull Feature.Tag blocksMotionNoLeaves() {
            return Feature.Tag.of("minecraft", "blocks_motion_no_leaves");
        }

        @Override
        public @NotNull Feature.Tag cannotPlaceBasaltPillarOn() {
            return Feature.Tag.of("minecraft", "cannot_place_basalt_pillar_on");
        }

        @Override
        public @NotNull Feature.Tag catDoesNotTeleportTo() {
            return Feature.Tag.of("minecraft", "cat_does_not_teleport_to");
        }

        @Override
        public @NotNull Feature.Tag catsCanLieOn() {
            return Feature.Tag.of("minecraft", "cats_can_lie_on");
        }

        @Override
        public @NotNull Feature.Tag catsCanSitOn() {
            return Feature.Tag.of("minecraft", "cats_can_sit_on");
        }

        @Override
        public @NotNull Feature.Tag causesSuffocation() {
            return Feature.Tag.of("minecraft", "causes_suffocation");
        }

        @Override
        public @NotNull Feature.Tag concreteSlabs() {
            return Feature.Tag.of("minecraft", "concrete_slabs");
        }

        @Override
        public @NotNull Feature.Tag concreteStairs() {
            return Feature.Tag.of("minecraft", "concrete_stairs");
        }

        @Override
        public @NotNull Feature.Tag conduitEffectBlock() {
            return Feature.Tag.of("minecraft", "conduit_effect_block");
        }

        @Override
        public @NotNull Feature.Tag convertibleToMud() {
            return Feature.Tag.of("minecraft", "convertible_to_mud");
        }

        @Override
        public @NotNull Feature.Tag cushionUsesCollisionShape() {
            return Feature.Tag.of("minecraft", "cushion_uses_collision_shape");
        }

        @Override
        public @NotNull Feature.Tag dangerousForTeleportation() {
            return Feature.Tag.of("minecraft", "dangerous_for_teleportation");
        }

        @Override
        public @NotNull Feature.Tag endermanDoesNotTeleportTo() {
            return Feature.Tag.of("minecraft", "enderman_does_not_teleport_to");
        }

        @Override
        public @NotNull Feature.Tag entitiesCanTeleportTo() {
            return Feature.Tag.of("minecraft", "entities_can_teleport_to");
        }

        @Override
        public @NotNull Feature.Tag heightSpecificOreReplaceables() {
            return Feature.Tag.of("minecraft", "height_specific_ore_replaceables");
        }

        @Override
        public @NotNull Feature.Tag iceMeltsWhenDestroyedAbove() {
            return Feature.Tag.of("minecraft", "ice_melts_when_destroyed_above");
        }

        @Override
        public @NotNull Feature.Tag netherPortalFrame() {
            return Feature.Tag.of("minecraft", "nether_portal_frame");
        }

        @Override
        public @NotNull Feature.Tag ores() {
            return Feature.Tag.of("minecraft", "ores");
        }

        @Override
        public @NotNull Feature.Tag poplarLogs() {
            return Feature.Tag.of("minecraft", "poplar_logs");
        }

        @Override
        public @NotNull Feature.Tag requiredForPoplarLeafAmbience() {
            return Feature.Tag.of("minecraft", "required_for_poplar_leaf_ambience");
        }

        @Override
        public @NotNull Feature.Tag sculkGrowthInhibitors() {
            return Feature.Tag.of("minecraft", "sculk_growth_inhibitors");
        }

        @Override
        public @NotNull Feature.Tag shulkerDoesNotTeleportTo() {
            return Feature.Tag.of("minecraft", "shulker_does_not_teleport_to");
        }

        @Override
        public @NotNull Feature.Tag skulls() {
            return Feature.Tag.of("minecraft", "skulls");
        }

        @Override
        public @NotNull Feature.Tag speedsUpZombieVillagerCuring() {
            return Feature.Tag.of("minecraft", "speeds_up_zombie_villager_curing");
        }

        @Override
        public @NotNull Feature.Tag turnsIntoDirtPath() {
            return Feature.Tag.of("minecraft", "turns_into_dirt_path");
        }

        @Override
        public @NotNull Feature.Tag turnsIntoFarmland() {
            return Feature.Tag.of("minecraft", "turns_into_farmland");
        }

        @Override
        public @NotNull Feature.Tag uncarvable() {
            return Feature.Tag.of("minecraft", "uncarvable");
        }

        @Override
        public @NotNull Feature.Tag villagerBabiesCanJumpOnBed() {
            return Feature.Tag.of("minecraft", "villager_babies_can_jump_on_bed");
        }

        @Override
        public @NotNull Feature.Tag villagersCanSleepOnBed() {
            return Feature.Tag.of("minecraft", "villagers_can_sleep_on_bed");
        }

        @Override
        public @NotNull Feature.Tag washedAwayByFluids() {
            return Feature.Tag.of("minecraft", "washed_away_by_fluids");
        }

        @Override
        public @NotNull Feature.Tag woolSlabs() {
            return Feature.Tag.of("minecraft", "wool_slabs");
        }

        @Override
        public @NotNull Feature.Tag woolStairs() {
            return Feature.Tag.of("minecraft", "wool_stairs");
        }

    }

    static class ItemTagsImpl extends Minecraft2620PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag brewingPotionInputs() {
            return Feature.Tag.of("minecraft", "brewing_potion_inputs");
        }

        @Override
        public @NotNull Feature.Tag clonableMaps() {
            return Feature.Tag.of("minecraft", "clonable_maps");
        }

        @Override
        public @NotNull Feature.Tag concreteSlabs() {
            return Feature.Tag.of("minecraft", "concrete_slabs");
        }

        @Override
        public @NotNull Feature.Tag concreteStairs() {
            return Feature.Tag.of("minecraft", "concrete_stairs");
        }

        @Override
        public @NotNull Feature.Tag cushions() {
            return Feature.Tag.of("minecraft", "cushions");
        }

        @Override
        public @NotNull Feature.Tag dousesCampfires() {
            return Feature.Tag.of("minecraft", "douses_campfires");
        }

        @Override
        public @NotNull Feature.Tag extendableMaps() {
            return Feature.Tag.of("minecraft", "extendable_maps");
        }

        @Override
        public @NotNull Feature.Tag furnaceFuelBottomTakeable() {
            return Feature.Tag.of("minecraft", "furnace_fuel_bottom_takeable");
        }

        @Override
        public @NotNull Feature.Tag mushrooms() {
            return Feature.Tag.of("minecraft", "mushrooms");
        }

        @Override
        public @NotNull Feature.Tag ores() {
            return Feature.Tag.of("minecraft", "ores");
        }

        @Override
        public @NotNull Feature.Tag poplarLogs() {
            return Feature.Tag.of("minecraft", "poplar_logs");
        }

        @Override
        public @NotNull Feature.Tag woolSlabs() {
            return Feature.Tag.of("minecraft", "wool_slabs");
        }

        @Override
        public @NotNull Feature.Tag woolStairs() {
            return Feature.Tag.of("minecraft", "wool_stairs");
        }

    }

    static class FluidTagsImpl extends Minecraft2610PlatformImpl.FluidTagsImpl implements FluidTags {

        @Override
        public @NotNull Feature.Tag axolotlTriesToFind() {
            return Feature.Tag.of("minecraft", "axolotl_tries_to_find");
        }

        @Override
        public @NotNull Feature.Tag dolphinTriesToFind() {
            return Feature.Tag.of("minecraft", "dolphin_tries_to_find");
        }

        @Override
        public @NotNull Feature.Tag entityFloatable() {
            return Feature.Tag.of("minecraft", "entity_floatable");
        }

        @Override
        public @NotNull Feature.Tag frogTriesToFindLandNear() {
            return Feature.Tag.of("minecraft", "frog_tries_to_find_land_near");
        }

    }

    static class EntityTagsImpl extends Minecraft2620PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag cannotBeDismountedByItemUsage() {
            return Feature.Tag.of("minecraft", "cannot_be_dismounted_by_item_usage");
        }

    }

    static class RecipeTagsImpl extends Minecraft1160PlatformImpl.RecipeTagsImpl implements RecipeTags {

        @Override
        public @NotNull Feature.Tag brewing() {
            return Feature.Tag.of("minecraft", "brewing");
        }

    }

    static class BiomeTagsImpl extends Minecraft12111PlatformImpl.BiomeTagsImpl implements BiomeTags {

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampBambooJungle() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_bamboo_jungle");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampBirchForest() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_birch_forest");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampCherryGrove() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_cherry_grove");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampDappledForest() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_dappled_forest");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampFlowerForest() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_flower_forest");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampForest() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_forest");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampMeadow() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_meadow");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampOldGrowthBirchForest() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_old_growth_birch_forest");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampOldGrowthPineTaiga() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_old_growth_pine_taiga");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampOldGrowthSpruceTaiga() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_old_growth_spruce_taiga");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampPaleGarden() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_pale_garden");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampSavanna() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_savanna");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampSnowyTaiga() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_snowy_taiga");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampSparseJungle() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_sparse_jungle");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampSwamp() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_swamp");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampTaiga() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_taiga");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampWindsweptForest() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_windswept_forest");
        }

        @Override
        public @NotNull Feature.Tag hasStructureAbandonedCampWoodedBadlands() {
            return Feature.Tag.of("minecraft", "has_structure/abandoned_camp_wooded_badlands");
        }

    }

    static class StructureTagsImpl extends Minecraft1215PlatformImpl.StructureTagsImpl implements StructureTags {

        @Override
        public @NotNull Feature.Tag abandonedCamp() {
            return Feature.Tag.of("minecraft", "abandoned_camp");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampBambooJungle() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_bamboo_jungle");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampBirchForest() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_birch_forest");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampCherryGrove() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_cherry_grove");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampDappledForest() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_dappled_forest");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampFlowerForest() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_flower_forest");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampPaleGarden() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_pale_garden");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampSwamp() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_swamp");
        }

        @Override
        public @NotNull Feature.Tag onAbandonedCampWindsweptForest() {
            return Feature.Tag.of("minecraft", "on_abandoned_camp_windswept_forest");
        }

        @Override
        public @NotNull Feature.Tag onAncientCityMaps() {
            return Feature.Tag.of("minecraft", "on_ancient_city_maps");
        }

        @Override
        public @NotNull Feature.Tag onBuriedTrialChambersMaps() {
            return Feature.Tag.of("minecraft", "on_buried_trial_chambers_maps");
        }

        @Override
        public @NotNull Feature.Tag onDesertPyramidMaps() {
            return Feature.Tag.of("minecraft", "on_desert_pyramid_maps");
        }

        @Override
        public @NotNull Feature.Tag onJunglePyramidMaps() {
            return Feature.Tag.of("minecraft", "on_jungle_pyramid_maps");
        }

        @Override
        public @NotNull Feature.Tag onMineshaftMaps() {
            return Feature.Tag.of("minecraft", "on_mineshaft_maps");
        }

        @Override
        public @NotNull Feature.Tag onOceanMonumentMaps() {
            return Feature.Tag.of("minecraft", "on_ocean_monument_maps");
        }

        @Override
        public @NotNull Feature.Tag onOceanRuinWarmMaps() {
            return Feature.Tag.of("minecraft", "on_ocean_ruin_warm_maps");
        }

        @Override
        public @NotNull Feature.Tag onSwampHutMaps() {
            return Feature.Tag.of("minecraft", "on_swamp_hut_maps");
        }

        @Override
        public @NotNull Feature.Tag onWoodlandMansionMaps() {
            return Feature.Tag.of("minecraft", "on_woodland_mansion_maps");
        }

    }

}
