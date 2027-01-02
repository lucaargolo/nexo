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
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft131Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft142Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft146Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import dev.lucaargolo.nexo.platform.MinecraftColors;
import dev.lucaargolo.nexo.platform.MinecraftPlatformImpl;
import dev.lucaargolo.nexo.platform.VersionedMinecraftPlatformImpl;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class Minecraft172PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft172Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Minecraft100Platform.Fluids fluids;
    private @Nullable Minecraft131Platform.ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Minecraft142Platform.Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Attributes attributes;
    private @Nullable Minecraft100Platform.Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Minecraft161Platform.Languages languages;
    private @Nullable Minecraft100Platform.Tags tags;
    private @Nullable Keys keys;
    private @Nullable Colors colors;

    public Minecraft172PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.7.2";
    }

    @Override
    public int dataVersion() {
        return 0;
    }

    @Override
    public int assetVersion() {
        return 1;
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
    public @NotNull Minecraft100Platform.Fluids fluids() {
        if (this.fluids == null) {
            this.fluids = new Minecraft100PlatformImpl.FluidsImpl(this.nexo);
        }
        return this.fluids;
    }

    @Override
    public @NotNull Minecraft131Platform.ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new Minecraft131PlatformImpl.ItemCategoriesImpl(this.nexo);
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
    public @NotNull Minecraft142Platform.Structures structures() {
        if (this.structures == null) {
            this.structures = new Minecraft142PlatformImpl.StructuresImpl(this.nexo);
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
    public @NotNull Minecraft100Platform.Properties properties() {
        if (this.properties == null) {
            this.properties = new Minecraft100PlatformImpl.PropertiesImpl();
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
    public @NotNull Minecraft161Platform.Languages languages() {
        if (this.languages == null) {
            this.languages = new Minecraft161PlatformImpl.LanguagesImpl(this.nexo);
        }
        return this.languages;
    }

    @Override
    public @NotNull Minecraft100Platform.Tags tags() {
        if (this.tags == null) {
            this.tags = new Minecraft100PlatformImpl.TagsImpl();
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
        result.put(Feature.Type.BLOCK, buildMap(389, Minecraft172PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(555, Minecraft172PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft131PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(92, Minecraft172PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(445, Minecraft172PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(58, Minecraft172PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(365, Minecraft172PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(47, Minecraft172PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(89, Minecraft172PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(7, Minecraft142PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(45, Minecraft172PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(7, Minecraft172PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft161PlatformImpl.applyBlocksMap(map);
        removeAll(map,
                "birch_wood_stairs", "block_coal", "block_diamond", "block_emerald", "block_gold", "block_iron", "block_lapis", "block_of_coal",
                "block_of_diamond", "block_of_emerald", "block_of_gold", "block_of_iron", "block_of_redstone", "block_redstone", "brick", "button",
                "chest_trap", "clay_hardened", "cobble_wall", "crops", "daylight_sensor", "door_iron", "door_wood", "enchantment_table",
                "fence_iron", "flower", "hay_bale", "hellrock", "hellsand", "jack_olantern", "jungle_wood_stairs", "lapis_lazuli_block",
                "lapis_lazuli_ore", "lightgem", "litpumpkin", "monster_spawner", "moss_stone", "mushroom", "music_block", "mycel",
                "nether_fence", "nether_stalk", "netherquartz", "not_gate", "oak_wood_stairs", "ore_coal", "ore_diamond", "ore_emerald",
                "ore_gold", "ore_iron", "ore_lapis", "ore_redstone", "piston_base", "piston_sticky_base", "planks", "pressure_plate",
                "redstone_dust", "redstone_light", "rose", "sand_stone", "sign", "spruce_wood_stairs", "stairs_brick", "stairs_nether_brick",
                "stairs_quartz", "stairs_sand_stone", "stairs_stone", "stairs_stone_brick_smooth", "stairs_wood", "stairs_wood_birch", "stairs_wood_jungle", "stairs_wood_spruce",
                "stone_moss", "stonebricksmooth", "thin_glass", "trip_wire", "trip_wire_source", "vines", "weighted_plate_heavy", "weighted_plate_light",
                "weighted_pressure_plate_heavy", "weighted_pressure_plate_light", "white_stone", "wood", "wooden_planks", "workbench"
        );
        putSame(map,
                "acacia_leaves", "acacia_log", "acacia_planks", "acacia_sapling", "acacia_slab", "acacia_stairs", "acacia_wood", "allium",
                "azure_bluet", "birch_wood", "black_stained_glass", "black_stained_glass_pane", "blue_orchid", "blue_stained_glass", "blue_stained_glass_pane", "brewing_stand",
                "brown_stained_glass", "brown_stained_glass_pane", "chipped_anvil", "chiseled_quartz_block", "comparator", "creeper_head", "cyan_stained_glass", "cyan_stained_glass_pane",
                "damaged_anvil", "dark_oak_leaves", "dark_oak_log", "dark_oak_planks", "dark_oak_sapling", "dark_oak_slab", "dark_oak_stairs", "dark_oak_wood",
                "end_portal_frame", "gray_stained_glass", "gray_stained_glass_pane", "green_stained_glass", "green_stained_glass_pane", "infested_chiseled_stone_bricks", "infested_cracked_stone_bricks", "infested_mossy_stone_bricks",
                "jungle_wood", "large_fern", "light_blue_stained_glass", "light_blue_stained_glass_pane", "light_gray_stained_glass", "light_gray_stained_glass_pane", "lilac", "lime_stained_glass",
                "lime_stained_glass_pane", "magenta_stained_glass", "magenta_stained_glass_pane", "melon_stem", "mushroom_stem", "oak_wall_sign", "oak_wood", "orange_stained_glass",
                "orange_stained_glass_pane", "orange_tulip", "oxeye_daisy", "packed_ice", "peony", "pink_stained_glass", "pink_stained_glass_pane", "pink_tulip",
                "player_head", "podzol", "potted_acacia_sapling", "potted_birch_sapling", "potted_brown_mushroom", "potted_cactus", "potted_dandelion", "potted_dark_oak_sapling",
                "potted_dead_bush", "potted_fern", "potted_jungle_sapling", "potted_oak_sapling", "potted_poppy", "potted_red_mushroom", "potted_spruce_sapling", "pumpkin_stem",
                "purple_stained_glass", "purple_stained_glass_pane", "quartz_pillar", "red_sand", "red_stained_glass", "red_stained_glass_pane", "red_tulip", "redstone_wall_torch",
                "repeater", "rose_bush", "skeleton_skull", "slime_block", "smooth_quartz", "smooth_sandstone", "smooth_stone", "spruce_wood",
                "sunflower", "tall_grass", "wall_torch", "water_cauldron"
        );
        putSame(map, "white_stained_glass", "white_stained_glass_pane", "white_tulip", "wither_skeleton_skull", "yellow_stained_glass", "yellow_stained_glass_pane", "zombie_head");
        map.put("brick_block", "bricks");
        map.put("double_stone_slab", "smooth_stone_slab");
        map.put("double_wooden_slab", "oak_slab");
        map.put("flowing_lava", "lava");
        map.put("flowing_water", "water");
        map.put("large_flowers", "sunflower");
        map.put("leaves2", "acacia_leaves");
        map.put("lit_furnace", "furnace");
        map.put("lit_pumpkin", "jack_o_lantern");
        map.put("lit_redstone_lamp", "redstone_lamp");
        map.put("lit_redstone_ore", "redstone_ore");
        map.put("log2", "acacia_log");
        map.put("melon_block", "melon");
        map.put("noteblock", "note_block");
        map.put("piston_extension", "moving_piston");
        map.put("powered_comparator", "comparator");
        map.put("powered_repeater", "repeater");
        map.put("quartz_ore", "nether_quartz_ore");
        map.put("red_flower", "poppy");
        map.put("skull", "skeleton_skull");
        map.put("slime", "slime_block");
        map.put("stained_glass", "white_stained_glass");
        map.put("stained_glass_pane", "white_stained_glass_pane");
        map.put("standing_sign", "oak_sign");
        map.put("stonebrick", "stone_bricks");
        map.put("unlit_redstone_torch", "redstone_wall_torch");
        map.put("unpowered_comparator", "comparator");
        map.put("unpowered_repeater", "repeater");
        map.put("wall_sign", "oak_wall_sign");
        map.put("wood_planks", "oak_planks");
        map.put("wooden_button", "oak_button");
        map.put("wooden_pressure_plate", "oak_pressure_plate");
        map.put("yellow_flower", "dandelion");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft161PlatformImpl.applyItemsMap(map);
        removeAll(map,
                "apple_gold", "beef_cooked", "beef_raw", "birch_wood_stairs", "block_coal", "block_diamond", "block_emerald", "block_gold",
                "block_iron", "block_lapis", "block_of_coal", "block_of_diamond", "block_of_emerald", "block_of_gold", "block_of_iron", "block_of_redstone",
                "block_redstone", "book_and_quill", "boots_chain", "boots_cloth", "boots_diamond", "boots_gold", "boots_iron", "bottle_o_enchanting",
                "bucket_lava", "bucket_water", "button", "carrot_golden", "carrot_on_astick", "carrots", "chain_boots", "chain_chestplate",
                "chain_helmet", "chain_leggings", "chest_trap", "chestplate_chain", "chestplate_cloth", "chestplate_diamond", "chestplate_gold", "chestplate_iron",
                "chicken_cooked", "chicken_raw", "clay_hardened", "cobble_wall", "daylight_sensor", "diode", "door_iron", "door_wood",
                "empty_map", "enchantment_table", "exp_bottle", "eye_of_ender", "fence_iron", "fireball", "fireworks_charge", "fish_cooked",
                "fish_raw", "flower", "frame", "glistering_melon", "gold_horse_armor", "hatchet_diamond", "hatchet_gold", "hatchet_iron",
                "hatchet_stone", "hatchet_wood", "hay_bale", "hellrock", "hellsand", "helmet_chain", "helmet_cloth", "helmet_diamond",
                "helmet_gold", "helmet_iron", "hoe_diamond", "hoe_gold", "hoe_iron", "hoe_stone", "hoe_wood", "horsearmordiamond",
                "horsearmorgold", "horsearmormetal", "ingot_gold", "ingot_iron", "jack_olantern", "jungle_wood_stairs", "lapis_lazuli_block", "lapis_lazuli_ore",
                "leash", "leather_cap", "leather_pants", "leather_tunic", "leggings_chain", "leggings_cloth", "leggings_diamond", "leggings_gold",
                "leggings_iron", "lightgem", "litpumpkin", "milk"
        );
        removeAll(map,
                "minecart_chest", "minecart_furnace", "minecart_hopper", "minecart_tnt", "minecart_with_chest", "minecart_with_furnace", "minecart_with_hopper", "minecart_with_tnt",
                "monster_spawner", "moss_stone", "mushroom", "music_block", "mycel", "nether_fence", "nether_quartz", "nether_stalk_seeds",
                "netherquartz", "not_gate", "oak_wood_stairs", "ore_coal", "ore_diamond", "ore_emerald", "ore_gold", "ore_iron",
                "ore_lapis", "ore_redstone", "pickaxe_diamond", "pickaxe_gold", "pickaxe_iron", "pickaxe_stone", "pickaxe_wood", "piston_base",
                "piston_sticky_base", "porkchop_cooked", "porkchop_raw", "potato_baked", "potato_poisonous", "pressure_plate", "raw_beef", "raw_chicken",
                "raw_fish", "raw_porkchop", "redstone_comparator", "redstone_light", "redstone_repeater", "rose", "sand_stone", "seeds",
                "seeds_melon", "seeds_pumpkin", "shovel_diamond", "shovel_gold", "shovel_iron", "shovel_stone", "shovel_wood", "slimeball",
                "spruce_wood_stairs", "stairs_brick", "stairs_nether_brick", "stairs_quartz", "stairs_sand_stone", "stairs_stone", "stairs_stone_brick_smooth", "stairs_wood",
                "stairs_wood_birch", "stairs_wood_jungle", "stairs_wood_spruce", "steak", "stone_moss", "stonebricksmooth", "sugar_canes", "sulphur",
                "sword_diamond", "sword_gold", "sword_iron", "sword_stone", "sword_wood", "thin_glass", "trip_wire_source", "vines",
                "weighted_plate_heavy", "weighted_plate_light", "weighted_pressure_plate_heavy", "weighted_pressure_plate_light", "white_stone", "wood", "wooden_planks", "workbench",
                "writing_book", "yellow_dust"
        );
        putSame(map,
                "acacia_leaves", "acacia_log", "acacia_planks", "acacia_sapling", "acacia_slab", "acacia_stairs", "allium", "azure_bluet",
                "black_stained_glass", "black_stained_glass_pane", "blue_orchid", "blue_stained_glass", "blue_stained_glass_pane", "brown_stained_glass", "brown_stained_glass_pane", "chipped_anvil",
                "chiseled_quartz_block", "command_block_minecart", "cooked_salmon", "cyan_stained_glass", "cyan_stained_glass_pane", "damaged_anvil", "dark_oak_leaves", "dark_oak_log",
                "dark_oak_planks", "dark_oak_sapling", "dark_oak_slab", "dark_oak_stairs", "enchanted_golden_apple", "end_portal_frame", "ender_dragon_spawn_egg", "gray_stained_glass",
                "gray_stained_glass_pane", "green_stained_glass", "green_stained_glass_pane", "infested_chiseled_stone_bricks", "infested_cracked_stone_bricks", "infested_mossy_stone_bricks", "iron_golem_spawn_egg", "large_fern",
                "light_blue_stained_glass", "light_blue_stained_glass_pane", "light_gray_stained_glass", "light_gray_stained_glass_pane", "lilac", "lime_stained_glass", "lime_stained_glass_pane", "magenta_stained_glass",
                "magenta_stained_glass_pane", "orange_stained_glass", "orange_stained_glass_pane", "orange_tulip", "oxeye_daisy", "packed_ice", "peony", "pink_stained_glass",
                "pink_stained_glass_pane", "pink_tulip", "podzol", "pufferfish", "purple_stained_glass", "purple_stained_glass_pane", "quartz_pillar", "red_sand",
                "red_stained_glass", "red_stained_glass_pane", "red_tulip", "rose_bush", "salmon", "snow_golem_spawn_egg", "sunflower", "tall_grass",
                "tropical_fish", "white_stained_glass", "white_stained_glass_pane", "white_tulip", "wither_spawn_egg", "yellow_stained_glass", "yellow_stained_glass_pane"
        );
        map.put("brick_block", "bricks");
        map.put("double_plant", "sunflower");
        map.put("firework_charge", "firework_star");
        map.put("fish", "cod");
        map.put("leaves2", "acacia_leaves");
        map.put("lit_pumpkin", "jack_o_lantern");
        map.put("log2", "acacia_log");
        map.put("melon_block", "melon");
        map.put("noteblock", "note_block");
        map.put("quartz_ore", "nether_quartz_ore");
        map.put("record_11", "music_disc_11");
        map.put("record_13", "music_disc_13");
        map.put("record_blocks", "music_disc_blocks");
        map.put("record_cat", "music_disc_cat");
        map.put("record_chirp", "music_disc_chirp");
        map.put("record_far", "music_disc_far");
        map.put("record_mall", "music_disc_mall");
        map.put("record_mellohi", "music_disc_mellohi");
        map.put("record_stal", "music_disc_stal");
        map.put("record_strad", "music_disc_strad");
        map.put("record_wait", "music_disc_wait");
        map.put("record_ward", "music_disc_ward");
        map.put("red_flower", "poppy");
        map.put("spawn_egg", "wither_spawn_egg");
        map.put("stained_glass", "white_stained_glass");
        map.put("stained_glass_pane", "white_stained_glass_pane");
        map.put("stonebrick", "stone_bricks");
        map.put("wooden_button", "oak_button");
        map.put("wooden_pressure_plate", "oak_pressure_plate");
        map.put("yellow_flower", "dandelion");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft161PlatformImpl.applyEntitiesMap(map);
        removeAll(map,
                "chest_minecart", "ender_crystal", "entity_horse", "experience_orb", "eye_of_ender_signal", "falling_sand", "firework_rocket", "fireworks_rocket_entity",
                "furnace_minecart", "hopper_minecart", "lava_slime", "leash_knot", "minecart_chest", "minecart_furnace", "minecart_hopper", "minecart_rideable",
                "minecart_spawner", "minecart_tnt", "mushroom_cow", "ozelot", "painting", "pig_zombie", "primed_tnt", "snow_man",
                "spawner_minecart", "thrown_enderpearl", "thrown_exp_bottle", "thrown_potion", "tnt_minecart", "villager_golem", "wither_boss", "xporb"
        );
        putSame(map, "fishing_bobber");
        map.put("Arrow", "arrow");
        map.put("Bat", "bat");
        map.put("Blaze", "blaze");
        map.put("Boat", "boat");
        map.put("CaveSpider", "cave_spider");
        map.put("Chicken", "chicken");
        map.put("Cow", "cow");
        map.put("Creeper", "creeper");
        map.put("EnderCrystal", "end_crystal");
        map.put("EnderDragon", "ender_dragon");
        map.put("Enderman", "enderman");
        map.put("EntityHorse", "horse");
        map.put("EyeOfEnderSignal", "eye_of_ender");
        map.put("FallingSand", "falling_block");
        map.put("Fireball", "fireball");
        map.put("Fishing Float", "fishing_bobber");
        map.put("Ghast", "ghast");
        map.put("Giant", "giant");
        map.put("Item", "item");
        map.put("ItemFrame", "item_frame");
        map.put("LavaSlime", "magma_cube");
        map.put("MinecartRideable", "minecart");
        map.put("MushroomCow", "mooshroom");
        map.put("Ozelot", "ocelot");
        map.put("Pig", "pig");
        map.put("PigZombie", "zombified_piglin");
        map.put("PrimedTnt", "tnt");
        map.put("Sheep", "sheep");
        map.put("Silverfish", "silverfish");
        map.put("Skeleton", "skeleton");
        map.put("Slime", "slime");
        map.put("SmallFireball", "small_fireball");
        map.put("SnowMan", "snow_golem");
        map.put("Snowball", "snowball");
        map.put("Spider", "spider");
        map.put("Squid", "squid");
        map.put("ThrownEnderpearl", "ender_pearl");
        map.put("ThrownExpBottle", "experience_bottle");
        map.put("ThrownPotion", "potion");
        map.put("Villager", "villager");
        map.put("VillagerGolem", "iron_golem");
        map.put("Witch", "witch");
        map.put("WitherBoss", "wither");
        map.put("WitherSkull", "wither_skull");
        map.put("Wolf", "wolf");
        map.put("Zombie", "zombie");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft161PlatformImpl.applySoundsMap(map);
        removeAll(map, "damage.fallbig", "damage.fallsmall", "damage.hit", "liquid.splash", "liquid.swim", "random.fuse", "random.glass");
        putSame(map,
                "block.ladder.step", "block.note_block.basedrum", "block.note_block.bass", "block.note_block.harp", "block.note_block.hat", "block.note_block.pling", "block.note_block.snare", "block.portal.travel",
                "entity.bat.loop", "entity.cat.hiss", "entity.firework_rocket.blast", "entity.firework_rocket.blast_far", "entity.firework_rocket.large_blast", "entity.firework_rocket.large_blast_far", "entity.firework_rocket.twinkle", "entity.firework_rocket.twinkle_far",
                "entity.generic.death", "entity.ghast.scream", "entity.hostile.big_fall", "entity.hostile.death", "entity.hostile.hurt", "entity.hostile.small_fall", "entity.hostile.splash", "entity.hostile.swim",
                "entity.magma_cube.jump", "entity.player.big_fall", "entity.player.death", "entity.player.hurt", "entity.player.small_fall", "entity.player.splash", "entity.player.swim", "entity.slime.attack",
                "entity.splash_potion.break", "entity.tnt.primed", "entity.wolf.howl", "music.creative", "music.credits", "music.dragon", "music.end", "music.game",
                "music.menu", "music_disc.11", "music_disc.13", "music_disc.blocks", "music_disc.cat", "music_disc.chirp", "music_disc.far", "music_disc.mall",
                "music_disc.mellohi", "music_disc.stal", "music_disc.strad", "music_disc.wait", "music_disc.ward"
        );
        map.put("creeper.primed", "entity.creeper.primed");
        map.put("dig.glass", "block.glass.break");
        map.put("fireworks.blast", "entity.firework_rocket.blast");
        map.put("fireworks.blast_far", "entity.firework_rocket.blast_far");
        map.put("fireworks.largeBlast", "entity.firework_rocket.large_blast");
        map.put("fireworks.largeBlast_far", "entity.firework_rocket.large_blast_far");
        map.put("fireworks.twinkle", "entity.firework_rocket.twinkle");
        map.put("fireworks.twinkle_far", "entity.firework_rocket.twinkle_far");
        map.put("game.hostile.die", "entity.hostile.death");
        map.put("game.hostile.hurt", "entity.hostile.hurt");
        map.put("game.hostile.hurt.fall.big", "entity.hostile.big_fall");
        map.put("game.hostile.hurt.fall.small", "entity.hostile.small_fall");
        map.put("game.hostile.swim", "entity.hostile.swim");
        map.put("game.hostile.swim.splash", "entity.hostile.splash");
        map.put("game.neutral.die", "entity.generic.death");
        map.put("game.neutral.hurt", "entity.generic.hurt");
        map.put("game.neutral.hurt.fall.big", "entity.generic.big_fall");
        map.put("game.neutral.hurt.fall.small", "entity.generic.small_fall");
        map.put("game.neutral.swim", "entity.generic.swim");
        map.put("game.neutral.swim.splash", "entity.generic.splash");
        map.put("game.player.die", "entity.player.death");
        map.put("game.player.hurt", "entity.player.hurt");
        map.put("game.player.hurt.fall.big", "entity.player.big_fall");
        map.put("game.player.hurt.fall.small", "entity.player.small_fall");
        map.put("game.player.swim", "entity.player.swim");
        map.put("game.player.swim.splash", "entity.player.splash");
        map.put("game.potion.smash", "entity.splash_potion.break");
        map.put("game.tnt.primed", "entity.tnt.primed");
        map.put("gui.button.press", "ui.button.click");
        map.put("mob.bat.loop", "entity.bat.loop");
        map.put("mob.cat.hiss", "entity.cat.hiss");
        map.put("mob.ghast.affectionate_scream", "entity.ghast.scream");
        map.put("mob.magmacube.jump", "entity.magma_cube.jump");
        map.put("mob.slime.attack", "entity.slime.attack");
        map.put("mob.wolf.howl", "entity.wolf.howl");
        map.put("music.game.creative", "music.creative");
        map.put("music.game.end", "music.end");
        map.put("music.game.end.credits", "music.credits");
        map.put("music.game.end.dragon", "music.dragon");
        map.put("note.bass", "block.note_block.bass");
        map.put("note.bassattack", "block.note_block.bass");
        map.put("note.bd", "block.note_block.basedrum");
        map.put("note.harp", "block.note_block.harp");
        map.put("note.hat", "block.note_block.hat");
        map.put("note.pling", "block.note_block.pling");
        map.put("note.snare", "block.note_block.snare");
        map.put("portal.travel", "block.portal.travel");
        map.put("records.11", "music_disc.11");
        map.put("records.13", "music_disc.13");
        map.put("records.blocks", "music_disc.blocks");
        map.put("records.cat", "music_disc.cat");
        map.put("records.chirp", "music_disc.chirp");
        map.put("records.far", "music_disc.far");
        map.put("records.mall", "music_disc.mall");
        map.put("records.mellohi", "music_disc.mellohi");
        map.put("records.stal", "music_disc.stal");
        map.put("records.strad", "music_disc.strad");
        map.put("records.wait", "music_disc.wait");
        map.put("records.ward", "music_disc.ward");
        map.put("step.ladder", "block.ladder.step");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft146PlatformImpl.applyParticlesMap(map);
        putSame(map, "block", "fishing", "item");
        map.put("blockcrack_", "block");
        map.put("blockdust_", "block");
        map.put("iconcrack_", "item");
        map.put("wake", "fishing");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft161PlatformImpl.applyLootsMap(map);
        putSame(map,
                "blocks/acacia_leaves", "blocks/acacia_log", "blocks/acacia_planks", "blocks/acacia_sapling", "blocks/acacia_slab", "blocks/acacia_stairs", "blocks/acacia_wood", "blocks/allium",
                "blocks/azure_bluet", "blocks/birch_wood", "blocks/black_stained_glass", "blocks/black_stained_glass_pane", "blocks/blue_orchid", "blocks/blue_stained_glass", "blocks/blue_stained_glass_pane", "blocks/brewing_stand",
                "blocks/brown_stained_glass", "blocks/brown_stained_glass_pane", "blocks/chipped_anvil", "blocks/chiseled_quartz_block", "blocks/comparator", "blocks/creeper_head", "blocks/cyan_stained_glass", "blocks/cyan_stained_glass_pane",
                "blocks/damaged_anvil", "blocks/dark_oak_leaves", "blocks/dark_oak_log", "blocks/dark_oak_planks", "blocks/dark_oak_sapling", "blocks/dark_oak_slab", "blocks/dark_oak_stairs", "blocks/dark_oak_wood",
                "blocks/gray_stained_glass", "blocks/gray_stained_glass_pane", "blocks/green_stained_glass", "blocks/green_stained_glass_pane", "blocks/infested_chiseled_stone_bricks", "blocks/infested_cracked_stone_bricks", "blocks/infested_mossy_stone_bricks", "blocks/jungle_wood",
                "blocks/large_fern", "blocks/light_blue_stained_glass", "blocks/light_blue_stained_glass_pane", "blocks/light_gray_stained_glass", "blocks/light_gray_stained_glass_pane", "blocks/lilac", "blocks/lime_stained_glass", "blocks/lime_stained_glass_pane",
                "blocks/magenta_stained_glass", "blocks/magenta_stained_glass_pane", "blocks/melon_stem", "blocks/mushroom_stem", "blocks/oak_wood", "blocks/orange_stained_glass", "blocks/orange_stained_glass_pane", "blocks/orange_tulip",
                "blocks/oxeye_daisy", "blocks/packed_ice", "blocks/peony", "blocks/pink_stained_glass", "blocks/pink_stained_glass_pane", "blocks/pink_tulip", "blocks/player_head", "blocks/podzol",
                "blocks/potted_acacia_sapling", "blocks/potted_birch_sapling", "blocks/potted_brown_mushroom", "blocks/potted_cactus", "blocks/potted_dandelion", "blocks/potted_dark_oak_sapling", "blocks/potted_dead_bush", "blocks/potted_fern",
                "blocks/potted_jungle_sapling", "blocks/potted_oak_sapling", "blocks/potted_poppy", "blocks/potted_red_mushroom", "blocks/potted_spruce_sapling", "blocks/pumpkin_stem", "blocks/purple_stained_glass", "blocks/purple_stained_glass_pane",
                "blocks/quartz_pillar", "blocks/red_sand", "blocks/red_stained_glass", "blocks/red_stained_glass_pane", "blocks/red_tulip", "blocks/repeater", "blocks/rose_bush", "blocks/skeleton_skull",
                "blocks/slime_block", "blocks/smooth_quartz", "blocks/smooth_sandstone", "blocks/smooth_stone", "blocks/spruce_wood", "blocks/sunflower", "blocks/tall_grass", "blocks/water_cauldron",
                "blocks/white_stained_glass", "blocks/white_stained_glass_pane", "blocks/white_tulip", "blocks/wither_skeleton_skull"
        );
        putSame(map, "blocks/yellow_stained_glass", "blocks/yellow_stained_glass_pane", "blocks/zombie_head", "gameplay/fishing", "gameplay/fishing/fish", "gameplay/fishing/junk", "gameplay/fishing/treasure");
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft121PlatformImpl.applyBiomesMap(map);
        removeAll(map,
                "extreme_hills", "extreme_hills_edge", "forest_hills", "hell", "ice_mountains", "ice_plains", "mushroom_island", "mushroom_island_shore",
                "sky", "swampland"
        );
        putSame(map,
                "badlands", "birch_forest", "dark_forest", "deep_ocean", "old_growth_pine_taiga", "savanna", "savanna_plateau", "snowy_beach",
                "snowy_taiga", "sparse_jungle", "stony_shore", "windswept_forest", "wooded_badlands"
        );
        map.put("badlands_plateau", "badlands");
        map.put("birch_forest_hills", "birch_forest");
        map.put("giant_tree_taiga", "old_growth_pine_taiga");
        map.put("giant_tree_taiga_hills", "old_growth_pine_taiga");
        map.put("jungle_edge", "sparse_jungle");
        map.put("mountain_edge", "windswept_hills");
        map.put("mountains", "windswept_hills");
        map.put("mushroom_field_shore", "mushroom_fields");
        map.put("snowy_mountains", "snowy_plains");
        map.put("snowy_taiga_hills", "snowy_taiga");
        map.put("snowy_tundra", "snowy_plains");
        map.put("stone_shore", "stony_shore");
        map.put("wooded_badlands_plateau", "wooded_badlands");
        map.put("wooded_hills", "forest");
        map.put("wooded_mountains", "windswept_forest");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft100PlatformImpl.applyDecorationsMap(map);
        putSame(map,
                "birch_tall", "brown_mushroom_nether", "brown_mushroom_normal", "brown_mushroom_old_growth", "brown_mushroom_swamp", "brown_mushroom_taiga", "dark_forest_vegetation", "desert_well",
                "disk_clay", "disk_gravel", "disk_sand", "end_spike", "flower_default", "flower_flower_forest", "flower_forest_flowers", "flower_plains",
                "flower_swamp", "flower_warm", "forest_flowers", "forest_rock", "glowstone", "glowstone_extra", "ice_patch", "ice_spike",
                "lake_lava_surface", "lake_lava_underground", "monster_room", "mushroom_island_vegetation", "ore_dirt", "ore_emerald", "ore_gravel", "ore_infested",
                "ore_quartz_nether", "patch_cactus_decorated", "patch_cactus_desert", "patch_dead_bush", "patch_dead_bush_2", "patch_dead_bush_badlands", "patch_fire", "patch_grass_badlands",
                "patch_grass_forest", "patch_grass_jungle", "patch_grass_normal", "patch_grass_plain", "patch_grass_savanna", "patch_grass_taiga", "patch_grass_taiga_2", "patch_large_fern",
                "patch_melon", "patch_pumpkin", "patch_sugar_cane", "patch_sugar_cane_badlands", "patch_sugar_cane_desert", "patch_sugar_cane_swamp", "patch_sunflower", "patch_tall_grass",
                "patch_tall_grass_2", "patch_waterlily", "red_mushroom_nether", "red_mushroom_normal", "red_mushroom_old_growth", "red_mushroom_swamp", "red_mushroom_taiga", "spring_closed",
                "spring_lava", "spring_open", "spring_water", "trees_badlands", "trees_birch", "trees_flower_forest", "trees_jungle", "trees_old_growth_pine_taiga",
                "trees_old_growth_spruce_taiga", "trees_plains", "trees_savanna", "trees_snowy", "trees_sparse_jungle", "trees_swamp", "trees_taiga", "vines"
        );
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft164PlatformImpl.applyCommandsMap(map);
        putSame(map, "setblock", "setworldspawn", "summon", "tellraw");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        map.put("generic.attack_damage", "generic/attack_damage");
        map.put("generic.follow_range", "generic/follow_range");
        map.put("generic.knockback_resistance", "generic/knockback_resistance");
        map.put("generic.max_health", "generic/max_health");
        map.put("generic.movement_speed", "generic/movement_speed");
        map.put("horse.jump_strength", "generic/jump_strength");
        map.put("zombie.spawn_reinforcements", "zombie/spawn_reinforcements");
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable SoundsEntity entity;
        private @Nullable Minecraft100Platform.SoundsItem item;
        private @Nullable SoundsMusic music;
        private @Nullable SoundsMusicDisc musicDisc;
        private @Nullable Minecraft100Platform.SoundsUi ui;
        private @Nullable Minecraft100Platform.SoundsWeather weather;

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsAmbient ambient() {
            if (this.ambient == null) {
                this.ambient = new Minecraft100PlatformImpl.SoundsAmbientImpl(this.nexo);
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
        public @NotNull SoundsEntity entity() {
            if (this.entity == null) {
                this.entity = new SoundsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsItem item() {
            if (this.item == null) {
                this.item = new Minecraft100PlatformImpl.SoundsItemImpl(this.nexo);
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
        public @NotNull Minecraft100Platform.SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new Minecraft100PlatformImpl.SoundsUiImpl(this.nexo);
            }
            return this.ui;
        }

        @Override
        public @NotNull Minecraft100Platform.SoundsWeather weather() {
            if (this.weather == null) {
                this.weather = new Minecraft100PlatformImpl.SoundsWeatherImpl(this.nexo);
            }
            return this.weather;
        }

    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable Minecraft161Platform.LootsChest chest;
        private @Nullable Minecraft161Platform.LootsEntity entity;
        private @Nullable LootsGameplay gameplay;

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
        public @NotNull Minecraft161Platform.LootsChest chest() {
            if (this.chest == null) {
                this.chest = new Minecraft161PlatformImpl.LootsChestImpl(this.nexo);
            }
            return this.chest;
        }

        @Override
        public @NotNull Minecraft161Platform.LootsEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft161PlatformImpl.LootsEntityImpl(this.nexo);
            }
            return this.entity;
        }

        @Override
        public @NotNull LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new LootsGameplayImpl(this.nexo);
            }
            return this.gameplay;
        }

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ImagesBlock block;
        private @Nullable Minecraft161Platform.ImagesColormap colormap;
        private @Nullable Minecraft161Platform.ImagesEntity entity;
        private @Nullable Minecraft161Platform.ImagesEnvironment environment;
        private @Nullable Minecraft161Platform.ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable Minecraft161Platform.ImagesMap map;
        private @Nullable Minecraft161Platform.ImagesMisc misc;
        private @Nullable Minecraft161Platform.ImagesModels models;
        private @Nullable Minecraft161Platform.ImagesPainting painting;
        private @Nullable Minecraft161Platform.ImagesParticle particle;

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
        public @NotNull Minecraft161Platform.ImagesEntity entity() {
            if (this.entity == null) {
                this.entity = new Minecraft161PlatformImpl.ImagesEntityImpl(this.nexo);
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
        public @NotNull Minecraft161Platform.ImagesFont font() {
            if (this.font == null) {
                this.font = new Minecraft161PlatformImpl.ImagesFontImpl(this.nexo);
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
        public @NotNull Minecraft161Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft161PlatformImpl.ImagesMapImpl(this.nexo);
            }
            return this.map;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new Minecraft161PlatformImpl.ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesModels models() {
            if (this.models == null) {
                this.models = new Minecraft161PlatformImpl.ImagesModelsImpl(this.nexo);
            }
            return this.models;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new Minecraft161PlatformImpl.ImagesPaintingImpl(this.nexo);
            }
            return this.painting;
        }

        @Override
        public @NotNull Minecraft161Platform.ImagesParticle particle() {
            if (this.particle == null) {
                this.particle = new Minecraft161PlatformImpl.ImagesParticleImpl(this.nexo);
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

    static class KeysImpl implements Keys {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable Minecraft100Platform.BlockShapes blockShape;
        private @Nullable Minecraft142Platform.BlockSounds blockSound;
        private @Nullable Minecraft100Platform.BlockColors blockColor;
        private @Nullable Minecraft100Platform.BlockMobilities blockMobility;
        private @Nullable Minecraft100Platform.ItemRarities itemRarity;
        private @Nullable Minecraft100Platform.FluidSounds fluidSound;
        private @Nullable SoundChannels soundChannel;
        private @Nullable Minecraft100Platform.BiomeColors biomeColor;
        private @Nullable BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable Minecraft142Platform.SpawnCategories spawnCategory;
        private @Nullable Minecraft100Platform.RenderLayers renderLayer;
        private @Nullable Minecraft142Platform.ModelTransforms modelTransform;
        private @Nullable Minecraft100Platform.ModelLights modelLight;
        private @Nullable Minecraft100Platform.LightLayers lightLayer;
        private @Nullable Minecraft150Platform.Signals signal;

        public KeysImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft100Platform.BlockShapes blockShape() {
            if (this.blockShape == null) {
                this.blockShape = new Minecraft100PlatformImpl.BlockShapesImpl(this.nexo);
            }
            return this.blockShape;
        }

        @Override
        public @NotNull Minecraft142Platform.BlockSounds blockSound() {
            if (this.blockSound == null) {
                this.blockSound = new Minecraft142PlatformImpl.BlockSoundsImpl(this.nexo);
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
        public @NotNull Minecraft100Platform.BlockMobilities blockMobility() {
            if (this.blockMobility == null) {
                this.blockMobility = new Minecraft100PlatformImpl.BlockMobilitiesImpl(this.nexo);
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
        public @NotNull Minecraft100Platform.FluidSounds fluidSound() {
            if (this.fluidSound == null) {
                this.fluidSound = new Minecraft100PlatformImpl.FluidSoundsImpl(this.nexo);
            }
            return this.fluidSound;
        }

        @Override
        public @NotNull SoundChannels soundChannel() {
            if (this.soundChannel == null) {
                this.soundChannel = new SoundChannelsImpl(this.nexo);
            }
            return this.soundChannel;
        }

        @Override
        public @NotNull Minecraft100Platform.BiomeColors biomeColor() {
            if (this.biomeColor == null) {
                this.biomeColor = new Minecraft100PlatformImpl.BiomeColorsImpl(this.nexo);
            }
            return this.biomeColor;
        }

        @Override
        public @NotNull BiomeSounds biomeSound() {
            if (this.biomeSound == null) {
                this.biomeSound = new BiomeSoundsImpl(this.nexo);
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
        public @NotNull Minecraft142Platform.SpawnCategories spawnCategory() {
            if (this.spawnCategory == null) {
                this.spawnCategory = new Minecraft142PlatformImpl.SpawnCategoriesImpl(this.nexo);
            }
            return this.spawnCategory;
        }

        @Override
        public @NotNull Minecraft100Platform.RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new Minecraft100PlatformImpl.RenderLayersImpl(this.nexo);
            }
            return this.renderLayer;
        }

        @Override
        public @NotNull Minecraft142Platform.ModelTransforms modelTransform() {
            if (this.modelTransform == null) {
                this.modelTransform = new Minecraft142PlatformImpl.ModelTransformsImpl(this.nexo);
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

        private @Nullable Minecraft100Platform.ColorsDye dye;
        private @Nullable Minecraft146Platform.ColorsFirework firework;
        private @Nullable ColorsMap map;
        private @Nullable Minecraft100Platform.ColorsText text;

        @Override
        public @NotNull Minecraft100Platform.ColorsDye dye() {
            if (this.dye == null) {
                this.dye = new Minecraft100PlatformImpl.ColorsDyeImpl();
            }
            return this.dye;
        }

        @Override
        public @NotNull Minecraft146Platform.ColorsFirework firework() {
            if (this.firework == null) {
                this.firework = new Minecraft146PlatformImpl.ColorsFireworkImpl();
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
        public @NotNull Minecraft100Platform.ColorsText text() {
            if (this.text == null) {
                this.text = new Minecraft100PlatformImpl.ColorsTextImpl();
            }
            return this.text;
        }

    }

    static class BlocksImpl extends Minecraft161PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaLeaves() {
            return get("acacia_leaves");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaLog() {
            return get("acacia_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaPlanks() {
            return get("acacia_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaSapling() {
            return get("acacia_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaSlab() {
            return get("acacia_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaStairs() {
            return get("acacia_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaWood() {
            return get("acacia_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> allium() {
            return get("allium");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> azureBluet() {
            return get("azure_bluet");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchWood() {
            return get("birch_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackStainedGlass() {
            return get("black_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackStainedGlassPane() {
            return get("black_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueOrchid() {
            return get("blue_orchid");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueStainedGlass() {
            return get("blue_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueStainedGlassPane() {
            return get("blue_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brewingStand() {
            return get("brewing_stand");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownStainedGlass() {
            return get("brown_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownStainedGlassPane() {
            return get("brown_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chippedAnvil() {
            return get("chipped_anvil");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chiseledQuartzBlock() {
            return get("chiseled_quartz_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> comparator() {
            return get("comparator");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> creeperHead() {
            return get("creeper_head");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanStainedGlass() {
            return get("cyan_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanStainedGlassPane() {
            return get("cyan_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> damagedAnvil() {
            return get("damaged_anvil");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakLeaves() {
            return get("dark_oak_leaves");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakLog() {
            return get("dark_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakPlanks() {
            return get("dark_oak_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakSapling() {
            return get("dark_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakSlab() {
            return get("dark_oak_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakStairs() {
            return get("dark_oak_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakWood() {
            return get("dark_oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endPortalFrame() {
            return get("end_portal_frame");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayStainedGlass() {
            return get("gray_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayStainedGlassPane() {
            return get("gray_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenStainedGlass() {
            return get("green_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenStainedGlassPane() {
            return get("green_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> infestedChiseledStoneBricks() {
            return get("infested_chiseled_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> infestedCrackedStoneBricks() {
            return get("infested_cracked_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> infestedMossyStoneBricks() {
            return get("infested_mossy_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleWood() {
            return get("jungle_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> largeFern() {
            return get("large_fern");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueStainedGlass() {
            return get("light_blue_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueStainedGlassPane() {
            return get("light_blue_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayStainedGlass() {
            return get("light_gray_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayStainedGlassPane() {
            return get("light_gray_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lilac() {
            return get("lilac");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeStainedGlass() {
            return get("lime_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeStainedGlassPane() {
            return get("lime_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaStainedGlass() {
            return get("magenta_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaStainedGlassPane() {
            return get("magenta_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> melonStem() {
            return get("melon_stem");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mushroomStem() {
            return get("mushroom_stem");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakWallSign() {
            return get("oak_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakWood() {
            return get("oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeStainedGlass() {
            return get("orange_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeStainedGlassPane() {
            return get("orange_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeTulip() {
            return get("orange_tulip");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oxeyeDaisy() {
            return get("oxeye_daisy");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> packedIce() {
            return get("packed_ice");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> peony() {
            return get("peony");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkStainedGlass() {
            return get("pink_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkStainedGlassPane() {
            return get("pink_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkTulip() {
            return get("pink_tulip");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> playerHead() {
            return get("player_head");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> podzol() {
            return get("podzol");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedAcaciaSapling() {
            return get("potted_acacia_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedBirchSapling() {
            return get("potted_birch_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedBrownMushroom() {
            return get("potted_brown_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedCactus() {
            return get("potted_cactus");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedDandelion() {
            return get("potted_dandelion");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedDarkOakSapling() {
            return get("potted_dark_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedDeadBush() {
            return get("potted_dead_bush");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedFern() {
            return get("potted_fern");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedJungleSapling() {
            return get("potted_jungle_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedOakSapling() {
            return get("potted_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedPoppy() {
            return get("potted_poppy");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedRedMushroom() {
            return get("potted_red_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedSpruceSapling() {
            return get("potted_spruce_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pumpkinStem() {
            return get("pumpkin_stem");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleStainedGlass() {
            return get("purple_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleStainedGlassPane() {
            return get("purple_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> quartzPillar() {
            return get("quartz_pillar");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redSand() {
            return get("red_sand");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redStainedGlass() {
            return get("red_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redStainedGlassPane() {
            return get("red_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redTulip() {
            return get("red_tulip");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redstoneWallTorch() {
            return get("redstone_wall_torch");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> repeater() {
            return get("repeater");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> roseBush() {
            return get("rose_bush");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> skeletonSkull() {
            return get("skeleton_skull");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> slimeBlock() {
            return get("slime_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothQuartz() {
            return get("smooth_quartz");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothSandstone() {
            return get("smooth_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothStone() {
            return get("smooth_stone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceWood() {
            return get("spruce_wood");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sunflower() {
            return get("sunflower");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tallGrass() {
            return get("tall_grass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> wallTorch() {
            return get("wall_torch");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> waterCauldron() {
            return get("water_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteStainedGlass() {
            return get("white_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteStainedGlassPane() {
            return get("white_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteTulip() {
            return get("white_tulip");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> witherSkeletonSkull() {
            return get("wither_skeleton_skull");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowStainedGlass() {
            return get("yellow_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowStainedGlassPane() {
            return get("yellow_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> zombieHead() {
            return get("zombie_head");
        }

    }

    static class ItemsImpl extends Minecraft161PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaLeaves() {
            return get("acacia_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaLog() {
            return get("acacia_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaPlanks() {
            return get("acacia_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaSapling() {
            return get("acacia_sapling");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaSlab() {
            return get("acacia_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaStairs() {
            return get("acacia_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> allium() {
            return get("allium");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> azureBluet() {
            return get("azure_bluet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackStainedGlass() {
            return get("black_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackStainedGlassPane() {
            return get("black_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueOrchid() {
            return get("blue_orchid");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueStainedGlass() {
            return get("blue_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueStainedGlassPane() {
            return get("blue_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownStainedGlass() {
            return get("brown_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownStainedGlassPane() {
            return get("brown_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chippedAnvil() {
            return get("chipped_anvil");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chiseledQuartzBlock() {
            return get("chiseled_quartz_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> commandBlockMinecart() {
            return get("command_block_minecart");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cookedSalmon() {
            return get("cooked_salmon");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanStainedGlass() {
            return get("cyan_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanStainedGlassPane() {
            return get("cyan_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> damagedAnvil() {
            return get("damaged_anvil");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakLeaves() {
            return get("dark_oak_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakLog() {
            return get("dark_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakPlanks() {
            return get("dark_oak_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakSapling() {
            return get("dark_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakSlab() {
            return get("dark_oak_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakStairs() {
            return get("dark_oak_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> enchantedGoldenApple() {
            return get("enchanted_golden_apple");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endPortalFrame() {
            return get("end_portal_frame");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> enderDragonSpawnEgg() {
            return get("ender_dragon_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayStainedGlass() {
            return get("gray_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayStainedGlassPane() {
            return get("gray_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenStainedGlass() {
            return get("green_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenStainedGlassPane() {
            return get("green_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> infestedChiseledStoneBricks() {
            return get("infested_chiseled_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> infestedCrackedStoneBricks() {
            return get("infested_cracked_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> infestedMossyStoneBricks() {
            return get("infested_mossy_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironGolemSpawnEgg() {
            return get("iron_golem_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> largeFern() {
            return get("large_fern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueStainedGlass() {
            return get("light_blue_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueStainedGlassPane() {
            return get("light_blue_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayStainedGlass() {
            return get("light_gray_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayStainedGlassPane() {
            return get("light_gray_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lilac() {
            return get("lilac");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeStainedGlass() {
            return get("lime_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeStainedGlassPane() {
            return get("lime_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaStainedGlass() {
            return get("magenta_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaStainedGlassPane() {
            return get("magenta_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeStainedGlass() {
            return get("orange_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeStainedGlassPane() {
            return get("orange_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeTulip() {
            return get("orange_tulip");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oxeyeDaisy() {
            return get("oxeye_daisy");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> packedIce() {
            return get("packed_ice");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> peony() {
            return get("peony");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkStainedGlass() {
            return get("pink_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkStainedGlassPane() {
            return get("pink_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkTulip() {
            return get("pink_tulip");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> podzol() {
            return get("podzol");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pufferfish() {
            return get("pufferfish");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleStainedGlass() {
            return get("purple_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleStainedGlassPane() {
            return get("purple_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> quartzPillar() {
            return get("quartz_pillar");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redSand() {
            return get("red_sand");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redStainedGlass() {
            return get("red_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redStainedGlassPane() {
            return get("red_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redTulip() {
            return get("red_tulip");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> roseBush() {
            return get("rose_bush");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> salmon() {
            return get("salmon");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowGolemSpawnEgg() {
            return get("snow_golem_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sunflower() {
            return get("sunflower");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tallGrass() {
            return get("tall_grass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tropicalFish() {
            return get("tropical_fish");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteStainedGlass() {
            return get("white_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteStainedGlassPane() {
            return get("white_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteTulip() {
            return get("white_tulip");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> witherSpawnEgg() {
            return get("wither_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowStainedGlass() {
            return get("yellow_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowStainedGlassPane() {
            return get("yellow_stained_glass_pane");
        }

    }

    static class EntitiesImpl extends Minecraft161PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> fishingBobber() {
            return get("fishing_bobber");
        }

    }

    static class SoundsBlockImpl extends Minecraft142PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ladderStep() {
            return get("block.ladder.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockBasedrum() {
            return get("block.note_block.basedrum");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockBass() {
            return get("block.note_block.bass");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockHarp() {
            return get("block.note_block.harp");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockHat() {
            return get("block.note_block.hat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockPling() {
            return get("block.note_block.pling");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockSnare() {
            return get("block.note_block.snare");
        }

    }

    static class SoundsEntityImpl extends Minecraft161PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> batLoop() {
            return get("entity.bat.loop");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catHiss() {
            return get("entity.cat.hiss");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fireworkRocketBlast() {
            return get("entity.firework_rocket.blast");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fireworkRocketBlastFar() {
            return get("entity.firework_rocket.blast_far");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fireworkRocketLargeBlast() {
            return get("entity.firework_rocket.large_blast");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fireworkRocketLargeBlastFar() {
            return get("entity.firework_rocket.large_blast_far");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fireworkRocketTwinkle() {
            return get("entity.firework_rocket.twinkle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fireworkRocketTwinkleFar() {
            return get("entity.firework_rocket.twinkle_far");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> genericDeath() {
            return get("entity.generic.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ghastScream() {
            return get("entity.ghast.scream");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hostileBigFall() {
            return get("entity.hostile.big_fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hostileDeath() {
            return get("entity.hostile.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hostileHurt() {
            return get("entity.hostile.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hostileSmallFall() {
            return get("entity.hostile.small_fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hostileSplash() {
            return get("entity.hostile.splash");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> hostileSwim() {
            return get("entity.hostile.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> magmaCubeJump() {
            return get("entity.magma_cube.jump");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerBigFall() {
            return get("entity.player.big_fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerDeath() {
            return get("entity.player.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerHurt() {
            return get("entity.player.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerSmallFall() {
            return get("entity.player.small_fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerSplash() {
            return get("entity.player.splash");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerSwim() {
            return get("entity.player.swim");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> splashPotionBreak() {
            return get("entity.splash_potion.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> tntPrimed() {
            return get("entity.tnt.primed");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfHowl() {
            return get("entity.wolf.howl");
        }

    }

    static class SoundsMusicImpl implements SoundsMusic {

        protected final @NotNull NexoMinecraft nexo;

        public SoundsMusicImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creative() {
            return get("music.creative");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> credits() {
            return get("music.credits");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> dragon() {
            return get("music.dragon");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> end() {
            return get("music.end");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> game() {
            return get("music.game");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> menu() {
            return get("music.menu");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
        }

    }

    static class SoundsMusicDiscImpl implements SoundsMusicDisc {

        protected final @NotNull NexoMinecraft nexo;

        public SoundsMusicDiscImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> _11() {
            return get("music_disc.11");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> _13() {
            return get("music_disc.13");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blocks() {
            return get("music_disc.blocks");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cat() {
            return get("music_disc.cat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chirp() {
            return get("music_disc.chirp");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> far() {
            return get("music_disc.far");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mall() {
            return get("music_disc.mall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mellohi() {
            return get("music_disc.mellohi");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stal() {
            return get("music_disc.stal");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> strad() {
            return get("music_disc.strad");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wait_() {
            return get("music_disc.wait");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ward() {
            return get("music_disc.ward");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
        }

    }

    static class ParticlesImpl extends Minecraft146PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> block() {
            return get("block");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fishing() {
            return get("fishing");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> item() {
            return get("item");
        }

    }

    static class LootsBlockImpl extends Minecraft161PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaLeaves() {
            return get("blocks/acacia_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaLog() {
            return get("blocks/acacia_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaPlanks() {
            return get("blocks/acacia_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaSapling() {
            return get("blocks/acacia_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaSlab() {
            return get("blocks/acacia_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaStairs() {
            return get("blocks/acacia_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaWood() {
            return get("blocks/acacia_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> allium() {
            return get("blocks/allium");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> azureBluet() {
            return get("blocks/azure_bluet");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchWood() {
            return get("blocks/birch_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackStainedGlass() {
            return get("blocks/black_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackStainedGlassPane() {
            return get("blocks/black_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueOrchid() {
            return get("blocks/blue_orchid");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueStainedGlass() {
            return get("blocks/blue_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueStainedGlassPane() {
            return get("blocks/blue_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brewingStand() {
            return get("blocks/brewing_stand");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownStainedGlass() {
            return get("blocks/brown_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownStainedGlassPane() {
            return get("blocks/brown_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chippedAnvil() {
            return get("blocks/chipped_anvil");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chiseledQuartzBlock() {
            return get("blocks/chiseled_quartz_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> comparator() {
            return get("blocks/comparator");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> creeperHead() {
            return get("blocks/creeper_head");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanStainedGlass() {
            return get("blocks/cyan_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanStainedGlassPane() {
            return get("blocks/cyan_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> damagedAnvil() {
            return get("blocks/damaged_anvil");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakLeaves() {
            return get("blocks/dark_oak_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakLog() {
            return get("blocks/dark_oak_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakPlanks() {
            return get("blocks/dark_oak_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakSapling() {
            return get("blocks/dark_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakSlab() {
            return get("blocks/dark_oak_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakStairs() {
            return get("blocks/dark_oak_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakWood() {
            return get("blocks/dark_oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayStainedGlass() {
            return get("blocks/gray_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayStainedGlassPane() {
            return get("blocks/gray_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenStainedGlass() {
            return get("blocks/green_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenStainedGlassPane() {
            return get("blocks/green_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> infestedChiseledStoneBricks() {
            return get("blocks/infested_chiseled_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> infestedCrackedStoneBricks() {
            return get("blocks/infested_cracked_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> infestedMossyStoneBricks() {
            return get("blocks/infested_mossy_stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleWood() {
            return get("blocks/jungle_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> largeFern() {
            return get("blocks/large_fern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueStainedGlass() {
            return get("blocks/light_blue_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueStainedGlassPane() {
            return get("blocks/light_blue_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayStainedGlass() {
            return get("blocks/light_gray_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayStainedGlassPane() {
            return get("blocks/light_gray_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lilac() {
            return get("blocks/lilac");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeStainedGlass() {
            return get("blocks/lime_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeStainedGlassPane() {
            return get("blocks/lime_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaStainedGlass() {
            return get("blocks/magenta_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaStainedGlassPane() {
            return get("blocks/magenta_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> melonStem() {
            return get("blocks/melon_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mushroomStem() {
            return get("blocks/mushroom_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakWood() {
            return get("blocks/oak_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeStainedGlass() {
            return get("blocks/orange_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeStainedGlassPane() {
            return get("blocks/orange_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeTulip() {
            return get("blocks/orange_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oxeyeDaisy() {
            return get("blocks/oxeye_daisy");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> packedIce() {
            return get("blocks/packed_ice");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> peony() {
            return get("blocks/peony");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkStainedGlass() {
            return get("blocks/pink_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkStainedGlassPane() {
            return get("blocks/pink_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkTulip() {
            return get("blocks/pink_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> playerHead() {
            return get("blocks/player_head");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> podzol() {
            return get("blocks/podzol");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedAcaciaSapling() {
            return get("blocks/potted_acacia_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedBirchSapling() {
            return get("blocks/potted_birch_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedBrownMushroom() {
            return get("blocks/potted_brown_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedCactus() {
            return get("blocks/potted_cactus");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedDandelion() {
            return get("blocks/potted_dandelion");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedDarkOakSapling() {
            return get("blocks/potted_dark_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedDeadBush() {
            return get("blocks/potted_dead_bush");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedFern() {
            return get("blocks/potted_fern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedJungleSapling() {
            return get("blocks/potted_jungle_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedOakSapling() {
            return get("blocks/potted_oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedPoppy() {
            return get("blocks/potted_poppy");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedRedMushroom() {
            return get("blocks/potted_red_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedSpruceSapling() {
            return get("blocks/potted_spruce_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pumpkinStem() {
            return get("blocks/pumpkin_stem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleStainedGlass() {
            return get("blocks/purple_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleStainedGlassPane() {
            return get("blocks/purple_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> quartzPillar() {
            return get("blocks/quartz_pillar");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redSand() {
            return get("blocks/red_sand");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redStainedGlass() {
            return get("blocks/red_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redStainedGlassPane() {
            return get("blocks/red_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redTulip() {
            return get("blocks/red_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> repeater() {
            return get("blocks/repeater");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> roseBush() {
            return get("blocks/rose_bush");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> skeletonSkull() {
            return get("blocks/skeleton_skull");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> slimeBlock() {
            return get("blocks/slime_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smoothQuartz() {
            return get("blocks/smooth_quartz");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smoothSandstone() {
            return get("blocks/smooth_sandstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smoothStone() {
            return get("blocks/smooth_stone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceWood() {
            return get("blocks/spruce_wood");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sunflower() {
            return get("blocks/sunflower");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tallGrass() {
            return get("blocks/tall_grass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> waterCauldron() {
            return get("blocks/water_cauldron");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteStainedGlass() {
            return get("blocks/white_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteStainedGlassPane() {
            return get("blocks/white_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteTulip() {
            return get("blocks/white_tulip");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> witherSkeletonSkull() {
            return get("blocks/wither_skeleton_skull");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowStainedGlass() {
            return get("blocks/yellow_stained_glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowStainedGlassPane() {
            return get("blocks/yellow_stained_glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> zombieHead() {
            return get("blocks/zombie_head");
        }

    }

    static class LootsGameplayImpl implements LootsGameplay {

        protected final @NotNull NexoMinecraft nexo;

        public LootsGameplayImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> fishing() {
            return get("gameplay/fishing");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> fishingFish() {
            return get("gameplay/fishing/fish");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> fishingJunk() {
            return get("gameplay/fishing/junk");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> fishingTreasure() {
            return get("gameplay/fishing/treasure");
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class BiomesImpl extends Minecraft121PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> badlands() {
            return get("badlands");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> birchForest() {
            return get("birch_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> darkForest() {
            return get("dark_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> deepOcean() {
            return get("deep_ocean");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> oldGrowthPineTaiga() {
            return get("old_growth_pine_taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> savanna() {
            return get("savanna");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> savannaPlateau() {
            return get("savanna_plateau");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> snowyBeach() {
            return get("snowy_beach");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> snowyTaiga() {
            return get("snowy_taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> sparseJungle() {
            return get("sparse_jungle");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> stonyShore() {
            return get("stony_shore");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> windsweptForest() {
            return get("windswept_forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> woodedBadlands() {
            return get("wooded_badlands");
        }

    }

    static class DecorationsImpl extends Minecraft100PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> birchTall() {
            return get("birch_tall");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> brownMushroomNether() {
            return get("brown_mushroom_nether");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> brownMushroomNormal() {
            return get("brown_mushroom_normal");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> brownMushroomOldGrowth() {
            return get("brown_mushroom_old_growth");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> brownMushroomSwamp() {
            return get("brown_mushroom_swamp");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> brownMushroomTaiga() {
            return get("brown_mushroom_taiga");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> darkForestVegetation() {
            return get("dark_forest_vegetation");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> desertWell() {
            return get("desert_well");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> diskClay() {
            return get("disk_clay");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> diskGravel() {
            return get("disk_gravel");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> diskSand() {
            return get("disk_sand");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> endSpike() {
            return get("end_spike");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerDefault() {
            return get("flower_default");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerFlowerForest() {
            return get("flower_flower_forest");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerForestFlowers() {
            return get("flower_forest_flowers");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerPlains() {
            return get("flower_plains");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerSwamp() {
            return get("flower_swamp");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> flowerWarm() {
            return get("flower_warm");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> forestFlowers() {
            return get("forest_flowers");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> forestRock() {
            return get("forest_rock");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> glowstone() {
            return get("glowstone");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> glowstoneExtra() {
            return get("glowstone_extra");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> icePatch() {
            return get("ice_patch");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> iceSpike() {
            return get("ice_spike");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> lakeLavaSurface() {
            return get("lake_lava_surface");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> lakeLavaUnderground() {
            return get("lake_lava_underground");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> monsterRoom() {
            return get("monster_room");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> mushroomIslandVegetation() {
            return get("mushroom_island_vegetation");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreDirt() {
            return get("ore_dirt");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreEmerald() {
            return get("ore_emerald");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreGravel() {
            return get("ore_gravel");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreInfested() {
            return get("ore_infested");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreQuartzNether() {
            return get("ore_quartz_nether");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchCactusDecorated() {
            return get("patch_cactus_decorated");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchCactusDesert() {
            return get("patch_cactus_desert");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchDeadBush() {
            return get("patch_dead_bush");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchDeadBush2() {
            return get("patch_dead_bush_2");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchDeadBushBadlands() {
            return get("patch_dead_bush_badlands");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchFire() {
            return get("patch_fire");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassBadlands() {
            return get("patch_grass_badlands");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassForest() {
            return get("patch_grass_forest");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassJungle() {
            return get("patch_grass_jungle");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassNormal() {
            return get("patch_grass_normal");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassPlain() {
            return get("patch_grass_plain");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassSavanna() {
            return get("patch_grass_savanna");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassTaiga() {
            return get("patch_grass_taiga");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchGrassTaiga2() {
            return get("patch_grass_taiga_2");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchLargeFern() {
            return get("patch_large_fern");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchMelon() {
            return get("patch_melon");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchPumpkin() {
            return get("patch_pumpkin");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchSugarCane() {
            return get("patch_sugar_cane");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchSugarCaneBadlands() {
            return get("patch_sugar_cane_badlands");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchSugarCaneDesert() {
            return get("patch_sugar_cane_desert");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchSugarCaneSwamp() {
            return get("patch_sugar_cane_swamp");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchSunflower() {
            return get("patch_sunflower");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchTallGrass() {
            return get("patch_tall_grass");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchTallGrass2() {
            return get("patch_tall_grass_2");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchWaterlily() {
            return get("patch_waterlily");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redMushroomNether() {
            return get("red_mushroom_nether");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redMushroomNormal() {
            return get("red_mushroom_normal");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redMushroomOldGrowth() {
            return get("red_mushroom_old_growth");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redMushroomSwamp() {
            return get("red_mushroom_swamp");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> redMushroomTaiga() {
            return get("red_mushroom_taiga");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> springClosed() {
            return get("spring_closed");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> springLava() {
            return get("spring_lava");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> springOpen() {
            return get("spring_open");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> springWater() {
            return get("spring_water");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesBadlands() {
            return get("trees_badlands");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesBirch() {
            return get("trees_birch");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesFlowerForest() {
            return get("trees_flower_forest");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesJungle() {
            return get("trees_jungle");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesOldGrowthPineTaiga() {
            return get("trees_old_growth_pine_taiga");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesOldGrowthSpruceTaiga() {
            return get("trees_old_growth_spruce_taiga");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesPlains() {
            return get("trees_plains");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesSavanna() {
            return get("trees_savanna");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesSnowy() {
            return get("trees_snowy");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesSparseJungle() {
            return get("trees_sparse_jungle");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesSwamp() {
            return get("trees_swamp");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesTaiga() {
            return get("trees_taiga");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> vines() {
            return get("vines");
        }

    }

    static class CommandsImpl extends Minecraft164PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> setblock() {
            return get("setblock");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> setworldspawn() {
            return get("setworldspawn");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> summon() {
            return get("summon");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> tellraw() {
            return get("tellraw");
        }

    }

    static class AttributesImpl extends Minecraft100PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericAttackDamage() {
            return getDouble("generic/attack_damage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericFollowRange() {
            return getDouble("generic/follow_range");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericKnockbackResistance() {
            return getDouble("generic/knockback_resistance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericMaxHealth() {
            return getDouble("generic/max_health");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericMovementSpeed() {
            return getDouble("generic/movement_speed");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> horseJumpStrength() {
            return getDouble("generic/jump_strength");
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> zombieSpawnReinforcements() {
            return getDouble("zombie/spawn_reinforcements");
        }

    }

    static class ShadersImpl extends Minecraft100PlatformImpl.ShadersImpl implements Shaders {

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Shader> antialias() {
            return get("shaders/program/antialias");
        }

        @Override
        public @Nullable Resource<Shader> bits() {
            return get("shaders/program/bits");
        }

        @Override
        public @Nullable Resource<Shader> blit() {
            return get("shaders/program/blit");
        }

        @Override
        public @Nullable Resource<Shader> blobs() {
            return get("shaders/program/blobs");
        }

        @Override
        public @Nullable Resource<Shader> blobs2() {
            return get("shaders/program/blobs2");
        }

        @Override
        public @Nullable Resource<Shader> bloom() {
            return get("shaders/program/bloom");
        }

        @Override
        public @Nullable Resource<Shader> blur() {
            return get("shaders/program/blur");
        }

        @Override
        public @Nullable Resource<Shader> bumpy() {
            return get("shaders/program/bumpy");
        }

        @Override
        public @Nullable Resource<Shader> colorConvolve() {
            return get("shaders/program/color_convolve");
        }

        @Override
        public @Nullable Resource<Shader> deconverge() {
            return get("shaders/program/deconverge");
        }

        @Override
        public @Nullable Resource<Shader> downscale() {
            return get("shaders/program/downscale");
        }

        @Override
        public @Nullable Resource<Shader> flip() {
            return get("shaders/program/flip");
        }

        @Override
        public @Nullable Resource<Shader> fxaa() {
            return get("shaders/program/fxaa");
        }

        @Override
        public @Nullable Resource<Shader> invert() {
            return get("shaders/program/invert");
        }

        @Override
        public @Nullable Resource<Shader> ntscDecode() {
            return get("shaders/program/ntsc_decode");
        }

        @Override
        public @Nullable Resource<Shader> ntscEncode() {
            return get("shaders/program/ntsc_encode");
        }

        @Override
        public @Nullable Resource<Shader> outline() {
            return get("shaders/program/outline");
        }

        @Override
        public @Nullable Resource<Shader> outlineCombine() {
            return get("shaders/program/outline_combine");
        }

        @Override
        public @Nullable Resource<Shader> outlineSoft() {
            return get("shaders/program/outline_soft");
        }

        @Override
        public @Nullable Resource<Shader> outlineWatercolor() {
            return get("shaders/program/outline_watercolor");
        }

        @Override
        public @Nullable Resource<Shader> overlay() {
            return get("shaders/program/overlay");
        }

        @Override
        public @Nullable Resource<Shader> phosphor() {
            return get("shaders/program/phosphor");
        }

        @Override
        public @Nullable Resource<Shader> scanPincushion() {
            return get("shaders/program/scan_pincushion");
        }

        @Override
        public @Nullable Resource<Shader> sobel() {
            return get("shaders/program/sobel");
        }

        @Override
        public @Nullable Resource<Shader> wobble() {
            return get("shaders/program/wobble");
        }

    }

    static class ImagesBlockImpl extends Minecraft161PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> dirtPodzolSide() {
            return get("textures/block/podzol_side.png");
        }

        @Override
        public @Nullable Resource<Image> dirtPodzolTop() {
            return get("textures/block/podzol_top.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantFernBottom() {
            return get("textures/block/large_fern_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantFernTop() {
            return get("textures/block/large_fern_top.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantGrassBottom() {
            return get("textures/block/tall_grass_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantGrassTop() {
            return get("textures/block/tall_grass_top.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantPaeoniaBottom() {
            return get("textures/block/peony_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantPaeoniaTop() {
            return get("textures/block/peony_top.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantRoseBottom() {
            return get("textures/block/rose_bush_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantRoseTop() {
            return get("textures/block/rose_bush_top.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantSunflowerBack() {
            return get("textures/block/sunflower_back.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantSunflowerBottom() {
            return get("textures/block/sunflower_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantSunflowerFront() {
            return get("textures/block/sunflower_front.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantSunflowerTop() {
            return get("textures/block/sunflower_top.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantSyringaBottom() {
            return get("textures/block/lilac_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> doublePlantSyringaTop() {
            return get("textures/block/lilac_top.png");
        }

        @Override
        public @Nullable Resource<Image> flowerAllium() {
            return get("textures/block/allium.png");
        }

        @Override
        public @Nullable Resource<Image> flowerBlueOrchid() {
            return get("textures/block/blue_orchid.png");
        }

        @Override
        public @Nullable Resource<Image> flowerHoustonia() {
            return get("textures/block/azure_bluet.png");
        }

        @Override
        public @Nullable Resource<Image> flowerOxeyeDaisy() {
            return get("textures/block/oxeye_daisy.png");
        }

        @Override
        public @Nullable Resource<Image> flowerPaeonia() {
            return get("textures/block/peony_top.png");
        }

        @Override
        public @Nullable Resource<Image> flowerTulipOrange() {
            return get("textures/block/orange_tulip.png");
        }

        @Override
        public @Nullable Resource<Image> flowerTulipPink() {
            return get("textures/block/pink_tulip.png");
        }

        @Override
        public @Nullable Resource<Image> flowerTulipRed() {
            return get("textures/block/red_tulip.png");
        }

        @Override
        public @Nullable Resource<Image> flowerTulipWhite() {
            return get("textures/block/white_tulip.png");
        }

        @Override
        public @Nullable Resource<Image> glassBlack() {
            return get("textures/block/black_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassBlue() {
            return get("textures/block/blue_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassBrown() {
            return get("textures/block/brown_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassCyan() {
            return get("textures/block/cyan_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassGray() {
            return get("textures/block/gray_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassGreen() {
            return get("textures/block/green_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassLightBlue() {
            return get("textures/block/light_blue_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassLime() {
            return get("textures/block/lime_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassMagenta() {
            return get("textures/block/magenta_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassOrange() {
            return get("textures/block/orange_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopBlack() {
            return get("textures/block/black_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopBlue() {
            return get("textures/block/blue_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopBrown() {
            return get("textures/block/brown_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopCyan() {
            return get("textures/block/cyan_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopGray() {
            return get("textures/block/gray_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopGreen() {
            return get("textures/block/green_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopLightBlue() {
            return get("textures/block/light_blue_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopLime() {
            return get("textures/block/lime_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopMagenta() {
            return get("textures/block/magenta_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopOrange() {
            return get("textures/block/orange_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopPink() {
            return get("textures/block/pink_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopPurple() {
            return get("textures/block/purple_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopRed() {
            return get("textures/block/red_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopSilver() {
            return get("textures/block/light_gray_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopWhite() {
            return get("textures/block/white_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPaneTopYellow() {
            return get("textures/block/yellow_stained_glass_pane_top.png");
        }

        @Override
        public @Nullable Resource<Image> glassPink() {
            return get("textures/block/pink_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassPurple() {
            return get("textures/block/purple_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassRed() {
            return get("textures/block/red_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassSilver() {
            return get("textures/block/light_gray_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassWhite() {
            return get("textures/block/white_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> glassYellow() {
            return get("textures/block/yellow_stained_glass.png");
        }

        @Override
        public @Nullable Resource<Image> icePacked() {
            return get("textures/block/packed_ice.png");
        }

        @Override
        public @Nullable Resource<Image> leavesAcacia() {
            return get("textures/block/acacia_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> leavesAcaciaOpaque() {
            return get("textures/block/acacia_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> leavesBigOak() {
            return get("textures/block/dark_oak_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> leavesBigOakOpaque() {
            return get("textures/block/dark_oak_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> logAcacia() {
            return get("textures/block/acacia_log.png");
        }

        @Override
        public @Nullable Resource<Image> logAcaciaTop() {
            return get("textures/block/acacia_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> logBigOak() {
            return get("textures/block/dark_oak_log.png");
        }

        @Override
        public @Nullable Resource<Image> logBigOakTop() {
            return get("textures/block/dark_oak_log_top.png");
        }

        @Override
        public @Nullable Resource<Image> planksAcacia() {
            return get("textures/block/acacia_planks.png");
        }

        @Override
        public @Nullable Resource<Image> planksBigOak() {
            return get("textures/block/dark_oak_planks.png");
        }

        @Override
        public @Nullable Resource<Image> redSand() {
            return get("textures/block/red_sand.png");
        }

        @Override
        public @Nullable Resource<Image> saplingAcacia() {
            return get("textures/block/acacia_sapling.png");
        }

        @Override
        public @Nullable Resource<Image> saplingRoofedOak() {
            return get("textures/block/dark_oak_sapling.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft161PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> resourcePacks() {
            return null;
        }

    }

    static class ImagesItemImpl extends Minecraft161PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> fishClownfishRaw() {
            return get("textures/item/tropical_fish.png");
        }

        @Override
        public @Nullable Resource<Image> fishCodCooked() {
            return get("textures/item/cooked_cod.png");
        }

        @Override
        public @Nullable Resource<Image> fishCodRaw() {
            return get("textures/item/cod.png");
        }

        @Override
        public @Nullable Resource<Image> fishPufferfishRaw() {
            return get("textures/item/pufferfish.png");
        }

        @Override
        public @Nullable Resource<Image> fishSalmonCooked() {
            return get("textures/item/cooked_salmon.png");
        }

        @Override
        public @Nullable Resource<Image> fishSalmonRaw() {
            return get("textures/item/salmon.png");
        }

        @Override
        public @Nullable Resource<Image> minecartCommandBlock() {
            return get("textures/item/command_block_minecart.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft161PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaLeaves() {
            return get("models/block/acacia_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaLog() {
            return get("models/block/acacia_log.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaPlanks() {
            return get("models/block/acacia_planks.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaSapling() {
            return get("models/block/acacia_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaSlab() {
            return get("models/block/acacia_slab.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaStairs() {
            return get("models/block/acacia_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaWood() {
            return get("models/block/acacia_wood.json");
        }

        @Override
        public @Nullable Resource<Model> allium() {
            return get("models/block/allium.json");
        }

        @Override
        public @Nullable Resource<Model> azureBluet() {
            return get("models/block/azure_bluet.json");
        }

        @Override
        public @Nullable Resource<Model> birchWood() {
            return get("models/block/birch_wood.json");
        }

        @Override
        public @Nullable Resource<Model> blackStainedGlass() {
            return get("models/block/black_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blackStainedGlassPane() {
            return get("models/block/black_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> blueOrchid() {
            return get("models/block/blue_orchid.json");
        }

        @Override
        public @Nullable Resource<Model> blueStainedGlass() {
            return get("models/block/blue_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blueStainedGlassPane() {
            return get("models/block/blue_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> brewingStand() {
            return get("models/block/brewing_stand.json");
        }

        @Override
        public @Nullable Resource<Model> brownStainedGlass() {
            return get("models/block/brown_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> brownStainedGlassPane() {
            return get("models/block/brown_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> chippedAnvil() {
            return get("models/block/chipped_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledQuartzBlock() {
            return get("models/block/chiseled_quartz_block.json");
        }

        @Override
        public @Nullable Resource<Model> comparator() {
            return get("models/block/comparator.json");
        }

        @Override
        public @Nullable Resource<Model> creeperHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> cyanStainedGlass() {
            return get("models/block/cyan_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> cyanStainedGlassPane() {
            return get("models/block/cyan_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> damagedAnvil() {
            return get("models/block/damaged_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakLeaves() {
            return get("models/block/dark_oak_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakLog() {
            return get("models/block/dark_oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakPlanks() {
            return get("models/block/dark_oak_planks.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakSapling() {
            return get("models/block/dark_oak_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakSlab() {
            return get("models/block/dark_oak_slab.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakStairs() {
            return get("models/block/dark_oak_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakWood() {
            return get("models/block/dark_oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> endPortalFrame() {
            return get("models/block/end_portal_frame.json");
        }

        @Override
        public @Nullable Resource<Model> grayStainedGlass() {
            return get("models/block/gray_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> grayStainedGlassPane() {
            return get("models/block/gray_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> greenStainedGlass() {
            return get("models/block/green_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> greenStainedGlassPane() {
            return get("models/block/green_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> infestedChiseledStoneBricks() {
            return get("models/block/chiseled_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> infestedCrackedStoneBricks() {
            return get("models/block/cracked_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> infestedMossyStoneBricks() {
            return get("models/block/mossy_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> jungleWood() {
            return get("models/block/jungle_wood.json");
        }

        @Override
        public @Nullable Resource<Model> largeFern() {
            return get("models/block/large_fern_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueStainedGlass() {
            return get("models/block/light_blue_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueStainedGlassPane() {
            return get("models/block/light_blue_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayStainedGlass() {
            return get("models/block/light_gray_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayStainedGlassPane() {
            return get("models/block/light_gray_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> lilac() {
            return get("models/block/lilac_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> limeStainedGlass() {
            return get("models/block/lime_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> limeStainedGlassPane() {
            return get("models/block/lime_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> magentaStainedGlass() {
            return get("models/block/magenta_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> magentaStainedGlassPane() {
            return get("models/block/magenta_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> melonStem() {
            return get("models/block/melon_stem_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> mushroomStem() {
            return get("models/block/mushroom_stem.json");
        }

        @Override
        public @Nullable Resource<Model> oakWallSign() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> oakWood() {
            return get("models/block/oak_wood.json");
        }

        @Override
        public @Nullable Resource<Model> orangeStainedGlass() {
            return get("models/block/orange_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> orangeStainedGlassPane() {
            return get("models/block/orange_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> orangeTulip() {
            return get("models/block/orange_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> oxeyeDaisy() {
            return get("models/block/oxeye_daisy.json");
        }

        @Override
        public @Nullable Resource<Model> packedIce() {
            return get("models/block/packed_ice.json");
        }

        @Override
        public @Nullable Resource<Model> peony() {
            return get("models/block/peony_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> pinkStainedGlass() {
            return get("models/block/pink_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> pinkStainedGlassPane() {
            return get("models/block/pink_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> pinkTulip() {
            return get("models/block/pink_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> playerHead() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> podzol() {
            return get("models/block/podzol.json");
        }

        @Override
        public @Nullable Resource<Model> pottedAcaciaSapling() {
            return get("models/block/potted_acacia_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> pottedBirchSapling() {
            return get("models/block/potted_birch_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> pottedBrownMushroom() {
            return get("models/block/potted_brown_mushroom.json");
        }

        @Override
        public @Nullable Resource<Model> pottedCactus() {
            return get("models/block/potted_cactus.json");
        }

        @Override
        public @Nullable Resource<Model> pottedDandelion() {
            return get("models/block/potted_dandelion.json");
        }

        @Override
        public @Nullable Resource<Model> pottedDarkOakSapling() {
            return get("models/block/potted_dark_oak_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> pottedDeadBush() {
            return get("models/block/potted_dead_bush.json");
        }

        @Override
        public @Nullable Resource<Model> pottedFern() {
            return get("models/block/potted_fern.json");
        }

        @Override
        public @Nullable Resource<Model> pottedJungleSapling() {
            return get("models/block/potted_jungle_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> pottedOakSapling() {
            return get("models/block/potted_oak_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> pottedPoppy() {
            return get("models/block/potted_poppy.json");
        }

        @Override
        public @Nullable Resource<Model> pottedRedMushroom() {
            return get("models/block/potted_red_mushroom.json");
        }

        @Override
        public @Nullable Resource<Model> pottedSpruceSapling() {
            return get("models/block/potted_spruce_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkinStem() {
            return get("models/block/pumpkin_stem_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> purpleStainedGlass() {
            return get("models/block/purple_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> purpleStainedGlassPane() {
            return get("models/block/purple_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> quartzPillar() {
            return get("models/block/quartz_pillar.json");
        }

        @Override
        public @Nullable Resource<Model> redSand() {
            return get("models/block/red_sand.json");
        }

        @Override
        public @Nullable Resource<Model> redStainedGlass() {
            return get("models/block/red_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> redStainedGlassPane() {
            return get("models/block/red_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> redTulip() {
            return get("models/block/red_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneWallTorch() {
            return get("models/block/redstone_wall_torch.json");
        }

        @Override
        public @Nullable Resource<Model> repeater() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> roseBush() {
            return get("models/block/rose_bush_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> skeletonSkull() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> slimeBlock() {
            return get("models/block/slime_block.json");
        }

        @Override
        public @Nullable Resource<Model> smoothQuartz() {
            return get("models/block/smooth_quartz.json");
        }

        @Override
        public @Nullable Resource<Model> smoothSandstone() {
            return get("models/block/smooth_sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> smoothStone() {
            return get("models/block/smooth_stone.json");
        }

        @Override
        public @Nullable Resource<Model> spruceWood() {
            return get("models/block/spruce_wood.json");
        }

        @Override
        public @Nullable Resource<Model> sunflower() {
            return get("models/block/sunflower_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> tallGrass() {
            return get("models/block/tall_grass_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> wallTorch() {
            return get("models/block/wall_torch.json");
        }

        @Override
        public @Nullable Resource<Model> waterCauldron() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> whiteStainedGlass() {
            return get("models/block/white_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> whiteStainedGlassPane() {
            return get("models/block/white_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> whiteTulip() {
            return get("models/block/white_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> witherSkeletonSkull() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> yellowStainedGlass() {
            return get("models/block/yellow_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> yellowStainedGlassPane() {
            return get("models/block/yellow_stained_glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> zombieHead() {
            return null;
        }

    }

    static class ModelsItemImpl extends Minecraft161PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaLeaves() {
            return get("models/item/acacia_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaLog() {
            return get("models/item/acacia_log.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaPlanks() {
            return get("models/item/acacia_planks.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaSapling() {
            return get("models/item/acacia_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaSlab() {
            return get("models/item/acacia_slab.json");
        }

        @Override
        public @Nullable Resource<Model> acaciaStairs() {
            return get("models/item/acacia_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> allium() {
            return get("models/item/allium.json");
        }

        @Override
        public @Nullable Resource<Model> azureBluet() {
            return get("models/item/azure_bluet.json");
        }

        @Override
        public @Nullable Resource<Model> blackStainedGlass() {
            return get("models/item/black_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blackStainedGlassPane() {
            return get("models/item/black_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> blueOrchid() {
            return get("models/item/blue_orchid.json");
        }

        @Override
        public @Nullable Resource<Model> blueStainedGlass() {
            return get("models/item/blue_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> blueStainedGlassPane() {
            return get("models/item/blue_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> brownStainedGlass() {
            return get("models/item/brown_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> brownStainedGlassPane() {
            return get("models/item/brown_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> chippedAnvil() {
            return get("models/item/chipped_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> chiseledQuartzBlock() {
            return get("models/item/chiseled_quartz_block.json");
        }

        @Override
        public @Nullable Resource<Model> commandBlockMinecart() {
            return get("models/item/command_block_minecart.json");
        }

        @Override
        public @Nullable Resource<Model> cookedSalmon() {
            return get("models/item/cooked_salmon.json");
        }

        @Override
        public @Nullable Resource<Model> cyanStainedGlass() {
            return get("models/item/cyan_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> cyanStainedGlassPane() {
            return get("models/item/cyan_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> damagedAnvil() {
            return get("models/item/damaged_anvil.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakLeaves() {
            return get("models/item/dark_oak_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakLog() {
            return get("models/item/dark_oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakPlanks() {
            return get("models/item/dark_oak_planks.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakSapling() {
            return get("models/item/dark_oak_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakSlab() {
            return get("models/item/dark_oak_slab.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakStairs() {
            return get("models/item/dark_oak_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> enchantedGoldenApple() {
            return get("models/item/enchanted_golden_apple.json");
        }

        @Override
        public @Nullable Resource<Model> endPortalFrame() {
            return get("models/item/end_portal_frame.json");
        }

        @Override
        public @Nullable Resource<Model> enderDragonSpawnEgg() {
            return get("models/item/ender_dragon_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> grayStainedGlass() {
            return get("models/item/gray_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> grayStainedGlassPane() {
            return get("models/item/gray_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> greenStainedGlass() {
            return get("models/item/green_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> greenStainedGlassPane() {
            return get("models/item/green_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> infestedChiseledStoneBricks() {
            return get("models/item/infested_chiseled_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> infestedCrackedStoneBricks() {
            return get("models/item/infested_cracked_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> infestedMossyStoneBricks() {
            return get("models/item/infested_mossy_stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> ironGolemSpawnEgg() {
            return get("models/item/iron_golem_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> largeFern() {
            return get("models/item/large_fern.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueStainedGlass() {
            return get("models/item/light_blue_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueStainedGlassPane() {
            return get("models/item/light_blue_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayStainedGlass() {
            return get("models/item/light_gray_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayStainedGlassPane() {
            return get("models/item/light_gray_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> lilac() {
            return get("models/item/lilac.json");
        }

        @Override
        public @Nullable Resource<Model> limeStainedGlass() {
            return get("models/item/lime_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> limeStainedGlassPane() {
            return get("models/item/lime_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> magentaStainedGlass() {
            return get("models/item/magenta_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> magentaStainedGlassPane() {
            return get("models/item/magenta_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> orangeStainedGlass() {
            return get("models/item/orange_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> orangeStainedGlassPane() {
            return get("models/item/orange_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> orangeTulip() {
            return get("models/item/orange_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> oxeyeDaisy() {
            return get("models/item/oxeye_daisy.json");
        }

        @Override
        public @Nullable Resource<Model> packedIce() {
            return get("models/item/packed_ice.json");
        }

        @Override
        public @Nullable Resource<Model> peony() {
            return get("models/item/peony.json");
        }

        @Override
        public @Nullable Resource<Model> pinkStainedGlass() {
            return get("models/item/pink_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> pinkStainedGlassPane() {
            return get("models/item/pink_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> pinkTulip() {
            return get("models/item/pink_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> podzol() {
            return get("models/item/podzol.json");
        }

        @Override
        public @Nullable Resource<Model> pufferfish() {
            return get("models/item/pufferfish.json");
        }

        @Override
        public @Nullable Resource<Model> purpleStainedGlass() {
            return get("models/item/purple_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> purpleStainedGlassPane() {
            return get("models/item/purple_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> quartzPillar() {
            return get("models/item/quartz_pillar.json");
        }

        @Override
        public @Nullable Resource<Model> redSand() {
            return get("models/item/red_sand.json");
        }

        @Override
        public @Nullable Resource<Model> redStainedGlass() {
            return get("models/item/red_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> redStainedGlassPane() {
            return get("models/item/red_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> redTulip() {
            return get("models/item/red_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> roseBush() {
            return get("models/item/rose_bush.json");
        }

        @Override
        public @Nullable Resource<Model> salmon() {
            return get("models/item/salmon.json");
        }

        @Override
        public @Nullable Resource<Model> snowGolemSpawnEgg() {
            return get("models/item/snow_golem_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> sunflower() {
            return get("models/item/sunflower.json");
        }

        @Override
        public @Nullable Resource<Model> tallGrass() {
            return get("models/item/tall_grass.json");
        }

        @Override
        public @Nullable Resource<Model> tropicalFish() {
            return get("models/item/tropical_fish.json");
        }

        @Override
        public @Nullable Resource<Model> whiteStainedGlass() {
            return get("models/item/white_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> whiteStainedGlassPane() {
            return get("models/item/white_stained_glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> whiteTulip() {
            return get("models/item/white_tulip.json");
        }

        @Override
        public @Nullable Resource<Model> witherSpawnEgg() {
            return get("models/item/wither_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> yellowStainedGlass() {
            return get("models/item/yellow_stained_glass.json");
        }

        @Override
        public @Nullable Resource<Model> yellowStainedGlassPane() {
            return get("models/item/yellow_stained_glass_pane.json");
        }

    }

    static class SoundChannelsImpl implements SoundChannels {

        protected final @NotNull NexoMinecraft nexo;

        public SoundChannelsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.SoundChannel> ambient() {
            return this.nexo.createKey("minecraft", "ambient");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> blocks() {
            return this.nexo.createKey("minecraft", "blocks");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> hostile() {
            return this.nexo.createKey("minecraft", "hostile");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> master() {
            return this.nexo.createKey("minecraft", "master");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> music() {
            return this.nexo.createKey("minecraft", "music");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> neutral() {
            return this.nexo.createKey("minecraft", "neutral");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> players() {
            return this.nexo.createKey("minecraft", "players");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> records() {
            return this.nexo.createKey("minecraft", "records");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> weather() {
            return this.nexo.createKey("minecraft", "weather");
        }

    }

    static class BiomeSoundsImpl implements BiomeSounds {

        protected final @NotNull NexoMinecraft nexo;

        public BiomeSoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.BiomeSound> music() {
            return this.nexo.createKey("minecraft", "music");
        }

    }

    static class ColorsMapImpl extends Minecraft100PlatformImpl.ColorsMapImpl implements ColorsMap {

        @Override
        public @Nullable Color adobeColor() {
            return MinecraftColors.resolve("map/color_orange");
        }

        @Override
        public @Nullable Color blackColor() {
            return MinecraftColors.resolve("map/color_black");
        }

        @Override
        public @Nullable Color blueColor() {
            return MinecraftColors.resolve("map/color_blue");
        }

        @Override
        public @Nullable Color brownColor() {
            return MinecraftColors.resolve("map/color_brown");
        }

        @Override
        public @Nullable Color cyanColor() {
            return MinecraftColors.resolve("map/color_cyan");
        }

        @Override
        public @Nullable Color diamondColor() {
            return MinecraftColors.resolve("map/diamond");
        }

        @Override
        public @Nullable Color emeraldColor() {
            return MinecraftColors.resolve("map/emerald");
        }

        @Override
        public @Nullable Color goldColor() {
            return MinecraftColors.resolve("map/gold");
        }

        @Override
        public @Nullable Color grayColor() {
            return MinecraftColors.resolve("map/color_gray");
        }

        @Override
        public @Nullable Color greenColor() {
            return MinecraftColors.resolve("map/color_green");
        }

        @Override
        public @Nullable Color lapisColor() {
            return MinecraftColors.resolve("map/lapis");
        }

        @Override
        public @Nullable Color lightBlueColor() {
            return MinecraftColors.resolve("map/color_light_blue");
        }

        @Override
        public @Nullable Color limeColor() {
            return MinecraftColors.resolve("map/color_light_green");
        }

        @Override
        public @Nullable Color magentaColor() {
            return MinecraftColors.resolve("map/color_magenta");
        }

        @Override
        public @Nullable Color netherrackColor() {
            return MinecraftColors.resolve("map/nether");
        }

        @Override
        public @Nullable Color obsidianColor() {
            return MinecraftColors.resolve("map/podzol");
        }

        @Override
        public @Nullable Color pinkColor() {
            return MinecraftColors.resolve("map/color_pink");
        }

        @Override
        public @Nullable Color purpleColor() {
            return MinecraftColors.resolve("map/color_purple");
        }

        @Override
        public @Nullable Color quartzColor() {
            return MinecraftColors.resolve("map/quartz");
        }

        @Override
        public @Nullable Color redColor() {
            return MinecraftColors.resolve("map/color_red");
        }

        @Override
        public @Nullable Color silverColor() {
            return MinecraftColors.resolve("map/color_light_gray");
        }

        @Override
        public @Nullable Color yellowColor() {
            return MinecraftColors.resolve("map/color_yellow");
        }

    }

}
