package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1212Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1214Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1214PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1214Platform {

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
    private @Nullable Minecraft1212Platform.Commands commands;
    private @Nullable Minecraft1212Platform.Data data;
    private @Nullable Minecraft1212Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Minecraft1212Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable Tags tags;
    private @Nullable Minecraft1180Platform.Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1214PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.21.4";
    }

    @Override
    public int dataVersion() {
        return 4189;
    }

    @Override
    public int assetVersion() {
        return 46;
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
    public @NotNull Minecraft1212Platform.Commands commands() {
        if (this.commands == null) {
            this.commands = new Minecraft1212PlatformImpl.CommandsImpl(this.nexo);
        }
        return this.commands;
    }

    @Override
    public @NotNull Minecraft1212Platform.Data data() {
        if (this.data == null) {
            this.data = new Minecraft1212PlatformImpl.DataImpl(this.nexo);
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
    public @NotNull Minecraft1212Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft1212PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Minecraft1180Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft1180PlatformImpl.KeysImpl(this.nexo);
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
        result.put(Feature.Type.ENTITY, buildMap(128, Minecraft1212PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1609, Minecraft1212PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(109, Minecraft1205PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1178, Minecraft1205PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(232, Minecraft1212PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(34, Minecraft1210PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(83, Minecraft1205PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1812, Minecraft1212PlatformImpl::applyDataMap));
        return Map.copyOf(result);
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
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable Minecraft1212Platform.ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft1200Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft1205Platform.ImagesMap map;
        private @Nullable Minecraft1205Platform.ImagesMisc misc;
        private @Nullable Minecraft1210Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1210Platform.ImagesPainting painting;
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
        public @NotNull Minecraft161Platform.ImagesColormap colormap() {
            if (this.colormap == null) {
                this.colormap = new Minecraft161PlatformImpl.ImagesColormapImpl(this.nexo);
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
        public @NotNull Minecraft1212Platform.ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1212PlatformImpl.ImagesEntityImpl(this.nexo);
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
        public @NotNull Minecraft1205Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft1205PlatformImpl.ImagesMiscImpl(this.nexo);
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
        private @Nullable Minecraft1212Platform.EntityTags entity;
        private @Nullable Minecraft1160Platform.RecipeTags recipe;
        private @Nullable Minecraft1210Platform.BiomeTags biome;
        private @Nullable Minecraft1210Platform.StructureTags structure;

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
        public @NotNull Minecraft1212Platform.EntityTags entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1212PlatformImpl.EntityTagsImpl();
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
        public @NotNull Minecraft1210Platform.BiomeTags biome() {
            if (this.biome == null) {
                this.biome = new Minecraft1210PlatformImpl.BiomeTagsImpl();
            }
            return this.biome;
        }

        @Override
        public @NotNull Minecraft1210Platform.StructureTags structure() {
            if (this.structure == null) {
                this.structure = new Minecraft1210PlatformImpl.StructureTagsImpl();
            }
            return this.structure;
        }

    }

    static class BlocksImpl extends Minecraft1212PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledResinBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "chiseled_resin_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> closedEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "closed_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> openEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "open_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedClosedEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_closed_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedOpenEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "potted_open_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> resinBlock() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_block"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> resinBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> resinBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> resinBrickWall() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> resinBricks() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> resinClump() {
            return Feature.Identity.unbound(Feature.Type.BLOCK, Location.of("minecraft", "resin_clump"));
        }

    }

    static class ItemsImpl extends Minecraft1212PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledResinBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "chiseled_resin_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> closedEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "closed_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> openEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "open_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinBlock() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_block"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinBrick() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_brick"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinBrickWall() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinBricks() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> resinClump() {
            return Feature.Identity.unbound(Feature.Type.ITEM, Location.of("minecraft", "resin_clump"));
        }

    }

    static class EntitiesImpl extends Minecraft1212PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class SoundsBlockImpl extends Minecraft1212PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> eyeblossomClose() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.eyeblossom.close"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> eyeblossomCloseLong() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.eyeblossom.close_long"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> eyeblossomIdle() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.eyeblossom.idle"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> eyeblossomOpen() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.eyeblossom.open"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> eyeblossomOpenLong() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.eyeblossom.open_long"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> resinBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> resinFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> resinPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> resinStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin.step"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> resinBricksBreak() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin_bricks.break"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> resinBricksFall() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin_bricks.fall"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> resinBricksHit() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin_bricks.hit"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> resinBricksPlace() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin_bricks.place"));
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> resinBricksStep() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block.resin_bricks.step"));
        }

    }

    static class SoundsEntityImpl extends Minecraft1212PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creakingTwitch() {
            return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity.creaking.twitch"));
        }

    }

    static class ParticlesImpl extends Minecraft1212PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> paleOakLeaves() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "pale_oak_leaves"));
        }

    }

    static class LootsBlockImpl extends Minecraft1212PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledResinBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/chiseled_resin_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> closedEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/closed_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> openEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/open_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedClosedEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/potted_closed_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedOpenEyeblossom() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/potted_open_eyeblossom"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> resinBlock() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/resin_block"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> resinBrickSlab() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/resin_brick_slab"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> resinBrickStairs() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/resin_brick_stairs"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> resinBrickWall() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/resin_brick_wall"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> resinBricks() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/resin_bricks"));
        }

        @Override
        public @NotNull Feature.Identity<LootBase> resinClump() {
            return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks/resin_clump"));
        }

    }

    static class LootsEntityImpl extends Minecraft1212PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class BiomesImpl extends Minecraft1200PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> paleGarden() {
            return Feature.Identity.unbound(Feature.Type.BIOME, Location.of("minecraft", "pale_garden"));
        }

    }

    static class DecorationsImpl extends Minecraft1212PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerPaleGarden() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "flower_pale_garden"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> paleGardenFlowers() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_garden_flowers"));
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> paleMossPatch() {
            return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_moss_patch"));
        }

    }

    static class PropertiesBlockImpl extends Minecraft1212PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartActive() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creaking_heart/active"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartNatural() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creaking_heart/natural"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickSlabType() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_slab/type"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickSlabWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_slab/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_stairs/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsHalf() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_stairs/half"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsShape() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_stairs/shape"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_stairs/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpDown() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/down"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpUp() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/up"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpWaterlogged() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/waterlogged"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump/west"));
        }

    }

    static class ImagesBlockImpl extends Minecraft1212PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> chiseledResinBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> closedEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> openEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> openEyeblossomEmissive() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> resinBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> resinBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> resinClump() {
            return null;
        }

    }

    static class ImagesGuiImpl extends Minecraft1212PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotAmethystShard() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotAxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotBanner() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotBannerPattern() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotBoots() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotBrewingFuel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotChestplate() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotDiamond() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotDye() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotEmerald() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotHelmet() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotHoe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotHorseArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotIngot() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotLapisLazuli() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotLeggings() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotLlamaArmor() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotPickaxe() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotPotion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotQuartz() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotRedstoneDust() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotSaddle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotShield() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotShovel() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotSmithingTemplateArmorTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotSmithingTemplateNetheriteUpgrade() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlotSword() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft1212PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> elytraBroken() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> resinBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> resinClump() {
            return null;
        }

    }

    static class ImagesParticleImpl extends Minecraft1205PlatformImpl.ImagesParticleImpl implements ImagesParticle {

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> paleOak0() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOak1() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOak10() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOak11() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOak2() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOak3() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOak4() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOak5() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOak6() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOak7() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOak8() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> paleOak9() {
            return null;
        }

    }

    static class ImagesTrimsImpl extends Minecraft1212PlatformImpl.ImagesTrimsImpl implements ImagesTrims {

        public ImagesTrimsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> colorPalettesResin() {
            return null;
        }

    }

    static class ModelsBlockImpl extends Minecraft1212PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> chiseledResinBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> closedEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> crossEmissive() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> endGateway() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> flowerPotCrossEmissive() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> openEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pottedClosedEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> pottedOpenEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinBlock() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinBrickSlab() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinBrickSlabTop() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinBrickStairs() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinBrickStairsInner() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinBrickStairsOuter() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinBrickWallInventory() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinBrickWallPost() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinBrickWallSide() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinBrickWallSideTall() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinBricks() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinClump() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft1212PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> chainmailBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> chainmailChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> chainmailHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> chainmailLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> clock00() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> closedEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> compass16() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> diamondBootsDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> diamondBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> diamondChestplateDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> diamondChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> diamondHelmetDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> diamondHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> diamondLeggingsDiamondTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> diamondLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> elytraBroken() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenBootsGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenChestplateGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenHelmetGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenLeggingsGoldTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> goldenLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironBootsIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironChestplateIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironHelmetIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironLeggingsIronTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> ironLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> leatherBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> leatherChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> leatherHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> leatherLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netheriteBootsNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netheriteBootsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netheriteChestplateNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netheriteChestplateResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netheriteHelmetNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netheriteHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netheriteLeggingsNetheriteTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> netheriteLeggingsResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> openEyeblossom() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> recoveryCompass16() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinBrick() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> resinClump() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateBundleOpenBack() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateBundleOpenFront() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> templateChest() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> turtleHelmetResinTrim() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> wolfArmorDyed() {
            return null;
        }

    }

    static class BlockTagsImpl extends Minecraft1212PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag beeAttractive() {
            return Feature.Tag.of("minecraft", "bee_attractive");
        }

        @Override
        public @NotNull Feature.Tag paleOakLogs() {
            return Feature.Tag.of("minecraft", "pale_oak_logs");
        }

    }

    static class ItemTagsImpl extends Minecraft1212PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag drownedPreferredWeapons() {
            return Feature.Tag.of("minecraft", "drowned_preferred_weapons");
        }

        @Override
        public @NotNull Feature.Tag paleOakLogs() {
            return Feature.Tag.of("minecraft", "pale_oak_logs");
        }

        @Override
        public @NotNull Feature.Tag piglinPreferredWeapons() {
            return Feature.Tag.of("minecraft", "piglin_preferred_weapons");
        }

        @Override
        public @NotNull Feature.Tag pillagerPreferredWeapons() {
            return Feature.Tag.of("minecraft", "pillager_preferred_weapons");
        }

        @Override
        public @NotNull Feature.Tag skeletonPreferredWeapons() {
            return Feature.Tag.of("minecraft", "skeleton_preferred_weapons");
        }

        @Override
        public @NotNull Feature.Tag witherSkeletonDislikedWeapons() {
            return Feature.Tag.of("minecraft", "wither_skeleton_disliked_weapons");
        }

    }

}
