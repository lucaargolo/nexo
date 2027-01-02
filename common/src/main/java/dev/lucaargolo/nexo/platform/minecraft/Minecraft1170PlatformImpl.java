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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1160Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1162Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1170Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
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
    private @Nullable Tags tags;
    private @Nullable Keys keys;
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

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft1160Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable Minecraft190Platform.SoundsEnchant enchant;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft1140Platform.SoundsEvent event;
        private @Nullable SoundsItem item;
        private @Nullable Minecraft1160Platform.SoundsMusic music;
        private @Nullable Minecraft1160Platform.SoundsMusicDisc musicDisc;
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
        public @NotNull Minecraft1160Platform.SoundsMusic music() {
            if (this.music == null) {
                this.music = new Minecraft1160PlatformImpl.SoundsMusicImpl(this.nexo);
            }
            return this.music;
        }

        @Override
        public @NotNull Minecraft1160Platform.SoundsMusicDisc musicDisc() {
            if (this.musicDisc == null) {
                this.musicDisc = new Minecraft1160PlatformImpl.SoundsMusicDiscImpl(this.nexo);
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

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft1160Platform.LootsChest chest;
        private @Nullable LootsEntity entity;
        private @Nullable Minecraft1160Platform.LootsGameplay gameplay;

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
        public @NotNull Minecraft1160Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft1160PlatformImpl.LootsChestImpl(this.nexo);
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
        public @NotNull Minecraft1160Platform.LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new Minecraft1160PlatformImpl.LootsGameplayImpl(this.nexo);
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
        private @Nullable Minecraft1150Platform.ImagesMap map;
        private @Nullable ImagesMisc misc;
        private @Nullable Minecraft1140Platform.ImagesMobEffect mobEffect;
        private @Nullable ImagesModels models;
        private @Nullable Minecraft1140Platform.ImagesPainting painting;
        private @Nullable ImagesParticle particle;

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
        public @NotNull Minecraft1150Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft1150PlatformImpl.ImagesMapImpl(this.nexo);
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
        public @NotNull Minecraft1140Platform.ImagesMobEffect mobEffect() {
            if (this.mobEffect == null) {
                this.mobEffect = new Minecraft1140PlatformImpl.ImagesMobEffectImpl(this.nexo);
            }
            return this.mobEffect;
        }

        @Override
        public @NotNull ImagesModels models() {
            if (this.models == null) {
                this.models = new ImagesModelsImpl(this.nexo);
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
        public @NotNull ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new ImagesParticleImpl(this.nexo);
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

    static class ColorsImpl implements Colors {

        private @Nullable Minecraft1130Platform.ColorsDye dye;
        private @Nullable Minecraft1130Platform.ColorsFirework firework;
        private @Nullable ColorsMap map;
        private @Nullable Minecraft1140Platform.ColorsSign sign;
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
        public @NotNull ColorsMap map() {
            if (this.map == null) {
                this.map = new ColorsMapImpl();
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft1140Platform.ColorsSign sign() {
            if (this.sign == null) {
                this.sign = new Minecraft1140PlatformImpl.ColorsSignImpl();
            }
            return this.sign;
        }

        @Override
        public @NotNull Minecraft100Platform.ColorsText text() {
            if (this.text == null) {
                this.text = new Minecraft100PlatformImpl.ColorsTextImpl();
            }
            return this.text;
        }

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

    static class SoundsBlockImpl extends Minecraft1160PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> amethystBlockBreak() {
            return get("block.amethyst_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> amethystBlockChime() {
            return get("block.amethyst_block.chime");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> amethystBlockFall() {
            return get("block.amethyst_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> amethystBlockHit() {
            return get("block.amethyst_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> amethystBlockPlace() {
            return get("block.amethyst_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> amethystBlockStep() {
            return get("block.amethyst_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> amethystClusterBreak() {
            return get("block.amethyst_cluster.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> amethystClusterFall() {
            return get("block.amethyst_cluster.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> amethystClusterHit() {
            return get("block.amethyst_cluster.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> amethystClusterPlace() {
            return get("block.amethyst_cluster.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> amethystClusterStep() {
            return get("block.amethyst_cluster.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> azaleaBreak() {
            return get("block.azalea.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> azaleaFall() {
            return get("block.azalea.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> azaleaHit() {
            return get("block.azalea.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> azaleaPlace() {
            return get("block.azalea.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> azaleaStep() {
            return get("block.azalea.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> azaleaLeavesBreak() {
            return get("block.azalea_leaves.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> azaleaLeavesFall() {
            return get("block.azalea_leaves.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> azaleaLeavesHit() {
            return get("block.azalea_leaves.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> azaleaLeavesPlace() {
            return get("block.azalea_leaves.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> azaleaLeavesStep() {
            return get("block.azalea_leaves.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bigDripleafBreak() {
            return get("block.big_dripleaf.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bigDripleafFall() {
            return get("block.big_dripleaf.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bigDripleafHit() {
            return get("block.big_dripleaf.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bigDripleafPlace() {
            return get("block.big_dripleaf.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bigDripleafStep() {
            return get("block.big_dripleaf.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bigDripleafTiltDown() {
            return get("block.big_dripleaf.tilt_down");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bigDripleafTiltUp() {
            return get("block.big_dripleaf.tilt_up");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cakeAddCandle() {
            return get("block.cake.add_candle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> calciteBreak() {
            return get("block.calcite.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> calciteFall() {
            return get("block.calcite.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> calciteHit() {
            return get("block.calcite.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> calcitePlace() {
            return get("block.calcite.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> calciteStep() {
            return get("block.calcite.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> candleAmbient() {
            return get("block.candle.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> candleBreak() {
            return get("block.candle.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> candleExtinguish() {
            return get("block.candle.extinguish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> candleFall() {
            return get("block.candle.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> candleHit() {
            return get("block.candle.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> candlePlace() {
            return get("block.candle.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> candleStep() {
            return get("block.candle.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> caveVinesBreak() {
            return get("block.cave_vines.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> caveVinesFall() {
            return get("block.cave_vines.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> caveVinesHit() {
            return get("block.cave_vines.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> caveVinesPickBerries() {
            return get("block.cave_vines.pick_berries");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> caveVinesPlace() {
            return get("block.cave_vines.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> caveVinesStep() {
            return get("block.cave_vines.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperBreak() {
            return get("block.copper.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperFall() {
            return get("block.copper.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperHit() {
            return get("block.copper.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperPlace() {
            return get("block.copper.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> copperStep() {
            return get("block.copper.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateBreak() {
            return get("block.deepslate.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateFall() {
            return get("block.deepslate.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateHit() {
            return get("block.deepslate.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslatePlace() {
            return get("block.deepslate.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateStep() {
            return get("block.deepslate.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateBricksBreak() {
            return get("block.deepslate_bricks.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateBricksFall() {
            return get("block.deepslate_bricks.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateBricksHit() {
            return get("block.deepslate_bricks.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateBricksPlace() {
            return get("block.deepslate_bricks.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateBricksStep() {
            return get("block.deepslate_bricks.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateTilesBreak() {
            return get("block.deepslate_tiles.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateTilesFall() {
            return get("block.deepslate_tiles.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateTilesHit() {
            return get("block.deepslate_tiles.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateTilesPlace() {
            return get("block.deepslate_tiles.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> deepslateTilesStep() {
            return get("block.deepslate_tiles.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dripstoneBlockBreak() {
            return get("block.dripstone_block.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dripstoneBlockFall() {
            return get("block.dripstone_block.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dripstoneBlockHit() {
            return get("block.dripstone_block.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dripstoneBlockPlace() {
            return get("block.dripstone_block.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dripstoneBlockStep() {
            return get("block.dripstone_block.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> floweringAzaleaBreak() {
            return get("block.flowering_azalea.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> floweringAzaleaFall() {
            return get("block.flowering_azalea.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> floweringAzaleaHit() {
            return get("block.flowering_azalea.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> floweringAzaleaPlace() {
            return get("block.flowering_azalea.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> floweringAzaleaStep() {
            return get("block.flowering_azalea.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hangingRootsBreak() {
            return get("block.hanging_roots.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hangingRootsFall() {
            return get("block.hanging_roots.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hangingRootsHit() {
            return get("block.hanging_roots.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hangingRootsPlace() {
            return get("block.hanging_roots.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hangingRootsStep() {
            return get("block.hanging_roots.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> largeAmethystBudBreak() {
            return get("block.large_amethyst_bud.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> largeAmethystBudPlace() {
            return get("block.large_amethyst_bud.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mediumAmethystBudBreak() {
            return get("block.medium_amethyst_bud.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mediumAmethystBudPlace() {
            return get("block.medium_amethyst_bud.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mossBreak() {
            return get("block.moss.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mossFall() {
            return get("block.moss.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mossHit() {
            return get("block.moss.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mossPlace() {
            return get("block.moss.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mossStep() {
            return get("block.moss.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mossCarpetBreak() {
            return get("block.moss_carpet.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mossCarpetFall() {
            return get("block.moss_carpet.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mossCarpetHit() {
            return get("block.moss_carpet.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mossCarpetPlace() {
            return get("block.moss_carpet.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mossCarpetStep() {
            return get("block.moss_carpet.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pointedDripstoneBreak() {
            return get("block.pointed_dripstone.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pointedDripstoneDripLava() {
            return get("block.pointed_dripstone.drip_lava");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pointedDripstoneDripLavaIntoCauldron() {
            return get("block.pointed_dripstone.drip_lava_into_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pointedDripstoneDripWater() {
            return get("block.pointed_dripstone.drip_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pointedDripstoneDripWaterIntoCauldron() {
            return get("block.pointed_dripstone.drip_water_into_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pointedDripstoneFall() {
            return get("block.pointed_dripstone.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pointedDripstoneHit() {
            return get("block.pointed_dripstone.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pointedDripstoneLand() {
            return get("block.pointed_dripstone.land");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pointedDripstonePlace() {
            return get("block.pointed_dripstone.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pointedDripstoneStep() {
            return get("block.pointed_dripstone.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polishedDeepslateBreak() {
            return get("block.polished_deepslate.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polishedDeepslateFall() {
            return get("block.polished_deepslate.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polishedDeepslateHit() {
            return get("block.polished_deepslate.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polishedDeepslatePlace() {
            return get("block.polished_deepslate.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> polishedDeepslateStep() {
            return get("block.polished_deepslate.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> powderSnowBreak() {
            return get("block.powder_snow.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> powderSnowFall() {
            return get("block.powder_snow.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> powderSnowHit() {
            return get("block.powder_snow.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> powderSnowPlace() {
            return get("block.powder_snow.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> powderSnowStep() {
            return get("block.powder_snow.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rootedDirtBreak() {
            return get("block.rooted_dirt.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rootedDirtFall() {
            return get("block.rooted_dirt.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rootedDirtHit() {
            return get("block.rooted_dirt.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rootedDirtPlace() {
            return get("block.rooted_dirt.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rootedDirtStep() {
            return get("block.rooted_dirt.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkSensorBreak() {
            return get("block.sculk_sensor.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkSensorClicking() {
            return get("block.sculk_sensor.clicking");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkSensorClickingStop() {
            return get("block.sculk_sensor.clicking_stop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkSensorFall() {
            return get("block.sculk_sensor.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkSensorHit() {
            return get("block.sculk_sensor.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkSensorPlace() {
            return get("block.sculk_sensor.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sculkSensorStep() {
            return get("block.sculk_sensor.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smallAmethystBudBreak() {
            return get("block.small_amethyst_bud.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smallAmethystBudPlace() {
            return get("block.small_amethyst_bud.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smallDripleafBreak() {
            return get("block.small_dripleaf.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smallDripleafFall() {
            return get("block.small_dripleaf.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smallDripleafHit() {
            return get("block.small_dripleaf.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smallDripleafPlace() {
            return get("block.small_dripleaf.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smallDripleafStep() {
            return get("block.small_dripleaf.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sporeBlossomBreak() {
            return get("block.spore_blossom.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sporeBlossomFall() {
            return get("block.spore_blossom.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sporeBlossomHit() {
            return get("block.spore_blossom.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sporeBlossomPlace() {
            return get("block.spore_blossom.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sporeBlossomStep() {
            return get("block.spore_blossom.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sweetBerryBushPickBerries() {
            return get("block.sweet_berry_bush.pick_berries");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tuffBreak() {
            return get("block.tuff.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tuffFall() {
            return get("block.tuff.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tuffHit() {
            return get("block.tuff.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tuffPlace() {
            return get("block.tuff.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tuffStep() {
            return get("block.tuff.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vineBreak() {
            return get("block.vine.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vineFall() {
            return get("block.vine.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vineHit() {
            return get("block.vine.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vinePlace() {
            return get("block.vine.place");
        }

    }

    static class SoundsEntityImpl extends Minecraft1162PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> axolotlAttack() {
            return get("entity.axolotl.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> axolotlDeath() {
            return get("entity.axolotl.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> axolotlHurt() {
            return get("entity.axolotl.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> axolotlIdleAir() {
            return get("entity.axolotl.idle_air");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> axolotlIdleWater() {
            return get("entity.axolotl.idle_water");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> axolotlSplash() {
            return get("entity.axolotl.splash");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> axolotlSwim() {
            return get("entity.axolotl.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glowItemFrameAddItem() {
            return get("entity.glow_item_frame.add_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glowItemFrameBreak() {
            return get("entity.glow_item_frame.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glowItemFramePlace() {
            return get("entity.glow_item_frame.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glowItemFrameRemoveItem() {
            return get("entity.glow_item_frame.remove_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glowItemFrameRotateItem() {
            return get("entity.glow_item_frame.rotate_item");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glowSquidAmbient() {
            return get("entity.glow_squid.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glowSquidDeath() {
            return get("entity.glow_squid.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glowSquidHurt() {
            return get("entity.glow_squid.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glowSquidSquirt() {
            return get("entity.glow_squid.squirt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatAmbient() {
            return get("entity.goat.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatDeath() {
            return get("entity.goat.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatEat() {
            return get("entity.goat.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatHurt() {
            return get("entity.goat.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatLongJump() {
            return get("entity.goat.long_jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatMilk() {
            return get("entity.goat.milk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatPrepareRam() {
            return get("entity.goat.prepare_ram");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatRamImpact() {
            return get("entity.goat.ram_impact");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatScreamingAmbient() {
            return get("entity.goat.screaming.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatScreamingDeath() {
            return get("entity.goat.screaming.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatScreamingEat() {
            return get("entity.goat.screaming.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatScreamingHurt() {
            return get("entity.goat.screaming.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatScreamingLongJump() {
            return get("entity.goat.screaming.long_jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatScreamingMilk() {
            return get("entity.goat.screaming.milk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatScreamingPrepareRam() {
            return get("entity.goat.screaming.prepare_ram");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatScreamingRamImpact() {
            return get("entity.goat.screaming.ram_impact");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> goatStep() {
            return get("entity.goat.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> minecartInsideUnderwater() {
            return get("entity.minecart.inside.underwater");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerHurtFreeze() {
            return get("entity.player.hurt_freeze");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonConvertedToStray() {
            return get("entity.skeleton.converted_to_stray");
        }

    }

    static class SoundsItemImpl extends Minecraft1160PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> axeScrape() {
            return get("item.axe.scrape");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> axeWaxOff() {
            return get("item.axe.wax_off");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> boneMealUse() {
            return get("item.bone_meal.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketEmptyAxolotl() {
            return get("item.bucket.empty_axolotl");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketEmptyPowderSnow() {
            return get("item.bucket.empty_powder_snow");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketFillAxolotl() {
            return get("item.bucket.fill_axolotl");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bucketFillPowderSnow() {
            return get("item.bucket.fill_powder_snow");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dyeUse() {
            return get("item.dye.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glowInkSacUse() {
            return get("item.glow_ink_sac.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> honeycombWaxOn() {
            return get("item.honeycomb.wax_on");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> inkSacUse() {
            return get("item.ink_sac.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spyglassStopUsing() {
            return get("item.spyglass.stop_using");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spyglassUse() {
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

    static class LootsBlockImpl extends Minecraft1160PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> amethystBlock() {
            return get("blocks/amethyst_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> amethystCluster() {
            return get("blocks/amethyst_cluster");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> azalea() {
            return get("blocks/azalea");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> azaleaLeaves() {
            return get("blocks/azalea_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bigDripleaf() {
            return get("blocks/big_dripleaf");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bigDripleafStem() {
            return get("blocks/big_dripleaf_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackCandle() {
            return get("blocks/black_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackCandleCake() {
            return get("blocks/black_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueCandle() {
            return get("blocks/blue_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueCandleCake() {
            return get("blocks/blue_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownCandle() {
            return get("blocks/brown_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownCandleCake() {
            return get("blocks/brown_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> buddingAmethyst() {
            return get("blocks/budding_amethyst");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> calcite() {
            return get("blocks/calcite");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> candle() {
            return get("blocks/candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> candleCake() {
            return get("blocks/candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> caveVines() {
            return get("blocks/cave_vines");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> caveVinesPlant() {
            return get("blocks/cave_vines_plant");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledDeepslate() {
            return get("blocks/chiseled_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cobbledDeepslate() {
            return get("blocks/cobbled_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cobbledDeepslateSlab() {
            return get("blocks/cobbled_deepslate_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cobbledDeepslateStairs() {
            return get("blocks/cobbled_deepslate_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cobbledDeepslateWall() {
            return get("blocks/cobbled_deepslate_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> copperBlock() {
            return get("blocks/copper_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> copperOre() {
            return get("blocks/copper_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crackedDeepslateBricks() {
            return get("blocks/cracked_deepslate_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> crackedDeepslateTiles() {
            return get("blocks/cracked_deepslate_tiles");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cutCopper() {
            return get("blocks/cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cutCopperSlab() {
            return get("blocks/cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cutCopperStairs() {
            return get("blocks/cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanCandle() {
            return get("blocks/cyan_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanCandleCake() {
            return get("blocks/cyan_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslate() {
            return get("blocks/deepslate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateBrickSlab() {
            return get("blocks/deepslate_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateBrickStairs() {
            return get("blocks/deepslate_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateBrickWall() {
            return get("blocks/deepslate_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateBricks() {
            return get("blocks/deepslate_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateCoalOre() {
            return get("blocks/deepslate_coal_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateCopperOre() {
            return get("blocks/deepslate_copper_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateDiamondOre() {
            return get("blocks/deepslate_diamond_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateEmeraldOre() {
            return get("blocks/deepslate_emerald_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateGoldOre() {
            return get("blocks/deepslate_gold_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateIronOre() {
            return get("blocks/deepslate_iron_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateLapisOre() {
            return get("blocks/deepslate_lapis_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateRedstoneOre() {
            return get("blocks/deepslate_redstone_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateTileSlab() {
            return get("blocks/deepslate_tile_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateTileStairs() {
            return get("blocks/deepslate_tile_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateTileWall() {
            return get("blocks/deepslate_tile_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deepslateTiles() {
            return get("blocks/deepslate_tiles");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dripstoneBlock() {
            return get("blocks/dripstone_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedCopper() {
            return get("blocks/exposed_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedCutCopper() {
            return get("blocks/exposed_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedCutCopperSlab() {
            return get("blocks/exposed_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> exposedCutCopperStairs() {
            return get("blocks/exposed_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> floweringAzalea() {
            return get("blocks/flowering_azalea");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> floweringAzaleaLeaves() {
            return get("blocks/flowering_azalea_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> glowLichen() {
            return get("blocks/glow_lichen");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayCandle() {
            return get("blocks/gray_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayCandleCake() {
            return get("blocks/gray_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenCandle() {
            return get("blocks/green_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenCandleCake() {
            return get("blocks/green_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> hangingRoots() {
            return get("blocks/hanging_roots");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> infestedDeepslate() {
            return get("blocks/infested_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> largeAmethystBud() {
            return get("blocks/large_amethyst_bud");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lavaCauldron() {
            return get("blocks/lava_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueCandle() {
            return get("blocks/light_blue_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueCandleCake() {
            return get("blocks/light_blue_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayCandle() {
            return get("blocks/light_gray_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayCandleCake() {
            return get("blocks/light_gray_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightningRod() {
            return get("blocks/lightning_rod");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeCandle() {
            return get("blocks/lime_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeCandleCake() {
            return get("blocks/lime_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaCandle() {
            return get("blocks/magenta_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaCandleCake() {
            return get("blocks/magenta_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mediumAmethystBud() {
            return get("blocks/medium_amethyst_bud");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mossBlock() {
            return get("blocks/moss_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mossCarpet() {
            return get("blocks/moss_carpet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeCandle() {
            return get("blocks/orange_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeCandleCake() {
            return get("blocks/orange_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedCopper() {
            return get("blocks/oxidized_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedCutCopper() {
            return get("blocks/oxidized_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedCutCopperSlab() {
            return get("blocks/oxidized_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxidizedCutCopperStairs() {
            return get("blocks/oxidized_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkCandle() {
            return get("blocks/pink_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkCandleCake() {
            return get("blocks/pink_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pointedDripstone() {
            return get("blocks/pointed_dripstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedDeepslate() {
            return get("blocks/polished_deepslate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedDeepslateSlab() {
            return get("blocks/polished_deepslate_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedDeepslateStairs() {
            return get("blocks/polished_deepslate_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedDeepslateWall() {
            return get("blocks/polished_deepslate_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedAzaleaBush() {
            return get("blocks/potted_azalea_bush");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedFloweringAzaleaBush() {
            return get("blocks/potted_flowering_azalea_bush");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> powderSnow() {
            return get("blocks/powder_snow");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> powderSnowCauldron() {
            return get("blocks/powder_snow_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleCandle() {
            return get("blocks/purple_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleCandleCake() {
            return get("blocks/purple_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> rawCopperBlock() {
            return get("blocks/raw_copper_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> rawGoldBlock() {
            return get("blocks/raw_gold_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> rawIronBlock() {
            return get("blocks/raw_iron_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redCandle() {
            return get("blocks/red_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redCandleCake() {
            return get("blocks/red_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> rootedDirt() {
            return get("blocks/rooted_dirt");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sculkSensor() {
            return get("blocks/sculk_sensor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smallAmethystBud() {
            return get("blocks/small_amethyst_bud");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smallDripleaf() {
            return get("blocks/small_dripleaf");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smoothBasalt() {
            return get("blocks/smooth_basalt");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sporeBlossom() {
            return get("blocks/spore_blossom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tintedGlass() {
            return get("blocks/tinted_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tuff() {
            return get("blocks/tuff");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedCopperBlock() {
            return get("blocks/waxed_copper_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedCutCopper() {
            return get("blocks/waxed_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedCutCopperSlab() {
            return get("blocks/waxed_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedCutCopperStairs() {
            return get("blocks/waxed_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedCopper() {
            return get("blocks/waxed_exposed_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedCutCopper() {
            return get("blocks/waxed_exposed_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedCutCopperSlab() {
            return get("blocks/waxed_exposed_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedExposedCutCopperStairs() {
            return get("blocks/waxed_exposed_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedCopper() {
            return get("blocks/waxed_oxidized_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedCutCopper() {
            return get("blocks/waxed_oxidized_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedCutCopperSlab() {
            return get("blocks/waxed_oxidized_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedOxidizedCutCopperStairs() {
            return get("blocks/waxed_oxidized_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredCopper() {
            return get("blocks/waxed_weathered_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredCutCopper() {
            return get("blocks/waxed_weathered_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredCutCopperSlab() {
            return get("blocks/waxed_weathered_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waxedWeatheredCutCopperStairs() {
            return get("blocks/waxed_weathered_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredCopper() {
            return get("blocks/weathered_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredCutCopper() {
            return get("blocks/weathered_cut_copper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredCutCopperSlab() {
            return get("blocks/weathered_cut_copper_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> weatheredCutCopperStairs() {
            return get("blocks/weathered_cut_copper_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteCandle() {
            return get("blocks/white_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteCandleCake() {
            return get("blocks/white_candle_cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowCandle() {
            return get("blocks/yellow_candle");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowCandleCake() {
            return get("blocks/yellow_candle_cake");
        }

    }

    static class LootsEntityImpl extends Minecraft1162PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> axolotl() {
            return get("entities/axolotl");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> glowSquid() {
            return get("entities/glow_squid");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> goat() {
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

    static class PropertiesBlockImpl extends Minecraft1162PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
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

    static class ImagesBlockImpl extends Minecraft1160PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> amethystBlock() {
            return get("textures/block/amethyst_block.png");
        }

        @Override
        public @Nullable Resource<Image> amethystCluster() {
            return get("textures/block/amethyst_cluster.png");
        }

        @Override
        public @Nullable Resource<Image> azaleaLeaves() {
            return get("textures/block/azalea_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> azaleaPlant() {
            return get("textures/block/azalea_plant.png");
        }

        @Override
        public @Nullable Resource<Image> azaleaSide() {
            return get("textures/block/azalea_side.png");
        }

        @Override
        public @Nullable Resource<Image> azaleaTop() {
            return get("textures/block/azalea_top.png");
        }

        @Override
        public @Nullable Resource<Image> bigDripleafSide() {
            return get("textures/block/big_dripleaf_side.png");
        }

        @Override
        public @Nullable Resource<Image> bigDripleafStem() {
            return get("textures/block/big_dripleaf_stem.png");
        }

        @Override
        public @Nullable Resource<Image> bigDripleafTip() {
            return get("textures/block/big_dripleaf_tip.png");
        }

        @Override
        public @Nullable Resource<Image> bigDripleafTop() {
            return get("textures/block/big_dripleaf_top.png");
        }

        @Override
        public @Nullable Resource<Image> blackCandle() {
            return get("textures/block/black_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blackCandleLit() {
            return get("textures/block/black_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> blueCandle() {
            return get("textures/block/blue_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blueCandleLit() {
            return get("textures/block/blue_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> brownCandle() {
            return get("textures/block/brown_candle.png");
        }

        @Override
        public @Nullable Resource<Image> brownCandleLit() {
            return get("textures/block/brown_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> buddingAmethyst() {
            return get("textures/block/budding_amethyst.png");
        }

        @Override
        public @Nullable Resource<Image> calcite() {
            return get("textures/block/calcite.png");
        }

        @Override
        public @Nullable Resource<Image> candle() {
            return get("textures/block/candle.png");
        }

        @Override
        public @Nullable Resource<Image> candleLit() {
            return get("textures/block/candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> caveVines() {
            return get("textures/block/cave_vines.png");
        }

        @Override
        public @Nullable Resource<Image> caveVinesLit() {
            return get("textures/block/cave_vines_lit.png");
        }

        @Override
        public @Nullable Resource<Image> caveVinesPlant() {
            return get("textures/block/cave_vines_plant.png");
        }

        @Override
        public @Nullable Resource<Image> caveVinesPlantLit() {
            return get("textures/block/cave_vines_plant_lit.png");
        }

        @Override
        public @Nullable Resource<Image> chiseledDeepslate() {
            return get("textures/block/chiseled_deepslate.png");
        }

        @Override
        public @Nullable Resource<Image> cobbledDeepslate() {
            return get("textures/block/cobbled_deepslate.png");
        }

        @Override
        public @Nullable Resource<Image> copperBlock() {
            return get("textures/block/copper_block.png");
        }

        @Override
        public @Nullable Resource<Image> copperOre() {
            return get("textures/block/copper_ore.png");
        }

        @Override
        public @Nullable Resource<Image> crackedDeepslateBricks() {
            return get("textures/block/cracked_deepslate_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> crackedDeepslateTiles() {
            return get("textures/block/cracked_deepslate_tiles.png");
        }

        @Override
        public @Nullable Resource<Image> cutCopper() {
            return get("textures/block/cut_copper.png");
        }

        @Override
        public @Nullable Resource<Image> cyanCandle() {
            return get("textures/block/cyan_candle.png");
        }

        @Override
        public @Nullable Resource<Image> cyanCandleLit() {
            return get("textures/block/cyan_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> deepslate() {
            return get("textures/block/deepslate.png");
        }

        @Override
        public @Nullable Resource<Image> deepslateBricks() {
            return get("textures/block/deepslate_bricks.png");
        }

        @Override
        public @Nullable Resource<Image> deepslateCoalOre() {
            return get("textures/block/deepslate_coal_ore.png");
        }

        @Override
        public @Nullable Resource<Image> deepslateCopperOre() {
            return get("textures/block/deepslate_copper_ore.png");
        }

        @Override
        public @Nullable Resource<Image> deepslateDiamondOre() {
            return get("textures/block/deepslate_diamond_ore.png");
        }

        @Override
        public @Nullable Resource<Image> deepslateEmeraldOre() {
            return get("textures/block/deepslate_emerald_ore.png");
        }

        @Override
        public @Nullable Resource<Image> deepslateGoldOre() {
            return get("textures/block/deepslate_gold_ore.png");
        }

        @Override
        public @Nullable Resource<Image> deepslateIronOre() {
            return get("textures/block/deepslate_iron_ore.png");
        }

        @Override
        public @Nullable Resource<Image> deepslateLapisOre() {
            return get("textures/block/deepslate_lapis_ore.png");
        }

        @Override
        public @Nullable Resource<Image> deepslateRedstoneOre() {
            return get("textures/block/deepslate_redstone_ore.png");
        }

        @Override
        public @Nullable Resource<Image> deepslateTiles() {
            return get("textures/block/deepslate_tiles.png");
        }

        @Override
        public @Nullable Resource<Image> deepslateTop() {
            return get("textures/block/deepslate_top.png");
        }

        @Override
        public @Nullable Resource<Image> dirtPathSide() {
            return get("textures/block/dirt_path_side.png");
        }

        @Override
        public @Nullable Resource<Image> dirtPathTop() {
            return get("textures/block/dirt_path_top.png");
        }

        @Override
        public @Nullable Resource<Image> dripstoneBlock() {
            return get("textures/block/dripstone_block.png");
        }

        @Override
        public @Nullable Resource<Image> exposedCopper() {
            return get("textures/block/exposed_copper.png");
        }

        @Override
        public @Nullable Resource<Image> exposedCutCopper() {
            return get("textures/block/exposed_cut_copper.png");
        }

        @Override
        public @Nullable Resource<Image> floweringAzaleaLeaves() {
            return get("textures/block/flowering_azalea_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> floweringAzaleaSide() {
            return get("textures/block/flowering_azalea_side.png");
        }

        @Override
        public @Nullable Resource<Image> floweringAzaleaTop() {
            return get("textures/block/flowering_azalea_top.png");
        }

        @Override
        public @Nullable Resource<Image> glowItemFrame() {
            return get("textures/block/glow_item_frame.png");
        }

        @Override
        public @Nullable Resource<Image> glowLichen() {
            return get("textures/block/glow_lichen.png");
        }

        @Override
        public @Nullable Resource<Image> grayCandle() {
            return get("textures/block/gray_candle.png");
        }

        @Override
        public @Nullable Resource<Image> grayCandleLit() {
            return get("textures/block/gray_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> greenCandle() {
            return get("textures/block/green_candle.png");
        }

        @Override
        public @Nullable Resource<Image> greenCandleLit() {
            return get("textures/block/green_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> hangingRoots() {
            return get("textures/block/hanging_roots.png");
        }

        @Override
        public @Nullable Resource<Image> largeAmethystBud() {
            return get("textures/block/large_amethyst_bud.png");
        }

        @Override
        public @Nullable Resource<Image> lightBlueCandle() {
            return get("textures/block/light_blue_candle.png");
        }

        @Override
        public @Nullable Resource<Image> lightBlueCandleLit() {
            return get("textures/block/light_blue_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> lightGrayCandle() {
            return get("textures/block/light_gray_candle.png");
        }

        @Override
        public @Nullable Resource<Image> lightGrayCandleLit() {
            return get("textures/block/light_gray_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> lightningRod() {
            return get("textures/block/lightning_rod.png");
        }

        @Override
        public @Nullable Resource<Image> lightningRodOn() {
            return get("textures/block/lightning_rod_on.png");
        }

        @Override
        public @Nullable Resource<Image> limeCandle() {
            return get("textures/block/lime_candle.png");
        }

        @Override
        public @Nullable Resource<Image> limeCandleLit() {
            return get("textures/block/lime_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> magentaCandle() {
            return get("textures/block/magenta_candle.png");
        }

        @Override
        public @Nullable Resource<Image> magentaCandleLit() {
            return get("textures/block/magenta_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> mediumAmethystBud() {
            return get("textures/block/medium_amethyst_bud.png");
        }

        @Override
        public @Nullable Resource<Image> mossBlock() {
            return get("textures/block/moss_block.png");
        }

        @Override
        public @Nullable Resource<Image> orangeCandle() {
            return get("textures/block/orange_candle.png");
        }

        @Override
        public @Nullable Resource<Image> orangeCandleLit() {
            return get("textures/block/orange_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> oxidizedCopper() {
            return get("textures/block/oxidized_copper.png");
        }

        @Override
        public @Nullable Resource<Image> oxidizedCutCopper() {
            return get("textures/block/oxidized_cut_copper.png");
        }

        @Override
        public @Nullable Resource<Image> pinkCandle() {
            return get("textures/block/pink_candle.png");
        }

        @Override
        public @Nullable Resource<Image> pinkCandleLit() {
            return get("textures/block/pink_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> pointedDripstoneDownBase() {
            return get("textures/block/pointed_dripstone_down_base.png");
        }

        @Override
        public @Nullable Resource<Image> pointedDripstoneDownFrustum() {
            return get("textures/block/pointed_dripstone_down_frustum.png");
        }

        @Override
        public @Nullable Resource<Image> pointedDripstoneDownMiddle() {
            return get("textures/block/pointed_dripstone_down_middle.png");
        }

        @Override
        public @Nullable Resource<Image> pointedDripstoneDownTip() {
            return get("textures/block/pointed_dripstone_down_tip.png");
        }

        @Override
        public @Nullable Resource<Image> pointedDripstoneDownTipMerge() {
            return get("textures/block/pointed_dripstone_down_tip_merge.png");
        }

        @Override
        public @Nullable Resource<Image> pointedDripstoneUpBase() {
            return get("textures/block/pointed_dripstone_up_base.png");
        }

        @Override
        public @Nullable Resource<Image> pointedDripstoneUpFrustum() {
            return get("textures/block/pointed_dripstone_up_frustum.png");
        }

        @Override
        public @Nullable Resource<Image> pointedDripstoneUpMiddle() {
            return get("textures/block/pointed_dripstone_up_middle.png");
        }

        @Override
        public @Nullable Resource<Image> pointedDripstoneUpTip() {
            return get("textures/block/pointed_dripstone_up_tip.png");
        }

        @Override
        public @Nullable Resource<Image> pointedDripstoneUpTipMerge() {
            return get("textures/block/pointed_dripstone_up_tip_merge.png");
        }

        @Override
        public @Nullable Resource<Image> polishedDeepslate() {
            return get("textures/block/polished_deepslate.png");
        }

        @Override
        public @Nullable Resource<Image> pottedAzaleaBushPlant() {
            return get("textures/block/potted_azalea_bush_plant.png");
        }

        @Override
        public @Nullable Resource<Image> pottedAzaleaBushSide() {
            return get("textures/block/potted_azalea_bush_side.png");
        }

        @Override
        public @Nullable Resource<Image> pottedAzaleaBushTop() {
            return get("textures/block/potted_azalea_bush_top.png");
        }

        @Override
        public @Nullable Resource<Image> pottedFloweringAzaleaBushPlant() {
            return get("textures/block/potted_flowering_azalea_bush_plant.png");
        }

        @Override
        public @Nullable Resource<Image> pottedFloweringAzaleaBushSide() {
            return get("textures/block/potted_flowering_azalea_bush_side.png");
        }

        @Override
        public @Nullable Resource<Image> pottedFloweringAzaleaBushTop() {
            return get("textures/block/potted_flowering_azalea_bush_top.png");
        }

        @Override
        public @Nullable Resource<Image> powderSnow() {
            return get("textures/block/powder_snow.png");
        }

        @Override
        public @Nullable Resource<Image> purpleCandle() {
            return get("textures/block/purple_candle.png");
        }

        @Override
        public @Nullable Resource<Image> purpleCandleLit() {
            return get("textures/block/purple_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> rawCopperBlock() {
            return get("textures/block/raw_copper_block.png");
        }

        @Override
        public @Nullable Resource<Image> rawGoldBlock() {
            return get("textures/block/raw_gold_block.png");
        }

        @Override
        public @Nullable Resource<Image> rawIronBlock() {
            return get("textures/block/raw_iron_block.png");
        }

        @Override
        public @Nullable Resource<Image> redCandle() {
            return get("textures/block/red_candle.png");
        }

        @Override
        public @Nullable Resource<Image> redCandleLit() {
            return get("textures/block/red_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> rootedDirt() {
            return get("textures/block/rooted_dirt.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSensorBottom() {
            return get("textures/block/sculk_sensor_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSensorSide() {
            return get("textures/block/sculk_sensor_side.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSensorTendrilActive() {
            return get("textures/block/sculk_sensor_tendril_active.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSensorTendrilInactive() {
            return get("textures/block/sculk_sensor_tendril_inactive.png");
        }

        @Override
        public @Nullable Resource<Image> sculkSensorTop() {
            return get("textures/block/sculk_sensor_top.png");
        }

        @Override
        public @Nullable Resource<Image> smallAmethystBud() {
            return get("textures/block/small_amethyst_bud.png");
        }

        @Override
        public @Nullable Resource<Image> smallDripleafSide() {
            return get("textures/block/small_dripleaf_side.png");
        }

        @Override
        public @Nullable Resource<Image> smallDripleafStemBottom() {
            return get("textures/block/small_dripleaf_stem_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> smallDripleafStemTop() {
            return get("textures/block/small_dripleaf_stem_top.png");
        }

        @Override
        public @Nullable Resource<Image> smallDripleafTop() {
            return get("textures/block/small_dripleaf_top.png");
        }

        @Override
        public @Nullable Resource<Image> smoothBasalt() {
            return get("textures/block/smooth_basalt.png");
        }

        @Override
        public @Nullable Resource<Image> sporeBlossom() {
            return get("textures/block/spore_blossom.png");
        }

        @Override
        public @Nullable Resource<Image> sporeBlossomBase() {
            return get("textures/block/spore_blossom_base.png");
        }

        @Override
        public @Nullable Resource<Image> tintedGlass() {
            return get("textures/block/tinted_glass.png");
        }

        @Override
        public @Nullable Resource<Image> tuff() {
            return get("textures/block/tuff.png");
        }

        @Override
        public @Nullable Resource<Image> weatheredCopper() {
            return get("textures/block/weathered_copper.png");
        }

        @Override
        public @Nullable Resource<Image> weatheredCutCopper() {
            return get("textures/block/weathered_cut_copper.png");
        }

        @Override
        public @Nullable Resource<Image> whiteCandle() {
            return get("textures/block/white_candle.png");
        }

        @Override
        public @Nullable Resource<Image> whiteCandleLit() {
            return get("textures/block/white_candle_lit.png");
        }

        @Override
        public @Nullable Resource<Image> yellowCandle() {
            return get("textures/block/yellow_candle.png");
        }

        @Override
        public @Nullable Resource<Image> yellowCandleLit() {
            return get("textures/block/yellow_candle_lit.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft1162PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> axolotlAxolotlBlue() {
            return get("textures/entity/axolotl/axolotl_blue.png");
        }

        @Override
        public @Nullable Resource<Image> axolotlAxolotlCyan() {
            return get("textures/entity/axolotl/axolotl_cyan.png");
        }

        @Override
        public @Nullable Resource<Image> axolotlAxolotlGold() {
            return get("textures/entity/axolotl/axolotl_gold.png");
        }

        @Override
        public @Nullable Resource<Image> axolotlAxolotlLucy() {
            return get("textures/entity/axolotl/axolotl_lucy.png");
        }

        @Override
        public @Nullable Resource<Image> axolotlAxolotlWild() {
            return get("textures/entity/axolotl/axolotl_wild.png");
        }

        @Override
        public @Nullable Resource<Image> goatGoat() {
            return get("textures/entity/goat/goat.png");
        }

        @Override
        public @Nullable Resource<Image> squidGlowSquid() {
            return get("textures/entity/squid/glow_squid.png");
        }

        @Override
        public @Nullable Resource<Image> squidSquid() {
            return get("textures/entity/squid/squid.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft1164PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> containerBundle() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft1160PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> amethystShard() {
            return get("textures/item/amethyst_shard.png");
        }

        @Override
        public @Nullable Resource<Image> axolotlBucket() {
            return get("textures/item/axolotl_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> blackCandle() {
            return get("textures/item/black_candle.png");
        }

        @Override
        public @Nullable Resource<Image> blueCandle() {
            return get("textures/item/blue_candle.png");
        }

        @Override
        public @Nullable Resource<Image> brownCandle() {
            return get("textures/item/brown_candle.png");
        }

        @Override
        public @Nullable Resource<Image> bundle() {
            return get("textures/item/bundle.png");
        }

        @Override
        public @Nullable Resource<Image> bundleFilled() {
            return get("textures/item/bundle_filled.png");
        }

        @Override
        public @Nullable Resource<Image> candle() {
            return get("textures/item/candle.png");
        }

        @Override
        public @Nullable Resource<Image> copperIngot() {
            return get("textures/item/copper_ingot.png");
        }

        @Override
        public @Nullable Resource<Image> cyanCandle() {
            return get("textures/item/cyan_candle.png");
        }

        @Override
        public @Nullable Resource<Image> glowBerries() {
            return get("textures/item/glow_berries.png");
        }

        @Override
        public @Nullable Resource<Image> glowInkSac() {
            return get("textures/item/glow_ink_sac.png");
        }

        @Override
        public @Nullable Resource<Image> glowItemFrame() {
            return get("textures/item/glow_item_frame.png");
        }

        @Override
        public @Nullable Resource<Image> grayCandle() {
            return get("textures/item/gray_candle.png");
        }

        @Override
        public @Nullable Resource<Image> greenCandle() {
            return get("textures/item/green_candle.png");
        }

        @Override
        public @Nullable Resource<Image> light() {
            return get("textures/item/light.png");
        }

        @Override
        public @Nullable Resource<Image> light00() {
            return get("textures/item/light_00.png");
        }

        @Override
        public @Nullable Resource<Image> light01() {
            return get("textures/item/light_01.png");
        }

        @Override
        public @Nullable Resource<Image> light02() {
            return get("textures/item/light_02.png");
        }

        @Override
        public @Nullable Resource<Image> light03() {
            return get("textures/item/light_03.png");
        }

        @Override
        public @Nullable Resource<Image> light04() {
            return get("textures/item/light_04.png");
        }

        @Override
        public @Nullable Resource<Image> light05() {
            return get("textures/item/light_05.png");
        }

        @Override
        public @Nullable Resource<Image> light06() {
            return get("textures/item/light_06.png");
        }

        @Override
        public @Nullable Resource<Image> light07() {
            return get("textures/item/light_07.png");
        }

        @Override
        public @Nullable Resource<Image> light08() {
            return get("textures/item/light_08.png");
        }

        @Override
        public @Nullable Resource<Image> light09() {
            return get("textures/item/light_09.png");
        }

        @Override
        public @Nullable Resource<Image> light10() {
            return get("textures/item/light_10.png");
        }

        @Override
        public @Nullable Resource<Image> light11() {
            return get("textures/item/light_11.png");
        }

        @Override
        public @Nullable Resource<Image> light12() {
            return get("textures/item/light_12.png");
        }

        @Override
        public @Nullable Resource<Image> light13() {
            return get("textures/item/light_13.png");
        }

        @Override
        public @Nullable Resource<Image> light14() {
            return get("textures/item/light_14.png");
        }

        @Override
        public @Nullable Resource<Image> light15() {
            return get("textures/item/light_15.png");
        }

        @Override
        public @Nullable Resource<Image> lightBlueCandle() {
            return get("textures/item/light_blue_candle.png");
        }

        @Override
        public @Nullable Resource<Image> lightGrayCandle() {
            return get("textures/item/light_gray_candle.png");
        }

        @Override
        public @Nullable Resource<Image> limeCandle() {
            return get("textures/item/lime_candle.png");
        }

        @Override
        public @Nullable Resource<Image> magentaCandle() {
            return get("textures/item/magenta_candle.png");
        }

        @Override
        public @Nullable Resource<Image> orangeCandle() {
            return get("textures/item/orange_candle.png");
        }

        @Override
        public @Nullable Resource<Image> pinkCandle() {
            return get("textures/item/pink_candle.png");
        }

        @Override
        public @Nullable Resource<Image> pointedDripstone() {
            return get("textures/item/pointed_dripstone.png");
        }

        @Override
        public @Nullable Resource<Image> powderSnowBucket() {
            return get("textures/item/powder_snow_bucket.png");
        }

        @Override
        public @Nullable Resource<Image> purpleCandle() {
            return get("textures/item/purple_candle.png");
        }

        @Override
        public @Nullable Resource<Image> rawCopper() {
            return get("textures/item/raw_copper.png");
        }

        @Override
        public @Nullable Resource<Image> rawGold() {
            return get("textures/item/raw_gold.png");
        }

        @Override
        public @Nullable Resource<Image> rawIron() {
            return get("textures/item/raw_iron.png");
        }

        @Override
        public @Nullable Resource<Image> redCandle() {
            return get("textures/item/red_candle.png");
        }

        @Override
        public @Nullable Resource<Image> spyglass() {
            return get("textures/item/spyglass.png");
        }

        @Override
        public @Nullable Resource<Image> spyglassModel() {
            return get("textures/item/spyglass_model.png");
        }

        @Override
        public @Nullable Resource<Image> whiteCandle() {
            return get("textures/item/white_candle.png");
        }

        @Override
        public @Nullable Resource<Image> yellowCandle() {
            return get("textures/item/yellow_candle.png");
        }

    }

    static class ImagesMiscImpl extends Minecraft1162PlatformImpl.ImagesMiscImpl implements ImagesMisc {

        public ImagesMiscImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> powderSnowOutline() {
            return get("textures/misc/powder_snow_outline.png");
        }

        @Override
        public @Nullable Resource<Image> spyglassScope() {
            return get("textures/misc/spyglass_scope.png");
        }

        @Override
        public @Nullable Resource<Image> white() {
            return get("textures/misc/white.png");
        }

    }

    static class ImagesModelsImpl extends Minecraft1160PlatformImpl.ImagesModelsImpl implements ImagesModels {

        public ImagesModelsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

    }

    static class ImagesParticleImpl extends Minecraft1160PlatformImpl.ImagesParticleImpl implements ImagesParticle {

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> glow() {
            return get("textures/particle/glow.png");
        }

        @Override
        public @Nullable Resource<Image> vibration() {
            return get("textures/particle/vibration.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1160PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> amethystBlock() {
            return get("models/block/amethyst_block.json");
        }

        @Override
        public @Nullable Resource<Model> amethystCluster() {
            return get("models/block/amethyst_cluster.json");
        }

        @Override
        public @Nullable Resource<Model> azalea() {
            return get("models/block/azalea.json");
        }

        @Override
        public @Nullable Resource<Model> azaleaLeaves() {
            return get("models/block/azalea_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> bigDripleaf() {
            return get("models/block/big_dripleaf.json");
        }

        @Override
        public @Nullable Resource<Model> bigDripleafFullTilt() {
            return get("models/block/big_dripleaf_full_tilt.json");
        }

        @Override
        public @Nullable Resource<Model> bigDripleafPartialTilt() {
            return get("models/block/big_dripleaf_partial_tilt.json");
        }

        @Override
        public @Nullable Resource<Model> bigDripleafStem() {
            return get("models/block/big_dripleaf_stem.json");
        }

        @Override
        public @Nullable Resource<Model> blackCandleCake() {
            return get("models/block/black_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blackCandleCakeLit() {
            return get("models/block/black_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blackCandleFourCandles() {
            return get("models/block/black_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blackCandleFourCandlesLit() {
            return get("models/block/black_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blackCandleOneCandle() {
            return get("models/block/black_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blackCandleOneCandleLit() {
            return get("models/block/black_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blackCandleThreeCandles() {
            return get("models/block/black_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blackCandleThreeCandlesLit() {
            return get("models/block/black_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blackCandleTwoCandles() {
            return get("models/block/black_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blackCandleTwoCandlesLit() {
            return get("models/block/black_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blueCandleCake() {
            return get("models/block/blue_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> blueCandleCakeLit() {
            return get("models/block/blue_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blueCandleFourCandles() {
            return get("models/block/blue_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blueCandleFourCandlesLit() {
            return get("models/block/blue_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blueCandleOneCandle() {
            return get("models/block/blue_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blueCandleOneCandleLit() {
            return get("models/block/blue_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blueCandleThreeCandles() {
            return get("models/block/blue_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blueCandleThreeCandlesLit() {
            return get("models/block/blue_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> blueCandleTwoCandles() {
            return get("models/block/blue_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> blueCandleTwoCandlesLit() {
            return get("models/block/blue_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> brownCandleCake() {
            return get("models/block/brown_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> brownCandleCakeLit() {
            return get("models/block/brown_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> brownCandleFourCandles() {
            return get("models/block/brown_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> brownCandleFourCandlesLit() {
            return get("models/block/brown_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> brownCandleOneCandle() {
            return get("models/block/brown_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> brownCandleOneCandleLit() {
            return get("models/block/brown_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> brownCandleThreeCandles() {
            return get("models/block/brown_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> brownCandleThreeCandlesLit() {
            return get("models/block/brown_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> brownCandleTwoCandles() {
            return get("models/block/brown_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> brownCandleTwoCandlesLit() {
            return get("models/block/brown_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> buddingAmethyst() {
            return get("models/block/budding_amethyst.json");
        }

        @Override
        public @Nullable Resource<Model> calcite() {
            return get("models/block/calcite.json");
        }

        @Override
        public @Nullable Resource<Model> candleCake() {
            return get("models/block/candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> candleCakeLit() {
            return get("models/block/candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> candleFourCandles() {
            return get("models/block/candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> candleFourCandlesLit() {
            return get("models/block/candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> candleOneCandle() {
            return get("models/block/candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> candleOneCandleLit() {
            return get("models/block/candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> candleThreeCandles() {
            return get("models/block/candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> candleThreeCandlesLit() {
            return get("models/block/candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> candleTwoCandles() {
            return get("models/block/candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> candleTwoCandlesLit() {
            return get("models/block/candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> caveVines() {
            return get("models/block/cave_vines.json");
        }

        @Override
        public @Nullable Resource<Model> caveVinesLit() {
            return get("models/block/cave_vines_lit.json");
        }

        @Override
        public @Nullable Resource<Model> caveVinesPlant() {
            return get("models/block/cave_vines_plant.json");
        }

        @Override
        public @Nullable Resource<Model> caveVinesPlantLit() {
            return get("models/block/cave_vines_plant_lit.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledDeepslate() {
            return get("models/block/chiseled_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslate() {
            return get("models/block/cobbled_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslateSlab() {
            return get("models/block/cobbled_deepslate_slab.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslateSlabTop() {
            return get("models/block/cobbled_deepslate_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslateStairs() {
            return get("models/block/cobbled_deepslate_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslateStairsInner() {
            return get("models/block/cobbled_deepslate_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslateStairsOuter() {
            return get("models/block/cobbled_deepslate_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslateWallInventory() {
            return get("models/block/cobbled_deepslate_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslateWallPost() {
            return get("models/block/cobbled_deepslate_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslateWallSide() {
            return get("models/block/cobbled_deepslate_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslateWallSideTall() {
            return get("models/block/cobbled_deepslate_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> copperBlock() {
            return get("models/block/copper_block.json");
        }

        @Override
        public @Nullable Resource<Model> copperOre() {
            return get("models/block/copper_ore.json");
        }

        @Override
        public @Nullable Resource<Model> crackedDeepslateBricks() {
            return get("models/block/cracked_deepslate_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> crackedDeepslateTiles() {
            return get("models/block/cracked_deepslate_tiles.json");
        }

        @Override
        public @Nullable Resource<Model> cubeColumnMirrored() {
            return get("models/block/cube_column_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> cutCopper() {
            return get("models/block/cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> cutCopperSlab() {
            return get("models/block/cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> cutCopperSlabTop() {
            return get("models/block/cut_copper_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> cutCopperStairs() {
            return get("models/block/cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> cutCopperStairsInner() {
            return get("models/block/cut_copper_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> cutCopperStairsOuter() {
            return get("models/block/cut_copper_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> cyanCandleCake() {
            return get("models/block/cyan_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> cyanCandleCakeLit() {
            return get("models/block/cyan_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> cyanCandleFourCandles() {
            return get("models/block/cyan_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> cyanCandleFourCandlesLit() {
            return get("models/block/cyan_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> cyanCandleOneCandle() {
            return get("models/block/cyan_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> cyanCandleOneCandleLit() {
            return get("models/block/cyan_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> cyanCandleThreeCandles() {
            return get("models/block/cyan_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> cyanCandleThreeCandlesLit() {
            return get("models/block/cyan_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> cyanCandleTwoCandles() {
            return get("models/block/cyan_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> cyanCandleTwoCandlesLit() {
            return get("models/block/cyan_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> deepslate() {
            return get("models/block/deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBrickSlab() {
            return get("models/block/deepslate_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBrickSlabTop() {
            return get("models/block/deepslate_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBrickStairs() {
            return get("models/block/deepslate_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBrickStairsInner() {
            return get("models/block/deepslate_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBrickStairsOuter() {
            return get("models/block/deepslate_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBrickWallInventory() {
            return get("models/block/deepslate_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBrickWallPost() {
            return get("models/block/deepslate_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBrickWallSide() {
            return get("models/block/deepslate_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBrickWallSideTall() {
            return get("models/block/deepslate_brick_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBricks() {
            return get("models/block/deepslate_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateCoalOre() {
            return get("models/block/deepslate_coal_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateCopperOre() {
            return get("models/block/deepslate_copper_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateDiamondOre() {
            return get("models/block/deepslate_diamond_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateEmeraldOre() {
            return get("models/block/deepslate_emerald_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateGoldOre() {
            return get("models/block/deepslate_gold_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateIronOre() {
            return get("models/block/deepslate_iron_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateLapisOre() {
            return get("models/block/deepslate_lapis_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateMirrored() {
            return get("models/block/deepslate_mirrored.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateRedstoneOre() {
            return get("models/block/deepslate_redstone_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTileSlab() {
            return get("models/block/deepslate_tile_slab.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTileSlabTop() {
            return get("models/block/deepslate_tile_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTileStairs() {
            return get("models/block/deepslate_tile_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTileStairsInner() {
            return get("models/block/deepslate_tile_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTileStairsOuter() {
            return get("models/block/deepslate_tile_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTileWallInventory() {
            return get("models/block/deepslate_tile_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTileWallPost() {
            return get("models/block/deepslate_tile_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTileWallSide() {
            return get("models/block/deepslate_tile_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTileWallSideTall() {
            return get("models/block/deepslate_tile_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTiles() {
            return get("models/block/deepslate_tiles.json");
        }

        @Override
        public @Nullable Resource<Model> dirtPath() {
            return get("models/block/dirt_path.json");
        }

        @Override
        public @Nullable Resource<Model> dripstoneBlock() {
            return get("models/block/dripstone_block.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopper() {
            return get("models/block/exposed_copper.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCutCopper() {
            return get("models/block/exposed_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCutCopperSlab() {
            return get("models/block/exposed_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCutCopperSlabTop() {
            return get("models/block/exposed_cut_copper_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCutCopperStairs() {
            return get("models/block/exposed_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCutCopperStairsInner() {
            return get("models/block/exposed_cut_copper_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCutCopperStairsOuter() {
            return get("models/block/exposed_cut_copper_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> floweringAzalea() {
            return get("models/block/flowering_azalea.json");
        }

        @Override
        public @Nullable Resource<Model> floweringAzaleaLeaves() {
            return get("models/block/flowering_azalea_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> glowItemFrame() {
            return get("models/block/glow_item_frame.json");
        }

        @Override
        public @Nullable Resource<Model> glowItemFrameMap() {
            return get("models/block/glow_item_frame_map.json");
        }

        @Override
        public @Nullable Resource<Model> glowLichen() {
            return get("models/block/glow_lichen.json");
        }

        @Override
        public @Nullable Resource<Model> grayCandleCake() {
            return get("models/block/gray_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> grayCandleCakeLit() {
            return get("models/block/gray_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> grayCandleFourCandles() {
            return get("models/block/gray_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> grayCandleFourCandlesLit() {
            return get("models/block/gray_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> grayCandleOneCandle() {
            return get("models/block/gray_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> grayCandleOneCandleLit() {
            return get("models/block/gray_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> grayCandleThreeCandles() {
            return get("models/block/gray_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> grayCandleThreeCandlesLit() {
            return get("models/block/gray_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> grayCandleTwoCandles() {
            return get("models/block/gray_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> grayCandleTwoCandlesLit() {
            return get("models/block/gray_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> greenCandleCake() {
            return get("models/block/green_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> greenCandleCakeLit() {
            return get("models/block/green_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> greenCandleFourCandles() {
            return get("models/block/green_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> greenCandleFourCandlesLit() {
            return get("models/block/green_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> greenCandleOneCandle() {
            return get("models/block/green_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> greenCandleOneCandleLit() {
            return get("models/block/green_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> greenCandleThreeCandles() {
            return get("models/block/green_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> greenCandleThreeCandlesLit() {
            return get("models/block/green_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> greenCandleTwoCandles() {
            return get("models/block/green_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> greenCandleTwoCandlesLit() {
            return get("models/block/green_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> hangingRoots() {
            return get("models/block/hanging_roots.json");
        }

        @Override
        public @Nullable Resource<Model> largeAmethystBud() {
            return get("models/block/large_amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> lavaCauldron() {
            return get("models/block/lava_cauldron.json");
        }

        @Override
        public @Nullable Resource<Model> light() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> lightBlueCandleCake() {
            return get("models/block/light_blue_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueCandleCakeLit() {
            return get("models/block/light_blue_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueCandleFourCandles() {
            return get("models/block/light_blue_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueCandleFourCandlesLit() {
            return get("models/block/light_blue_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueCandleOneCandle() {
            return get("models/block/light_blue_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueCandleOneCandleLit() {
            return get("models/block/light_blue_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueCandleThreeCandles() {
            return get("models/block/light_blue_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueCandleThreeCandlesLit() {
            return get("models/block/light_blue_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueCandleTwoCandles() {
            return get("models/block/light_blue_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueCandleTwoCandlesLit() {
            return get("models/block/light_blue_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayCandleCake() {
            return get("models/block/light_gray_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayCandleCakeLit() {
            return get("models/block/light_gray_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayCandleFourCandles() {
            return get("models/block/light_gray_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayCandleFourCandlesLit() {
            return get("models/block/light_gray_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayCandleOneCandle() {
            return get("models/block/light_gray_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayCandleOneCandleLit() {
            return get("models/block/light_gray_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayCandleThreeCandles() {
            return get("models/block/light_gray_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayCandleThreeCandlesLit() {
            return get("models/block/light_gray_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayCandleTwoCandles() {
            return get("models/block/light_gray_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayCandleTwoCandlesLit() {
            return get("models/block/light_gray_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> lightningRod() {
            return get("models/block/lightning_rod.json");
        }

        @Override
        public @Nullable Resource<Model> lightningRodOn() {
            return get("models/block/lightning_rod_on.json");
        }

        @Override
        public @Nullable Resource<Model> limeCandleCake() {
            return get("models/block/lime_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> limeCandleCakeLit() {
            return get("models/block/lime_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> limeCandleFourCandles() {
            return get("models/block/lime_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> limeCandleFourCandlesLit() {
            return get("models/block/lime_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> limeCandleOneCandle() {
            return get("models/block/lime_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> limeCandleOneCandleLit() {
            return get("models/block/lime_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> limeCandleThreeCandles() {
            return get("models/block/lime_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> limeCandleThreeCandlesLit() {
            return get("models/block/lime_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> limeCandleTwoCandles() {
            return get("models/block/lime_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> limeCandleTwoCandlesLit() {
            return get("models/block/lime_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> magentaCandleCake() {
            return get("models/block/magenta_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> magentaCandleCakeLit() {
            return get("models/block/magenta_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> magentaCandleFourCandles() {
            return get("models/block/magenta_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> magentaCandleFourCandlesLit() {
            return get("models/block/magenta_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> magentaCandleOneCandle() {
            return get("models/block/magenta_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> magentaCandleOneCandleLit() {
            return get("models/block/magenta_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> magentaCandleThreeCandles() {
            return get("models/block/magenta_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> magentaCandleThreeCandlesLit() {
            return get("models/block/magenta_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> magentaCandleTwoCandles() {
            return get("models/block/magenta_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> magentaCandleTwoCandlesLit() {
            return get("models/block/magenta_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> mediumAmethystBud() {
            return get("models/block/medium_amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> mossBlock() {
            return get("models/block/moss_block.json");
        }

        @Override
        public @Nullable Resource<Model> mossCarpet() {
            return get("models/block/moss_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> orangeCandleCake() {
            return get("models/block/orange_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> orangeCandleCakeLit() {
            return get("models/block/orange_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> orangeCandleFourCandles() {
            return get("models/block/orange_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> orangeCandleFourCandlesLit() {
            return get("models/block/orange_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> orangeCandleOneCandle() {
            return get("models/block/orange_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> orangeCandleOneCandleLit() {
            return get("models/block/orange_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> orangeCandleThreeCandles() {
            return get("models/block/orange_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> orangeCandleThreeCandlesLit() {
            return get("models/block/orange_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> orangeCandleTwoCandles() {
            return get("models/block/orange_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> orangeCandleTwoCandlesLit() {
            return get("models/block/orange_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopper() {
            return get("models/block/oxidized_copper.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCutCopper() {
            return get("models/block/oxidized_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCutCopperSlab() {
            return get("models/block/oxidized_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCutCopperSlabTop() {
            return get("models/block/oxidized_cut_copper_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCutCopperStairs() {
            return get("models/block/oxidized_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCutCopperStairsInner() {
            return get("models/block/oxidized_cut_copper_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCutCopperStairsOuter() {
            return get("models/block/oxidized_cut_copper_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> pinkCandleCake() {
            return get("models/block/pink_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> pinkCandleCakeLit() {
            return get("models/block/pink_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> pinkCandleFourCandles() {
            return get("models/block/pink_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> pinkCandleFourCandlesLit() {
            return get("models/block/pink_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> pinkCandleOneCandle() {
            return get("models/block/pink_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> pinkCandleOneCandleLit() {
            return get("models/block/pink_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> pinkCandleThreeCandles() {
            return get("models/block/pink_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> pinkCandleThreeCandlesLit() {
            return get("models/block/pink_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> pinkCandleTwoCandles() {
            return get("models/block/pink_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> pinkCandleTwoCandlesLit() {
            return get("models/block/pink_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> pointedDripstone() {
            return get("models/block/pointed_dripstone.json");
        }

        @Override
        public @Nullable Resource<Model> pointedDripstoneDownBase() {
            return get("models/block/pointed_dripstone_down_base.json");
        }

        @Override
        public @Nullable Resource<Model> pointedDripstoneDownFrustum() {
            return get("models/block/pointed_dripstone_down_frustum.json");
        }

        @Override
        public @Nullable Resource<Model> pointedDripstoneDownMiddle() {
            return get("models/block/pointed_dripstone_down_middle.json");
        }

        @Override
        public @Nullable Resource<Model> pointedDripstoneDownTip() {
            return get("models/block/pointed_dripstone_down_tip.json");
        }

        @Override
        public @Nullable Resource<Model> pointedDripstoneDownTipMerge() {
            return get("models/block/pointed_dripstone_down_tip_merge.json");
        }

        @Override
        public @Nullable Resource<Model> pointedDripstoneUpBase() {
            return get("models/block/pointed_dripstone_up_base.json");
        }

        @Override
        public @Nullable Resource<Model> pointedDripstoneUpFrustum() {
            return get("models/block/pointed_dripstone_up_frustum.json");
        }

        @Override
        public @Nullable Resource<Model> pointedDripstoneUpMiddle() {
            return get("models/block/pointed_dripstone_up_middle.json");
        }

        @Override
        public @Nullable Resource<Model> pointedDripstoneUpTip() {
            return get("models/block/pointed_dripstone_up_tip.json");
        }

        @Override
        public @Nullable Resource<Model> pointedDripstoneUpTipMerge() {
            return get("models/block/pointed_dripstone_up_tip_merge.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslate() {
            return get("models/block/polished_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslateSlab() {
            return get("models/block/polished_deepslate_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslateSlabTop() {
            return get("models/block/polished_deepslate_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslateStairs() {
            return get("models/block/polished_deepslate_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslateStairsInner() {
            return get("models/block/polished_deepslate_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslateStairsOuter() {
            return get("models/block/polished_deepslate_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslateWallInventory() {
            return get("models/block/polished_deepslate_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslateWallPost() {
            return get("models/block/polished_deepslate_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslateWallSide() {
            return get("models/block/polished_deepslate_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslateWallSideTall() {
            return get("models/block/polished_deepslate_wall_side_tall.json");
        }

        @Override
        public @Nullable Resource<Model> pottedAzaleaBush() {
            return get("models/block/potted_azalea_bush.json");
        }

        @Override
        public @Nullable Resource<Model> pottedFloweringAzaleaBush() {
            return get("models/block/potted_flowering_azalea_bush.json");
        }

        @Override
        public @Nullable Resource<Model> powderSnow() {
            return get("models/block/powder_snow.json");
        }

        @Override
        public @Nullable Resource<Model> powderSnowCauldronFull() {
            return get("models/block/powder_snow_cauldron_full.json");
        }

        @Override
        public @Nullable Resource<Model> powderSnowCauldronLevel1() {
            return get("models/block/powder_snow_cauldron_level1.json");
        }

        @Override
        public @Nullable Resource<Model> powderSnowCauldronLevel2() {
            return get("models/block/powder_snow_cauldron_level2.json");
        }

        @Override
        public @Nullable Resource<Model> purpleCandleCake() {
            return get("models/block/purple_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> purpleCandleCakeLit() {
            return get("models/block/purple_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> purpleCandleFourCandles() {
            return get("models/block/purple_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> purpleCandleFourCandlesLit() {
            return get("models/block/purple_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> purpleCandleOneCandle() {
            return get("models/block/purple_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> purpleCandleOneCandleLit() {
            return get("models/block/purple_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> purpleCandleThreeCandles() {
            return get("models/block/purple_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> purpleCandleThreeCandlesLit() {
            return get("models/block/purple_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> purpleCandleTwoCandles() {
            return get("models/block/purple_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> purpleCandleTwoCandlesLit() {
            return get("models/block/purple_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> rawCopperBlock() {
            return get("models/block/raw_copper_block.json");
        }

        @Override
        public @Nullable Resource<Model> rawGoldBlock() {
            return get("models/block/raw_gold_block.json");
        }

        @Override
        public @Nullable Resource<Model> rawIronBlock() {
            return get("models/block/raw_iron_block.json");
        }

        @Override
        public @Nullable Resource<Model> redCandleCake() {
            return get("models/block/red_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> redCandleCakeLit() {
            return get("models/block/red_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> redCandleFourCandles() {
            return get("models/block/red_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> redCandleFourCandlesLit() {
            return get("models/block/red_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> redCandleOneCandle() {
            return get("models/block/red_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> redCandleOneCandleLit() {
            return get("models/block/red_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> redCandleThreeCandles() {
            return get("models/block/red_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> redCandleThreeCandlesLit() {
            return get("models/block/red_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> redCandleTwoCandles() {
            return get("models/block/red_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> redCandleTwoCandlesLit() {
            return get("models/block/red_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> rootedDirt() {
            return get("models/block/rooted_dirt.json");
        }

        @Override
        public @Nullable Resource<Model> sculkSensor() {
            return get("models/block/sculk_sensor.json");
        }

        @Override
        public @Nullable Resource<Model> sculkSensorActive() {
            return get("models/block/sculk_sensor_active.json");
        }

        @Override
        public @Nullable Resource<Model> sculkSensorInactive() {
            return get("models/block/sculk_sensor_inactive.json");
        }

        @Override
        public @Nullable Resource<Model> smallAmethystBud() {
            return get("models/block/small_amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> smallDripleafBottom() {
            return get("models/block/small_dripleaf_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> smallDripleafTop() {
            return get("models/block/small_dripleaf_top.json");
        }

        @Override
        public @Nullable Resource<Model> smoothBasalt() {
            return get("models/block/smooth_basalt.json");
        }

        @Override
        public @Nullable Resource<Model> sporeBlossom() {
            return get("models/block/spore_blossom.json");
        }

        @Override
        public @Nullable Resource<Model> templateAzalea() {
            return get("models/block/template_azalea.json");
        }

        @Override
        public @Nullable Resource<Model> templateCakeWithCandle() {
            return get("models/block/template_cake_with_candle.json");
        }

        @Override
        public @Nullable Resource<Model> templateCandle() {
            return get("models/block/template_candle.json");
        }

        @Override
        public @Nullable Resource<Model> templateCauldronFull() {
            return get("models/block/template_cauldron_full.json");
        }

        @Override
        public @Nullable Resource<Model> templateCauldronLevel1() {
            return get("models/block/template_cauldron_level1.json");
        }

        @Override
        public @Nullable Resource<Model> templateCauldronLevel2() {
            return get("models/block/template_cauldron_level2.json");
        }

        @Override
        public @Nullable Resource<Model> templateFourCandles() {
            return get("models/block/template_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> templateItemFrame() {
            return get("models/block/template_item_frame.json");
        }

        @Override
        public @Nullable Resource<Model> templateItemFrameMap() {
            return get("models/block/template_item_frame_map.json");
        }

        @Override
        public @Nullable Resource<Model> templatePottedAzaleaBush() {
            return get("models/block/template_potted_azalea_bush.json");
        }

        @Override
        public @Nullable Resource<Model> templateThreeCandles() {
            return get("models/block/template_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> templateTwoCandles() {
            return get("models/block/template_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> tintedGlass() {
            return get("models/block/tinted_glass.json");
        }

        @Override
        public @Nullable Resource<Model> tuff() {
            return get("models/block/tuff.json");
        }

        @Override
        public @Nullable Resource<Model> waterCauldronFull() {
            return get("models/block/water_cauldron_full.json");
        }

        @Override
        public @Nullable Resource<Model> waterCauldronLevel1() {
            return get("models/block/water_cauldron_level1.json");
        }

        @Override
        public @Nullable Resource<Model> waterCauldronLevel2() {
            return get("models/block/water_cauldron_level2.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopper() {
            return get("models/block/weathered_copper.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCutCopper() {
            return get("models/block/weathered_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCutCopperSlab() {
            return get("models/block/weathered_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCutCopperSlabTop() {
            return get("models/block/weathered_cut_copper_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCutCopperStairs() {
            return get("models/block/weathered_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCutCopperStairsInner() {
            return get("models/block/weathered_cut_copper_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCutCopperStairsOuter() {
            return get("models/block/weathered_cut_copper_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> whiteCandleCake() {
            return get("models/block/white_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> whiteCandleCakeLit() {
            return get("models/block/white_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> whiteCandleFourCandles() {
            return get("models/block/white_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> whiteCandleFourCandlesLit() {
            return get("models/block/white_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> whiteCandleOneCandle() {
            return get("models/block/white_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> whiteCandleOneCandleLit() {
            return get("models/block/white_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> whiteCandleThreeCandles() {
            return get("models/block/white_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> whiteCandleThreeCandlesLit() {
            return get("models/block/white_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> whiteCandleTwoCandles() {
            return get("models/block/white_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> whiteCandleTwoCandlesLit() {
            return get("models/block/white_candle_two_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> yellowCandleCake() {
            return get("models/block/yellow_candle_cake.json");
        }

        @Override
        public @Nullable Resource<Model> yellowCandleCakeLit() {
            return get("models/block/yellow_candle_cake_lit.json");
        }

        @Override
        public @Nullable Resource<Model> yellowCandleFourCandles() {
            return get("models/block/yellow_candle_four_candles.json");
        }

        @Override
        public @Nullable Resource<Model> yellowCandleFourCandlesLit() {
            return get("models/block/yellow_candle_four_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> yellowCandleOneCandle() {
            return get("models/block/yellow_candle_one_candle.json");
        }

        @Override
        public @Nullable Resource<Model> yellowCandleOneCandleLit() {
            return get("models/block/yellow_candle_one_candle_lit.json");
        }

        @Override
        public @Nullable Resource<Model> yellowCandleThreeCandles() {
            return get("models/block/yellow_candle_three_candles.json");
        }

        @Override
        public @Nullable Resource<Model> yellowCandleThreeCandlesLit() {
            return get("models/block/yellow_candle_three_candles_lit.json");
        }

        @Override
        public @Nullable Resource<Model> yellowCandleTwoCandles() {
            return get("models/block/yellow_candle_two_candles.json");
        }

        @Override
        public @Nullable Resource<Model> yellowCandleTwoCandlesLit() {
            return get("models/block/yellow_candle_two_candles_lit.json");
        }

    }

    static class ModelsItemImpl extends Minecraft1162PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> amethystBlock() {
            return get("models/item/amethyst_block.json");
        }

        @Override
        public @Nullable Resource<Model> amethystBud() {
            return get("models/item/amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> amethystCluster() {
            return get("models/item/amethyst_cluster.json");
        }

        @Override
        public @Nullable Resource<Model> amethystShard() {
            return get("models/item/amethyst_shard.json");
        }

        @Override
        public @Nullable Resource<Model> axolotlBucket() {
            return get("models/item/axolotl_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> axolotlSpawnEgg() {
            return get("models/item/axolotl_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> azalea() {
            return get("models/item/azalea.json");
        }

        @Override
        public @Nullable Resource<Model> azaleaLeaves() {
            return get("models/item/azalea_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> bigDripleaf() {
            return get("models/item/big_dripleaf.json");
        }

        @Override
        public @Nullable Resource<Model> blackCandle() {
            return get("models/item/black_candle.json");
        }

        @Override
        public @Nullable Resource<Model> blueCandle() {
            return get("models/item/blue_candle.json");
        }

        @Override
        public @Nullable Resource<Model> brownCandle() {
            return get("models/item/brown_candle.json");
        }

        @Override
        public @Nullable Resource<Model> buddingAmethyst() {
            return get("models/item/budding_amethyst.json");
        }

        @Override
        public @Nullable Resource<Model> bundle() {
            return get("models/item/bundle.json");
        }

        @Override
        public @Nullable Resource<Model> bundleFilled() {
            return get("models/item/bundle_filled.json");
        }

        @Override
        public @Nullable Resource<Model> calcite() {
            return get("models/item/calcite.json");
        }

        @Override
        public @Nullable Resource<Model> candle() {
            return get("models/item/candle.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledDeepslate() {
            return get("models/item/chiseled_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslate() {
            return get("models/item/cobbled_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslateSlab() {
            return get("models/item/cobbled_deepslate_slab.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslateStairs() {
            return get("models/item/cobbled_deepslate_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> cobbledDeepslateWall() {
            return get("models/item/cobbled_deepslate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> copperBlock() {
            return get("models/item/copper_block.json");
        }

        @Override
        public @Nullable Resource<Model> copperIngot() {
            return get("models/item/copper_ingot.json");
        }

        @Override
        public @Nullable Resource<Model> copperOre() {
            return get("models/item/copper_ore.json");
        }

        @Override
        public @Nullable Resource<Model> crackedDeepslateBricks() {
            return get("models/item/cracked_deepslate_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> crackedDeepslateTiles() {
            return get("models/item/cracked_deepslate_tiles.json");
        }

        @Override
        public @Nullable Resource<Model> cutCopper() {
            return get("models/item/cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> cutCopperSlab() {
            return get("models/item/cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> cutCopperStairs() {
            return get("models/item/cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> cyanCandle() {
            return get("models/item/cyan_candle.json");
        }

        @Override
        public @Nullable Resource<Model> deepslate() {
            return get("models/item/deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBrickSlab() {
            return get("models/item/deepslate_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBrickStairs() {
            return get("models/item/deepslate_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBrickWall() {
            return get("models/item/deepslate_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateBricks() {
            return get("models/item/deepslate_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateCoalOre() {
            return get("models/item/deepslate_coal_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateCopperOre() {
            return get("models/item/deepslate_copper_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateDiamondOre() {
            return get("models/item/deepslate_diamond_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateEmeraldOre() {
            return get("models/item/deepslate_emerald_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateGoldOre() {
            return get("models/item/deepslate_gold_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateIronOre() {
            return get("models/item/deepslate_iron_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateLapisOre() {
            return get("models/item/deepslate_lapis_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateRedstoneOre() {
            return get("models/item/deepslate_redstone_ore.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTileSlab() {
            return get("models/item/deepslate_tile_slab.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTileStairs() {
            return get("models/item/deepslate_tile_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTileWall() {
            return get("models/item/deepslate_tile_wall.json");
        }

        @Override
        public @Nullable Resource<Model> deepslateTiles() {
            return get("models/item/deepslate_tiles.json");
        }

        @Override
        public @Nullable Resource<Model> dirtPath() {
            return get("models/item/dirt_path.json");
        }

        @Override
        public @Nullable Resource<Model> dripstoneBlock() {
            return get("models/item/dripstone_block.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCopper() {
            return get("models/item/exposed_copper.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCutCopper() {
            return get("models/item/exposed_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCutCopperSlab() {
            return get("models/item/exposed_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> exposedCutCopperStairs() {
            return get("models/item/exposed_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> floweringAzalea() {
            return get("models/item/flowering_azalea.json");
        }

        @Override
        public @Nullable Resource<Model> floweringAzaleaLeaves() {
            return get("models/item/flowering_azalea_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> glowBerries() {
            return get("models/item/glow_berries.json");
        }

        @Override
        public @Nullable Resource<Model> glowInkSac() {
            return get("models/item/glow_ink_sac.json");
        }

        @Override
        public @Nullable Resource<Model> glowItemFrame() {
            return get("models/item/glow_item_frame.json");
        }

        @Override
        public @Nullable Resource<Model> glowLichen() {
            return get("models/item/glow_lichen.json");
        }

        @Override
        public @Nullable Resource<Model> glowSquidSpawnEgg() {
            return get("models/item/glow_squid_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> goatSpawnEgg() {
            return get("models/item/goat_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> grayCandle() {
            return get("models/item/gray_candle.json");
        }

        @Override
        public @Nullable Resource<Model> greenCandle() {
            return get("models/item/green_candle.json");
        }

        @Override
        public @Nullable Resource<Model> hangingRoots() {
            return get("models/item/hanging_roots.json");
        }

        @Override
        public @Nullable Resource<Model> infestedDeepslate() {
            return get("models/item/infested_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> largeAmethystBud() {
            return get("models/item/large_amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> light() {
            return get("models/item/light.json");
        }

        @Override
        public @Nullable Resource<Model> light00() {
            return get("models/item/light_00.json");
        }

        @Override
        public @Nullable Resource<Model> light01() {
            return get("models/item/light_01.json");
        }

        @Override
        public @Nullable Resource<Model> light02() {
            return get("models/item/light_02.json");
        }

        @Override
        public @Nullable Resource<Model> light03() {
            return get("models/item/light_03.json");
        }

        @Override
        public @Nullable Resource<Model> light04() {
            return get("models/item/light_04.json");
        }

        @Override
        public @Nullable Resource<Model> light05() {
            return get("models/item/light_05.json");
        }

        @Override
        public @Nullable Resource<Model> light06() {
            return get("models/item/light_06.json");
        }

        @Override
        public @Nullable Resource<Model> light07() {
            return get("models/item/light_07.json");
        }

        @Override
        public @Nullable Resource<Model> light08() {
            return get("models/item/light_08.json");
        }

        @Override
        public @Nullable Resource<Model> light09() {
            return get("models/item/light_09.json");
        }

        @Override
        public @Nullable Resource<Model> light10() {
            return get("models/item/light_10.json");
        }

        @Override
        public @Nullable Resource<Model> light11() {
            return get("models/item/light_11.json");
        }

        @Override
        public @Nullable Resource<Model> light12() {
            return get("models/item/light_12.json");
        }

        @Override
        public @Nullable Resource<Model> light13() {
            return get("models/item/light_13.json");
        }

        @Override
        public @Nullable Resource<Model> light14() {
            return get("models/item/light_14.json");
        }

        @Override
        public @Nullable Resource<Model> light15() {
            return get("models/item/light_15.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueCandle() {
            return get("models/item/light_blue_candle.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayCandle() {
            return get("models/item/light_gray_candle.json");
        }

        @Override
        public @Nullable Resource<Model> lightningRod() {
            return get("models/item/lightning_rod.json");
        }

        @Override
        public @Nullable Resource<Model> limeCandle() {
            return get("models/item/lime_candle.json");
        }

        @Override
        public @Nullable Resource<Model> magentaCandle() {
            return get("models/item/magenta_candle.json");
        }

        @Override
        public @Nullable Resource<Model> mediumAmethystBud() {
            return get("models/item/medium_amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> mossBlock() {
            return get("models/item/moss_block.json");
        }

        @Override
        public @Nullable Resource<Model> mossCarpet() {
            return get("models/item/moss_carpet.json");
        }

        @Override
        public @Nullable Resource<Model> orangeCandle() {
            return get("models/item/orange_candle.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCopper() {
            return get("models/item/oxidized_copper.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCutCopper() {
            return get("models/item/oxidized_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCutCopperSlab() {
            return get("models/item/oxidized_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> oxidizedCutCopperStairs() {
            return get("models/item/oxidized_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> pinkCandle() {
            return get("models/item/pink_candle.json");
        }

        @Override
        public @Nullable Resource<Model> pointedDripstone() {
            return get("models/item/pointed_dripstone.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslate() {
            return get("models/item/polished_deepslate.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslateSlab() {
            return get("models/item/polished_deepslate_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslateStairs() {
            return get("models/item/polished_deepslate_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDeepslateWall() {
            return get("models/item/polished_deepslate_wall.json");
        }

        @Override
        public @Nullable Resource<Model> powderSnowBucket() {
            return get("models/item/powder_snow_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> purpleCandle() {
            return get("models/item/purple_candle.json");
        }

        @Override
        public @Nullable Resource<Model> rawCopper() {
            return get("models/item/raw_copper.json");
        }

        @Override
        public @Nullable Resource<Model> rawCopperBlock() {
            return get("models/item/raw_copper_block.json");
        }

        @Override
        public @Nullable Resource<Model> rawGold() {
            return get("models/item/raw_gold.json");
        }

        @Override
        public @Nullable Resource<Model> rawGoldBlock() {
            return get("models/item/raw_gold_block.json");
        }

        @Override
        public @Nullable Resource<Model> rawIron() {
            return get("models/item/raw_iron.json");
        }

        @Override
        public @Nullable Resource<Model> rawIronBlock() {
            return get("models/item/raw_iron_block.json");
        }

        @Override
        public @Nullable Resource<Model> redCandle() {
            return get("models/item/red_candle.json");
        }

        @Override
        public @Nullable Resource<Model> rootedDirt() {
            return get("models/item/rooted_dirt.json");
        }

        @Override
        public @Nullable Resource<Model> sculkSensor() {
            return get("models/item/sculk_sensor.json");
        }

        @Override
        public @Nullable Resource<Model> smallAmethystBud() {
            return get("models/item/small_amethyst_bud.json");
        }

        @Override
        public @Nullable Resource<Model> smallDripleaf() {
            return get("models/item/small_dripleaf.json");
        }

        @Override
        public @Nullable Resource<Model> smoothBasalt() {
            return get("models/item/smooth_basalt.json");
        }

        @Override
        public @Nullable Resource<Model> sporeBlossom() {
            return get("models/item/spore_blossom.json");
        }

        @Override
        public @Nullable Resource<Model> spyglass() {
            return get("models/item/spyglass.json");
        }

        @Override
        public @Nullable Resource<Model> spyglassInHand() {
            return get("models/item/spyglass_in_hand.json");
        }

        @Override
        public @Nullable Resource<Model> tintedGlass() {
            return get("models/item/tinted_glass.json");
        }

        @Override
        public @Nullable Resource<Model> tuff() {
            return get("models/item/tuff.json");
        }

        @Override
        public @Nullable Resource<Model> waxedCopperBlock() {
            return get("models/item/waxed_copper_block.json");
        }

        @Override
        public @Nullable Resource<Model> waxedCutCopper() {
            return get("models/item/waxed_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> waxedCutCopperSlab() {
            return get("models/item/waxed_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> waxedCutCopperStairs() {
            return get("models/item/waxed_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> waxedExposedCopper() {
            return get("models/item/waxed_exposed_copper.json");
        }

        @Override
        public @Nullable Resource<Model> waxedExposedCutCopper() {
            return get("models/item/waxed_exposed_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> waxedExposedCutCopperSlab() {
            return get("models/item/waxed_exposed_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> waxedExposedCutCopperStairs() {
            return get("models/item/waxed_exposed_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> waxedOxidizedCopper() {
            return get("models/item/waxed_oxidized_copper.json");
        }

        @Override
        public @Nullable Resource<Model> waxedOxidizedCutCopper() {
            return get("models/item/waxed_oxidized_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> waxedOxidizedCutCopperSlab() {
            return get("models/item/waxed_oxidized_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> waxedOxidizedCutCopperStairs() {
            return get("models/item/waxed_oxidized_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> waxedWeatheredCopper() {
            return get("models/item/waxed_weathered_copper.json");
        }

        @Override
        public @Nullable Resource<Model> waxedWeatheredCutCopper() {
            return get("models/item/waxed_weathered_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> waxedWeatheredCutCopperSlab() {
            return get("models/item/waxed_weathered_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> waxedWeatheredCutCopperStairs() {
            return get("models/item/waxed_weathered_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCopper() {
            return get("models/item/weathered_copper.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCutCopper() {
            return get("models/item/weathered_cut_copper.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCutCopperSlab() {
            return get("models/item/weathered_cut_copper_slab.json");
        }

        @Override
        public @Nullable Resource<Model> weatheredCutCopperStairs() {
            return get("models/item/weathered_cut_copper_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> whiteCandle() {
            return get("models/item/white_candle.json");
        }

        @Override
        public @Nullable Resource<Model> yellowCandle() {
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

    static class ColorsMapImpl extends Minecraft1160PlatformImpl.ColorsMapImpl implements ColorsMap {

        @Override
        public @Nullable Color deepslate() {
            return MinecraftColors.resolve("map/deepslate");
        }

        @Override
        public @Nullable Color glowLichen() {
            return MinecraftColors.resolve("map/glow_lichen");
        }

        @Override
        public @Nullable Color rawIron() {
            return MinecraftColors.resolve("map/raw_iron");
        }

    }

}
