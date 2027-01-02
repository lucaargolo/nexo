package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1162Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.font.Font;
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

public final class Minecraft1180PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1180Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Minecraft1170Platform.Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Minecraft1170Platform.Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Minecraft1170Platform.Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1162Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Minecraft1170Platform.Properties properties;
    private @Nullable Minecraft1170Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Tags tags;
    private @Nullable Keys keys;
    private @Nullable Minecraft1170Platform.Colors colors;

    public Minecraft1180PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.18";
    }

    @Override
    public int dataVersion() {
        return 2860;
    }

    @Override
    public int assetVersion() {
        return 8;
    }

    @Override
    public @NotNull Minecraft1170Platform.Blocks blocks() {
        if (this.blocks == null) {
            this.blocks = new Minecraft1170PlatformImpl.BlocksImpl(this.nexo);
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
    public @NotNull Minecraft1170Platform.Entities entities() {
        if (this.entities == null) {
            this.entities = new Minecraft1170PlatformImpl.EntitiesImpl(this.nexo);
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
    public @NotNull Minecraft1170Platform.Loots loots() {
        if (this.loots == null) {
            this.loots = new Minecraft1170PlatformImpl.LootsImpl(this.nexo);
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
    public @NotNull Minecraft1162Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft1162PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft1170Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft1170PlatformImpl.PropertiesImpl(this.nexo);
        }
        return this.properties;
    }

    @Override
    public @NotNull Minecraft1170Platform.Shaders shaders() {
        if (this.shaders == null) {
            this.shaders = new Minecraft1170PlatformImpl.ShadersImpl(this.nexo);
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
    public @NotNull Fonts fonts() {
        if (this.fonts == null) {
            this.fonts = new FontsImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(898, Minecraft1170PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1101, Minecraft1180PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(113, Minecraft1170PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1203, Minecraft1180PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(87, Minecraft1180PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(986, Minecraft1170PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(61, Minecraft1180PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(220, Minecraft1180PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(31, Minecraft1162PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(75, Minecraft1180PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1331, Minecraft1170PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyItemsMap(map);
        putSame(map, "music_disc_otherside");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.growing_plant.crop", "item.bundle.drop_contents", "item.bundle.insert", "item.bundle.remove_one", "music.overworld.dripstone_caves", "music.overworld.frozen_peaks", "music.overworld.grove", "music.overworld.jagged_peaks",
                "music.overworld.lush_caves", "music.overworld.meadow", "music.overworld.snowy_slopes", "music.overworld.stony_peaks", "music_disc.otherside"
        );
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyParticlesMap(map);
        putSame(map, "block_marker");
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyBiomesMap(map);
        removeAll(map,
                "badlands_plateau", "bamboo_jungle_hills", "birch_forest_hills", "dark_forest_hills", "deep_warm_ocean", "desert_hills", "desert_lakes", "giant_spruce_taiga",
                "giant_spruce_taiga_hills", "giant_tree_taiga", "giant_tree_taiga_hills", "gravelly_mountains", "jungle_edge", "jungle_hills", "modified_badlands_plateau", "modified_gravelly_mountains",
                "modified_jungle", "modified_jungle_edge", "modified_wooded_badlands_plateau", "mountain_edge", "mountains", "mushroom_field_shore", "shattered_savanna", "shattered_savanna_plateau",
                "snowy_mountains", "snowy_taiga_hills", "snowy_taiga_mountains", "snowy_tundra", "stone_shore", "swamp_hills", "taiga_hills", "taiga_mountains",
                "tall_birch_forest", "tall_birch_hills", "wooded_badlands_plateau", "wooded_hills", "wooded_mountains"
        );
        putSame(map,
                "frozen_peaks", "grove", "jagged_peaks", "meadow", "old_growth_birch_forest", "old_growth_pine_taiga", "old_growth_spruce_taiga", "snowy_plains",
                "snowy_slopes", "sparse_jungle", "stony_peaks", "stony_shore", "windswept_forest", "windswept_gravelly_hills", "windswept_hills", "windswept_savanna",
                "wooded_badlands"
        );
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyDecorationsMap(map);
        putSame(map,
                "acacia", "acacia_checked", "birch_bees_0002", "birch_bees_002", "birch_checked", "dark_oak_checked", "fancy_oak_bees", "fancy_oak_bees_0002",
                "fancy_oak_bees_002", "fancy_oak_checked", "flower_meadow", "flower_plain", "fossil_lower", "grass_bonemeal", "jungle_bush", "jungle_tree",
                "mega_jungle_tree_checked", "mega_pine_checked", "mega_spruce_checked", "monster_room_deep", "oak", "oak_bees_0002", "oak_bees_002", "oak_checked",
                "ore_andesite_upper", "ore_coal_upper", "ore_copper_large", "ore_diamond_buried", "ore_diamond_large", "ore_diorite_upper", "ore_gold_lower", "ore_granite_upper",
                "ore_iron_small", "ore_iron_upper", "ore_lapis_buried", "ore_redstone", "patch_berry_bush", "patch_cactus", "patch_melon_sparse", "patch_taiga_grass",
                "pile_hay", "pile_ice", "pile_melon", "pile_pumpkin", "pile_snow", "pine", "pine_checked", "pine_on_snow",
                "spring_lava_frozen", "spruce", "spruce_checked", "spruce_on_snow", "super_birch_bees", "super_birch_bees_0002", "trees_grove", "trees_meadow",
                "underwater_magma"
        );
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1170PlatformImpl.applyCommandsMap(map);
        putSame(map, "jfr");
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> blockTags = new HashMap<>();
        blockTags.put("carpets", "wool_carpets");
        blockTags.put("polar_bears_spawnable_on_in_frozen_ocean", "polar_bears_spawnable_on_alternate");
        result.put(Feature.Type.BLOCK, Map.copyOf(blockTags));
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("axolotl_tempt_items", "axolotl_food");
        itemTags.put("carpets", "wool_carpets");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable Minecraft1170Platform.SoundsEntity entity;
        private @Nullable Minecraft1140Platform.SoundsEvent event;
        private @Nullable SoundsItem item;
        private @Nullable SoundsMusic music;
        private @Nullable SoundsMusicDisc musicDisc;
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
        public @NotNull Minecraft1170Platform.SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1170PlatformImpl.SoundsEntityImpl(this.nexo);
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

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1170Platform.ImagesBlock block;
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft174Platform.ImagesEffect effect;
        private @Nullable Minecraft1170Platform.ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable ImagesFont font;
        private @Nullable Minecraft1170Platform.ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft1150Platform.ImagesMap map;
        private @Nullable Minecraft1170Platform.ImagesMisc misc;
        private @Nullable Minecraft1140Platform.ImagesMobEffect mobEffect;
        private @Nullable Minecraft1170Platform.ImagesModels models;
        private @Nullable Minecraft1140Platform.ImagesPainting painting;
        private @Nullable Minecraft1170Platform.ImagesParticle particle;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1170Platform.ImagesBlock block() {
            if (this.block == null) {
                this.block = new Minecraft1170PlatformImpl.ImagesBlockImpl(this.nexo);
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
        public @NotNull Minecraft1170Platform.ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1170PlatformImpl.ImagesEntityImpl(this.nexo);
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
        public @NotNull ImagesFont font() {
            if (this.font == null) {
                this.font = new ImagesFontImpl(this.nexo);
            }
            return this.font;
        }

        @Override
        public @NotNull Minecraft1170Platform.ImagesGui gui() {
            if (this.gui == null) {
                this.gui = new Minecraft1170PlatformImpl.ImagesGuiImpl(this.nexo);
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
        public @NotNull Minecraft1150Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft1150PlatformImpl.ImagesMapImpl(this.nexo);
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft1170Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft1170PlatformImpl.ImagesMiscImpl(this.nexo);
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
        public @NotNull Minecraft1170Platform.ImagesModels models() {
            if (this.models == null) {
                this.models = new Minecraft1170PlatformImpl.ImagesModelsImpl(this.nexo);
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
        public @NotNull Minecraft1170Platform.ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft1170PlatformImpl.ImagesParticleImpl(this.nexo);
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
        private @Nullable Minecraft1170Platform.EntityTags entity;
        private @Nullable Minecraft1160Platform.RecipeTags recipe;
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
        public @NotNull Minecraft1170Platform.EntityTags entity() {
            if (this.entity == null) {
                this.entity = new Minecraft1170PlatformImpl.EntityTagsImpl();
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

    static class KeysImpl implements Keys {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.BlockShapes blockShape;
        private @Nullable Minecraft190Platform.BlockSounds blockSound;
        private @Nullable Minecraft100Platform.BlockColors blockColor;
        private @Nullable Minecraft1120Platform.BlockMobilities blockMobility;
        private @Nullable Minecraft100Platform.ItemRarities itemRarity;
        private @Nullable Minecraft190Platform.FluidSounds fluidSound;
        private @Nullable Minecraft190Platform.SoundChannels soundChannel;
        private @Nullable Minecraft1130Platform.BiomeColors biomeColor;
        private @Nullable Minecraft1160Platform.BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable SpawnCategories spawnCategory;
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
        public @NotNull Minecraft1130Platform.BiomeColors biomeColor() {
            if (this.biomeColor == null) {
                this.biomeColor = new Minecraft1130PlatformImpl.BiomeColorsImpl(this.nexo);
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
        public @NotNull SpawnCategories spawnCategory() {
            if (this.spawnCategory == null) {
                this.spawnCategory = new SpawnCategoriesImpl(this.nexo);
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

    static class ItemsImpl extends Minecraft1170PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscOtherside() {
            return get("music_disc_otherside");
        }

    }

    static class SoundsBlockImpl extends Minecraft1170PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> growingPlantCrop() {
            return get("block.growing_plant.crop");
        }

    }

    static class SoundsItemImpl extends Minecraft1170PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bundleDropContents() {
            return get("item.bundle.drop_contents");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bundleInsert() {
            return get("item.bundle.insert");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bundleRemoveOne() {
            return get("item.bundle.remove_one");
        }

    }

    static class SoundsMusicImpl extends Minecraft1160PlatformImpl.SoundsMusicImpl implements SoundsMusic {

        public SoundsMusicImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldDripstoneCaves() {
            return get("music.overworld.dripstone_caves");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldFrozenPeaks() {
            return get("music.overworld.frozen_peaks");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldGrove() {
            return get("music.overworld.grove");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldJaggedPeaks() {
            return get("music.overworld.jagged_peaks");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldLushCaves() {
            return get("music.overworld.lush_caves");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldMeadow() {
            return get("music.overworld.meadow");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldSnowySlopes() {
            return get("music.overworld.snowy_slopes");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> overworldStonyPeaks() {
            return get("music.overworld.stony_peaks");
        }

    }

    static class SoundsMusicDiscImpl extends Minecraft1160PlatformImpl.SoundsMusicDiscImpl implements SoundsMusicDisc {

        public SoundsMusicDiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> otherside() {
            return get("music_disc.otherside");
        }

    }

    static class ParticlesImpl extends Minecraft1170PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> blockMarker() {
            return get("block_marker");
        }

    }

    static class BiomesImpl extends Minecraft1170PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> frozenPeaks() {
            return get("frozen_peaks");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> grove() {
            return get("grove");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> jaggedPeaks() {
            return get("jagged_peaks");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> meadow() {
            return get("meadow");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> snowySlopes() {
            return get("snowy_slopes");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> stonyPeaks() {
            return get("stony_peaks");
        }

    }

    static class DecorationsImpl extends Minecraft1170PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> acacia() {
            return get("acacia");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> acaciaChecked() {
            return get("acacia_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> birchBees0002() {
            return get("birch_bees_0002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> birchBees002() {
            return get("birch_bees_002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> birchChecked() {
            return get("birch_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> darkOakChecked() {
            return get("dark_oak_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fancyOakBees() {
            return get("fancy_oak_bees");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fancyOakBees0002() {
            return get("fancy_oak_bees_0002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fancyOakBees002() {
            return get("fancy_oak_bees_002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fancyOakChecked() {
            return get("fancy_oak_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerMeadow() {
            return get("flower_meadow");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerPlain() {
            return get("flower_plain");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> fossilLower() {
            return get("fossil_lower");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> grassBonemeal() {
            return get("grass_bonemeal");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> jungleBush() {
            return get("jungle_bush");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> jungleTree() {
            return get("jungle_tree");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> megaJungleTreeChecked() {
            return get("mega_jungle_tree_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> megaPineChecked() {
            return get("mega_pine_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> megaSpruceChecked() {
            return get("mega_spruce_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> monsterRoomDeep() {
            return get("monster_room_deep");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oak() {
            return get("oak");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oakBees0002() {
            return get("oak_bees_0002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oakBees002() {
            return get("oak_bees_002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oakChecked() {
            return get("oak_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreAndesiteUpper() {
            return get("ore_andesite_upper");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreCoalUpper() {
            return get("ore_coal_upper");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreCopperLarge() {
            return get("ore_copper_large");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreDiamondBuried() {
            return get("ore_diamond_buried");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreDiamondLarge() {
            return get("ore_diamond_large");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreDioriteUpper() {
            return get("ore_diorite_upper");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreGoldLower() {
            return get("ore_gold_lower");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreGraniteUpper() {
            return get("ore_granite_upper");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreIronSmall() {
            return get("ore_iron_small");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreIronUpper() {
            return get("ore_iron_upper");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreLapisBuried() {
            return get("ore_lapis_buried");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreRedstone() {
            return get("ore_redstone");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchBerryBush() {
            return get("patch_berry_bush");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchCactus() {
            return get("patch_cactus");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchTaigaGrass() {
            return get("patch_taiga_grass");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pileHay() {
            return get("pile_hay");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pileIce() {
            return get("pile_ice");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pileMelon() {
            return get("pile_melon");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pilePumpkin() {
            return get("pile_pumpkin");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pileSnow() {
            return get("pile_snow");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pine() {
            return get("pine");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pineChecked() {
            return get("pine_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pineOnSnow() {
            return get("pine_on_snow");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> springLavaFrozen() {
            return get("spring_lava_frozen");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> spruce() {
            return get("spruce");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> spruceChecked() {
            return get("spruce_checked");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> spruceOnSnow() {
            return get("spruce_on_snow");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> superBirchBees() {
            return get("super_birch_bees");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> superBirchBees0002() {
            return get("super_birch_bees_0002");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesGrove() {
            return get("trees_grove");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesMeadow() {
            return get("trees_meadow");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> underwaterMagma() {
            return get("underwater_magma");
        }

    }

    static class CommandsImpl extends Minecraft1170PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> jfr() {
            return get("jfr");
        }

    }

    static class ImagesFontImpl extends Minecraft1130PlatformImpl.ImagesFontImpl implements ImagesFont {

        public ImagesFontImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> asciillager() {
            return get("textures/font/asciillager.png");
        }

    }

    static class ImagesItemImpl extends Minecraft1170PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> musicDiscOtherside() {
            return get("textures/item/music_disc_otherside.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1170PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> light00() {
            return get("models/block/light_00.json");
        }

        @Override
        public @Nullable Resource<Model> light01() {
            return get("models/block/light_01.json");
        }

        @Override
        public @Nullable Resource<Model> light02() {
            return get("models/block/light_02.json");
        }

        @Override
        public @Nullable Resource<Model> light03() {
            return get("models/block/light_03.json");
        }

        @Override
        public @Nullable Resource<Model> light04() {
            return get("models/block/light_04.json");
        }

        @Override
        public @Nullable Resource<Model> light05() {
            return get("models/block/light_05.json");
        }

        @Override
        public @Nullable Resource<Model> light06() {
            return get("models/block/light_06.json");
        }

        @Override
        public @Nullable Resource<Model> light07() {
            return get("models/block/light_07.json");
        }

        @Override
        public @Nullable Resource<Model> light08() {
            return get("models/block/light_08.json");
        }

        @Override
        public @Nullable Resource<Model> light09() {
            return get("models/block/light_09.json");
        }

        @Override
        public @Nullable Resource<Model> light10() {
            return get("models/block/light_10.json");
        }

        @Override
        public @Nullable Resource<Model> light11() {
            return get("models/block/light_11.json");
        }

        @Override
        public @Nullable Resource<Model> light12() {
            return get("models/block/light_12.json");
        }

        @Override
        public @Nullable Resource<Model> light13() {
            return get("models/block/light_13.json");
        }

        @Override
        public @Nullable Resource<Model> light14() {
            return get("models/block/light_14.json");
        }

        @Override
        public @Nullable Resource<Model> light15() {
            return get("models/block/light_15.json");
        }

    }

    static class ModelsItemImpl extends Minecraft1170PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> musicDiscOtherside() {
            return get("models/item/music_disc_otherside.json");
        }

    }

    static class FontsImpl extends Minecraft110PlatformImpl.FontsImpl implements Fonts {

        public FontsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Font> illageralt() {
            return get("font/illageralt.json");
        }

    }

    static class LanguagesImpl extends Minecraft1170PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> ryUa() {
            return get("lang/ry_ua.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1170PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag animalsSpawnableOn() {
            return Feature.Tag.of("minecraft", "animals_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag axolotlsSpawnableOn() {
            return Feature.Tag.of("minecraft", "axolotls_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag azaleaGrowsOn() {
            return Feature.Tag.of("minecraft", "azalea_grows_on");
        }

        @Override
        public @NotNull Feature.Tag azaleaRootReplaceable() {
            return Feature.Tag.of("minecraft", "azalea_root_replaceable");
        }

        @Override
        public @NotNull Feature.Tag bigDripleafPlaceable() {
            return Feature.Tag.of("minecraft", "big_dripleaf_placeable");
        }

        @Override
        public @NotNull Feature.Tag foxesSpawnableOn() {
            return Feature.Tag.of("minecraft", "foxes_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag goatsSpawnableOn() {
            return Feature.Tag.of("minecraft", "goats_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag lavaPoolStoneCannotReplace() {
            return Feature.Tag.of("minecraft", "lava_pool_stone_cannot_replace");
        }

        @Override
        public @NotNull Feature.Tag mooshroomsSpawnableOn() {
            return Feature.Tag.of("minecraft", "mooshrooms_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag parrotsSpawnableOn() {
            return Feature.Tag.of("minecraft", "parrots_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag polarBearsSpawnableOnInFrozenOcean() {
            return Feature.Tag.of("minecraft", "polar_bears_spawnable_on_alternate");
        }

        @Override
        public @NotNull Feature.Tag rabbitsSpawnableOn() {
            return Feature.Tag.of("minecraft", "rabbits_spawnable_on");
        }

        @Override
        public @NotNull Feature.Tag replaceablePlants() {
            return Feature.Tag.of("minecraft", "replaceable_plants");
        }

        @Override
        public @NotNull Feature.Tag terracotta() {
            return Feature.Tag.of("minecraft", "terracotta");
        }

        @Override
        public @NotNull Feature.Tag wolvesSpawnableOn() {
            return Feature.Tag.of("minecraft", "wolves_spawnable_on");
        }

    }

    static class ItemTagsImpl extends Minecraft1170PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag dirt() {
            return Feature.Tag.of("minecraft", "dirt");
        }

        @Override
        public @NotNull Feature.Tag terracotta() {
            return Feature.Tag.of("minecraft", "terracotta");
        }

    }

    static class SpawnCategoriesImpl extends Minecraft1170PlatformImpl.SpawnCategoriesImpl implements SpawnCategories {

        public SpawnCategoriesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> axolotls() {
            return this.nexo.createKey("minecraft", "axolotls");
        }

    }

}
