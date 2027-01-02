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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1162Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.platform.MinecraftColors;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft1170PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1170Platform {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> TAG_MAP = buildTagMap();

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft1130Platform.Fluids fluids;
    private @Nullable Minecraft1120Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft1162Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Minecraft1140Platform.Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable BlockTags blockTags;
    private @Nullable ItemTags itemTags;
    private @Nullable Minecraft1130Platform.FluidTags fluidTags;
    private @Nullable EntityTags entityTags;
    private @Nullable Minecraft1160Platform.RecipeTags recipeTags;
    private @Nullable Minecraft100Platform.BiomeTags biomeTags;
    private @Nullable Minecraft100Platform.StructureTags structureTags;
    private @Nullable Minecraft1160Platform.BlockShapes blockShapes;
    private @Nullable Minecraft190Platform.BlockSounds blockSounds;
    private @Nullable Minecraft100Platform.BlockColors blockColors;
    private @Nullable Minecraft1120Platform.BlockMobilities blockMobilities;
    private @Nullable Minecraft100Platform.ItemRarities itemRarities;
    private @Nullable Minecraft190Platform.FluidSounds fluidSounds;
    private @Nullable Minecraft190Platform.SoundChannels soundChannels;
    private @Nullable Minecraft1130Platform.BiomeColors biomeColors;
    private @Nullable Minecraft1160Platform.BiomeSounds biomeSounds;
    private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitations;
    private @Nullable SpawnCategories spawnCategories;
    private @Nullable Minecraft1160Platform.RenderLayers renderLayers;
    private @Nullable Minecraft190Platform.ModelTransforms modelTransforms;
    private @Nullable Minecraft100Platform.ModelLights modelLights;
    private @Nullable Minecraft100Platform.LightLayers lightLayers;
    private @Nullable Minecraft150Platform.Signals signals;
    private @Nullable Colors colors;

    public Minecraft1170PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.17";
    }

    @Override
    public int dataVersion() {
        return 2724;
    }

    @Override
    public int assetVersion() {
        return 7;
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
    public @NotNull BlockTags blockTags() {
        if (this.blockTags == null) {
            this.blockTags = new BlockTagsImpl();
        }
        return this.blockTags;
    }

    @Override
    public @NotNull ItemTags itemTags() {
        if (this.itemTags == null) {
            this.itemTags = new ItemTagsImpl();
        }
        return this.itemTags;
    }

    @Override
    public @NotNull Minecraft1130Platform.FluidTags fluidTags() {
        if (this.fluidTags == null) {
            this.fluidTags = new Minecraft1130PlatformImpl.FluidTagsImpl();
        }
        return this.fluidTags;
    }

    @Override
    public @NotNull EntityTags entityTags() {
        if (this.entityTags == null) {
            this.entityTags = new EntityTagsImpl();
        }
        return this.entityTags;
    }

    @Override
    public @NotNull Minecraft1160Platform.RecipeTags recipeTags() {
        if (this.recipeTags == null) {
            this.recipeTags = new Minecraft1160PlatformImpl.RecipeTagsImpl();
        }
        return this.recipeTags;
    }

    @Override
    public @NotNull Minecraft100Platform.BiomeTags biomeTags() {
        if (this.biomeTags == null) {
            this.biomeTags = new Minecraft100PlatformImpl.BiomeTagsImpl();
        }
        return this.biomeTags;
    }

    @Override
    public @NotNull Minecraft100Platform.StructureTags structureTags() {
        if (this.structureTags == null) {
            this.structureTags = new Minecraft100PlatformImpl.StructureTagsImpl();
        }
        return this.structureTags;
    }

    @Override
    public @NotNull Minecraft1160Platform.BlockShapes blockShapes() {
        if (this.blockShapes == null) {
            this.blockShapes = new Minecraft1160PlatformImpl.BlockShapesImpl(this.nexo);
        }
        return this.blockShapes;
    }

    @Override
    public @NotNull Minecraft190Platform.BlockSounds blockSounds() {
        if (this.blockSounds == null) {
            this.blockSounds = new Minecraft190PlatformImpl.BlockSoundsImpl(this.nexo);
        }
        return this.blockSounds;
    }

    @Override
    public @NotNull Minecraft100Platform.BlockColors blockColors() {
        if (this.blockColors == null) {
            this.blockColors = new Minecraft100PlatformImpl.BlockColorsImpl(this.nexo);
        }
        return this.blockColors;
    }

    @Override
    public @NotNull Minecraft1120Platform.BlockMobilities blockMobilities() {
        if (this.blockMobilities == null) {
            this.blockMobilities = new Minecraft1120PlatformImpl.BlockMobilitiesImpl(this.nexo);
        }
        return this.blockMobilities;
    }

    @Override
    public @NotNull Minecraft100Platform.ItemRarities itemRarities() {
        if (this.itemRarities == null) {
            this.itemRarities = new Minecraft100PlatformImpl.ItemRaritiesImpl(this.nexo);
        }
        return this.itemRarities;
    }

    @Override
    public @NotNull Minecraft190Platform.FluidSounds fluidSounds() {
        if (this.fluidSounds == null) {
            this.fluidSounds = new Minecraft190PlatformImpl.FluidSoundsImpl(this.nexo);
        }
        return this.fluidSounds;
    }

    @Override
    public @NotNull Minecraft190Platform.SoundChannels soundChannels() {
        if (this.soundChannels == null) {
            this.soundChannels = new Minecraft190PlatformImpl.SoundChannelsImpl(this.nexo);
        }
        return this.soundChannels;
    }

    @Override
    public @NotNull Minecraft1130Platform.BiomeColors biomeColors() {
        if (this.biomeColors == null) {
            this.biomeColors = new Minecraft1130PlatformImpl.BiomeColorsImpl(this.nexo);
        }
        return this.biomeColors;
    }

    @Override
    public @NotNull Minecraft1160Platform.BiomeSounds biomeSounds() {
        if (this.biomeSounds == null) {
            this.biomeSounds = new Minecraft1160PlatformImpl.BiomeSoundsImpl(this.nexo);
        }
        return this.biomeSounds;
    }

    @Override
    public @NotNull Minecraft100Platform.BiomePrecipitations biomePrecipitations() {
        if (this.biomePrecipitations == null) {
            this.biomePrecipitations = new Minecraft100PlatformImpl.BiomePrecipitationsImpl(this.nexo);
        }
        return this.biomePrecipitations;
    }

    @Override
    public @NotNull SpawnCategories spawnCategories() {
        if (this.spawnCategories == null) {
            this.spawnCategories = new SpawnCategoriesImpl(this.nexo);
        }
        return this.spawnCategories;
    }

    @Override
    public @NotNull Minecraft1160Platform.RenderLayers renderLayers() {
        if (this.renderLayers == null) {
            this.renderLayers = new Minecraft1160PlatformImpl.RenderLayersImpl(this.nexo);
        }
        return this.renderLayers;
    }

    @Override
    public @NotNull Minecraft190Platform.ModelTransforms modelTransforms() {
        if (this.modelTransforms == null) {
            this.modelTransforms = new Minecraft190PlatformImpl.ModelTransformsImpl(this.nexo);
        }
        return this.modelTransforms;
    }

    @Override
    public @NotNull Minecraft100Platform.ModelLights modelLights() {
        if (this.modelLights == null) {
            this.modelLights = new Minecraft100PlatformImpl.ModelLightsImpl(this.nexo);
        }
        return this.modelLights;
    }

    @Override
    public @NotNull Minecraft100Platform.LightLayers lightLayers() {
        if (this.lightLayers == null) {
            this.lightLayers = new Minecraft100PlatformImpl.LightLayersImpl(this.nexo);
        }
        return this.lightLayers;
    }

    @Override
    public @NotNull Minecraft150Platform.Signals signals() {
        if (this.signals == null) {
            this.signals = new Minecraft150PlatformImpl.SignalsImpl(this.nexo);
        }
        return this.signals;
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
        result.put(Feature.Type.BLOCK, buildMap(898, Minecraft1170PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(1100, Minecraft1170PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(113, Minecraft1170PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(1190, Minecraft1170PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(86, Minecraft1170PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(986, Minecraft1170PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(81, Minecraft1170PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(163, Minecraft1170PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(31, Minecraft1162PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(74, Minecraft1170PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(1331, Minecraft1170PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyBlocksMap(map);
        removeAll(map, "grass_path");
        putSame(map,
                "amethyst_block", "amethyst_cluster", "azalea", "azalea_leaves", "big_dripleaf", "big_dripleaf_stem", "black_candle", "black_candle_cake",
                "blue_candle", "blue_candle_cake", "brown_candle", "brown_candle_cake", "budding_amethyst", "calcite", "candle", "candle_cake",
                "cave_vines", "cave_vines_plant", "chiseled_deepslate", "cobbled_deepslate", "cobbled_deepslate_slab", "cobbled_deepslate_stairs", "cobbled_deepslate_wall", "copper_block",
                "copper_ore", "cracked_deepslate_bricks", "cracked_deepslate_tiles", "cut_copper", "cut_copper_slab", "cut_copper_stairs", "cyan_candle", "cyan_candle_cake",
                "deepslate", "deepslate_brick_slab", "deepslate_brick_stairs", "deepslate_brick_wall", "deepslate_bricks", "deepslate_coal_ore", "deepslate_copper_ore", "deepslate_diamond_ore",
                "deepslate_emerald_ore", "deepslate_gold_ore", "deepslate_iron_ore", "deepslate_lapis_ore", "deepslate_redstone_ore", "deepslate_tile_slab", "deepslate_tile_stairs", "deepslate_tile_wall",
                "deepslate_tiles", "dirt_path", "dripstone_block", "exposed_copper", "exposed_cut_copper", "exposed_cut_copper_slab", "exposed_cut_copper_stairs", "flowering_azalea",
                "flowering_azalea_leaves", "glow_lichen", "gray_candle", "gray_candle_cake", "green_candle", "green_candle_cake", "hanging_roots", "infested_deepslate",
                "large_amethyst_bud", "lava_cauldron", "light", "light_blue_candle", "light_blue_candle_cake", "light_gray_candle", "light_gray_candle_cake", "lightning_rod",
                "lime_candle", "lime_candle_cake", "magenta_candle", "magenta_candle_cake", "medium_amethyst_bud", "moss_block", "moss_carpet", "orange_candle",
                "orange_candle_cake", "oxidized_copper", "oxidized_cut_copper", "oxidized_cut_copper_slab", "oxidized_cut_copper_stairs", "pink_candle", "pink_candle_cake", "pointed_dripstone",
                "polished_deepslate", "polished_deepslate_slab", "polished_deepslate_stairs", "polished_deepslate_wall", "potted_azalea_bush", "potted_flowering_azalea_bush", "powder_snow", "powder_snow_cauldron",
                "purple_candle", "purple_candle_cake", "raw_copper_block", "raw_gold_block"
        );
        putSame(map,
                "raw_iron_block", "red_candle", "red_candle_cake", "rooted_dirt", "sculk_sensor", "small_amethyst_bud", "small_dripleaf", "smooth_basalt",
                "spore_blossom", "tinted_glass", "tuff", "water_cauldron", "waxed_copper_block", "waxed_cut_copper", "waxed_cut_copper_slab", "waxed_cut_copper_stairs",
                "waxed_exposed_copper", "waxed_exposed_cut_copper", "waxed_exposed_cut_copper_slab", "waxed_exposed_cut_copper_stairs", "waxed_oxidized_copper", "waxed_oxidized_cut_copper", "waxed_oxidized_cut_copper_slab", "waxed_oxidized_cut_copper_stairs",
                "waxed_weathered_copper", "waxed_weathered_cut_copper", "waxed_weathered_cut_copper_slab", "waxed_weathered_cut_copper_stairs", "weathered_copper", "weathered_cut_copper", "weathered_cut_copper_slab", "weathered_cut_copper_stairs",
                "white_candle", "white_candle_cake", "yellow_candle", "yellow_candle_cake"
        );
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1162PlatformImpl.applyItemsMap(map);
        removeAll(map, "grass_path");
        putSame(map,
                "amethyst_block", "amethyst_cluster", "amethyst_shard", "axolotl_bucket", "axolotl_spawn_egg", "azalea", "azalea_leaves", "big_dripleaf",
                "black_candle", "blue_candle", "brown_candle", "budding_amethyst", "bundle", "calcite", "candle", "chiseled_deepslate",
                "cobbled_deepslate", "cobbled_deepslate_slab", "cobbled_deepslate_stairs", "cobbled_deepslate_wall", "copper_block", "copper_ingot", "copper_ore", "cracked_deepslate_bricks",
                "cracked_deepslate_tiles", "cut_copper", "cut_copper_slab", "cut_copper_stairs", "cyan_candle", "deepslate", "deepslate_brick_slab", "deepslate_brick_stairs",
                "deepslate_brick_wall", "deepslate_bricks", "deepslate_coal_ore", "deepslate_copper_ore", "deepslate_diamond_ore", "deepslate_emerald_ore", "deepslate_gold_ore", "deepslate_iron_ore",
                "deepslate_lapis_ore", "deepslate_redstone_ore", "deepslate_tile_slab", "deepslate_tile_stairs", "deepslate_tile_wall", "deepslate_tiles", "dirt_path", "dripstone_block",
                "exposed_copper", "exposed_cut_copper", "exposed_cut_copper_slab", "exposed_cut_copper_stairs", "flowering_azalea", "flowering_azalea_leaves", "glow_berries", "glow_ink_sac",
                "glow_item_frame", "glow_lichen", "glow_squid_spawn_egg", "goat_spawn_egg", "gray_candle", "green_candle", "hanging_roots", "infested_deepslate",
                "large_amethyst_bud", "light", "light_blue_candle", "light_gray_candle", "lightning_rod", "lime_candle", "magenta_candle", "medium_amethyst_bud",
                "moss_block", "moss_carpet", "orange_candle", "oxidized_copper", "oxidized_cut_copper", "oxidized_cut_copper_slab", "oxidized_cut_copper_stairs", "pink_candle",
                "pointed_dripstone", "polished_deepslate", "polished_deepslate_slab", "polished_deepslate_stairs", "polished_deepslate_wall", "powder_snow_bucket", "purple_candle", "raw_copper",
                "raw_copper_block", "raw_gold", "raw_gold_block", "raw_iron", "raw_iron_block", "red_candle", "rooted_dirt", "sculk_sensor",
                "small_amethyst_bud", "small_dripleaf", "smooth_basalt", "spore_blossom"
        );
        putSame(map,
                "spyglass", "tinted_glass", "tuff", "waxed_copper_block", "waxed_cut_copper", "waxed_cut_copper_slab", "waxed_cut_copper_stairs", "waxed_exposed_copper",
                "waxed_exposed_cut_copper", "waxed_exposed_cut_copper_slab", "waxed_exposed_cut_copper_stairs", "waxed_oxidized_copper", "waxed_oxidized_cut_copper", "waxed_oxidized_cut_copper_slab", "waxed_oxidized_cut_copper_stairs", "waxed_weathered_copper",
                "waxed_weathered_cut_copper", "waxed_weathered_cut_copper_slab", "waxed_weathered_cut_copper_stairs", "weathered_copper", "weathered_cut_copper", "weathered_cut_copper_slab", "weathered_cut_copper_stairs", "white_candle",
                "yellow_candle"
        );
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1162PlatformImpl.applyEntitiesMap(map);
        putSame(map, "axolotl", "glow_item_frame", "glow_squid", "goat", "marker");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1162PlatformImpl.applySoundsMap(map);
        removeAll(map, "item.sweet_berries.pick_from_bush");
        putSame(map,
                "block.amethyst_block.break", "block.amethyst_block.chime", "block.amethyst_block.fall", "block.amethyst_block.hit", "block.amethyst_block.place", "block.amethyst_block.step", "block.amethyst_cluster.break", "block.amethyst_cluster.fall",
                "block.amethyst_cluster.hit", "block.amethyst_cluster.place", "block.amethyst_cluster.step", "block.azalea.break", "block.azalea.fall", "block.azalea.hit", "block.azalea.place", "block.azalea.step",
                "block.azalea_leaves.break", "block.azalea_leaves.fall", "block.azalea_leaves.hit", "block.azalea_leaves.place", "block.azalea_leaves.step", "block.big_dripleaf.break", "block.big_dripleaf.fall", "block.big_dripleaf.hit",
                "block.big_dripleaf.place", "block.big_dripleaf.step", "block.big_dripleaf.tilt_down", "block.big_dripleaf.tilt_up", "block.cake.add_candle", "block.calcite.break", "block.calcite.fall", "block.calcite.hit",
                "block.calcite.place", "block.calcite.step", "block.candle.ambient", "block.candle.break", "block.candle.extinguish", "block.candle.fall", "block.candle.hit", "block.candle.place",
                "block.candle.step", "block.cave_vines.break", "block.cave_vines.fall", "block.cave_vines.hit", "block.cave_vines.pick_berries", "block.cave_vines.place", "block.cave_vines.step", "block.copper.break",
                "block.copper.fall", "block.copper.hit", "block.copper.place", "block.copper.step", "block.deepslate.break", "block.deepslate.fall", "block.deepslate.hit", "block.deepslate.place",
                "block.deepslate.step", "block.deepslate_bricks.break", "block.deepslate_bricks.fall", "block.deepslate_bricks.hit", "block.deepslate_bricks.place", "block.deepslate_bricks.step", "block.deepslate_tiles.break", "block.deepslate_tiles.fall",
                "block.deepslate_tiles.hit", "block.deepslate_tiles.place", "block.deepslate_tiles.step", "block.dripstone_block.break", "block.dripstone_block.fall", "block.dripstone_block.hit", "block.dripstone_block.place", "block.dripstone_block.step",
                "block.flowering_azalea.break", "block.flowering_azalea.fall", "block.flowering_azalea.hit", "block.flowering_azalea.place", "block.flowering_azalea.step", "block.hanging_roots.break", "block.hanging_roots.fall", "block.hanging_roots.hit",
                "block.hanging_roots.place", "block.hanging_roots.step", "block.large_amethyst_bud.break", "block.large_amethyst_bud.place", "block.medium_amethyst_bud.break", "block.medium_amethyst_bud.place", "block.moss.break", "block.moss.fall",
                "block.moss.hit", "block.moss.place", "block.moss.step", "block.moss_carpet.break", "block.moss_carpet.fall", "block.moss_carpet.hit", "block.moss_carpet.place", "block.moss_carpet.step",
                "block.pointed_dripstone.break", "block.pointed_dripstone.drip_lava", "block.pointed_dripstone.drip_lava_into_cauldron", "block.pointed_dripstone.drip_water"
        );
        putSame(map,
                "block.pointed_dripstone.drip_water_into_cauldron", "block.pointed_dripstone.fall", "block.pointed_dripstone.hit", "block.pointed_dripstone.land", "block.pointed_dripstone.place", "block.pointed_dripstone.step", "block.polished_deepslate.break", "block.polished_deepslate.fall",
                "block.polished_deepslate.hit", "block.polished_deepslate.place", "block.polished_deepslate.step", "block.powder_snow.break", "block.powder_snow.fall", "block.powder_snow.hit", "block.powder_snow.place", "block.powder_snow.step",
                "block.rooted_dirt.break", "block.rooted_dirt.fall", "block.rooted_dirt.hit", "block.rooted_dirt.place", "block.rooted_dirt.step", "block.sculk_sensor.break", "block.sculk_sensor.clicking", "block.sculk_sensor.clicking_stop",
                "block.sculk_sensor.fall", "block.sculk_sensor.hit", "block.sculk_sensor.place", "block.sculk_sensor.step", "block.small_amethyst_bud.break", "block.small_amethyst_bud.place", "block.small_dripleaf.break", "block.small_dripleaf.fall",
                "block.small_dripleaf.hit", "block.small_dripleaf.place", "block.small_dripleaf.step", "block.spore_blossom.break", "block.spore_blossom.fall", "block.spore_blossom.hit", "block.spore_blossom.place", "block.spore_blossom.step",
                "block.sweet_berry_bush.pick_berries", "block.tuff.break", "block.tuff.fall", "block.tuff.hit", "block.tuff.place", "block.tuff.step", "block.vine.break", "block.vine.fall",
                "block.vine.hit", "block.vine.place", "entity.axolotl.attack", "entity.axolotl.death", "entity.axolotl.hurt", "entity.axolotl.idle_air", "entity.axolotl.idle_water", "entity.axolotl.splash",
                "entity.axolotl.swim", "entity.glow_item_frame.add_item", "entity.glow_item_frame.break", "entity.glow_item_frame.place", "entity.glow_item_frame.remove_item", "entity.glow_item_frame.rotate_item", "entity.glow_squid.ambient", "entity.glow_squid.death",
                "entity.glow_squid.hurt", "entity.glow_squid.squirt", "entity.goat.ambient", "entity.goat.death", "entity.goat.eat", "entity.goat.hurt", "entity.goat.long_jump", "entity.goat.milk",
                "entity.goat.prepare_ram", "entity.goat.ram_impact", "entity.goat.screaming.ambient", "entity.goat.screaming.death", "entity.goat.screaming.eat", "entity.goat.screaming.hurt", "entity.goat.screaming.long_jump", "entity.goat.screaming.milk",
                "entity.goat.screaming.prepare_ram", "entity.goat.screaming.ram_impact", "entity.goat.step", "entity.minecart.inside.underwater", "entity.player.hurt_freeze", "entity.skeleton.converted_to_stray", "item.axe.scrape", "item.axe.wax_off",
                "item.bone_meal.use", "item.bucket.empty_axolotl", "item.bucket.empty_powder_snow", "item.bucket.fill_axolotl", "item.bucket.fill_powder_snow", "item.dye.use", "item.glow_ink_sac.use", "item.honeycomb.wax_on",
                "item.ink_sac.use", "item.spyglass.stop_using", "item.spyglass.use"
        );
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyParticlesMap(map);
        putSame(map,
                "dripping_dripstone_lava", "dripping_dripstone_water", "dust_color_transition", "electric_spark", "falling_dripstone_lava", "falling_dripstone_water", "falling_spore_blossom", "glow",
                "glow_squid_ink", "scrape", "small_flame", "snowflake", "spore_blossom_air", "vibration", "wax_off", "wax_on"
        );
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1162PlatformImpl.applyLootsMap(map);
        removeAll(map, "blocks/grass_path");
        putSame(map,
                "blocks/amethyst_block", "blocks/amethyst_cluster", "blocks/azalea", "blocks/azalea_leaves", "blocks/big_dripleaf", "blocks/big_dripleaf_stem", "blocks/black_candle", "blocks/black_candle_cake",
                "blocks/blue_candle", "blocks/blue_candle_cake", "blocks/brown_candle", "blocks/brown_candle_cake", "blocks/budding_amethyst", "blocks/calcite", "blocks/candle", "blocks/candle_cake",
                "blocks/cave_vines", "blocks/cave_vines_plant", "blocks/chiseled_deepslate", "blocks/cobbled_deepslate", "blocks/cobbled_deepslate_slab", "blocks/cobbled_deepslate_stairs", "blocks/cobbled_deepslate_wall", "blocks/copper_block",
                "blocks/copper_ore", "blocks/cracked_deepslate_bricks", "blocks/cracked_deepslate_tiles", "blocks/cut_copper", "blocks/cut_copper_slab", "blocks/cut_copper_stairs", "blocks/cyan_candle", "blocks/cyan_candle_cake",
                "blocks/deepslate", "blocks/deepslate_brick_slab", "blocks/deepslate_brick_stairs", "blocks/deepslate_brick_wall", "blocks/deepslate_bricks", "blocks/deepslate_coal_ore", "blocks/deepslate_copper_ore", "blocks/deepslate_diamond_ore",
                "blocks/deepslate_emerald_ore", "blocks/deepslate_gold_ore", "blocks/deepslate_iron_ore", "blocks/deepslate_lapis_ore", "blocks/deepslate_redstone_ore", "blocks/deepslate_tile_slab", "blocks/deepslate_tile_stairs", "blocks/deepslate_tile_wall",
                "blocks/deepslate_tiles", "blocks/dirt_path", "blocks/dripstone_block", "blocks/exposed_copper", "blocks/exposed_cut_copper", "blocks/exposed_cut_copper_slab", "blocks/exposed_cut_copper_stairs", "blocks/flowering_azalea",
                "blocks/flowering_azalea_leaves", "blocks/glow_lichen", "blocks/gray_candle", "blocks/gray_candle_cake", "blocks/green_candle", "blocks/green_candle_cake", "blocks/hanging_roots", "blocks/infested_deepslate",
                "blocks/large_amethyst_bud", "blocks/lava_cauldron", "blocks/light_blue_candle", "blocks/light_blue_candle_cake", "blocks/light_gray_candle", "blocks/light_gray_candle_cake", "blocks/lightning_rod", "blocks/lime_candle",
                "blocks/lime_candle_cake", "blocks/magenta_candle", "blocks/magenta_candle_cake", "blocks/medium_amethyst_bud", "blocks/moss_block", "blocks/moss_carpet", "blocks/orange_candle", "blocks/orange_candle_cake",
                "blocks/oxidized_copper", "blocks/oxidized_cut_copper", "blocks/oxidized_cut_copper_slab", "blocks/oxidized_cut_copper_stairs", "blocks/pink_candle", "blocks/pink_candle_cake", "blocks/pointed_dripstone", "blocks/polished_deepslate",
                "blocks/polished_deepslate_slab", "blocks/polished_deepslate_stairs", "blocks/polished_deepslate_wall", "blocks/potted_azalea_bush", "blocks/potted_flowering_azalea_bush", "blocks/powder_snow", "blocks/powder_snow_cauldron", "blocks/purple_candle",
                "blocks/purple_candle_cake", "blocks/raw_copper_block", "blocks/raw_gold_block", "blocks/raw_iron_block"
        );
        putSame(map,
                "blocks/red_candle", "blocks/red_candle_cake", "blocks/rooted_dirt", "blocks/sculk_sensor", "blocks/small_amethyst_bud", "blocks/small_dripleaf", "blocks/smooth_basalt", "blocks/spore_blossom",
                "blocks/tinted_glass", "blocks/tuff", "blocks/water_cauldron", "blocks/waxed_copper_block", "blocks/waxed_cut_copper", "blocks/waxed_cut_copper_slab", "blocks/waxed_cut_copper_stairs", "blocks/waxed_exposed_copper",
                "blocks/waxed_exposed_cut_copper", "blocks/waxed_exposed_cut_copper_slab", "blocks/waxed_exposed_cut_copper_stairs", "blocks/waxed_oxidized_copper", "blocks/waxed_oxidized_cut_copper", "blocks/waxed_oxidized_cut_copper_slab", "blocks/waxed_oxidized_cut_copper_stairs", "blocks/waxed_weathered_copper",
                "blocks/waxed_weathered_cut_copper", "blocks/waxed_weathered_cut_copper_slab", "blocks/waxed_weathered_cut_copper_stairs", "blocks/weathered_copper", "blocks/weathered_cut_copper", "blocks/weathered_cut_copper_slab", "blocks/weathered_cut_copper_stairs", "blocks/white_candle",
                "blocks/white_candle_cake", "blocks/yellow_candle", "blocks/yellow_candle_cake", "entities/axolotl", "entities/glow_squid", "entities/goat"
        );
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyBiomesMap(map);
        putSame(map, "dripstone_caves", "lush_caves");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyDecorationsMap(map);
        putSame(map,
                "amethyst_geode", "cave_vines", "classic_vines_cave_feature", "dripstone_cluster", "glow_lichen", "large_dripstone", "lush_caves_ceiling_vegetation", "lush_caves_clay",
                "lush_caves_vegetation", "ore_clay", "ore_copper", "ore_tuff", "pointed_dripstone", "rooted_azalea_tree", "spore_blossom"
        );
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1160PlatformImpl.applyCommandsMap(map);
        putSame(map, "item", "perf");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1162PlatformImpl.applyDataMap(map);
        putSame(map,
                "activator_rail/waterlogged", "amethyst_cluster/facing", "amethyst_cluster/waterlogged", "azalea_leaves/distance", "azalea_leaves/persistent", "big_dripleaf/facing", "big_dripleaf/tilt", "big_dripleaf/waterlogged",
                "big_dripleaf_stem/facing", "big_dripleaf_stem/waterlogged", "black_candle/candles", "black_candle/lit", "black_candle/waterlogged", "black_candle_cake/lit", "blue_candle/candles", "blue_candle/lit",
                "blue_candle/waterlogged", "blue_candle_cake/lit", "brown_candle/candles", "brown_candle/lit", "brown_candle/waterlogged", "brown_candle_cake/lit", "candle/candles", "candle/lit",
                "candle/waterlogged", "candle_cake/lit", "cave_vines/age", "cave_vines/berries", "cave_vines_plant/berries", "cobbled_deepslate_slab/type", "cobbled_deepslate_slab/waterlogged", "cobbled_deepslate_stairs/facing",
                "cobbled_deepslate_stairs/half", "cobbled_deepslate_stairs/shape", "cobbled_deepslate_stairs/waterlogged", "cobbled_deepslate_wall/east", "cobbled_deepslate_wall/north", "cobbled_deepslate_wall/south", "cobbled_deepslate_wall/up", "cobbled_deepslate_wall/waterlogged",
                "cobbled_deepslate_wall/west", "cut_copper_slab/type", "cut_copper_slab/waterlogged", "cut_copper_stairs/facing", "cut_copper_stairs/half", "cut_copper_stairs/shape", "cut_copper_stairs/waterlogged", "cyan_candle/candles",
                "cyan_candle/lit", "cyan_candle/waterlogged", "cyan_candle_cake/lit", "deepslate/axis", "deepslate_brick_slab/type", "deepslate_brick_slab/waterlogged", "deepslate_brick_stairs/facing", "deepslate_brick_stairs/half",
                "deepslate_brick_stairs/shape", "deepslate_brick_stairs/waterlogged", "deepslate_brick_wall/east", "deepslate_brick_wall/north", "deepslate_brick_wall/south", "deepslate_brick_wall/up", "deepslate_brick_wall/waterlogged", "deepslate_brick_wall/west",
                "deepslate_redstone_ore/lit", "deepslate_tile_slab/type", "deepslate_tile_slab/waterlogged", "deepslate_tile_stairs/facing", "deepslate_tile_stairs/half", "deepslate_tile_stairs/shape", "deepslate_tile_stairs/waterlogged", "deepslate_tile_wall/east",
                "deepslate_tile_wall/north", "deepslate_tile_wall/south", "deepslate_tile_wall/up", "deepslate_tile_wall/waterlogged", "deepslate_tile_wall/west", "detector_rail/waterlogged", "exposed_cut_copper_slab/type", "exposed_cut_copper_slab/waterlogged",
                "exposed_cut_copper_stairs/facing", "exposed_cut_copper_stairs/half", "exposed_cut_copper_stairs/shape", "exposed_cut_copper_stairs/waterlogged", "flowering_azalea_leaves/distance", "flowering_azalea_leaves/persistent", "glow_lichen/down", "glow_lichen/east",
                "glow_lichen/north", "glow_lichen/south", "glow_lichen/up", "glow_lichen/waterlogged", "glow_lichen/west", "gray_candle/candles", "gray_candle/lit", "gray_candle/waterlogged",
                "gray_candle_cake/lit", "green_candle/candles", "green_candle/lit", "green_candle/waterlogged"
        );
        putSame(map,
                "green_candle_cake/lit", "hanging_roots/waterlogged", "infested_deepslate/axis", "large_amethyst_bud/facing", "large_amethyst_bud/waterlogged", "light/level", "light/waterlogged", "light_blue_candle/candles",
                "light_blue_candle/lit", "light_blue_candle/waterlogged", "light_blue_candle_cake/lit", "light_gray_candle/candles", "light_gray_candle/lit", "light_gray_candle/waterlogged", "light_gray_candle_cake/lit", "lightning_rod/facing",
                "lightning_rod/powered", "lightning_rod/waterlogged", "lime_candle/candles", "lime_candle/lit", "lime_candle/waterlogged", "lime_candle_cake/lit", "magenta_candle/candles", "magenta_candle/lit",
                "magenta_candle/waterlogged", "magenta_candle_cake/lit", "medium_amethyst_bud/facing", "medium_amethyst_bud/waterlogged", "orange_candle/candles", "orange_candle/lit", "orange_candle/waterlogged", "orange_candle_cake/lit",
                "oxidized_cut_copper_slab/type", "oxidized_cut_copper_slab/waterlogged", "oxidized_cut_copper_stairs/facing", "oxidized_cut_copper_stairs/half", "oxidized_cut_copper_stairs/shape", "oxidized_cut_copper_stairs/waterlogged", "pink_candle/candles", "pink_candle/lit",
                "pink_candle/waterlogged", "pink_candle_cake/lit", "pointed_dripstone/thickness", "pointed_dripstone/vertical_direction", "pointed_dripstone/waterlogged", "polished_deepslate_slab/type", "polished_deepslate_slab/waterlogged", "polished_deepslate_stairs/facing",
                "polished_deepslate_stairs/half", "polished_deepslate_stairs/shape", "polished_deepslate_stairs/waterlogged", "polished_deepslate_wall/east", "polished_deepslate_wall/north", "polished_deepslate_wall/south", "polished_deepslate_wall/up", "polished_deepslate_wall/waterlogged",
                "polished_deepslate_wall/west", "powder_snow_cauldron/level", "powered_rail/waterlogged", "purple_candle/candles", "purple_candle/lit", "purple_candle/waterlogged", "purple_candle_cake/lit", "rail/waterlogged",
                "red_candle/candles", "red_candle/lit", "red_candle/waterlogged", "red_candle_cake/lit", "sculk_sensor/power", "sculk_sensor/sculk_sensor_phase", "sculk_sensor/waterlogged", "small_amethyst_bud/facing",
                "small_amethyst_bud/waterlogged", "small_dripleaf/facing", "small_dripleaf/half", "small_dripleaf/waterlogged", "water_cauldron/level", "waxed_cut_copper_slab/type", "waxed_cut_copper_slab/waterlogged", "waxed_cut_copper_stairs/facing",
                "waxed_cut_copper_stairs/half", "waxed_cut_copper_stairs/shape", "waxed_cut_copper_stairs/waterlogged", "waxed_exposed_cut_copper_slab/type", "waxed_exposed_cut_copper_slab/waterlogged", "waxed_exposed_cut_copper_stairs/facing", "waxed_exposed_cut_copper_stairs/half", "waxed_exposed_cut_copper_stairs/shape",
                "waxed_exposed_cut_copper_stairs/waterlogged", "waxed_oxidized_cut_copper_slab/type", "waxed_oxidized_cut_copper_slab/waterlogged", "waxed_oxidized_cut_copper_stairs/facing", "waxed_oxidized_cut_copper_stairs/half", "waxed_oxidized_cut_copper_stairs/shape", "waxed_oxidized_cut_copper_stairs/waterlogged", "waxed_weathered_cut_copper_slab/type",
                "waxed_weathered_cut_copper_slab/waterlogged", "waxed_weathered_cut_copper_stairs/facing", "waxed_weathered_cut_copper_stairs/half", "waxed_weathered_cut_copper_stairs/shape"
        );
        putSame(map,
                "waxed_weathered_cut_copper_stairs/waterlogged", "weathered_cut_copper_slab/type", "weathered_cut_copper_slab/waterlogged", "weathered_cut_copper_stairs/facing", "weathered_cut_copper_stairs/half", "weathered_cut_copper_stairs/shape", "weathered_cut_copper_stairs/waterlogged", "white_candle/candles",
                "white_candle/lit", "white_candle/waterlogged", "white_candle_cake/lit", "yellow_candle/candles", "yellow_candle/lit", "yellow_candle/waterlogged", "yellow_candle_cake/lit"
        );
    }

    private static @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildTagMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        Map<String, String> blockTags = new HashMap<>();
        blockTags.put("carpets", "wool_carpets");
        blockTags.put("lava_pool_stone_replaceables", "lava_pool_stone_cannot_replace");
        result.put(Feature.Type.BLOCK, Map.copyOf(blockTags));
        Map<String, String> itemTags = new HashMap<>();
        itemTags.put("axolotl_tempt_items", "axolotl_food");
        itemTags.put("carpets", "wool_carpets");
        result.put(Feature.Type.ITEM, Map.copyOf(itemTags));
        return Map.copyOf(result);
    }

    static class BlocksImpl extends Minecraft1160PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> amethystBlock() {
            return get("amethyst_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> amethystCluster() {
            return get("amethyst_cluster");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> azalea() {
            return get("azalea");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> azaleaLeaves() {
            return get("azalea_leaves");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bigDripleaf() {
            return get("big_dripleaf");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bigDripleafStem() {
            return get("big_dripleaf_stem");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackCandle() {
            return get("black_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackCandleCake() {
            return get("black_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueCandle() {
            return get("blue_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueCandleCake() {
            return get("blue_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownCandle() {
            return get("brown_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownCandleCake() {
            return get("brown_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> buddingAmethyst() {
            return get("budding_amethyst");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> calcite() {
            return get("calcite");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> candle() {
            return get("candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> candleCake() {
            return get("candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> caveVines() {
            return get("cave_vines");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> caveVinesPlant() {
            return get("cave_vines_plant");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledDeepslate() {
            return get("chiseled_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cobbledDeepslate() {
            return get("cobbled_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cobbledDeepslateSlab() {
            return get("cobbled_deepslate_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cobbledDeepslateStairs() {
            return get("cobbled_deepslate_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cobbledDeepslateWall() {
            return get("cobbled_deepslate_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperBlock() {
            return get("copper_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> copperOre() {
            return get("copper_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crackedDeepslateBricks() {
            return get("cracked_deepslate_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> crackedDeepslateTiles() {
            return get("cracked_deepslate_tiles");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cutCopper() {
            return get("cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cutCopperSlab() {
            return get("cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cutCopperStairs() {
            return get("cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanCandle() {
            return get("cyan_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanCandleCake() {
            return get("cyan_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslate() {
            return get("deepslate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateBrickSlab() {
            return get("deepslate_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateBrickStairs() {
            return get("deepslate_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateBrickWall() {
            return get("deepslate_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateBricks() {
            return get("deepslate_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateCoalOre() {
            return get("deepslate_coal_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateCopperOre() {
            return get("deepslate_copper_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateDiamondOre() {
            return get("deepslate_diamond_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateEmeraldOre() {
            return get("deepslate_emerald_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateGoldOre() {
            return get("deepslate_gold_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateIronOre() {
            return get("deepslate_iron_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateLapisOre() {
            return get("deepslate_lapis_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateRedstoneOre() {
            return get("deepslate_redstone_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateTileSlab() {
            return get("deepslate_tile_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateTileStairs() {
            return get("deepslate_tile_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateTileWall() {
            return get("deepslate_tile_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deepslateTiles() {
            return get("deepslate_tiles");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dripstoneBlock() {
            return get("dripstone_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCopper() {
            return get("exposed_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCutCopper() {
            return get("exposed_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCutCopperSlab() {
            return get("exposed_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> exposedCutCopperStairs() {
            return get("exposed_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> floweringAzalea() {
            return get("flowering_azalea");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> floweringAzaleaLeaves() {
            return get("flowering_azalea_leaves");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> glowLichen() {
            return get("glow_lichen");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayCandle() {
            return get("gray_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayCandleCake() {
            return get("gray_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenCandle() {
            return get("green_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenCandleCake() {
            return get("green_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> hangingRoots() {
            return get("hanging_roots");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> infestedDeepslate() {
            return get("infested_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> largeAmethystBud() {
            return get("large_amethyst_bud");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lavaCauldron() {
            return get("lava_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> light() {
            return get("light");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueCandle() {
            return get("light_blue_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueCandleCake() {
            return get("light_blue_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayCandle() {
            return get("light_gray_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayCandleCake() {
            return get("light_gray_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightningRod() {
            return get("lightning_rod");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeCandle() {
            return get("lime_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeCandleCake() {
            return get("lime_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaCandle() {
            return get("magenta_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaCandleCake() {
            return get("magenta_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mediumAmethystBud() {
            return get("medium_amethyst_bud");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossBlock() {
            return get("moss_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossCarpet() {
            return get("moss_carpet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeCandle() {
            return get("orange_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeCandleCake() {
            return get("orange_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCopper() {
            return get("oxidized_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCutCopper() {
            return get("oxidized_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCutCopperSlab() {
            return get("oxidized_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxidizedCutCopperStairs() {
            return get("oxidized_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkCandle() {
            return get("pink_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkCandleCake() {
            return get("pink_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pointedDripstone() {
            return get("pointed_dripstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedDeepslate() {
            return get("polished_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedDeepslateSlab() {
            return get("polished_deepslate_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedDeepslateStairs() {
            return get("polished_deepslate_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedDeepslateWall() {
            return get("polished_deepslate_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedAzaleaBush() {
            return get("potted_azalea_bush");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedFloweringAzaleaBush() {
            return get("potted_flowering_azalea_bush");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> powderSnow() {
            return get("powder_snow");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> powderSnowCauldron() {
            return get("powder_snow_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleCandle() {
            return get("purple_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleCandleCake() {
            return get("purple_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> rawCopperBlock() {
            return get("raw_copper_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> rawGoldBlock() {
            return get("raw_gold_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> rawIronBlock() {
            return get("raw_iron_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redCandle() {
            return get("red_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redCandleCake() {
            return get("red_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> rootedDirt() {
            return get("rooted_dirt");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sculkSensor() {
            return get("sculk_sensor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smallAmethystBud() {
            return get("small_amethyst_bud");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smallDripleaf() {
            return get("small_dripleaf");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothBasalt() {
            return get("smooth_basalt");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sporeBlossom() {
            return get("spore_blossom");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tintedGlass() {
            return get("tinted_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tuff() {
            return get("tuff");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCopperBlock() {
            return get("waxed_copper_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCutCopper() {
            return get("waxed_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCutCopperSlab() {
            return get("waxed_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedCutCopperStairs() {
            return get("waxed_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCopper() {
            return get("waxed_exposed_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCutCopper() {
            return get("waxed_exposed_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCutCopperSlab() {
            return get("waxed_exposed_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedExposedCutCopperStairs() {
            return get("waxed_exposed_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopper() {
            return get("waxed_oxidized_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopper() {
            return get("waxed_oxidized_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopperSlab() {
            return get("waxed_oxidized_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopperStairs() {
            return get("waxed_oxidized_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopper() {
            return get("waxed_weathered_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopper() {
            return get("waxed_weathered_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopperSlab() {
            return get("waxed_weathered_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopperStairs() {
            return get("waxed_weathered_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCopper() {
            return get("weathered_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCutCopper() {
            return get("weathered_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCutCopperSlab() {
            return get("weathered_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> weatheredCutCopperStairs() {
            return get("weathered_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteCandle() {
            return get("white_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteCandleCake() {
            return get("white_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowCandle() {
            return get("yellow_candle");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowCandleCake() {
            return get("yellow_candle_cake");
        }

    }

    static class ItemsImpl extends Minecraft1162PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> amethystBlock() {
            return get("amethyst_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> amethystCluster() {
            return get("amethyst_cluster");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> amethystShard() {
            return get("amethyst_shard");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> axolotlBucket() {
            return get("axolotl_bucket");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> axolotlSpawnEgg() {
            return get("axolotl_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> azalea() {
            return get("azalea");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> azaleaLeaves() {
            return get("azalea_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bigDripleaf() {
            return get("big_dripleaf");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackCandle() {
            return get("black_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueCandle() {
            return get("blue_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownCandle() {
            return get("brown_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> buddingAmethyst() {
            return get("budding_amethyst");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bundle() {
            return get("bundle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> calcite() {
            return get("calcite");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> candle() {
            return get("candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledDeepslate() {
            return get("chiseled_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cobbledDeepslate() {
            return get("cobbled_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cobbledDeepslateSlab() {
            return get("cobbled_deepslate_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cobbledDeepslateStairs() {
            return get("cobbled_deepslate_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cobbledDeepslateWall() {
            return get("cobbled_deepslate_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperBlock() {
            return get("copper_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperIngot() {
            return get("copper_ingot");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> copperOre() {
            return get("copper_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crackedDeepslateBricks() {
            return get("cracked_deepslate_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crackedDeepslateTiles() {
            return get("cracked_deepslate_tiles");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cutCopper() {
            return get("cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cutCopperSlab() {
            return get("cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cutCopperStairs() {
            return get("cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanCandle() {
            return get("cyan_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslate() {
            return get("deepslate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateBrickSlab() {
            return get("deepslate_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateBrickStairs() {
            return get("deepslate_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateBrickWall() {
            return get("deepslate_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateBricks() {
            return get("deepslate_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateCoalOre() {
            return get("deepslate_coal_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateCopperOre() {
            return get("deepslate_copper_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateDiamondOre() {
            return get("deepslate_diamond_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateEmeraldOre() {
            return get("deepslate_emerald_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateGoldOre() {
            return get("deepslate_gold_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateIronOre() {
            return get("deepslate_iron_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateLapisOre() {
            return get("deepslate_lapis_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateRedstoneOre() {
            return get("deepslate_redstone_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateTileSlab() {
            return get("deepslate_tile_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateTileStairs() {
            return get("deepslate_tile_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateTileWall() {
            return get("deepslate_tile_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deepslateTiles() {
            return get("deepslate_tiles");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dripstoneBlock() {
            return get("dripstone_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCopper() {
            return get("exposed_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCutCopper() {
            return get("exposed_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCutCopperSlab() {
            return get("exposed_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> exposedCutCopperStairs() {
            return get("exposed_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> floweringAzalea() {
            return get("flowering_azalea");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> floweringAzaleaLeaves() {
            return get("flowering_azalea_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> glowBerries() {
            return get("glow_berries");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> glowInkSac() {
            return get("glow_ink_sac");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> glowItemFrame() {
            return get("glow_item_frame");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> glowLichen() {
            return get("glow_lichen");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> glowSquidSpawnEgg() {
            return get("glow_squid_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goatSpawnEgg() {
            return get("goat_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayCandle() {
            return get("gray_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenCandle() {
            return get("green_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> hangingRoots() {
            return get("hanging_roots");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> infestedDeepslate() {
            return get("infested_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> largeAmethystBud() {
            return get("large_amethyst_bud");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> light() {
            return get("light");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueCandle() {
            return get("light_blue_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayCandle() {
            return get("light_gray_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightningRod() {
            return get("lightning_rod");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeCandle() {
            return get("lime_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaCandle() {
            return get("magenta_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mediumAmethystBud() {
            return get("medium_amethyst_bud");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossBlock() {
            return get("moss_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossCarpet() {
            return get("moss_carpet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeCandle() {
            return get("orange_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCopper() {
            return get("oxidized_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCutCopper() {
            return get("oxidized_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCutCopperSlab() {
            return get("oxidized_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxidizedCutCopperStairs() {
            return get("oxidized_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkCandle() {
            return get("pink_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pointedDripstone() {
            return get("pointed_dripstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedDeepslate() {
            return get("polished_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedDeepslateSlab() {
            return get("polished_deepslate_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedDeepslateStairs() {
            return get("polished_deepslate_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedDeepslateWall() {
            return get("polished_deepslate_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> powderSnowBucket() {
            return get("powder_snow_bucket");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleCandle() {
            return get("purple_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rawCopper() {
            return get("raw_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rawCopperBlock() {
            return get("raw_copper_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rawGold() {
            return get("raw_gold");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rawGoldBlock() {
            return get("raw_gold_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rawIron() {
            return get("raw_iron");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rawIronBlock() {
            return get("raw_iron_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redCandle() {
            return get("red_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rootedDirt() {
            return get("rooted_dirt");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sculkSensor() {
            return get("sculk_sensor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smallAmethystBud() {
            return get("small_amethyst_bud");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smallDripleaf() {
            return get("small_dripleaf");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothBasalt() {
            return get("smooth_basalt");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sporeBlossom() {
            return get("spore_blossom");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spyglass() {
            return get("spyglass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tintedGlass() {
            return get("tinted_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tuff() {
            return get("tuff");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCopperBlock() {
            return get("waxed_copper_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCutCopper() {
            return get("waxed_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCutCopperSlab() {
            return get("waxed_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedCutCopperStairs() {
            return get("waxed_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCopper() {
            return get("waxed_exposed_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCutCopper() {
            return get("waxed_exposed_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCutCopperSlab() {
            return get("waxed_exposed_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedExposedCutCopperStairs() {
            return get("waxed_exposed_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopper() {
            return get("waxed_oxidized_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopper() {
            return get("waxed_oxidized_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopperSlab() {
            return get("waxed_oxidized_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopperStairs() {
            return get("waxed_oxidized_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopper() {
            return get("waxed_weathered_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopper() {
            return get("waxed_weathered_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopperSlab() {
            return get("waxed_weathered_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopperStairs() {
            return get("waxed_weathered_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCopper() {
            return get("weathered_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCutCopper() {
            return get("weathered_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCutCopperSlab() {
            return get("weathered_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> weatheredCutCopperStairs() {
            return get("weathered_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteCandle() {
            return get("white_candle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowCandle() {
            return get("yellow_candle");
        }

    }

    static class EntitiesImpl extends Minecraft1162PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> axolotl() {
            return get("axolotl");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> glowItemFrame() {
            return get("glow_item_frame");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> glowSquid() {
            return get("glow_squid");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> goat() {
            return get("goat");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> marker() {
            return get("marker");
        }

    }

    static class SoundsImpl extends Minecraft1162PlatformImpl.SoundsImpl implements Sounds {

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAmethystBlockBreak() {
            return get("block.amethyst_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAmethystBlockChime() {
            return get("block.amethyst_block.chime");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAmethystBlockFall() {
            return get("block.amethyst_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAmethystBlockHit() {
            return get("block.amethyst_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAmethystBlockPlace() {
            return get("block.amethyst_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAmethystBlockStep() {
            return get("block.amethyst_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAmethystClusterBreak() {
            return get("block.amethyst_cluster.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAmethystClusterFall() {
            return get("block.amethyst_cluster.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAmethystClusterHit() {
            return get("block.amethyst_cluster.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAmethystClusterPlace() {
            return get("block.amethyst_cluster.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAmethystClusterStep() {
            return get("block.amethyst_cluster.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAzaleaBreak() {
            return get("block.azalea.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAzaleaFall() {
            return get("block.azalea.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAzaleaHit() {
            return get("block.azalea.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAzaleaPlace() {
            return get("block.azalea.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAzaleaStep() {
            return get("block.azalea.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesBreak() {
            return get("block.azalea_leaves.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesFall() {
            return get("block.azalea_leaves.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesHit() {
            return get("block.azalea_leaves.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesPlace() {
            return get("block.azalea_leaves.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesStep() {
            return get("block.azalea_leaves.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBigDripleafBreak() {
            return get("block.big_dripleaf.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBigDripleafFall() {
            return get("block.big_dripleaf.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBigDripleafHit() {
            return get("block.big_dripleaf.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBigDripleafPlace() {
            return get("block.big_dripleaf.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBigDripleafStep() {
            return get("block.big_dripleaf.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBigDripleafTiltDown() {
            return get("block.big_dripleaf.tilt_down");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockBigDripleafTiltUp() {
            return get("block.big_dripleaf.tilt_up");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCakeAddCandle() {
            return get("block.cake.add_candle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCalciteBreak() {
            return get("block.calcite.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCalciteFall() {
            return get("block.calcite.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCalciteHit() {
            return get("block.calcite.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCalcitePlace() {
            return get("block.calcite.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCalciteStep() {
            return get("block.calcite.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCandleAmbient() {
            return get("block.candle.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCandleBreak() {
            return get("block.candle.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCandleExtinguish() {
            return get("block.candle.extinguish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCandleFall() {
            return get("block.candle.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCandleHit() {
            return get("block.candle.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCandlePlace() {
            return get("block.candle.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCandleStep() {
            return get("block.candle.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCaveVinesBreak() {
            return get("block.cave_vines.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCaveVinesFall() {
            return get("block.cave_vines.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCaveVinesHit() {
            return get("block.cave_vines.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCaveVinesPickBerries() {
            return get("block.cave_vines.pick_berries");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCaveVinesPlace() {
            return get("block.cave_vines.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCaveVinesStep() {
            return get("block.cave_vines.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperBreak() {
            return get("block.copper.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperFall() {
            return get("block.copper.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperHit() {
            return get("block.copper.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperPlace() {
            return get("block.copper.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockCopperStep() {
            return get("block.copper.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateBreak() {
            return get("block.deepslate.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateFall() {
            return get("block.deepslate.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateHit() {
            return get("block.deepslate.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslatePlace() {
            return get("block.deepslate.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateStep() {
            return get("block.deepslate.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateBricksBreak() {
            return get("block.deepslate_bricks.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateBricksFall() {
            return get("block.deepslate_bricks.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateBricksHit() {
            return get("block.deepslate_bricks.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateBricksPlace() {
            return get("block.deepslate_bricks.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateBricksStep() {
            return get("block.deepslate_bricks.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateTilesBreak() {
            return get("block.deepslate_tiles.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateTilesFall() {
            return get("block.deepslate_tiles.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateTilesHit() {
            return get("block.deepslate_tiles.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateTilesPlace() {
            return get("block.deepslate_tiles.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDeepslateTilesStep() {
            return get("block.deepslate_tiles.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDripstoneBlockBreak() {
            return get("block.dripstone_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDripstoneBlockFall() {
            return get("block.dripstone_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDripstoneBlockHit() {
            return get("block.dripstone_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDripstoneBlockPlace() {
            return get("block.dripstone_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockDripstoneBlockStep() {
            return get("block.dripstone_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaBreak() {
            return get("block.flowering_azalea.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaFall() {
            return get("block.flowering_azalea.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaHit() {
            return get("block.flowering_azalea.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaPlace() {
            return get("block.flowering_azalea.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaStep() {
            return get("block.flowering_azalea.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHangingRootsBreak() {
            return get("block.hanging_roots.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHangingRootsFall() {
            return get("block.hanging_roots.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHangingRootsHit() {
            return get("block.hanging_roots.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHangingRootsPlace() {
            return get("block.hanging_roots.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockHangingRootsStep() {
            return get("block.hanging_roots.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLargeAmethystBudBreak() {
            return get("block.large_amethyst_bud.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockLargeAmethystBudPlace() {
            return get("block.large_amethyst_bud.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMediumAmethystBudBreak() {
            return get("block.medium_amethyst_bud.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMediumAmethystBudPlace() {
            return get("block.medium_amethyst_bud.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMossBreak() {
            return get("block.moss.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMossFall() {
            return get("block.moss.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMossHit() {
            return get("block.moss.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMossPlace() {
            return get("block.moss.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMossStep() {
            return get("block.moss.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMossCarpetBreak() {
            return get("block.moss_carpet.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMossCarpetFall() {
            return get("block.moss_carpet.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMossCarpetHit() {
            return get("block.moss_carpet.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMossCarpetPlace() {
            return get("block.moss_carpet.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockMossCarpetStep() {
            return get("block.moss_carpet.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneBreak() {
            return get("block.pointed_dripstone.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripLava() {
            return get("block.pointed_dripstone.drip_lava");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripLavaIntoCauldron() {
            return get("block.pointed_dripstone.drip_lava_into_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripWater() {
            return get("block.pointed_dripstone.drip_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripWaterIntoCauldron() {
            return get("block.pointed_dripstone.drip_water_into_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneFall() {
            return get("block.pointed_dripstone.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneHit() {
            return get("block.pointed_dripstone.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneLand() {
            return get("block.pointed_dripstone.land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPointedDripstonePlace() {
            return get("block.pointed_dripstone.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPointedDripstoneStep() {
            return get("block.pointed_dripstone.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateBreak() {
            return get("block.polished_deepslate.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateFall() {
            return get("block.polished_deepslate.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateHit() {
            return get("block.polished_deepslate.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPolishedDeepslatePlace() {
            return get("block.polished_deepslate.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateStep() {
            return get("block.polished_deepslate.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPowderSnowBreak() {
            return get("block.powder_snow.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPowderSnowFall() {
            return get("block.powder_snow.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPowderSnowHit() {
            return get("block.powder_snow.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPowderSnowPlace() {
            return get("block.powder_snow.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockPowderSnowStep() {
            return get("block.powder_snow.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRootedDirtBreak() {
            return get("block.rooted_dirt.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRootedDirtFall() {
            return get("block.rooted_dirt.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRootedDirtHit() {
            return get("block.rooted_dirt.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRootedDirtPlace() {
            return get("block.rooted_dirt.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockRootedDirtStep() {
            return get("block.rooted_dirt.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkSensorBreak() {
            return get("block.sculk_sensor.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkSensorClicking() {
            return get("block.sculk_sensor.clicking");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkSensorClickingStop() {
            return get("block.sculk_sensor.clicking_stop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkSensorFall() {
            return get("block.sculk_sensor.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkSensorHit() {
            return get("block.sculk_sensor.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkSensorPlace() {
            return get("block.sculk_sensor.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSculkSensorStep() {
            return get("block.sculk_sensor.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSmallAmethystBudBreak() {
            return get("block.small_amethyst_bud.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSmallAmethystBudPlace() {
            return get("block.small_amethyst_bud.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSmallDripleafBreak() {
            return get("block.small_dripleaf.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSmallDripleafFall() {
            return get("block.small_dripleaf.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSmallDripleafHit() {
            return get("block.small_dripleaf.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSmallDripleafPlace() {
            return get("block.small_dripleaf.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSmallDripleafStep() {
            return get("block.small_dripleaf.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSporeBlossomBreak() {
            return get("block.spore_blossom.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSporeBlossomFall() {
            return get("block.spore_blossom.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSporeBlossomHit() {
            return get("block.spore_blossom.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSporeBlossomPlace() {
            return get("block.spore_blossom.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSporeBlossomStep() {
            return get("block.spore_blossom.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockSweetBerryBushPickBerries() {
            return get("block.sweet_berry_bush.pick_berries");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTuffBreak() {
            return get("block.tuff.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTuffFall() {
            return get("block.tuff.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTuffHit() {
            return get("block.tuff.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTuffPlace() {
            return get("block.tuff.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockTuffStep() {
            return get("block.tuff.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVineBreak() {
            return get("block.vine.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVineFall() {
            return get("block.vine.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVineHit() {
            return get("block.vine.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blockVinePlace() {
            return get("block.vine.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAxolotlAttack() {
            return get("entity.axolotl.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAxolotlDeath() {
            return get("entity.axolotl.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAxolotlHurt() {
            return get("entity.axolotl.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAxolotlIdleAir() {
            return get("entity.axolotl.idle_air");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAxolotlIdleWater() {
            return get("entity.axolotl.idle_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAxolotlSplash() {
            return get("entity.axolotl.splash");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityAxolotlSwim() {
            return get("entity.axolotl.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGlowItemFrameAddItem() {
            return get("entity.glow_item_frame.add_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGlowItemFrameBreak() {
            return get("entity.glow_item_frame.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGlowItemFramePlace() {
            return get("entity.glow_item_frame.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGlowItemFrameRemoveItem() {
            return get("entity.glow_item_frame.remove_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGlowItemFrameRotateItem() {
            return get("entity.glow_item_frame.rotate_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGlowSquidAmbient() {
            return get("entity.glow_squid.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGlowSquidDeath() {
            return get("entity.glow_squid.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGlowSquidHurt() {
            return get("entity.glow_squid.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGlowSquidSquirt() {
            return get("entity.glow_squid.squirt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatAmbient() {
            return get("entity.goat.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatDeath() {
            return get("entity.goat.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatEat() {
            return get("entity.goat.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatHurt() {
            return get("entity.goat.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatLongJump() {
            return get("entity.goat.long_jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatMilk() {
            return get("entity.goat.milk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatPrepareRam() {
            return get("entity.goat.prepare_ram");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatRamImpact() {
            return get("entity.goat.ram_impact");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatScreamingAmbient() {
            return get("entity.goat.screaming.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatScreamingDeath() {
            return get("entity.goat.screaming.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatScreamingEat() {
            return get("entity.goat.screaming.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatScreamingHurt() {
            return get("entity.goat.screaming.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatScreamingLongJump() {
            return get("entity.goat.screaming.long_jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatScreamingMilk() {
            return get("entity.goat.screaming.milk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatScreamingPrepareRam() {
            return get("entity.goat.screaming.prepare_ram");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatScreamingRamImpact() {
            return get("entity.goat.screaming.ram_impact");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityGoatStep() {
            return get("entity.goat.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityMinecartInsideUnderwater() {
            return get("entity.minecart.inside.underwater");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entityPlayerHurtFreeze() {
            return get("entity.player.hurt_freeze");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> entitySkeletonConvertedToStray() {
            return get("entity.skeleton.converted_to_stray");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemAxeScrape() {
            return get("item.axe.scrape");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemAxeWaxOff() {
            return get("item.axe.wax_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBoneMealUse() {
            return get("item.bone_meal.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketEmptyAxolotl() {
            return get("item.bucket.empty_axolotl");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketEmptyPowderSnow() {
            return get("item.bucket.empty_powder_snow");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketFillAxolotl() {
            return get("item.bucket.fill_axolotl");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBucketFillPowderSnow() {
            return get("item.bucket.fill_powder_snow");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemDyeUse() {
            return get("item.dye.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemGlowInkSacUse() {
            return get("item.glow_ink_sac.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemHoneycombWaxOn() {
            return get("item.honeycomb.wax_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemInkSacUse() {
            return get("item.ink_sac.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemSpyglassStopUsing() {
            return get("item.spyglass.stop_using");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemSpyglassUse() {
            return get("item.spyglass.use");
        }

    }

    static class ParticlesImpl extends Minecraft1160PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> drippingDripstoneLava() {
            return get("dripping_dripstone_lava");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> drippingDripstoneWater() {
            return get("dripping_dripstone_water");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> dustColorTransition() {
            return get("dust_color_transition");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> electricSpark() {
            return get("electric_spark");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingDripstoneLava() {
            return get("falling_dripstone_lava");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingDripstoneWater() {
            return get("falling_dripstone_water");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingSporeBlossom() {
            return get("falling_spore_blossom");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> glow() {
            return get("glow");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> glowSquidInk() {
            return get("glow_squid_ink");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> light() {
            return Feature.Identity.unbound(Feature.Type.PARTICLE, Location.of("minecraft", "light"));
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> scrape() {
            return get("scrape");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> smallFlame() {
            return get("small_flame");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> snowflake() {
            return get("snowflake");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> sporeBlossomAir() {
            return get("spore_blossom_air");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> vibration() {
            return get("vibration");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> waxOff() {
            return get("wax_off");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> waxOn() {
            return get("wax_on");
        }

    }

    static class LootsImpl extends Minecraft1162PlatformImpl.LootsImpl implements Loots {

        public LootsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAmethystBlock() {
            return get("blocks/amethyst_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAmethystCluster() {
            return get("blocks/amethyst_cluster");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAzalea() {
            return get("blocks/azalea");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksAzaleaLeaves() {
            return get("blocks/azalea_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBigDripleaf() {
            return get("blocks/big_dripleaf");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBigDripleafStem() {
            return get("blocks/big_dripleaf_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackCandle() {
            return get("blocks/black_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlackCandleCake() {
            return get("blocks/black_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueCandle() {
            return get("blocks/blue_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBlueCandleCake() {
            return get("blocks/blue_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownCandle() {
            return get("blocks/brown_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBrownCandleCake() {
            return get("blocks/brown_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksBuddingAmethyst() {
            return get("blocks/budding_amethyst");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCalcite() {
            return get("blocks/calcite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCandle() {
            return get("blocks/candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCandleCake() {
            return get("blocks/candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCaveVines() {
            return get("blocks/cave_vines");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCaveVinesPlant() {
            return get("blocks/cave_vines_plant");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksChiseledDeepslate() {
            return get("blocks/chiseled_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCobbledDeepslate() {
            return get("blocks/cobbled_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCobbledDeepslateSlab() {
            return get("blocks/cobbled_deepslate_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCobbledDeepslateStairs() {
            return get("blocks/cobbled_deepslate_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCobbledDeepslateWall() {
            return get("blocks/cobbled_deepslate_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCopperBlock() {
            return get("blocks/copper_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCopperOre() {
            return get("blocks/copper_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrackedDeepslateBricks() {
            return get("blocks/cracked_deepslate_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCrackedDeepslateTiles() {
            return get("blocks/cracked_deepslate_tiles");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCutCopper() {
            return get("blocks/cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCutCopperSlab() {
            return get("blocks/cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCutCopperStairs() {
            return get("blocks/cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanCandle() {
            return get("blocks/cyan_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksCyanCandleCake() {
            return get("blocks/cyan_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslate() {
            return get("blocks/deepslate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateBrickSlab() {
            return get("blocks/deepslate_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateBrickStairs() {
            return get("blocks/deepslate_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateBrickWall() {
            return get("blocks/deepslate_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateBricks() {
            return get("blocks/deepslate_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateCoalOre() {
            return get("blocks/deepslate_coal_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateCopperOre() {
            return get("blocks/deepslate_copper_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateDiamondOre() {
            return get("blocks/deepslate_diamond_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateEmeraldOre() {
            return get("blocks/deepslate_emerald_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateGoldOre() {
            return get("blocks/deepslate_gold_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateIronOre() {
            return get("blocks/deepslate_iron_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateLapisOre() {
            return get("blocks/deepslate_lapis_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateRedstoneOre() {
            return get("blocks/deepslate_redstone_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateTileSlab() {
            return get("blocks/deepslate_tile_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateTileStairs() {
            return get("blocks/deepslate_tile_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateTileWall() {
            return get("blocks/deepslate_tile_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDeepslateTiles() {
            return get("blocks/deepslate_tiles");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksDripstoneBlock() {
            return get("blocks/dripstone_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedCopper() {
            return get("blocks/exposed_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedCutCopper() {
            return get("blocks/exposed_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedCutCopperSlab() {
            return get("blocks/exposed_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksExposedCutCopperStairs() {
            return get("blocks/exposed_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksFloweringAzalea() {
            return get("blocks/flowering_azalea");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksFloweringAzaleaLeaves() {
            return get("blocks/flowering_azalea_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGlowLichen() {
            return get("blocks/glow_lichen");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayCandle() {
            return get("blocks/gray_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGrayCandleCake() {
            return get("blocks/gray_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenCandle() {
            return get("blocks/green_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksGreenCandleCake() {
            return get("blocks/green_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksHangingRoots() {
            return get("blocks/hanging_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksInfestedDeepslate() {
            return get("blocks/infested_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLargeAmethystBud() {
            return get("blocks/large_amethyst_bud");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLavaCauldron() {
            return get("blocks/lava_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueCandle() {
            return get("blocks/light_blue_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightBlueCandleCake() {
            return get("blocks/light_blue_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayCandle() {
            return get("blocks/light_gray_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightGrayCandleCake() {
            return get("blocks/light_gray_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLightningRod() {
            return get("blocks/lightning_rod");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeCandle() {
            return get("blocks/lime_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksLimeCandleCake() {
            return get("blocks/lime_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaCandle() {
            return get("blocks/magenta_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMagentaCandleCake() {
            return get("blocks/magenta_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMediumAmethystBud() {
            return get("blocks/medium_amethyst_bud");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMossBlock() {
            return get("blocks/moss_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksMossCarpet() {
            return get("blocks/moss_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeCandle() {
            return get("blocks/orange_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOrangeCandleCake() {
            return get("blocks/orange_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedCopper() {
            return get("blocks/oxidized_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopper() {
            return get("blocks/oxidized_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopperSlab() {
            return get("blocks/oxidized_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopperStairs() {
            return get("blocks/oxidized_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkCandle() {
            return get("blocks/pink_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPinkCandleCake() {
            return get("blocks/pink_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPointedDripstone() {
            return get("blocks/pointed_dripstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedDeepslate() {
            return get("blocks/polished_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedDeepslateSlab() {
            return get("blocks/polished_deepslate_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedDeepslateStairs() {
            return get("blocks/polished_deepslate_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPolishedDeepslateWall() {
            return get("blocks/polished_deepslate_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedAzaleaBush() {
            return get("blocks/potted_azalea_bush");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPottedFloweringAzaleaBush() {
            return get("blocks/potted_flowering_azalea_bush");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPowderSnow() {
            return get("blocks/powder_snow");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPowderSnowCauldron() {
            return get("blocks/powder_snow_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleCandle() {
            return get("blocks/purple_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksPurpleCandleCake() {
            return get("blocks/purple_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRawCopperBlock() {
            return get("blocks/raw_copper_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRawGoldBlock() {
            return get("blocks/raw_gold_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRawIronBlock() {
            return get("blocks/raw_iron_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedCandle() {
            return get("blocks/red_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRedCandleCake() {
            return get("blocks/red_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksRootedDirt() {
            return get("blocks/rooted_dirt");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSculkSensor() {
            return get("blocks/sculk_sensor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmallAmethystBud() {
            return get("blocks/small_amethyst_bud");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmallDripleaf() {
            return get("blocks/small_dripleaf");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSmoothBasalt() {
            return get("blocks/smooth_basalt");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksSporeBlossom() {
            return get("blocks/spore_blossom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTintedGlass() {
            return get("blocks/tinted_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksTuff() {
            return get("blocks/tuff");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedCopperBlock() {
            return get("blocks/waxed_copper_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedCutCopper() {
            return get("blocks/waxed_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedCutCopperSlab() {
            return get("blocks/waxed_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedCutCopperStairs() {
            return get("blocks/waxed_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopper() {
            return get("blocks/waxed_exposed_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopper() {
            return get("blocks/waxed_exposed_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopperSlab() {
            return get("blocks/waxed_exposed_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopperStairs() {
            return get("blocks/waxed_exposed_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopper() {
            return get("blocks/waxed_oxidized_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopper() {
            return get("blocks/waxed_oxidized_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopperSlab() {
            return get("blocks/waxed_oxidized_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopperStairs() {
            return get("blocks/waxed_oxidized_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopper() {
            return get("blocks/waxed_weathered_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopper() {
            return get("blocks/waxed_weathered_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopperSlab() {
            return get("blocks/waxed_weathered_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopperStairs() {
            return get("blocks/waxed_weathered_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredCopper() {
            return get("blocks/weathered_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopper() {
            return get("blocks/weathered_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopperSlab() {
            return get("blocks/weathered_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopperStairs() {
            return get("blocks/weathered_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteCandle() {
            return get("blocks/white_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksWhiteCandleCake() {
            return get("blocks/white_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowCandle() {
            return get("blocks/yellow_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blocksYellowCandleCake() {
            return get("blocks/yellow_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesAxolotl() {
            return get("entities/axolotl");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesGlowSquid() {
            return get("entities/glow_squid");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> entitiesGoat() {
            return get("entities/goat");
        }

    }

    static class BiomesImpl extends Minecraft1160PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> dripstoneCaves() {
            return get("dripstone_caves");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> lushCaves() {
            return get("lush_caves");
        }

    }

    static class DecorationsImpl extends Minecraft1160PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> amethystGeode() {
            return get("amethyst_geode");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> caveVines() {
            return get("cave_vines");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> classicVinesCaveFeature() {
            return get("classic_vines_cave_feature");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> dripstoneCluster() {
            return get("dripstone_cluster");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> glowLichen() {
            return get("glow_lichen");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> largeDripstone() {
            return get("large_dripstone");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> lushCavesCeilingVegetation() {
            return get("lush_caves_ceiling_vegetation");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> lushCavesClay() {
            return get("lush_caves_clay");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> lushCavesVegetation() {
            return get("lush_caves_vegetation");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreClay() {
            return get("ore_clay");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreCopper() {
            return get("ore_copper");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreTuff() {
            return get("ore_tuff");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> pointedDripstone() {
            return get("pointed_dripstone");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> rootedAzaleaTree() {
            return get("rooted_azalea_tree");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> sporeBlossom() {
            return get("spore_blossom");
        }

    }

    static class CommandsImpl extends Minecraft1160PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> item() {
            return get("item");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> perf() {
            return get("perf");
        }

    }

    static class PropertiesImpl extends Minecraft1162PlatformImpl.PropertiesImpl implements Properties {

        public PropertiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailWaterlogged() {
            return getConstrained("activator_rail/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> amethystClusterFacing() {
            return getConstrained("amethyst_cluster/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> amethystClusterWaterlogged() {
            return getConstrained("amethyst_cluster/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> azaleaLeavesDistance() {
            return getConstrained("azalea_leaves/distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> azaleaLeavesPersistent() {
            return getConstrained("azalea_leaves/persistent");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafFacing() {
            return getConstrained("big_dripleaf/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafTilt() {
            return getConstrained("big_dripleaf/tilt");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafWaterlogged() {
            return getConstrained("big_dripleaf/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafStemFacing() {
            return getConstrained("big_dripleaf_stem/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafStemWaterlogged() {
            return getConstrained("big_dripleaf_stem/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleCandles() {
            return getConstrained("black_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleLit() {
            return getConstrained("black_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleWaterlogged() {
            return getConstrained("black_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleCakeLit() {
            return getConstrained("black_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleCandles() {
            return getConstrained("blue_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleLit() {
            return getConstrained("blue_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleWaterlogged() {
            return getConstrained("blue_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleCakeLit() {
            return getConstrained("blue_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleCandles() {
            return getConstrained("brown_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleLit() {
            return getConstrained("brown_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleWaterlogged() {
            return getConstrained("brown_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleCakeLit() {
            return getConstrained("brown_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> candleCandles() {
            return getConstrained("candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> candleLit() {
            return getConstrained("candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> candleWaterlogged() {
            return getConstrained("candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> candleCakeLit() {
            return getConstrained("candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> caveVinesAge() {
            return getConstrained("cave_vines/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> caveVinesBerries() {
            return getConstrained("cave_vines/berries");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> caveVinesPlantBerries() {
            return getConstrained("cave_vines_plant/berries");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateSlabType() {
            return getConstrained("cobbled_deepslate_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateSlabWaterlogged() {
            return getConstrained("cobbled_deepslate_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsFacing() {
            return getConstrained("cobbled_deepslate_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsHalf() {
            return getConstrained("cobbled_deepslate_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsShape() {
            return getConstrained("cobbled_deepslate_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsWaterlogged() {
            return getConstrained("cobbled_deepslate_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallEast() {
            return getConstrained("cobbled_deepslate_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallNorth() {
            return getConstrained("cobbled_deepslate_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallSouth() {
            return getConstrained("cobbled_deepslate_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallUp() {
            return getConstrained("cobbled_deepslate_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallWaterlogged() {
            return getConstrained("cobbled_deepslate_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallWest() {
            return getConstrained("cobbled_deepslate_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperSlabType() {
            return getConstrained("cut_copper_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperSlabWaterlogged() {
            return getConstrained("cut_copper_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsFacing() {
            return getConstrained("cut_copper_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsHalf() {
            return getConstrained("cut_copper_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsShape() {
            return getConstrained("cut_copper_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsWaterlogged() {
            return getConstrained("cut_copper_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleCandles() {
            return getConstrained("cyan_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleLit() {
            return getConstrained("cyan_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleWaterlogged() {
            return getConstrained("cyan_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleCakeLit() {
            return getConstrained("cyan_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateAxis() {
            return getConstrained("deepslate/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickSlabType() {
            return getConstrained("deepslate_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickSlabWaterlogged() {
            return getConstrained("deepslate_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsFacing() {
            return getConstrained("deepslate_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsHalf() {
            return getConstrained("deepslate_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsShape() {
            return getConstrained("deepslate_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsWaterlogged() {
            return getConstrained("deepslate_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallEast() {
            return getConstrained("deepslate_brick_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallNorth() {
            return getConstrained("deepslate_brick_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallSouth() {
            return getConstrained("deepslate_brick_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallUp() {
            return getConstrained("deepslate_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallWaterlogged() {
            return getConstrained("deepslate_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallWest() {
            return getConstrained("deepslate_brick_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateRedstoneOreLit() {
            return getConstrained("deepslate_redstone_ore/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileSlabType() {
            return getConstrained("deepslate_tile_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileSlabWaterlogged() {
            return getConstrained("deepslate_tile_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsFacing() {
            return getConstrained("deepslate_tile_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsHalf() {
            return getConstrained("deepslate_tile_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsShape() {
            return getConstrained("deepslate_tile_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsWaterlogged() {
            return getConstrained("deepslate_tile_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallEast() {
            return getConstrained("deepslate_tile_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallNorth() {
            return getConstrained("deepslate_tile_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallSouth() {
            return getConstrained("deepslate_tile_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallUp() {
            return getConstrained("deepslate_tile_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallWaterlogged() {
            return getConstrained("deepslate_tile_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallWest() {
            return getConstrained("deepslate_tile_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailWaterlogged() {
            return getConstrained("detector_rail/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperSlabType() {
            return getConstrained("exposed_cut_copper_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperSlabWaterlogged() {
            return getConstrained("exposed_cut_copper_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsFacing() {
            return getConstrained("exposed_cut_copper_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsHalf() {
            return getConstrained("exposed_cut_copper_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsShape() {
            return getConstrained("exposed_cut_copper_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsWaterlogged() {
            return getConstrained("exposed_cut_copper_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> floweringAzaleaLeavesDistance() {
            return getConstrained("flowering_azalea_leaves/distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> floweringAzaleaLeavesPersistent() {
            return getConstrained("flowering_azalea_leaves/persistent");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenDown() {
            return getConstrained("glow_lichen/down");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenEast() {
            return getConstrained("glow_lichen/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenNorth() {
            return getConstrained("glow_lichen/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenSouth() {
            return getConstrained("glow_lichen/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenUp() {
            return getConstrained("glow_lichen/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenWaterlogged() {
            return getConstrained("glow_lichen/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenWest() {
            return getConstrained("glow_lichen/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleCandles() {
            return getConstrained("gray_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleLit() {
            return getConstrained("gray_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleWaterlogged() {
            return getConstrained("gray_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleCakeLit() {
            return getConstrained("gray_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleCandles() {
            return getConstrained("green_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleLit() {
            return getConstrained("green_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleWaterlogged() {
            return getConstrained("green_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleCakeLit() {
            return getConstrained("green_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> hangingRootsWaterlogged() {
            return getConstrained("hanging_roots/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> infestedDeepslateAxis() {
            return getConstrained("infested_deepslate/axis");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> largeAmethystBudFacing() {
            return getConstrained("large_amethyst_bud/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> largeAmethystBudWaterlogged() {
            return getConstrained("large_amethyst_bud/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightLevel() {
            return getConstrained("light/level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightWaterlogged() {
            return getConstrained("light/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleCandles() {
            return getConstrained("light_blue_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleLit() {
            return getConstrained("light_blue_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleWaterlogged() {
            return getConstrained("light_blue_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleCakeLit() {
            return getConstrained("light_blue_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleCandles() {
            return getConstrained("light_gray_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleLit() {
            return getConstrained("light_gray_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleWaterlogged() {
            return getConstrained("light_gray_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleCakeLit() {
            return getConstrained("light_gray_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightningRodFacing() {
            return getConstrained("lightning_rod/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightningRodPowered() {
            return getConstrained("lightning_rod/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lightningRodWaterlogged() {
            return getConstrained("lightning_rod/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleCandles() {
            return getConstrained("lime_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleLit() {
            return getConstrained("lime_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleWaterlogged() {
            return getConstrained("lime_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleCakeLit() {
            return getConstrained("lime_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleCandles() {
            return getConstrained("magenta_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleLit() {
            return getConstrained("magenta_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleWaterlogged() {
            return getConstrained("magenta_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleCakeLit() {
            return getConstrained("magenta_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mediumAmethystBudFacing() {
            return getConstrained("medium_amethyst_bud/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mediumAmethystBudWaterlogged() {
            return getConstrained("medium_amethyst_bud/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleCandles() {
            return getConstrained("orange_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleLit() {
            return getConstrained("orange_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleWaterlogged() {
            return getConstrained("orange_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleCakeLit() {
            return getConstrained("orange_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperSlabType() {
            return getConstrained("oxidized_cut_copper_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperSlabWaterlogged() {
            return getConstrained("oxidized_cut_copper_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsFacing() {
            return getConstrained("oxidized_cut_copper_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsHalf() {
            return getConstrained("oxidized_cut_copper_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsShape() {
            return getConstrained("oxidized_cut_copper_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsWaterlogged() {
            return getConstrained("oxidized_cut_copper_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleCandles() {
            return getConstrained("pink_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleLit() {
            return getConstrained("pink_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleWaterlogged() {
            return getConstrained("pink_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleCakeLit() {
            return getConstrained("pink_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pointedDripstoneThickness() {
            return getConstrained("pointed_dripstone/thickness");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pointedDripstoneVerticalDirection() {
            return getConstrained("pointed_dripstone/vertical_direction");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> pointedDripstoneWaterlogged() {
            return getConstrained("pointed_dripstone/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateSlabType() {
            return getConstrained("polished_deepslate_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateSlabWaterlogged() {
            return getConstrained("polished_deepslate_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsFacing() {
            return getConstrained("polished_deepslate_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsHalf() {
            return getConstrained("polished_deepslate_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsShape() {
            return getConstrained("polished_deepslate_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsWaterlogged() {
            return getConstrained("polished_deepslate_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallEast() {
            return getConstrained("polished_deepslate_wall/east");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallNorth() {
            return getConstrained("polished_deepslate_wall/north");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallSouth() {
            return getConstrained("polished_deepslate_wall/south");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallUp() {
            return getConstrained("polished_deepslate_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallWaterlogged() {
            return getConstrained("polished_deepslate_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallWest() {
            return getConstrained("polished_deepslate_wall/west");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> powderSnowCauldronLevel() {
            return getConstrained("powder_snow_cauldron/level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailWaterlogged() {
            return getConstrained("powered_rail/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleCandles() {
            return getConstrained("purple_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleLit() {
            return getConstrained("purple_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleWaterlogged() {
            return getConstrained("purple_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleCakeLit() {
            return getConstrained("purple_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> railWaterlogged() {
            return getConstrained("rail/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleCandles() {
            return getConstrained("red_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleLit() {
            return getConstrained("red_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleWaterlogged() {
            return getConstrained("red_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleCakeLit() {
            return getConstrained("red_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorPower() {
            return getConstrained("sculk_sensor/power");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorSculkSensorPhase() {
            return getConstrained("sculk_sensor/sculk_sensor_phase");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorWaterlogged() {
            return getConstrained("sculk_sensor/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smallAmethystBudFacing() {
            return getConstrained("small_amethyst_bud/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smallAmethystBudWaterlogged() {
            return getConstrained("small_amethyst_bud/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smallDripleafFacing() {
            return getConstrained("small_dripleaf/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smallDripleafHalf() {
            return getConstrained("small_dripleaf/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smallDripleafWaterlogged() {
            return getConstrained("small_dripleaf/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waterCauldronLevel() {
            return getConstrained("water_cauldron/level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperSlabType() {
            return getConstrained("waxed_cut_copper_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperSlabWaterlogged() {
            return getConstrained("waxed_cut_copper_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsFacing() {
            return getConstrained("waxed_cut_copper_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsHalf() {
            return getConstrained("waxed_cut_copper_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsShape() {
            return getConstrained("waxed_cut_copper_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsWaterlogged() {
            return getConstrained("waxed_cut_copper_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperSlabType() {
            return getConstrained("waxed_exposed_cut_copper_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperSlabWaterlogged() {
            return getConstrained("waxed_exposed_cut_copper_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsFacing() {
            return getConstrained("waxed_exposed_cut_copper_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsHalf() {
            return getConstrained("waxed_exposed_cut_copper_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsShape() {
            return getConstrained("waxed_exposed_cut_copper_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsWaterlogged() {
            return getConstrained("waxed_exposed_cut_copper_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperSlabType() {
            return getConstrained("waxed_oxidized_cut_copper_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperSlabWaterlogged() {
            return getConstrained("waxed_oxidized_cut_copper_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsFacing() {
            return getConstrained("waxed_oxidized_cut_copper_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsHalf() {
            return getConstrained("waxed_oxidized_cut_copper_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsShape() {
            return getConstrained("waxed_oxidized_cut_copper_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsWaterlogged() {
            return getConstrained("waxed_oxidized_cut_copper_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperSlabType() {
            return getConstrained("waxed_weathered_cut_copper_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperSlabWaterlogged() {
            return getConstrained("waxed_weathered_cut_copper_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsFacing() {
            return getConstrained("waxed_weathered_cut_copper_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsHalf() {
            return getConstrained("waxed_weathered_cut_copper_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsShape() {
            return getConstrained("waxed_weathered_cut_copper_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsWaterlogged() {
            return getConstrained("waxed_weathered_cut_copper_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperSlabType() {
            return getConstrained("weathered_cut_copper_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperSlabWaterlogged() {
            return getConstrained("weathered_cut_copper_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsFacing() {
            return getConstrained("weathered_cut_copper_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsHalf() {
            return getConstrained("weathered_cut_copper_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsShape() {
            return getConstrained("weathered_cut_copper_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsWaterlogged() {
            return getConstrained("weathered_cut_copper_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleCandles() {
            return getConstrained("white_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleLit() {
            return getConstrained("white_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleWaterlogged() {
            return getConstrained("white_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleCakeLit() {
            return getConstrained("white_candle_cake/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleCandles() {
            return getConstrained("yellow_candle/candles");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleLit() {
            return getConstrained("yellow_candle/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleWaterlogged() {
            return getConstrained("yellow_candle/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleCakeLit() {
            return getConstrained("yellow_candle_cake/lit");
        }

    }

    static class ShadersImpl extends Minecraft1160PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> blitScreen() {
            return get("shaders/core/blit_screen");
        }

        @Override
        public @Nullable Resource<Shader> block() {
            return get("shaders/core/block");
        }

        @Override
        public @Nullable Resource<Shader> newEntity() {
            return get("shaders/core/new_entity");
        }

        @Override
        public @Nullable Resource<Shader> particle() {
            return get("shaders/core/particle");
        }

        @Override
        public @Nullable Resource<Shader> position() {
            return get("shaders/core/position");
        }

        @Override
        public @Nullable Resource<Shader> positionColor() {
            return get("shaders/core/position_color");
        }

        @Override
        public @Nullable Resource<Shader> positionColorLightmap() {
            return get("shaders/core/position_color_lightmap");
        }

        @Override
        public @Nullable Resource<Shader> positionColorNormal() {
            return get("shaders/core/position_color_normal");
        }

        @Override
        public @Nullable Resource<Shader> positionColorTex() {
            return get("shaders/core/position_color_tex");
        }

        @Override
        public @Nullable Resource<Shader> positionColorTexLightmap() {
            return get("shaders/core/position_color_tex_lightmap");
        }

        @Override
        public @Nullable Resource<Shader> positionTex() {
            return get("shaders/core/position_tex");
        }

        @Override
        public @Nullable Resource<Shader> positionTexColor() {
            return get("shaders/core/position_tex_color");
        }

        @Override
        public @Nullable Resource<Shader> positionTexColorNormal() {
            return get("shaders/core/position_tex_color_normal");
        }

        @Override
        public @Nullable Resource<Shader> positionTexLightmapColor() {
            return get("shaders/core/position_tex_lightmap_color");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeArmorCutoutNoCull() {
            return get("shaders/core/rendertype_armor_cutout_no_cull");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeArmorEntityGlint() {
            return get("shaders/core/rendertype_armor_entity_glint");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeArmorGlint() {
            return get("shaders/core/rendertype_armor_glint");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeBeaconBeam() {
            return get("shaders/core/rendertype_beacon_beam");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeCrumbling() {
            return get("shaders/core/rendertype_crumbling");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeCutout() {
            return get("shaders/core/rendertype_cutout");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeCutoutMipped() {
            return get("shaders/core/rendertype_cutout_mipped");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEndGateway() {
            return get("shaders/core/rendertype_end_gateway");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEndPortal() {
            return get("shaders/core/rendertype_end_portal");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEnergySwirl() {
            return get("shaders/core/rendertype_energy_swirl");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntityAlpha() {
            return get("shaders/core/rendertype_entity_alpha");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntityCutout() {
            return get("shaders/core/rendertype_entity_cutout");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntityCutoutNoCull() {
            return get("shaders/core/rendertype_entity_cutout_no_cull");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntityCutoutNoCullZOffset() {
            return get("shaders/core/rendertype_entity_cutout_no_cull_z_offset");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntityDecal() {
            return get("shaders/core/rendertype_entity_decal");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntityGlint() {
            return get("shaders/core/rendertype_entity_glint");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntityGlintDirect() {
            return get("shaders/core/rendertype_entity_glint_direct");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntityNoOutline() {
            return get("shaders/core/rendertype_entity_no_outline");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntityShadow() {
            return get("shaders/core/rendertype_entity_shadow");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntitySmoothCutout() {
            return get("shaders/core/rendertype_entity_smooth_cutout");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntitySolid() {
            return get("shaders/core/rendertype_entity_solid");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntityTranslucent() {
            return get("shaders/core/rendertype_entity_translucent");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEntityTranslucentCull() {
            return get("shaders/core/rendertype_entity_translucent_cull");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeEyes() {
            return get("shaders/core/rendertype_eyes");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeGlint() {
            return get("shaders/core/rendertype_glint");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeGlintDirect() {
            return get("shaders/core/rendertype_glint_direct");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeGlintTranslucent() {
            return get("shaders/core/rendertype_glint_translucent");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeItemEntityTranslucentCull() {
            return get("shaders/core/rendertype_item_entity_translucent_cull");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeLeash() {
            return get("shaders/core/rendertype_leash");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeLightning() {
            return get("shaders/core/rendertype_lightning");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeLines() {
            return get("shaders/core/rendertype_lines");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeOutline() {
            return get("shaders/core/rendertype_outline");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeSolid() {
            return get("shaders/core/rendertype_solid");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeText() {
            return get("shaders/core/rendertype_text");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeTextIntensity() {
            return get("shaders/core/rendertype_text_intensity");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeTextIntensitySeeThrough() {
            return get("shaders/core/rendertype_text_intensity_see_through");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeTextSeeThrough() {
            return get("shaders/core/rendertype_text_see_through");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeTranslucent() {
            return get("shaders/core/rendertype_translucent");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeTranslucentMovingBlock() {
            return get("shaders/core/rendertype_translucent_moving_block");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeTranslucentNoCrumbling() {
            return get("shaders/core/rendertype_translucent_no_crumbling");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeTripwire() {
            return get("shaders/core/rendertype_tripwire");
        }

        @Override
        public @Nullable Resource<Shader> rendertypeWaterMask() {
            return get("shaders/core/rendertype_water_mask");
        }

    }

    static class ImagesImpl extends Minecraft1164PlatformImpl.ImagesImpl implements Images {

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> blockAmethystBlock() {
            return get("textures/block/amethyst_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockAmethystCluster() {
            return get("textures/block/amethyst_cluster.png");
        }

        @Override
        public @Nullable Resource<Image> blockAzaleaLeaves() {
            return get("textures/block/azalea_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blockAzaleaPlant() {
            return get("textures/block/azalea_plant.png");
        }

        @Override
        public @Nullable Resource<Image> blockAzaleaSide() {
            return get("textures/block/azalea_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockAzaleaTop() {
            return get("textures/block/azalea_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBigDripleafSide() {
            return get("textures/block/big_dripleaf_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockBigDripleafStem() {
            return get("textures/block/big_dripleaf_stem.png");
        }

        @Override
        public @Nullable Resource<Image> blockBigDripleafTip() {
            return get("textures/block/big_dripleaf_tip.png");
        }

        @Override
        public @Nullable Resource<Image> blockBigDripleafTop() {
            return get("textures/block/big_dripleaf_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlackCandle() {
            return get("textures/block/black_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlackCandleLit() {
            return get("textures/block/black_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlueCandle() {
            return get("textures/block/blue_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockBlueCandleLit() {
            return get("textures/block/blue_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrownCandle() {
            return get("textures/block/brown_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockBrownCandleLit() {
            return get("textures/block/brown_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockBuddingAmethyst() {
            return get("textures/block/budding_amethyst.png");
        }

        @Override
        public @Nullable Resource<Image> blockCalcite() {
            return get("textures/block/calcite.png");
        }

        @Override
        public @Nullable Resource<Image> blockCandle() {
            return get("textures/block/candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockCandleLit() {
            return get("textures/block/candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockCaveVines() {
            return get("textures/block/cave_vines.png");
        }

        @Override
        public @Nullable Resource<Image> blockCaveVinesLit() {
            return get("textures/block/cave_vines_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockCaveVinesPlant() {
            return get("textures/block/cave_vines_plant.png");
        }

        @Override
        public @Nullable Resource<Image> blockCaveVinesPlantLit() {
            return get("textures/block/cave_vines_plant_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockChiseledDeepslate() {
            return get("textures/block/chiseled_deepslate.png");
        }

        @Override
        public @Nullable Resource<Image> blockCobbledDeepslate() {
            return get("textures/block/cobbled_deepslate.png");
        }

        @Override
        public @Nullable Resource<Image> blockCopperBlock() {
            return get("textures/block/copper_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockCopperOre() {
            return get("textures/block/copper_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrackedDeepslateBricks() {
            return get("textures/block/cracked_deepslate_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockCrackedDeepslateTiles() {
            return get("textures/block/cracked_deepslate_tiles.png");
        }

        @Override
        public @Nullable Resource<Image> blockCutCopper() {
            return get("textures/block/cut_copper.png");
        }

        @Override
        public @Nullable Resource<Image> blockCyanCandle() {
            return get("textures/block/cyan_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockCyanCandleLit() {
            return get("textures/block/cyan_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeepslate() {
            return get("textures/block/deepslate.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeepslateBricks() {
            return get("textures/block/deepslate_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeepslateCoalOre() {
            return get("textures/block/deepslate_coal_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeepslateCopperOre() {
            return get("textures/block/deepslate_copper_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeepslateDiamondOre() {
            return get("textures/block/deepslate_diamond_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeepslateEmeraldOre() {
            return get("textures/block/deepslate_emerald_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeepslateGoldOre() {
            return get("textures/block/deepslate_gold_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeepslateIronOre() {
            return get("textures/block/deepslate_iron_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeepslateLapisOre() {
            return get("textures/block/deepslate_lapis_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeepslateRedstoneOre() {
            return get("textures/block/deepslate_redstone_ore.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeepslateTiles() {
            return get("textures/block/deepslate_tiles.png");
        }

        @Override
        public @Nullable Resource<Image> blockDeepslateTop() {
            return get("textures/block/deepslate_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockDirtPathSide() {
            return get("textures/block/dirt_path_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockDirtPathTop() {
            return get("textures/block/dirt_path_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockDripstoneBlock() {
            return get("textures/block/dripstone_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockExposedCopper() {
            return get("textures/block/exposed_copper.png");
        }

        @Override
        public @Nullable Resource<Image> blockExposedCutCopper() {
            return get("textures/block/exposed_cut_copper.png");
        }

        @Override
        public @Nullable Resource<Image> blockFloweringAzaleaLeaves() {
            return get("textures/block/flowering_azalea_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> blockFloweringAzaleaSide() {
            return get("textures/block/flowering_azalea_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockFloweringAzaleaTop() {
            return get("textures/block/flowering_azalea_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockGlowItemFrame() {
            return get("textures/block/glow_item_frame.png");
        }

        @Override
        public @Nullable Resource<Image> blockGlowLichen() {
            return get("textures/block/glow_lichen.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrayCandle() {
            return get("textures/block/gray_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockGrayCandleLit() {
            return get("textures/block/gray_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockGreenCandle() {
            return get("textures/block/green_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockGreenCandleLit() {
            return get("textures/block/green_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockHangingRoots() {
            return get("textures/block/hanging_roots.png");
        }

        @Override
        public @Nullable Resource<Image> blockLargeAmethystBud() {
            return get("textures/block/large_amethyst_bud.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueCandle() {
            return get("textures/block/light_blue_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightBlueCandleLit() {
            return get("textures/block/light_blue_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayCandle() {
            return get("textures/block/light_gray_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightGrayCandleLit() {
            return get("textures/block/light_gray_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightningRod() {
            return get("textures/block/lightning_rod.png");
        }

        @Override
        public @Nullable Resource<Image> blockLightningRodOn() {
            return get("textures/block/lightning_rod_on.png");
        }

        @Override
        public @Nullable Resource<Image> blockLimeCandle() {
            return get("textures/block/lime_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockLimeCandleLit() {
            return get("textures/block/lime_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockMagentaCandle() {
            return get("textures/block/magenta_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockMagentaCandleLit() {
            return get("textures/block/magenta_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockMediumAmethystBud() {
            return get("textures/block/medium_amethyst_bud.png");
        }

        @Override
        public @Nullable Resource<Image> blockMossBlock() {
            return get("textures/block/moss_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockOrangeCandle() {
            return get("textures/block/orange_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockOrangeCandleLit() {
            return get("textures/block/orange_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedCopper() {
            return get("textures/block/oxidized_copper.png");
        }

        @Override
        public @Nullable Resource<Image> blockOxidizedCutCopper() {
            return get("textures/block/oxidized_cut_copper.png");
        }

        @Override
        public @Nullable Resource<Image> blockPinkCandle() {
            return get("textures/block/pink_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockPinkCandleLit() {
            return get("textures/block/pink_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockPointedDripstoneDownBase() {
            return get("textures/block/pointed_dripstone_down_base.png");
        }

        @Override
        public @Nullable Resource<Image> blockPointedDripstoneDownFrustum() {
            return get("textures/block/pointed_dripstone_down_frustum.png");
        }

        @Override
        public @Nullable Resource<Image> blockPointedDripstoneDownMiddle() {
            return get("textures/block/pointed_dripstone_down_middle.png");
        }

        @Override
        public @Nullable Resource<Image> blockPointedDripstoneDownTip() {
            return get("textures/block/pointed_dripstone_down_tip.png");
        }

        @Override
        public @Nullable Resource<Image> blockPointedDripstoneDownTipMerge() {
            return get("textures/block/pointed_dripstone_down_tip_merge.png");
        }

        @Override
        public @Nullable Resource<Image> blockPointedDripstoneUpBase() {
            return get("textures/block/pointed_dripstone_up_base.png");
        }

        @Override
        public @Nullable Resource<Image> blockPointedDripstoneUpFrustum() {
            return get("textures/block/pointed_dripstone_up_frustum.png");
        }

        @Override
        public @Nullable Resource<Image> blockPointedDripstoneUpMiddle() {
            return get("textures/block/pointed_dripstone_up_middle.png");
        }

        @Override
        public @Nullable Resource<Image> blockPointedDripstoneUpTip() {
            return get("textures/block/pointed_dripstone_up_tip.png");
        }

        @Override
        public @Nullable Resource<Image> blockPointedDripstoneUpTipMerge() {
            return get("textures/block/pointed_dripstone_up_tip_merge.png");
        }

        @Override
        public @Nullable Resource<Image> blockPolishedDeepslate() {
            return get("textures/block/polished_deepslate.png");
        }

        @Override
        public @Nullable Resource<Image> blockPottedAzaleaBushPlant() {
            return get("textures/block/potted_azalea_bush_plant.png");
        }

        @Override
        public @Nullable Resource<Image> blockPottedAzaleaBushSide() {
            return get("textures/block/potted_azalea_bush_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockPottedAzaleaBushTop() {
            return get("textures/block/potted_azalea_bush_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockPottedFloweringAzaleaBushPlant() {
            return get("textures/block/potted_flowering_azalea_bush_plant.png");
        }

        @Override
        public @Nullable Resource<Image> blockPottedFloweringAzaleaBushSide() {
            return get("textures/block/potted_flowering_azalea_bush_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockPottedFloweringAzaleaBushTop() {
            return get("textures/block/potted_flowering_azalea_bush_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockPowderSnow() {
            return get("textures/block/powder_snow.png");
        }

        @Override
        public @Nullable Resource<Image> blockPurpleCandle() {
            return get("textures/block/purple_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockPurpleCandleLit() {
            return get("textures/block/purple_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockRawCopperBlock() {
            return get("textures/block/raw_copper_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockRawGoldBlock() {
            return get("textures/block/raw_gold_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockRawIronBlock() {
            return get("textures/block/raw_iron_block.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedCandle() {
            return get("textures/block/red_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockRedCandleLit() {
            return get("textures/block/red_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockRootedDirt() {
            return get("textures/block/rooted_dirt.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkSensorBottom() {
            return get("textures/block/sculk_sensor_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkSensorSide() {
            return get("textures/block/sculk_sensor_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkSensorTendrilActive() {
            return get("textures/block/sculk_sensor_tendril_active.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkSensorTendrilInactive() {
            return get("textures/block/sculk_sensor_tendril_inactive.png");
        }

        @Override
        public @Nullable Resource<Image> blockSculkSensorTop() {
            return get("textures/block/sculk_sensor_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmallAmethystBud() {
            return get("textures/block/small_amethyst_bud.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmallDripleafSide() {
            return get("textures/block/small_dripleaf_side.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmallDripleafStemBottom() {
            return get("textures/block/small_dripleaf_stem_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmallDripleafStemTop() {
            return get("textures/block/small_dripleaf_stem_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmallDripleafTop() {
            return get("textures/block/small_dripleaf_top.png");
        }

        @Override
        public @Nullable Resource<Image> blockSmoothBasalt() {
            return get("textures/block/smooth_basalt.png");
        }

        @Override
        public @Nullable Resource<Image> blockSporeBlossom() {
            return get("textures/block/spore_blossom.png");
        }

        @Override
        public @Nullable Resource<Image> blockSporeBlossomBase() {
            return get("textures/block/spore_blossom_base.png");
        }

        @Override
        public @Nullable Resource<Image> blockTintedGlass() {
            return get("textures/block/tinted_glass.png");
        }

        @Override
        public @Nullable Resource<Image> blockTuff() {
            return get("textures/block/tuff.png");
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredCopper() {
            return get("textures/block/weathered_copper.png");
        }

        @Override
        public @Nullable Resource<Image> blockWeatheredCutCopper() {
            return get("textures/block/weathered_cut_copper.png");
        }

        @Override
        public @Nullable Resource<Image> blockWhiteCandle() {
            return get("textures/block/white_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockWhiteCandleLit() {
            return get("textures/block/white_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blockYellowCandle() {
            return get("textures/block/yellow_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blockYellowCandleLit() {
            return get("textures/block/yellow_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> entityAxolotlAxolotlBlue() {
            return get("textures/entity/axolotl/axolotl_blue.png");
        }

        @Override
        public @Nullable Resource<Image> entityAxolotlAxolotlCyan() {
            return get("textures/entity/axolotl/axolotl_cyan.png");
        }

        @Override
        public @Nullable Resource<Image> entityAxolotlAxolotlGold() {
            return get("textures/entity/axolotl/axolotl_gold.png");
        }

        @Override
        public @Nullable Resource<Image> entityAxolotlAxolotlLucy() {
            return get("textures/entity/axolotl/axolotl_lucy.png");
        }

        @Override
        public @Nullable Resource<Image> entityAxolotlAxolotlWild() {
            return get("textures/entity/axolotl/axolotl_wild.png");
        }

        @Override
        public @Nullable Resource<Image> entityGoatGoat() {
            return get("textures/entity/goat/goat.png");
        }

        @Override
        public @Nullable Resource<Image> entitySquidGlowSquid() {
            return get("textures/entity/squid/glow_squid.png");
        }

        @Override
        public @Nullable Resource<Image> entitySquidSquid() {
            return get("textures/entity/squid/squid.png");
        }

        @Override
        public @Nullable Resource<Image> guiContainerBundle() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> itemAmethystShard() {
            return get("textures/item/amethyst_shard.png");
        }

        @Override
        public @Nullable Resource<Image> itemAxolotlBucket() {
            return get("textures/item/axolotl_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemBlackCandle() {
            return get("textures/item/black_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemBlueCandle() {
            return get("textures/item/blue_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemBrownCandle() {
            return get("textures/item/brown_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemBundle() {
            return get("textures/item/bundle.png");
        }

        @Override
        public @Nullable Resource<Image> itemBundleFilled() {
            return get("textures/item/bundle_filled.png");
        }

        @Override
        public @Nullable Resource<Image> itemCandle() {
            return get("textures/item/candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemCopperIngot() {
            return get("textures/item/copper_ingot.png");
        }

        @Override
        public @Nullable Resource<Image> itemCyanCandle() {
            return get("textures/item/cyan_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemGlowBerries() {
            return get("textures/item/glow_berries.png");
        }

        @Override
        public @Nullable Resource<Image> itemGlowInkSac() {
            return get("textures/item/glow_ink_sac.png");
        }

        @Override
        public @Nullable Resource<Image> itemGlowItemFrame() {
            return get("textures/item/glow_item_frame.png");
        }

        @Override
        public @Nullable Resource<Image> itemGrayCandle() {
            return get("textures/item/gray_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemGreenCandle() {
            return get("textures/item/green_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight() {
            return get("textures/item/light.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight00() {
            return get("textures/item/light_00.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight01() {
            return get("textures/item/light_01.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight02() {
            return get("textures/item/light_02.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight03() {
            return get("textures/item/light_03.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight04() {
            return get("textures/item/light_04.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight05() {
            return get("textures/item/light_05.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight06() {
            return get("textures/item/light_06.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight07() {
            return get("textures/item/light_07.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight08() {
            return get("textures/item/light_08.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight09() {
            return get("textures/item/light_09.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight10() {
            return get("textures/item/light_10.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight11() {
            return get("textures/item/light_11.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight12() {
            return get("textures/item/light_12.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight13() {
            return get("textures/item/light_13.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight14() {
            return get("textures/item/light_14.png");
        }

        @Override
        public @Nullable Resource<Image> itemLight15() {
            return get("textures/item/light_15.png");
        }

        @Override
        public @Nullable Resource<Image> itemLightBlueCandle() {
            return get("textures/item/light_blue_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemLightGrayCandle() {
            return get("textures/item/light_gray_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemLimeCandle() {
            return get("textures/item/lime_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemMagentaCandle() {
            return get("textures/item/magenta_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemOrangeCandle() {
            return get("textures/item/orange_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemPinkCandle() {
            return get("textures/item/pink_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemPointedDripstone() {
            return get("textures/item/pointed_dripstone.png");
        }

        @Override
        public @Nullable Resource<Image> itemPowderSnowBucket() {
            return get("textures/item/powder_snow_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> itemPurpleCandle() {
            return get("textures/item/purple_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemRawCopper() {
            return get("textures/item/raw_copper.png");
        }

        @Override
        public @Nullable Resource<Image> itemRawGold() {
            return get("textures/item/raw_gold.png");
        }

        @Override
        public @Nullable Resource<Image> itemRawIron() {
            return get("textures/item/raw_iron.png");
        }

        @Override
        public @Nullable Resource<Image> itemRedCandle() {
            return get("textures/item/red_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemSpyglass() {
            return get("textures/item/spyglass.png");
        }

        @Override
        public @Nullable Resource<Image> itemSpyglassModel() {
            return get("textures/item/spyglass_model.png");
        }

        @Override
        public @Nullable Resource<Image> itemWhiteCandle() {
            return get("textures/item/white_candle.png");
        }

        @Override
        public @Nullable Resource<Image> itemYellowCandle() {
            return get("textures/item/yellow_candle.png");
        }

        @Override
        public @Nullable Resource<Image> miscPowderSnowOutline() {
            return get("textures/misc/powder_snow_outline.png");
        }

        @Override
        public @Nullable Resource<Image> miscSpyglassScope() {
            return get("textures/misc/spyglass_scope.png");
        }

        @Override
        public @Nullable Resource<Image> miscWhite() {
            return get("textures/misc/white.png");
        }

        @Override
        public @Nullable Resource<Image> particleGlow() {
            return get("textures/particle/glow.png");
        }

        @Override
        public @Nullable Resource<Image> particleVibration() {
            return get("textures/particle/vibration.png");
        }

    }

    static class ModelsImpl extends Minecraft1162PlatformImpl.ModelsImpl implements Models {

        public ModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> blockAmethystBlock() {
            return get("models/block/amethyst_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockAmethystCluster() {
            return get("models/block/amethyst_cluster.json");
        }

        @Override
        public @Nullable Resource<Model> blockAzalea() {
            return get("models/block/azalea.json");
        }

        @Override
        public @Nullable Resource<Model> blockAzaleaLeaves() {
            return get("models/block/azalea_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> blockBigDripleaf() {
            return get("models/block/big_dripleaf.json");
        }

        @Override
        public @Nullable Resource<Model> blockBigDripleafFullTilt() {
            return get("models/block/big_dripleaf_full_tilt.json");
        }

        @Override
        public @Nullable Resource<Model> blockBigDripleafPartialTilt() {
            return get("models/block/big_dripleaf_partial_tilt.json");
        }

        @Override
        public @Nullable Resource<Model> blockBigDripleafStem() {
            return get("models/block/big_dripleaf_stem.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackCandleCake() {
            return get("models/block/black_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackCandleCakeLit() {
            return get("models/block/black_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackCandleFourCandles() {
            return get("models/block/black_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackCandleFourCandlesLit() {
            return get("models/block/black_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackCandleOneCandle() {
            return get("models/block/black_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackCandleOneCandleLit() {
            return get("models/block/black_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackCandleThreeCandles() {
            return get("models/block/black_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackCandleThreeCandlesLit() {
            return get("models/block/black_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackCandleTwoCandles() {
            return get("models/block/black_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlackCandleTwoCandlesLit() {
            return get("models/block/black_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueCandleCake() {
            return get("models/block/blue_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueCandleCakeLit() {
            return get("models/block/blue_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueCandleFourCandles() {
            return get("models/block/blue_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueCandleFourCandlesLit() {
            return get("models/block/blue_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueCandleOneCandle() {
            return get("models/block/blue_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueCandleOneCandleLit() {
            return get("models/block/blue_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueCandleThreeCandles() {
            return get("models/block/blue_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueCandleThreeCandlesLit() {
            return get("models/block/blue_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueCandleTwoCandles() {
            return get("models/block/blue_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockBlueCandleTwoCandlesLit() {
            return get("models/block/blue_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownCandleCake() {
            return get("models/block/brown_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownCandleCakeLit() {
            return get("models/block/brown_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownCandleFourCandles() {
            return get("models/block/brown_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownCandleFourCandlesLit() {
            return get("models/block/brown_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownCandleOneCandle() {
            return get("models/block/brown_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownCandleOneCandleLit() {
            return get("models/block/brown_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownCandleThreeCandles() {
            return get("models/block/brown_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownCandleThreeCandlesLit() {
            return get("models/block/brown_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownCandleTwoCandles() {
            return get("models/block/brown_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockBrownCandleTwoCandlesLit() {
            return get("models/block/brown_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockBuddingAmethyst() {
            return get("models/block/budding_amethyst.json");
        }

        @Override
        public @Nullable Resource<Model> blockCalcite() {
            return get("models/block/calcite.json");
        }

        @Override
        public @Nullable Resource<Model> blockCandleCake() {
            return get("models/block/candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockCandleCakeLit() {
            return get("models/block/candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockCandleFourCandles() {
            return get("models/block/candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockCandleFourCandlesLit() {
            return get("models/block/candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockCandleOneCandle() {
            return get("models/block/candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockCandleOneCandleLit() {
            return get("models/block/candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockCandleThreeCandles() {
            return get("models/block/candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockCandleThreeCandlesLit() {
            return get("models/block/candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockCandleTwoCandles() {
            return get("models/block/candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockCandleTwoCandlesLit() {
            return get("models/block/candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockCaveVines() {
            return get("models/block/cave_vines.json");
        }

        @Override
        public @Nullable Resource<Model> blockCaveVinesLit() {
            return get("models/block/cave_vines_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockCaveVinesPlant() {
            return get("models/block/cave_vines_plant.json");
        }

        @Override
        public @Nullable Resource<Model> blockCaveVinesPlantLit() {
            return get("models/block/cave_vines_plant_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockChiseledDeepslate() {
            return get("models/block/chiseled_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobbledDeepslate() {
            return get("models/block/cobbled_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobbledDeepslateSlab() {
            return get("models/block/cobbled_deepslate_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobbledDeepslateSlabTop() {
            return get("models/block/cobbled_deepslate_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobbledDeepslateStairs() {
            return get("models/block/cobbled_deepslate_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobbledDeepslateStairsInner() {
            return get("models/block/cobbled_deepslate_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobbledDeepslateStairsOuter() {
            return get("models/block/cobbled_deepslate_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobbledDeepslateWallInventory() {
            return get("models/block/cobbled_deepslate_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobbledDeepslateWallPost() {
            return get("models/block/cobbled_deepslate_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobbledDeepslateWallSide() {
            return get("models/block/cobbled_deepslate_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockCobbledDeepslateWallSideTall() {
            return get("models/block/cobbled_deepslate_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperBlock() {
            return get("models/block/copper_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockCopperOre() {
            return get("models/block/copper_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrackedDeepslateBricks() {
            return get("models/block/cracked_deepslate_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockCrackedDeepslateTiles() {
            return get("models/block/cracked_deepslate_tiles.json");
        }

        @Override
        public @Nullable Resource<Model> blockCubeColumnMirrored() {
            return get("models/block/cube_column_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> blockCutCopper() {
            return get("models/block/cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> blockCutCopperSlab() {
            return get("models/block/cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockCutCopperSlabTop() {
            return get("models/block/cut_copper_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockCutCopperStairs() {
            return get("models/block/cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockCutCopperStairsInner() {
            return get("models/block/cut_copper_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockCutCopperStairsOuter() {
            return get("models/block/cut_copper_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanCandleCake() {
            return get("models/block/cyan_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanCandleCakeLit() {
            return get("models/block/cyan_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanCandleFourCandles() {
            return get("models/block/cyan_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanCandleFourCandlesLit() {
            return get("models/block/cyan_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanCandleOneCandle() {
            return get("models/block/cyan_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanCandleOneCandleLit() {
            return get("models/block/cyan_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanCandleThreeCandles() {
            return get("models/block/cyan_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanCandleThreeCandlesLit() {
            return get("models/block/cyan_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanCandleTwoCandles() {
            return get("models/block/cyan_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockCyanCandleTwoCandlesLit() {
            return get("models/block/cyan_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslate() {
            return get("models/block/deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateBrickSlab() {
            return get("models/block/deepslate_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateBrickSlabTop() {
            return get("models/block/deepslate_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateBrickStairs() {
            return get("models/block/deepslate_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateBrickStairsInner() {
            return get("models/block/deepslate_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateBrickStairsOuter() {
            return get("models/block/deepslate_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateBrickWallInventory() {
            return get("models/block/deepslate_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateBrickWallPost() {
            return get("models/block/deepslate_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateBrickWallSide() {
            return get("models/block/deepslate_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateBrickWallSideTall() {
            return get("models/block/deepslate_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateBricks() {
            return get("models/block/deepslate_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateCoalOre() {
            return get("models/block/deepslate_coal_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateCopperOre() {
            return get("models/block/deepslate_copper_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateDiamondOre() {
            return get("models/block/deepslate_diamond_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateEmeraldOre() {
            return get("models/block/deepslate_emerald_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateGoldOre() {
            return get("models/block/deepslate_gold_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateIronOre() {
            return get("models/block/deepslate_iron_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateLapisOre() {
            return get("models/block/deepslate_lapis_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateMirrored() {
            return get("models/block/deepslate_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateRedstoneOre() {
            return get("models/block/deepslate_redstone_ore.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateTileSlab() {
            return get("models/block/deepslate_tile_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateTileSlabTop() {
            return get("models/block/deepslate_tile_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateTileStairs() {
            return get("models/block/deepslate_tile_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateTileStairsInner() {
            return get("models/block/deepslate_tile_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateTileStairsOuter() {
            return get("models/block/deepslate_tile_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateTileWallInventory() {
            return get("models/block/deepslate_tile_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateTileWallPost() {
            return get("models/block/deepslate_tile_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateTileWallSide() {
            return get("models/block/deepslate_tile_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateTileWallSideTall() {
            return get("models/block/deepslate_tile_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockDeepslateTiles() {
            return get("models/block/deepslate_tiles.json");
        }

        @Override
        public @Nullable Resource<Model> blockDirtPath() {
            return get("models/block/dirt_path.json");
        }

        @Override
        public @Nullable Resource<Model> blockDripstoneBlock() {
            return get("models/block/dripstone_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCopper() {
            return get("models/block/exposed_copper.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCutCopper() {
            return get("models/block/exposed_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCutCopperSlab() {
            return get("models/block/exposed_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCutCopperSlabTop() {
            return get("models/block/exposed_cut_copper_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCutCopperStairs() {
            return get("models/block/exposed_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCutCopperStairsInner() {
            return get("models/block/exposed_cut_copper_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockExposedCutCopperStairsOuter() {
            return get("models/block/exposed_cut_copper_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockFloweringAzalea() {
            return get("models/block/flowering_azalea.json");
        }

        @Override
        public @Nullable Resource<Model> blockFloweringAzaleaLeaves() {
            return get("models/block/flowering_azalea_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> blockGlowItemFrame() {
            return get("models/block/glow_item_frame.json");
        }

        @Override
        public @Nullable Resource<Model> blockGlowItemFrameMap() {
            return get("models/block/glow_item_frame_map.json");
        }

        @Override
        public @Nullable Resource<Model> blockGlowLichen() {
            return get("models/block/glow_lichen.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayCandleCake() {
            return get("models/block/gray_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayCandleCakeLit() {
            return get("models/block/gray_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayCandleFourCandles() {
            return get("models/block/gray_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayCandleFourCandlesLit() {
            return get("models/block/gray_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayCandleOneCandle() {
            return get("models/block/gray_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayCandleOneCandleLit() {
            return get("models/block/gray_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayCandleThreeCandles() {
            return get("models/block/gray_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayCandleThreeCandlesLit() {
            return get("models/block/gray_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayCandleTwoCandles() {
            return get("models/block/gray_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockGrayCandleTwoCandlesLit() {
            return get("models/block/gray_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenCandleCake() {
            return get("models/block/green_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenCandleCakeLit() {
            return get("models/block/green_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenCandleFourCandles() {
            return get("models/block/green_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenCandleFourCandlesLit() {
            return get("models/block/green_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenCandleOneCandle() {
            return get("models/block/green_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenCandleOneCandleLit() {
            return get("models/block/green_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenCandleThreeCandles() {
            return get("models/block/green_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenCandleThreeCandlesLit() {
            return get("models/block/green_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenCandleTwoCandles() {
            return get("models/block/green_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockGreenCandleTwoCandlesLit() {
            return get("models/block/green_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockHangingRoots() {
            return get("models/block/hanging_roots.json");
        }

        @Override
        public @Nullable Resource<Model> blockLargeAmethystBud() {
            return get("models/block/large_amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> blockLavaCauldron() {
            return get("models/block/lava_cauldron.json");
        }

        @Override
        public @Nullable Resource<Model> blockLight() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueCandleCake() {
            return get("models/block/light_blue_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueCandleCakeLit() {
            return get("models/block/light_blue_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueCandleFourCandles() {
            return get("models/block/light_blue_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueCandleFourCandlesLit() {
            return get("models/block/light_blue_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueCandleOneCandle() {
            return get("models/block/light_blue_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueCandleOneCandleLit() {
            return get("models/block/light_blue_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueCandleThreeCandles() {
            return get("models/block/light_blue_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueCandleThreeCandlesLit() {
            return get("models/block/light_blue_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueCandleTwoCandles() {
            return get("models/block/light_blue_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightBlueCandleTwoCandlesLit() {
            return get("models/block/light_blue_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayCandleCake() {
            return get("models/block/light_gray_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayCandleCakeLit() {
            return get("models/block/light_gray_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayCandleFourCandles() {
            return get("models/block/light_gray_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayCandleFourCandlesLit() {
            return get("models/block/light_gray_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayCandleOneCandle() {
            return get("models/block/light_gray_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayCandleOneCandleLit() {
            return get("models/block/light_gray_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayCandleThreeCandles() {
            return get("models/block/light_gray_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayCandleThreeCandlesLit() {
            return get("models/block/light_gray_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayCandleTwoCandles() {
            return get("models/block/light_gray_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightGrayCandleTwoCandlesLit() {
            return get("models/block/light_gray_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightningRod() {
            return get("models/block/lightning_rod.json");
        }

        @Override
        public @Nullable Resource<Model> blockLightningRodOn() {
            return get("models/block/lightning_rod_on.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeCandleCake() {
            return get("models/block/lime_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeCandleCakeLit() {
            return get("models/block/lime_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeCandleFourCandles() {
            return get("models/block/lime_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeCandleFourCandlesLit() {
            return get("models/block/lime_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeCandleOneCandle() {
            return get("models/block/lime_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeCandleOneCandleLit() {
            return get("models/block/lime_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeCandleThreeCandles() {
            return get("models/block/lime_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeCandleThreeCandlesLit() {
            return get("models/block/lime_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeCandleTwoCandles() {
            return get("models/block/lime_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockLimeCandleTwoCandlesLit() {
            return get("models/block/lime_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaCandleCake() {
            return get("models/block/magenta_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaCandleCakeLit() {
            return get("models/block/magenta_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaCandleFourCandles() {
            return get("models/block/magenta_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaCandleFourCandlesLit() {
            return get("models/block/magenta_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaCandleOneCandle() {
            return get("models/block/magenta_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaCandleOneCandleLit() {
            return get("models/block/magenta_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaCandleThreeCandles() {
            return get("models/block/magenta_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaCandleThreeCandlesLit() {
            return get("models/block/magenta_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaCandleTwoCandles() {
            return get("models/block/magenta_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockMagentaCandleTwoCandlesLit() {
            return get("models/block/magenta_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockMediumAmethystBud() {
            return get("models/block/medium_amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossBlock() {
            return get("models/block/moss_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockMossCarpet() {
            return get("models/block/moss_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeCandleCake() {
            return get("models/block/orange_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeCandleCakeLit() {
            return get("models/block/orange_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeCandleFourCandles() {
            return get("models/block/orange_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeCandleFourCandlesLit() {
            return get("models/block/orange_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeCandleOneCandle() {
            return get("models/block/orange_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeCandleOneCandleLit() {
            return get("models/block/orange_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeCandleThreeCandles() {
            return get("models/block/orange_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeCandleThreeCandlesLit() {
            return get("models/block/orange_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeCandleTwoCandles() {
            return get("models/block/orange_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockOrangeCandleTwoCandlesLit() {
            return get("models/block/orange_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCopper() {
            return get("models/block/oxidized_copper.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCutCopper() {
            return get("models/block/oxidized_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCutCopperSlab() {
            return get("models/block/oxidized_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCutCopperSlabTop() {
            return get("models/block/oxidized_cut_copper_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCutCopperStairs() {
            return get("models/block/oxidized_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCutCopperStairsInner() {
            return get("models/block/oxidized_cut_copper_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockOxidizedCutCopperStairsOuter() {
            return get("models/block/oxidized_cut_copper_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkCandleCake() {
            return get("models/block/pink_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkCandleCakeLit() {
            return get("models/block/pink_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkCandleFourCandles() {
            return get("models/block/pink_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkCandleFourCandlesLit() {
            return get("models/block/pink_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkCandleOneCandle() {
            return get("models/block/pink_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkCandleOneCandleLit() {
            return get("models/block/pink_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkCandleThreeCandles() {
            return get("models/block/pink_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkCandleThreeCandlesLit() {
            return get("models/block/pink_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkCandleTwoCandles() {
            return get("models/block/pink_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockPinkCandleTwoCandlesLit() {
            return get("models/block/pink_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockPointedDripstone() {
            return get("models/block/pointed_dripstone.json");
        }

        @Override
        public @Nullable Resource<Model> blockPointedDripstoneDownBase() {
            return get("models/block/pointed_dripstone_down_base.json");
        }

        @Override
        public @Nullable Resource<Model> blockPointedDripstoneDownFrustum() {
            return get("models/block/pointed_dripstone_down_frustum.json");
        }

        @Override
        public @Nullable Resource<Model> blockPointedDripstoneDownMiddle() {
            return get("models/block/pointed_dripstone_down_middle.json");
        }

        @Override
        public @Nullable Resource<Model> blockPointedDripstoneDownTip() {
            return get("models/block/pointed_dripstone_down_tip.json");
        }

        @Override
        public @Nullable Resource<Model> blockPointedDripstoneDownTipMerge() {
            return get("models/block/pointed_dripstone_down_tip_merge.json");
        }

        @Override
        public @Nullable Resource<Model> blockPointedDripstoneUpBase() {
            return get("models/block/pointed_dripstone_up_base.json");
        }

        @Override
        public @Nullable Resource<Model> blockPointedDripstoneUpFrustum() {
            return get("models/block/pointed_dripstone_up_frustum.json");
        }

        @Override
        public @Nullable Resource<Model> blockPointedDripstoneUpMiddle() {
            return get("models/block/pointed_dripstone_up_middle.json");
        }

        @Override
        public @Nullable Resource<Model> blockPointedDripstoneUpTip() {
            return get("models/block/pointed_dripstone_up_tip.json");
        }

        @Override
        public @Nullable Resource<Model> blockPointedDripstoneUpTipMerge() {
            return get("models/block/pointed_dripstone_up_tip_merge.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDeepslate() {
            return get("models/block/polished_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDeepslateSlab() {
            return get("models/block/polished_deepslate_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDeepslateSlabTop() {
            return get("models/block/polished_deepslate_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDeepslateStairs() {
            return get("models/block/polished_deepslate_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDeepslateStairsInner() {
            return get("models/block/polished_deepslate_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDeepslateStairsOuter() {
            return get("models/block/polished_deepslate_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDeepslateWallInventory() {
            return get("models/block/polished_deepslate_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDeepslateWallPost() {
            return get("models/block/polished_deepslate_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDeepslateWallSide() {
            return get("models/block/polished_deepslate_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> blockPolishedDeepslateWallSideTall() {
            return get("models/block/polished_deepslate_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedAzaleaBush() {
            return get("models/block/potted_azalea_bush.json");
        }

        @Override
        public @Nullable Resource<Model> blockPottedFloweringAzaleaBush() {
            return get("models/block/potted_flowering_azalea_bush.json");
        }

        @Override
        public @Nullable Resource<Model> blockPowderSnow() {
            return get("models/block/powder_snow.json");
        }

        @Override
        public @Nullable Resource<Model> blockPowderSnowCauldronFull() {
            return get("models/block/powder_snow_cauldron_full.json");
        }

        @Override
        public @Nullable Resource<Model> blockPowderSnowCauldronLevel1() {
            return get("models/block/powder_snow_cauldron_level1.json");
        }

        @Override
        public @Nullable Resource<Model> blockPowderSnowCauldronLevel2() {
            return get("models/block/powder_snow_cauldron_level2.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleCandleCake() {
            return get("models/block/purple_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleCandleCakeLit() {
            return get("models/block/purple_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleCandleFourCandles() {
            return get("models/block/purple_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleCandleFourCandlesLit() {
            return get("models/block/purple_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleCandleOneCandle() {
            return get("models/block/purple_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleCandleOneCandleLit() {
            return get("models/block/purple_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleCandleThreeCandles() {
            return get("models/block/purple_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleCandleThreeCandlesLit() {
            return get("models/block/purple_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleCandleTwoCandles() {
            return get("models/block/purple_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockPurpleCandleTwoCandlesLit() {
            return get("models/block/purple_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockRawCopperBlock() {
            return get("models/block/raw_copper_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockRawGoldBlock() {
            return get("models/block/raw_gold_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockRawIronBlock() {
            return get("models/block/raw_iron_block.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedCandleCake() {
            return get("models/block/red_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedCandleCakeLit() {
            return get("models/block/red_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedCandleFourCandles() {
            return get("models/block/red_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedCandleFourCandlesLit() {
            return get("models/block/red_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedCandleOneCandle() {
            return get("models/block/red_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedCandleOneCandleLit() {
            return get("models/block/red_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedCandleThreeCandles() {
            return get("models/block/red_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedCandleThreeCandlesLit() {
            return get("models/block/red_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedCandleTwoCandles() {
            return get("models/block/red_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockRedCandleTwoCandlesLit() {
            return get("models/block/red_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockRootedDirt() {
            return get("models/block/rooted_dirt.json");
        }

        @Override
        public @Nullable Resource<Model> blockSculkSensor() {
            return get("models/block/sculk_sensor.json");
        }

        @Override
        public @Nullable Resource<Model> blockSculkSensorActive() {
            return get("models/block/sculk_sensor_active.json");
        }

        @Override
        public @Nullable Resource<Model> blockSculkSensorInactive() {
            return get("models/block/sculk_sensor_inactive.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmallAmethystBud() {
            return get("models/block/small_amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmallDripleafBottom() {
            return get("models/block/small_dripleaf_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmallDripleafTop() {
            return get("models/block/small_dripleaf_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockSmoothBasalt() {
            return get("models/block/smooth_basalt.json");
        }

        @Override
        public @Nullable Resource<Model> blockSporeBlossom() {
            return get("models/block/spore_blossom.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateAzalea() {
            return get("models/block/template_azalea.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateCakeWithCandle() {
            return get("models/block/template_cake_with_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateCandle() {
            return get("models/block/template_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateCauldronFull() {
            return get("models/block/template_cauldron_full.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateCauldronLevel1() {
            return get("models/block/template_cauldron_level1.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateCauldronLevel2() {
            return get("models/block/template_cauldron_level2.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateFourCandles() {
            return get("models/block/template_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateItemFrame() {
            return get("models/block/template_item_frame.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateItemFrameMap() {
            return get("models/block/template_item_frame_map.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplatePottedAzaleaBush() {
            return get("models/block/template_potted_azalea_bush.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateThreeCandles() {
            return get("models/block/template_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockTemplateTwoCandles() {
            return get("models/block/template_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockTintedGlass() {
            return get("models/block/tinted_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blockTuff() {
            return get("models/block/tuff.json");
        }

        @Override
        public @Nullable Resource<Model> blockWaterCauldronFull() {
            return get("models/block/water_cauldron_full.json");
        }

        @Override
        public @Nullable Resource<Model> blockWaterCauldronLevel1() {
            return get("models/block/water_cauldron_level1.json");
        }

        @Override
        public @Nullable Resource<Model> blockWaterCauldronLevel2() {
            return get("models/block/water_cauldron_level2.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCopper() {
            return get("models/block/weathered_copper.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCutCopper() {
            return get("models/block/weathered_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCutCopperSlab() {
            return get("models/block/weathered_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCutCopperSlabTop() {
            return get("models/block/weathered_cut_copper_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCutCopperStairs() {
            return get("models/block/weathered_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCutCopperStairsInner() {
            return get("models/block/weathered_cut_copper_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> blockWeatheredCutCopperStairsOuter() {
            return get("models/block/weathered_cut_copper_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteCandleCake() {
            return get("models/block/white_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteCandleCakeLit() {
            return get("models/block/white_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteCandleFourCandles() {
            return get("models/block/white_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteCandleFourCandlesLit() {
            return get("models/block/white_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteCandleOneCandle() {
            return get("models/block/white_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteCandleOneCandleLit() {
            return get("models/block/white_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteCandleThreeCandles() {
            return get("models/block/white_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteCandleThreeCandlesLit() {
            return get("models/block/white_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteCandleTwoCandles() {
            return get("models/block/white_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockWhiteCandleTwoCandlesLit() {
            return get("models/block/white_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowCandleCake() {
            return get("models/block/yellow_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowCandleCakeLit() {
            return get("models/block/yellow_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowCandleFourCandles() {
            return get("models/block/yellow_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowCandleFourCandlesLit() {
            return get("models/block/yellow_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowCandleOneCandle() {
            return get("models/block/yellow_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowCandleOneCandleLit() {
            return get("models/block/yellow_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowCandleThreeCandles() {
            return get("models/block/yellow_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowCandleThreeCandlesLit() {
            return get("models/block/yellow_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowCandleTwoCandles() {
            return get("models/block/yellow_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blockYellowCandleTwoCandlesLit() {
            return get("models/block/yellow_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> itemAmethystBlock() {
            return get("models/item/amethyst_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemAmethystBud() {
            return get("models/item/amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> itemAmethystCluster() {
            return get("models/item/amethyst_cluster.json");
        }

        @Override
        public @Nullable Resource<Model> itemAmethystShard() {
            return get("models/item/amethyst_shard.json");
        }

        @Override
        public @Nullable Resource<Model> itemAxolotlBucket() {
            return get("models/item/axolotl_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> itemAxolotlSpawnEgg() {
            return get("models/item/axolotl_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemAzalea() {
            return get("models/item/azalea.json");
        }

        @Override
        public @Nullable Resource<Model> itemAzaleaLeaves() {
            return get("models/item/azalea_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> itemBigDripleaf() {
            return get("models/item/big_dripleaf.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlackCandle() {
            return get("models/item/black_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemBlueCandle() {
            return get("models/item/blue_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemBrownCandle() {
            return get("models/item/brown_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemBuddingAmethyst() {
            return get("models/item/budding_amethyst.json");
        }

        @Override
        public @Nullable Resource<Model> itemBundle() {
            return get("models/item/bundle.json");
        }

        @Override
        public @Nullable Resource<Model> itemBundleFilled() {
            return get("models/item/bundle_filled.json");
        }

        @Override
        public @Nullable Resource<Model> itemCalcite() {
            return get("models/item/calcite.json");
        }

        @Override
        public @Nullable Resource<Model> itemCandle() {
            return get("models/item/candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemChiseledDeepslate() {
            return get("models/item/chiseled_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> itemCobbledDeepslate() {
            return get("models/item/cobbled_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> itemCobbledDeepslateSlab() {
            return get("models/item/cobbled_deepslate_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemCobbledDeepslateStairs() {
            return get("models/item/cobbled_deepslate_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemCobbledDeepslateWall() {
            return get("models/item/cobbled_deepslate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemCopperBlock() {
            return get("models/item/copper_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemCopperIngot() {
            return get("models/item/copper_ingot.json");
        }

        @Override
        public @Nullable Resource<Model> itemCopperOre() {
            return get("models/item/copper_ore.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrackedDeepslateBricks() {
            return get("models/item/cracked_deepslate_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemCrackedDeepslateTiles() {
            return get("models/item/cracked_deepslate_tiles.json");
        }

        @Override
        public @Nullable Resource<Model> itemCutCopper() {
            return get("models/item/cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemCutCopperSlab() {
            return get("models/item/cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemCutCopperStairs() {
            return get("models/item/cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemCyanCandle() {
            return get("models/item/cyan_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslate() {
            return get("models/item/deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateBrickSlab() {
            return get("models/item/deepslate_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateBrickStairs() {
            return get("models/item/deepslate_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateBrickWall() {
            return get("models/item/deepslate_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateBricks() {
            return get("models/item/deepslate_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateCoalOre() {
            return get("models/item/deepslate_coal_ore.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateCopperOre() {
            return get("models/item/deepslate_copper_ore.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateDiamondOre() {
            return get("models/item/deepslate_diamond_ore.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateEmeraldOre() {
            return get("models/item/deepslate_emerald_ore.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateGoldOre() {
            return get("models/item/deepslate_gold_ore.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateIronOre() {
            return get("models/item/deepslate_iron_ore.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateLapisOre() {
            return get("models/item/deepslate_lapis_ore.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateRedstoneOre() {
            return get("models/item/deepslate_redstone_ore.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateTileSlab() {
            return get("models/item/deepslate_tile_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateTileStairs() {
            return get("models/item/deepslate_tile_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateTileWall() {
            return get("models/item/deepslate_tile_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemDeepslateTiles() {
            return get("models/item/deepslate_tiles.json");
        }

        @Override
        public @Nullable Resource<Model> itemDirtPath() {
            return get("models/item/dirt_path.json");
        }

        @Override
        public @Nullable Resource<Model> itemDripstoneBlock() {
            return get("models/item/dripstone_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemExposedCopper() {
            return get("models/item/exposed_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemExposedCutCopper() {
            return get("models/item/exposed_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemExposedCutCopperSlab() {
            return get("models/item/exposed_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemExposedCutCopperStairs() {
            return get("models/item/exposed_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemFloweringAzalea() {
            return get("models/item/flowering_azalea.json");
        }

        @Override
        public @Nullable Resource<Model> itemFloweringAzaleaLeaves() {
            return get("models/item/flowering_azalea_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> itemGlowBerries() {
            return get("models/item/glow_berries.json");
        }

        @Override
        public @Nullable Resource<Model> itemGlowInkSac() {
            return get("models/item/glow_ink_sac.json");
        }

        @Override
        public @Nullable Resource<Model> itemGlowItemFrame() {
            return get("models/item/glow_item_frame.json");
        }

        @Override
        public @Nullable Resource<Model> itemGlowLichen() {
            return get("models/item/glow_lichen.json");
        }

        @Override
        public @Nullable Resource<Model> itemGlowSquidSpawnEgg() {
            return get("models/item/glow_squid_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemGoatSpawnEgg() {
            return get("models/item/goat_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> itemGrayCandle() {
            return get("models/item/gray_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemGreenCandle() {
            return get("models/item/green_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemHangingRoots() {
            return get("models/item/hanging_roots.json");
        }

        @Override
        public @Nullable Resource<Model> itemInfestedDeepslate() {
            return get("models/item/infested_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> itemLargeAmethystBud() {
            return get("models/item/large_amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight() {
            return get("models/item/light.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight00() {
            return get("models/item/light_00.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight01() {
            return get("models/item/light_01.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight02() {
            return get("models/item/light_02.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight03() {
            return get("models/item/light_03.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight04() {
            return get("models/item/light_04.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight05() {
            return get("models/item/light_05.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight06() {
            return get("models/item/light_06.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight07() {
            return get("models/item/light_07.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight08() {
            return get("models/item/light_08.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight09() {
            return get("models/item/light_09.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight10() {
            return get("models/item/light_10.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight11() {
            return get("models/item/light_11.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight12() {
            return get("models/item/light_12.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight13() {
            return get("models/item/light_13.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight14() {
            return get("models/item/light_14.json");
        }

        @Override
        public @Nullable Resource<Model> itemLight15() {
            return get("models/item/light_15.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightBlueCandle() {
            return get("models/item/light_blue_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightGrayCandle() {
            return get("models/item/light_gray_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemLightningRod() {
            return get("models/item/lightning_rod.json");
        }

        @Override
        public @Nullable Resource<Model> itemLimeCandle() {
            return get("models/item/lime_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemMagentaCandle() {
            return get("models/item/magenta_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemMediumAmethystBud() {
            return get("models/item/medium_amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> itemMossBlock() {
            return get("models/item/moss_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemMossCarpet() {
            return get("models/item/moss_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> itemOrangeCandle() {
            return get("models/item/orange_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemOxidizedCopper() {
            return get("models/item/oxidized_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemOxidizedCutCopper() {
            return get("models/item/oxidized_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemOxidizedCutCopperSlab() {
            return get("models/item/oxidized_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemOxidizedCutCopperStairs() {
            return get("models/item/oxidized_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemPinkCandle() {
            return get("models/item/pink_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemPointedDripstone() {
            return get("models/item/pointed_dripstone.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedDeepslate() {
            return get("models/item/polished_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedDeepslateSlab() {
            return get("models/item/polished_deepslate_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedDeepslateStairs() {
            return get("models/item/polished_deepslate_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemPolishedDeepslateWall() {
            return get("models/item/polished_deepslate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> itemPowderSnowBucket() {
            return get("models/item/powder_snow_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> itemPurpleCandle() {
            return get("models/item/purple_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemRawCopper() {
            return get("models/item/raw_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemRawCopperBlock() {
            return get("models/item/raw_copper_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemRawGold() {
            return get("models/item/raw_gold.json");
        }

        @Override
        public @Nullable Resource<Model> itemRawGoldBlock() {
            return get("models/item/raw_gold_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemRawIron() {
            return get("models/item/raw_iron.json");
        }

        @Override
        public @Nullable Resource<Model> itemRawIronBlock() {
            return get("models/item/raw_iron_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemRedCandle() {
            return get("models/item/red_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemRootedDirt() {
            return get("models/item/rooted_dirt.json");
        }

        @Override
        public @Nullable Resource<Model> itemSculkSensor() {
            return get("models/item/sculk_sensor.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmallAmethystBud() {
            return get("models/item/small_amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmallDripleaf() {
            return get("models/item/small_dripleaf.json");
        }

        @Override
        public @Nullable Resource<Model> itemSmoothBasalt() {
            return get("models/item/smooth_basalt.json");
        }

        @Override
        public @Nullable Resource<Model> itemSporeBlossom() {
            return get("models/item/spore_blossom.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpyglass() {
            return get("models/item/spyglass.json");
        }

        @Override
        public @Nullable Resource<Model> itemSpyglassInHand() {
            return get("models/item/spyglass_in_hand.json");
        }

        @Override
        public @Nullable Resource<Model> itemTintedGlass() {
            return get("models/item/tinted_glass.json");
        }

        @Override
        public @Nullable Resource<Model> itemTuff() {
            return get("models/item/tuff.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedCopperBlock() {
            return get("models/item/waxed_copper_block.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedCutCopper() {
            return get("models/item/waxed_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedCutCopperSlab() {
            return get("models/item/waxed_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedCutCopperStairs() {
            return get("models/item/waxed_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedExposedCopper() {
            return get("models/item/waxed_exposed_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedExposedCutCopper() {
            return get("models/item/waxed_exposed_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedExposedCutCopperSlab() {
            return get("models/item/waxed_exposed_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedExposedCutCopperStairs() {
            return get("models/item/waxed_exposed_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedOxidizedCopper() {
            return get("models/item/waxed_oxidized_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedOxidizedCutCopper() {
            return get("models/item/waxed_oxidized_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedOxidizedCutCopperSlab() {
            return get("models/item/waxed_oxidized_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedOxidizedCutCopperStairs() {
            return get("models/item/waxed_oxidized_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedWeatheredCopper() {
            return get("models/item/waxed_weathered_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedWeatheredCutCopper() {
            return get("models/item/waxed_weathered_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedWeatheredCutCopperSlab() {
            return get("models/item/waxed_weathered_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemWaxedWeatheredCutCopperStairs() {
            return get("models/item/waxed_weathered_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemWeatheredCopper() {
            return get("models/item/weathered_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWeatheredCutCopper() {
            return get("models/item/weathered_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> itemWeatheredCutCopperSlab() {
            return get("models/item/weathered_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> itemWeatheredCutCopperStairs() {
            return get("models/item/weathered_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> itemWhiteCandle() {
            return get("models/item/white_candle.json");
        }

        @Override
        public @Nullable Resource<Model> itemYellowCandle() {
            return get("models/item/yellow_candle.json");
        }

    }

    static class LanguagesImpl extends Minecraft1160PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> zlmArab() {
            return get("lang/zlm_arab.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1162PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag candleCakes() {
            return Feature.Tag.of("minecraft", "candle_cakes");
        }

        @Override
        public @NotNull Feature.Tag candles() {
            return Feature.Tag.of("minecraft", "candles");
        }

        @Override
        public @NotNull Feature.Tag cauldrons() {
            return Feature.Tag.of("minecraft", "cauldrons");
        }

        @Override
        public @NotNull Feature.Tag caveVines() {
            return Feature.Tag.of("minecraft", "cave_vines");
        }

        @Override
        public @NotNull Feature.Tag coalOres() {
            return Feature.Tag.of("minecraft", "coal_ores");
        }

        @Override
        public @NotNull Feature.Tag copperOres() {
            return Feature.Tag.of("minecraft", "copper_ores");
        }

        @Override
        public @NotNull Feature.Tag crystalSoundBlocks() {
            return Feature.Tag.of("minecraft", "crystal_sound_blocks");
        }

        @Override
        public @NotNull Feature.Tag deepslateOreReplaceables() {
            return Feature.Tag.of("minecraft", "deepslate_ore_replaceables");
        }

        @Override
        public @NotNull Feature.Tag diamondOres() {
            return Feature.Tag.of("minecraft", "diamond_ores");
        }

        @Override
        public @NotNull Feature.Tag dirt() {
            return Feature.Tag.of("minecraft", "dirt");
        }

        @Override
        public @NotNull Feature.Tag dripstoneReplaceableBlocks() {
            return Feature.Tag.of("minecraft", "dripstone_replaceable_blocks");
        }

        @Override
        public @NotNull Feature.Tag emeraldOres() {
            return Feature.Tag.of("minecraft", "emerald_ores");
        }

        @Override
        public @NotNull Feature.Tag featuresCannotReplace() {
            return Feature.Tag.of("minecraft", "features_cannot_replace");
        }

        @Override
        public @NotNull Feature.Tag geodeInvalidBlocks() {
            return Feature.Tag.of("minecraft", "geode_invalid_blocks");
        }

        @Override
        public @NotNull Feature.Tag insideStepSoundBlocks() {
            return Feature.Tag.of("minecraft", "inside_step_sound_blocks");
        }

        @Override
        public @NotNull Feature.Tag ironOres() {
            return Feature.Tag.of("minecraft", "iron_ores");
        }

        @Override
        public @NotNull Feature.Tag lapisOres() {
            return Feature.Tag.of("minecraft", "lapis_ores");
        }

        @Override
        public @NotNull Feature.Tag lavaPoolStoneReplaceables() {
            return Feature.Tag.of("minecraft", "lava_pool_stone_cannot_replace");
        }

        @Override
        public @NotNull Feature.Tag lushGroundReplaceable() {
            return Feature.Tag.of("minecraft", "lush_ground_replaceable");
        }

        @Override
        public @NotNull Feature.Tag mineableAxe() {
            return Feature.Tag.of("minecraft", "mineable/axe");
        }

        @Override
        public @NotNull Feature.Tag mineableHoe() {
            return Feature.Tag.of("minecraft", "mineable/hoe");
        }

        @Override
        public @NotNull Feature.Tag mineablePickaxe() {
            return Feature.Tag.of("minecraft", "mineable/pickaxe");
        }

        @Override
        public @NotNull Feature.Tag mineableShovel() {
            return Feature.Tag.of("minecraft", "mineable/shovel");
        }

        @Override
        public @NotNull Feature.Tag mossReplaceable() {
            return Feature.Tag.of("minecraft", "moss_replaceable");
        }

        @Override
        public @NotNull Feature.Tag needsDiamondTool() {
            return Feature.Tag.of("minecraft", "needs_diamond_tool");
        }

        @Override
        public @NotNull Feature.Tag needsIronTool() {
            return Feature.Tag.of("minecraft", "needs_iron_tool");
        }

        @Override
        public @NotNull Feature.Tag needsStoneTool() {
            return Feature.Tag.of("minecraft", "needs_stone_tool");
        }

        @Override
        public @NotNull Feature.Tag occludesVibrationSignals() {
            return Feature.Tag.of("minecraft", "occludes_vibration_signals");
        }

        @Override
        public @NotNull Feature.Tag redstoneOres() {
            return Feature.Tag.of("minecraft", "redstone_ores");
        }

        @Override
        public @NotNull Feature.Tag smallDripleafPlaceable() {
            return Feature.Tag.of("minecraft", "small_dripleaf_placeable");
        }

        @Override
        public @NotNull Feature.Tag snow() {
            return Feature.Tag.of("minecraft", "snow");
        }

        @Override
        public @NotNull Feature.Tag stoneOreReplaceables() {
            return Feature.Tag.of("minecraft", "stone_ore_replaceables");
        }

    }

    static class ItemTagsImpl extends Minecraft1162PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag axolotlTemptItems() {
            return Feature.Tag.of("minecraft", "axolotl_food");
        }

        @Override
        public @NotNull Feature.Tag candles() {
            return Feature.Tag.of("minecraft", "candles");
        }

        @Override
        public @NotNull Feature.Tag clusterMaxHarvestables() {
            return Feature.Tag.of("minecraft", "cluster_max_harvestables");
        }

        @Override
        public @NotNull Feature.Tag coalOres() {
            return Feature.Tag.of("minecraft", "coal_ores");
        }

        @Override
        public @NotNull Feature.Tag copperOres() {
            return Feature.Tag.of("minecraft", "copper_ores");
        }

        @Override
        public @NotNull Feature.Tag diamondOres() {
            return Feature.Tag.of("minecraft", "diamond_ores");
        }

        @Override
        public @NotNull Feature.Tag emeraldOres() {
            return Feature.Tag.of("minecraft", "emerald_ores");
        }

        @Override
        public @NotNull Feature.Tag foxFood() {
            return Feature.Tag.of("minecraft", "fox_food");
        }

        @Override
        public @NotNull Feature.Tag freezeImmuneWearables() {
            return Feature.Tag.of("minecraft", "freeze_immune_wearables");
        }

        @Override
        public @NotNull Feature.Tag ignoredByPiglinBabies() {
            return Feature.Tag.of("minecraft", "ignored_by_piglin_babies");
        }

        @Override
        public @NotNull Feature.Tag ironOres() {
            return Feature.Tag.of("minecraft", "iron_ores");
        }

        @Override
        public @NotNull Feature.Tag lapisOres() {
            return Feature.Tag.of("minecraft", "lapis_ores");
        }

        @Override
        public @NotNull Feature.Tag occludesVibrationSignals() {
            return Feature.Tag.of("minecraft", "occludes_vibration_signals");
        }

        @Override
        public @NotNull Feature.Tag piglinFood() {
            return Feature.Tag.of("minecraft", "piglin_food");
        }

        @Override
        public @NotNull Feature.Tag redstoneOres() {
            return Feature.Tag.of("minecraft", "redstone_ores");
        }

    }

    static class EntityTagsImpl extends Minecraft1160PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag axolotlAlwaysHostiles() {
            return Feature.Tag.of("minecraft", "axolotl_always_hostiles");
        }

        @Override
        public @NotNull Feature.Tag axolotlHuntTargets() {
            return Feature.Tag.of("minecraft", "axolotl_hunt_targets");
        }

        @Override
        public @NotNull Feature.Tag freezeHurtsExtraTypes() {
            return Feature.Tag.of("minecraft", "freeze_hurts_extra_types");
        }

        @Override
        public @NotNull Feature.Tag freezeImmuneEntityTypes() {
            return Feature.Tag.of("minecraft", "freeze_immune_entity_types");
        }

        @Override
        public @NotNull Feature.Tag powderSnowWalkableMobs() {
            return Feature.Tag.of("minecraft", "powder_snow_walkable_mobs");
        }

    }

    static class SpawnCategoriesImpl extends Minecraft1160PlatformImpl.SpawnCategoriesImpl implements SpawnCategories {

        public SpawnCategoriesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> undergroundWaterCreature() {
            return this.nexo.createKey("minecraft", "underground_water_creature");
        }

    }

    static class ColorsImpl extends Minecraft1160PlatformImpl.ColorsImpl implements Colors {

        @Override
        public @Nullable Color deepslateMap() {
            return MinecraftColors.resolve("deepslate_map");
        }

        @Override
        public @Nullable Color glowLichenMap() {
            return MinecraftColors.resolve("glow_lichen_map");
        }

        @Override
        public @Nullable Color rawIronMap() {
            return MinecraftColors.resolve("raw_iron_map");
        }

    }

}
