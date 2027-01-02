package dev.lucaargolo.nexo.platform.minecraft;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.Nexo;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.feature.command.CommandBase;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.feature.entity.EntityBase;
import dev.lucaargolo.nexo.api.feature.fluid.FluidBase;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.feature.item.ItemCategoryBase;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.feature.particle.ParticleBase;
import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import dev.lucaargolo.nexo.api.feature.world.WorldBase;
import dev.lucaargolo.nexo.api.feature.world.biome.BiomeBase;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.font.Font;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.resource.shader.Shader;
import dev.lucaargolo.nexo.api.util.Color;
import dev.lucaargolo.nexo.api.util.Key;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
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

public final class Minecraft100PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft100Platform {

    private @Nullable Blocks blocks;
    private @Nullable Items items;
    private @Nullable Fluids fluids;
    private @Nullable ItemCategories itemCategories;
    private @Nullable Entities entities;
    private @Nullable Sounds sounds;
    private @Nullable Particles particles;
    private @Nullable Loots loots;
    private @Nullable Biomes biomes;
    private @Nullable Decorations decorations;
    private @Nullable Structures structures;
    private @Nullable Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Data data;
    private @Nullable Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Tags tags;
    private @Nullable Keys keys;
    private @Nullable Colors colors;

    public Minecraft100PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, Map.of());
    }

    @Override
    public @NotNull String version() {
        return "1.0";
    }

    @Override
    public int dataVersion() {
        return 0;
    }

    @Override
    public int assetVersion() {
        return 0;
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
    public @NotNull Fluids fluids() {
        if (this.fluids == null) {
            this.fluids = new FluidsImpl(this.nexo);
        }
        return this.fluids;
    }

    @Override
    public @NotNull ItemCategories itemCategories() {
        if (this.itemCategories == null) {
            this.itemCategories = new ItemCategoriesImpl(this.nexo);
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
    public @NotNull Worlds worlds() {
        if (this.worlds == null) {
            this.worlds = new WorldsImpl(this.nexo);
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
    public @NotNull Attributes attributes() {
        if (this.attributes == null) {
            this.attributes = new AttributesImpl(this.nexo);
        }
        return this.attributes;
    }

    @Override
    public @NotNull Properties properties() {
        if (this.properties == null) {
            this.properties = new PropertiesImpl();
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
    public @NotNull Colors colors() {
        if (this.colors == null) {
            this.colors = new ColorsImpl();
        }
        return this.colors;
    }

    @Override
    protected @NotNull Map<Feature.@NotNull Type<?, ?>, @NotNull Map<@NotNull String, @NotNull String>> buildFeatureMap() {
        Map<Feature.Type<?, ?>, Map<String, String>> result = new HashMap<>();
        result.put(Feature.Type.BLOCK, buildMap(208, Minecraft100PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(433, Minecraft100PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(4, Minecraft100PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ENTITY, buildMap(47, Minecraft100PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(170, Minecraft100PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(43, Minecraft100PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(153, Minecraft100PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(22, Minecraft100PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(9, Minecraft100PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(4, Minecraft100PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(22, Minecraft100PlatformImpl::applyCommandsMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map,
                "air", "bedrock", "black_wool", "blue_wool", "bookshelf", "brick_slab", "brick_stairs", "bricks",
                "brown_mushroom", "brown_mushroom_block", "brown_wool", "cactus", "cake", "carved_pumpkin", "cauldron", "chest",
                "clay", "coal_ore", "cobblestone", "cobblestone_slab", "cobblestone_stairs", "cobweb", "crafting_table", "cyan_wool",
                "dandelion", "dead_bush", "detector_rail", "diamond_block", "diamond_ore", "dirt", "dispenser", "dragon_egg",
                "enchanting_table", "end_stone", "farmland", "fern", "fire", "furnace", "glass", "glass_pane",
                "glowstone", "gold_block", "gold_ore", "grass_block", "gravel", "gray_wool", "green_wool", "ice",
                "iron_bars", "iron_block", "iron_door", "iron_ore", "jack_o_lantern", "jukebox", "ladder", "lapis_block",
                "lapis_ore", "lava", "lever", "light_blue_wool", "light_gray_wool", "lily_pad", "lime_wool", "magenta_wool",
                "melon", "mossy_cobblestone", "moving_piston", "mycelium", "nether_brick_fence", "nether_brick_stairs", "nether_bricks", "nether_portal",
                "nether_wart", "netherrack", "note_block", "oak_door", "oak_fence", "oak_fence_gate", "oak_leaves", "oak_log",
                "oak_planks", "oak_pressure_plate", "oak_sapling", "oak_sign", "oak_stairs", "oak_trapdoor", "obsidian", "orange_wool",
                "petrified_oak_slab", "pink_wool", "piston", "piston_head", "poppy", "powered_rail", "purple_wool", "rail",
                "red_bed", "red_mushroom", "red_mushroom_block", "red_wool"
        );
        putSame(map,
                "redstone_ore", "redstone_torch", "redstone_wire", "sand", "sandstone", "sandstone_slab", "short_grass", "smooth_stone_slab",
                "snow", "snow_block", "soul_sand", "spawner", "sponge", "sticky_piston", "stone", "stone_brick_slab",
                "stone_brick_stairs", "stone_bricks", "stone_button", "stone_pressure_plate", "sugar_cane", "tnt", "torch", "vine",
                "water", "wheat", "white_wool", "yellow_wool"
        );
        map.put("bed", "red_bed");
        map.put("block_diamond", "diamond_block");
        map.put("block_gold", "gold_block");
        map.put("block_iron", "iron_block");
        map.put("block_lapis", "lapis_block");
        map.put("block_of_diamond", "diamond_block");
        map.put("block_of_gold", "gold_block");
        map.put("block_of_iron", "iron_block");
        map.put("brick", "bricks");
        map.put("button", "stone_button");
        map.put("crops", "wheat");
        map.put("deadbush", "dead_bush");
        map.put("door_iron", "iron_door");
        map.put("door_wood", "oak_door");
        map.put("enchantment_table", "enchanting_table");
        map.put("fence", "oak_fence");
        map.put("fence_gate", "oak_fence_gate");
        map.put("fence_iron", "iron_bars");
        map.put("flower", "dandelion");
        map.put("golden_rail", "powered_rail");
        map.put("grass", "grass_block");
        map.put("hellrock", "netherrack");
        map.put("hellsand", "soul_sand");
        map.put("lapis_lazuli_block", "lapis_block");
        map.put("lapis_lazuli_ore", "lapis_ore");
        map.put("leaves", "oak_leaves");
        map.put("lightgem", "glowstone");
        map.put("litpumpkin", "jack_o_lantern");
        map.put("log", "oak_log");
        map.put("mob_spawner", "spawner");
        map.put("monster_spawner", "spawner");
        map.put("moss_stone", "mossy_cobblestone");
        map.put("mushroom", "brown_mushroom");
        map.put("music_block", "note_block");
        map.put("mycel", "mycelium");
        map.put("nether_brick", "nether_bricks");
        map.put("nether_fence", "nether_brick_fence");
        map.put("nether_stalk", "nether_wart");
        map.put("not_gate", "redstone_torch");
        map.put("ore_coal", "coal_ore");
        map.put("ore_diamond", "diamond_ore");
        map.put("ore_gold", "gold_ore");
        map.put("ore_iron", "iron_ore");
        map.put("ore_lapis", "lapis_ore");
        map.put("ore_redstone", "redstone_ore");
        map.put("piston_base", "piston");
        map.put("piston_sticky_base", "sticky_piston");
        map.put("portal", "nether_portal");
        map.put("pressure_plate", "stone_pressure_plate");
        map.put("pumpkin", "carved_pumpkin");
        map.put("redstone_dust", "redstone_wire");
        map.put("reeds", "sugar_cane");
        map.put("rose", "poppy");
        map.put("sand_stone", "sandstone");
        map.put("sapling", "oak_sapling");
        map.put("sign", "oak_sign");
        map.put("snow_layer", "snow");
        map.put("stairs_brick", "brick_stairs");
        map.put("stairs_nether_brick", "nether_brick_stairs");
        map.put("stairs_stone", "cobblestone_stairs");
        map.put("stairs_stone_brick_smooth", "stone_brick_stairs");
        map.put("stairs_wood", "oak_stairs");
        map.put("stone_moss", "mossy_cobblestone");
        map.put("stone_slab", "smooth_stone_slab");
        map.put("stone_stairs", "cobblestone_stairs");
        map.put("stonebrick", "cobblestone");
        map.put("stonebricksmooth", "stone_bricks");
        map.put("tallgrass", "short_grass");
        map.put("thin_glass", "glass_pane");
        map.put("trapdoor", "oak_trapdoor");
        map.put("vines", "vine");
        map.put("waterlily", "lily_pad");
        map.put("web", "cobweb");
        map.put("white_stone", "end_stone");
        map.put("wood", "oak_planks");
        map.put("wooden_door", "oak_door");
        map.put("wooden_planks", "oak_planks");
        map.put("wooden_stairs", "oak_stairs");
        map.put("wool", "white_wool");
        map.put("workbench", "crafting_table");
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map,
                "apple", "arrow", "bedrock", "beef", "black_wool", "blaze_powder", "blaze_rod", "blue_wool",
                "bone", "bone_meal", "book", "bookshelf", "bow", "bowl", "bread", "brewing_stand",
                "brick", "brick_slab", "brick_stairs", "bricks", "brown_mushroom", "brown_mushroom_block", "brown_wool", "bucket",
                "cactus", "cake", "carved_pumpkin", "cauldron", "chainmail_boots", "chainmail_chestplate", "chainmail_helmet", "chainmail_leggings",
                "charcoal", "chest", "chest_minecart", "chicken", "clay", "clay_ball", "clock", "coal",
                "coal_ore", "cobblestone", "cobblestone_slab", "cobblestone_stairs", "cobweb", "cocoa_beans", "cod", "compass",
                "cooked_beef", "cooked_chicken", "cooked_cod", "cooked_porkchop", "cookie", "crafting_table", "cyan_dye", "cyan_wool",
                "dandelion", "dead_bush", "detector_rail", "diamond", "diamond_axe", "diamond_block", "diamond_boots", "diamond_chestplate",
                "diamond_helmet", "diamond_hoe", "diamond_leggings", "diamond_ore", "diamond_pickaxe", "diamond_shovel", "diamond_sword", "dirt",
                "dispenser", "dragon_egg", "egg", "enchanting_table", "end_stone", "ender_eye", "ender_pearl", "farmland",
                "feather", "fermented_spider_eye", "fern", "filled_map", "fishing_rod", "flint", "flint_and_steel", "furnace",
                "furnace_minecart", "ghast_tear", "glass", "glass_bottle", "glass_pane", "glistering_melon_slice", "glowstone", "glowstone_dust",
                "gold_block", "gold_ingot", "gold_nugget", "gold_ore"
        );
        putSame(map,
                "golden_apple", "golden_axe", "golden_boots", "golden_chestplate", "golden_helmet", "golden_hoe", "golden_leggings", "golden_pickaxe",
                "golden_shovel", "golden_sword", "grass_block", "gravel", "gray_dye", "gray_wool", "green_dye", "green_wool",
                "gunpowder", "ice", "ink_sac", "iron_axe", "iron_bars", "iron_block", "iron_boots", "iron_chestplate",
                "iron_door", "iron_helmet", "iron_hoe", "iron_ingot", "iron_leggings", "iron_ore", "iron_pickaxe", "iron_shovel",
                "iron_sword", "jack_o_lantern", "jukebox", "ladder", "lapis_block", "lapis_lazuli", "lapis_ore", "lava_bucket",
                "leather", "leather_boots", "leather_chestplate", "leather_helmet", "leather_leggings", "lever", "light_blue_dye", "light_blue_wool",
                "light_gray_dye", "light_gray_wool", "lily_pad", "lime_dye", "lime_wool", "magenta_dye", "magenta_wool", "magma_cream",
                "melon", "melon_seeds", "melon_slice", "milk_bucket", "minecart", "mossy_cobblestone", "mushroom_stew", "music_disc_11",
                "music_disc_13", "music_disc_blocks", "music_disc_cat", "music_disc_chirp", "music_disc_far", "music_disc_mall", "music_disc_mellohi", "music_disc_stal",
                "music_disc_strad", "music_disc_ward", "mycelium", "nether_brick_fence", "nether_brick_stairs", "nether_bricks", "nether_wart", "netherrack",
                "note_block", "oak_boat", "oak_door", "oak_fence", "oak_fence_gate", "oak_leaves", "oak_log", "oak_planks",
                "oak_pressure_plate", "oak_sapling", "oak_sign", "oak_stairs", "oak_trapdoor", "obsidian", "orange_dye", "orange_wool",
                "painting", "paper", "petrified_oak_slab", "pink_dye"
        );
        putSame(map,
                "pink_wool", "piston", "poppy", "porkchop", "potion", "powered_rail", "pumpkin_seeds", "purple_dye",
                "purple_wool", "rail", "red_bed", "red_dye", "red_mushroom", "red_mushroom_block", "red_wool", "redstone",
                "redstone_ore", "redstone_torch", "repeater", "rotten_flesh", "saddle", "sand", "sandstone", "sandstone_slab",
                "shears", "short_grass", "slime_ball", "smooth_stone_slab", "snow", "snow_block", "snowball", "soul_sand",
                "spawner", "spider_eye", "sponge", "stick", "sticky_piston", "stone", "stone_axe", "stone_brick_slab",
                "stone_brick_stairs", "stone_bricks", "stone_button", "stone_hoe", "stone_pickaxe", "stone_pressure_plate", "stone_shovel", "stone_sword",
                "string", "sugar", "sugar_cane", "tnt", "torch", "vine", "water_bucket", "wheat",
                "wheat_seeds", "white_wool", "wooden_axe", "wooden_hoe", "wooden_pickaxe", "wooden_shovel", "wooden_sword", "yellow_dye",
                "yellow_wool"
        );
        map.put("apple_gold", "golden_apple");
        map.put("bed", "red_bed");
        map.put("beef_cooked", "cooked_beef");
        map.put("beef_raw", "beef");
        map.put("block_diamond", "diamond_block");
        map.put("block_gold", "gold_block");
        map.put("block_iron", "iron_block");
        map.put("block_lapis", "lapis_block");
        map.put("block_of_diamond", "diamond_block");
        map.put("block_of_gold", "gold_block");
        map.put("block_of_iron", "iron_block");
        map.put("boat", "oak_boat");
        map.put("boots_chain", "chainmail_boots");
        map.put("boots_cloth", "leather_boots");
        map.put("boots_diamond", "diamond_boots");
        map.put("boots_gold", "golden_boots");
        map.put("boots_iron", "iron_boots");
        map.put("bucket_lava", "lava_bucket");
        map.put("bucket_water", "water_bucket");
        map.put("button", "stone_button");
        map.put("chain_boots", "chainmail_boots");
        map.put("chain_chestplate", "chainmail_chestplate");
        map.put("chain_helmet", "chainmail_helmet");
        map.put("chain_leggings", "chainmail_leggings");
        map.put("chestplate_chain", "chainmail_chestplate");
        map.put("chestplate_cloth", "leather_chestplate");
        map.put("chestplate_diamond", "diamond_chestplate");
        map.put("chestplate_gold", "golden_chestplate");
        map.put("chestplate_iron", "iron_chestplate");
        map.put("chicken_cooked", "cooked_chicken");
        map.put("chicken_raw", "chicken");
        map.put("cooked_fish", "cooked_cod");
        map.put("deadbush", "dead_bush");
        map.put("diode", "repeater");
        map.put("door_iron", "iron_door");
        map.put("door_wood", "oak_door");
        map.put("dye", "ink_sac");
        map.put("emerald", "diamond");
        map.put("enchantment_table", "enchanting_table");
        map.put("eye_of_ender", "ender_eye");
        map.put("fence", "oak_fence");
        map.put("fence_gate", "oak_fence_gate");
        map.put("fence_iron", "iron_bars");
        map.put("fish_cooked", "cooked_cod");
        map.put("fish_raw", "cod");
        map.put("flower", "dandelion");
        map.put("glistering_melon", "glistering_melon_slice");
        map.put("golden_rail", "powered_rail");
        map.put("grass", "grass_block");
        map.put("hatchet_diamond", "diamond_axe");
        map.put("hatchet_gold", "golden_axe");
        map.put("hatchet_iron", "iron_axe");
        map.put("hatchet_stone", "stone_axe");
        map.put("hatchet_wood", "wooden_axe");
        map.put("hellrock", "netherrack");
        map.put("hellsand", "soul_sand");
        map.put("helmet_chain", "chainmail_helmet");
        map.put("helmet_cloth", "leather_helmet");
        map.put("helmet_diamond", "diamond_helmet");
        map.put("helmet_gold", "golden_helmet");
        map.put("helmet_iron", "iron_helmet");
        map.put("hoe_diamond", "diamond_hoe");
        map.put("hoe_gold", "golden_hoe");
        map.put("hoe_iron", "iron_hoe");
        map.put("hoe_stone", "stone_hoe");
        map.put("hoe_wood", "wooden_hoe");
        map.put("ingot_gold", "gold_ingot");
        map.put("ingot_iron", "iron_ingot");
        map.put("lapis_lazuli_block", "lapis_block");
        map.put("lapis_lazuli_ore", "lapis_ore");
        map.put("leather_cap", "leather_helmet");
        map.put("leather_pants", "leather_leggings");
        map.put("leather_tunic", "leather_chestplate");
        map.put("leaves", "oak_leaves");
        map.put("leggings_chain", "chainmail_leggings");
        map.put("leggings_cloth", "leather_leggings");
        map.put("leggings_diamond", "diamond_leggings");
        map.put("leggings_gold", "golden_leggings");
        map.put("leggings_iron", "iron_leggings");
        map.put("lightgem", "glowstone");
        map.put("litpumpkin", "jack_o_lantern");
        map.put("log", "oak_log");
        map.put("map", "filled_map");
        map.put("milk", "milk_bucket");
        map.put("minecart_chest", "chest_minecart");
        map.put("minecart_furnace", "furnace_minecart");
        map.put("minecart_with_chest", "chest_minecart");
        map.put("minecart_with_furnace", "furnace_minecart");
        map.put("mob_spawner", "spawner");
        map.put("monster_spawner", "spawner");
        map.put("moss_stone", "mossy_cobblestone");
        map.put("mushroom", "brown_mushroom");
        map.put("music_block", "note_block");
        map.put("mycel", "mycelium");
        map.put("nether_brick", "nether_bricks");
        map.put("nether_fence", "nether_brick_fence");
        map.put("nether_stalk_seeds", "nether_wart");
        map.put("not_gate", "redstone_torch");
        map.put("ore_coal", "coal_ore");
        map.put("ore_diamond", "diamond_ore");
        map.put("ore_gold", "gold_ore");
        map.put("ore_iron", "iron_ore");
        map.put("ore_lapis", "lapis_ore");
        map.put("ore_redstone", "redstone_ore");
        map.put("pickaxe_diamond", "diamond_pickaxe");
        map.put("pickaxe_gold", "golden_pickaxe");
        map.put("pickaxe_iron", "iron_pickaxe");
        map.put("pickaxe_stone", "stone_pickaxe");
        map.put("pickaxe_wood", "wooden_pickaxe");
        map.put("piston_base", "piston");
        map.put("piston_sticky_base", "sticky_piston");
        map.put("porkchop_cooked", "cooked_porkchop");
        map.put("porkchop_raw", "porkchop");
        map.put("pressure_plate", "stone_pressure_plate");
        map.put("pumpkin", "carved_pumpkin");
        map.put("raw_beef", "beef");
        map.put("raw_chicken", "chicken");
        map.put("raw_fish", "cod");
        map.put("raw_porkchop", "porkchop");
        map.put("redstone_repeater", "repeater");
        map.put("reeds", "sugar_cane");
        map.put("rose", "poppy");
        map.put("sand_stone", "sandstone");
        map.put("sapling", "oak_sapling");
        map.put("seeds", "wheat_seeds");
        map.put("seeds_melon", "melon_seeds");
        map.put("seeds_pumpkin", "pumpkin_seeds");
        map.put("shovel_diamond", "diamond_shovel");
        map.put("shovel_gold", "golden_shovel");
        map.put("shovel_iron", "iron_shovel");
        map.put("shovel_stone", "stone_shovel");
        map.put("shovel_wood", "wooden_shovel");
        map.put("sign", "oak_sign");
        map.put("slimeball", "slime_ball");
        map.put("snow_layer", "snow");
        map.put("speckled_melon", "glistering_melon_slice");
        map.put("stairs_brick", "brick_stairs");
        map.put("stairs_nether_brick", "nether_brick_stairs");
        map.put("stairs_stone", "cobblestone_stairs");
        map.put("stairs_stone_brick_smooth", "stone_brick_stairs");
        map.put("stairs_wood", "oak_stairs");
        map.put("steak", "cooked_beef");
        map.put("stone_moss", "mossy_cobblestone");
        map.put("stone_slab", "smooth_stone_slab");
        map.put("stone_stairs", "cobblestone_stairs");
        map.put("stonebrick", "cobblestone");
        map.put("stonebricksmooth", "stone_bricks");
        map.put("sugar_canes", "sugar_cane");
        map.put("sulphur", "gunpowder");
        map.put("sword_diamond", "diamond_sword");
        map.put("sword_gold", "golden_sword");
        map.put("sword_iron", "iron_sword");
        map.put("sword_stone", "stone_sword");
        map.put("sword_wood", "wooden_sword");
        map.put("tallgrass", "short_grass");
        map.put("thin_glass", "glass_pane");
        map.put("trapdoor", "oak_trapdoor");
        map.put("vines", "vine");
        map.put("waterlily", "lily_pad");
        map.put("web", "cobweb");
        map.put("white_stone", "end_stone");
        map.put("wood", "oak_planks");
        map.put("wooden_door", "oak_door");
        map.put("wooden_planks", "oak_planks");
        map.put("wooden_stairs", "oak_stairs");
        map.put("wool", "white_wool");
        map.put("workbench", "crafting_table");
        map.put("yellow_dust", "glowstone_dust");
    }

    static void applyFluidsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map, "flowing_lava", "flowing_water", "lava", "water");
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map,
                "arrow", "blaze", "boat", "cave_spider", "chicken", "cow", "creeper", "end_crystal",
                "ender_dragon", "ender_pearl", "enderman", "experience_orb", "eye_of_ender", "falling_block", "fireball", "ghast",
                "giant", "item", "magma_cube", "minecart", "mooshroom", "painting", "pig", "sheep",
                "silverfish", "skeleton", "slime", "small_fireball", "snow_golem", "snowball", "spider", "squid",
                "tnt", "villager", "wolf", "zombie", "zombified_piglin"
        );
        map.put("ender_crystal", "end_crystal");
        map.put("eye_of_ender_signal", "eye_of_ender");
        map.put("falling_sand", "falling_block");
        map.put("lava_slime", "magma_cube");
        map.put("mushroom_cow", "mooshroom");
        map.put("pig_zombie", "zombified_piglin");
        map.put("primed_tnt", "tnt");
        map.put("snow_man", "snow_golem");
        map.put("thrown_enderpearl", "ender_pearl");
        map.put("xporb", "experience_orb");
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map,
                "ambient.cave", "block.chest.close", "block.chest.open", "block.fire.ambient", "block.glass.break", "block.grass.step", "block.gravel.step", "block.lava.extinguish",
                "block.piston.contract", "block.piston.extend", "block.portal.ambient", "block.portal.travel", "block.portal.trigger", "block.stone.step", "block.water.ambient", "block.wood.step",
                "block.wooden_door.close", "block.wooden_door.open", "block.wool.step", "entity.arrow.hit", "entity.arrow.shoot", "entity.blaze.ambient", "entity.blaze.death", "entity.blaze.hurt",
                "entity.chicken.ambient", "entity.chicken.egg", "entity.chicken.hurt", "entity.cow.ambient", "entity.cow.hurt", "entity.creeper.death", "entity.creeper.hurt", "entity.creeper.primed",
                "entity.enderman.ambient", "entity.enderman.death", "entity.enderman.hurt", "entity.enderman.teleport", "entity.experience_orb.pickup", "entity.generic.big_fall", "entity.generic.drink", "entity.generic.eat",
                "entity.generic.explode", "entity.generic.hurt", "entity.generic.small_fall", "entity.generic.splash", "entity.ghast.ambient", "entity.ghast.death", "entity.ghast.hurt", "entity.ghast.shoot",
                "entity.ghast.warn", "entity.item.break", "entity.item.pickup", "entity.lightning_bolt.thunder", "entity.magma_cube.squish", "entity.magma_cube.squish_small", "entity.pig.ambient", "entity.pig.death",
                "entity.player.burp", "entity.sheep.ambient", "entity.silverfish.ambient", "entity.silverfish.death", "entity.silverfish.hurt", "entity.silverfish.step", "entity.skeleton.ambient", "entity.skeleton.hurt",
                "entity.slime.attack", "entity.slime.squish", "entity.spider.ambient", "entity.spider.death", "entity.wolf.ambient", "entity.wolf.death", "entity.wolf.growl", "entity.wolf.hurt",
                "entity.wolf.pant", "entity.wolf.shake", "entity.wolf.whine", "entity.zombie.ambient", "entity.zombie.death", "entity.zombie.hurt", "entity.zombified_piglin.ambient", "entity.zombified_piglin.angry",
                "entity.zombified_piglin.death", "entity.zombified_piglin.hurt", "item.flintandsteel.use", "ui.button.click", "weather.rain"
        );
        map.put("ambient.cave.cave", "ambient.cave");
        map.put("ambient.weather.rain", "weather.rain");
        map.put("ambient.weather.thunder", "entity.lightning_bolt.thunder");
        map.put("damage.fallbig", "entity.generic.big_fall");
        map.put("damage.fallsmall", "entity.generic.small_fall");
        map.put("damage.hurtflesh", "entity.generic.hurt");
        map.put("fire.fire", "block.fire.ambient");
        map.put("fire.ignite", "item.flintandsteel.use");
        map.put("liquid.water", "block.water.ambient");
        map.put("mob.blaze.breathe", "entity.blaze.ambient");
        map.put("mob.blaze.death", "entity.blaze.death");
        map.put("mob.blaze.hit", "entity.blaze.hurt");
        map.put("mob.chicken", "entity.chicken.ambient");
        map.put("mob.chickenhurt", "entity.chicken.hurt");
        map.put("mob.chickenplop", "entity.chicken.egg");
        map.put("mob.cow", "entity.cow.ambient");
        map.put("mob.cowhurt", "entity.cow.hurt");
        map.put("mob.creeper", "entity.creeper.hurt");
        map.put("mob.creeperdeath", "entity.creeper.death");
        map.put("mob.endermen.death", "entity.enderman.death");
        map.put("mob.endermen.hit", "entity.enderman.hurt");
        map.put("mob.endermen.idle", "entity.enderman.ambient");
        map.put("mob.endermen.portal", "entity.enderman.teleport");
        map.put("mob.ghast.charge", "entity.ghast.warn");
        map.put("mob.ghast.death", "entity.ghast.death");
        map.put("mob.ghast.fireball", "entity.ghast.shoot");
        map.put("mob.ghast.moan", "entity.ghast.ambient");
        map.put("mob.ghast.scream", "entity.ghast.hurt");
        map.put("mob.magmacube.big", "entity.magma_cube.squish");
        map.put("mob.magmacube.small", "entity.magma_cube.squish_small");
        map.put("mob.pig", "entity.pig.ambient");
        map.put("mob.pigdeath", "entity.pig.death");
        map.put("mob.sheep", "entity.sheep.ambient");
        map.put("mob.silverfish.hit", "entity.silverfish.hurt");
        map.put("mob.silverfish.kill", "entity.silverfish.death");
        map.put("mob.silverfish.say", "entity.silverfish.ambient");
        map.put("mob.silverfish.step", "entity.silverfish.step");
        map.put("mob.skeleton", "entity.skeleton.ambient");
        map.put("mob.skeletonhurt", "entity.skeleton.hurt");
        map.put("mob.slime", "entity.slime.squish");
        map.put("mob.slimeattack", "entity.slime.attack");
        map.put("mob.spider", "entity.spider.ambient");
        map.put("mob.spiderdeath", "entity.spider.death");
        map.put("mob.wolf.bark", "entity.wolf.ambient");
        map.put("mob.wolf.death", "entity.wolf.death");
        map.put("mob.wolf.growl", "entity.wolf.growl");
        map.put("mob.wolf.hurt", "entity.wolf.hurt");
        map.put("mob.wolf.panting", "entity.wolf.pant");
        map.put("mob.wolf.shake", "entity.wolf.shake");
        map.put("mob.wolf.whine", "entity.wolf.whine");
        map.put("mob.zombie", "entity.zombie.ambient");
        map.put("mob.zombiedeath", "entity.zombie.death");
        map.put("mob.zombiehurt", "entity.zombie.hurt");
        map.put("mob.zombiepig.zpig", "entity.zombified_piglin.ambient");
        map.put("mob.zombiepig.zpigangry", "entity.zombified_piglin.angry");
        map.put("mob.zombiepig.zpigdeath", "entity.zombified_piglin.death");
        map.put("mob.zombiepig.zpighurt", "entity.zombified_piglin.hurt");
        map.put("portal.portal", "block.portal.ambient");
        map.put("portal.travel", "block.portal.travel");
        map.put("portal.trigger", "block.portal.trigger");
        map.put("random.bow", "entity.arrow.shoot");
        map.put("random.bowhit", "entity.arrow.hit");
        map.put("random.break", "entity.item.break");
        map.put("random.burp", "entity.player.burp");
        map.put("random.chestclosed", "block.chest.close");
        map.put("random.chestopen", "block.chest.open");
        map.put("random.click", "ui.button.click");
        map.put("random.door_close", "block.wooden_door.close");
        map.put("random.door_open", "block.wooden_door.open");
        map.put("random.drink", "entity.generic.drink");
        map.put("random.eat", "entity.generic.eat");
        map.put("random.explode", "entity.generic.explode");
        map.put("random.fizz", "block.lava.extinguish");
        map.put("random.fuse", "entity.creeper.primed");
        map.put("random.glass", "block.glass.break");
        map.put("random.orb", "entity.experience_orb.pickup");
        map.put("random.pop", "entity.item.pickup");
        map.put("random.splash", "entity.generic.splash");
        map.put("step.cloth", "block.wool.step");
        map.put("step.grass", "block.grass.step");
        map.put("step.gravel", "block.gravel.step");
        map.put("step.stone", "block.stone.step");
        map.put("step.wood", "block.wood.step");
        map.put("tile.piston.in", "block.piston.contract");
        map.put("tile.piston.out", "block.piston.extend");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map,
                "bubble", "cloud", "crit", "dripping_lava", "dripping_water", "dust", "effect", "enchant",
                "enchanted_hit", "entity_effect", "explosion", "explosion_emitter", "flame", "heart", "instant_effect", "item_slime",
                "item_snowball", "large_smoke", "lava", "mycelium", "note", "poof", "portal", "smoke",
                "splash", "underwater"
        );
        map.put("depthsuspend", "mycelium");
        map.put("dripLava", "dripping_lava");
        map.put("dripWater", "dripping_water");
        map.put("enchantmenttable", "enchant");
        map.put("explode", "poof");
        map.put("hugeexplosion", "explosion_emitter");
        map.put("instantSpell", "instant_effect");
        map.put("largeexplode", "explosion");
        map.put("largesmoke", "large_smoke");
        map.put("magicCrit", "enchanted_hit");
        map.put("mobSpell", "entity_effect");
        map.put("reddust", "dust");
        map.put("slime", "item_slime");
        map.put("snowballpoof", "item_snowball");
        map.put("spell", "effect");
        map.put("suspended", "underwater");
        map.put("townaura", "mycelium");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map,
                "blocks/black_wool", "blocks/blue_wool", "blocks/bookshelf", "blocks/brick_slab", "blocks/brick_stairs", "blocks/bricks", "blocks/brown_mushroom", "blocks/brown_mushroom_block",
                "blocks/brown_wool", "blocks/cactus", "blocks/cake", "blocks/carved_pumpkin", "blocks/cauldron", "blocks/chest", "blocks/clay", "blocks/coal_ore",
                "blocks/cobblestone", "blocks/cobblestone_slab", "blocks/cobblestone_stairs", "blocks/cobweb", "blocks/crafting_table", "blocks/cyan_wool", "blocks/dandelion", "blocks/dead_bush",
                "blocks/detector_rail", "blocks/diamond_block", "blocks/diamond_ore", "blocks/dirt", "blocks/dispenser", "blocks/dragon_egg", "blocks/enchanting_table", "blocks/end_stone",
                "blocks/farmland", "blocks/fern", "blocks/fire", "blocks/furnace", "blocks/glass", "blocks/glass_pane", "blocks/glowstone", "blocks/gold_block",
                "blocks/gold_ore", "blocks/grass_block", "blocks/gravel", "blocks/gray_wool", "blocks/green_wool", "blocks/ice", "blocks/iron_bars", "blocks/iron_block",
                "blocks/iron_door", "blocks/iron_ore", "blocks/jack_o_lantern", "blocks/jukebox", "blocks/ladder", "blocks/lapis_block", "blocks/lapis_ore", "blocks/lever",
                "blocks/light_blue_wool", "blocks/light_gray_wool", "blocks/lily_pad", "blocks/lime_wool", "blocks/magenta_wool", "blocks/melon", "blocks/mossy_cobblestone", "blocks/mycelium",
                "blocks/nether_brick_fence", "blocks/nether_brick_stairs", "blocks/nether_bricks", "blocks/nether_portal", "blocks/nether_wart", "blocks/netherrack", "blocks/note_block", "blocks/oak_door",
                "blocks/oak_fence", "blocks/oak_fence_gate", "blocks/oak_leaves", "blocks/oak_log", "blocks/oak_planks", "blocks/oak_pressure_plate", "blocks/oak_sapling", "blocks/oak_sign",
                "blocks/oak_stairs", "blocks/oak_trapdoor", "blocks/obsidian", "blocks/orange_wool", "blocks/petrified_oak_slab", "blocks/pink_wool", "blocks/piston", "blocks/poppy",
                "blocks/powered_rail", "blocks/purple_wool", "blocks/rail", "blocks/red_bed", "blocks/red_mushroom", "blocks/red_mushroom_block", "blocks/red_wool", "blocks/redstone_ore",
                "blocks/redstone_torch", "blocks/redstone_wire", "blocks/sand", "blocks/sandstone"
        );
        putSame(map,
                "blocks/sandstone_slab", "blocks/short_grass", "blocks/smooth_stone_slab", "blocks/snow", "blocks/snow_block", "blocks/soul_sand", "blocks/spawner", "blocks/sponge",
                "blocks/sticky_piston", "blocks/stone", "blocks/stone_brick_slab", "blocks/stone_brick_stairs", "blocks/stone_bricks", "blocks/stone_button", "blocks/stone_pressure_plate", "blocks/sugar_cane",
                "blocks/tnt", "blocks/torch", "blocks/vine", "blocks/wheat", "blocks/white_wool", "blocks/yellow_wool", "chests/abandoned_mineshaft", "chests/simple_dungeon",
                "chests/stronghold_corridor", "chests/stronghold_crossing", "chests/stronghold_library", "entities/blaze", "entities/cave_spider", "entities/chicken", "entities/cow", "entities/creeper",
                "entities/ender_dragon", "entities/enderman", "entities/ghast", "entities/giant", "entities/magma_cube", "entities/mooshroom", "entities/pig", "entities/sheep",
                "entities/silverfish", "entities/skeleton", "entities/slime", "entities/snow_golem", "entities/spider", "entities/squid", "entities/villager", "entities/wolf",
                "entities/zombie", "entities/zombified_piglin"
        );
        map.put("entities/mushroom_cow", "entities/mooshroom");
        map.put("entities/snowman", "entities/snow_golem");
        map.put("entities/zombie_pigman", "entities/zombified_piglin");
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map,
                "desert", "forest", "frozen_ocean", "frozen_river", "mushroom_fields", "nether_wastes", "ocean", "plains",
                "river", "snowy_plains", "swamp", "taiga", "the_end", "windswept_hills"
        );
        map.put("extreme_hills", "windswept_hills");
        map.put("hell", "nether_wastes");
        map.put("ice_mountains", "snowy_plains");
        map.put("ice_plains", "snowy_plains");
        map.put("mushroom_island", "mushroom_fields");
        map.put("mushroom_island_shore", "mushroom_fields");
        map.put("sky", "the_end");
        map.put("swampland", "swamp");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map,
                "end_platform", "ore_coal_lower", "ore_diamond", "ore_gold", "ore_iron_middle", "ore_lapis", "ore_redstone_lower", "patch_melon_sparse",
                "trees_birch_and_oak"
        );
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map, "fortress", "mineshaft", "stronghold", "village_plains");
    }

    static void applyWorldsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map, "overworld", "the_end", "the_nether");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        putSame(map,
                "ban", "ban-ip", "banlist", "deop", "gamemode", "give", "help", "kick",
                "list", "op", "pardon", "pardon-ip", "save-all", "save-off", "save-on", "say",
                "stop", "tell", "time", "tp", "whitelist", "xp"
        );
    }

    static class SoundsImpl implements Sounds {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable SoundsAmbient ambient;
        private @Nullable SoundsBlock block;
        private @Nullable SoundsEntity entity;
        private @Nullable SoundsItem item;
        private @Nullable SoundsUi ui;
        private @Nullable SoundsWeather weather;

        public SoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull SoundsAmbient ambient() {
            if (this.ambient == null) {
                this.ambient = new SoundsAmbientImpl(this.nexo);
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
        public @NotNull SoundsItem item() {
            if (this.item == null) {
                this.item = new SoundsItemImpl(this.nexo);
            }
            return this.item;
        }

        @Override
        public @NotNull SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new SoundsUiImpl(this.nexo);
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

    }

    static class LootsImpl implements Loots {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable LootsBlock block;
        private @Nullable LootsChest chest;
        private @Nullable LootsEntity entity;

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
        public @NotNull LootsChest chest() {
            if (this.chest == null) {
                this.chest = new LootsChestImpl(this.nexo);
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

    }

    static class PropertiesImpl implements Properties {

    }

    static class ImagesImpl implements Images {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable ImagesAchievement achievement;
        private @Nullable ImagesArmor armor;
        private @Nullable ImagesArt art;
        private @Nullable ImagesEnvironment environment;
        private @Nullable ImagesFont font;
        private @Nullable ImagesGui gui;
        private @Nullable ImagesItem item;
        private @Nullable ImagesMisc misc;
        private @Nullable ImagesMob mob;
        private @Nullable ImagesTerrain terrain;
        private @Nullable ImagesTitle title;

        public ImagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull ImagesAchievement achievement() {
            if (this.achievement == null) {
                this.achievement = new ImagesAchievementImpl(this.nexo);
            }
            return this.achievement;
        }

        @Override
        public @NotNull ImagesArmor armor() {
            if (this.armor == null) {
                this.armor = new ImagesArmorImpl(this.nexo);
            }
            return this.armor;
        }

        @Override
        public @NotNull ImagesArt art() {
            if (this.art == null) {
                this.art = new ImagesArtImpl(this.nexo);
            }
            return this.art;
        }

        @Override
        public @NotNull ImagesEnvironment environment() {
            if (this.environment == null) {
                this.environment = new ImagesEnvironmentImpl(this.nexo);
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
        public @NotNull ImagesMisc misc() {
            if (this.misc == null) {
                this.misc = new ImagesMiscImpl(this.nexo);
            }
            return this.misc;
        }

        @Override
        public @NotNull ImagesMob mob() {
            if (this.mob == null) {
                this.mob = new ImagesMobImpl(this.nexo);
            }
            return this.mob;
        }

        @Override
        public @NotNull ImagesTerrain terrain() {
            if (this.terrain == null) {
                this.terrain = new ImagesTerrainImpl(this.nexo);
            }
            return this.terrain;
        }

        @Override
        public @NotNull ImagesTitle title() {
            if (this.title == null) {
                this.title = new ImagesTitleImpl(this.nexo);
            }
            return this.title;
        }

        @Override
        public @Nullable Resource<Image> pack() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particles() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> terrain2() {
            return null;
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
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

    static class KeysImpl implements Keys {

        protected final @NotNull NexoMinecraft nexo;
        private @Nullable BlockShapes blockShape;
        private @Nullable BlockSounds blockSound;
        private @Nullable BlockColors blockColor;
        private @Nullable BlockMobilities blockMobility;
        private @Nullable ItemRarities itemRarity;
        private @Nullable FluidSounds fluidSound;
        private @Nullable SoundChannels soundChannel;
        private @Nullable BiomeColors biomeColor;
        private @Nullable BiomeSounds biomeSound;
        private @Nullable BiomePrecipitations biomePrecipitation;
        private @Nullable SpawnCategories spawnCategory;
        private @Nullable RenderLayers renderLayer;
        private @Nullable ModelTransforms modelTransform;
        private @Nullable ModelLights modelLight;
        private @Nullable LightLayers lightLayer;
        private @Nullable Signals signal;

        public KeysImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull BlockShapes blockShape() {
            if (this.blockShape == null) {
                this.blockShape = new BlockShapesImpl(this.nexo);
            }
            return this.blockShape;
        }

        @Override
        public @NotNull BlockSounds blockSound() {
            if (this.blockSound == null) {
                this.blockSound = new BlockSoundsImpl(this.nexo);
            }
            return this.blockSound;
        }

        @Override
        public @NotNull BlockColors blockColor() {
            if (this.blockColor == null) {
                this.blockColor = new BlockColorsImpl(this.nexo);
            }
            return this.blockColor;
        }

        @Override
        public @NotNull BlockMobilities blockMobility() {
            if (this.blockMobility == null) {
                this.blockMobility = new BlockMobilitiesImpl(this.nexo);
            }
            return this.blockMobility;
        }

        @Override
        public @NotNull ItemRarities itemRarity() {
            if (this.itemRarity == null) {
                this.itemRarity = new ItemRaritiesImpl(this.nexo);
            }
            return this.itemRarity;
        }

        @Override
        public @NotNull FluidSounds fluidSound() {
            if (this.fluidSound == null) {
                this.fluidSound = new FluidSoundsImpl(this.nexo);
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
        public @NotNull BiomeColors biomeColor() {
            if (this.biomeColor == null) {
                this.biomeColor = new BiomeColorsImpl(this.nexo);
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
        public @NotNull BiomePrecipitations biomePrecipitation() {
            if (this.biomePrecipitation == null) {
                this.biomePrecipitation = new BiomePrecipitationsImpl(this.nexo);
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
        public @NotNull RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new RenderLayersImpl(this.nexo);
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
        public @NotNull ModelLights modelLight() {
            if (this.modelLight == null) {
                this.modelLight = new ModelLightsImpl(this.nexo);
            }
            return this.modelLight;
        }

        @Override
        public @NotNull LightLayers lightLayer() {
            if (this.lightLayer == null) {
                this.lightLayer = new LightLayersImpl(this.nexo);
            }
            return this.lightLayer;
        }

        @Override
        public @NotNull Signals signal() {
            if (this.signal == null) {
                this.signal = new SignalsImpl(this.nexo);
            }
            return this.signal;
        }

    }

    static class ColorsImpl implements Colors {

        private @Nullable ColorsDye dye;
        private @Nullable ColorsMap map;
        private @Nullable ColorsText text;

        @Override
        public @NotNull ColorsDye dye() {
            if (this.dye == null) {
                this.dye = new ColorsDyeImpl();
            }
            return this.dye;
        }

        @Override
        public @NotNull ColorsMap map() {
            if (this.map == null) {
                this.map = new ColorsMapImpl();
            }
            return this.map;
        }

        @Override
        public @NotNull ColorsText text() {
            if (this.text == null) {
                this.text = new ColorsTextImpl();
            }
            return this.text;
        }

    }

    static class BlocksImpl implements Blocks {

        protected final @NotNull NexoMinecraft nexo;

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> air() {
            return get("air");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bedrock() {
            return get("bedrock");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blackWool() {
            return get("black_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blueWool() {
            return get("blue_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bookshelf() {
            return get("bookshelf");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brickSlab() {
            return get("brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brickStairs() {
            return get("brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bricks() {
            return get("bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownMushroom() {
            return get("brown_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownMushroomBlock() {
            return get("brown_mushroom_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brownWool() {
            return get("brown_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cactus() {
            return get("cactus");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cake() {
            return get("cake");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> carvedPumpkin() {
            return get("carved_pumpkin");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cauldron() {
            return get("cauldron");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> chest() {
            return get("chest");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> clay() {
            return get("clay");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> coalOre() {
            return get("coal_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cobblestone() {
            return get("cobblestone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cobblestoneSlab() {
            return get("cobblestone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cobblestoneStairs() {
            return get("cobblestone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cobweb() {
            return get("cobweb");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> craftingTable() {
            return get("crafting_table");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cyanWool() {
            return get("cyan_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dandelion() {
            return get("dandelion");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> deadBush() {
            return get("dead_bush");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> detectorRail() {
            return get("detector_rail");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> diamondBlock() {
            return get("diamond_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> diamondOre() {
            return get("diamond_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dirt() {
            return get("dirt");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dispenser() {
            return get("dispenser");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dragonEgg() {
            return get("dragon_egg");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> enchantingTable() {
            return get("enchanting_table");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endStone() {
            return get("end_stone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> farmland() {
            return get("farmland");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> fern() {
            return get("fern");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> fire() {
            return get("fire");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> furnace() {
            return get("furnace");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> glass() {
            return get("glass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> glassPane() {
            return get("glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> glowstone() {
            return get("glowstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> goldBlock() {
            return get("gold_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> goldOre() {
            return get("gold_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grassBlock() {
            return get("grass_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> gravel() {
            return get("gravel");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grayWool() {
            return get("gray_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> greenWool() {
            return get("green_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> ice() {
            return get("ice");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> ironBars() {
            return get("iron_bars");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> ironBlock() {
            return get("iron_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> ironDoor() {
            return get("iron_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> ironOre() {
            return get("iron_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jackOLantern() {
            return get("jack_o_lantern");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jukebox() {
            return get("jukebox");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> ladder() {
            return get("ladder");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lapisBlock() {
            return get("lapis_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lapisOre() {
            return get("lapis_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lava() {
            return get("lava");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lever() {
            return get("lever");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightBlueWool() {
            return get("light_blue_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lightGrayWool() {
            return get("light_gray_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lilyPad() {
            return get("lily_pad");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> limeWool() {
            return get("lime_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> magentaWool() {
            return get("magenta_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> melon() {
            return get("melon");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossyCobblestone() {
            return get("mossy_cobblestone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> movingPiston() {
            return get("moving_piston");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mycelium() {
            return get("mycelium");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netherBrickFence() {
            return get("nether_brick_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netherBrickStairs() {
            return get("nether_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netherBricks() {
            return get("nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netherPortal() {
            return get("nether_portal");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netherWart() {
            return get("nether_wart");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netherrack() {
            return get("netherrack");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> noteBlock() {
            return get("note_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakDoor() {
            return get("oak_door");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakFence() {
            return get("oak_fence");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakFenceGate() {
            return get("oak_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakLeaves() {
            return get("oak_leaves");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakLog() {
            return get("oak_log");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakPlanks() {
            return get("oak_planks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakPressurePlate() {
            return get("oak_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakSapling() {
            return get("oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakSign() {
            return get("oak_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakStairs() {
            return get("oak_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> oakTrapdoor() {
            return get("oak_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> obsidian() {
            return get("obsidian");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> orangeWool() {
            return get("orange_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> petrifiedOakSlab() {
            return get("petrified_oak_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pinkWool() {
            return get("pink_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> piston() {
            return get("piston");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pistonHead() {
            return get("piston_head");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poppy() {
            return get("poppy");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> poweredRail() {
            return get("powered_rail");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> purpleWool() {
            return get("purple_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> rail() {
            return get("rail");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redBed() {
            return get("red_bed");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redMushroom() {
            return get("red_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redMushroomBlock() {
            return get("red_mushroom_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redWool() {
            return get("red_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redstoneOre() {
            return get("redstone_ore");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redstoneTorch() {
            return get("redstone_torch");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redstoneWire() {
            return get("redstone_wire");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sand() {
            return get("sand");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sandstone() {
            return get("sandstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sandstoneSlab() {
            return get("sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> shortGrass() {
            return get("short_grass");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothStoneSlab() {
            return get("smooth_stone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> snow() {
            return get("snow");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> snowBlock() {
            return get("snow_block");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> soulSand() {
            return get("soul_sand");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spawner() {
            return get("spawner");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sponge() {
            return get("sponge");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stickyPiston() {
            return get("sticky_piston");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stone() {
            return get("stone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stoneBrickSlab() {
            return get("stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stoneBrickStairs() {
            return get("stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stoneBricks() {
            return get("stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stoneButton() {
            return get("stone_button");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stonePressurePlate() {
            return get("stone_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sugarCane() {
            return get("sugar_cane");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> tnt() {
            return get("tnt");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> torch() {
            return get("torch");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> vine() {
            return get("vine");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> water() {
            return get("water");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> wheat() {
            return get("wheat");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> whiteWool() {
            return get("white_wool");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> yellowWool() {
            return get("yellow_wool");
        }

        protected @NotNull Feature.Identity<BlockBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.BLOCK, Location.of("minecraft", id));
        }

    }

    static class ItemsImpl implements Items {

        protected final @NotNull NexoMinecraft nexo;

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> apple() {
            return get("apple");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> arrow() {
            return get("arrow");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bedrock() {
            return get("bedrock");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> beef() {
            return get("beef");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackWool() {
            return get("black_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blazePowder() {
            return get("blaze_powder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blazeRod() {
            return get("blaze_rod");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueWool() {
            return get("blue_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bone() {
            return get("bone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> boneMeal() {
            return get("bone_meal");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> book() {
            return get("book");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bookshelf() {
            return get("bookshelf");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bow() {
            return get("bow");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bowl() {
            return get("bowl");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bread() {
            return get("bread");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brewingStand() {
            return get("brewing_stand");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brick() {
            return get("brick");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brickSlab() {
            return get("brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brickStairs() {
            return get("brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bricks() {
            return get("bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownMushroom() {
            return get("brown_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownMushroomBlock() {
            return get("brown_mushroom_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownWool() {
            return get("brown_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bucket() {
            return get("bucket");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cactus() {
            return get("cactus");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cake() {
            return get("cake");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> carvedPumpkin() {
            return get("carved_pumpkin");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cauldron() {
            return get("cauldron");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chainmailBoots() {
            return get("chainmail_boots");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chainmailChestplate() {
            return get("chainmail_chestplate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chainmailHelmet() {
            return get("chainmail_helmet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chainmailLeggings() {
            return get("chainmail_leggings");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> charcoal() {
            return get("charcoal");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chest() {
            return get("chest");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chestMinecart() {
            return get("chest_minecart");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> chicken() {
            return get("chicken");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> clay() {
            return get("clay");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> clayBall() {
            return get("clay_ball");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> clock() {
            return get("clock");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> coal() {
            return get("coal");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> coalOre() {
            return get("coal_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cobblestone() {
            return get("cobblestone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cobblestoneSlab() {
            return get("cobblestone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cobblestoneStairs() {
            return get("cobblestone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cobweb() {
            return get("cobweb");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cocoaBeans() {
            return get("cocoa_beans");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cod() {
            return get("cod");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> compass() {
            return get("compass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cookedBeef() {
            return get("cooked_beef");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cookedChicken() {
            return get("cooked_chicken");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cookedCod() {
            return get("cooked_cod");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cookedPorkchop() {
            return get("cooked_porkchop");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cookie() {
            return get("cookie");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> craftingTable() {
            return get("crafting_table");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanDye() {
            return get("cyan_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cyanWool() {
            return get("cyan_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dandelion() {
            return get("dandelion");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> deadBush() {
            return get("dead_bush");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> detectorRail() {
            return get("detector_rail");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamond() {
            return get("diamond");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondAxe() {
            return get("diamond_axe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondBlock() {
            return get("diamond_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondBoots() {
            return get("diamond_boots");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondChestplate() {
            return get("diamond_chestplate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondHelmet() {
            return get("diamond_helmet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondHoe() {
            return get("diamond_hoe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondLeggings() {
            return get("diamond_leggings");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondOre() {
            return get("diamond_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondPickaxe() {
            return get("diamond_pickaxe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondShovel() {
            return get("diamond_shovel");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> diamondSword() {
            return get("diamond_sword");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dirt() {
            return get("dirt");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dispenser() {
            return get("dispenser");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dragonEgg() {
            return get("dragon_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> egg() {
            return get("egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> enchantingTable() {
            return get("enchanting_table");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endStone() {
            return get("end_stone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> enderEye() {
            return get("ender_eye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> enderPearl() {
            return get("ender_pearl");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> farmland() {
            return get("farmland");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> feather() {
            return get("feather");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fermentedSpiderEye() {
            return get("fermented_spider_eye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fern() {
            return get("fern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> filledMap() {
            return get("filled_map");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fishingRod() {
            return get("fishing_rod");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> flint() {
            return get("flint");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> flintAndSteel() {
            return get("flint_and_steel");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> furnace() {
            return get("furnace");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> furnaceMinecart() {
            return get("furnace_minecart");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ghastTear() {
            return get("ghast_tear");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> glass() {
            return get("glass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> glassBottle() {
            return get("glass_bottle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> glassPane() {
            return get("glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> glisteringMelonSlice() {
            return get("glistering_melon_slice");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> glowstone() {
            return get("glowstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> glowstoneDust() {
            return get("glowstone_dust");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldBlock() {
            return get("gold_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldIngot() {
            return get("gold_ingot");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldNugget() {
            return get("gold_nugget");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldOre() {
            return get("gold_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenApple() {
            return get("golden_apple");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenAxe() {
            return get("golden_axe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenBoots() {
            return get("golden_boots");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenChestplate() {
            return get("golden_chestplate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenHelmet() {
            return get("golden_helmet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenHoe() {
            return get("golden_hoe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenLeggings() {
            return get("golden_leggings");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenPickaxe() {
            return get("golden_pickaxe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenShovel() {
            return get("golden_shovel");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> goldenSword() {
            return get("golden_sword");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grassBlock() {
            return get("grass_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> gravel() {
            return get("gravel");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayDye() {
            return get("gray_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grayWool() {
            return get("gray_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenDye() {
            return get("green_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> greenWool() {
            return get("green_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> gunpowder() {
            return get("gunpowder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ice() {
            return get("ice");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> inkSac() {
            return get("ink_sac");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironAxe() {
            return get("iron_axe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironBars() {
            return get("iron_bars");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironBlock() {
            return get("iron_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironBoots() {
            return get("iron_boots");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironChestplate() {
            return get("iron_chestplate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironDoor() {
            return get("iron_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironHelmet() {
            return get("iron_helmet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironHoe() {
            return get("iron_hoe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironIngot() {
            return get("iron_ingot");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironLeggings() {
            return get("iron_leggings");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironOre() {
            return get("iron_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironPickaxe() {
            return get("iron_pickaxe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironShovel() {
            return get("iron_shovel");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ironSword() {
            return get("iron_sword");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jackOLantern() {
            return get("jack_o_lantern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jukebox() {
            return get("jukebox");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ladder() {
            return get("ladder");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lapisBlock() {
            return get("lapis_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lapisLazuli() {
            return get("lapis_lazuli");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lapisOre() {
            return get("lapis_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lavaBucket() {
            return get("lava_bucket");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> leather() {
            return get("leather");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> leatherBoots() {
            return get("leather_boots");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> leatherChestplate() {
            return get("leather_chestplate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> leatherHelmet() {
            return get("leather_helmet");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> leatherLeggings() {
            return get("leather_leggings");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lever() {
            return get("lever");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueDye() {
            return get("light_blue_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightBlueWool() {
            return get("light_blue_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayDye() {
            return get("light_gray_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lightGrayWool() {
            return get("light_gray_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lilyPad() {
            return get("lily_pad");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeDye() {
            return get("lime_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> limeWool() {
            return get("lime_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaDye() {
            return get("magenta_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magentaWool() {
            return get("magenta_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> magmaCream() {
            return get("magma_cream");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> melon() {
            return get("melon");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> melonSeeds() {
            return get("melon_seeds");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> melonSlice() {
            return get("melon_slice");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> milkBucket() {
            return get("milk_bucket");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> minecart() {
            return get("minecart");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossyCobblestone() {
            return get("mossy_cobblestone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mushroomStew() {
            return get("mushroom_stew");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDisc11() {
            return get("music_disc_11");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDisc13() {
            return get("music_disc_13");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscBlocks() {
            return get("music_disc_blocks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscCat() {
            return get("music_disc_cat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscChirp() {
            return get("music_disc_chirp");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscFar() {
            return get("music_disc_far");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscMall() {
            return get("music_disc_mall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscMellohi() {
            return get("music_disc_mellohi");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscStal() {
            return get("music_disc_stal");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscStrad() {
            return get("music_disc_strad");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> musicDiscWard() {
            return get("music_disc_ward");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mycelium() {
            return get("mycelium");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherBrickFence() {
            return get("nether_brick_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherBrickStairs() {
            return get("nether_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherBricks() {
            return get("nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherWart() {
            return get("nether_wart");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherrack() {
            return get("netherrack");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> noteBlock() {
            return get("note_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakBoat() {
            return get("oak_boat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakDoor() {
            return get("oak_door");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakFence() {
            return get("oak_fence");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakFenceGate() {
            return get("oak_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakLeaves() {
            return get("oak_leaves");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakLog() {
            return get("oak_log");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakPlanks() {
            return get("oak_planks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakPressurePlate() {
            return get("oak_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakSapling() {
            return get("oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakSign() {
            return get("oak_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakStairs() {
            return get("oak_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> oakTrapdoor() {
            return get("oak_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> obsidian() {
            return get("obsidian");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeDye() {
            return get("orange_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> orangeWool() {
            return get("orange_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> painting() {
            return get("painting");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> paper() {
            return get("paper");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> petrifiedOakSlab() {
            return get("petrified_oak_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkDye() {
            return get("pink_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pinkWool() {
            return get("pink_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> piston() {
            return get("piston");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poppy() {
            return get("poppy");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> porkchop() {
            return get("porkchop");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> potion() {
            return get("potion");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> poweredRail() {
            return get("powered_rail");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pumpkinSeeds() {
            return get("pumpkin_seeds");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleDye() {
            return get("purple_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> purpleWool() {
            return get("purple_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rail() {
            return get("rail");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redBed() {
            return get("red_bed");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redDye() {
            return get("red_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redMushroom() {
            return get("red_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redMushroomBlock() {
            return get("red_mushroom_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redWool() {
            return get("red_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redstone() {
            return get("redstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redstoneOre() {
            return get("redstone_ore");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redstoneTorch() {
            return get("redstone_torch");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> repeater() {
            return get("repeater");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> rottenFlesh() {
            return get("rotten_flesh");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> saddle() {
            return get("saddle");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sand() {
            return get("sand");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sandstone() {
            return get("sandstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sandstoneSlab() {
            return get("sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shears() {
            return get("shears");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> shortGrass() {
            return get("short_grass");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> slimeBall() {
            return get("slime_ball");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothStoneSlab() {
            return get("smooth_stone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snow() {
            return get("snow");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowBlock() {
            return get("snow_block");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> snowball() {
            return get("snowball");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> soulSand() {
            return get("soul_sand");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spawner() {
            return get("spawner");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spiderEye() {
            return get("spider_eye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sponge() {
            return get("sponge");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stick() {
            return get("stick");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stickyPiston() {
            return get("sticky_piston");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stone() {
            return get("stone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneAxe() {
            return get("stone_axe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneBrickSlab() {
            return get("stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneBrickStairs() {
            return get("stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneBricks() {
            return get("stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneButton() {
            return get("stone_button");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneHoe() {
            return get("stone_hoe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stonePickaxe() {
            return get("stone_pickaxe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stonePressurePlate() {
            return get("stone_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneShovel() {
            return get("stone_shovel");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneSword() {
            return get("stone_sword");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> string() {
            return get("string");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sugar() {
            return get("sugar");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sugarCane() {
            return get("sugar_cane");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> tnt() {
            return get("tnt");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> torch() {
            return get("torch");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> vine() {
            return get("vine");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> waterBucket() {
            return get("water_bucket");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wheat() {
            return get("wheat");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wheatSeeds() {
            return get("wheat_seeds");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteWool() {
            return get("white_wool");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> woodenAxe() {
            return get("wooden_axe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> woodenHoe() {
            return get("wooden_hoe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> woodenPickaxe() {
            return get("wooden_pickaxe");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> woodenShovel() {
            return get("wooden_shovel");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> woodenSword() {
            return get("wooden_sword");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowDye() {
            return get("yellow_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> yellowWool() {
            return get("yellow_wool");
        }

        protected @NotNull Feature.Identity<ItemBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.ITEM, Location.of("minecraft", id));
        }

    }

    static class FluidsImpl implements Fluids {

        protected final @NotNull NexoMinecraft nexo;

        public FluidsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<FluidBase> flowingLava() {
            return get("flowing_lava");
        }

        @Override
        public @NotNull Feature.Identity<FluidBase> flowingWater() {
            return get("flowing_water");
        }

        @Override
        public @NotNull Feature.Identity<FluidBase> lava() {
            return get("lava");
        }

        @Override
        public @NotNull Feature.Identity<FluidBase> water() {
            return get("water");
        }

        protected @NotNull Feature.Identity<FluidBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.FLUID, Location.of("minecraft", id));
        }

    }

    static class ItemCategoriesImpl implements ItemCategories {

        protected final @NotNull NexoMinecraft nexo;

        public ItemCategoriesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        protected @NotNull Feature.Identity<ItemCategoryBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.ITEM_CATEGORY, Location.of("minecraft", id));
        }

    }

    static class EntitiesImpl implements Entities {

        protected final @NotNull NexoMinecraft nexo;

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> arrow() {
            return get("arrow");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> blaze() {
            return get("blaze");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> boat() {
            return get("boat");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> caveSpider() {
            return get("cave_spider");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> chicken() {
            return get("chicken");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> cow() {
            return get("cow");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> creeper() {
            return get("creeper");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> endCrystal() {
            return get("end_crystal");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> enderDragon() {
            return get("ender_dragon");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> enderPearl() {
            return get("ender_pearl");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> enderman() {
            return get("enderman");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> experienceOrb() {
            return get("experience_orb");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> eyeOfEnder() {
            return get("eye_of_ender");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> fallingBlock() {
            return get("falling_block");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> fireball() {
            return get("fireball");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> ghast() {
            return get("ghast");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> giant() {
            return get("giant");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> item() {
            return get("item");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> magmaCube() {
            return get("magma_cube");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> minecart() {
            return get("minecart");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> mooshroom() {
            return get("mooshroom");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> painting() {
            return get("painting");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> pig() {
            return get("pig");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> sheep() {
            return get("sheep");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> silverfish() {
            return get("silverfish");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> skeleton() {
            return get("skeleton");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> slime() {
            return get("slime");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> smallFireball() {
            return get("small_fireball");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> snowGolem() {
            return get("snow_golem");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> snowball() {
            return get("snowball");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> spider() {
            return get("spider");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> squid() {
            return get("squid");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> tnt() {
            return get("tnt");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> villager() {
            return get("villager");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> wolf() {
            return get("wolf");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> zombie() {
            return get("zombie");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> zombifiedPiglin() {
            return get("zombified_piglin");
        }

        protected @NotNull Feature.Identity<EntityBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.ENTITY, Location.of("minecraft", id));
        }

    }

    static class SoundsAmbientImpl implements SoundsAmbient {

        protected final @NotNull NexoMinecraft nexo;

        public SoundsAmbientImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cave() {
            return get("ambient.cave");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
        }

    }

    static class SoundsBlockImpl implements SoundsBlock {

        protected final @NotNull NexoMinecraft nexo;

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chestClose() {
            return get("block.chest.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chestOpen() {
            return get("block.chest.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> fireAmbient() {
            return get("block.fire.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> glassBreak() {
            return get("block.glass.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> grassStep() {
            return get("block.grass.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> gravelStep() {
            return get("block.gravel.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lavaExtinguish() {
            return get("block.lava.extinguish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pistonContract() {
            return get("block.piston.contract");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pistonExtend() {
            return get("block.piston.extend");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> portalAmbient() {
            return get("block.portal.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> portalTravel() {
            return get("block.portal.travel");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> portalTrigger() {
            return get("block.portal.trigger");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stoneStep() {
            return get("block.stone.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> waterAmbient() {
            return get("block.water.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woodStep() {
            return get("block.wood.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woodenDoorClose() {
            return get("block.wooden_door.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woodenDoorOpen() {
            return get("block.wooden_door.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> woolStep() {
            return get("block.wool.step");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
        }

    }

    static class SoundsEntityImpl implements SoundsEntity {

        protected final @NotNull NexoMinecraft nexo;

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> arrowHit() {
            return get("entity.arrow.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> arrowShoot() {
            return get("entity.arrow.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blazeAmbient() {
            return get("entity.blaze.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blazeDeath() {
            return get("entity.blaze.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blazeHurt() {
            return get("entity.blaze.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chickenAmbient() {
            return get("entity.chicken.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chickenEgg() {
            return get("entity.chicken.egg");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> chickenHurt() {
            return get("entity.chicken.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cowAmbient() {
            return get("entity.cow.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cowHurt() {
            return get("entity.cow.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creeperDeath() {
            return get("entity.creeper.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creeperHurt() {
            return get("entity.creeper.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> creeperPrimed() {
            return get("entity.creeper.primed");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endermanAmbient() {
            return get("entity.enderman.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endermanDeath() {
            return get("entity.enderman.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endermanHurt() {
            return get("entity.enderman.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> endermanTeleport() {
            return get("entity.enderman.teleport");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> experienceOrbPickup() {
            return get("entity.experience_orb.pickup");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> genericBigFall() {
            return get("entity.generic.big_fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> genericDrink() {
            return get("entity.generic.drink");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> genericEat() {
            return get("entity.generic.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> genericExplode() {
            return get("entity.generic.explode");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> genericHurt() {
            return get("entity.generic.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> genericSmallFall() {
            return get("entity.generic.small_fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> genericSplash() {
            return get("entity.generic.splash");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ghastAmbient() {
            return get("entity.ghast.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ghastDeath() {
            return get("entity.ghast.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ghastHurt() {
            return get("entity.ghast.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ghastShoot() {
            return get("entity.ghast.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ghastWarn() {
            return get("entity.ghast.warn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemBreak() {
            return get("entity.item.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> itemPickup() {
            return get("entity.item.pickup");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lightningBoltThunder() {
            return get("entity.lightning_bolt.thunder");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> magmaCubeSquish() {
            return get("entity.magma_cube.squish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> magmaCubeSquishSmall() {
            return get("entity.magma_cube.squish_small");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigAmbient() {
            return get("entity.pig.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pigDeath() {
            return get("entity.pig.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerBurp() {
            return get("entity.player.burp");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sheepAmbient() {
            return get("entity.sheep.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> silverfishAmbient() {
            return get("entity.silverfish.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> silverfishDeath() {
            return get("entity.silverfish.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> silverfishHurt() {
            return get("entity.silverfish.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> silverfishStep() {
            return get("entity.silverfish.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonAmbient() {
            return get("entity.skeleton.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> skeletonHurt() {
            return get("entity.skeleton.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeAttack() {
            return get("entity.slime.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> slimeSquish() {
            return get("entity.slime.squish");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spiderAmbient() {
            return get("entity.spider.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> spiderDeath() {
            return get("entity.spider.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfAmbient() {
            return get("entity.wolf.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfDeath() {
            return get("entity.wolf.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfGrowl() {
            return get("entity.wolf.growl");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfHurt() {
            return get("entity.wolf.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfPant() {
            return get("entity.wolf.pant");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfShake() {
            return get("entity.wolf.shake");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wolfWhine() {
            return get("entity.wolf.whine");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieAmbient() {
            return get("entity.zombie.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieDeath() {
            return get("entity.zombie.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombieHurt() {
            return get("entity.zombie.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombifiedPiglinAmbient() {
            return get("entity.zombified_piglin.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombifiedPiglinAngry() {
            return get("entity.zombified_piglin.angry");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombifiedPiglinDeath() {
            return get("entity.zombified_piglin.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> zombifiedPiglinHurt() {
            return get("entity.zombified_piglin.hurt");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
        }

    }

    static class SoundsItemImpl implements SoundsItem {

        protected final @NotNull NexoMinecraft nexo;

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> flintandsteelUse() {
            return get("item.flintandsteel.use");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
        }

    }

    static class SoundsUiImpl implements SoundsUi {

        protected final @NotNull NexoMinecraft nexo;

        public SoundsUiImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> buttonClick() {
            return get("ui.button.click");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
        }

    }

    static class SoundsWeatherImpl implements SoundsWeather {

        protected final @NotNull NexoMinecraft nexo;

        public SoundsWeatherImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> rain() {
            return get("weather.rain");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
        }

    }

    static class ParticlesImpl implements Particles {

        protected final @NotNull NexoMinecraft nexo;

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> bubble() {
            return get("bubble");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> cloud() {
            return get("cloud");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> crit() {
            return get("crit");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> drippingLava() {
            return get("dripping_lava");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> drippingWater() {
            return get("dripping_water");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> dust() {
            return get("dust");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> effect() {
            return get("effect");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> enchant() {
            return get("enchant");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> enchantedHit() {
            return get("enchanted_hit");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> entityEffect() {
            return get("entity_effect");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> explosion() {
            return get("explosion");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> explosionEmitter() {
            return get("explosion_emitter");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> flame() {
            return get("flame");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> heart() {
            return get("heart");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> instantEffect() {
            return get("instant_effect");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> itemSlime() {
            return get("item_slime");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> itemSnowball() {
            return get("item_snowball");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> largeSmoke() {
            return get("large_smoke");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> lava() {
            return get("lava");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> mycelium() {
            return get("mycelium");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> note() {
            return get("note");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> poof() {
            return get("poof");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> portal() {
            return get("portal");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> smoke() {
            return get("smoke");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> splash() {
            return get("splash");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> underwater() {
            return get("underwater");
        }

        protected @NotNull Feature.Identity<ParticleBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.PARTICLE, Location.of("minecraft", id));
        }

    }

    static class LootsBlockImpl implements LootsBlock {

        protected final @NotNull NexoMinecraft nexo;

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blackWool() {
            return get("blocks/black_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blueWool() {
            return get("blocks/blue_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bookshelf() {
            return get("blocks/bookshelf");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brickSlab() {
            return get("blocks/brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brickStairs() {
            return get("blocks/brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bricks() {
            return get("blocks/bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownMushroom() {
            return get("blocks/brown_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownMushroomBlock() {
            return get("blocks/brown_mushroom_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brownWool() {
            return get("blocks/brown_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cactus() {
            return get("blocks/cactus");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cake() {
            return get("blocks/cake");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> carvedPumpkin() {
            return get("blocks/carved_pumpkin");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cauldron() {
            return get("blocks/cauldron");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chest() {
            return get("blocks/chest");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> clay() {
            return get("blocks/clay");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> coalOre() {
            return get("blocks/coal_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cobblestone() {
            return get("blocks/cobblestone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cobblestoneSlab() {
            return get("blocks/cobblestone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cobblestoneStairs() {
            return get("blocks/cobblestone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cobweb() {
            return get("blocks/cobweb");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> craftingTable() {
            return get("blocks/crafting_table");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cyanWool() {
            return get("blocks/cyan_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dandelion() {
            return get("blocks/dandelion");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> deadBush() {
            return get("blocks/dead_bush");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> detectorRail() {
            return get("blocks/detector_rail");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> diamondBlock() {
            return get("blocks/diamond_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> diamondOre() {
            return get("blocks/diamond_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dirt() {
            return get("blocks/dirt");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dispenser() {
            return get("blocks/dispenser");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dragonEgg() {
            return get("blocks/dragon_egg");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> enchantingTable() {
            return get("blocks/enchanting_table");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> endStone() {
            return get("blocks/end_stone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> farmland() {
            return get("blocks/farmland");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> fern() {
            return get("blocks/fern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> fire() {
            return get("blocks/fire");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> furnace() {
            return get("blocks/furnace");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> glass() {
            return get("blocks/glass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> glassPane() {
            return get("blocks/glass_pane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> glowstone() {
            return get("blocks/glowstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> goldBlock() {
            return get("blocks/gold_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> goldOre() {
            return get("blocks/gold_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grassBlock() {
            return get("blocks/grass_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> gravel() {
            return get("blocks/gravel");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grayWool() {
            return get("blocks/gray_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> greenWool() {
            return get("blocks/green_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ice() {
            return get("blocks/ice");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ironBars() {
            return get("blocks/iron_bars");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ironBlock() {
            return get("blocks/iron_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ironDoor() {
            return get("blocks/iron_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ironOre() {
            return get("blocks/iron_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jackOLantern() {
            return get("blocks/jack_o_lantern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jukebox() {
            return get("blocks/jukebox");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ladder() {
            return get("blocks/ladder");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lapisBlock() {
            return get("blocks/lapis_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lapisOre() {
            return get("blocks/lapis_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lever() {
            return get("blocks/lever");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightBlueWool() {
            return get("blocks/light_blue_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lightGrayWool() {
            return get("blocks/light_gray_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lilyPad() {
            return get("blocks/lily_pad");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> limeWool() {
            return get("blocks/lime_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magentaWool() {
            return get("blocks/magenta_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> melon() {
            return get("blocks/melon");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mossyCobblestone() {
            return get("blocks/mossy_cobblestone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mycelium() {
            return get("blocks/mycelium");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netherBrickFence() {
            return get("blocks/nether_brick_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netherBrickStairs() {
            return get("blocks/nether_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netherBricks() {
            return get("blocks/nether_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netherPortal() {
            return get("blocks/nether_portal");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netherWart() {
            return get("blocks/nether_wart");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netherrack() {
            return get("blocks/netherrack");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> noteBlock() {
            return get("blocks/note_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakDoor() {
            return get("blocks/oak_door");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakFence() {
            return get("blocks/oak_fence");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakFenceGate() {
            return get("blocks/oak_fence_gate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakLeaves() {
            return get("blocks/oak_leaves");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakLog() {
            return get("blocks/oak_log");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakPlanks() {
            return get("blocks/oak_planks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakPressurePlate() {
            return get("blocks/oak_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakSapling() {
            return get("blocks/oak_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakSign() {
            return get("blocks/oak_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakStairs() {
            return get("blocks/oak_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> oakTrapdoor() {
            return get("blocks/oak_trapdoor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> obsidian() {
            return get("blocks/obsidian");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> orangeWool() {
            return get("blocks/orange_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> petrifiedOakSlab() {
            return get("blocks/petrified_oak_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pinkWool() {
            return get("blocks/pink_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> piston() {
            return get("blocks/piston");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poppy() {
            return get("blocks/poppy");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> poweredRail() {
            return get("blocks/powered_rail");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> purpleWool() {
            return get("blocks/purple_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> rail() {
            return get("blocks/rail");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redBed() {
            return get("blocks/red_bed");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redMushroom() {
            return get("blocks/red_mushroom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redMushroomBlock() {
            return get("blocks/red_mushroom_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redWool() {
            return get("blocks/red_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redstoneOre() {
            return get("blocks/redstone_ore");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redstoneTorch() {
            return get("blocks/redstone_torch");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redstoneWire() {
            return get("blocks/redstone_wire");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sand() {
            return get("blocks/sand");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sandstone() {
            return get("blocks/sandstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sandstoneSlab() {
            return get("blocks/sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> shortGrass() {
            return get("blocks/short_grass");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smoothStoneSlab() {
            return get("blocks/smooth_stone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> snow() {
            return get("blocks/snow");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> snowBlock() {
            return get("blocks/snow_block");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> soulSand() {
            return get("blocks/soul_sand");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spawner() {
            return get("blocks/spawner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sponge() {
            return get("blocks/sponge");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> stickyPiston() {
            return get("blocks/sticky_piston");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> stone() {
            return get("blocks/stone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> stoneBrickSlab() {
            return get("blocks/stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> stoneBrickStairs() {
            return get("blocks/stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> stoneBricks() {
            return get("blocks/stone_bricks");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> stoneButton() {
            return get("blocks/stone_button");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> stonePressurePlate() {
            return get("blocks/stone_pressure_plate");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sugarCane() {
            return get("blocks/sugar_cane");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> tnt() {
            return get("blocks/tnt");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> torch() {
            return get("blocks/torch");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> vine() {
            return get("blocks/vine");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> wheat() {
            return get("blocks/wheat");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> whiteWool() {
            return get("blocks/white_wool");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> yellowWool() {
            return get("blocks/yellow_wool");
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class LootsChestImpl implements LootsChest {

        protected final @NotNull NexoMinecraft nexo;

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> abandonedMineshaft() {
            return get("chests/abandoned_mineshaft");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> simpleDungeon() {
            return get("chests/simple_dungeon");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strongholdCorridor() {
            return get("chests/stronghold_corridor");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strongholdCrossing() {
            return get("chests/stronghold_crossing");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> strongholdLibrary() {
            return get("chests/stronghold_library");
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class LootsEntityImpl implements LootsEntity {

        protected final @NotNull NexoMinecraft nexo;

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blaze() {
            return get("entities/blaze");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> caveSpider() {
            return get("entities/cave_spider");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> chicken() {
            return get("entities/chicken");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cow() {
            return get("entities/cow");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> creeper() {
            return get("entities/creeper");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> enderDragon() {
            return get("entities/ender_dragon");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> enderman() {
            return get("entities/enderman");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ghast() {
            return get("entities/ghast");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> giant() {
            return get("entities/giant");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> magmaCube() {
            return get("entities/magma_cube");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mooshroom() {
            return get("entities/mooshroom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pig() {
            return get("entities/pig");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sheep() {
            return get("entities/sheep");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> silverfish() {
            return get("entities/silverfish");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> skeleton() {
            return get("entities/skeleton");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> slime() {
            return get("entities/slime");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> snowGolem() {
            return get("entities/snow_golem");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spider() {
            return get("entities/spider");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> squid() {
            return get("entities/squid");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villager() {
            return get("entities/villager");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> wolf() {
            return get("entities/wolf");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> zombie() {
            return get("entities/zombie");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> zombifiedPiglin() {
            return get("entities/zombified_piglin");
        }

        protected @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
            return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null).identity();
        }

    }

    static class BiomesImpl implements Biomes {

        protected final @NotNull NexoMinecraft nexo;

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> desert() {
            return get("desert");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> forest() {
            return get("forest");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> frozenOcean() {
            return get("frozen_ocean");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> frozenRiver() {
            return get("frozen_river");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> mushroomFields() {
            return get("mushroom_fields");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> netherWastes() {
            return get("nether_wastes");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> ocean() {
            return get("ocean");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> plains() {
            return get("plains");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> river() {
            return get("river");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> snowyPlains() {
            return get("snowy_plains");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> swamp() {
            return get("swamp");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> taiga() {
            return get("taiga");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> theEnd() {
            return get("the_end");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> windsweptHills() {
            return get("windswept_hills");
        }

        protected @NotNull Feature.Identity<BiomeBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.BIOME, Location.of("minecraft", id));
        }

    }

    static class DecorationsImpl implements Decorations {

        protected final @NotNull NexoMinecraft nexo;

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> endPlatform() {
            return get("end_platform");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreCoalLower() {
            return get("ore_coal_lower");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreDiamond() {
            return get("ore_diamond");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreGold() {
            return get("ore_gold");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreIronMiddle() {
            return get("ore_iron_middle");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreLapis() {
            return get("ore_lapis");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> oreRedstoneLower() {
            return get("ore_redstone_lower");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchMelonSparse() {
            return get("patch_melon_sparse");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesBirchAndOak() {
            return get("trees_birch_and_oak");
        }

        protected @NotNull Feature.Identity<DecorationBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.DECORATION, Location.of("minecraft", id));
        }

    }

    static class StructuresImpl implements Structures {

        protected final @NotNull NexoMinecraft nexo;

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> fortress() {
            return get("fortress");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> mineshaft() {
            return get("mineshaft");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> stronghold() {
            return get("stronghold");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> villagePlains() {
            return get("village_plains");
        }

        protected @NotNull Feature.Identity<StructureBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.STRUCTURE, Location.of("minecraft", id));
        }

    }

    static class WorldsImpl implements Worlds {

        protected final @NotNull NexoMinecraft nexo;

        public WorldsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<WorldBase> overworld() {
            return get("overworld");
        }

        @Override
        public @NotNull Feature.Identity<WorldBase> theEnd() {
            return get("the_end");
        }

        @Override
        public @NotNull Feature.Identity<WorldBase> theNether() {
            return get("the_nether");
        }

        protected @NotNull Feature.Identity<WorldBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.WORLD, Location.of("minecraft", id));
        }

    }

    static class CommandsImpl implements Commands {

        protected final @NotNull NexoMinecraft nexo;

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> ban() {
            return get("ban");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> banIp() {
            return get("ban-ip");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> banlist() {
            return get("banlist");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> deop() {
            return get("deop");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> gamemode() {
            return get("gamemode");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> give() {
            return get("give");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> help() {
            return get("help");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> kick() {
            return get("kick");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> list() {
            return get("list");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> op() {
            return get("op");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> pardon() {
            return get("pardon");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> pardonIp() {
            return get("pardon-ip");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> saveAll() {
            return get("save-all");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> saveOff() {
            return get("save-off");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> saveOn() {
            return get("save-on");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> say() {
            return get("say");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> stop() {
            return get("stop");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> tell() {
            return get("tell");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> time() {
            return get("time");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> tp() {
            return get("tp");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> whitelist() {
            return get("whitelist");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> xp() {
            return get("xp");
        }

        protected @NotNull Feature.Identity<CommandBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.COMMAND, Location.of("minecraft", id));
        }

    }

    static class DataImpl implements Data {

        protected final @NotNull NexoMinecraft nexo;

        public DataImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        protected @NotNull Feature.Identity<DataBase<?>> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.data(), Location.of("minecraft", id));
        }

    }

    static class AttributesImpl implements Attributes {

        protected final @NotNull NexoMinecraft nexo;

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        protected @NotNull Feature.Identity<DataBase<Double>> getDouble(@NotNull String id) {
            return MinecraftFeature.filter(
                    this.nexo,
                    this.nexo.features().get(Feature.Type.data(), Location.of("minecraft", id)),
                    data -> data.initial() instanceof Double ? Nexo.<DataBase<Double>>type(DataBase.class).cast(data) : null
            );
        }

    }

    static class ShadersImpl implements Shaders {

        protected final @NotNull NexoMinecraft nexo;

        public ShadersImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        protected @Nullable Resource<Shader> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.SHADER, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesAchievementImpl implements ImagesAchievement {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesAchievementImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> bg() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> icons() {
            return null;
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesArmorImpl implements ImagesArmor {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesArmorImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> chain1() {
            return get("textures/models/armor/chainmail_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> chain2() {
            return get("textures/models/armor/chainmail_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> cloth1() {
            return get("textures/models/armor/leather_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> cloth2() {
            return get("textures/models/armor/leather_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> diamond1() {
            return get("textures/models/armor/diamond_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> diamond2() {
            return get("textures/models/armor/diamond_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> gold1() {
            return get("textures/models/armor/gold_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> gold2() {
            return get("textures/models/armor/gold_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> iron1() {
            return get("textures/models/armor/iron_layer_1.png");
        }

        @Override
        public @Nullable Resource<Image> iron2() {
            return get("textures/models/armor/iron_layer_2.png");
        }

        @Override
        public @Nullable Resource<Image> power() {
            return get("textures/entity/creeper/creeper_armor.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesArtImpl implements ImagesArt {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesArtImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> kz() {
            return null;
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesEnvironmentImpl implements ImagesEnvironment {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesEnvironmentImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> clouds() {
            return get("textures/environment/clouds.png");
        }

        @Override
        public @Nullable Resource<Image> lightNormal() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> rain() {
            return get("textures/environment/rain.png");
        }

        @Override
        public @Nullable Resource<Image> snow() {
            return get("textures/environment/snow.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesFontImpl implements ImagesFont {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesFontImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> alternate() {
            return get("textures/font/ascii_sga.png");
        }

        @Override
        public @Nullable Resource<Image> standard() {
            return get("textures/font/ascii.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesGuiImpl implements ImagesGui {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> alchemy() {
            return get("textures/gui/container/brewing_stand.png");
        }

        @Override
        public @Nullable Resource<Image> allitems() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> background() {
            return get("textures/gui/menu_background.png");
        }

        @Override
        public @Nullable Resource<Image> container() {
            return get("textures/gui/container/generic_54.png");
        }

        @Override
        public @Nullable Resource<Image> crafting() {
            return get("textures/gui/container/crafting_table.png");
        }

        @Override
        public @Nullable Resource<Image> crashLogo() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> enchant() {
            return get("textures/gui/container/enchanting_table.png");
        }

        @Override
        public @Nullable Resource<Image> furnace() {
            return get("textures/gui/container/furnace.png");
        }

        @Override
        public @Nullable Resource<Image> gui() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> icons() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> inventory() {
            return get("textures/gui/container/inventory.png");
        }

        @Override
        public @Nullable Resource<Image> items() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particles() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> slot() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> trap() {
            return get("textures/gui/container/dispenser.png");
        }

        @Override
        public @Nullable Resource<Image> unknownPack() {
            return get("textures/misc/unknown_pack.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesItemImpl implements ImagesItem {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> arrows() {
            return get("textures/entity/projectiles/arrow.png");
        }

        @Override
        public @Nullable Resource<Image> boat() {
            return get("textures/entity/boat/oak.png");
        }

        @Override
        public @Nullable Resource<Image> book() {
            return get("textures/entity/enchanting_table_book.png");
        }

        @Override
        public @Nullable Resource<Image> cart() {
            return get("textures/entity/minecart.png");
        }

        @Override
        public @Nullable Resource<Image> chest() {
            return get("textures/entity/chest/normal.png");
        }

        @Override
        public @Nullable Resource<Image> door() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> largechest() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> sign() {
            return get("textures/entity/signs/oak.png");
        }

        @Override
        public @Nullable Resource<Image> xporb() {
            return get("textures/entity/experience_orb.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesMiscImpl implements ImagesMisc {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesMiscImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> dial() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> explosion() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> foliagecolor() {
            return get("textures/colormap/foliage.png");
        }

        @Override
        public @Nullable Resource<Image> footprint() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> glint() {
            return get("textures/misc/enchanted_glint_item.png");
        }

        @Override
        public @Nullable Resource<Image> grasscolor() {
            return get("textures/colormap/grass.png");
        }

        @Override
        public @Nullable Resource<Image> mapbg() {
            return get("textures/map/map_background.png");
        }

        @Override
        public @Nullable Resource<Image> mapicons() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> particlefield() {
            return get("textures/entity/end_portal.png");
        }

        @Override
        public @Nullable Resource<Image> pumpkinblur() {
            return get("textures/misc/pumpkinblur.png");
        }

        @Override
        public @Nullable Resource<Image> shadow() {
            return get("textures/misc/shadow.png");
        }

        @Override
        public @Nullable Resource<Image> tunnel() {
            return get("textures/environment/end_sky.png");
        }

        @Override
        public @Nullable Resource<Image> vignette() {
            return get("textures/misc/vignette.png");
        }

        @Override
        public @Nullable Resource<Image> water() {
            return get("textures/misc/underwater.png");
        }

        @Override
        public @Nullable Resource<Image> watercolor() {
            return null;
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesMobImpl implements ImagesMob {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesMobImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> cavespider() {
            return get("textures/entity/spider/cave_spider.png");
        }

        @Override
        public @Nullable Resource<Image> char_() {
            return get("textures/entity/player/wide/steve.png");
        }

        @Override
        public @Nullable Resource<Image> chicken() {
            return get("textures/entity/chicken.png");
        }

        @Override
        public @Nullable Resource<Image> cow() {
            return get("textures/entity/cow/cow.png");
        }

        @Override
        public @Nullable Resource<Image> creeper() {
            return get("textures/entity/creeper/creeper.png");
        }

        @Override
        public @Nullable Resource<Image> enderdragonBeam() {
            return get("textures/entity/end_crystal/end_crystal_beam.png");
        }

        @Override
        public @Nullable Resource<Image> enderdragonBody() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> enderdragonCrystal() {
            return get("textures/entity/end_crystal/end_crystal.png");
        }

        @Override
        public @Nullable Resource<Image> enderdragonDragon() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> enderdragonEnder() {
            return get("textures/entity/enderdragon/dragon.png");
        }

        @Override
        public @Nullable Resource<Image> enderdragonEnderEyes() {
            return get("textures/entity/enderdragon/dragon_eyes.png");
        }

        @Override
        public @Nullable Resource<Image> enderdragonShuffle() {
            return get("textures/entity/enderdragon/dragon_exploding.png");
        }

        @Override
        public @Nullable Resource<Image> enderman() {
            return get("textures/entity/enderman/enderman.png");
        }

        @Override
        public @Nullable Resource<Image> endermanEyes() {
            return get("textures/entity/enderman/enderman_eyes.png");
        }

        @Override
        public @Nullable Resource<Image> fire() {
            return get("textures/entity/blaze.png");
        }

        @Override
        public @Nullable Resource<Image> ghast() {
            return get("textures/entity/ghast/ghast.png");
        }

        @Override
        public @Nullable Resource<Image> ghastFire() {
            return get("textures/entity/ghast/ghast_shooting.png");
        }

        @Override
        public @Nullable Resource<Image> lava() {
            return get("textures/entity/slime/magmacube.png");
        }

        @Override
        public @Nullable Resource<Image> pig() {
            return get("textures/entity/pig/pig.png");
        }

        @Override
        public @Nullable Resource<Image> pigman() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> pigzombie() {
            return get("textures/entity/piglin/zombified_piglin.png");
        }

        @Override
        public @Nullable Resource<Image> redcow() {
            return get("textures/entity/cow/red_mooshroom.png");
        }

        @Override
        public @Nullable Resource<Image> saddle() {
            return get("textures/entity/pig/pig_saddle.png");
        }

        @Override
        public @Nullable Resource<Image> sheep() {
            return get("textures/entity/sheep/sheep.png");
        }

        @Override
        public @Nullable Resource<Image> sheepFur() {
            return get("textures/entity/sheep/sheep_fur.png");
        }

        @Override
        public @Nullable Resource<Image> silverfish() {
            return get("textures/entity/silverfish.png");
        }

        @Override
        public @Nullable Resource<Image> skeleton() {
            return get("textures/entity/skeleton/skeleton.png");
        }

        @Override
        public @Nullable Resource<Image> slime() {
            return get("textures/entity/slime/slime.png");
        }

        @Override
        public @Nullable Resource<Image> snowman() {
            return get("textures/entity/snow_golem.png");
        }

        @Override
        public @Nullable Resource<Image> spider() {
            return get("textures/entity/spider/spider.png");
        }

        @Override
        public @Nullable Resource<Image> spiderEyes() {
            return get("textures/entity/spider_eyes.png");
        }

        @Override
        public @Nullable Resource<Image> squid() {
            return get("textures/entity/squid/squid.png");
        }

        @Override
        public @Nullable Resource<Image> villager() {
            return get("textures/entity/villager/villager.png");
        }

        @Override
        public @Nullable Resource<Image> villagerButcher() {
            return get("textures/entity/villager/profession/butcher.png");
        }

        @Override
        public @Nullable Resource<Image> villagerFarmer() {
            return get("textures/entity/villager/profession/farmer.png");
        }

        @Override
        public @Nullable Resource<Image> villagerLibrarian() {
            return get("textures/entity/villager/profession/librarian.png");
        }

        @Override
        public @Nullable Resource<Image> villagerPriest() {
            return get("textures/entity/villager/profession/cleric.png");
        }

        @Override
        public @Nullable Resource<Image> villagerSmith() {
            return get("textures/entity/villager/profession/weaponsmith.png");
        }

        @Override
        public @Nullable Resource<Image> villagerVillager() {
            return get("textures/entity/villager/villager.png");
        }

        @Override
        public @Nullable Resource<Image> wolf() {
            return get("textures/entity/wolf/wolf.png");
        }

        @Override
        public @Nullable Resource<Image> wolfAngry() {
            return get("textures/entity/wolf/wolf_angry.png");
        }

        @Override
        public @Nullable Resource<Image> wolfTame() {
            return get("textures/entity/wolf/wolf_tame.png");
        }

        @Override
        public @Nullable Resource<Image> zombie() {
            return get("textures/entity/zombie/zombie.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesTerrainImpl implements ImagesTerrain {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesTerrainImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> moon() {
            return get("textures/environment/moon_phases.png");
        }

        @Override
        public @Nullable Resource<Image> moonPhases() {
            return get("textures/environment/moon_phases.png");
        }

        @Override
        public @Nullable Resource<Image> sun() {
            return get("textures/environment/sun.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesTitleImpl implements ImagesTitle {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesTitleImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> bgPanorama0() {
            return get("textures/gui/title/background/panorama_0.png");
        }

        @Override
        public @Nullable Resource<Image> bgPanorama1() {
            return get("textures/gui/title/background/panorama_1.png");
        }

        @Override
        public @Nullable Resource<Image> bgPanorama2() {
            return get("textures/gui/title/background/panorama_2.png");
        }

        @Override
        public @Nullable Resource<Image> bgPanorama3() {
            return get("textures/gui/title/background/panorama_3.png");
        }

        @Override
        public @Nullable Resource<Image> bgPanorama4() {
            return get("textures/gui/title/background/panorama_4.png");
        }

        @Override
        public @Nullable Resource<Image> bgPanorama5() {
            return get("textures/gui/title/background/panorama_5.png");
        }

        @Override
        public @Nullable Resource<Image> black() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> mclogo() {
            return get("textures/gui/title/minecraft.png");
        }

        @Override
        public @Nullable Resource<Image> mojang() {
            return get("textures/gui/title/mojangstudios.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ModelsBlockImpl implements ModelsBlock {

        protected final @NotNull NexoMinecraft nexo;

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Model> air() {
            return get("models/block/air.json");
        }

        @Override
        public @Nullable Resource<Model> bedrock() {
            return get("models/block/bedrock.json");
        }

        @Override
        public @Nullable Resource<Model> blackWool() {
            return get("models/block/black_wool.json");
        }

        @Override
        public @Nullable Resource<Model> blueWool() {
            return get("models/block/blue_wool.json");
        }

        @Override
        public @Nullable Resource<Model> bookshelf() {
            return get("models/block/bookshelf.json");
        }

        @Override
        public @Nullable Resource<Model> brickSlab() {
            return get("models/block/brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> brickStairs() {
            return get("models/block/brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> bricks() {
            return get("models/block/bricks.json");
        }

        @Override
        public @Nullable Resource<Model> brownMushroom() {
            return get("models/block/brown_mushroom.json");
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlock() {
            return get("models/block/brown_mushroom_block.json");
        }

        @Override
        public @Nullable Resource<Model> brownWool() {
            return get("models/block/brown_wool.json");
        }

        @Override
        public @Nullable Resource<Model> cactus() {
            return get("models/block/cactus.json");
        }

        @Override
        public @Nullable Resource<Model> cake() {
            return get("models/block/cake.json");
        }

        @Override
        public @Nullable Resource<Model> carvedPumpkin() {
            return get("models/block/carved_pumpkin.json");
        }

        @Override
        public @Nullable Resource<Model> cauldron() {
            return get("models/block/cauldron.json");
        }

        @Override
        public @Nullable Resource<Model> chest() {
            return get("models/block/chest.json");
        }

        @Override
        public @Nullable Resource<Model> clay() {
            return get("models/block/clay.json");
        }

        @Override
        public @Nullable Resource<Model> coalOre() {
            return get("models/block/coal_ore.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestone() {
            return get("models/block/cobblestone.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneSlab() {
            return get("models/block/cobblestone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneStairs() {
            return get("models/block/cobblestone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> cobweb() {
            return get("models/block/cobweb.json");
        }

        @Override
        public @Nullable Resource<Model> craftingTable() {
            return get("models/block/crafting_table.json");
        }

        @Override
        public @Nullable Resource<Model> cyanWool() {
            return get("models/block/cyan_wool.json");
        }

        @Override
        public @Nullable Resource<Model> dandelion() {
            return get("models/block/dandelion.json");
        }

        @Override
        public @Nullable Resource<Model> deadBush() {
            return get("models/block/dead_bush.json");
        }

        @Override
        public @Nullable Resource<Model> detectorRail() {
            return get("models/block/detector_rail.json");
        }

        @Override
        public @Nullable Resource<Model> diamondBlock() {
            return get("models/block/diamond_block.json");
        }

        @Override
        public @Nullable Resource<Model> diamondOre() {
            return get("models/block/diamond_ore.json");
        }

        @Override
        public @Nullable Resource<Model> dirt() {
            return get("models/block/dirt.json");
        }

        @Override
        public @Nullable Resource<Model> dispenser() {
            return get("models/block/dispenser.json");
        }

        @Override
        public @Nullable Resource<Model> dragonEgg() {
            return get("models/block/dragon_egg.json");
        }

        @Override
        public @Nullable Resource<Model> enchantingTable() {
            return get("models/block/enchanting_table.json");
        }

        @Override
        public @Nullable Resource<Model> endStone() {
            return get("models/block/end_stone.json");
        }

        @Override
        public @Nullable Resource<Model> farmland() {
            return get("models/block/farmland.json");
        }

        @Override
        public @Nullable Resource<Model> fern() {
            return get("models/block/fern.json");
        }

        @Override
        public @Nullable Resource<Model> fire() {
            return get("models/block/fire_floor0.json");
        }

        @Override
        public @Nullable Resource<Model> furnace() {
            return get("models/block/furnace.json");
        }

        @Override
        public @Nullable Resource<Model> glass() {
            return get("models/block/glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassPane() {
            return get("models/block/glass_pane_post.json");
        }

        @Override
        public @Nullable Resource<Model> glowstone() {
            return get("models/block/glowstone.json");
        }

        @Override
        public @Nullable Resource<Model> goldBlock() {
            return get("models/block/gold_block.json");
        }

        @Override
        public @Nullable Resource<Model> goldOre() {
            return get("models/block/gold_ore.json");
        }

        @Override
        public @Nullable Resource<Model> grassBlock() {
            return get("models/block/grass_block.json");
        }

        @Override
        public @Nullable Resource<Model> gravel() {
            return get("models/block/gravel.json");
        }

        @Override
        public @Nullable Resource<Model> grayWool() {
            return get("models/block/gray_wool.json");
        }

        @Override
        public @Nullable Resource<Model> greenWool() {
            return get("models/block/green_wool.json");
        }

        @Override
        public @Nullable Resource<Model> ice() {
            return get("models/block/ice.json");
        }

        @Override
        public @Nullable Resource<Model> ironBars() {
            return get("models/block/iron_bars_post.json");
        }

        @Override
        public @Nullable Resource<Model> ironBlock() {
            return get("models/block/iron_block.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoor() {
            return get("models/block/iron_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> ironOre() {
            return get("models/block/iron_ore.json");
        }

        @Override
        public @Nullable Resource<Model> jackOLantern() {
            return get("models/block/jack_o_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> jukebox() {
            return get("models/block/jukebox.json");
        }

        @Override
        public @Nullable Resource<Model> ladder() {
            return get("models/block/ladder.json");
        }

        @Override
        public @Nullable Resource<Model> lapisBlock() {
            return get("models/block/lapis_block.json");
        }

        @Override
        public @Nullable Resource<Model> lapisOre() {
            return get("models/block/lapis_ore.json");
        }

        @Override
        public @Nullable Resource<Model> lava() {
            return get("models/block/lava.json");
        }

        @Override
        public @Nullable Resource<Model> lever() {
            return get("models/block/lever.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueWool() {
            return get("models/block/light_blue_wool.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayWool() {
            return get("models/block/light_gray_wool.json");
        }

        @Override
        public @Nullable Resource<Model> lilyPad() {
            return get("models/block/lily_pad.json");
        }

        @Override
        public @Nullable Resource<Model> limeWool() {
            return get("models/block/lime_wool.json");
        }

        @Override
        public @Nullable Resource<Model> magentaWool() {
            return get("models/block/magenta_wool.json");
        }

        @Override
        public @Nullable Resource<Model> melon() {
            return get("models/block/melon.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestone() {
            return get("models/block/mossy_cobblestone.json");
        }

        @Override
        public @Nullable Resource<Model> movingPiston() {
            return get("models/block/moving_piston.json");
        }

        @Override
        public @Nullable Resource<Model> mycelium() {
            return get("models/block/mycelium.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickFence() {
            return get("models/block/nether_brick_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickStairs() {
            return get("models/block/nether_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> netherBricks() {
            return get("models/block/nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> netherPortal() {
            return get("models/block/nether_portal_ns.json");
        }

        @Override
        public @Nullable Resource<Model> netherWart() {
            return get("models/block/nether_wart_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> netherrack() {
            return get("models/block/netherrack.json");
        }

        @Override
        public @Nullable Resource<Model> noteBlock() {
            return get("models/block/note_block.json");
        }

        @Override
        public @Nullable Resource<Model> oakDoor() {
            return get("models/block/oak_door_bottom_left.json");
        }

        @Override
        public @Nullable Resource<Model> oakFence() {
            return get("models/block/oak_fence_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> oakFenceGate() {
            return get("models/block/oak_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> oakLeaves() {
            return get("models/block/oak_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> oakLog() {
            return get("models/block/oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> oakPlanks() {
            return get("models/block/oak_planks.json");
        }

        @Override
        public @Nullable Resource<Model> oakPressurePlate() {
            return get("models/block/oak_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> oakSapling() {
            return get("models/block/oak_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> oakSign() {
            return get("models/block/oak_sign.json");
        }

        @Override
        public @Nullable Resource<Model> oakStairs() {
            return get("models/block/oak_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> oakTrapdoor() {
            return get("models/block/oak_trapdoor_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> obsidian() {
            return get("models/block/obsidian.json");
        }

        @Override
        public @Nullable Resource<Model> orangeWool() {
            return get("models/block/orange_wool.json");
        }

        @Override
        public @Nullable Resource<Model> petrifiedOakSlab() {
            return get("models/block/petrified_oak_slab.json");
        }

        @Override
        public @Nullable Resource<Model> pinkWool() {
            return get("models/block/pink_wool.json");
        }

        @Override
        public @Nullable Resource<Model> piston() {
            return get("models/block/piston.json");
        }

        @Override
        public @Nullable Resource<Model> pistonHead() {
            return get("models/block/piston_head.json");
        }

        @Override
        public @Nullable Resource<Model> poppy() {
            return get("models/block/poppy.json");
        }

        @Override
        public @Nullable Resource<Model> poweredRail() {
            return get("models/block/powered_rail.json");
        }

        @Override
        public @Nullable Resource<Model> purpleWool() {
            return get("models/block/purple_wool.json");
        }

        @Override
        public @Nullable Resource<Model> rail() {
            return get("models/block/rail.json");
        }

        @Override
        public @Nullable Resource<Model> redBed() {
            return null;
        }

        @Override
        public @Nullable Resource<Model> redMushroom() {
            return get("models/block/red_mushroom.json");
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlock() {
            return get("models/block/red_mushroom_block.json");
        }

        @Override
        public @Nullable Resource<Model> redWool() {
            return get("models/block/red_wool.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneOre() {
            return get("models/block/redstone_ore.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneTorch() {
            return get("models/block/redstone_torch.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneWire() {
            return get("models/block/redstone_dust_dot.json");
        }

        @Override
        public @Nullable Resource<Model> sand() {
            return get("models/block/sand.json");
        }

        @Override
        public @Nullable Resource<Model> sandstone() {
            return get("models/block/sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneSlab() {
            return get("models/block/sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> shortGrass() {
            return get("models/block/short_grass.json");
        }

        @Override
        public @Nullable Resource<Model> smoothStoneSlab() {
            return get("models/block/smooth_stone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> snow() {
            return get("models/block/snow_height2.json");
        }

        @Override
        public @Nullable Resource<Model> snowBlock() {
            return get("models/block/snow_block.json");
        }

        @Override
        public @Nullable Resource<Model> soulSand() {
            return get("models/block/soul_sand.json");
        }

        @Override
        public @Nullable Resource<Model> spawner() {
            return get("models/block/spawner.json");
        }

        @Override
        public @Nullable Resource<Model> sponge() {
            return get("models/block/sponge.json");
        }

        @Override
        public @Nullable Resource<Model> stickyPiston() {
            return get("models/block/sticky_piston.json");
        }

        @Override
        public @Nullable Resource<Model> stone() {
            return get("models/block/stone.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickSlab() {
            return get("models/block/stone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickStairs() {
            return get("models/block/stone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBricks() {
            return get("models/block/stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> stoneButton() {
            return get("models/block/stone_button.json");
        }

        @Override
        public @Nullable Resource<Model> stonePressurePlate() {
            return get("models/block/stone_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> sugarCane() {
            return get("models/block/sugar_cane.json");
        }

        @Override
        public @Nullable Resource<Model> tnt() {
            return get("models/block/tnt.json");
        }

        @Override
        public @Nullable Resource<Model> torch() {
            return get("models/block/torch.json");
        }

        @Override
        public @Nullable Resource<Model> vine() {
            return get("models/block/vine.json");
        }

        @Override
        public @Nullable Resource<Model> water() {
            return get("models/block/water.json");
        }

        @Override
        public @Nullable Resource<Model> wheat() {
            return get("models/block/wheat_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> whiteWool() {
            return get("models/block/white_wool.json");
        }

        @Override
        public @Nullable Resource<Model> yellowWool() {
            return get("models/block/yellow_wool.json");
        }

        protected @Nullable Resource<Model> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.MODEL, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ModelsItemImpl implements ModelsItem {

        protected final @NotNull NexoMinecraft nexo;

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Model> apple() {
            return get("models/item/apple.json");
        }

        @Override
        public @Nullable Resource<Model> arrow() {
            return get("models/item/arrow.json");
        }

        @Override
        public @Nullable Resource<Model> bedrock() {
            return get("models/item/bedrock.json");
        }

        @Override
        public @Nullable Resource<Model> beef() {
            return get("models/item/beef.json");
        }

        @Override
        public @Nullable Resource<Model> blackWool() {
            return get("models/item/black_wool.json");
        }

        @Override
        public @Nullable Resource<Model> blazePowder() {
            return get("models/item/blaze_powder.json");
        }

        @Override
        public @Nullable Resource<Model> blazeRod() {
            return get("models/item/blaze_rod.json");
        }

        @Override
        public @Nullable Resource<Model> blueWool() {
            return get("models/item/blue_wool.json");
        }

        @Override
        public @Nullable Resource<Model> bone() {
            return get("models/item/bone.json");
        }

        @Override
        public @Nullable Resource<Model> boneMeal() {
            return get("models/item/bone_meal.json");
        }

        @Override
        public @Nullable Resource<Model> book() {
            return get("models/item/book.json");
        }

        @Override
        public @Nullable Resource<Model> bookshelf() {
            return get("models/item/bookshelf.json");
        }

        @Override
        public @Nullable Resource<Model> bow() {
            return get("models/item/bow.json");
        }

        @Override
        public @Nullable Resource<Model> bowl() {
            return get("models/item/bowl.json");
        }

        @Override
        public @Nullable Resource<Model> bread() {
            return get("models/item/bread.json");
        }

        @Override
        public @Nullable Resource<Model> brewingStand() {
            return get("models/item/brewing_stand.json");
        }

        @Override
        public @Nullable Resource<Model> brick() {
            return get("models/item/brick.json");
        }

        @Override
        public @Nullable Resource<Model> brickSlab() {
            return get("models/item/brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> brickStairs() {
            return get("models/item/brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> bricks() {
            return get("models/item/bricks.json");
        }

        @Override
        public @Nullable Resource<Model> brownMushroom() {
            return get("models/item/brown_mushroom.json");
        }

        @Override
        public @Nullable Resource<Model> brownMushroomBlock() {
            return get("models/item/brown_mushroom_block.json");
        }

        @Override
        public @Nullable Resource<Model> brownWool() {
            return get("models/item/brown_wool.json");
        }

        @Override
        public @Nullable Resource<Model> bucket() {
            return get("models/item/bucket.json");
        }

        @Override
        public @Nullable Resource<Model> cactus() {
            return get("models/item/cactus.json");
        }

        @Override
        public @Nullable Resource<Model> cake() {
            return get("models/item/cake.json");
        }

        @Override
        public @Nullable Resource<Model> carvedPumpkin() {
            return get("models/item/carved_pumpkin.json");
        }

        @Override
        public @Nullable Resource<Model> cauldron() {
            return get("models/item/cauldron.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailBoots() {
            return get("models/item/chainmail_boots.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailChestplate() {
            return get("models/item/chainmail_chestplate.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailHelmet() {
            return get("models/item/chainmail_helmet.json");
        }

        @Override
        public @Nullable Resource<Model> chainmailLeggings() {
            return get("models/item/chainmail_leggings.json");
        }

        @Override
        public @Nullable Resource<Model> charcoal() {
            return get("models/item/charcoal.json");
        }

        @Override
        public @Nullable Resource<Model> chest() {
            return get("models/item/chest.json");
        }

        @Override
        public @Nullable Resource<Model> chestMinecart() {
            return get("models/item/chest_minecart.json");
        }

        @Override
        public @Nullable Resource<Model> chicken() {
            return get("models/item/chicken.json");
        }

        @Override
        public @Nullable Resource<Model> clay() {
            return get("models/item/clay.json");
        }

        @Override
        public @Nullable Resource<Model> clayBall() {
            return get("models/item/clay_ball.json");
        }

        @Override
        public @Nullable Resource<Model> clock() {
            return get("models/item/clock.json");
        }

        @Override
        public @Nullable Resource<Model> coal() {
            return get("models/item/coal.json");
        }

        @Override
        public @Nullable Resource<Model> coalOre() {
            return get("models/item/coal_ore.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestone() {
            return get("models/item/cobblestone.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneSlab() {
            return get("models/item/cobblestone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> cobblestoneStairs() {
            return get("models/item/cobblestone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> cobweb() {
            return get("models/item/cobweb.json");
        }

        @Override
        public @Nullable Resource<Model> cocoaBeans() {
            return get("models/item/cocoa_beans.json");
        }

        @Override
        public @Nullable Resource<Model> cod() {
            return get("models/item/cod.json");
        }

        @Override
        public @Nullable Resource<Model> compass() {
            return get("models/item/compass.json");
        }

        @Override
        public @Nullable Resource<Model> cookedBeef() {
            return get("models/item/cooked_beef.json");
        }

        @Override
        public @Nullable Resource<Model> cookedChicken() {
            return get("models/item/cooked_chicken.json");
        }

        @Override
        public @Nullable Resource<Model> cookedCod() {
            return get("models/item/cooked_cod.json");
        }

        @Override
        public @Nullable Resource<Model> cookedPorkchop() {
            return get("models/item/cooked_porkchop.json");
        }

        @Override
        public @Nullable Resource<Model> cookie() {
            return get("models/item/cookie.json");
        }

        @Override
        public @Nullable Resource<Model> craftingTable() {
            return get("models/item/crafting_table.json");
        }

        @Override
        public @Nullable Resource<Model> cyanDye() {
            return get("models/item/cyan_dye.json");
        }

        @Override
        public @Nullable Resource<Model> cyanWool() {
            return get("models/item/cyan_wool.json");
        }

        @Override
        public @Nullable Resource<Model> dandelion() {
            return get("models/item/dandelion.json");
        }

        @Override
        public @Nullable Resource<Model> deadBush() {
            return get("models/item/dead_bush.json");
        }

        @Override
        public @Nullable Resource<Model> detectorRail() {
            return get("models/item/detector_rail.json");
        }

        @Override
        public @Nullable Resource<Model> diamond() {
            return get("models/item/diamond.json");
        }

        @Override
        public @Nullable Resource<Model> diamondAxe() {
            return get("models/item/diamond_axe.json");
        }

        @Override
        public @Nullable Resource<Model> diamondBlock() {
            return get("models/item/diamond_block.json");
        }

        @Override
        public @Nullable Resource<Model> diamondBoots() {
            return get("models/item/diamond_boots.json");
        }

        @Override
        public @Nullable Resource<Model> diamondChestplate() {
            return get("models/item/diamond_chestplate.json");
        }

        @Override
        public @Nullable Resource<Model> diamondHelmet() {
            return get("models/item/diamond_helmet.json");
        }

        @Override
        public @Nullable Resource<Model> diamondHoe() {
            return get("models/item/diamond_hoe.json");
        }

        @Override
        public @Nullable Resource<Model> diamondLeggings() {
            return get("models/item/diamond_leggings.json");
        }

        @Override
        public @Nullable Resource<Model> diamondOre() {
            return get("models/item/diamond_ore.json");
        }

        @Override
        public @Nullable Resource<Model> diamondPickaxe() {
            return get("models/item/diamond_pickaxe.json");
        }

        @Override
        public @Nullable Resource<Model> diamondShovel() {
            return get("models/item/diamond_shovel.json");
        }

        @Override
        public @Nullable Resource<Model> diamondSword() {
            return get("models/item/diamond_sword.json");
        }

        @Override
        public @Nullable Resource<Model> dirt() {
            return get("models/item/dirt.json");
        }

        @Override
        public @Nullable Resource<Model> dispenser() {
            return get("models/item/dispenser.json");
        }

        @Override
        public @Nullable Resource<Model> dragonEgg() {
            return get("models/item/dragon_egg.json");
        }

        @Override
        public @Nullable Resource<Model> egg() {
            return get("models/item/egg.json");
        }

        @Override
        public @Nullable Resource<Model> enchantingTable() {
            return get("models/item/enchanting_table.json");
        }

        @Override
        public @Nullable Resource<Model> endStone() {
            return get("models/item/end_stone.json");
        }

        @Override
        public @Nullable Resource<Model> enderEye() {
            return get("models/item/ender_eye.json");
        }

        @Override
        public @Nullable Resource<Model> enderPearl() {
            return get("models/item/ender_pearl.json");
        }

        @Override
        public @Nullable Resource<Model> farmland() {
            return get("models/item/farmland.json");
        }

        @Override
        public @Nullable Resource<Model> feather() {
            return get("models/item/feather.json");
        }

        @Override
        public @Nullable Resource<Model> fermentedSpiderEye() {
            return get("models/item/fermented_spider_eye.json");
        }

        @Override
        public @Nullable Resource<Model> fern() {
            return get("models/item/fern.json");
        }

        @Override
        public @Nullable Resource<Model> filledMap() {
            return get("models/item/filled_map.json");
        }

        @Override
        public @Nullable Resource<Model> fishingRod() {
            return get("models/item/fishing_rod.json");
        }

        @Override
        public @Nullable Resource<Model> flint() {
            return get("models/item/flint.json");
        }

        @Override
        public @Nullable Resource<Model> flintAndSteel() {
            return get("models/item/flint_and_steel.json");
        }

        @Override
        public @Nullable Resource<Model> furnace() {
            return get("models/item/furnace.json");
        }

        @Override
        public @Nullable Resource<Model> furnaceMinecart() {
            return get("models/item/furnace_minecart.json");
        }

        @Override
        public @Nullable Resource<Model> ghastTear() {
            return get("models/item/ghast_tear.json");
        }

        @Override
        public @Nullable Resource<Model> glass() {
            return get("models/item/glass.json");
        }

        @Override
        public @Nullable Resource<Model> glassBottle() {
            return get("models/item/glass_bottle.json");
        }

        @Override
        public @Nullable Resource<Model> glassPane() {
            return get("models/item/glass_pane.json");
        }

        @Override
        public @Nullable Resource<Model> glisteringMelonSlice() {
            return get("models/item/glistering_melon_slice.json");
        }

        @Override
        public @Nullable Resource<Model> glowstone() {
            return get("models/item/glowstone.json");
        }

        @Override
        public @Nullable Resource<Model> glowstoneDust() {
            return get("models/item/glowstone_dust.json");
        }

        @Override
        public @Nullable Resource<Model> goldBlock() {
            return get("models/item/gold_block.json");
        }

        @Override
        public @Nullable Resource<Model> goldIngot() {
            return get("models/item/gold_ingot.json");
        }

        @Override
        public @Nullable Resource<Model> goldNugget() {
            return get("models/item/gold_nugget.json");
        }

        @Override
        public @Nullable Resource<Model> goldOre() {
            return get("models/item/gold_ore.json");
        }

        @Override
        public @Nullable Resource<Model> goldenApple() {
            return get("models/item/golden_apple.json");
        }

        @Override
        public @Nullable Resource<Model> goldenAxe() {
            return get("models/item/golden_axe.json");
        }

        @Override
        public @Nullable Resource<Model> goldenBoots() {
            return get("models/item/golden_boots.json");
        }

        @Override
        public @Nullable Resource<Model> goldenChestplate() {
            return get("models/item/golden_chestplate.json");
        }

        @Override
        public @Nullable Resource<Model> goldenHelmet() {
            return get("models/item/golden_helmet.json");
        }

        @Override
        public @Nullable Resource<Model> goldenHoe() {
            return get("models/item/golden_hoe.json");
        }

        @Override
        public @Nullable Resource<Model> goldenLeggings() {
            return get("models/item/golden_leggings.json");
        }

        @Override
        public @Nullable Resource<Model> goldenPickaxe() {
            return get("models/item/golden_pickaxe.json");
        }

        @Override
        public @Nullable Resource<Model> goldenShovel() {
            return get("models/item/golden_shovel.json");
        }

        @Override
        public @Nullable Resource<Model> goldenSword() {
            return get("models/item/golden_sword.json");
        }

        @Override
        public @Nullable Resource<Model> grassBlock() {
            return get("models/item/grass_block.json");
        }

        @Override
        public @Nullable Resource<Model> gravel() {
            return get("models/item/gravel.json");
        }

        @Override
        public @Nullable Resource<Model> grayDye() {
            return get("models/item/gray_dye.json");
        }

        @Override
        public @Nullable Resource<Model> grayWool() {
            return get("models/item/gray_wool.json");
        }

        @Override
        public @Nullable Resource<Model> greenDye() {
            return get("models/item/green_dye.json");
        }

        @Override
        public @Nullable Resource<Model> greenWool() {
            return get("models/item/green_wool.json");
        }

        @Override
        public @Nullable Resource<Model> gunpowder() {
            return get("models/item/gunpowder.json");
        }

        @Override
        public @Nullable Resource<Model> ice() {
            return get("models/item/ice.json");
        }

        @Override
        public @Nullable Resource<Model> inkSac() {
            return get("models/item/ink_sac.json");
        }

        @Override
        public @Nullable Resource<Model> ironAxe() {
            return get("models/item/iron_axe.json");
        }

        @Override
        public @Nullable Resource<Model> ironBars() {
            return get("models/item/iron_bars.json");
        }

        @Override
        public @Nullable Resource<Model> ironBlock() {
            return get("models/item/iron_block.json");
        }

        @Override
        public @Nullable Resource<Model> ironBoots() {
            return get("models/item/iron_boots.json");
        }

        @Override
        public @Nullable Resource<Model> ironChestplate() {
            return get("models/item/iron_chestplate.json");
        }

        @Override
        public @Nullable Resource<Model> ironDoor() {
            return get("models/item/iron_door.json");
        }

        @Override
        public @Nullable Resource<Model> ironHelmet() {
            return get("models/item/iron_helmet.json");
        }

        @Override
        public @Nullable Resource<Model> ironHoe() {
            return get("models/item/iron_hoe.json");
        }

        @Override
        public @Nullable Resource<Model> ironIngot() {
            return get("models/item/iron_ingot.json");
        }

        @Override
        public @Nullable Resource<Model> ironLeggings() {
            return get("models/item/iron_leggings.json");
        }

        @Override
        public @Nullable Resource<Model> ironOre() {
            return get("models/item/iron_ore.json");
        }

        @Override
        public @Nullable Resource<Model> ironPickaxe() {
            return get("models/item/iron_pickaxe.json");
        }

        @Override
        public @Nullable Resource<Model> ironShovel() {
            return get("models/item/iron_shovel.json");
        }

        @Override
        public @Nullable Resource<Model> ironSword() {
            return get("models/item/iron_sword.json");
        }

        @Override
        public @Nullable Resource<Model> jackOLantern() {
            return get("models/item/jack_o_lantern.json");
        }

        @Override
        public @Nullable Resource<Model> jukebox() {
            return get("models/item/jukebox.json");
        }

        @Override
        public @Nullable Resource<Model> ladder() {
            return get("models/item/ladder.json");
        }

        @Override
        public @Nullable Resource<Model> lapisBlock() {
            return get("models/item/lapis_block.json");
        }

        @Override
        public @Nullable Resource<Model> lapisLazuli() {
            return get("models/item/lapis_lazuli.json");
        }

        @Override
        public @Nullable Resource<Model> lapisOre() {
            return get("models/item/lapis_ore.json");
        }

        @Override
        public @Nullable Resource<Model> lavaBucket() {
            return get("models/item/lava_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> leather() {
            return get("models/item/leather.json");
        }

        @Override
        public @Nullable Resource<Model> leatherBoots() {
            return get("models/item/leather_boots.json");
        }

        @Override
        public @Nullable Resource<Model> leatherChestplate() {
            return get("models/item/leather_chestplate.json");
        }

        @Override
        public @Nullable Resource<Model> leatherHelmet() {
            return get("models/item/leather_helmet.json");
        }

        @Override
        public @Nullable Resource<Model> leatherLeggings() {
            return get("models/item/leather_leggings.json");
        }

        @Override
        public @Nullable Resource<Model> lever() {
            return get("models/item/lever.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueDye() {
            return get("models/item/light_blue_dye.json");
        }

        @Override
        public @Nullable Resource<Model> lightBlueWool() {
            return get("models/item/light_blue_wool.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayDye() {
            return get("models/item/light_gray_dye.json");
        }

        @Override
        public @Nullable Resource<Model> lightGrayWool() {
            return get("models/item/light_gray_wool.json");
        }

        @Override
        public @Nullable Resource<Model> lilyPad() {
            return get("models/item/lily_pad.json");
        }

        @Override
        public @Nullable Resource<Model> limeDye() {
            return get("models/item/lime_dye.json");
        }

        @Override
        public @Nullable Resource<Model> limeWool() {
            return get("models/item/lime_wool.json");
        }

        @Override
        public @Nullable Resource<Model> magentaDye() {
            return get("models/item/magenta_dye.json");
        }

        @Override
        public @Nullable Resource<Model> magentaWool() {
            return get("models/item/magenta_wool.json");
        }

        @Override
        public @Nullable Resource<Model> magmaCream() {
            return get("models/item/magma_cream.json");
        }

        @Override
        public @Nullable Resource<Model> melon() {
            return get("models/item/melon.json");
        }

        @Override
        public @Nullable Resource<Model> melonSeeds() {
            return get("models/item/melon_seeds.json");
        }

        @Override
        public @Nullable Resource<Model> melonSlice() {
            return get("models/item/melon_slice.json");
        }

        @Override
        public @Nullable Resource<Model> milkBucket() {
            return get("models/item/milk_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> minecart() {
            return get("models/item/minecart.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestone() {
            return get("models/item/mossy_cobblestone.json");
        }

        @Override
        public @Nullable Resource<Model> mushroomStew() {
            return get("models/item/mushroom_stew.json");
        }

        @Override
        public @Nullable Resource<Model> musicDisc11() {
            return get("models/item/music_disc_11.json");
        }

        @Override
        public @Nullable Resource<Model> musicDisc13() {
            return get("models/item/music_disc_13.json");
        }

        @Override
        public @Nullable Resource<Model> musicDiscBlocks() {
            return get("models/item/music_disc_blocks.json");
        }

        @Override
        public @Nullable Resource<Model> musicDiscCat() {
            return get("models/item/music_disc_cat.json");
        }

        @Override
        public @Nullable Resource<Model> musicDiscChirp() {
            return get("models/item/music_disc_chirp.json");
        }

        @Override
        public @Nullable Resource<Model> musicDiscFar() {
            return get("models/item/music_disc_far.json");
        }

        @Override
        public @Nullable Resource<Model> musicDiscMall() {
            return get("models/item/music_disc_mall.json");
        }

        @Override
        public @Nullable Resource<Model> musicDiscMellohi() {
            return get("models/item/music_disc_mellohi.json");
        }

        @Override
        public @Nullable Resource<Model> musicDiscStal() {
            return get("models/item/music_disc_stal.json");
        }

        @Override
        public @Nullable Resource<Model> musicDiscStrad() {
            return get("models/item/music_disc_strad.json");
        }

        @Override
        public @Nullable Resource<Model> musicDiscWard() {
            return get("models/item/music_disc_ward.json");
        }

        @Override
        public @Nullable Resource<Model> mycelium() {
            return get("models/item/mycelium.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickFence() {
            return get("models/item/nether_brick_fence.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickStairs() {
            return get("models/item/nether_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> netherBricks() {
            return get("models/item/nether_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> netherWart() {
            return get("models/item/nether_wart.json");
        }

        @Override
        public @Nullable Resource<Model> netherrack() {
            return get("models/item/netherrack.json");
        }

        @Override
        public @Nullable Resource<Model> noteBlock() {
            return get("models/item/note_block.json");
        }

        @Override
        public @Nullable Resource<Model> oakBoat() {
            return get("models/item/oak_boat.json");
        }

        @Override
        public @Nullable Resource<Model> oakDoor() {
            return get("models/item/oak_door.json");
        }

        @Override
        public @Nullable Resource<Model> oakFence() {
            return get("models/item/oak_fence.json");
        }

        @Override
        public @Nullable Resource<Model> oakFenceGate() {
            return get("models/item/oak_fence_gate.json");
        }

        @Override
        public @Nullable Resource<Model> oakLeaves() {
            return get("models/item/oak_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> oakLog() {
            return get("models/item/oak_log.json");
        }

        @Override
        public @Nullable Resource<Model> oakPlanks() {
            return get("models/item/oak_planks.json");
        }

        @Override
        public @Nullable Resource<Model> oakPressurePlate() {
            return get("models/item/oak_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> oakSapling() {
            return get("models/item/oak_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> oakSign() {
            return get("models/item/oak_sign.json");
        }

        @Override
        public @Nullable Resource<Model> oakStairs() {
            return get("models/item/oak_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> oakTrapdoor() {
            return get("models/item/oak_trapdoor.json");
        }

        @Override
        public @Nullable Resource<Model> obsidian() {
            return get("models/item/obsidian.json");
        }

        @Override
        public @Nullable Resource<Model> orangeDye() {
            return get("models/item/orange_dye.json");
        }

        @Override
        public @Nullable Resource<Model> orangeWool() {
            return get("models/item/orange_wool.json");
        }

        @Override
        public @Nullable Resource<Model> painting() {
            return get("models/item/painting.json");
        }

        @Override
        public @Nullable Resource<Model> paper() {
            return get("models/item/paper.json");
        }

        @Override
        public @Nullable Resource<Model> petrifiedOakSlab() {
            return get("models/item/petrified_oak_slab.json");
        }

        @Override
        public @Nullable Resource<Model> pinkDye() {
            return get("models/item/pink_dye.json");
        }

        @Override
        public @Nullable Resource<Model> pinkWool() {
            return get("models/item/pink_wool.json");
        }

        @Override
        public @Nullable Resource<Model> piston() {
            return get("models/item/piston.json");
        }

        @Override
        public @Nullable Resource<Model> poppy() {
            return get("models/item/poppy.json");
        }

        @Override
        public @Nullable Resource<Model> porkchop() {
            return get("models/item/porkchop.json");
        }

        @Override
        public @Nullable Resource<Model> potion() {
            return get("models/item/potion.json");
        }

        @Override
        public @Nullable Resource<Model> poweredRail() {
            return get("models/item/powered_rail.json");
        }

        @Override
        public @Nullable Resource<Model> pumpkinSeeds() {
            return get("models/item/pumpkin_seeds.json");
        }

        @Override
        public @Nullable Resource<Model> purpleDye() {
            return get("models/item/purple_dye.json");
        }

        @Override
        public @Nullable Resource<Model> purpleWool() {
            return get("models/item/purple_wool.json");
        }

        @Override
        public @Nullable Resource<Model> rail() {
            return get("models/item/rail.json");
        }

        @Override
        public @Nullable Resource<Model> redBed() {
            return get("models/item/red_bed.json");
        }

        @Override
        public @Nullable Resource<Model> redDye() {
            return get("models/item/red_dye.json");
        }

        @Override
        public @Nullable Resource<Model> redMushroom() {
            return get("models/item/red_mushroom.json");
        }

        @Override
        public @Nullable Resource<Model> redMushroomBlock() {
            return get("models/item/red_mushroom_block.json");
        }

        @Override
        public @Nullable Resource<Model> redWool() {
            return get("models/item/red_wool.json");
        }

        @Override
        public @Nullable Resource<Model> redstone() {
            return get("models/item/redstone.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneOre() {
            return get("models/item/redstone_ore.json");
        }

        @Override
        public @Nullable Resource<Model> redstoneTorch() {
            return get("models/item/redstone_torch.json");
        }

        @Override
        public @Nullable Resource<Model> repeater() {
            return get("models/item/repeater.json");
        }

        @Override
        public @Nullable Resource<Model> rottenFlesh() {
            return get("models/item/rotten_flesh.json");
        }

        @Override
        public @Nullable Resource<Model> saddle() {
            return get("models/item/saddle.json");
        }

        @Override
        public @Nullable Resource<Model> sand() {
            return get("models/item/sand.json");
        }

        @Override
        public @Nullable Resource<Model> sandstone() {
            return get("models/item/sandstone.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneSlab() {
            return get("models/item/sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> shears() {
            return get("models/item/shears.json");
        }

        @Override
        public @Nullable Resource<Model> shortGrass() {
            return get("models/item/short_grass.json");
        }

        @Override
        public @Nullable Resource<Model> slimeBall() {
            return get("models/item/slime_ball.json");
        }

        @Override
        public @Nullable Resource<Model> smoothStoneSlab() {
            return get("models/item/smooth_stone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> snow() {
            return get("models/item/snow.json");
        }

        @Override
        public @Nullable Resource<Model> snowBlock() {
            return get("models/item/snow_block.json");
        }

        @Override
        public @Nullable Resource<Model> snowball() {
            return get("models/item/snowball.json");
        }

        @Override
        public @Nullable Resource<Model> soulSand() {
            return get("models/item/soul_sand.json");
        }

        @Override
        public @Nullable Resource<Model> spawner() {
            return get("models/item/spawner.json");
        }

        @Override
        public @Nullable Resource<Model> spiderEye() {
            return get("models/item/spider_eye.json");
        }

        @Override
        public @Nullable Resource<Model> sponge() {
            return get("models/item/sponge.json");
        }

        @Override
        public @Nullable Resource<Model> stick() {
            return get("models/item/stick.json");
        }

        @Override
        public @Nullable Resource<Model> stickyPiston() {
            return get("models/item/sticky_piston.json");
        }

        @Override
        public @Nullable Resource<Model> stone() {
            return get("models/item/stone.json");
        }

        @Override
        public @Nullable Resource<Model> stoneAxe() {
            return get("models/item/stone_axe.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickSlab() {
            return get("models/item/stone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickStairs() {
            return get("models/item/stone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBricks() {
            return get("models/item/stone_bricks.json");
        }

        @Override
        public @Nullable Resource<Model> stoneButton() {
            return get("models/item/stone_button.json");
        }

        @Override
        public @Nullable Resource<Model> stoneHoe() {
            return get("models/item/stone_hoe.json");
        }

        @Override
        public @Nullable Resource<Model> stonePickaxe() {
            return get("models/item/stone_pickaxe.json");
        }

        @Override
        public @Nullable Resource<Model> stonePressurePlate() {
            return get("models/item/stone_pressure_plate.json");
        }

        @Override
        public @Nullable Resource<Model> stoneShovel() {
            return get("models/item/stone_shovel.json");
        }

        @Override
        public @Nullable Resource<Model> stoneSword() {
            return get("models/item/stone_sword.json");
        }

        @Override
        public @Nullable Resource<Model> string() {
            return get("models/item/string.json");
        }

        @Override
        public @Nullable Resource<Model> sugar() {
            return get("models/item/sugar.json");
        }

        @Override
        public @Nullable Resource<Model> sugarCane() {
            return get("models/item/sugar_cane.json");
        }

        @Override
        public @Nullable Resource<Model> tnt() {
            return get("models/item/tnt.json");
        }

        @Override
        public @Nullable Resource<Model> torch() {
            return get("models/item/torch.json");
        }

        @Override
        public @Nullable Resource<Model> vine() {
            return get("models/item/vine.json");
        }

        @Override
        public @Nullable Resource<Model> waterBucket() {
            return get("models/item/water_bucket.json");
        }

        @Override
        public @Nullable Resource<Model> wheat() {
            return get("models/item/wheat.json");
        }

        @Override
        public @Nullable Resource<Model> wheatSeeds() {
            return get("models/item/wheat_seeds.json");
        }

        @Override
        public @Nullable Resource<Model> whiteWool() {
            return get("models/item/white_wool.json");
        }

        @Override
        public @Nullable Resource<Model> woodenAxe() {
            return get("models/item/wooden_axe.json");
        }

        @Override
        public @Nullable Resource<Model> woodenHoe() {
            return get("models/item/wooden_hoe.json");
        }

        @Override
        public @Nullable Resource<Model> woodenPickaxe() {
            return get("models/item/wooden_pickaxe.json");
        }

        @Override
        public @Nullable Resource<Model> woodenShovel() {
            return get("models/item/wooden_shovel.json");
        }

        @Override
        public @Nullable Resource<Model> woodenSword() {
            return get("models/item/wooden_sword.json");
        }

        @Override
        public @Nullable Resource<Model> yellowDye() {
            return get("models/item/yellow_dye.json");
        }

        @Override
        public @Nullable Resource<Model> yellowWool() {
            return get("models/item/yellow_wool.json");
        }

        protected @Nullable Resource<Model> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.MODEL, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class FontsImpl implements Fonts {

        protected final @NotNull NexoMinecraft nexo;

        public FontsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Font> alt() {
            return get("font/alt.json");
        }

        @Override
        public @Nullable Resource<Font> standard() {
            return get("font/default.json");
        }

        protected @Nullable Resource<Font> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.FONT, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class LanguagesImpl implements Languages {

        protected final @NotNull NexoMinecraft nexo;

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Language> enUs() {
            return get("lang/en_us.json");
        }

        @Override
        public @Nullable Resource<Language> statsUs() {
            return null;
        }

        protected @Nullable Resource<Language> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.LANGUAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class BlockTagsImpl implements BlockTags {

    }

    static class ItemTagsImpl implements ItemTags {

    }

    static class FluidTagsImpl implements FluidTags {

    }

    static class EntityTagsImpl implements EntityTags {

    }

    static class RecipeTagsImpl implements RecipeTags {

    }

    static class BiomeTagsImpl implements BiomeTags {

    }

    static class StructureTagsImpl implements StructureTags {

    }

    static class BlockShapesImpl implements BlockShapes {

        protected final @NotNull NexoMinecraft nexo;

        public BlockShapesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.BlockShape> collision() {
            return this.nexo.createKey("minecraft", "collision");
        }

        @Override
        public @NotNull Key<Key.BlockShape> occlusion() {
            return this.nexo.createKey("minecraft", "occlusion");
        }

        @Override
        public @NotNull Key<Key.BlockShape> outline() {
            return this.nexo.createKey("minecraft", "outline");
        }

    }

    static class BlockSoundsImpl implements BlockSounds {

        protected final @NotNull NexoMinecraft nexo;

        public BlockSoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.BlockSound> breakSound() {
            return this.nexo.createKey("minecraft", "break");
        }

        @Override
        public @NotNull Key<Key.BlockSound> step() {
            return this.nexo.createKey("minecraft", "step");
        }

    }

    static class BlockColorsImpl implements BlockColors {

        protected final @NotNull NexoMinecraft nexo;

        public BlockColorsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.BlockColor> map() {
            return this.nexo.createKey("minecraft", "map");
        }

    }

    static class BlockMobilitiesImpl implements BlockMobilities {

        protected final @NotNull NexoMinecraft nexo;

        public BlockMobilitiesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.BlockMobility> block() {
            return this.nexo.createKey("minecraft", "block");
        }

        @Override
        public @NotNull Key<Key.BlockMobility> destroy() {
            return this.nexo.createKey("minecraft", "destroy");
        }

        @Override
        public @NotNull Key<Key.BlockMobility> normal() {
            return this.nexo.createKey("minecraft", "normal");
        }

    }

    static class ItemRaritiesImpl implements ItemRarities {

        protected final @NotNull NexoMinecraft nexo;

        public ItemRaritiesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.ItemRarity> common() {
            return this.nexo.createKey("minecraft", "common");
        }

        @Override
        public @NotNull Key<Key.ItemRarity> epic() {
            return this.nexo.createKey("minecraft", "epic");
        }

        @Override
        public @NotNull Key<Key.ItemRarity> rare() {
            return this.nexo.createKey("minecraft", "rare");
        }

        @Override
        public @NotNull Key<Key.ItemRarity> uncommon() {
            return this.nexo.createKey("minecraft", "uncommon");
        }

    }

    static class FluidSoundsImpl implements FluidSounds {

        protected final @NotNull NexoMinecraft nexo;

        public FluidSoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.FluidSound> vaporize() {
            return this.nexo.createKey("minecraft", "vaporize");
        }

    }

    static class SoundChannelsImpl implements SoundChannels {

        protected final @NotNull NexoMinecraft nexo;

        public SoundChannelsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.SoundChannel> music() {
            return this.nexo.createKey("minecraft", "music");
        }

        @Override
        public @NotNull Key<Key.SoundChannel> sound() {
            return this.nexo.createKey("minecraft", "master");
        }

    }

    static class BiomeColorsImpl implements BiomeColors {

        protected final @NotNull NexoMinecraft nexo;

        public BiomeColorsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.BiomeColor> fog() {
            return this.nexo.createKey("minecraft", "fog");
        }

        @Override
        public @NotNull Key<Key.BiomeColor> foliage() {
            return this.nexo.createKey("minecraft", "foliage");
        }

        @Override
        public @NotNull Key<Key.BiomeColor> grass() {
            return this.nexo.createKey("minecraft", "grass");
        }

        @Override
        public @NotNull Key<Key.BiomeColor> sky() {
            return this.nexo.createKey("minecraft", "sky");
        }

        @Override
        public @NotNull Key<Key.BiomeColor> water() {
            return this.nexo.createKey("minecraft", "water");
        }

    }

    static class BiomeSoundsImpl implements BiomeSounds {

        protected final @NotNull NexoMinecraft nexo;

        public BiomeSoundsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

    }

    static class BiomePrecipitationsImpl implements BiomePrecipitations {

        protected final @NotNull NexoMinecraft nexo;

        public BiomePrecipitationsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.BiomePrecipitation> none() {
            return this.nexo.createKey("minecraft", "none");
        }

        @Override
        public @NotNull Key<Key.BiomePrecipitation> rain() {
            return this.nexo.createKey("minecraft", "rain");
        }

        @Override
        public @NotNull Key<Key.BiomePrecipitation> snow() {
            return this.nexo.createKey("minecraft", "snow");
        }

    }

    static class SpawnCategoriesImpl implements SpawnCategories {

        protected final @NotNull NexoMinecraft nexo;

        public SpawnCategoriesImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> creature() {
            return this.nexo.createKey("minecraft", "creature");
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> monster() {
            return this.nexo.createKey("minecraft", "monster");
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> waterCreature() {
            return this.nexo.createKey("minecraft", "water_creature");
        }

    }

    static class RenderLayersImpl implements RenderLayers {

        protected final @NotNull NexoMinecraft nexo;

        public RenderLayersImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.RenderLayer> cutout() {
            return this.nexo.createKey("minecraft", "cutout");
        }

        @Override
        public @NotNull Key<Key.RenderLayer> translucent() {
            return this.nexo.createKey("minecraft", "translucent");
        }

    }

    static class ModelTransformsImpl implements ModelTransforms {

        protected final @NotNull NexoMinecraft nexo;

        public ModelTransformsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.ModelTransform> firstperson() {
            return this.nexo.createKey("minecraft", "firstperson_righthand");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> ground() {
            return this.nexo.createKey("minecraft", "ground");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> gui() {
            return this.nexo.createKey("minecraft", "gui");
        }

        @Override
        public @NotNull Key<Key.ModelTransform> thirdperson() {
            return this.nexo.createKey("minecraft", "thirdperson_righthand");
        }

    }

    static class ModelLightsImpl implements ModelLights {

        protected final @NotNull NexoMinecraft nexo;

        public ModelLightsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.ModelLight> block() {
            return this.nexo.createKey("minecraft", "block");
        }

        @Override
        public @NotNull Key<Key.ModelLight> gui() {
            return this.nexo.createKey("minecraft", "gui");
        }

    }

    static class LightLayersImpl implements LightLayers {

        protected final @NotNull NexoMinecraft nexo;

        public LightLayersImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.LightLayer> block() {
            return this.nexo.createKey("minecraft", "block");
        }

        @Override
        public @NotNull Key<Key.LightLayer> sky() {
            return this.nexo.createKey("minecraft", "sky");
        }

    }

    static class SignalsImpl implements Signals {

        protected final @NotNull NexoMinecraft nexo;

        public SignalsImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Key<Key.Signal> redstoneStrong() {
            return this.nexo.createKey("minecraft", "redstone_strong");
        }

        @Override
        public @NotNull Key<Key.Signal> redstoneWeak() {
            return this.nexo.createKey("minecraft", "redstone_weak");
        }

    }

    static class ColorsDyeImpl implements ColorsDye {

        @Override
        public @Nullable Color black() {
            return MinecraftColors.resolve("dye/black");
        }

        @Override
        public @Nullable Color blue() {
            return MinecraftColors.resolve("dye/blue");
        }

        @Override
        public @Nullable Color brown() {
            return MinecraftColors.resolve("dye/brown");
        }

        @Override
        public @Nullable Color cyan() {
            return MinecraftColors.resolve("dye/cyan");
        }

        @Override
        public @Nullable Color gray() {
            return MinecraftColors.resolve("dye/gray");
        }

        @Override
        public @Nullable Color green() {
            return MinecraftColors.resolve("dye/green");
        }

        @Override
        public @Nullable Color lightBlue() {
            return MinecraftColors.resolve("dye/light_blue");
        }

        @Override
        public @Nullable Color lime() {
            return MinecraftColors.resolve("dye/lime");
        }

        @Override
        public @Nullable Color magenta() {
            return MinecraftColors.resolve("dye/magenta");
        }

        @Override
        public @Nullable Color orange() {
            return MinecraftColors.resolve("dye/orange");
        }

        @Override
        public @Nullable Color pink() {
            return MinecraftColors.resolve("dye/pink");
        }

        @Override
        public @Nullable Color purple() {
            return MinecraftColors.resolve("dye/purple");
        }

        @Override
        public @Nullable Color red() {
            return MinecraftColors.resolve("dye/red");
        }

        @Override
        public @Nullable Color silver() {
            return MinecraftColors.resolve("dye/light_gray");
        }

        @Override
        public @Nullable Color white() {
            return MinecraftColors.resolve("dye/white");
        }

        @Override
        public @Nullable Color yellow() {
            return MinecraftColors.resolve("dye/yellow");
        }

    }

    static class ColorsMapImpl implements ColorsMap {

        @Override
        public @Nullable Color clayColor() {
            return MinecraftColors.resolve("map/clay");
        }

        @Override
        public @Nullable Color clothColor() {
            return MinecraftColors.resolve("map/wool");
        }

        @Override
        public @Nullable Color dirtColor() {
            return MinecraftColors.resolve("map/dirt");
        }

        @Override
        public @Nullable Color foliageColor() {
            return MinecraftColors.resolve("map/plant");
        }

        @Override
        public @Nullable Color grassColor() {
            return MinecraftColors.resolve("map/grass");
        }

        @Override
        public @Nullable Color iceColor() {
            return MinecraftColors.resolve("map/ice");
        }

        @Override
        public @Nullable Color ironColor() {
            return MinecraftColors.resolve("map/metal");
        }

        @Override
        public @Nullable Color sandColor() {
            return MinecraftColors.resolve("map/sand");
        }

        @Override
        public @Nullable Color snowColor() {
            return MinecraftColors.resolve("map/snow");
        }

        @Override
        public @Nullable Color stoneColor() {
            return MinecraftColors.resolve("map/stone");
        }

        @Override
        public @Nullable Color tntColor() {
            return MinecraftColors.resolve("map/fire");
        }

        @Override
        public @Nullable Color waterColor() {
            return MinecraftColors.resolve("map/water");
        }

        @Override
        public @Nullable Color woodColor() {
            return MinecraftColors.resolve("map/wood");
        }

    }

    static class ColorsTextImpl implements ColorsText {

        @Override
        public @Nullable Color aqua() {
            return MinecraftColors.resolve("text/aqua");
        }

        @Override
        public @Nullable Color black() {
            return MinecraftColors.resolve("text/black");
        }

        @Override
        public @Nullable Color blue() {
            return MinecraftColors.resolve("text/blue");
        }

        @Override
        public @Nullable Color darkAqua() {
            return MinecraftColors.resolve("text/dark_aqua");
        }

        @Override
        public @Nullable Color darkBlue() {
            return MinecraftColors.resolve("text/dark_blue");
        }

        @Override
        public @Nullable Color darkGray() {
            return MinecraftColors.resolve("text/dark_gray");
        }

        @Override
        public @Nullable Color darkGreen() {
            return MinecraftColors.resolve("text/dark_green");
        }

        @Override
        public @Nullable Color darkPurple() {
            return MinecraftColors.resolve("text/dark_purple");
        }

        @Override
        public @Nullable Color darkRed() {
            return MinecraftColors.resolve("text/dark_red");
        }

        @Override
        public @Nullable Color gold() {
            return MinecraftColors.resolve("text/gold");
        }

        @Override
        public @Nullable Color gray() {
            return MinecraftColors.resolve("text/gray");
        }

        @Override
        public @Nullable Color green() {
            return MinecraftColors.resolve("text/green");
        }

        @Override
        public @Nullable Color lightPurple() {
            return MinecraftColors.resolve("text/light_purple");
        }

        @Override
        public @Nullable Color red() {
            return MinecraftColors.resolve("text/red");
        }

        @Override
        public @Nullable Color white() {
            return MinecraftColors.resolve("text/white");
        }

        @Override
        public @Nullable Color yellow() {
            return MinecraftColors.resolve("text/yellow");
        }

    }

}
