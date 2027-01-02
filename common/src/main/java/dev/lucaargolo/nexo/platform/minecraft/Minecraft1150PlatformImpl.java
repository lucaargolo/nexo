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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1144Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1150PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1150Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Minecraft1140Platform.Biomes biomes;
    private @Nullable Minecraft1140Platform.Decorations decorations;
    private @Nullable Minecraft1140Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Tags tags;
    private @Nullable Minecraft1140Platform.Keys keys;
    private @Nullable Minecraft1144Platform.Colors colors;

    public Minecraft1150PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.15";
    }

    @Override
    public int dataVersion() {
        return 2225;
    }

    @Override
    public int assetVersion() {
        return 5;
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
    public @NotNull Minecraft1120Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft1120PlatformImpl.ItemCategoriesImpl(this.nexo);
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
    public @NotNull Minecraft1140Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1140PlatformImpl.BiomesImpl(this.nexo);
        }
        return this.biomes;
    }

    @Override
    public @NotNull Minecraft1140Platform.Decorations decorations() {
        if (this.decorations == null) {
            this.decorations = new Minecraft1140PlatformImpl.DecorationsImpl(this.nexo);
        }
        return this.decorations;
    }

    @Override
    public @NotNull Minecraft1140Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1140PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.Data data() {
        if (this.data == null) {
            this.data = new Minecraft100PlatformImpl.DataImpl(this.nexo);
        }
        return this.data;
    }

    @Override
    public @NotNull Minecraft1140Platform.Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new Minecraft1140PlatformImpl.AttributesImpl(this.nexo);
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
    public @NotNull Minecraft180Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft180PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Minecraft110Platform.Fonts fonts() {
        if (this.fonts == null) {
            this.fonts = new Minecraft110PlatformImpl.FontsImpl(this.nexo);
        }
        return this.fonts;
    }

    @Override
    public @NotNull Languages languages() {
        if (this.languages == null) {
            this.languages = new LanguagesImpl(this.nexo);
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
    public @NotNull Minecraft1140Platform.Keys keys() {
        if (this.keys == null) {
            this.keys = new Minecraft1140PlatformImpl.KeysImpl(this.nexo);
        }
        return this.keys;
    }

    @Override
    public @NotNull Minecraft1144Platform.Colors colors() {
        if (this.colors == null) {
            this.colors = new Minecraft1144PlatformImpl.ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(680, Minecraft1150PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(884, Minecraft1150PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(103, Minecraft1150PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(810, Minecraft1150PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(62, Minecraft1150PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(756, Minecraft1150PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(75, Minecraft1140PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(123, Minecraft1140PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(15, Minecraft1140PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(72, Minecraft1150PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(929, Minecraft1150PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyBlocksMap(map);
        putSame(map, "bee_nest", "beehive", "honey_block", "honeycomb_block");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyItemsMap(map);
        putSame(map, "bee_nest", "bee_spawn_egg", "beehive", "honey_block", "honey_bottle", "honeycomb", "honeycomb_block");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyEntitiesMap(map);
        putSame(map, "bee");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applySoundsMap(map);
        removeAll(map, "entity.parrot.imitate.enderman", "entity.parrot.imitate.panda", "entity.parrot.imitate.polar_bear", "entity.parrot.imitate.wolf", "entity.parrot.imitate.zombie_pigman");
        putSame(map,
                "block.beehive.drip", "block.beehive.enter", "block.beehive.exit", "block.beehive.shear", "block.beehive.work", "block.honey_block.break", "block.honey_block.fall", "block.honey_block.hit",
                "block.honey_block.place", "block.honey_block.slide", "block.honey_block.step", "entity.bee.death", "entity.bee.hurt", "entity.bee.loop", "entity.bee.loop_aggressive", "entity.bee.pollinate",
                "entity.bee.sting", "entity.iron_golem.damage", "entity.iron_golem.repair", "item.honey_bottle.drink"
        );
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyParticlesMap(map);
        putSame(map, "dripping_honey", "falling_honey", "falling_nectar", "landing_honey");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyLootsMap(map);
        putSame(map, "blocks/bee_nest", "blocks/beehive", "blocks/honey_block", "blocks/honeycomb_block", "entities/bee");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyCommandsMap(map);
        putSame(map, "spectate");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1140PlatformImpl.applyDataMap(map);
        putSame(map, "bee_nest/facing", "bee_nest/honey_level", "beehive/facing", "beehive/honey_level", "bell/powered");
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> blockTags = new HashMap<>();
        blockTags.put("carpets", "wool_carpets");
        result.put(Feature.Type.BLOCK, Map.copyOf(blockTags));
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("carpets", "wool_carpets");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1130Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft1140Platform.SoundsEvent event;
        private @Nullable SoundsItem item;
        private @Nullable Minecraft1130Platform.SoundsMusic music;
        private @Nullable Minecraft172Platform.SoundsMusicDisc musicDisc;
        private @Nullable Minecraft1140Platform.SoundsUi ui;
        private @Nullable Minecraft190Platform.SoundsWeather weather;

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1130Platform.SoundsAmbient ambient() {
            if (this.ambient == null) {
                this.ambient = new Minecraft1130PlatformImpl.SoundsAmbientImpl(this.nexo);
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
        public @NotNull Minecraft1140Platform.SoundsEvent event() {
            if (this.event == null) {
                this.event = new Minecraft1140PlatformImpl.SoundsEventImpl(this.nexo);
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
        public @NotNull Minecraft1130Platform.SoundsMusic music() {
            if (this.music == null) {
                this.music = new Minecraft1130PlatformImpl.SoundsMusicImpl(this.nexo);
            }
            return this.music;
        }

        @Override
        public @NotNull Minecraft172Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft172PlatformImpl.SoundsMusicDiscImpl(this.nexo);
            }
            return this.musicDisc;
        }

        @Override
        public @NotNull Minecraft1140Platform.SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new Minecraft1140PlatformImpl.SoundsUiImpl(this.nexo);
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

    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft1140Platform.LootsChest chest;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft1140Platform.LootsGameplay gameplay;

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull LootsBlock block() {
            if (this.block == null) {
                this.block = new LootsBlockImpl(this.nexo);
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft1140Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft1140PlatformImpl.LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft1140Platform.LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new Minecraft1140PlatformImpl.LootsGameplayImpl(this.nexo);
            }
            return this.gameplay;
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
        private @Nullable ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft1130Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable ImagesMap map;
        private @Nullable Minecraft180Platform.ImagesMisc misc;
        private @Nullable Minecraft1140Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1130Platform.ImagesModels models;
        private @Nullable Minecraft1140Platform.ImagesPainting painting;
        private @Nullable Minecraft1140Platform.ImagesParticle particle;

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
        public @NotNull Minecraft1130Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft1130PlatformImpl.ImagesFontImpl(this.nexo);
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
        public @NotNull Minecraft180Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft180PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull Minecraft1140Platform.ImagesMobEffect mobEffect() {
            if (this.mobEffect == null) {
                this.mobEffect = new Minecraft1140PlatformImpl.ImagesMobEffectImpl(this.nexo);
            }
            return this.mobEffect;
        }

        @Override
        public @NotNull Minecraft1130Platform.ImagesModels models() {
            if (this.models == null) {
                this.models = new Minecraft1130PlatformImpl.ImagesModelsImpl(this.nexo);
            }
            return this.models;
        }

        @Override
        public @NotNull Minecraft1140Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft1140PlatformImpl.ImagesPaintingImpl(this.nexo);
            }
            return this.painting;
        }

        @Override
        public @NotNull Minecraft1140Platform.ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft1140PlatformImpl.ImagesParticleImpl(this.nexo);
            }
            return this.particle;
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
        private @Nullable Minecraft1140Platform.RecipeTags recipe;
        private @Nullable Minecraft100Platform.BiomeTags biome;
        private @Nullable Minecraft100Platform.StructureTags structure;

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
        public @NotNull Minecraft1140Platform.RecipeTags recipe() {
            if (this.recipe == null) {
                this.recipe = new Minecraft1140PlatformImpl.RecipeTagsImpl();
            }
            return this.recipe;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomeTags biome() {
            if (this.biome == null) {
                this.biome = new Minecraft100PlatformImpl.BiomeTagsImpl();
            }
            return this.biome;
        }

        @Override
        public @NotNull Minecraft100Platform.StructureTags structure() {
            if (this.structure == null) {
                this.structure = new Minecraft100PlatformImpl.StructureTagsImpl();
            }
            return this.structure;
        }

    }

    static class BlocksImpl extends Minecraft1140PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> beeNest() {
            return get("bee_nest");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> beehive() {
            return get("beehive");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> honeyBlock() {
            return get("honey_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> honeycombBlock() {
            return get("honeycomb_block");
        }

    }

    static class ItemsImpl extends Minecraft1140PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beeNest() {
            return get("bee_nest");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beeSpawnEgg() {
            return get("bee_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beehive() {
            return get("beehive");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> honeyBlock() {
            return get("honey_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> honeyBottle() {
            return get("honey_bottle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> honeycomb() {
            return get("honeycomb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> honeycombBlock() {
            return get("honeycomb_block");
        }

    }

    static class EntitiesImpl extends Minecraft1140PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> bee() {
            return get("bee");
        }

    }

    static class SoundsBlockImpl extends Minecraft1140PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beehiveDrip() {
            return get("block.beehive.drip");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beehiveEnter() {
            return get("block.beehive.enter");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beehiveExit() {
            return get("block.beehive.exit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beehiveShear() {
            return get("block.beehive.shear");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beehiveWork() {
            return get("block.beehive.work");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> honeyBlockBreak() {
            return get("block.honey_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> honeyBlockFall() {
            return get("block.honey_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> honeyBlockHit() {
            return get("block.honey_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> honeyBlockPlace() {
            return get("block.honey_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> honeyBlockSlide() {
            return get("block.honey_block.slide");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> honeyBlockStep() {
            return get("block.honey_block.step");
        }

    }

    static class SoundsEntityImpl extends Minecraft1140PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beeDeath() {
            return get("entity.bee.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beeHurt() {
            return get("entity.bee.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beeLoop() {
            return get("entity.bee.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beeLoopAggressive() {
            return get("entity.bee.loop_aggressive");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beePollinate() {
            return get("entity.bee.pollinate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> beeSting() {
            return get("entity.bee.sting");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironGolemDamage() {
            return get("entity.iron_golem.damage");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ironGolemRepair() {
            return get("entity.iron_golem.repair");
        }

    }

    static class SoundsItemImpl extends Minecraft1140PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> honeyBottleDrink() {
            return get("item.honey_bottle.drink");
        }

    }

    static class ParticlesImpl extends Minecraft1140PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> drippingHoney() {
            return get("dripping_honey");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingHoney() {
            return get("falling_honey");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingNectar() {
            return get("falling_nectar");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> landingHoney() {
            return get("landing_honey");
        }

    }

    static class LootsBlockImpl extends Minecraft1140PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> beeNest() {
            return get("blocks/bee_nest");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> beehive() {
            return get("blocks/beehive");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> honeyBlock() {
            return get("blocks/honey_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> honeycombBlock() {
            return get("blocks/honeycomb_block");
        }

    }

    static class LootsEntityImpl extends Minecraft1140PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bee() {
            return get("entities/bee");
        }

    }

    static class CommandsImpl extends Minecraft1140PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> spectate() {
            return get("spectate");
        }

    }

    static class PropertiesBlockImpl extends Minecraft1140PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestFacing() {
            return getConstrained("bee_nest/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestHoneyLevel() {
            return getConstrained("bee_nest/honey_level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveFacing() {
            return getConstrained("beehive/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveHoneyLevel() {
            return getConstrained("beehive/honey_level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bellPowered() {
            return getConstrained("bell/powered");
        }

    }

    static class ImagesBlockImpl extends Minecraft1140PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> beeNestBottom() {
            return get("textures/block/bee_nest_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> beeNestFront() {
            return get("textures/block/bee_nest_front.png");
        }

        @Override
        public @Nullable Resource<Image> beeNestFrontHoney() {
            return get("textures/block/bee_nest_front_honey.png");
        }

        @Override
        public @Nullable Resource<Image> beeNestSide() {
            return get("textures/block/bee_nest_side.png");
        }

        @Override
        public @Nullable Resource<Image> beeNestTop() {
            return get("textures/block/bee_nest_top.png");
        }

        @Override
        public @Nullable Resource<Image> beehiveEnd() {
            return get("textures/block/beehive_end.png");
        }

        @Override
        public @Nullable Resource<Image> beehiveFront() {
            return get("textures/block/beehive_front.png");
        }

        @Override
        public @Nullable Resource<Image> beehiveFrontHoney() {
            return get("textures/block/beehive_front_honey.png");
        }

        @Override
        public @Nullable Resource<Image> beehiveSide() {
            return get("textures/block/beehive_side.png");
        }

        @Override
        public @Nullable Resource<Image> honeyBlockBottom() {
            return get("textures/block/honey_block_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> honeyBlockSide() {
            return get("textures/block/honey_block_side.png");
        }

        @Override
        public @Nullable Resource<Image> honeyBlockTop() {
            return get("textures/block/honey_block_top.png");
        }

        @Override
        public @Nullable Resource<Image> honeycombBlock() {
            return get("textures/block/honeycomb_block.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft1140PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> beeBee() {
            return get("textures/entity/bee/bee.png");
        }

        @Override
        public @Nullable Resource<Image> beeBeeAngry() {
            return get("textures/entity/bee/bee_angry.png");
        }

        @Override
        public @Nullable Resource<Image> beeBeeAngryNectar() {
            return get("textures/entity/bee/bee_angry_nectar.png");
        }

        @Override
        public @Nullable Resource<Image> beeBeeNectar() {
            return get("textures/entity/bee/bee_nectar.png");
        }

        @Override
        public @Nullable Resource<Image> beeBeeStinger() {
            return get("textures/entity/bee/bee_stinger.png");
        }

        @Override
        public @Nullable Resource<Image> chestChristmasLeft() {
            return get("textures/entity/chest/christmas_left.png");
        }

        @Override
        public @Nullable Resource<Image> chestChristmasRight() {
            return get("textures/entity/chest/christmas_right.png");
        }

        @Override
        public @Nullable Resource<Image> chestNormalLeft() {
            return get("textures/entity/chest/normal_left.png");
        }

        @Override
        public @Nullable Resource<Image> chestNormalRight() {
            return get("textures/entity/chest/normal_right.png");
        }

        @Override
        public @Nullable Resource<Image> chestTrappedLeft() {
            return get("textures/entity/chest/trapped_left.png");
        }

        @Override
        public @Nullable Resource<Image> chestTrappedRight() {
            return get("textures/entity/chest/trapped_right.png");
        }

        @Override
        public @Nullable Resource<Image> ironGolemIronGolem() {
            return get("textures/entity/iron_golem/iron_golem.png");
        }

        @Override
        public @Nullable Resource<Image> ironGolemIronGolemCrackinessHigh() {
            return get("textures/entity/iron_golem/iron_golem_crackiness_high.png");
        }

        @Override
        public @Nullable Resource<Image> ironGolemIronGolemCrackinessLow() {
            return get("textures/entity/iron_golem/iron_golem_crackiness_low.png");
        }

        @Override
        public @Nullable Resource<Image> ironGolemIronGolemCrackinessMedium() {
            return get("textures/entity/iron_golem/iron_golem_crackiness_medium.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft1140PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class ImagesItemImpl extends Minecraft1140PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> honeyBottle() {
            return get("textures/item/honey_bottle.png");
        }

        @Override
        public @Nullable Resource<Image> honeycomb() {
            return get("textures/item/honeycomb.png");
        }

    }

    static class ImagesMapImpl extends Minecraft161PlatformImpl.ImagesMapImpl implements ImagesMap {

        public ImagesMapImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> mapBackgroundCheckerboard() {
            return get("textures/map/map_background_checkerboard.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1140PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> beeNest() {
            return get("models/block/bee_nest.json");
        }

        @Override
        public @Nullable Resource<Model> beeNestHoney() {
            return get("models/block/bee_nest_honey.json");
        }

        @Override
        public @Nullable Resource<Model> beehive() {
            return get("models/block/beehive.json");
        }

        @Override
        public @Nullable Resource<Model> beehiveHoney() {
            return get("models/block/beehive_honey.json");
        }

        @Override
        public @Nullable Resource<Model> honeyBlock() {
            return get("models/block/honey_block.json");
        }

        @Override
        public @Nullable Resource<Model> honeycombBlock() {
            return get("models/block/honeycomb_block.json");
        }

    }

    static class ModelsItemImpl extends Minecraft1140PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> beeNest() {
            return get("models/item/bee_nest.json");
        }

        @Override
        public @Nullable Resource<Model> beeSpawnEgg() {
            return get("models/item/bee_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> beehive() {
            return get("models/item/beehive.json");
        }

        @Override
        public @Nullable Resource<Model> honeyBlock() {
            return get("models/item/honey_block.json");
        }

        @Override
        public @Nullable Resource<Model> honeyBottle() {
            return get("models/item/honey_bottle.json");
        }

        @Override
        public @Nullable Resource<Model> honeycomb() {
            return get("models/item/honeycomb.json");
        }

        @Override
        public @Nullable Resource<Model> honeycombBlock() {
            return get("models/item/honeycomb_block.json");
        }

    }

    static class LanguagesImpl extends Minecraft1140PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> lmo() {
            return get("lang/lmo.json");
        }

        @Override
        public @Nullable Resource<Language> lzh() {
            return get("lang/lzh.json");
        }

        @Override
        public @Nullable Resource<Language> rpr() {
            return get("lang/rpr.json");
        }

        @Override
        public @Nullable Resource<Language> zhHk() {
            return get("lang/zh_hk.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1140PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag beeGrowables() {
            return Feature.Tag.of("minecraft", "bee_growables");
        }

        @Override
        public @NotNull Feature.Tag beehives() {
            return Feature.Tag.of("minecraft", "beehives");
        }

        @Override
        public @NotNull Feature.Tag crops() {
            return Feature.Tag.of("minecraft", "crops");
        }

        @Override
        public @NotNull Feature.Tag flowers() {
            return Feature.Tag.of("minecraft", "flowers");
        }

        @Override
        public @NotNull Feature.Tag portals() {
            return Feature.Tag.of("minecraft", "portals");
        }

        @Override
        public @NotNull Feature.Tag shulkerBoxes() {
            return Feature.Tag.of("minecraft", "shulker_boxes");
        }

        @Override
        public @NotNull Feature.Tag tallFlowers() {
            return Feature.Tag.of("minecraft", "tall_flowers");
        }

    }

    static class ItemTagsImpl extends Minecraft1140PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag flowers() {
            return Feature.Tag.of("minecraft", "flowers");
        }

        @Override
        public @NotNull Feature.Tag lecternBooks() {
            return Feature.Tag.of("minecraft", "lectern_books");
        }

        @Override
        public @NotNull Feature.Tag tallFlowers() {
            return Feature.Tag.of("minecraft", "tall_flowers");
        }

    }

    static class EntityTagsImpl extends Minecraft1140PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag arrows() {
            return Feature.Tag.of("minecraft", "arrows");
        }

        @Override
        public @NotNull Feature.Tag beehiveInhabitors() {
            return Feature.Tag.of("minecraft", "beehive_inhabitors");
        }

    }

}
