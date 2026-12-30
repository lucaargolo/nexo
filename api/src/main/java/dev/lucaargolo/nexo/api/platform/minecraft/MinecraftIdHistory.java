package dev.lucaargolo.nexo.api.platform.minecraft;

import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.unit.Unit;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Bidirectional history of vanilla Minecraft identifier renames across game versions
 * (items, blocks, data components, entity attributes, block state properties, entities,
 * biomes, structures, particles, sounds, loot tables, and tags).
 * Allows data-driven loaders to resolve both legacy (1.12–1.20) and newer (1.21.2+ / 26.x)
 * Minecraft identifiers against whichever version is currently running.
 */
public final class MinecraftIdHistory {

    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull List<@NotNull String>>> FEATURE_ALIASES;
    private static final @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull List<@NotNull String>>> TAG_ALIASES;
    private static final @NotNull Map<@NotNull String, @NotNull Map<@NotNull Integer, @NotNull String>> LEGACY_METADATA;

    static {
        Map<Feature.Type<?, ?>, Map<String, List<String>>> features = new HashMap<>();
        Map<String, List<String>> items = new HashMap<>();

        // 1.12 -> 1.13+ item/block renames
        alias(items, "reeds", "sugar_cane");
        alias(items, "waterlily", "lily_pad");
        alias(items, "netherbrick", "nether_brick");
        alias(items, "slime", "slime_block");
        alias(items, "melon_block", "melon");
        alias(items, "speckled_melon", "glistering_melon_slice");
        alias(items, "clownfish", "tropical_fish");
        alias(items, "cooked_fish", "cooked_cod");
        alias(items, "fish", "cod");
        alias(items, "golden_rail", "powered_rail");
        alias(items, "noteblock", "note_block");
        alias(items, "web", "cobweb");
        alias(items, "tallgrass", "short_grass", "grass");
        alias(items, "deadbush", "dead_bush");
        alias(items, "yellow_flower", "dandelion");
        alias(items, "red_flower", "poppy");
        alias(items, "double_plant", "sunflower");
        alias(items, "brick_block", "bricks");
        alias(items, "mob_spawner", "spawner");
        alias(items, "lit_pumpkin", "jack_o_lantern");
        alias(items, "lit_furnace", "furnace");
        alias(items, "unlit_redstone_torch", "redstone_torch");
        alias(items, "unpowered_repeater", "powered_repeater", "repeater");
        alias(items, "unpowered_comparator", "powered_comparator", "comparator");
        alias(items, "planks", "oak_planks");
        alias(items, "log", "oak_log");
        alias(items, "log2", "acacia_log");
        alias(items, "leaves", "oak_leaves");
        alias(items, "leaves2", "acacia_leaves");
        alias(items, "sapling", "oak_sapling");
        alias(items, "wooden_slab", "oak_slab");
        alias(items, "stone_slab", "smooth_stone_slab");
        alias(items, "stone_slab2", "red_sandstone_slab");
        alias(items, "chorus_fruit_popped", "popped_chorus_fruit");
        alias(items, "wooden_stairs", "oak_stairs");
        alias(items, "trapdoor", "oak_trapdoor");
        alias(items, "wooden_pressure_plate", "oak_pressure_plate");
        alias(items, "wooden_button", "oak_button");
        alias(items, "wooden_door", "oak_door");
        alias(items, "fence", "oak_fence");
        alias(items, "fence_gate", "oak_fence_gate");
        alias(items, "boat", "oak_boat");
        alias(items, "chest_boat", "oak_chest_boat");
        alias(items, "standing_sign", "sign", "oak_sign");
        alias(items, "wall_sign", "oak_wall_sign");
        alias(items, "wool", "white_wool");
        alias(items, "carpet", "white_carpet");
        alias(items, "stained_glass", "white_stained_glass");
        alias(items, "stained_glass_pane", "white_stained_glass_pane");
        alias(items, "concrete", "white_concrete");
        alias(items, "concrete_powder", "white_concrete_powder");
        alias(items, "bed", "red_bed");
        alias(items, "banner", "standing_banner", "white_banner");
        alias(items, "wall_banner", "white_wall_banner");
        alias(items, "skull", "skeleton_skull");
        alias(items, "dye", "ink_sac");
        alias(items, "snow_layer", "snow");
        alias(items, "snow", "snow_block");
        alias(items, "hardened_clay", "terracotta");
        alias(items, "stained_hardened_clay", "white_terracotta");
        alias(items, "silver_wool", "light_gray_wool");
        alias(items, "silver_carpet", "light_gray_carpet");
        alias(items, "silver_stained_glass", "light_gray_stained_glass");
        alias(items, "silver_stained_glass_pane", "light_gray_stained_glass_pane");
        alias(items, "silver_terracotta", "light_gray_terracotta");
        alias(items, "silver_glazed_terracotta", "light_gray_glazed_terracotta");
        alias(items, "silver_concrete", "light_gray_concrete");
        alias(items, "silver_concrete_powder", "light_gray_concrete_powder");
        alias(items, "silver_shulker_box", "light_gray_shulker_box");
        alias(items, "silver_bed", "light_gray_bed");
        alias(items, "silver_banner", "light_gray_banner");
        alias(items, "silver_dye", "light_gray_dye");
        alias(items, "magma", "magma_block");
        alias(items, "red_nether_brick", "red_nether_bricks");
        alias(items, "nether_brick", "nether_bricks");
        alias(items, "stone_stairs", "cobblestone_stairs");
        alias(items, "stonebrick", "stone_bricks");
        alias(items, "quartz_ore", "nether_quartz_ore");
        alias(items, "end_bricks", "end_stone_bricks");
        alias(items, "record_13", "music_disc_13");
        alias(items, "record_cat", "music_disc_cat");
        alias(items, "record_blocks", "music_disc_blocks");
        alias(items, "record_chirp", "music_disc_chirp");
        alias(items, "record_far", "music_disc_far");
        alias(items, "record_mall", "music_disc_mall");
        alias(items, "record_mellohi", "music_disc_mellohi");
        alias(items, "record_stal", "music_disc_stal");
        alias(items, "record_strad", "music_disc_strad");
        alias(items, "record_ward", "music_disc_ward");
        alias(items, "record_11", "music_disc_11");
        alias(items, "record_wait", "music_disc_wait");
        alias(items, "gold_horse_armor", "golden_horse_armor");

        // 1.13 -> 1.14+ renames
        alias(items, "cactus_green", "green_dye");
        alias(items, "dandelion_yellow", "yellow_dye");
        alias(items, "rose_red", "red_dye");

        // 1.15 -> 1.16+ renames
        alias(items, "zombie_pigman_spawn_egg", "zombified_piglin_spawn_egg");

        // 1.16 -> 1.17+ renames
        alias(items, "grass_path", "dirt_path");

        // 1.19 -> 1.20+ renames
        alias(items, "pottery_shard_archer", "archer_pottery_sherd");
        alias(items, "pottery_shard_arms_up", "arms_up_pottery_sherd");
        alias(items, "pottery_shard_prize", "prize_pottery_sherd");
        alias(items, "pottery_shard_skull", "skull_pottery_sherd");

        // 1.20.2 -> 1.20.3+ renames
        alias(items, "grass", "short_grass");

        // 1.20.4 -> 1.20.5+ renames
        alias(items, "scute", "turtle_scute");

        // 1.21.1 -> 1.21.9+ / 26.x renames
        alias(items, "chain", "iron_chain");

        features.put(Feature.Type.ITEM, freeze(items));
        features.put(Feature.Type.BLOCK, freeze(items));

        // Data component & entity attribute renames (Feature.Type.DATA)
        Map<String, List<String>> data = new HashMap<>();
        alias(data, "fire_resistant", "damage_resistant");
        alias(data, "hide_tooltip", "tooltip_display");
        alias(data, "hide_additional_tooltip", "tooltip_display");
        alias(data, "generic.armor", "generic/armor", "armor");
        alias(data, "generic.armor_toughness", "generic/armor_toughness", "armor_toughness");
        alias(data, "generic.attack_damage", "generic/attack_damage", "attack_damage");
        alias(data, "generic.attack_knockback", "generic/attack_knockback", "attack_knockback");
        alias(data, "generic.attack_speed", "generic/attack_speed", "attack_speed");
        alias(data, "generic.burning_time", "generic/burning_time", "burning_time");
        alias(data, "generic.explosion_knockback_resistance", "generic/explosion_knockback_resistance", "explosion_knockback_resistance");
        alias(data, "generic.fall_damage_multiplier", "generic/fall_damage_multiplier", "fall_damage_multiplier");
        alias(data, "generic.flying_speed", "generic/flying_speed", "flying_speed");
        alias(data, "generic.follow_range", "generic/follow_range", "follow_range");
        alias(data, "generic.gravity", "generic/gravity", "gravity");
        alias(data, "horse.jump_strength", "generic.jump_strength", "generic/jump_strength", "jump_strength");
        alias(data, "generic.knockback_resistance", "generic/knockback_resistance", "knockback_resistance");
        alias(data, "generic.luck", "generic/luck", "luck");
        alias(data, "generic.max_absorption", "generic/max_absorption", "max_absorption");
        alias(data, "generic.max_health", "generic/max_health", "max_health");
        alias(data, "generic.movement_efficiency", "generic/movement_efficiency", "movement_efficiency");
        alias(data, "generic.movement_speed", "generic/movement_speed", "movement_speed");
        alias(data, "generic.oxygen_bonus", "generic/oxygen_bonus", "oxygen_bonus");
        alias(data, "generic.safe_fall_distance", "generic/safe_fall_distance", "safe_fall_distance");
        alias(data, "generic.scale", "generic/scale", "scale");
        alias(data, "generic.step_height", "generic/step_height", "step_height");
        alias(data, "generic.water_movement_efficiency", "generic/water_movement_efficiency", "water_movement_efficiency");
        alias(data, "player.block_break_speed", "player/block_break_speed", "block_break_speed");
        alias(data, "player.block_interaction_range", "player/block_interaction_range", "block_interaction_range");
        alias(data, "player.entity_interaction_range", "player/entity_interaction_range", "entity_interaction_range");
        alias(data, "player.mining_efficiency", "player/mining_efficiency", "mining_efficiency");
        alias(data, "player.sneaking_speed", "player/sneaking_speed", "sneaking_speed");
        alias(data, "player.submerged_mining_speed", "player/submerged_mining_speed", "submerged_mining_speed");
        alias(data, "player.sweeping_damage_ratio", "player/sweeping_damage_ratio", "sweeping_damage_ratio");
        alias(data, "zombie.spawn_reinforcements", "zombie/spawn_reinforcements", "spawn_reinforcements");
        features.put(Feature.Type.DATA, freeze(data));

        // Entity renames (1.12 -> 1.13 -> 1.16 -> 1.21.2+)
        Map<String, List<String>> entities = new HashMap<>();
        alias(entities, "zombie_pigman", "zombified_piglin");
        alias(entities, "evocation_illager", "evoker");
        alias(entities, "evocation_fangs", "evoker_fangs");
        alias(entities, "vindication_illager", "vindicator");
        alias(entities, "illusion_illager", "illusioner");
        alias(entities, "xp_orb", "experience_orb");
        alias(entities, "xp_bottle", "experience_bottle");
        alias(entities, "eye_of_ender_signal", "eye_of_ender");
        alias(entities, "fireworks_rocket", "firework_rocket");
        alias(entities, "commandblock_minecart", "command_block_minecart");
        alias(entities, "snowman", "snow_golem");
        alias(entities, "villager_golem", "iron_golem");
        alias(entities, "ender_crystal", "end_crystal");
        alias(entities, "boat", "oak_boat");
        alias(entities, "chest_boat", "oak_chest_boat");
        features.put(Feature.Type.ENTITY, freeze(entities));

        // Biome renames (1.12 -> 1.13 -> 1.16 -> 1.18+)
        Map<String, List<String>> biomes = new HashMap<>();
        alias(biomes, "nether", "nether_wastes");
        alias(biomes, "sky", "the_end");
        alias(biomes, "extreme_hills", "mountains", "windswept_hills");
        alias(biomes, "extreme_hills_with_trees", "wooded_mountains", "windswept_forest");
        alias(biomes, "mutated_extreme_hills", "gravelly_mountains", "windswept_gravelly_hills");
        alias(biomes, "mutated_savanna", "shattered_savanna", "windswept_savanna");
        alias(biomes, "ice_flats", "snowy_tundra", "snowy_plains");
        alias(biomes, "redwood_taiga", "giant_tree_taiga", "old_growth_pine_taiga");
        alias(biomes, "mutated_redwood_taiga", "giant_spruce_taiga", "old_growth_spruce_taiga");
        alias(biomes, "mutated_birch_forest", "tall_birch_forest", "old_growth_birch_forest");
        alias(biomes, "mesa", "badlands");
        alias(biomes, "mesa_rock", "wooded_badlands_plateau", "wooded_badlands");
        alias(biomes, "mutated_mesa", "eroded_badlands");
        alias(biomes, "swampland", "swamp");
        alias(biomes, "roofed_forest", "dark_forest");
        alias(biomes, "stone_beach", "stone_shore", "stony_shore");
        alias(biomes, "cold_beach", "snowy_beach");
        alias(biomes, "taiga_cold", "snowy_taiga");
        alias(biomes, "beaches", "beach");
        alias(biomes, "mutated_plains", "sunflower_plains");
        alias(biomes, "mutated_forest", "flower_forest");
        alias(biomes, "mutated_ice_flats", "ice_spikes");
        alias(biomes, "jungle_edge", "sparse_jungle");
        alias(biomes, "jungle_hills", "jungle");
        alias(biomes, "modified_jungle", "jungle");
        alias(biomes, "modified_jungle_edge", "sparse_jungle");
        alias(biomes, "bamboo_jungle_hills", "bamboo_jungle");
        alias(biomes, "desert_hills", "desert");
        alias(biomes, "wooded_hills", "forest");
        alias(biomes, "birch_forest_hills", "birch_forest");
        alias(biomes, "tall_birch_hills", "old_growth_birch_forest");
        alias(biomes, "taiga_hills", "taiga");
        alias(biomes, "snowy_taiga_hills", "snowy_taiga");
        alias(biomes, "giant_tree_taiga_hills", "old_growth_pine_taiga");
        alias(biomes, "giant_spruce_taiga_hills", "old_growth_spruce_taiga");
        alias(biomes, "lofty_peaks", "jagged_peaks");
        alias(biomes, "snowcapped_peaks", "frozen_peaks");
        features.put(Feature.Type.BIOME, freeze(biomes));

        // Structure renames (1.13 -> 1.19+)
        Map<String, List<String>> structures = new HashMap<>();
        alias(structures, "mansion", "woodland_mansion");
        alias(structures, "monument", "ocean_monument");
        alias(structures, "endcity", "end_city");
        alias(structures, "fortress", "nether_fortress");
        features.put(Feature.Type.STRUCTURE, freeze(structures));

        // Particle renames (1.12 -> 1.13 -> 1.20.5+)
        Map<String, List<String>> particles = new HashMap<>();
        alias(particles, "ambient_entity_effect", "mob_spell", "entity_effect");
        alias(particles, "reddust", "dust");
        alias(particles, "explode", "poof");
        alias(particles, "largeexplode", "explosion");
        alias(particles, "hugeexplosion", "explosion_emitter");
        alias(particles, "fireworks_spark", "firework");
        alias(particles, "water_wake", "fishing");
        alias(particles, "town_aura", "mycelium");
        alias(particles, "slime", "item_slime");
        alias(particles, "snowball", "item_snowball");
        alias(particles, "drip_water", "dripping_water");
        alias(particles, "drip_lava", "dripping_lava");
        alias(particles, "villager_happy", "happy_villager");
        alias(particles, "villager_angry", "angry_villager");
        alias(particles, "totem", "totem_of_undying");
        alias(particles, "blockcrack", "block");
        alias(particles, "iconcrack", "item");
        features.put(Feature.Type.PARTICLE, freeze(particles));

        // Sound renames (1.16 -> 1.21.9+)
        Map<String, List<String>> sounds = new HashMap<>();
        alias(sounds, "entity.zombie_pigman.ambient", "entity.zombified_piglin.ambient");
        alias(sounds, "entity.zombie_pigman.angry", "entity.zombified_piglin.angry");
        alias(sounds, "entity.zombie_pigman.death", "entity.zombified_piglin.death");
        alias(sounds, "entity.zombie_pigman.hurt", "entity.zombified_piglin.hurt");
        alias(sounds, "block.chain.break", "block.iron_chain.break");
        alias(sounds, "block.chain.fall", "block.iron_chain.fall");
        alias(sounds, "block.chain.hit", "block.iron_chain.hit");
        alias(sounds, "block.chain.place", "block.iron_chain.place");
        alias(sounds, "block.chain.step", "block.iron_chain.step");
        features.put(Feature.Type.SOUND, freeze(sounds));

        FEATURE_ALIASES = Collections.unmodifiableMap(features);

        Map<Feature.Type<?, ?>, Map<String, List<String>>> tags = new HashMap<>();
        Map<String, List<String>> itemTags = new HashMap<>();
        alias(itemTags, "carpets", "wool_carpets");
        alias(itemTags, "music_discs", "creeper_drop_music_discs");
        alias(itemTags, "furnace_materials", "stone_crafting_materials");
        tags.put(Feature.Type.ITEM, freeze(itemTags));
        Map<String, List<String>> blockTags = new HashMap<>();
        alias(blockTags, "carpets", "wool_carpets");
        tags.put(Feature.Type.BLOCK, freeze(blockTags));
        TAG_ALIASES = Collections.unmodifiableMap(tags);

        Map<String, Map<Integer, String>> meta = new HashMap<>();
        String[] colors = {
            "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray",
            "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"
        };
        coloredMetadata(meta, "wool", colors, "_wool");
        coloredMetadata(meta, "carpet", colors, "_carpet");
        coloredMetadata(meta, "stained_glass", colors, "_stained_glass");
        coloredMetadata(meta, "stained_glass_pane", colors, "_stained_glass_pane");
        coloredMetadata(meta, "stained_hardened_clay", colors, "_terracotta");
        coloredMetadata(meta, "concrete", colors, "_concrete");
        coloredMetadata(meta, "concrete_powder", colors, "_concrete_powder");
        coloredMetadata(meta, "bed", colors, "_bed");
        metadata(meta, "dye",
                "ink_sac", "red_dye", "green_dye", "cocoa_beans",
                "lapis_lazuli", "purple_dye", "cyan_dye", "light_gray_dye",
                "gray_dye", "pink_dye", "lime_dye", "yellow_dye",
                "light_blue_dye", "magenta_dye", "orange_dye", "bone_meal");
        metadata(meta, "banner",
                "black_banner", "red_banner", "green_banner", "brown_banner",
                "blue_banner", "purple_banner", "cyan_banner", "light_gray_banner",
                "gray_banner", "pink_banner", "lime_banner", "yellow_banner",
                "light_blue_banner", "magenta_banner", "orange_banner", "white_banner");
        metadata(meta, "planks", "oak_planks", "spruce_planks", "birch_planks", "jungle_planks", "acacia_planks", "dark_oak_planks");
        metadata(meta, "sapling", "oak_sapling", "spruce_sapling", "birch_sapling", "jungle_sapling", "acacia_sapling", "dark_oak_sapling");
        metadata(meta, "wooden_slab", "oak_slab", "spruce_slab", "birch_slab", "jungle_slab", "acacia_slab", "dark_oak_slab");
        metadata(meta, "log", "oak_log", "spruce_log", "birch_log", "jungle_log");
        metadata(meta, "log2", "acacia_log", "dark_oak_log");
        metadata(meta, "leaves", "oak_leaves", "spruce_leaves", "birch_leaves", "jungle_leaves");
        metadata(meta, "leaves2", "acacia_leaves", "dark_oak_leaves");
        metadata(meta, "stone", "stone", "granite", "polished_granite", "diorite", "polished_diorite", "andesite", "polished_andesite");
        metadata(meta, "dirt", "dirt", "coarse_dirt", "podzol");
        metadata(meta, "sand", "sand", "red_sand");
        metadata(meta, "sandstone", "sandstone", "chiseled_sandstone", "cut_sandstone");
        metadata(meta, "red_sandstone", "red_sandstone", "chiseled_red_sandstone", "cut_red_sandstone");
        metadata(meta, "stonebrick", "stone_bricks", "mossy_stone_bricks", "cracked_stone_bricks", "chiseled_stone_bricks");
        metadata(meta, "stone_slab",
                "smooth_stone_slab", "sandstone_slab", "petrified_oak_slab", "cobblestone_slab",
                "brick_slab", "stone_brick_slab", "nether_brick_slab", "quartz_slab");
        metadata(meta, "stone_slab2", "red_sandstone_slab");
        metadata(meta, "prismarine", "prismarine", "prismarine_bricks", "dark_prismarine");
        metadata(meta, "sponge", "sponge", "wet_sponge");
        metadata(meta, "quartz_block", "quartz_block", "chiseled_quartz_block", "quartz_pillar");
        metadata(meta, "cobblestone_wall", "cobblestone_wall", "mossy_cobblestone_wall");
        metadata(meta, "tallgrass", "dead_bush", "short_grass", "fern");
        metadata(meta, "double_plant", "sunflower", "lilac", "tall_grass", "large_fern", "rose_bush", "peony");
        metadata(meta, "red_flower",
                "poppy", "blue_orchid", "allium", "azure_bluet",
                "red_tulip", "orange_tulip", "white_tulip", "pink_tulip", "oxeye_daisy");
        metadata(meta, "fish", "cod", "salmon", "tropical_fish", "pufferfish");
        metadata(meta, "cooked_fish", "cooked_cod", "cooked_salmon");
        metadata(meta, "golden_apple", "golden_apple", "enchanted_golden_apple");
        metadata(meta, "coal", "coal", "charcoal");
        metadata(meta, "skull", "skeleton_skull", "wither_skeleton_skull", "zombie_head", "player_head", "creeper_head", "dragon_head");
        LEGACY_METADATA = Collections.unmodifiableMap(meta);
    }

    private MinecraftIdHistory() {}

    public static <T extends Feature<T, U>, U extends Unit<T>> @NotNull Feature.Identity<T> resolve(
            @NotNull Nexo nexo,
            @NotNull Feature.Type<T, U> type,
            @NotNull Location location
    ) {
        Objects.requireNonNull(nexo, "nexo");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(location, "location");

        Feature.Identity<T> direct = nexo.getFeature(type, location);
        if (direct.isPresent() || !"minecraft".equals(location.namespace())) {
            return direct;
        }

        for (Location candidate : aliases(type, location)) {
            Feature.Identity<T> resolved = nexo.getFeature(type, candidate);
            if (resolved.isPresent()) {
                return resolved;
            }
        }
        return direct;
    }

    public static <T extends Feature<T, U>, U extends Unit<T>> @NotNull Feature.Tag resolveTag(
            @NotNull Nexo nexo,
            @NotNull Feature.Type<T, U> type,
            @NotNull Location location
    ) {
        Objects.requireNonNull(nexo, "nexo");
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(location, "location");

        Feature.Tag direct = Feature.Tag.of(location);
        if (!"minecraft".equals(location.namespace())) {
            return direct;
        }
        Set<Feature.Tag> known = nexo.getTags(type);
        if (known.contains(direct)) {
            return direct;
        }
        Map<String, List<String>> map = TAG_ALIASES.get(type);
        if (map != null) {
            List<String> alternates = map.get(location.path());
            if (alternates != null) {
                for (String alt : alternates) {
                    Feature.Tag candidate = Feature.Tag.of("minecraft", alt);
                    if (known.contains(candidate)) {
                        return candidate;
                    }
                }
            }
        }
        return direct;
    }

    public static @NotNull List<@NotNull Location> aliases(@NotNull Feature.Type<?, ?> type, @NotNull Location location) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(location, "location");
        if (!"minecraft".equals(location.namespace())) {
            return List.of();
        }
        Set<Location> result = new LinkedHashSet<>();
        Map<String, List<String>> map = FEATURE_ALIASES.get(type);
        if (map != null) {
            List<String> alternates = map.get(location.path());
            if (alternates != null) {
                for (String alt : alternates) {
                    result.add(Location.of("minecraft", alt));
                }
            }
        }
        if (type.equals(Feature.Type.DATA)) {
            int slash = location.path().indexOf('/');
            if (slash > 0 && slash < location.path().length() - 1) {
                String blockPath = location.path().substring(0, slash);
                String propertySuffix = location.path().substring(slash);
                Map<String, List<String>> blockAliases = FEATURE_ALIASES.get(Feature.Type.BLOCK);
                if (blockAliases != null) {
                    List<String> alternates = blockAliases.get(blockPath);
                    if (alternates != null) {
                        for (String alt : alternates) {
                            result.add(Location.of("minecraft", alt + propertySuffix));
                        }
                    }
                }
            }
        } else if (type.equals(Feature.Type.LOOT)) {
            if (location.path().startsWith("blocks/")) {
                String blockPath = location.path().substring("blocks/".length());
                Map<String, List<String>> blockAliases = FEATURE_ALIASES.get(Feature.Type.BLOCK);
                if (blockAliases != null) {
                    List<String> alternates = blockAliases.get(blockPath);
                    if (alternates != null) {
                        for (String alt : alternates) {
                            result.add(Location.of("minecraft", "blocks/" + alt));
                        }
                    }
                }
            } else if (location.path().startsWith("entities/")) {
                String entityPath = location.path().substring("entities/".length());
                Map<String, List<String>> entityAliases = FEATURE_ALIASES.get(Feature.Type.ENTITY);
                if (entityAliases != null) {
                    List<String> alternates = entityAliases.get(entityPath);
                    if (alternates != null) {
                        for (String alt : alternates) {
                            result.add(Location.of("minecraft", "entities/" + alt));
                        }
                    }
                }
            }
        }
        return result.isEmpty() ? List.of() : List.copyOf(result);
    }

    public static @NotNull Location flattenLegacy(@NotNull Location location, int data) {
        Objects.requireNonNull(location, "location");
        if (!"minecraft".equals(location.namespace()) || data < 0) {
            return location;
        }
        Map<Integer, String> variants = LEGACY_METADATA.get(location.path());
        if (variants == null) {
            return location;
        }
        String flattened = variants.get(data);
        return flattened != null ? Location.of("minecraft", flattened) : location;
    }

    public static @NotNull List<@NotNull Location> flattenLegacyAll(@NotNull Location location) {
        Objects.requireNonNull(location, "location");
        if (!"minecraft".equals(location.namespace())) {
            return List.of();
        }
        Map<Integer, String> variants = LEGACY_METADATA.get(location.path());
        if (variants == null || variants.isEmpty()) {
            return List.of();
        }
        List<Location> result = new ArrayList<>(variants.size());
        for (String flattened : variants.values()) {
            result.add(Location.of("minecraft", flattened));
        }
        return List.copyOf(result);
    }

    private static void metadata(
            @NotNull Map<@NotNull String, @NotNull Map<@NotNull Integer, @NotNull String>> meta,
            @NotNull String legacyId,
            @NotNull String... names
    ) {
        Map<Integer, String> variants = new LinkedHashMap<>(names.length);
        for (int i = 0; i < names.length; i++) {
            variants.put(i, names[i]);
        }
        meta.put(legacyId, Collections.unmodifiableMap(variants));
    }

    private static void coloredMetadata(
            @NotNull Map<@NotNull String, @NotNull Map<@NotNull Integer, @NotNull String>> meta,
            @NotNull String legacyId,
            @NotNull String @NotNull [] colors,
            @NotNull String suffix
    ) {
        Map<Integer, String> variants = new LinkedHashMap<>(colors.length);
        for (int i = 0; i < colors.length; i++) {
            variants.put(i, colors[i] + suffix);
        }
        meta.put(legacyId, Collections.unmodifiableMap(variants));
    }

    private static void alias(@NotNull Map<@NotNull String, @NotNull List<@NotNull String>> map, @NotNull String... names) {
        Set<String> group = new LinkedHashSet<>();
        for (String name : names) {
            group.add(name);
            List<String> existing = map.get(name);
            if (existing != null) {
                group.addAll(existing);
            }
        }
        for (String name : group) {
            List<String> others = new ArrayList<>(group.size() - 1);
            for (String candidate : group) {
                if (!candidate.equals(name)) {
                    others.add(candidate);
                }
            }
            map.put(name, others);
        }
    }

    private static @NotNull Map<@NotNull String, @NotNull List<@NotNull String>> freeze(@NotNull Map<@NotNull String, @NotNull List<@NotNull String>> map) {
        Map<String, List<String>> copy = new HashMap<>(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            copy.put(entry.getKey(), List.copyOf(entry.getValue()));
        }
        return Collections.unmodifiableMap(copy);
    }

}
