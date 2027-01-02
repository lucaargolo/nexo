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

public final class Minecraft1219PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1219Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1214Platform.Biomes biomes;
    private @Nullable Minecraft1215Platform.Decorations decorations;
    private @Nullable Minecraft1210Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft1215Platform.Data data;
    private @Nullable Minecraft1216Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable Tags tags;
    private @Nullable Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1219PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21.9";
    }

    @Override
    public int dataVersion() {
        return 4554;
    }

    @Override
    public int assetVersion() {
        return 69;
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
    public @NotNull Minecraft1216Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1216PlatformImpl.AttributesImpl(this.nexo);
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

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applyBlocksMap(map);
        removeAll(map, "chain");
        map.put("iron_chain", "chain");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1210PlatformImpl.applyItemsMap(map);
        removeAll(map, "chain");
        map.put("iron_chain", "chain");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1205PlatformImpl.applyLootsMap(map);
        removeAll(map, "blocks/chain");
        map.put("blocks/iron_chain", "blocks/chain");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1215PlatformImpl.applyDataMap(map);
        removeAll(map, "chain/axis", "chain/waterlogged");
        map.put("iron_chain/axis", "chain/axis");
        map.put("iron_chain/waterlogged", "chain/waterlogged");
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
        private @Nullable SoundsWeather weather;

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
        public @NotNull SoundsWeather weather() {
            if (this.weather == null) {
                this.weather = new SoundsWeatherImpl(this.nexo);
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
        private @Nullable LootsBrush brush;
        private @Nullable LootsCarve carve;
        private @Nullable LootsChargedCreeper chargedCreeper;
        private @Nullable Minecraft1205Platform.LootsChest chest;
        private @Nullable Minecraft1203Platform.LootsDispenser dispenser;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft1205Platform.LootsEquipment equipment;
        private @Nullable LootsGameplay gameplay;
        private @Nullable LootsHarvest harvest;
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
        public @NotNull LootsBrush brush() {
            if (this.brush == null) {
                this.brush = new LootsBrushImpl(this.nexo);
            }
            return this.brush;
        }

        @Override
        public @NotNull LootsCarve carve() {
            if (this.carve == null) {
                this.carve = new LootsCarveImpl(this.nexo);
            }
            return this.carve;
        }

        @Override
        public @NotNull LootsChargedCreeper chargedCreeper() {
            if (this.chargedCreeper == null) {
                this.chargedCreeper = new LootsChargedCreeperImpl(this.nexo);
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
        public @NotNull LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new LootsGameplayImpl(this.nexo);
            }
            return this.gameplay;
        }

        @Override
        public @NotNull LootsHarvest harvest() {
            if (this.harvest == null) {
                this.harvest = new LootsHarvestImpl(this.nexo);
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
        private @Nullable ImagesEnvironment environment;
        private @Nullable Minecraft1200Platform.ImagesFont font;
        private @Nullable Minecraft1216Platform.ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft1205Platform.ImagesMap map;
        private @Nullable ImagesMisc misc;
        private @Nullable Minecraft1210Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1217Platform.ImagesPainting painting;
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
        public @NotNull Minecraft1216Platform.ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new Minecraft1216PlatformImpl.ImagesGuiImpl(this.nexo);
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
        private @Nullable Minecraft1216Platform.SoundChannels soundChannel;
        private @Nullable Minecraft1215Platform.BiomeColors biomeColor;
        private @Nullable Minecraft1160Platform.BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable Minecraft1180Platform.SpawnCategories spawnCategory;
        private @Nullable Minecraft1160Platform.RenderLayers renderLayer;
        private @Nullable ModelTransforms modelTransform;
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
        public @NotNull Minecraft1160Platform.RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new Minecraft1160PlatformImpl.RenderLayersImpl(this.nexo);
            }
            return this.renderLayer;
        }

        @Override
        public @NotNull ModelTransforms modelTransform() {
            if (this.modelTransform == null) {
                this.modelTransform = new ModelTransformsImpl(this.nexo);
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

    static class BlocksImpl extends Minecraft1216PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "acacia_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "bamboo_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "birch_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cherryShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "cherry_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperTorch() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_torch"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperWallTorch() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "copper_wall_torch"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crimsonShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "crimson_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "dark_oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "exposed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> ironChain() {
            return get("chain");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "jungle_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mangroveShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "mangrove_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "oxidized_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> paleOakShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "pale_oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "spruce_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> warpedShelf() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "warped_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_exposed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_oxidized_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "waxed_weathered_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperBars() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperChain() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperChest() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredLightningRod() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "weathered_lightning_rod"));
        }

    }

    static class ItemsImpl extends Minecraft1217PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "acacia_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bambooShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "bamboo_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "birch_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cherryShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "cherry_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperAxe() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_axe"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperBoots() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_boots"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperChestplate() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_chestplate"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperGolemSpawnEgg() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_golem_spawn_egg"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperHelmet() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_helmet"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperHoe() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_hoe"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperHorseArmor() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_horse_armor"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperLeggings() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_leggings"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperNugget() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_nugget"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperPickaxe() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_pickaxe"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperShovel() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_shovel"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperSword() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_sword"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperTorch() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "copper_torch"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crimsonShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "crimson_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "dark_oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "exposed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironChain() {
            return get("chain");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "jungle_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mangroveShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "mangrove_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "oxidized_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paleOakShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "pale_oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "spruce_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> warpedShelf() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "warped_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_exposed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_oxidized_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "waxed_weathered_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperBars() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperChain() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperChest() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredLightningRod() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "weathered_lightning_rod"));
        }

    }

    static class EntitiesImpl extends Minecraft1216PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> copperGolem() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "copper_golem"));
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> mannequin() {
            return Feature.Identity.unbound(Feature.Type.ENTITY, Location.of("minecraft", "mannequin"));
        }

    }

    static class SoundsBlockImpl extends Minecraft1216PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperChestClose() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_chest.close"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperChestOpen() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_chest.open"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperChestOxidizedClose() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_chest_oxidized.close"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperChestOxidizedOpen() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_chest_oxidized.open"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperChestWeatheredClose() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_chest_weathered.close"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperChestWeatheredOpen() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_chest_weathered.open"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemStatueBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_golem_statue.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemStatueFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_golem_statue.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemStatueHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_golem_statue.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemStatuePlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_golem_statue.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemStatueStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.copper_golem_statue.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfActivate() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.activate"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfDeactivate() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.deactivate"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfMultiSwap() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.multi_swap"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfPlaceItem() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.place_item"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfSingleSwap() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.single_swap"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> shelfTakeItem() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.shelf.take_item"));
        }

    }

    static class SoundsEntityImpl extends Minecraft1216PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemItemDrop() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.item_drop"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemItemNoDrop() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.item_no_drop"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemNoItemGet() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.no_item_get"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemNoItemNoGet() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.no_item_no_get"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemShear() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.shear"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemSpawn() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.spawn"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemSpin() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.spin"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemBecomeStatue() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_become_statue"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemOxidizedDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_oxidized.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemOxidizedHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_oxidized.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemOxidizedSpin() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_oxidized.spin"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemOxidizedStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_oxidized.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemWeatheredDeath() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_weathered.death"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemWeatheredHurt() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_weathered.hurt"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemWeatheredSpin() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_weathered.spin"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperGolemWeatheredStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.copper_golem_weathered.step"));
        }

    }

    static class SoundsItemImpl extends Minecraft1216PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> armorEquipCopper() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item.armor.equip_copper"));
        }

    }

    static class SoundsWeatherImpl extends Minecraft190PlatformImpl.SoundsWeatherImpl implements SoundsWeather {

        public SoundsWeatherImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endFlash() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "weather.end_flash"));
        }

    }

    static class ParticlesImpl extends Minecraft1215PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> copperFireFlame() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "copper_fire_flame"));
        }

    }

    static class LootsBlockImpl extends Minecraft1216PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/acacia_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/bamboo_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/birch_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cherryShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/cherry_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> copperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> copperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> copperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> copperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> copperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> copperTorch() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/copper_torch"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crimsonShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/crimson_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/dark_oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/exposed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/exposed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/exposed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/exposed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/exposed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/exposed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ironChain() {
            return get("blocks/chain");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/jungle_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mangroveShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/mangrove_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oxidized_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oxidized_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oxidized_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oxidized_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oxidized_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/oxidized_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> paleOakShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/pale_oak_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/spruce_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> warpedShelf() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/warped_shelf"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_exposed_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_exposed_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_exposed_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_exposed_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_exposed_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_exposed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_oxidized_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_oxidized_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_oxidized_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_oxidized_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_oxidized_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_oxidized_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_weathered_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_weathered_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_weathered_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_weathered_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_weathered_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/waxed_weathered_lightning_rod"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredCopperBars() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/weathered_copper_bars"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredCopperChain() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/weathered_copper_chain"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredCopperChest() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/weathered_copper_chest"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredCopperGolemStatue() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/weathered_copper_golem_statue"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredCopperLantern() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/weathered_copper_lantern"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredLightningRod() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/weathered_lightning_rod"));
        }

    }

    static class LootsBrushImpl implements LootsBrush {

        protected final @NotNull NexoMinecraft nexo;

        public LootsBrushImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> armadillo() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "brush/armadillo"));
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class LootsCarveImpl implements LootsCarve {

        protected final @NotNull NexoMinecraft nexo;

        public LootsCarveImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pumpkin() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "carve/pumpkin"));
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class LootsChargedCreeperImpl implements LootsChargedCreeper {

        protected final @NotNull NexoMinecraft nexo;

        public LootsChargedCreeperImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> creeper() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper/creeper"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> piglin() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper/piglin"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> root() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper/root"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> skeleton() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper/skeleton"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> witherSkeleton() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper/wither_skeleton"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> zombie() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper/zombie"));
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class LootsEntityImpl extends Minecraft1216PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> copperGolem() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/copper_golem"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mannequin() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities/mannequin"));
        }

    }

    static class LootsGameplayImpl extends Minecraft1212PlatformImpl.LootsGameplayImpl implements LootsGameplay {

        public LootsGameplayImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> turtleGrow() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay/turtle_grow"));
        }

    }

    static class LootsHarvestImpl implements LootsHarvest {

        protected final @NotNull NexoMinecraft nexo;

        public LootsHarvestImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> beehive() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "harvest/beehive"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> caveVine() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "harvest/cave_vine"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sweetBerryBush() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "harvest/sweet_berry_bush"));
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class CommandsImpl extends Minecraft1216PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> fetchprofile() {
            return Feature.Identity.unbound(Feature.Type.COMMAND, Location.of("minecraft", "fetchprofile"));
        }

    }

    static class PropertiesBlockImpl extends Minecraft1216PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> copperWallTorchFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_wall_torch/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_lightning_rod/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironChainAxis() {
            return getConstrained("chain/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> ironChainWaterlogged() {
            return getConstrained("chain/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_lightning_rod/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_shelf/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_shelf/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfSideChain() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_shelf/side_chain"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_shelf/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_lightning_rod/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_lightning_rod/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_lightning_rod/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_lightning_rod/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChainAxis() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chain/axis"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChainWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chain/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chest/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chest/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chest/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueCopperGolemPose() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_golem_statue/copper_golem_pose"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_golem_statue/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_golem_statue/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperLanternHanging() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_lantern/hanging"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperLanternWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_lantern/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_lightning_rod/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodPowered() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_lightning_rod/powered"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_lightning_rod/waterlogged"));
        }

    }

    static class ShadersImpl extends Minecraft1216PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> screenquad() {
            return get("shaders/core/screenquad");
        }

    }

    static class ImagesBlockImpl extends Minecraft1216PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> acaciaShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> bambooShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> birchShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> cherryShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> crimsonShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> darkOakShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> exposedCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> exposedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> exposedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> exposedLightningRod() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> ironChain() {
            return get("textures/block/chain.png");
        }

        @Override
        public @Nullable Resource<Image> jungleShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mangroveShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> oakShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> oxidizedLightningRod() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOakShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spruceShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> warpedShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> weatheredLightningRod() {
            return null;
        }

    }

    static class ImagesEntityImpl extends Minecraft1216PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> chestCopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestCopperExposed() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestCopperExposedLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestCopperExposedRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestCopperLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestCopperOxidized() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestCopperOxidizedLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestCopperOxidizedRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestCopperRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestCopperWeathered() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestCopperWeatheredLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> chestCopperWeatheredRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemCopperGolem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemCopperGolemEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemExposedCopperGolem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemExposedCopperGolemEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemOxidizedCopperGolem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemOxidizedCopperGolemEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemWeatheredCopperGolem() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemWeatheredCopperGolemEyes() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHorseBodyCopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidCopper() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> equipmentHumanoidLeggingsCopper() {
            return null;
        }

    }

    static class ImagesEnvironmentImpl extends Minecraft161PlatformImpl.ImagesEnvironmentImpl implements ImagesEnvironment {

        public ImagesEnvironmentImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> endFlash() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft1217PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> copperAxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperBoots() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperChestplate() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperGolemSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperHelmet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperHoe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperHorseArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperLeggings() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperNugget() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperPickaxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperShovel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> copperSword() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> exposedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> exposedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> ironChain() {
            return get("textures/item/chain.png");
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> weatheredCopperLantern() {
            return null;
        }

    }

    static class ImagesMiscImpl extends Minecraft1215PlatformImpl.ImagesMiscImpl implements ImagesMisc {

        public ImagesMiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class ImagesParticleImpl extends Minecraft1215PlatformImpl.ImagesParticleImpl implements ImagesParticle {

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> copperFireFlame() {
            return null;
        }

    }

    static class ImagesTrimsImpl extends Minecraft1214PlatformImpl.ImagesTrimsImpl implements ImagesTrims {

        public ImagesTrimsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> colorPalettesCopperDarker() {
            return null;
        }

    }

    static class ModelsBlockImpl extends Minecraft1216PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> acaciaShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> bambooShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> birchShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cherryShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBarsCap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBarsCapAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBarsPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBarsPostEnds() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBarsSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBarsSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperGolemStatue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLanternHanging() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperWallTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crimsonShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> darkOakShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperBarsCap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperBarsCapAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperBarsPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperBarsPostEnds() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperBarsSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperBarsSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperGolemStatue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperLanternHanging() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedLightningRod() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironChain() {
            return get("models/block/chain.json");
        }

        @Override
        public @Nullable Resource<Model> jungleShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> jungleShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> mangroveShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperBarsCap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperBarsCapAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperBarsPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperBarsPostEnds() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperBarsSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperBarsSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperGolemStatue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperLanternHanging() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedLightningRod() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> paleOakShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> spruceShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateBarsCap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateBarsCapAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateBarsPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateBarsPostEnds() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateBarsSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateBarsSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateLightningRod() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateShelfBody() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedShelf() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedShelfCenter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedShelfInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedShelfLeft() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedShelfRight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedShelfUnconnected() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> warpedShelfUnpowered() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperBarsCap() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperBarsCapAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperBarsPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperBarsPostEnds() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperBarsSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperBarsSideAlt() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperGolemStatue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperLanternHanging() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredLightningRod() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft1217PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> copperAxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBoots() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBootsAmethystTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBootsCopperTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBootsDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBootsEmeraldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBootsGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBootsIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBootsLapisTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBootsNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBootsQuartzTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBootsRedstoneTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChestplate() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChestplateAmethystTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChestplateCopperTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChestplateDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChestplateEmeraldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChestplateGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChestplateIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChestplateLapisTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChestplateNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChestplateQuartzTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChestplateRedstoneTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperGolemSpawnEgg() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHelmet() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHelmetAmethystTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHelmetCopperTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHelmetDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHelmetEmeraldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHelmetGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHelmetIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHelmetLapisTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHelmetNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHelmetQuartzTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHelmetRedstoneTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHoe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperHorseArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLeggings() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLeggingsAmethystTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLeggingsCopperTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLeggingsDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLeggingsEmeraldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLeggingsGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLeggingsIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLeggingsLapisTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLeggingsNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLeggingsQuartzTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLeggingsRedstoneTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperNugget() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperPickaxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperShovel() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperSword() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> copperTorch() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> exposedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironChain() {
            return get("models/item/chain.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopperLantern() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateCopperGolemStatue() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperBars() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperChain() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> weatheredCopperLantern() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft1216PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag bars() {
            return Feature.Tag.of("minecraft", "bars");
        }

        @Override
        public @NotNull Feature.Tag chains() {
            return Feature.Tag.of("minecraft", "chains");
        }

        @Override
        public @NotNull Feature.Tag copper() {
            return Feature.Tag.of("minecraft", "copper");
        }

        @Override
        public @NotNull Feature.Tag copperChests() {
            return Feature.Tag.of("minecraft", "copper_chests");
        }

        @Override
        public @NotNull Feature.Tag copperGolemStatues() {
            return Feature.Tag.of("minecraft", "copper_golem_statues");
        }

        @Override
        public @NotNull Feature.Tag incorrectForCopperTool() {
            return Feature.Tag.of("minecraft", "incorrect_for_copper_tool");
        }

        @Override
        public @NotNull Feature.Tag lanterns() {
            return Feature.Tag.of("minecraft", "lanterns");
        }

        @Override
        public @NotNull Feature.Tag lightningRods() {
            return Feature.Tag.of("minecraft", "lightning_rods");
        }

        @Override
        public @NotNull Feature.Tag woodenShelves() {
            return Feature.Tag.of("minecraft", "wooden_shelves");
        }

    }

    static class ItemTagsImpl extends Minecraft1216PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag bars() {
            return Feature.Tag.of("minecraft", "bars");
        }

        @Override
        public @NotNull Feature.Tag chains() {
            return Feature.Tag.of("minecraft", "chains");
        }

        @Override
        public @NotNull Feature.Tag copper() {
            return Feature.Tag.of("minecraft", "copper");
        }

        @Override
        public @NotNull Feature.Tag copperChests() {
            return Feature.Tag.of("minecraft", "copper_chests");
        }

        @Override
        public @NotNull Feature.Tag copperGolemStatues() {
            return Feature.Tag.of("minecraft", "copper_golem_statues");
        }

        @Override
        public @NotNull Feature.Tag copperToolMaterials() {
            return Feature.Tag.of("minecraft", "copper_tool_materials");
        }

        @Override
        public @NotNull Feature.Tag lanterns() {
            return Feature.Tag.of("minecraft", "lanterns");
        }

        @Override
        public @NotNull Feature.Tag lightningRods() {
            return Feature.Tag.of("minecraft", "lightning_rods");
        }

        @Override
        public @NotNull Feature.Tag repairsCopperArmor() {
            return Feature.Tag.of("minecraft", "repairs_copper_armor");
        }

        @Override
        public @NotNull Feature.Tag shearableFromCopperGolem() {
            return Feature.Tag.of("minecraft", "shearable_from_copper_golem");
        }

        @Override
        public @NotNull Feature.Tag woodenShelves() {
            return Feature.Tag.of("minecraft", "wooden_shelves");
        }

    }

    static class EntityTagsImpl extends Minecraft1216PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag acceptsIronGolemGift() {
            return Feature.Tag.of("minecraft", "accepts_iron_golem_gift");
        }

        @Override
        public @NotNull Feature.Tag candidateForIronGolemGift() {
            return Feature.Tag.of("minecraft", "candidate_for_iron_golem_gift");
        }

        @Override
        public @NotNull Feature.Tag cannotBePushedOntoBoats() {
            return Feature.Tag.of("minecraft", "cannot_be_pushed_onto_boats");
        }

    }

    static class ModelTransformsImpl extends Minecraft190PlatformImpl.ModelTransformsImpl implements ModelTransforms {

        public ModelTransformsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Key<Key.ModelTransform> onShelf() {
            return null;
        }

    }

}
