package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1190Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1193Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1194Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1200Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1202Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1202PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1202Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Minecraft1200Platform.Blocks blocks;
    private @Nullable Minecraft1200Platform.Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1193Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1194Platform.Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Minecraft1200Platform.Particles particles;
    private @Nullable Minecraft1200Platform.Loots loots;
    private @Nullable Minecraft1200Platform.Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1200Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Minecraft1200Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Minecraft1200Platform.Models models;
    private @Nullable Minecraft1180Platform.Fonts fonts;
    private @Nullable Minecraft1193Platform.Languages languages;
    private @Nullable Tags tags;
    private @Nullable Minecraft1180Platform.Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1202PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.20.2";
    }

    @Override
    public int dataVersion() {
        return 3578;
    }

    @Override
    public int assetVersion() {
        return 18;
    }

    @Override
    public @NotNull Minecraft1200Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1200PlatformImpl.BlocksImpl(this.nexo);
        }
        return this.blocks;
    }

    @Override
    public @NotNull Minecraft1200Platform.Items items() {
        if (this.items == null) {
            this.items = new Minecraft1200PlatformImpl.ItemsImpl(this.nexo);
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
    public @NotNull Minecraft1194Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1194PlatformImpl.EntitiesImpl(this.nexo);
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
    public @NotNull Minecraft1200Platform.Particles particles() {
        if (this.particles == null) {
            this.particles = new Minecraft1200PlatformImpl.ParticlesImpl(this.nexo);
        }
        return this.particles;
    }

    @Override
    public @NotNull Minecraft1200Platform.Loots loots() {
        if (this.loots == null) {
            this.loots = new Minecraft1200PlatformImpl.LootsImpl(this.nexo);
        }
        return this.loots;
    }

    @Override
    public @NotNull Minecraft1200Platform.Biomes biomes() {
        if (this.biomes == null) {
            this.biomes = new Minecraft1200PlatformImpl.BiomesImpl(this.nexo);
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
    public @NotNull Minecraft1200Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1200PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1200Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft1200PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Minecraft1200Platform.Models models() {
        if (this.models == null) {
            this.models = new Minecraft1200PlatformImpl.ModelsImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(1003, Minecraft1200PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1255, Minecraft1200PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(14, Minecraft1193PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(124, Minecraft1194PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1485, Minecraft1202PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(94, Minecraft1200PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(1091, Minecraft1200PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(64, Minecraft1200PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(232, Minecraft1202PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(33, Minecraft1200PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(81, Minecraft1202PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1589, Minecraft1202PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.sponge.absorb", "block.sponge.break", "block.sponge.fall", "block.sponge.hit", "block.sponge.place", "block.sponge.step", "block.wet_sponge.break", "block.wet_sponge.fall",
                "block.wet_sponge.hit", "block.wet_sponge.place", "block.wet_sponge.step"
        );
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1194PlatformImpl.applyDecorationsMap(map);
        putSame(map, "ore_diamond_medium");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyCommandsMap(map);
        putSame(map, "random");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1200PlatformImpl.applyDataMap(map);
        putSame(map,
                "barrier/waterlogged", "creeper_head/powered", "creeper_wall_head/powered", "dragon_head/powered", "dragon_wall_head/powered", "piglin_head/powered", "piglin_wall_head/powered", "player_head/powered",
                "player_wall_head/powered", "skeleton_skull/powered", "skeleton_wall_skull/powered", "wither_skeleton_skull/powered", "wither_skeleton_wall_skull/powered", "zombie_head/powered", "zombie_wall_head/powered"
        );
        map.put("generic.max_absorption", "generic/max_absorption");
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("axolotl_tempt_items", "axolotl_food");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable Minecraft1194Platform.SoundsEntity entity;
        private @Nullable Minecraft1140Platform.SoundsEvent event;
        private @Nullable Minecraft1200Platform.SoundsItem item;
        private @Nullable Minecraft1200Platform.SoundsMusic music;
        private @Nullable Minecraft1200Platform.SoundsMusicDisc musicDisc;
        private @Nullable Minecraft1160Platform.SoundsParticle particle;
        private @Nullable Minecraft1140Platform.SoundsUi ui;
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
        public @NotNull Minecraft1194Platform.SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1194PlatformImpl.SoundsEntityImpl(this.nexo);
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
        public @NotNull Minecraft1200Platform.SoundsItem item() {
            if (this.item == null) {
                this.item = new Minecraft1200PlatformImpl.SoundsItemImpl(this.nexo);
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
        public @NotNull Minecraft1200Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft1200PlatformImpl.SoundsMusicDiscImpl(this.nexo);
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

        @Override
        public @NotNull Feature.Identity<SoundBase> intentionallyEmpty() {
            return get("intentionally_empty");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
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
        private @Nullable Minecraft1200Platform.ImagesBlock block;
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable Minecraft1200Platform.ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft1200Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable Minecraft1200Platform.ImagesItem item;
        private @Nullable Minecraft1150Platform.ImagesMap map;
        private @Nullable Minecraft1194Platform.ImagesMisc misc;
        private @Nullable Minecraft1190Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1170Platform.ImagesModels models;
        private @Nullable Minecraft1190Platform.ImagesPainting painting;
        private @Nullable Minecraft1200Platform.ImagesParticle particle;
        private @Nullable Minecraft1200Platform.ImagesTrims trims;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1200Platform.ImagesBlock block() {
            if (this.block == null) {
                this.block = new Minecraft1200PlatformImpl.ImagesBlockImpl(this.nexo);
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
        public @NotNull Minecraft1200Platform.ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1200PlatformImpl.ImagesEntityImpl(this.nexo);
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
        public @NotNull Minecraft1200Platform.ImagesItem item() {
            if (this.item == null) {
                this.item = new Minecraft1200PlatformImpl.ImagesItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull Minecraft1150Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft1150PlatformImpl.ImagesMapImpl(this.nexo);
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft1194Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft1194PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull Minecraft1190Platform.ImagesMobEffect mobEffect() {
            if (this.mobEffect == null) {
                this.mobEffect = new Minecraft1190PlatformImpl.ImagesMobEffectImpl(this.nexo);
            }
            return this.mobEffect;
        }

        @Override
        public @NotNull Minecraft1170Platform.ImagesModels models() {
            if (this.models == null) {
                this.models = new Minecraft1170PlatformImpl.ImagesModelsImpl(this.nexo);
            }
            return this.models;
        }

        @Override
        public @NotNull Minecraft1190Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft1190PlatformImpl.ImagesPaintingImpl(this.nexo);
            }
            return this.painting;
        }

        @Override
        public @NotNull Minecraft1200Platform.ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft1200PlatformImpl.ImagesParticleImpl(this.nexo);
            }
            return this.particle;
        }

        @Override
        public @NotNull Minecraft1200Platform.ImagesTrims trims() {
            if (this.trims == null) {
                this.trims = new Minecraft1200PlatformImpl.ImagesTrimsImpl(this.nexo);
            }
            return this.trims;
        }

    }

    static class TagsImpl implements Tags {

        private @Nullable BlockTags block;
        private @Nullable Minecraft1200Platform.ItemTags item;
        private @Nullable Minecraft1130Platform.FluidTags fluid;
        private @Nullable EntityTags entity;
        private @Nullable Minecraft1160Platform.RecipeTags recipe;
        private @Nullable Minecraft1200Platform.BiomeTags biome;
        private @Nullable Minecraft1190Platform.StructureTags structure;

        @Override
        public @NotNull BlockTags block() {
            if (this.block == null) {
                this.block = new BlockTagsImpl();
            }
            return this.block;
        }

        @Override
        public @NotNull Minecraft1200Platform.ItemTags item() {
            if (this.item == null) {
                this.item = new Minecraft1200PlatformImpl.ItemTagsImpl();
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
        public @NotNull Minecraft1200Platform.BiomeTags biome() {
            if (this.biome == null) {
                this.biome = new Minecraft1200PlatformImpl.BiomeTagsImpl();
            }
            return this.biome;
        }

        @Override
        public @NotNull Minecraft1190Platform.StructureTags structure() {
            if (this.structure == null) {
                this.structure = new Minecraft1190PlatformImpl.StructureTagsImpl();
            }
            return this.structure;
        }

    }

    static class SoundsBlockImpl extends Minecraft1200PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spongeAbsorb() {
            return get("block.sponge.absorb");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spongeBreak() {
            return get("block.sponge.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spongeFall() {
            return get("block.sponge.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spongeHit() {
            return get("block.sponge.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spongePlace() {
            return get("block.sponge.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spongeStep() {
            return get("block.sponge.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wetSpongeBreak() {
            return get("block.wet_sponge.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wetSpongeFall() {
            return get("block.wet_sponge.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wetSpongeHit() {
            return get("block.wet_sponge.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wetSpongePlace() {
            return get("block.wet_sponge.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wetSpongeStep() {
            return get("block.wet_sponge.step");
        }

    }

    static class DecorationsImpl extends Minecraft1194PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreDiamondMedium() {
            return get("ore_diamond_medium");
        }

    }

    static class CommandsImpl extends Minecraft1200PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> random() {
            return get("random");
        }

    }

    static class AttributesImpl extends Minecraft1140PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericMaxAbsorption() {
            return getDouble("generic/max_absorption");
        }

    }

    static class PropertiesBlockImpl extends Minecraft1200PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> barrierWaterlogged() {
            return getConstrained("barrier/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creeperHeadPowered() {
            return getConstrained("creeper_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> creeperWallHeadPowered() {
            return getConstrained("creeper_wall_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dragonHeadPowered() {
            return getConstrained("dragon_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dragonWallHeadPowered() {
            return getConstrained("dragon_wall_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> piglinHeadPowered() {
            return getConstrained("piglin_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> piglinWallHeadPowered() {
            return getConstrained("piglin_wall_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> playerHeadPowered() {
            return getConstrained("player_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> playerWallHeadPowered() {
            return getConstrained("player_wall_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonSkullPowered() {
            return getConstrained("skeleton_skull/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonWallSkullPowered() {
            return getConstrained("skeleton_wall_skull/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonSkullPowered() {
            return getConstrained("wither_skeleton_skull/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonWallSkullPowered() {
            return getConstrained("wither_skeleton_wall_skull/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadPowered() {
            return getConstrained("zombie_head/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadPowered() {
            return getConstrained("zombie_wall_head/powered");
        }

    }

    static class ImagesGuiImpl extends Minecraft1200PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> realmsAdventure() {
            return get("textures/gui/realms/adventure.png");
        }

        @Override
        public @Nullable Resource<Image> realmsEmptyFrame() {
            return get("textures/gui/realms/empty_frame.png");
        }

        @Override
        public @Nullable Resource<Image> realmsExperience() {
            return get("textures/gui/realms/experience.png");
        }

        @Override
        public @Nullable Resource<Image> realmsInspiration() {
            return get("textures/gui/realms/inspiration.png");
        }

        @Override
        public @Nullable Resource<Image> realmsNewWorld() {
            return get("textures/gui/realms/new_world.png");
        }

        @Override
        public @Nullable Resource<Image> realmsNoRealms() {
            return get("textures/gui/realms/no_realms.png");
        }

        @Override
        public @Nullable Resource<Image> realmsSurvivalSpawn() {
            return get("textures/gui/realms/survival_spawn.png");
        }

        @Override
        public @Nullable Resource<Image> realmsUpload() {
            return get("textures/gui/realms/upload.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsBoxObtained() {
            return get("textures/gui/sprites/advancements/box_obtained.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsBoxUnobtained() {
            return get("textures/gui/sprites/advancements/box_unobtained.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsChallengeFrameObtained() {
            return get("textures/gui/sprites/advancements/challenge_frame_obtained.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsChallengeFrameUnobtained() {
            return get("textures/gui/sprites/advancements/challenge_frame_unobtained.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsGoalFrameObtained() {
            return get("textures/gui/sprites/advancements/goal_frame_obtained.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsGoalFrameUnobtained() {
            return get("textures/gui/sprites/advancements/goal_frame_unobtained.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabAboveLeft() {
            return get("textures/gui/sprites/advancements/tab_above_left.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabAboveLeftSelected() {
            return get("textures/gui/sprites/advancements/tab_above_left_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabAboveMiddle() {
            return get("textures/gui/sprites/advancements/tab_above_middle.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabAboveMiddleSelected() {
            return get("textures/gui/sprites/advancements/tab_above_middle_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabAboveRight() {
            return get("textures/gui/sprites/advancements/tab_above_right.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabAboveRightSelected() {
            return get("textures/gui/sprites/advancements/tab_above_right_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabBelowLeft() {
            return get("textures/gui/sprites/advancements/tab_below_left.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabBelowLeftSelected() {
            return get("textures/gui/sprites/advancements/tab_below_left_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabBelowMiddle() {
            return get("textures/gui/sprites/advancements/tab_below_middle.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabBelowMiddleSelected() {
            return get("textures/gui/sprites/advancements/tab_below_middle_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabBelowRight() {
            return get("textures/gui/sprites/advancements/tab_below_right.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabBelowRightSelected() {
            return get("textures/gui/sprites/advancements/tab_below_right_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabLeftBottom() {
            return get("textures/gui/sprites/advancements/tab_left_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabLeftBottomSelected() {
            return get("textures/gui/sprites/advancements/tab_left_bottom_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabLeftMiddle() {
            return get("textures/gui/sprites/advancements/tab_left_middle.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabLeftMiddleSelected() {
            return get("textures/gui/sprites/advancements/tab_left_middle_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabLeftTop() {
            return get("textures/gui/sprites/advancements/tab_left_top.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabLeftTopSelected() {
            return get("textures/gui/sprites/advancements/tab_left_top_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabRightBottom() {
            return get("textures/gui/sprites/advancements/tab_right_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabRightBottomSelected() {
            return get("textures/gui/sprites/advancements/tab_right_bottom_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabRightMiddle() {
            return get("textures/gui/sprites/advancements/tab_right_middle.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabRightMiddleSelected() {
            return get("textures/gui/sprites/advancements/tab_right_middle_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabRightTop() {
            return get("textures/gui/sprites/advancements/tab_right_top.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTabRightTopSelected() {
            return get("textures/gui/sprites/advancements/tab_right_top_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTaskFrameObtained() {
            return get("textures/gui/sprites/advancements/task_frame_obtained.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTaskFrameUnobtained() {
            return get("textures/gui/sprites/advancements/task_frame_unobtained.png");
        }

        @Override
        public @Nullable Resource<Image> spritesAdvancementsTitleBox() {
            return get("textures/gui/sprites/advancements/title_box.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBackupChanges() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesBackupChangesHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesBackupRestore() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesBackupRestoreHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarBlueBackground() {
            return get("textures/gui/sprites/boss_bar/blue_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarBlueProgress() {
            return get("textures/gui/sprites/boss_bar/blue_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarGreenBackground() {
            return get("textures/gui/sprites/boss_bar/green_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarGreenProgress() {
            return get("textures/gui/sprites/boss_bar/green_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarNotched10Background() {
            return get("textures/gui/sprites/boss_bar/notched_10_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarNotched10Progress() {
            return get("textures/gui/sprites/boss_bar/notched_10_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarNotched12Background() {
            return get("textures/gui/sprites/boss_bar/notched_12_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarNotched12Progress() {
            return get("textures/gui/sprites/boss_bar/notched_12_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarNotched20Background() {
            return get("textures/gui/sprites/boss_bar/notched_20_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarNotched20Progress() {
            return get("textures/gui/sprites/boss_bar/notched_20_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarNotched6Background() {
            return get("textures/gui/sprites/boss_bar/notched_6_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarNotched6Progress() {
            return get("textures/gui/sprites/boss_bar/notched_6_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarPinkBackground() {
            return get("textures/gui/sprites/boss_bar/pink_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarPinkProgress() {
            return get("textures/gui/sprites/boss_bar/pink_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarPurpleBackground() {
            return get("textures/gui/sprites/boss_bar/purple_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarPurpleProgress() {
            return get("textures/gui/sprites/boss_bar/purple_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarRedBackground() {
            return get("textures/gui/sprites/boss_bar/red_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarRedProgress() {
            return get("textures/gui/sprites/boss_bar/red_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarWhiteBackground() {
            return get("textures/gui/sprites/boss_bar/white_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarWhiteProgress() {
            return get("textures/gui/sprites/boss_bar/white_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarYellowBackground() {
            return get("textures/gui/sprites/boss_bar/yellow_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesBossBarYellowProgress() {
            return get("textures/gui/sprites/boss_bar/yellow_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerAnvilError() {
            return get("textures/gui/sprites/container/anvil/error.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerAnvilTextField() {
            return get("textures/gui/sprites/container/anvil/text_field.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerAnvilTextFieldDisabled() {
            return get("textures/gui/sprites/container/anvil/text_field_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBeaconButton() {
            return get("textures/gui/sprites/container/beacon/button.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBeaconButtonDisabled() {
            return get("textures/gui/sprites/container/beacon/button_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBeaconButtonHighlighted() {
            return get("textures/gui/sprites/container/beacon/button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBeaconButtonSelected() {
            return get("textures/gui/sprites/container/beacon/button_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBeaconCancel() {
            return get("textures/gui/sprites/container/beacon/cancel.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBeaconConfirm() {
            return get("textures/gui/sprites/container/beacon/confirm.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBlastFurnaceBurnProgress() {
            return get("textures/gui/sprites/container/blast_furnace/burn_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBlastFurnaceLitProgress() {
            return get("textures/gui/sprites/container/blast_furnace/lit_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBrewingStandBrewProgress() {
            return get("textures/gui/sprites/container/brewing_stand/brew_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBrewingStandBubbles() {
            return get("textures/gui/sprites/container/brewing_stand/bubbles.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBrewingStandFuelLength() {
            return get("textures/gui/sprites/container/brewing_stand/fuel_length.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBundleBackground() {
            return get("textures/gui/sprites/container/bundle/background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBundleBlockedSlot() {
            return get("textures/gui/sprites/container/bundle/blocked_slot.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerBundleSlot() {
            return get("textures/gui/sprites/container/bundle/slot.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCartographyTableDuplicatedMap() {
            return get("textures/gui/sprites/container/cartography_table/duplicated_map.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCartographyTableError() {
            return get("textures/gui/sprites/container/cartography_table/error.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCartographyTableLocked() {
            return get("textures/gui/sprites/container/cartography_table/locked.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCartographyTableMap() {
            return get("textures/gui/sprites/container/cartography_table/map.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCartographyTableScaledMap() {
            return get("textures/gui/sprites/container/cartography_table/scaled_map.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryScroller() {
            return get("textures/gui/sprites/container/creative_inventory/scroller.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryScrollerDisabled() {
            return get("textures/gui/sprites/container/creative_inventory/scroller_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected1() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_1.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected2() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_2.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected3() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_3.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected4() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_4.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected5() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_5.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected6() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_6.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomSelected7() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_7.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected1() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_1.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected2() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_2.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected3() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_3.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected4() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_4.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected5() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_5.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected6() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_6.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabBottomUnselected7() {
            return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_7.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected1() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_1.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected2() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_2.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected3() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_3.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected4() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_4.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected5() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_5.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected6() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_6.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopSelected7() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_7.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected1() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_1.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected2() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_2.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected3() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_3.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected4() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_4.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected5() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_5.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected6() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_6.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerCreativeInventoryTabTopUnselected7() {
            return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_7.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerEnchantingTableEnchantmentSlot() {
            return get("textures/gui/sprites/container/enchanting_table/enchantment_slot.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerEnchantingTableEnchantmentSlotDisabled() {
            return get("textures/gui/sprites/container/enchanting_table/enchantment_slot_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerEnchantingTableEnchantmentSlotHighlighted() {
            return get("textures/gui/sprites/container/enchanting_table/enchantment_slot_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerEnchantingTableLevel1() {
            return get("textures/gui/sprites/container/enchanting_table/level_1.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerEnchantingTableLevel1Disabled() {
            return get("textures/gui/sprites/container/enchanting_table/level_1_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerEnchantingTableLevel2() {
            return get("textures/gui/sprites/container/enchanting_table/level_2.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerEnchantingTableLevel2Disabled() {
            return get("textures/gui/sprites/container/enchanting_table/level_2_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerEnchantingTableLevel3() {
            return get("textures/gui/sprites/container/enchanting_table/level_3.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerEnchantingTableLevel3Disabled() {
            return get("textures/gui/sprites/container/enchanting_table/level_3_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerFurnaceBurnProgress() {
            return get("textures/gui/sprites/container/furnace/burn_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerFurnaceLitProgress() {
            return get("textures/gui/sprites/container/furnace/lit_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerGrindstoneError() {
            return get("textures/gui/sprites/container/grindstone/error.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerHorseArmorSlot() {
            return get("textures/gui/sprites/container/horse/armor_slot.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerHorseChestSlots() {
            return get("textures/gui/sprites/container/horse/chest_slots.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerHorseLlamaArmorSlot() {
            return get("textures/gui/sprites/container/horse/llama_armor_slot.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerHorseSaddleSlot() {
            return get("textures/gui/sprites/container/horse/saddle_slot.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerInventoryEffectBackgroundLarge() {
            return get("textures/gui/sprites/container/inventory/effect_background_large.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerInventoryEffectBackgroundSmall() {
            return get("textures/gui/sprites/container/inventory/effect_background_small.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerLoomBannerSlot() {
            return get("textures/gui/sprites/container/loom/banner_slot.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerLoomDyeSlot() {
            return get("textures/gui/sprites/container/loom/dye_slot.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerLoomError() {
            return get("textures/gui/sprites/container/loom/error.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerLoomPattern() {
            return get("textures/gui/sprites/container/loom/pattern.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerLoomPatternHighlighted() {
            return get("textures/gui/sprites/container/loom/pattern_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerLoomPatternSelected() {
            return get("textures/gui/sprites/container/loom/pattern_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerLoomPatternSlot() {
            return get("textures/gui/sprites/container/loom/pattern_slot.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerLoomScroller() {
            return get("textures/gui/sprites/container/loom/scroller.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerLoomScrollerDisabled() {
            return get("textures/gui/sprites/container/loom/scroller_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSlot() {
            return get("textures/gui/sprites/container/slot.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSmithingError() {
            return get("textures/gui/sprites/container/smithing/error.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSmokerBurnProgress() {
            return get("textures/gui/sprites/container/smoker/burn_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerSmokerLitProgress() {
            return get("textures/gui/sprites/container/smoker/lit_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerStonecutterRecipe() {
            return get("textures/gui/sprites/container/stonecutter/recipe.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerStonecutterRecipeHighlighted() {
            return get("textures/gui/sprites/container/stonecutter/recipe_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerStonecutterRecipeSelected() {
            return get("textures/gui/sprites/container/stonecutter/recipe_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerStonecutterScroller() {
            return get("textures/gui/sprites/container/stonecutter/scroller.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerStonecutterScrollerDisabled() {
            return get("textures/gui/sprites/container/stonecutter/scroller_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerVillagerDiscountStrikethrough() {
            return get("textures/gui/sprites/container/villager/discount_strikethrough.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerVillagerExperienceBarBackground() {
            return get("textures/gui/sprites/container/villager/experience_bar_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerVillagerExperienceBarCurrent() {
            return get("textures/gui/sprites/container/villager/experience_bar_current.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerVillagerExperienceBarResult() {
            return get("textures/gui/sprites/container/villager/experience_bar_result.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerVillagerOutOfStock() {
            return get("textures/gui/sprites/container/villager/out_of_stock.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerVillagerScroller() {
            return get("textures/gui/sprites/container/villager/scroller.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerVillagerScrollerDisabled() {
            return get("textures/gui/sprites/container/villager/scroller_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerVillagerTradeArrow() {
            return get("textures/gui/sprites/container/villager/trade_arrow.png");
        }

        @Override
        public @Nullable Resource<Image> spritesContainerVillagerTradeArrowOutOfStock() {
            return get("textures/gui/sprites/container/villager/trade_arrow_out_of_stock.png");
        }

        @Override
        public @Nullable Resource<Image> spritesGamemodeSwitcherSelection() {
            return get("textures/gui/sprites/gamemode_switcher/selection.png");
        }

        @Override
        public @Nullable Resource<Image> spritesGamemodeSwitcherSlot() {
            return get("textures/gui/sprites/gamemode_switcher/slot.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudAir() {
            return get("textures/gui/sprites/hud/air.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudAirBursting() {
            return get("textures/gui/sprites/hud/air_bursting.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudArmorEmpty() {
            return get("textures/gui/sprites/hud/armor_empty.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudArmorFull() {
            return get("textures/gui/sprites/hud/armor_full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudArmorHalf() {
            return get("textures/gui/sprites/hud/armor_half.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudCrosshair() {
            return get("textures/gui/sprites/hud/crosshair.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudCrosshairAttackIndicatorBackground() {
            return get("textures/gui/sprites/hud/crosshair_attack_indicator_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudCrosshairAttackIndicatorFull() {
            return get("textures/gui/sprites/hud/crosshair_attack_indicator_full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudCrosshairAttackIndicatorProgress() {
            return get("textures/gui/sprites/hud/crosshair_attack_indicator_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudEffectBackground() {
            return get("textures/gui/sprites/hud/effect_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudEffectBackgroundAmbient() {
            return get("textures/gui/sprites/hud/effect_background_ambient.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudExperienceBarBackground() {
            return get("textures/gui/sprites/hud/experience_bar_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudExperienceBarProgress() {
            return get("textures/gui/sprites/hud/experience_bar_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudFoodEmpty() {
            return get("textures/gui/sprites/hud/food_empty.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudFoodEmptyHunger() {
            return get("textures/gui/sprites/hud/food_empty_hunger.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudFoodFull() {
            return get("textures/gui/sprites/hud/food_full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudFoodFullHunger() {
            return get("textures/gui/sprites/hud/food_full_hunger.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudFoodHalf() {
            return get("textures/gui/sprites/hud/food_half.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudFoodHalfHunger() {
            return get("textures/gui/sprites/hud/food_half_hunger.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartAbsorbingFull() {
            return get("textures/gui/sprites/hud/heart/absorbing_full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartAbsorbingFullBlinking() {
            return get("textures/gui/sprites/hud/heart/absorbing_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartAbsorbingHalf() {
            return get("textures/gui/sprites/hud/heart/absorbing_half.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartAbsorbingHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/absorbing_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartAbsorbingHardcoreFull() {
            return get("textures/gui/sprites/hud/heart/absorbing_hardcore_full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartAbsorbingHardcoreFullBlinking() {
            return get("textures/gui/sprites/hud/heart/absorbing_hardcore_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartAbsorbingHardcoreHalf() {
            return get("textures/gui/sprites/hud/heart/absorbing_hardcore_half.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartAbsorbingHardcoreHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/absorbing_hardcore_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartContainer() {
            return get("textures/gui/sprites/hud/heart/container.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartContainerBlinking() {
            return get("textures/gui/sprites/hud/heart/container_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartContainerHardcore() {
            return get("textures/gui/sprites/hud/heart/container_hardcore.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartContainerHardcoreBlinking() {
            return get("textures/gui/sprites/hud/heart/container_hardcore_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartFrozenFull() {
            return get("textures/gui/sprites/hud/heart/frozen_full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartFrozenFullBlinking() {
            return get("textures/gui/sprites/hud/heart/frozen_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartFrozenHalf() {
            return get("textures/gui/sprites/hud/heart/frozen_half.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartFrozenHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/frozen_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartFrozenHardcoreFull() {
            return get("textures/gui/sprites/hud/heart/frozen_hardcore_full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartFrozenHardcoreFullBlinking() {
            return get("textures/gui/sprites/hud/heart/frozen_hardcore_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartFrozenHardcoreHalf() {
            return get("textures/gui/sprites/hud/heart/frozen_hardcore_half.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartFrozenHardcoreHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/frozen_hardcore_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartFull() {
            return get("textures/gui/sprites/hud/heart/full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartFullBlinking() {
            return get("textures/gui/sprites/hud/heart/full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartHalf() {
            return get("textures/gui/sprites/hud/heart/half.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartHardcoreFull() {
            return get("textures/gui/sprites/hud/heart/hardcore_full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartHardcoreFullBlinking() {
            return get("textures/gui/sprites/hud/heart/hardcore_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartHardcoreHalf() {
            return get("textures/gui/sprites/hud/heart/hardcore_half.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartHardcoreHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/hardcore_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartPoisonedFull() {
            return get("textures/gui/sprites/hud/heart/poisoned_full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartPoisonedFullBlinking() {
            return get("textures/gui/sprites/hud/heart/poisoned_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartPoisonedHalf() {
            return get("textures/gui/sprites/hud/heart/poisoned_half.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartPoisonedHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/poisoned_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartPoisonedHardcoreFull() {
            return get("textures/gui/sprites/hud/heart/poisoned_hardcore_full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartPoisonedHardcoreFullBlinking() {
            return get("textures/gui/sprites/hud/heart/poisoned_hardcore_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartPoisonedHardcoreHalf() {
            return get("textures/gui/sprites/hud/heart/poisoned_hardcore_half.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartPoisonedHardcoreHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/poisoned_hardcore_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartVehicleContainer() {
            return get("textures/gui/sprites/hud/heart/vehicle_container.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartVehicleFull() {
            return get("textures/gui/sprites/hud/heart/vehicle_full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartVehicleHalf() {
            return get("textures/gui/sprites/hud/heart/vehicle_half.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartWitheredFull() {
            return get("textures/gui/sprites/hud/heart/withered_full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartWitheredFullBlinking() {
            return get("textures/gui/sprites/hud/heart/withered_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartWitheredHalf() {
            return get("textures/gui/sprites/hud/heart/withered_half.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartWitheredHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/withered_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartWitheredHardcoreFull() {
            return get("textures/gui/sprites/hud/heart/withered_hardcore_full.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartWitheredHardcoreFullBlinking() {
            return get("textures/gui/sprites/hud/heart/withered_hardcore_full_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartWitheredHardcoreHalf() {
            return get("textures/gui/sprites/hud/heart/withered_hardcore_half.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHeartWitheredHardcoreHalfBlinking() {
            return get("textures/gui/sprites/hud/heart/withered_hardcore_half_blinking.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHotbar() {
            return get("textures/gui/sprites/hud/hotbar.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHotbarAttackIndicatorBackground() {
            return get("textures/gui/sprites/hud/hotbar_attack_indicator_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHotbarAttackIndicatorProgress() {
            return get("textures/gui/sprites/hud/hotbar_attack_indicator_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHotbarOffhandLeft() {
            return get("textures/gui/sprites/hud/hotbar_offhand_left.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHotbarOffhandRight() {
            return get("textures/gui/sprites/hud/hotbar_offhand_right.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudHotbarSelection() {
            return get("textures/gui/sprites/hud/hotbar_selection.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudJumpBarBackground() {
            return get("textures/gui/sprites/hud/jump_bar_background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudJumpBarCooldown() {
            return get("textures/gui/sprites/hud/jump_bar_cooldown.png");
        }

        @Override
        public @Nullable Resource<Image> spritesHudJumpBarProgress() {
            return get("textures/gui/sprites/hud/jump_bar_progress.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconAccessibility() {
            return get("textures/gui/sprites/icon/accessibility.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconChatModified() {
            return get("textures/gui/sprites/icon/chat_modified.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconCheckmark() {
            return get("textures/gui/sprites/icon/checkmark.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconDraftReport() {
            return get("textures/gui/sprites/icon/draft_report.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconInfo() {
            return get("textures/gui/sprites/icon/info.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconInvite() {
            return get("textures/gui/sprites/icon/invite.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconLanguage() {
            return get("textures/gui/sprites/icon/language.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconLink() {
            return get("textures/gui/sprites/icon/link.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconLinkHighlighted() {
            return get("textures/gui/sprites/icon/link_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconNewRealm() {
            return get("textures/gui/sprites/icon/new_realm.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconNews() {
            return get("textures/gui/sprites/icon/news.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconPing1() {
            return get("textures/gui/sprites/icon/ping_1.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconPing2() {
            return get("textures/gui/sprites/icon/ping_2.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconPing3() {
            return get("textures/gui/sprites/icon/ping_3.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconPing4() {
            return get("textures/gui/sprites/icon/ping_4.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconPing5() {
            return get("textures/gui/sprites/icon/ping_5.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconPingUnknown() {
            return get("textures/gui/sprites/icon/ping_unknown.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconSearch() {
            return get("textures/gui/sprites/icon/search.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconTrialAvailable() {
            return get("textures/gui/sprites/icon/trial_available.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconUnseenNotification() {
            return get("textures/gui/sprites/icon/unseen_notification.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconVideoLink() {
            return get("textures/gui/sprites/icon/video_link.png");
        }

        @Override
        public @Nullable Resource<Image> spritesIconVideoLinkHighlighted() {
            return get("textures/gui/sprites/icon/video_link_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesNotification1() {
            return get("textures/gui/sprites/notification/1.png");
        }

        @Override
        public @Nullable Resource<Image> spritesNotification2() {
            return get("textures/gui/sprites/notification/2.png");
        }

        @Override
        public @Nullable Resource<Image> spritesNotification3() {
            return get("textures/gui/sprites/notification/3.png");
        }

        @Override
        public @Nullable Resource<Image> spritesNotification4() {
            return get("textures/gui/sprites/notification/4.png");
        }

        @Override
        public @Nullable Resource<Image> spritesNotification5() {
            return get("textures/gui/sprites/notification/5.png");
        }

        @Override
        public @Nullable Resource<Image> spritesNotificationMore() {
            return get("textures/gui/sprites/notification/more.png");
        }

        @Override
        public @Nullable Resource<Image> spritesPendingInviteAccept() {
            return get("textures/gui/sprites/pending_invite/accept.png");
        }

        @Override
        public @Nullable Resource<Image> spritesPendingInviteAcceptHighlighted() {
            return get("textures/gui/sprites/pending_invite/accept_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesPendingInviteReject() {
            return get("textures/gui/sprites/pending_invite/reject.png");
        }

        @Override
        public @Nullable Resource<Image> spritesPendingInviteRejectHighlighted() {
            return get("textures/gui/sprites/pending_invite/reject_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesPlayerListMakeOperator() {
            return get("textures/gui/sprites/player_list/make_operator.png");
        }

        @Override
        public @Nullable Resource<Image> spritesPlayerListMakeOperatorHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesPlayerListRemoveOperator() {
            return get("textures/gui/sprites/player_list/remove_operator.png");
        }

        @Override
        public @Nullable Resource<Image> spritesPlayerListRemoveOperatorHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesPlayerListRemovePlayer() {
            return get("textures/gui/sprites/player_list/remove_player.png");
        }

        @Override
        public @Nullable Resource<Image> spritesPlayerListRemovePlayerHighlighted() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> spritesPopupBackground() {
            return get("textures/gui/sprites/popup/background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRealmStatusClosed() {
            return get("textures/gui/sprites/realm_status/closed.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRealmStatusExpired() {
            return get("textures/gui/sprites/realm_status/expired.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRealmStatusExpiresSoon() {
            return get("textures/gui/sprites/realm_status/expires_soon.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRealmStatusOpen() {
            return get("textures/gui/sprites/realm_status/open.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookButton() {
            return get("textures/gui/sprites/recipe_book/button.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookButtonHighlighted() {
            return get("textures/gui/sprites/recipe_book/button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookCraftingOverlay() {
            return get("textures/gui/sprites/recipe_book/crafting_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookCraftingOverlayDisabled() {
            return get("textures/gui/sprites/recipe_book/crafting_overlay_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookCraftingOverlayDisabledHighlighted() {
            return get("textures/gui/sprites/recipe_book/crafting_overlay_disabled_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookCraftingOverlayHighlighted() {
            return get("textures/gui/sprites/recipe_book/crafting_overlay_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookFilterDisabled() {
            return get("textures/gui/sprites/recipe_book/filter_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookFilterDisabledHighlighted() {
            return get("textures/gui/sprites/recipe_book/filter_disabled_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookFilterEnabled() {
            return get("textures/gui/sprites/recipe_book/filter_enabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookFilterEnabledHighlighted() {
            return get("textures/gui/sprites/recipe_book/filter_enabled_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookFurnaceFilterDisabled() {
            return get("textures/gui/sprites/recipe_book/furnace_filter_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookFurnaceFilterDisabledHighlighted() {
            return get("textures/gui/sprites/recipe_book/furnace_filter_disabled_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookFurnaceFilterEnabled() {
            return get("textures/gui/sprites/recipe_book/furnace_filter_enabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookFurnaceFilterEnabledHighlighted() {
            return get("textures/gui/sprites/recipe_book/furnace_filter_enabled_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookFurnaceOverlay() {
            return get("textures/gui/sprites/recipe_book/furnace_overlay.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookFurnaceOverlayDisabled() {
            return get("textures/gui/sprites/recipe_book/furnace_overlay_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookFurnaceOverlayDisabledHighlighted() {
            return get("textures/gui/sprites/recipe_book/furnace_overlay_disabled_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookFurnaceOverlayHighlighted() {
            return get("textures/gui/sprites/recipe_book/furnace_overlay_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookOverlayRecipe() {
            return get("textures/gui/sprites/recipe_book/overlay_recipe.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookPageBackward() {
            return get("textures/gui/sprites/recipe_book/page_backward.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookPageBackwardHighlighted() {
            return get("textures/gui/sprites/recipe_book/page_backward_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookPageForward() {
            return get("textures/gui/sprites/recipe_book/page_forward.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookPageForwardHighlighted() {
            return get("textures/gui/sprites/recipe_book/page_forward_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookSlotCraftable() {
            return get("textures/gui/sprites/recipe_book/slot_craftable.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookSlotManyCraftable() {
            return get("textures/gui/sprites/recipe_book/slot_many_craftable.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookSlotManyUncraftable() {
            return get("textures/gui/sprites/recipe_book/slot_many_uncraftable.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookSlotUncraftable() {
            return get("textures/gui/sprites/recipe_book/slot_uncraftable.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookTab() {
            return get("textures/gui/sprites/recipe_book/tab.png");
        }

        @Override
        public @Nullable Resource<Image> spritesRecipeBookTabSelected() {
            return get("textures/gui/sprites/recipe_book/tab_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListIncompatible() {
            return get("textures/gui/sprites/server_list/incompatible.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListJoin() {
            return get("textures/gui/sprites/server_list/join.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListJoinHighlighted() {
            return get("textures/gui/sprites/server_list/join_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListMoveDown() {
            return get("textures/gui/sprites/server_list/move_down.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListMoveDownHighlighted() {
            return get("textures/gui/sprites/server_list/move_down_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListMoveUp() {
            return get("textures/gui/sprites/server_list/move_up.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListMoveUpHighlighted() {
            return get("textures/gui/sprites/server_list/move_up_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListPing1() {
            return get("textures/gui/sprites/server_list/ping_1.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListPing2() {
            return get("textures/gui/sprites/server_list/ping_2.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListPing3() {
            return get("textures/gui/sprites/server_list/ping_3.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListPing4() {
            return get("textures/gui/sprites/server_list/ping_4.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListPing5() {
            return get("textures/gui/sprites/server_list/ping_5.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListPinging1() {
            return get("textures/gui/sprites/server_list/pinging_1.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListPinging2() {
            return get("textures/gui/sprites/server_list/pinging_2.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListPinging3() {
            return get("textures/gui/sprites/server_list/pinging_3.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListPinging4() {
            return get("textures/gui/sprites/server_list/pinging_4.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListPinging5() {
            return get("textures/gui/sprites/server_list/pinging_5.png");
        }

        @Override
        public @Nullable Resource<Image> spritesServerListUnreachable() {
            return get("textures/gui/sprites/server_list/unreachable.png");
        }

        @Override
        public @Nullable Resource<Image> spritesSocialInteractionsBackground() {
            return get("textures/gui/sprites/social_interactions/background.png");
        }

        @Override
        public @Nullable Resource<Image> spritesSocialInteractionsMuteButton() {
            return get("textures/gui/sprites/social_interactions/mute_button.png");
        }

        @Override
        public @Nullable Resource<Image> spritesSocialInteractionsMuteButtonHighlighted() {
            return get("textures/gui/sprites/social_interactions/mute_button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesSocialInteractionsReportButton() {
            return get("textures/gui/sprites/social_interactions/report_button.png");
        }

        @Override
        public @Nullable Resource<Image> spritesSocialInteractionsReportButtonDisabled() {
            return get("textures/gui/sprites/social_interactions/report_button_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesSocialInteractionsReportButtonHighlighted() {
            return get("textures/gui/sprites/social_interactions/report_button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesSocialInteractionsUnmuteButton() {
            return get("textures/gui/sprites/social_interactions/unmute_button.png");
        }

        @Override
        public @Nullable Resource<Image> spritesSocialInteractionsUnmuteButtonHighlighted() {
            return get("textures/gui/sprites/social_interactions/unmute_button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesSpectatorClose() {
            return get("textures/gui/sprites/spectator/close.png");
        }

        @Override
        public @Nullable Resource<Image> spritesSpectatorScrollLeft() {
            return get("textures/gui/sprites/spectator/scroll_left.png");
        }

        @Override
        public @Nullable Resource<Image> spritesSpectatorScrollRight() {
            return get("textures/gui/sprites/spectator/scroll_right.png");
        }

        @Override
        public @Nullable Resource<Image> spritesSpectatorTeleportToPlayer() {
            return get("textures/gui/sprites/spectator/teleport_to_player.png");
        }

        @Override
        public @Nullable Resource<Image> spritesSpectatorTeleportToTeam() {
            return get("textures/gui/sprites/spectator/teleport_to_team.png");
        }

        @Override
        public @Nullable Resource<Image> spritesStatisticsBlockMined() {
            return get("textures/gui/sprites/statistics/block_mined.png");
        }

        @Override
        public @Nullable Resource<Image> spritesStatisticsHeader() {
            return get("textures/gui/sprites/statistics/header.png");
        }

        @Override
        public @Nullable Resource<Image> spritesStatisticsItemBroken() {
            return get("textures/gui/sprites/statistics/item_broken.png");
        }

        @Override
        public @Nullable Resource<Image> spritesStatisticsItemCrafted() {
            return get("textures/gui/sprites/statistics/item_crafted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesStatisticsItemDropped() {
            return get("textures/gui/sprites/statistics/item_dropped.png");
        }

        @Override
        public @Nullable Resource<Image> spritesStatisticsItemPickedUp() {
            return get("textures/gui/sprites/statistics/item_picked_up.png");
        }

        @Override
        public @Nullable Resource<Image> spritesStatisticsItemUsed() {
            return get("textures/gui/sprites/statistics/item_used.png");
        }

        @Override
        public @Nullable Resource<Image> spritesStatisticsSortDown() {
            return get("textures/gui/sprites/statistics/sort_down.png");
        }

        @Override
        public @Nullable Resource<Image> spritesStatisticsSortUp() {
            return get("textures/gui/sprites/statistics/sort_up.png");
        }

        @Override
        public @Nullable Resource<Image> spritesToastAdvancement() {
            return get("textures/gui/sprites/toast/advancement.png");
        }

        @Override
        public @Nullable Resource<Image> spritesToastMouse() {
            return get("textures/gui/sprites/toast/mouse.png");
        }

        @Override
        public @Nullable Resource<Image> spritesToastMovementKeys() {
            return get("textures/gui/sprites/toast/movement_keys.png");
        }

        @Override
        public @Nullable Resource<Image> spritesToastRecipe() {
            return get("textures/gui/sprites/toast/recipe.png");
        }

        @Override
        public @Nullable Resource<Image> spritesToastRecipeBook() {
            return get("textures/gui/sprites/toast/recipe_book.png");
        }

        @Override
        public @Nullable Resource<Image> spritesToastRightClick() {
            return get("textures/gui/sprites/toast/right_click.png");
        }

        @Override
        public @Nullable Resource<Image> spritesToastSocialInteractions() {
            return get("textures/gui/sprites/toast/social_interactions.png");
        }

        @Override
        public @Nullable Resource<Image> spritesToastSystem() {
            return get("textures/gui/sprites/toast/system.png");
        }

        @Override
        public @Nullable Resource<Image> spritesToastTree() {
            return get("textures/gui/sprites/toast/tree.png");
        }

        @Override
        public @Nullable Resource<Image> spritesToastTutorial() {
            return get("textures/gui/sprites/toast/tutorial.png");
        }

        @Override
        public @Nullable Resource<Image> spritesToastWoodenPlanks() {
            return get("textures/gui/sprites/toast/wooden_planks.png");
        }

        @Override
        public @Nullable Resource<Image> spritesTransferableListMoveDown() {
            return get("textures/gui/sprites/transferable_list/move_down.png");
        }

        @Override
        public @Nullable Resource<Image> spritesTransferableListMoveDownHighlighted() {
            return get("textures/gui/sprites/transferable_list/move_down_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesTransferableListMoveUp() {
            return get("textures/gui/sprites/transferable_list/move_up.png");
        }

        @Override
        public @Nullable Resource<Image> spritesTransferableListMoveUpHighlighted() {
            return get("textures/gui/sprites/transferable_list/move_up_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesTransferableListSelect() {
            return get("textures/gui/sprites/transferable_list/select.png");
        }

        @Override
        public @Nullable Resource<Image> spritesTransferableListSelectHighlighted() {
            return get("textures/gui/sprites/transferable_list/select_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesTransferableListUnselect() {
            return get("textures/gui/sprites/transferable_list/unselect.png");
        }

        @Override
        public @Nullable Resource<Image> spritesTransferableListUnselectHighlighted() {
            return get("textures/gui/sprites/transferable_list/unselect_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetButton() {
            return get("textures/gui/sprites/widget/button.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetButtonDisabled() {
            return get("textures/gui/sprites/widget/button_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetButtonHighlighted() {
            return get("textures/gui/sprites/widget/button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetCheckbox() {
            return get("textures/gui/sprites/widget/checkbox.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetCheckboxHighlighted() {
            return get("textures/gui/sprites/widget/checkbox_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetCheckboxSelected() {
            return get("textures/gui/sprites/widget/checkbox_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetCheckboxSelectedHighlighted() {
            return get("textures/gui/sprites/widget/checkbox_selected_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetCrossButton() {
            return get("textures/gui/sprites/widget/cross_button.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetCrossButtonHighlighted() {
            return get("textures/gui/sprites/widget/cross_button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetLockedButton() {
            return get("textures/gui/sprites/widget/locked_button.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetLockedButtonDisabled() {
            return get("textures/gui/sprites/widget/locked_button_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetLockedButtonHighlighted() {
            return get("textures/gui/sprites/widget/locked_button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetPageBackward() {
            return get("textures/gui/sprites/widget/page_backward.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetPageBackwardHighlighted() {
            return get("textures/gui/sprites/widget/page_backward_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetPageForward() {
            return get("textures/gui/sprites/widget/page_forward.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetPageForwardHighlighted() {
            return get("textures/gui/sprites/widget/page_forward_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetScroller() {
            return get("textures/gui/sprites/widget/scroller.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetSlider() {
            return get("textures/gui/sprites/widget/slider.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetSliderHandle() {
            return get("textures/gui/sprites/widget/slider_handle.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetSliderHandleHighlighted() {
            return get("textures/gui/sprites/widget/slider_handle_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetSliderHighlighted() {
            return get("textures/gui/sprites/widget/slider_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetSlotFrame() {
            return get("textures/gui/sprites/widget/slot_frame.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetTab() {
            return get("textures/gui/sprites/widget/tab.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetTabHighlighted() {
            return get("textures/gui/sprites/widget/tab_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetTabSelected() {
            return get("textures/gui/sprites/widget/tab_selected.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetTabSelectedHighlighted() {
            return get("textures/gui/sprites/widget/tab_selected_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetTextField() {
            return get("textures/gui/sprites/widget/text_field.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetTextFieldHighlighted() {
            return get("textures/gui/sprites/widget/text_field_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetUnlockedButton() {
            return get("textures/gui/sprites/widget/unlocked_button.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetUnlockedButtonDisabled() {
            return get("textures/gui/sprites/widget/unlocked_button_disabled.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWidgetUnlockedButtonHighlighted() {
            return get("textures/gui/sprites/widget/unlocked_button_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWorldListError() {
            return get("textures/gui/sprites/world_list/error.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWorldListErrorHighlighted() {
            return get("textures/gui/sprites/world_list/error_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWorldListJoin() {
            return get("textures/gui/sprites/world_list/join.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWorldListJoinHighlighted() {
            return get("textures/gui/sprites/world_list/join_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWorldListMarkedJoin() {
            return get("textures/gui/sprites/world_list/marked_join.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWorldListMarkedJoinHighlighted() {
            return get("textures/gui/sprites/world_list/marked_join_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWorldListWarning() {
            return get("textures/gui/sprites/world_list/warning.png");
        }

        @Override
        public @Nullable Resource<Image> spritesWorldListWarningHighlighted() {
            return get("textures/gui/sprites/world_list/warning_highlighted.png");
        }

        @Override
        public @Nullable Resource<Image> titleRealms() {
            return get("textures/gui/title/realms.png");
        }

    }

    static class BlockTagsImpl extends Minecraft1200PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag camelSandStepSoundBlocks() {
            return Feature.Tag.of("minecraft", "camel_sand_step_sound_blocks");
        }

        @Override
        public @NotNull Feature.Tag concretePowder() {
            return Feature.Tag.of("minecraft", "concrete_powder");
        }

    }

    static class EntityTagsImpl extends Minecraft1194PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag nonControllingRider() {
            return Feature.Tag.of("minecraft", "non_controlling_rider");
        }

    }

}
