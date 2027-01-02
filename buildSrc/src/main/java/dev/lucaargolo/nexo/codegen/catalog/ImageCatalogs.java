package dev.lucaargolo.nexo.codegen.catalog;

import dev.lucaargolo.nexo.codegen.source.MinecraftNaming;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public final class ImageCatalogs {

    private static final String PRE_1_6_KEY = MinecraftNaming.versionSortKey("1.6");

    private static final Map<String, String> PRE_1_6_IMAGES = Map.ofEntries(
            // armor/
            Map.entry("armor/chain_1", "models/armor/chainmail_layer_1"),
            Map.entry("armor/chain_2", "models/armor/chainmail_layer_2"),
            Map.entry("armor/cloth_1", "models/armor/leather_layer_1"),
            Map.entry("armor/cloth_2", "models/armor/leather_layer_2"),
            Map.entry("armor/cloth_1_b", "models/armor/leather_layer_1_overlay"),
            Map.entry("armor/cloth_2_b", "models/armor/leather_layer_2_overlay"),
            Map.entry("armor/diamond_1", "models/armor/diamond_layer_1"),
            Map.entry("armor/diamond_2", "models/armor/diamond_layer_2"),
            Map.entry("armor/gold_1", "models/armor/gold_layer_1"),
            Map.entry("armor/gold_2", "models/armor/gold_layer_2"),
            Map.entry("armor/iron_1", "models/armor/iron_layer_1"),
            Map.entry("armor/iron_2", "models/armor/iron_layer_2"),
            Map.entry("armor/power", "entity/creeper/creeper_armor"),
            Map.entry("armor/witherarmor", "entity/wither/wither_armor"),
            // font/
            Map.entry("font/alternate", "font/ascii_sga"),
            Map.entry("font/default", "font/ascii"),
            // gui/
            Map.entry("gui/alchemy", "gui/container/brewing_stand"),
            Map.entry("gui/background", "gui/menu_background"),
            Map.entry("gui/beacon", "gui/container/beacon"),
            Map.entry("gui/book", "gui/book"),
            Map.entry("gui/container", "gui/container/generic_54"),
            Map.entry("gui/crafting", "gui/container/crafting_table"),
            Map.entry("gui/enchant", "gui/container/enchanting_table"),
            Map.entry("gui/furnace", "gui/container/furnace"),
            Map.entry("gui/hopper", "gui/container/hopper"),
            Map.entry("gui/inventory", "gui/container/inventory"),
            Map.entry("gui/repair", "gui/container/anvil"),
            Map.entry("gui/trading", "gui/container/villager"),
            Map.entry("gui/trap", "gui/container/dispenser"),
            Map.entry("gui/unknown_pack", "misc/unknown_pack"),
            // item/ (in pre-1.6 these were 3D entity/block-entity textures, NOT 2D item icons!)
            Map.entry("item/arrows", "entity/projectiles/arrow"),
            Map.entry("item/boat", "entity/boat/oak"),
            Map.entry("item/book", "entity/enchanting_table_book"),
            Map.entry("item/cart", "entity/minecart"),
            Map.entry("item/chest", "entity/chest/normal"),
            Map.entry("item/enderchest", "entity/chest/ender"),
            Map.entry("item/chests/trap_small", "entity/chest/trapped"),
            Map.entry("item/sign", "entity/signs/oak"),
            Map.entry("item/skis", "entity/chest/christmas"),
            Map.entry("item/xmaschest", "entity/chest/christmas"),
            Map.entry("item/xporb", "entity/experience_orb"),
            // misc/
            Map.entry("misc/beacon", "entity/beacon_beam"),
            Map.entry("misc/beam", "entity/beacon_beam"),
            Map.entry("misc/foliagecolor", "colormap/foliage"),
            Map.entry("misc/glint", "misc/enchanted_glint_item"),
            Map.entry("misc/grasscolor", "colormap/grass"),
            Map.entry("misc/mapbg", "map/map_background"),
            Map.entry("misc/mapicons", "map/map_decorations"),
            Map.entry("misc/particlefield", "entity/end_portal"),
            Map.entry("misc/pumpkinblur", "misc/pumpkinblur"),
            Map.entry("misc/shadow", "misc/shadow"),
            Map.entry("misc/tunnel", "environment/end_sky"),
            Map.entry("misc/vignette", "misc/vignette"),
            Map.entry("misc/water", "misc/underwater"),
            // mob/
            Map.entry("mob/bat", "entity/bat"),
            Map.entry("mob/cavespider", "entity/spider/cave_spider"),
            Map.entry("mob/char", "entity/player/wide/steve"),
            Map.entry("mob/chicken", "entity/chicken"),
            Map.entry("mob/cow", "entity/cow/cow"),
            Map.entry("mob/creeper", "entity/creeper/creeper"),
            Map.entry("mob/enderdragon/beam", "entity/end_crystal/end_crystal_beam"),
            Map.entry("mob/enderdragon/crystal", "entity/end_crystal/end_crystal"),
            Map.entry("mob/enderdragon/ender", "entity/enderdragon/dragon"),
            Map.entry("mob/enderdragon/ender_eyes", "entity/enderdragon/dragon_eyes"),
            Map.entry("mob/enderdragon/shuffle", "entity/enderdragon/dragon_exploding"),
            Map.entry("mob/enderman", "entity/enderman/enderman"),
            Map.entry("mob/enderman_eyes", "entity/enderman/enderman_eyes"),
            Map.entry("mob/fire", "entity/blaze"),
            Map.entry("mob/ghast", "entity/ghast/ghast"),
            Map.entry("mob/ghast_fire", "entity/ghast/ghast_shooting"),
            Map.entry("mob/lava", "entity/slime/magmacube"),
            Map.entry("mob/ozelot", "entity/cat/ocelot"),
            Map.entry("mob/cat_black", "entity/cat/all_black"),
            Map.entry("mob/cat_red", "entity/cat/red"),
            Map.entry("mob/cat_siamese", "entity/cat/siamese"),
            Map.entry("mob/pig", "entity/pig/pig"),
            Map.entry("mob/pigzombie", "entity/piglin/zombified_piglin"),
            Map.entry("mob/redcow", "entity/cow/red_mooshroom"),
            Map.entry("mob/saddle", "entity/pig/pig_saddle"),
            Map.entry("mob/sheep", "entity/sheep/sheep"),
            Map.entry("mob/sheep_fur", "entity/sheep/sheep_fur"),
            Map.entry("mob/silverfish", "entity/silverfish"),
            Map.entry("mob/skeleton", "entity/skeleton/skeleton"),
            Map.entry("mob/skeleton_wither", "entity/skeleton/wither_skeleton"),
            Map.entry("mob/slime", "entity/slime/slime"),
            Map.entry("mob/snowman", "entity/snow_golem"),
            Map.entry("mob/spider", "entity/spider/spider"),
            Map.entry("mob/spider_eyes", "entity/spider_eyes"),
            Map.entry("mob/squid", "entity/squid/squid"),
            Map.entry("mob/villager", "entity/villager/villager"),
            Map.entry("mob/villager/butcher", "entity/villager/profession/butcher"),
            Map.entry("mob/villager/farmer", "entity/villager/profession/farmer"),
            Map.entry("mob/villager/librarian", "entity/villager/profession/librarian"),
            Map.entry("mob/villager/priest", "entity/villager/profession/cleric"),
            Map.entry("mob/villager/smith", "entity/villager/profession/weaponsmith"),
            Map.entry("mob/villager/villager", "entity/villager/villager"),
            Map.entry("mob/villager/witch", "entity/witch"),
            Map.entry("mob/villager_golem", "entity/iron_golem/iron_golem"),
            Map.entry("mob/witch", "entity/witch"),
            Map.entry("mob/wither", "entity/wither/wither"),
            Map.entry("mob/wither_invul", "entity/wither/wither_invulnerable"),
            Map.entry("mob/wolf", "entity/wolf/wolf"),
            Map.entry("mob/wolf_angry", "entity/wolf/wolf_angry"),
            Map.entry("mob/wolf_collar", "entity/wolf/wolf_collar"),
            Map.entry("mob/wolf_tame", "entity/wolf/wolf_tame"),
            Map.entry("mob/zombie", "entity/zombie/zombie"),
            Map.entry("mob/zombie_villager", "entity/zombie_villager/zombie_villager"),
            // terrain/
            Map.entry("terrain/moon", "environment/moon_phases"),
            Map.entry("terrain/moon_phases", "environment/moon_phases"),
            Map.entry("terrain/sun", "environment/sun"),
            // title/
            Map.entry("title/bg/panorama0", "gui/title/background/panorama_0"),
            Map.entry("title/bg/panorama1", "gui/title/background/panorama_1"),
            Map.entry("title/bg/panorama2", "gui/title/background/panorama_2"),
            Map.entry("title/bg/panorama3", "gui/title/background/panorama_3"),
            Map.entry("title/bg/panorama4", "gui/title/background/panorama_4"),
            Map.entry("title/bg/panorama5", "gui/title/background/panorama_5"),
            Map.entry("title/mclogo", "gui/title/minecraft"),
            Map.entry("title/mojang", "gui/title/mojangstudios")
    );

    private static final Map<String, String> GENERAL_IMAGE_ALIASES = Map.ofEntries(
            Map.entry("entity/alex", "entity/player/slim/alex"),
            Map.entry("entity/arrow", "entity/projectiles/arrow"),
            Map.entry("entity/bed/silver", "entity/bed/light_gray"),
            Map.entry("entity/endercrystal/endercrystal", "entity/end_crystal/end_crystal"),
            Map.entry("entity/endercrystal/endercrystal_beam", "entity/end_crystal/end_crystal_beam"),
            Map.entry("entity/illager/fangs", "entity/illager/evoker_fangs"),
            Map.entry("entity/illager/illusionist", "entity/illager/illusioner"),
            Map.entry("entity/llama/llama", "entity/llama/creamy"),
            Map.entry("entity/llama/llama_brown", "entity/llama/brown"),
            Map.entry("entity/llama/llama_creamy", "entity/llama/creamy"),
            Map.entry("entity/llama/llama_gray", "entity/llama/gray"),
            Map.entry("entity/llama/llama_white", "entity/llama/white"),
            Map.entry("entity/shulker/shulker_silver", "entity/shulker/shulker_light_gray"),
            Map.entry("entity/steve", "entity/player/wide/steve"),
            Map.entry("entity/zombie/zombie_villager", "entity/zombie_villager/zombie_villager"),
            Map.entry("entity/zombie_villager/zombie_butcher", "entity/zombie_villager/profession/butcher"),
            Map.entry("entity/zombie_villager/zombie_farmer", "entity/zombie_villager/profession/farmer"),
            Map.entry("entity/zombie_villager/zombie_librarian", "entity/zombie_villager/profession/librarian"),
            Map.entry("entity/zombie_villager/zombie_priest", "entity/zombie_villager/profession/cleric"),
            Map.entry("entity/zombie_villager/zombie_smith", "entity/zombie_villager/profession/weaponsmith"),
            Map.entry("entity/zombie_pigman", "entity/piglin/zombified_piglin"),
            Map.entry("entity/squid", "entity/squid/squid"),
            Map.entry("entity/bat", "entity/bat"),
            Map.entry("entity/boat", "entity/boat/oak"),
            Map.entry("entity/boat/boat_acacia", "entity/boat/acacia"),
            Map.entry("entity/boat/boat_birch", "entity/boat/birch"),
            Map.entry("entity/boat/boat_darkoak", "entity/boat/dark_oak"),
            Map.entry("entity/boat/boat_jungle", "entity/boat/jungle"),
            Map.entry("entity/boat/boat_oak", "entity/boat/oak"),
            Map.entry("entity/boat/boat_spruce", "entity/boat/spruce"),
            Map.entry("entity/sign", "entity/signs/oak"),
            Map.entry("entity/snowman", "entity/snow_golem"),
            Map.entry("entity/iron_golem", "entity/iron_golem/iron_golem"),
            Map.entry("entity/cow/mooshroom", "entity/cow/red_mooshroom"),
            Map.entry("entity/cat/black", "entity/cat/all_black"),
            Map.entry("entity/horse/horse_black", "entity/horse/horse_black"),
            Map.entry("entity/villager/butcher", "entity/villager/profession/butcher"),
            Map.entry("entity/villager/farmer", "entity/villager/profession/farmer"),
            Map.entry("entity/villager/librarian", "entity/villager/profession/librarian"),
            Map.entry("entity/villager/priest", "entity/villager/profession/cleric"),
            Map.entry("entity/villager/smith", "entity/villager/profession/weaponsmith"),
            Map.entry("entity/banner/banner_base", "entity/banner_base"),
            Map.entry("entity/chicken/chicken_temperate", "entity/chicken"),
            Map.entry("entity/chicken/temperate_chicken", "entity/chicken"),
            Map.entry("entity/cow/cow_temperate", "entity/cow/cow"),
            Map.entry("entity/cow/temperate_cow", "entity/cow/cow"),
            Map.entry("entity/cow/mooshroom_brown", "entity/cow/brown_mooshroom"),
            Map.entry("entity/cow/mooshroom_red", "entity/cow/red_mooshroom"),
            Map.entry("entity/endermite/endermite", "entity/endermite"),
            Map.entry("entity/equipment/pig_saddle/saddle", "entity/pig/pig_saddle"),
            Map.entry("entity/equipment/strider_saddle/saddle", "entity/strider/strider_saddle"),
            Map.entry("entity/equipment/wings/elytra", "entity/elytra"),
            Map.entry("entity/equipment/wolf_body/armadillo_scute", "entity/wolf/wolf_armor"),
            Map.entry("entity/equipment/wolf_body/armadillo_scute_overlay", "entity/wolf/wolf_armor_overlay"),
            Map.entry("entity/pig/pig_temperate", "entity/pig/pig"),
            Map.entry("entity/pig/temperate_pig", "entity/pig/pig"),
            Map.entry("entity/sheep/sheep_wool", "entity/sheep/sheep_fur"),
            Map.entry("entity/trident/trident", "entity/trident"),
            Map.entry("entity/trident/trident_riptide", "entity/trident_riptide"),
            Map.entry("environment/celestial/sun", "environment/sun"),
            Map.entry("environment/moon", "environment/moon_phases"),
            Map.entry("gui/container/legacy_smithing", "gui/container/smithing"),
            Map.entry("gui/container/villager2", "gui/container/villager"),
            Map.entry("gui/creative_inv/list_items", "gui/container/creative_inventory/tab_items"),
            Map.entry("gui/creative_inv/search", "gui/container/creative_inventory/tab_item_search"),
            Map.entry("gui/creative_inv/survival_inv", "gui/container/creative_inventory/tab_inventory"),
            Map.entry("gui/demo_bg", "gui/demo_background"),
            Map.entry("gui/light_dirt_background", "gui/menu_background"),
            Map.entry("gui/options_background", "gui/menu_background"),
            Map.entry("gui/title/mojang", "gui/title/mojangstudios"),
            Map.entry("mob_effect/bad_omen_121", "mob_effect/bad_omen"),
            Map.entry("misc/enchanted_glint_armor", "misc/enchanted_glint_entity"),
            Map.entry("misc/enchanted_item_glint", "misc/enchanted_glint_item"),
            Map.entry("misc/enchanted_glint_entity", "misc/enchanted_glint_entity"),
            Map.entry("armor/witherarmor", "entity/wither/wither_armor"),
            Map.entry("misc/beacon", "entity/beacon_beam"),
            Map.entry("misc/beam", "entity/beacon_beam")
    );

    private static final Map<String, String> LEGACY_BLOCK_TEXTURES = Map.ofEntries(
            Map.entry("anvil_base", "anvil"),
            Map.entry("anvil_top_damaged_0", "anvil_top"),
            Map.entry("anvil_top_damaged_1", "chipped_anvil_top"),
            Map.entry("anvil_top_damaged_2", "damaged_anvil_top"),
            Map.entry("brick", "bricks"),
            Map.entry("command_block", "command_block_back"),
            Map.entry("dispenser_front_horizontal", "dispenser_front"),
            Map.entry("dropper_front_horizontal", "dropper_front"),
            Map.entry("double_plant_fern_bottom", "large_fern_bottom"),
            Map.entry("double_plant_fern_top", "large_fern_top"),
            Map.entry("double_plant_grass_bottom", "tall_grass_bottom"),
            Map.entry("double_plant_grass_top", "tall_grass_top"),
            Map.entry("double_plant_paeonia_bottom", "peony_bottom"),
            Map.entry("double_plant_paeonia_top", "peony_top"),
            Map.entry("double_plant_rose_bottom", "rose_bush_bottom"),
            Map.entry("double_plant_rose_top", "rose_bush_top"),
            Map.entry("double_plant_syringa_bottom", "lilac_bottom"),
            Map.entry("double_plant_syringa_top", "lilac_top"),
            Map.entry("fire_layer_0", "fire_0"),
            Map.entry("fire_layer_1", "fire_1"),
            Map.entry("cobblestone_mossy", "mossy_cobblestone"),
            Map.entry("deadbush", "dead_bush"),
            Map.entry("dirt_podzol_side", "podzol_side"),
            Map.entry("dirt_podzol_top", "podzol_top"),
            Map.entry("endframe_eye", "end_portal_frame_eye"),
            Map.entry("endframe_side", "end_portal_frame_side"),
            Map.entry("endframe_top", "end_portal_frame_top"),
            Map.entry("farmland_dry", "farmland"),
            Map.entry("farmland_wet", "farmland_moist"),
            Map.entry("flower_dandelion", "dandelion"),
            Map.entry("flower_rose", "poppy"),
            Map.entry("flower_allium", "allium"),
            Map.entry("flower_blue_orchid", "blue_orchid"),
            Map.entry("flower_houstonia", "azure_bluet"),
            Map.entry("flower_oxeye_daisy", "oxeye_daisy"),
            Map.entry("flower_tulip_orange", "orange_tulip"),
            Map.entry("flower_tulip_pink", "pink_tulip"),
            Map.entry("flower_tulip_red", "red_tulip"),
            Map.entry("flower_tulip_white", "white_tulip"),
            Map.entry("flower_paeonia", "peony_top"),
            Map.entry("furnace_front_off", "furnace_front"),
            Map.entry("furnace_front_lit", "furnace_front_on"),
            Map.entry("grass_path_side", "dirt_path_side"),
            Map.entry("grass_path_top", "dirt_path_top"),
            Map.entry("grass_side", "grass_block_side"),
            Map.entry("grass_side_overlay", "grass_block_side_overlay"),
            Map.entry("grass_side_snowed", "grass_block_snow"),
            Map.entry("grass_top", "grass_block_top"),
            Map.entry("hardened_clay", "terracotta"),
            Map.entry("ice_packed", "packed_ice"),
            Map.entry("itemframe_background", "item_frame"),
            Map.entry("itemframe_back", "item_frame"),
            Map.entry("melon_stem_connected", "attached_melon_stem"),
            Map.entry("melon_stem_disconnected", "melon_stem"),
            Map.entry("mob_spawner", "spawner"),
            Map.entry("mobspawner", "spawner"),
            Map.entry("mushroom_brown", "brown_mushroom"),
            Map.entry("mushroom_red", "red_mushroom"),
            Map.entry("mushroom_block_skin_brown", "brown_mushroom_block"),
            Map.entry("mushroom_block_skin_red", "red_mushroom_block"),
            Map.entry("mushroom_block_skin_stem", "mushroom_stem"),
            Map.entry("mushroom_skin_brown", "brown_mushroom_block"),
            Map.entry("mushroom_skin_red", "red_mushroom_block"),
            Map.entry("mushroom_skin_stem", "mushroom_stem"),
            Map.entry("mushroom_inside", "mushroom_block_inside"),
            Map.entry("musicblock", "note_block"),
            Map.entry("mycel_side", "mycelium_side"),
            Map.entry("mycel_top", "mycelium_top"),
            Map.entry("nether_brick", "nether_bricks"),
            Map.entry("netherbrick", "nether_bricks"),
            Map.entry("noteblock", "note_block"),
            Map.entry("observer_back_lit", "observer_back_on"),
            Map.entry("piston_top_normal", "piston_top"),
            Map.entry("piston_inner_top", "piston_inner"),
            Map.entry("portal", "nether_portal"),
            Map.entry("prismarine_dark", "dark_prismarine"),
            Map.entry("prismarine_rough", "prismarine"),
            Map.entry("pumpkin_face", "carved_pumpkin"),
            Map.entry("pumpkin_face_off", "carved_pumpkin"),
            Map.entry("pumpkin_face_on", "jack_o_lantern"),
            Map.entry("pumpkin_jack", "jack_o_lantern"),
            Map.entry("pumpkin_stem_connected", "attached_pumpkin_stem"),
            Map.entry("pumpkin_stem_disconnected", "pumpkin_stem"),
            Map.entry("quartz_ore", "nether_quartz_ore"),
            Map.entry("quartz_block_chiseled", "chiseled_quartz_block"),
            Map.entry("quartz_block_chiseled_top", "chiseled_quartz_block_top"),
            Map.entry("quartz_block_lines", "quartz_pillar"),
            Map.entry("quartz_block_lines_top", "quartz_pillar_top"),
            Map.entry("quartzblock_bottom", "quartz_block_bottom"),
            Map.entry("quartzblock_chiseled", "chiseled_quartz_block"),
            Map.entry("quartzblock_chiseled_top", "chiseled_quartz_block_top"),
            Map.entry("quartzblock_lines", "quartz_pillar"),
            Map.entry("quartzblock_lines_top", "quartz_pillar_top"),
            Map.entry("quartzblock_side", "quartz_block_side"),
            Map.entry("quartzblock_top", "quartz_block_top"),
            Map.entry("rail_activator", "activator_rail"),
            Map.entry("rail_activator_powered", "activator_rail_on"),
            Map.entry("rail_detector", "detector_rail"),
            Map.entry("rail_detector_powered", "detector_rail_on"),
            Map.entry("rail_golden", "powered_rail"),
            Map.entry("rail_golden_powered", "powered_rail_on"),
            Map.entry("rail_normal", "rail"),
            Map.entry("rail_normal_turned", "rail_corner"),
            Map.entry("rail_turn", "rail_corner"),
            Map.entry("red_nether_brick", "red_nether_bricks"),
            Map.entry("red_sandstone_carved", "chiseled_red_sandstone"),
            Map.entry("red_sandstone_normal", "red_sandstone"),
            Map.entry("red_sandstone_smooth", "cut_red_sandstone"),
            Map.entry("redstone_dust_cross", "redstone_dust_dot"),
            Map.entry("redstone_dust_line", "redstone_dust_line0"),
            Map.entry("redstonedust_cross", "redstone_dust_dot"),
            Map.entry("redstonedust_line", "redstone_dust_line0"),
            Map.entry("redstone_lamp_off", "redstone_lamp"),
            Map.entry("redstonelight", "redstone_lamp"),
            Map.entry("redstonelight_lit", "redstone_lamp_on"),
            Map.entry("redstone_torch_on", "redstone_torch"),
            Map.entry("redtorch", "redstone_torch_off"),
            Map.entry("redtorch_lit", "redstone_torch"),
            Map.entry("reeds", "sugar_cane"),
            Map.entry("repeater_off", "repeater"),
            Map.entry("repeater_lit", "repeater_on"),
            Map.entry("comparator_off", "comparator"),
            Map.entry("comparator_lit", "comparator_on"),
            Map.entry("sandstone_carved", "chiseled_sandstone"),
            Map.entry("sandstone_normal", "sandstone"),
            Map.entry("sandstone_side", "sandstone"),
            Map.entry("sandstone_smooth", "cut_sandstone"),
            Map.entry("sapling_roofed_oak", "dark_oak_sapling"),
            Map.entry("slime", "slime_block"),
            Map.entry("snow_side", "grass_block_snow"),
            Map.entry("sponge_wet", "wet_sponge"),
            Map.entry("stem_bent", "attached_melon_stem"),
            Map.entry("stem_straight", "melon_stem"),
            Map.entry("stone_andesite", "andesite"),
            Map.entry("stone_andesite_smooth", "polished_andesite"),
            Map.entry("stone_diorite", "diorite"),
            Map.entry("stone_diorite_smooth", "polished_diorite"),
            Map.entry("stone_granite", "granite"),
            Map.entry("stone_granite_smooth", "polished_granite"),
            Map.entry("stone_slab_side", "smooth_stone_slab_side"),
            Map.entry("stone_slab_top", "smooth_stone"),
            Map.entry("stoneslab_side", "smooth_stone_slab_side"),
            Map.entry("stoneslab_top", "smooth_stone"),
            Map.entry("stonemoss", "mossy_cobblestone"),
            Map.entry("stonebrick", "stone_bricks"),
            Map.entry("stonebrick_carved", "chiseled_stone_bricks"),
            Map.entry("stonebrick_cracked", "cracked_stone_bricks"),
            Map.entry("stonebrick_mossy", "mossy_stone_bricks"),
            Map.entry("stonebricksmooth_carved", "chiseled_stone_bricks"),
            Map.entry("stonebricksmooth_cracked", "cracked_stone_bricks"),
            Map.entry("stonebricksmooth_mossy", "mossy_stone_bricks"),
            Map.entry("tallgrass", "short_grass"),
            Map.entry("thinglass_top", "glass_pane_top"),
            Map.entry("torch_on", "torch"),
            Map.entry("trapdoor", "oak_trapdoor"),
            Map.entry("tree_birch", "birch_log"),
            Map.entry("tree_jungle", "jungle_log"),
            Map.entry("tree_side", "oak_log"),
            Map.entry("tree_spruce", "spruce_log"),
            Map.entry("tree_top", "oak_log_top"),
            Map.entry("trip_wire", "tripwire"),
            Map.entry("trip_wire_source", "tripwire_hook"),
            Map.entry("tripwiresource", "tripwire_hook"),
            Map.entry("water", "water_still"),
            Map.entry("lava", "lava_still"),
            Map.entry("waterlily", "lily_pad"),
            Map.entry("web", "cobweb"),
            Map.entry("whitestone", "end_stone"),
            Map.entry("wood_birch", "birch_planks"),
            Map.entry("wood_jungle", "jungle_planks"),
            Map.entry("wood_spruce", "spruce_planks"),
            Map.entry("workbench_front", "crafting_table_front"),
            Map.entry("workbench_side", "crafting_table_side"),
            Map.entry("workbench_top", "crafting_table_top"),
            Map.entry("activatorrail", "activator_rail"),
            Map.entry("activatorrail_powered", "activator_rail_on"),
            Map.entry("detectorrail", "detector_rail"),
            Map.entry("detectorrail_on", "detector_rail_on"),
            Map.entry("goldenrail", "powered_rail"),
            Map.entry("goldenrail_powered", "powered_rail_on"),
            Map.entry("dooriron_lower", "iron_door_bottom"),
            Map.entry("dooriron_upper", "iron_door_top"),
            Map.entry("doorwood_lower", "oak_door_bottom"),
            Map.entry("doorwood_upper", "oak_door_top"),
            Map.entry("enchantment_bottom", "enchanting_table_bottom"),
            Map.entry("enchantment_side", "enchanting_table_side"),
            Map.entry("enchantment_top", "enchanting_table_top"),
            Map.entry("fenceiron", "iron_bars"),
            Map.entry("hopper", "hopper_outside"),
            Map.entry("leaves_opaque", "oak_leaves"),
            Map.entry("commandblock", "command_block_back"),
            Map.entry("daylightdetector_side", "daylight_detector_side"),
            Map.entry("daylightdetector_top", "daylight_detector_top"),
            Map.entry("brewingstand", "brewing_stand"),
            Map.entry("brewingstand_base", "brewing_stand_base")
    );

    private static final Map<String, String> LEGACY_ITEM_TEXTURES = Map.ofEntries(
            Map.entry("apple_golden", "golden_apple"),
            Map.entry("bed", "red_bed"),
            Map.entry("beef_cooked", "cooked_beef"),
            Map.entry("beef_raw", "beef"),
            Map.entry("book_enchanted", "enchanted_book"),
            Map.entry("book_normal", "book"),
            Map.entry("book_writable", "writable_book"),
            Map.entry("book_written", "written_book"),
            Map.entry("bow_standby", "bow"),
            Map.entry("bucket_empty", "bucket"),
            Map.entry("bucket_lava", "lava_bucket"),
            Map.entry("bucket_milk", "milk_bucket"),
            Map.entry("bucket_water", "water_bucket"),
            Map.entry("carrot_golden", "golden_carrot"),
            Map.entry("chicken_cooked", "cooked_chicken"),
            Map.entry("chicken_raw", "chicken"),
            Map.entry("clock", "clock_00"),
            Map.entry("compass", "compass_00"),
            Map.entry("door_wood", "oak_door"),
            Map.entry("door_iron", "iron_door"),
            Map.entry("door_spruce", "spruce_door"),
            Map.entry("door_birch", "birch_door"),
            Map.entry("door_jungle", "jungle_door"),
            Map.entry("door_acacia", "acacia_door"),
            Map.entry("door_dark_oak", "dark_oak_door"),
            Map.entry("dye_powder_black", "ink_sac"),
            Map.entry("dye_powder_blue", "lapis_lazuli"),
            Map.entry("dye_powder_brown", "cocoa_beans"),
            Map.entry("dye_powder_white", "bone_meal"),
            Map.entry("fireball", "fire_charge"),
            Map.entry("fireworks", "firework_rocket"),
            Map.entry("fireworks_charge", "firework_star"),
            Map.entry("fireworks_charge_overlay", "firework_star_overlay"),
            Map.entry("fish_clownfish_raw", "tropical_fish"),
            Map.entry("fish_cod_cooked", "cooked_cod"),
            Map.entry("fish_cod_raw", "cod"),
            Map.entry("fish_pufferfish_raw", "pufferfish"),
            Map.entry("fish_salmon_cooked", "cooked_salmon"),
            Map.entry("fish_salmon_raw", "salmon"),
            Map.entry("fishing_rod_uncast", "fishing_rod"),
            Map.entry("map_empty", "map"),
            Map.entry("map_filled", "filled_map"),
            Map.entry("map_filled_markings", "filled_map_markings"),
            Map.entry("melon", "melon_slice"),
            Map.entry("melon_speckled", "glistering_melon_slice"),
            Map.entry("minecart_chest", "chest_minecart"),
            Map.entry("minecart_command_block", "command_block_minecart"),
            Map.entry("minecart_furnace", "furnace_minecart"),
            Map.entry("minecart_hopper", "hopper_minecart"),
            Map.entry("minecart_normal", "minecart"),
            Map.entry("minecart_tnt", "tnt_minecart"),
            Map.entry("mutton_cooked", "cooked_mutton"),
            Map.entry("mutton_raw", "mutton"),
            Map.entry("netherbrick", "nether_brick"),
            Map.entry("porkchop_cooked", "cooked_porkchop"),
            Map.entry("porkchop_raw", "porkchop"),
            Map.entry("potato_baked", "baked_potato"),
            Map.entry("potato_poisonous", "poisonous_potato"),
            Map.entry("potion_bottle_drinkable", "potion"),
            Map.entry("potion_bottle_empty", "glass_bottle"),
            Map.entry("potion_bottle_lingering", "lingering_potion"),
            Map.entry("potion_bottle_splash", "splash_potion"),
            Map.entry("rabbit_cooked", "cooked_rabbit"),
            Map.entry("rabbit_raw", "rabbit"),
            Map.entry("redstone_dust", "redstone"),
            Map.entry("reeds", "sugar_cane"),
            Map.entry("seeds_melon", "melon_seeds"),
            Map.entry("seeds_pumpkin", "pumpkin_seeds"),
            Map.entry("seeds_wheat", "wheat_seeds"),
            Map.entry("sign", "oak_sign"),
            Map.entry("slimeball", "slime_ball"),
            Map.entry("spider_eye_fermented", "fermented_spider_eye"),
            Map.entry("totem", "totem_of_undying"),
            Map.entry("wooden_armorstand", "armor_stand"),
            Map.entry("applegold", "golden_apple"),
            Map.entry("beefcooked", "cooked_beef"),
            Map.entry("beefraw", "beef"),
            Map.entry("bow_pull_0", "bow_pulling_0"),
            Map.entry("bow_pull_1", "bow_pulling_1"),
            Map.entry("bow_pull_2", "bow_pulling_2"),
            Map.entry("bucketlava", "lava_bucket"),
            Map.entry("bucketwater", "water_bucket"),
            Map.entry("carrotgolden", "golden_carrot"),
            Map.entry("chickencooked", "cooked_chicken"),
            Map.entry("chickenraw", "chicken"),
            Map.entry("clay", "clay_ball"),
            Map.entry("dooriron", "iron_door"),
            Map.entry("doorwood", "oak_door"),
            Map.entry("emptymap", "map"),
            Map.entry("expbottle", "experience_bottle"),
            Map.entry("eyeofender", "ender_eye"),
            Map.entry("fireworkscharge", "firework_star"),
            Map.entry("fireworkscharge_overlay", "firework_star_overlay"),
            Map.entry("fishcooked", "cooked_cod"),
            Map.entry("fishingrod_empty", "fishing_rod_cast"),
            Map.entry("fishraw", "cod"),
            Map.entry("ingotgold", "gold_ingot"),
            Map.entry("ingotiron", "iron_ingot"),
            Map.entry("minecartchest", "chest_minecart"),
            Map.entry("minecartfurnace", "furnace_minecart"),
            Map.entry("minecarthopper", "hopper_minecart"),
            Map.entry("minecarttnt", "tnt_minecart"),
            Map.entry("netherstalkseeds", "nether_wart"),
            Map.entry("porkchopcooked", "cooked_porkchop"),
            Map.entry("porkchopraw", "porkchop"),
            Map.entry("potatobaked", "baked_potato"),
            Map.entry("potatopoisonous", "poisonous_potato"),
            Map.entry("potion_contents", "potion_overlay"),
            Map.entry("potion_splash", "splash_potion"),
            Map.entry("slot_empty_boots", "empty_armor_slot_boots"),
            Map.entry("slot_empty_chestplate", "empty_armor_slot_chestplate"),
            Map.entry("slot_empty_helmet", "empty_armor_slot_helmet"),
            Map.entry("slot_empty_leggings", "empty_armor_slot_leggings"),
            Map.entry("speckledmelon", "glistering_melon_slice"),
            Map.entry("writingbook", "writable_book"),
            Map.entry("writtenbook", "written_book"),
            Map.entry("yellowdust", "glowstone_dust")
    );

    private ImageCatalogs() {}

    public static ImageIndex buildIndex(String currentVersion, Set<String> currentImages) {
        Map<String, String> canonicalToCurrent = new LinkedHashMap<>();
        Map<String, String> collapsedBlockToCurrent = new LinkedHashMap<>();
        Map<String, String> collapsedItemToCurrent = new LinkedHashMap<>();
        for (String curId : new TreeSet<>(currentImages)) {
            String canonical = canonicalImageId(currentVersion, curId);
            if (canonical == null) {
                continue;
            }
            if (curId.equals(canonical)) {
                canonicalToCurrent.put(canonical, curId);
            } else {
                canonicalToCurrent.putIfAbsent(canonical, curId);
            }
            if (canonical.startsWith("block/")) {
                collapsedBlockToCurrent.putIfAbsent(canonical.substring(6).replace("_", ""), curId);
            } else if (canonical.startsWith("item/")) {
                collapsedItemToCurrent.putIfAbsent(canonical.substring(5).replace("_", ""), curId);
            }
        }
        return new ImageIndex(currentImages, Map.copyOf(canonicalToCurrent), Map.copyOf(collapsedBlockToCurrent), Map.copyOf(collapsedItemToCurrent));
    }

    public static String resolveImage(String version, String id, ImageIndex index, Map<String, String> blockMap, Map<String, String> itemMap) {
        String canonical = canonicalImageId(version, id);
        if (canonical == null) {
            return null;
        }
        String direct = index.canonicalToCurrent().get(canonical);
        if (direct != null) {
            return direct;
        }
        if (canonical.startsWith("block/")) {
            String name = canonical.substring(6);
            String mapped = blockMap.get(name);
            if (mapped != null) {
                String byMapped = index.canonicalToCurrent().get("block/" + mapped);
                if (byMapped != null) {
                    return byMapped;
                }
                if (index.currentImages().contains("block/" + mapped)) {
                    return "block/" + mapped;
                }
            }
            return index.collapsedBlockToCurrent().get(name.replace("_", ""));
        }
        if (canonical.startsWith("item/")) {
            String name = canonical.substring(5);
            String mapped = itemMap.get(name);
            if (mapped != null) {
                String byMapped = index.canonicalToCurrent().get("item/" + mapped);
                if (byMapped != null) {
                    return byMapped;
                }
                if (index.currentImages().contains("item/" + mapped)) {
                    return "item/" + mapped;
                }
            }
            return index.collapsedItemToCurrent().get(name.replace("_", ""));
        }
        return null;
    }

    private static String canonicalImageId(String version, String id) {
        boolean pre16 = MinecraftNaming.versionSortKey(version).compareTo(PRE_1_6_KEY) < 0;
        String norm = id.startsWith("textures/") ? id.substring("textures/".length()) : id;
        if (pre16) {
            String preMapped = PRE_1_6_IMAGES.get(norm);
            if (preMapped != null) {
                return preMapped;
            }
            if (norm.startsWith("item/")) {
                return null;
            }
        }
        String general = GENERAL_IMAGE_ALIASES.get(norm);
        if (general != null) {
            return general;
        }
        if (norm.startsWith("entity/llama/decor/decor_")) {
            return "entity/llama/decor/" + normalizeColor(norm.substring("entity/llama/decor/decor_".length()));
        }
        if (norm.startsWith("entity/decorated_pot/pottery_pattern_")) {
            return "entity/decorated_pot/" + norm.substring("entity/decorated_pot/pottery_pattern_".length()) + "_pottery_pattern";
        }
        String futureMapped = canonicalFutureImage(norm);
        if (futureMapped != null) {
            return futureMapped;
        }
        if (norm.startsWith("blocks/") || norm.startsWith("block/")) {
            String name = norm.substring(norm.indexOf('/') + 1);
            String direct = LEGACY_BLOCK_TEXTURES.get(name);
            if (direct != null) {
                return "block/" + direct;
            }
            String patterned = matchLegacyBlockPattern(name);
            return "block/" + (patterned != null ? patterned : name);
        }
        if (norm.startsWith("items/") || norm.startsWith("item/")) {
            String name = norm.substring(norm.indexOf('/') + 1);
            String direct = LEGACY_ITEM_TEXTURES.get(name);
            if (direct != null) {
                return "item/" + direct;
            }
            String patterned = matchLegacyItemPattern(name);
            return "item/" + (patterned != null ? patterned : name);
        }
        return norm;
    }

    private static String canonicalFutureImage(String norm) {
        if (norm.startsWith("trims/entity/humanoid/")) {
            return "trims/models/armor/" + norm.substring("trims/entity/humanoid/".length());
        }
        if (norm.startsWith("trims/entity/humanoid_leggings/")) {
            return "trims/models/armor/" + norm.substring("trims/entity/humanoid_leggings/".length()) + "_leggings";
        }
        if (norm.startsWith("entity/equipment/humanoid/")) {
            String mat = norm.substring("entity/equipment/humanoid/".length());
            return switch (mat) {
                case "leather_overlay" -> "models/armor/leather_layer_1_overlay";
                case "turtle_scute" -> "models/armor/turtle_layer_1";
                default -> "models/armor/" + mat + "_layer_1";
            };
        }
        if (norm.startsWith("entity/equipment/humanoid_leggings/")) {
            String mat = norm.substring("entity/equipment/humanoid_leggings/".length());
            return "leather_overlay".equals(mat) ? "models/armor/leather_layer_2_overlay" : "models/armor/" + mat + "_layer_2";
        }
        if (norm.startsWith("entity/equipment/horse_body/")) {
            return "entity/horse/armor/horse_armor_" + norm.substring("entity/equipment/horse_body/".length());
        }
        if (norm.startsWith("entity/equipment/llama_body/")) {
            return "entity/llama/decor/" + norm.substring("entity/equipment/llama_body/".length());
        }
        if (norm.startsWith("entity/cat/cat_")) {
            return "entity/cat/" + norm.substring("entity/cat/cat_".length());
        }
        return null;
    }

    private static String matchLegacyBlockPattern(String name) {
        if (name.startsWith("cloth_")) {
            String color = clothIndexToColor(name.substring(6));
            return color != null ? color + "_wool" : null;
        }
        if (name.startsWith("block") && !name.contains("_")) {
            return name.substring(5) + "_block";
        }
        if (name.startsWith("ore") && !name.contains("_")) {
            return name.substring(3) + "_ore";
        }
        if (name.startsWith("crops_")) {
            return "wheat_stage" + name.substring(6);
        }
        if (name.startsWith("carrots_") || name.startsWith("cocoa_") || name.startsWith("potatoes_")) {
            int idx = name.indexOf('_');
            return name.substring(0, idx) + "_stage" + name.substring(idx + 1);
        }
        if (name.startsWith("netherstalk_")) {
            return "nether_wart_stage" + name.substring("netherstalk_".length());
        }
        if (name.startsWith("destroy_")) {
            return "destroy_stage_" + name.substring(8);
        }
        if (name.startsWith("leaves_") && name.endsWith("_opaque")) {
            return normalizeWood(name.substring(7, name.length() - 7)) + "_leaves";
        }
        if (name.startsWith("wool_colored_")) {
            return normalizeColor(name.substring("wool_colored_".length())) + "_wool";
        }
        if (name.startsWith("hardened_clay_stained_")) {
            return normalizeColor(name.substring("hardened_clay_stained_".length())) + "_terracotta";
        }
        if (name.startsWith("concrete_powder_")) {
            return normalizeColor(name.substring("concrete_powder_".length())) + "_concrete_powder";
        }
        if (name.startsWith("concrete_")) {
            return normalizeColor(name.substring("concrete_".length())) + "_concrete";
        }
        if (name.startsWith("glazed_terracotta_")) {
            return normalizeColor(name.substring("glazed_terracotta_".length())) + "_glazed_terracotta";
        }
        if (name.startsWith("glass_pane_top_")) {
            return normalizeColor(name.substring("glass_pane_top_".length())) + "_stained_glass_pane_top";
        }
        if (name.startsWith("glass_")) {
            return normalizeColor(name.substring("glass_".length())) + "_stained_glass";
        }
        if (name.startsWith("shulker_top_")) {
            return normalizeColor(name.substring("shulker_top_".length())) + "_shulker_box";
        }
        if (name.startsWith("planks_")) {
            return normalizeWood(name.substring("planks_".length())) + "_planks";
        }
        if (name.startsWith("log_") && name.endsWith("_top")) {
            return normalizeWood(name.substring(4, name.length() - 4)) + "_log_top";
        }
        if (name.startsWith("log_")) {
            return normalizeWood(name.substring(4)) + "_log";
        }
        if (name.startsWith("leaves_")) {
            return normalizeWood(name.substring(7)) + "_leaves";
        }
        if (name.startsWith("sapling_")) {
            return normalizeWood(name.substring(8)) + "_sapling";
        }
        if (name.startsWith("door_") && name.endsWith("_lower")) {
            return normalizeWood(name.substring(5, name.length() - 6)) + "_door_bottom";
        }
        if (name.startsWith("door_") && name.endsWith("_upper")) {
            return normalizeWood(name.substring(5, name.length() - 6)) + "_door_top";
        }
        if (name.startsWith("double_plant_")) {
            return name.substring("double_plant_".length());
        }
        if (name.contains("_stage_")) {
            return name.replace("_stage_", "_stage");
        }
        return null;
    }

    private static String matchLegacyItemPattern(String name) {
        if (name.startsWith("dyepowder_")) {
            String color = name.substring("dyepowder_".length());
            return switch (color) {
                case "black" -> "ink_sac";
                case "blue" -> "lapis_lazuli";
                case "brown" -> "cocoa_beans";
                case "white" -> "bone_meal";
                case "lightblue" -> "light_blue_dye";
                default -> normalizeColor(color) + "_dye";
            };
        }
        for (String tool : new String[]{"sword", "pickaxe", "shovel", "hoe", "hatchet", "helmet", "chestplate", "leggings", "boots"}) {
            if (name.startsWith(tool) && name.length() > tool.length()) {
                String rest = name.substring(tool.length());
                boolean overlay = rest.endsWith("_overlay");
                String mat = overlay ? rest.substring(0, rest.length() - 8) : rest;
                String mappedMat = switch (mat) {
                    case "wood" -> "wooden";
                    case "gold" -> "golden";
                    case "chain" -> "chainmail";
                    case "cloth" -> "leather";
                    default -> mat;
                };
                String mappedTool = "hatchet".equals(tool) ? "axe" : tool;
                return mappedMat + "_" + mappedTool + (overlay ? "_overlay" : "");
            }
        }
        if (name.startsWith("dye_powder_")) {
            return normalizeColor(name.substring("dye_powder_".length())) + "_dye";
        }
        if (name.startsWith("wood_")) {
            return "wooden_" + name.substring(5);
        }
        if (name.startsWith("gold_")) {
            return "golden_" + name.substring(5);
        }
        if (name.startsWith("record_")) {
            return "music_disc_" + name.substring(7);
        }
        if (name.startsWith("boat_")) {
            return normalizeWood(name.substring(5)) + "_boat";
        }
        return null;
    }

    private static String normalizeColor(String color) {
        return "silver".equals(color) ? "light_gray" : color;
    }

    private static String normalizeWood(String wood) {
        return switch (wood) {
            case "big_oak" -> "dark_oak";
            case "wood" -> "oak";
            default -> wood;
        };
    }

    private static String clothIndexToColor(String idx) {
        return switch (idx) {
            case "0" -> "white";
            case "1" -> "orange";
            case "2" -> "magenta";
            case "3" -> "light_blue";
            case "4" -> "yellow";
            case "5" -> "lime";
            case "6" -> "pink";
            case "7" -> "gray";
            case "8" -> "light_gray";
            case "9" -> "cyan";
            case "10" -> "purple";
            case "11" -> "blue";
            case "12" -> "brown";
            case "13" -> "green";
            case "14" -> "red";
            case "15" -> "black";
            default -> null;
        };
    }

    public record ImageIndex(
            Set<String> currentImages,
            Map<String, String> canonicalToCurrent,
            Map<String, String> collapsedBlockToCurrent,
            Map<String, String> collapsedItemToCurrent
    ) {}

}
