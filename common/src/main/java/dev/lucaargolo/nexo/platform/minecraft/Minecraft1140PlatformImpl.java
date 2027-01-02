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
import dev.lucaargolo.nexo.api.feature.world.structure.StructureBase;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft100Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft110Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1120Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1130Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft1140Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft150Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft161Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft172Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft174Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft180Platform;
import dev.lucaargolo.nexo.api.platform.minecraft.Minecraft190Platform;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.resource.language.Language;
import dev.lucaargolo.nexo.api.resource.model.Model;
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

public final class Minecraft1140PlatformImpl extends VersionedMinecraftPlatformImpl implements Minecraft1140Platform {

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
    private @Nullable Structures structures;
    private @Nullable Minecraft100Platform.Worlds worlds;
    private @Nullable Commands commands;
    private @Nullable Minecraft100Platform.Data data;
    private @Nullable Attributes attributes;
    private @Nullable Properties properties;
    private @Nullable Minecraft180Platform.Shaders shaders;
    private @Nullable Images images;
    private @Nullable Models models;
    private @Nullable Minecraft110Platform.Fonts fonts;
    private @Nullable Languages languages;
    private @Nullable Tags tags;
    private @Nullable Keys keys;
    private @Nullable Colors colors;

    public Minecraft1140PlatformImpl(@NotNull NexoMinecraft nexo, @NotNull MinecraftPlatformImpl root) {
        super(nexo, root, TAG_MAP);
    }

    @Override
    public @NotNull String version() {
        return "1.14";
    }

    @Override
    public int dataVersion() {
        return 1952;
    }

    @Override
    public int assetVersion() {
        return 4;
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
    public @NotNull Structures structures() {
        if (this.structures == null) {
            this.structures = new StructuresImpl(this.nexo);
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
        result.put(Feature.Type.BLOCK, buildMap(676, Minecraft1140PlatformImpl::applyBlocksMap));
        result.put(Feature.Type.ITEM, buildMap(877, Minecraft1140PlatformImpl::applyItemsMap));
        result.put(Feature.Type.FLUID, buildMap(5, Minecraft1130PlatformImpl::applyFluidsMap));
        result.put(Feature.Type.ITEM_CATEGORY, buildMap(17, Minecraft1120PlatformImpl::applyItemCategoriesMap));
        result.put(Feature.Type.ENTITY, buildMap(102, Minecraft1140PlatformImpl::applyEntitiesMap));
        result.put(Feature.Type.SOUND, buildMap(795, Minecraft1140PlatformImpl::applySoundsMap));
        result.put(Feature.Type.PARTICLE, buildMap(58, Minecraft1140PlatformImpl::applyParticlesMap));
        result.put(Feature.Type.LOOT, buildMap(751, Minecraft1140PlatformImpl::applyLootsMap));
        result.put(Feature.Type.BIOME, buildMap(75, Minecraft1140PlatformImpl::applyBiomesMap));
        result.put(Feature.Type.DECORATION, buildMap(123, Minecraft1140PlatformImpl::applyDecorationsMap));
        result.put(Feature.Type.STRUCTURE, buildMap(15, Minecraft1140PlatformImpl::applyStructuresMap));
        result.put(Feature.Type.WORLD, buildMap(3, Minecraft100PlatformImpl::applyWorldsMap));
        result.put(Feature.Type.COMMAND, buildMap(71, Minecraft1140PlatformImpl::applyCommandsMap));
        result.put(Feature.Type.data(), buildMap(924, Minecraft1140PlatformImpl::applyDataMap));
        return Map.copyOf(result);
    }

    static void applyBlocksMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1131PlatformImpl.applyBlocksMap(map);
        removeAll(map, "sign", "wall_sign");
        putSame(map,
                "acacia_sign", "acacia_wall_sign", "andesite_slab", "andesite_stairs", "andesite_wall", "bamboo", "bamboo_sapling", "barrel",
                "bell", "birch_sign", "birch_wall_sign", "blast_furnace", "brick_wall", "campfire", "cartography_table", "composter",
                "cornflower", "cut_red_sandstone_slab", "cut_sandstone_slab", "dark_oak_sign", "dark_oak_wall_sign", "diorite_slab", "diorite_stairs", "diorite_wall",
                "end_stone_brick_slab", "end_stone_brick_stairs", "end_stone_brick_wall", "fletching_table", "granite_slab", "granite_stairs", "granite_wall", "grindstone",
                "jigsaw", "jungle_sign", "jungle_wall_sign", "lantern", "lectern", "lily_of_the_valley", "loom", "mossy_cobblestone_slab",
                "mossy_cobblestone_stairs", "mossy_stone_brick_slab", "mossy_stone_brick_stairs", "mossy_stone_brick_wall", "nether_brick_wall", "oak_sign", "oak_wall_sign", "polished_andesite_slab",
                "polished_andesite_stairs", "polished_diorite_slab", "polished_diorite_stairs", "polished_granite_slab", "polished_granite_stairs", "potted_bamboo", "potted_cornflower", "potted_lily_of_the_valley",
                "potted_wither_rose", "prismarine_wall", "red_nether_brick_slab", "red_nether_brick_stairs", "red_nether_brick_wall", "red_sandstone_wall", "sandstone_wall", "scaffolding",
                "smithing_table", "smoker", "smooth_quartz_slab", "smooth_quartz_stairs", "smooth_red_sandstone_slab", "smooth_red_sandstone_stairs", "smooth_sandstone_slab", "smooth_sandstone_stairs",
                "smooth_stone_slab", "spruce_sign", "spruce_wall_sign", "stone_brick_wall", "stone_stairs", "stonecutter", "sweet_berry_bush", "wither_rose"
        );
    }

    static void applyItemsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1131PlatformImpl.applyItemsMap(map);
        removeAll(map, "cactus_green", "dandelion_yellow", "rose_red", "sign");
        putSame(map,
                "acacia_sign", "air", "andesite_slab", "andesite_stairs", "andesite_wall", "bamboo", "barrel", "bell",
                "birch_sign", "black_dye", "blast_furnace", "blue_dye", "brick_wall", "brown_dye", "campfire", "cartography_table",
                "cat_spawn_egg", "composter", "cornflower", "creeper_banner_pattern", "crossbow", "cut_red_sandstone_slab", "cut_sandstone_slab", "dark_oak_sign",
                "diorite_slab", "diorite_stairs", "diorite_wall", "end_stone_brick_slab", "end_stone_brick_stairs", "end_stone_brick_wall", "fletching_table", "flower_banner_pattern",
                "fox_spawn_egg", "globe_banner_pattern", "granite_slab", "granite_stairs", "granite_wall", "green_dye", "grindstone", "jigsaw",
                "jungle_sign", "lantern", "leather_horse_armor", "lectern", "lily_of_the_valley", "loom", "mojang_banner_pattern", "mossy_cobblestone_slab",
                "mossy_cobblestone_stairs", "mossy_stone_brick_slab", "mossy_stone_brick_stairs", "mossy_stone_brick_wall", "nether_brick_wall", "oak_sign", "panda_spawn_egg", "pillager_spawn_egg",
                "polished_andesite_slab", "polished_andesite_stairs", "polished_diorite_slab", "polished_diorite_stairs", "polished_granite_slab", "polished_granite_stairs", "prismarine_wall", "ravager_spawn_egg",
                "red_dye", "red_nether_brick_slab", "red_nether_brick_stairs", "red_nether_brick_wall", "red_sandstone_wall", "sandstone_wall", "scaffolding", "skull_banner_pattern",
                "smithing_table", "smoker", "smooth_quartz_slab", "smooth_quartz_stairs", "smooth_red_sandstone_slab", "smooth_red_sandstone_stairs", "smooth_sandstone_slab", "smooth_sandstone_stairs",
                "smooth_stone_slab", "spruce_sign", "stone_brick_wall", "stone_stairs", "stonecutter", "suspicious_stew", "sweet_berries", "trader_llama_spawn_egg",
                "wandering_trader_spawn_egg", "white_dye", "wither_rose", "yellow_dye"
        );
    }

    static void applyEntitiesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyEntitiesMap(map);
        removeAll(map,
                "area_effect cloud", "armorstand", "commandblock_minecart", "endercrystal", "evocation_fangs", "fireworks_rocket", "item_stack", "thrown_enderpearl",
                "thrown_exp bottle", "thrown_potion", "tipped_arrow"
        );
        putSame(map,
                "cat", "command_block_minecart", "fox", "iron_golem", "panda", "pillager", "ravager", "trader_llama",
                "wandering_trader"
        );
    }

    static void applySoundsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applySoundsMap(map);
        putSame(map,
                "block.bamboo.break", "block.bamboo.fall", "block.bamboo.hit", "block.bamboo.place", "block.bamboo.step", "block.bamboo_sapling.break", "block.bamboo_sapling.hit", "block.bamboo_sapling.place",
                "block.barrel.close", "block.barrel.open", "block.bell.resonate", "block.bell.use", "block.blastfurnace.fire_crackle", "block.campfire.crackle", "block.composter.empty", "block.composter.fill",
                "block.composter.fill_success", "block.composter.ready", "block.crop.break", "block.grindstone.use", "block.lantern.break", "block.lantern.fall", "block.lantern.hit", "block.lantern.place",
                "block.lantern.step", "block.nether_wart.break", "block.note_block.banjo", "block.note_block.bit", "block.note_block.cow_bell", "block.note_block.didgeridoo", "block.note_block.iron_xylophone", "block.scaffolding.break",
                "block.scaffolding.fall", "block.scaffolding.hit", "block.scaffolding.place", "block.scaffolding.step", "block.smoker.smoke", "block.sweet_berry_bush.break", "block.sweet_berry_bush.place", "entity.cat.beg_for_food",
                "entity.cat.eat", "entity.cat.stray_ambient", "entity.evoker.celebrate", "entity.fox.aggro", "entity.fox.ambient", "entity.fox.bite", "entity.fox.death", "entity.fox.eat",
                "entity.fox.hurt", "entity.fox.screech", "entity.fox.sleep", "entity.fox.sniff", "entity.fox.spit", "entity.mooshroom.convert", "entity.mooshroom.eat", "entity.mooshroom.milk",
                "entity.mooshroom.suspicious_milk", "entity.ocelot.ambient", "entity.ocelot.death", "entity.ocelot.hurt", "entity.panda.aggressive_ambient", "entity.panda.ambient", "entity.panda.bite", "entity.panda.cant_breed",
                "entity.panda.death", "entity.panda.eat", "entity.panda.hurt", "entity.panda.pre_sneeze", "entity.panda.sneeze", "entity.panda.step", "entity.panda.worried_ambient", "entity.parrot.imitate.guardian",
                "entity.parrot.imitate.pillager", "entity.parrot.imitate.ravager", "entity.pillager.ambient", "entity.pillager.celebrate", "entity.pillager.death", "entity.pillager.hurt", "entity.player.hurt_sweet_berry_bush", "entity.ravager.ambient",
                "entity.ravager.attack", "entity.ravager.celebrate", "entity.ravager.death", "entity.ravager.hurt", "entity.ravager.roar", "entity.ravager.step", "entity.ravager.stunned", "entity.villager.celebrate",
                "entity.villager.work_armorer", "entity.villager.work_butcher", "entity.villager.work_cartographer", "entity.villager.work_cleric", "entity.villager.work_farmer", "entity.villager.work_fisherman", "entity.villager.work_fletcher", "entity.villager.work_leatherworker",
                "entity.villager.work_librarian", "entity.villager.work_mason", "entity.villager.work_shepherd", "entity.villager.work_toolsmith"
        );
        putSame(map,
                "entity.villager.work_weaponsmith", "entity.vindicator.celebrate", "entity.wandering_trader.ambient", "entity.wandering_trader.death", "entity.wandering_trader.disappeared", "entity.wandering_trader.drink_milk", "entity.wandering_trader.drink_potion", "entity.wandering_trader.hurt",
                "entity.wandering_trader.no", "entity.wandering_trader.reappeared", "entity.wandering_trader.trade", "entity.wandering_trader.yes", "entity.witch.celebrate", "event.raid.horn", "item.book.page_turn", "item.book.put",
                "item.crop.plant", "item.crossbow.hit", "item.crossbow.loading_end", "item.crossbow.loading_middle", "item.crossbow.loading_start", "item.crossbow.quick_charge_1", "item.crossbow.quick_charge_2", "item.crossbow.quick_charge_3",
                "item.crossbow.shoot", "item.nether_wart.plant", "ui.cartography_table.take_result", "ui.loom.select_pattern", "ui.loom.take_result", "ui.stonecutter.select_recipe", "ui.stonecutter.take_result"
        );
        map.put("entity.parrot.imitate.panda", "entity.panda.ambient");
        map.put("item.sweet_berries.pick_from_bush", "block.sweet_berry_bush.pick_berries");
    }

    static void applyParticlesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyParticlesMap(map);
        putSame(map, "campfire_cosy_smoke", "campfire_signal_smoke", "composter", "falling_lava", "falling_water", "flash", "landing_lava", "sneeze");
    }

    static void applyLootsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1131PlatformImpl.applyLootsMap(map);
        removeAll(map, "blocks/fire", "blocks/nether_portal", "blocks/sign", "chests/village_blacksmith", "entities/mushroom_cow");
        putSame(map,
                "blocks/acacia_sign", "blocks/andesite_slab", "blocks/andesite_stairs", "blocks/andesite_wall", "blocks/bamboo", "blocks/bamboo_sapling", "blocks/barrel", "blocks/bell",
                "blocks/birch_sign", "blocks/blast_furnace", "blocks/brick_wall", "blocks/campfire", "blocks/cartography_table", "blocks/composter", "blocks/cornflower", "blocks/cut_red_sandstone_slab",
                "blocks/cut_sandstone_slab", "blocks/dark_oak_sign", "blocks/diorite_slab", "blocks/diorite_stairs", "blocks/diorite_wall", "blocks/end_stone_brick_slab", "blocks/end_stone_brick_stairs", "blocks/end_stone_brick_wall",
                "blocks/fletching_table", "blocks/granite_slab", "blocks/granite_stairs", "blocks/granite_wall", "blocks/grindstone", "blocks/jungle_sign", "blocks/lantern", "blocks/lectern",
                "blocks/lily_of_the_valley", "blocks/loom", "blocks/mossy_cobblestone_slab", "blocks/mossy_cobblestone_stairs", "blocks/mossy_stone_brick_slab", "blocks/mossy_stone_brick_stairs", "blocks/mossy_stone_brick_wall", "blocks/nether_brick_wall",
                "blocks/oak_sign", "blocks/polished_andesite_slab", "blocks/polished_andesite_stairs", "blocks/polished_diorite_slab", "blocks/polished_diorite_stairs", "blocks/polished_granite_slab", "blocks/polished_granite_stairs", "blocks/potted_bamboo",
                "blocks/potted_cornflower", "blocks/potted_lily_of_the_valley", "blocks/potted_wither_rose", "blocks/prismarine_wall", "blocks/red_nether_brick_slab", "blocks/red_nether_brick_stairs", "blocks/red_nether_brick_wall", "blocks/red_sandstone_wall",
                "blocks/sandstone_wall", "blocks/scaffolding", "blocks/smithing_table", "blocks/smoker", "blocks/smooth_quartz_slab", "blocks/smooth_quartz_stairs", "blocks/smooth_red_sandstone_slab", "blocks/smooth_red_sandstone_stairs",
                "blocks/smooth_sandstone_slab", "blocks/smooth_sandstone_stairs", "blocks/smooth_stone_slab", "blocks/spruce_sign", "blocks/stone_brick_wall", "blocks/stone_stairs", "blocks/stonecutter", "blocks/sweet_berry_bush",
                "blocks/wither_rose", "chests/pillager_outpost", "chests/village/village_armorer", "chests/village/village_butcher", "chests/village/village_cartographer", "chests/village/village_desert_house", "chests/village/village_fisher", "chests/village/village_fletcher",
                "chests/village/village_mason", "chests/village/village_plains_house", "chests/village/village_savanna_house", "chests/village/village_shepherd", "chests/village/village_snowy_house", "chests/village/village_taiga_house", "chests/village/village_tannery", "chests/village/village_temple",
                "chests/village/village_toolsmith", "chests/village/village_weaponsmith", "entities/armor_stand", "entities/cat", "entities/fox", "entities/illusioner", "entities/mooshroom", "entities/panda",
                "entities/pillager", "entities/player", "entities/ravager", "entities/trader_llama"
        );
        putSame(map,
                "entities/wandering_trader", "entities/wither", "gameplay/cat_morning_gift", "gameplay/hero_of_the_village/armorer_gift", "gameplay/hero_of_the_village/butcher_gift", "gameplay/hero_of_the_village/cartographer_gift", "gameplay/hero_of_the_village/cleric_gift", "gameplay/hero_of_the_village/farmer_gift",
                "gameplay/hero_of_the_village/fisherman_gift", "gameplay/hero_of_the_village/fletcher_gift", "gameplay/hero_of_the_village/leatherworker_gift", "gameplay/hero_of_the_village/librarian_gift", "gameplay/hero_of_the_village/mason_gift", "gameplay/hero_of_the_village/shepherd_gift", "gameplay/hero_of_the_village/toolsmith_gift", "gameplay/hero_of_the_village/weaponsmith_gift"
        );
    }

    static void applyBiomesMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyBiomesMap(map);
        putSame(map, "bamboo_jungle");
        map.put("bamboo_jungle_hills", "bamboo_jungle");
    }

    static void applyDecorationsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1120PlatformImpl.applyDecorationsMap(map);
        removeAll(map, "end_platform", "patch_melon_sparse");
        putSame(map,
                "bamboo", "bamboo_light", "bamboo_vegetation", "blue_ice", "freeze_top_layer", "iceberg_blue", "iceberg_packed", "kelp_cold",
                "kelp_warm", "patch_berry_common", "patch_berry_rare", "sea_pickle", "seagrass_cold", "seagrass_deep", "seagrass_deep_cold", "seagrass_deep_warm",
                "seagrass_normal", "seagrass_river", "seagrass_simple", "seagrass_swamp", "seagrass_warm", "trees_water", "trees_windswept_forest", "trees_windswept_hills",
                "trees_windswept_savanna", "void_start_platform", "warm_ocean_vegetation"
        );
    }

    static void applyStructuresMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyStructuresMap(map);
        removeAll(map,
                "end_city", "mineshaft_mesa", "ocean_ruin_cold", "ocean_ruin_warm", "shipwreck_beached", "village_desert", "village_plains", "village_savanna",
                "village_taiga"
        );
        putSame(map, "pillager_outpost");
        map.put("endcity", "end_city");
        map.put("ocean_ruin", "ocean_ruin_cold");
        map.put("village", "village_plains");
    }

    static void applyCommandsMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1131PlatformImpl.applyCommandsMap(map);
        putSame(map, "loot", "schedule", "teammsg", "tm");
    }

    static void applyDataMap(@NotNull Map<@NotNull String, @NotNull String> map) {
        Minecraft1130PlatformImpl.applyDataMap(map);
        removeAll(map, "sign/rotation", "sign/waterlogged", "wall_sign/facing", "wall_sign/waterlogged");
        putSame(map,
                "acacia_sign/rotation", "acacia_sign/waterlogged", "acacia_wall_sign/facing", "acacia_wall_sign/waterlogged", "andesite_slab/type", "andesite_slab/waterlogged", "andesite_stairs/facing", "andesite_stairs/half",
                "andesite_stairs/shape", "andesite_stairs/waterlogged", "andesite_wall/up", "andesite_wall/waterlogged", "bamboo/age", "bamboo/leaves", "bamboo/stage", "barrel/facing",
                "barrel/open", "bell/attachment", "bell/facing", "birch_sign/rotation", "birch_sign/waterlogged", "birch_wall_sign/facing", "birch_wall_sign/waterlogged", "blast_furnace/facing",
                "blast_furnace/lit", "brain_coral/waterlogged", "brick_wall/up", "brick_wall/waterlogged", "bubble_coral/waterlogged", "campfire/facing", "campfire/lit", "campfire/signal_fire",
                "campfire/waterlogged", "composter/level", "conduit/waterlogged", "cut_red_sandstone_slab/type", "cut_red_sandstone_slab/waterlogged", "cut_sandstone_slab/type", "cut_sandstone_slab/waterlogged", "dark_oak_sign/rotation",
                "dark_oak_sign/waterlogged", "dark_oak_wall_sign/facing", "dark_oak_wall_sign/waterlogged", "dead_brain_coral/waterlogged", "dead_bubble_coral/waterlogged", "dead_fire_coral/waterlogged", "dead_horn_coral/waterlogged", "dead_tube_coral/waterlogged",
                "diorite_slab/type", "diorite_slab/waterlogged", "diorite_stairs/facing", "diorite_stairs/half", "diorite_stairs/shape", "diorite_stairs/waterlogged", "diorite_wall/up", "diorite_wall/waterlogged",
                "end_stone_brick_slab/type", "end_stone_brick_slab/waterlogged", "end_stone_brick_stairs/facing", "end_stone_brick_stairs/half", "end_stone_brick_stairs/shape", "end_stone_brick_stairs/waterlogged", "end_stone_brick_wall/up", "end_stone_brick_wall/waterlogged",
                "fire_coral/waterlogged", "granite_slab/type", "granite_slab/waterlogged", "granite_stairs/facing", "granite_stairs/half", "granite_stairs/shape", "granite_stairs/waterlogged", "granite_wall/up",
                "granite_wall/waterlogged", "grindstone/face", "grindstone/facing", "horn_coral/waterlogged", "jungle_sign/rotation", "jungle_sign/waterlogged", "jungle_wall_sign/facing", "jungle_wall_sign/waterlogged",
                "lantern/hanging", "lectern/facing", "lectern/has_book", "lectern/powered", "loom/facing", "mossy_cobblestone_slab/type", "mossy_cobblestone_slab/waterlogged", "mossy_cobblestone_stairs/facing",
                "mossy_cobblestone_stairs/half", "mossy_cobblestone_stairs/shape", "mossy_cobblestone_stairs/waterlogged", "mossy_stone_brick_slab/type", "mossy_stone_brick_slab/waterlogged", "mossy_stone_brick_stairs/facing", "mossy_stone_brick_stairs/half", "mossy_stone_brick_stairs/shape",
                "mossy_stone_brick_stairs/waterlogged", "mossy_stone_brick_wall/up", "mossy_stone_brick_wall/waterlogged", "nether_brick_wall/up"
        );
        putSame(map,
                "nether_brick_wall/waterlogged", "oak_sign/rotation", "oak_sign/waterlogged", "oak_wall_sign/facing", "oak_wall_sign/waterlogged", "polished_andesite_slab/type", "polished_andesite_slab/waterlogged", "polished_andesite_stairs/facing",
                "polished_andesite_stairs/half", "polished_andesite_stairs/shape", "polished_andesite_stairs/waterlogged", "polished_diorite_slab/type", "polished_diorite_slab/waterlogged", "polished_diorite_stairs/facing", "polished_diorite_stairs/half", "polished_diorite_stairs/shape",
                "polished_diorite_stairs/waterlogged", "polished_granite_slab/type", "polished_granite_slab/waterlogged", "polished_granite_stairs/facing", "polished_granite_stairs/half", "polished_granite_stairs/shape", "polished_granite_stairs/waterlogged", "prismarine_wall/up",
                "prismarine_wall/waterlogged", "red_nether_brick_slab/type", "red_nether_brick_slab/waterlogged", "red_nether_brick_stairs/facing", "red_nether_brick_stairs/half", "red_nether_brick_stairs/shape", "red_nether_brick_stairs/waterlogged", "red_nether_brick_wall/up",
                "red_nether_brick_wall/waterlogged", "red_sandstone_wall/up", "red_sandstone_wall/waterlogged", "sandstone_wall/up", "sandstone_wall/waterlogged", "scaffolding/bottom", "scaffolding/distance", "scaffolding/waterlogged",
                "smoker/facing", "smoker/lit", "smooth_quartz_slab/type", "smooth_quartz_slab/waterlogged", "smooth_quartz_stairs/facing", "smooth_quartz_stairs/half", "smooth_quartz_stairs/shape", "smooth_quartz_stairs/waterlogged",
                "smooth_red_sandstone_slab/type", "smooth_red_sandstone_slab/waterlogged", "smooth_red_sandstone_stairs/facing", "smooth_red_sandstone_stairs/half", "smooth_red_sandstone_stairs/shape", "smooth_red_sandstone_stairs/waterlogged", "smooth_sandstone_slab/type", "smooth_sandstone_slab/waterlogged",
                "smooth_sandstone_stairs/facing", "smooth_sandstone_stairs/half", "smooth_sandstone_stairs/shape", "smooth_sandstone_stairs/waterlogged", "smooth_stone_slab/type", "smooth_stone_slab/waterlogged", "spruce_sign/rotation", "spruce_sign/waterlogged",
                "spruce_wall_sign/facing", "spruce_wall_sign/waterlogged", "stone_brick_wall/up", "stone_brick_wall/waterlogged", "stone_stairs/facing", "stone_stairs/half", "stone_stairs/shape", "stone_stairs/waterlogged",
                "stonecutter/facing", "sweet_berry_bush/age", "tnt/unstable", "tube_coral/waterlogged"
        );
        map.put("generic.attack_knockback", "generic/attack_knockback");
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
        private @Nullable SoundsEvent event;
        private @Nullable SoundsItem item;
        private @Nullable Minecraft1130Platform.SoundsMusic music;
        private @Nullable Minecraft172Platform.SoundsMusicDisc musicDisc;
        private @Nullable SoundsUi ui;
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
        public @NotNull SoundsEvent event() {
            if (this.event == null) {
                this.event = new SoundsEventImpl(this.nexo);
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
        public @NotNull SoundsUi ui() {
            if (this.ui == null) {
                this.ui = new SoundsUiImpl(this.nexo);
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
        private @Nullable LootsChest chest;
        private @Nullable LootsEntity entity;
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

        @Override
        public @NotNull LootsGameplay gameplay() {
            if (this.gameplay == null) {
                this.gameplay = new LootsGameplayImpl(this.nexo);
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
        private @Nullable Minecraft161Platform.ImagesMap map;
        private @Nullable Minecraft180Platform.ImagesMisc misc;
        private @Nullable ImagesMobEffect mobEffect;
        private @Nullable Minecraft1130Platform.ImagesModels models;
        private @Nullable ImagesPainting painting;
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
        public @NotNull Minecraft161Platform.ImagesMap map() {
            if (this.map == null) {
                this.map = new Minecraft161PlatformImpl.ImagesMapImpl(this.nexo);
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
        public @NotNull ImagesMobEffect mobEffect() {
            if (this.mobEffect == null) {
                this.mobEffect = new ImagesMobEffectImpl(this.nexo);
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
        public @NotNull ImagesPainting painting() {
            if (this.painting == null) {
                this.painting = new ImagesPaintingImpl(this.nexo);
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
        private @Nullable RecipeTags recipe;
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
        public @NotNull RecipeTags recipe() {
            if (this.recipe == null) {
                this.recipe = new RecipeTagsImpl();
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
        private @Nullable Minecraft1130Platform.BlockShapes blockShape;
        private @Nullable Minecraft190Platform.BlockSounds blockSound;
        private @Nullable Minecraft100Platform.BlockColors blockColor;
        private @Nullable Minecraft1120Platform.BlockMobilities blockMobility;
        private @Nullable Minecraft100Platform.ItemRarities itemRarity;
        private @Nullable Minecraft190Platform.FluidSounds fluidSound;
        private @Nullable Minecraft190Platform.SoundChannels soundChannel;
        private @Nullable Minecraft1130Platform.BiomeColors biomeColor;
        private @Nullable Minecraft172Platform.BiomeSounds biomeSound;
        private @Nullable Minecraft100Platform.BiomePrecipitations biomePrecipitation;
        private @Nullable SpawnCategories spawnCategory;
        private @Nullable Minecraft180Platform.RenderLayers renderLayer;
        private @Nullable Minecraft190Platform.ModelTransforms modelTransform;
        private @Nullable Minecraft100Platform.ModelLights modelLight;
        private @Nullable Minecraft100Platform.LightLayers lightLayer;
        private @Nullable Minecraft150Platform.Signals signal;

        public KeysImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Minecraft1130Platform.BlockShapes blockShape() {
            if (this.blockShape == null) {
                this.blockShape = new Minecraft1130PlatformImpl.BlockShapesImpl(this.nexo);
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
        public @NotNull Minecraft172Platform.BiomeSounds biomeSound() {
            if (this.biomeSound == null) {
                this.biomeSound = new Minecraft172PlatformImpl.BiomeSoundsImpl(this.nexo);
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
        public @NotNull Minecraft180Platform.RenderLayers renderLayer() {
            if (this.renderLayer == null) {
                this.renderLayer = new Minecraft180PlatformImpl.RenderLayersImpl(this.nexo);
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
        private @Nullable Minecraft1130Platform.ColorsMap map;
        private @Nullable ColorsSign sign;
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
        public @NotNull Minecraft1130Platform.ColorsMap map() {
            if (this.map == null) {
                this.map = new Minecraft1130PlatformImpl.ColorsMapImpl();
            }
            return this.map;
        }

        @Override
        public @NotNull ColorsSign sign() {
            if (this.sign == null) {
                this.sign = new ColorsSignImpl();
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

    static class BlocksImpl extends Minecraft1131PlatformImpl.BlocksImpl implements Blocks {

        public BlocksImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaSign() {
            return get("acacia_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> acaciaWallSign() {
            return get("acacia_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> andesiteSlab() {
            return get("andesite_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> andesiteStairs() {
            return get("andesite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> andesiteWall() {
            return get("andesite_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bamboo() {
            return get("bamboo");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bambooSapling() {
            return get("bamboo_sapling");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> barrel() {
            return get("barrel");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> bell() {
            return get("bell");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchSign() {
            return get("birch_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> birchWallSign() {
            return get("birch_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> blastFurnace() {
            return get("blast_furnace");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> brickWall() {
            return get("brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> campfire() {
            return get("campfire");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cartographyTable() {
            return get("cartography_table");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> composter() {
            return get("composter");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cornflower() {
            return get("cornflower");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cutRedSandstoneSlab() {
            return get("cut_red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> cutSandstoneSlab() {
            return get("cut_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakSign() {
            return get("dark_oak_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> darkOakWallSign() {
            return get("dark_oak_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dioriteSlab() {
            return get("diorite_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dioriteStairs() {
            return get("diorite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> dioriteWall() {
            return get("diorite_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endStoneBrickSlab() {
            return get("end_stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endStoneBrickStairs() {
            return get("end_stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> endStoneBrickWall() {
            return get("end_stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> fletchingTable() {
            return get("fletching_table");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> graniteSlab() {
            return get("granite_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> graniteStairs() {
            return get("granite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> graniteWall() {
            return get("granite_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> grindstone() {
            return get("grindstone");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jigsaw() {
            return get("jigsaw");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleSign() {
            return get("jungle_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> jungleWallSign() {
            return get("jungle_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lantern() {
            return get("lantern");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lectern() {
            return get("lectern");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> lilyOfTheValley() {
            return get("lily_of_the_valley");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> loom() {
            return get("loom");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossyCobblestoneSlab() {
            return get("mossy_cobblestone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossyCobblestoneStairs() {
            return get("mossy_cobblestone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossyStoneBrickSlab() {
            return get("mossy_stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossyStoneBrickStairs() {
            return get("mossy_stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> mossyStoneBrickWall() {
            return get("mossy_stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> netherBrickWall() {
            return get("nether_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedAndesiteSlab() {
            return get("polished_andesite_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedAndesiteStairs() {
            return get("polished_andesite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedDioriteSlab() {
            return get("polished_diorite_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedDioriteStairs() {
            return get("polished_diorite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedGraniteSlab() {
            return get("polished_granite_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> polishedGraniteStairs() {
            return get("polished_granite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedBamboo() {
            return get("potted_bamboo");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedCornflower() {
            return get("potted_cornflower");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedLilyOfTheValley() {
            return get("potted_lily_of_the_valley");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> pottedWitherRose() {
            return get("potted_wither_rose");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> prismarineWall() {
            return get("prismarine_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redNetherBrickSlab() {
            return get("red_nether_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redNetherBrickStairs() {
            return get("red_nether_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redNetherBrickWall() {
            return get("red_nether_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> redSandstoneWall() {
            return get("red_sandstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sandstoneWall() {
            return get("sandstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> scaffolding() {
            return get("scaffolding");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smithingTable() {
            return get("smithing_table");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoker() {
            return get("smoker");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothQuartzSlab() {
            return get("smooth_quartz_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothQuartzStairs() {
            return get("smooth_quartz_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothRedSandstoneSlab() {
            return get("smooth_red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothRedSandstoneStairs() {
            return get("smooth_red_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothSandstoneSlab() {
            return get("smooth_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> smoothSandstoneStairs() {
            return get("smooth_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceSign() {
            return get("spruce_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> spruceWallSign() {
            return get("spruce_wall_sign");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stoneBrickWall() {
            return get("stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stoneStairs() {
            return get("stone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> stonecutter() {
            return get("stonecutter");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> sweetBerryBush() {
            return get("sweet_berry_bush");
        }

        @Override
        public @NotNull Feature.Identity<BlockBase> witherRose() {
            return get("wither_rose");
        }

    }

    static class ItemsImpl extends Minecraft1131PlatformImpl.ItemsImpl implements Items {

        public ItemsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> acaciaSign() {
            return get("acacia_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> air() {
            return get("air");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> andesiteSlab() {
            return get("andesite_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> andesiteStairs() {
            return get("andesite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> andesiteWall() {
            return get("andesite_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bamboo() {
            return get("bamboo");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> barrel() {
            return get("barrel");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> bell() {
            return get("bell");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> birchSign() {
            return get("birch_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blackDye() {
            return get("black_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blastFurnace() {
            return get("blast_furnace");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> blueDye() {
            return get("blue_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brickWall() {
            return get("brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> brownDye() {
            return get("brown_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> campfire() {
            return get("campfire");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cartographyTable() {
            return get("cartography_table");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> catSpawnEgg() {
            return get("cat_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> composter() {
            return get("composter");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cornflower() {
            return get("cornflower");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> creeperBannerPattern() {
            return get("creeper_banner_pattern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> crossbow() {
            return get("crossbow");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cutRedSandstoneSlab() {
            return get("cut_red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> cutSandstoneSlab() {
            return get("cut_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> darkOakSign() {
            return get("dark_oak_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dioriteSlab() {
            return get("diorite_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dioriteStairs() {
            return get("diorite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> dioriteWall() {
            return get("diorite_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endStoneBrickSlab() {
            return get("end_stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endStoneBrickStairs() {
            return get("end_stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> endStoneBrickWall() {
            return get("end_stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> fletchingTable() {
            return get("fletching_table");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> flowerBannerPattern() {
            return get("flower_banner_pattern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> foxSpawnEgg() {
            return get("fox_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> globeBannerPattern() {
            return get("globe_banner_pattern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> graniteSlab() {
            return get("granite_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> graniteStairs() {
            return get("granite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> graniteWall() {
            return get("granite_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> grindstone() {
            return get("grindstone");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jigsaw() {
            return get("jigsaw");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> jungleSign() {
            return get("jungle_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lantern() {
            return get("lantern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> leatherHorseArmor() {
            return get("leather_horse_armor");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lectern() {
            return get("lectern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> lilyOfTheValley() {
            return get("lily_of_the_valley");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> loom() {
            return get("loom");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mojangBannerPattern() {
            return get("mojang_banner_pattern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossyCobblestoneSlab() {
            return get("mossy_cobblestone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossyCobblestoneStairs() {
            return get("mossy_cobblestone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossyStoneBrickSlab() {
            return get("mossy_stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossyStoneBrickStairs() {
            return get("mossy_stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> mossyStoneBrickWall() {
            return get("mossy_stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> netherBrickWall() {
            return get("nether_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pandaSpawnEgg() {
            return get("panda_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> pillagerSpawnEgg() {
            return get("pillager_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedAndesiteSlab() {
            return get("polished_andesite_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedAndesiteStairs() {
            return get("polished_andesite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedDioriteSlab() {
            return get("polished_diorite_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedDioriteStairs() {
            return get("polished_diorite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedGraniteSlab() {
            return get("polished_granite_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> polishedGraniteStairs() {
            return get("polished_granite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> prismarineWall() {
            return get("prismarine_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> ravagerSpawnEgg() {
            return get("ravager_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redNetherBrickSlab() {
            return get("red_nether_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redNetherBrickStairs() {
            return get("red_nether_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redNetherBrickWall() {
            return get("red_nether_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> redSandstoneWall() {
            return get("red_sandstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sandstoneWall() {
            return get("sandstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> scaffolding() {
            return get("scaffolding");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> skullBannerPattern() {
            return get("skull_banner_pattern");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smithingTable() {
            return get("smithing_table");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoker() {
            return get("smoker");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothQuartzSlab() {
            return get("smooth_quartz_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothQuartzStairs() {
            return get("smooth_quartz_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothRedSandstoneSlab() {
            return get("smooth_red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothRedSandstoneStairs() {
            return get("smooth_red_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothSandstoneSlab() {
            return get("smooth_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> smoothSandstoneStairs() {
            return get("smooth_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> spruceSign() {
            return get("spruce_sign");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneBrickWall() {
            return get("stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stoneStairs() {
            return get("stone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> stonecutter() {
            return get("stonecutter");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> suspiciousStew() {
            return get("suspicious_stew");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> sweetBerries() {
            return get("sweet_berries");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> traderLlamaSpawnEgg() {
            return get("trader_llama_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> wanderingTraderSpawnEgg() {
            return get("wandering_trader_spawn_egg");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> whiteDye() {
            return get("white_dye");
        }

        @Override
        public @NotNull Feature.Identity<ItemBase> witherRose() {
            return get("wither_rose");
        }

    }

    static class EntitiesImpl extends Minecraft1130PlatformImpl.EntitiesImpl implements Entities {

        public EntitiesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> cat() {
            return get("cat");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> fox() {
            return get("fox");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> panda() {
            return get("panda");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> pillager() {
            return get("pillager");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> ravager() {
            return get("ravager");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> traderLlama() {
            return get("trader_llama");
        }

        @Override
        public @NotNull Feature.Identity<EntityBase> wanderingTrader() {
            return get("wandering_trader");
        }

    }

    static class SoundsBlockImpl extends Minecraft1130PlatformImpl.SoundsBlockImpl implements SoundsBlock {

        public SoundsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooBreak() {
            return get("block.bamboo.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooFall() {
            return get("block.bamboo.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooHit() {
            return get("block.bamboo.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooPlace() {
            return get("block.bamboo.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooStep() {
            return get("block.bamboo.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooSaplingBreak() {
            return get("block.bamboo_sapling.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooSaplingHit() {
            return get("block.bamboo_sapling.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bambooSaplingPlace() {
            return get("block.bamboo_sapling.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> barrelClose() {
            return get("block.barrel.close");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> barrelOpen() {
            return get("block.barrel.open");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bellResonate() {
            return get("block.bell.resonate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bellUse() {
            return get("block.bell.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> blastfurnaceFireCrackle() {
            return get("block.blastfurnace.fire_crackle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> campfireCrackle() {
            return get("block.campfire.crackle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> composterEmpty() {
            return get("block.composter.empty");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> composterFill() {
            return get("block.composter.fill");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> composterFillSuccess() {
            return get("block.composter.fill_success");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> composterReady() {
            return get("block.composter.ready");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cropBreak() {
            return get("block.crop.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> grindstoneUse() {
            return get("block.grindstone.use");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lanternBreak() {
            return get("block.lantern.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lanternFall() {
            return get("block.lantern.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lanternHit() {
            return get("block.lantern.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lanternPlace() {
            return get("block.lantern.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> lanternStep() {
            return get("block.lantern.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWartBreak() {
            return get("block.nether_wart.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockBanjo() {
            return get("block.note_block.banjo");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockBit() {
            return get("block.note_block.bit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockCowBell() {
            return get("block.note_block.cow_bell");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockDidgeridoo() {
            return get("block.note_block.didgeridoo");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> noteBlockIronXylophone() {
            return get("block.note_block.iron_xylophone");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> scaffoldingBreak() {
            return get("block.scaffolding.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> scaffoldingFall() {
            return get("block.scaffolding.fall");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> scaffoldingHit() {
            return get("block.scaffolding.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> scaffoldingPlace() {
            return get("block.scaffolding.place");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> scaffoldingStep() {
            return get("block.scaffolding.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> smokerSmoke() {
            return get("block.smoker.smoke");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sweetBerryBushBreak() {
            return get("block.sweet_berry_bush.break");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sweetBerryBushPlace() {
            return get("block.sweet_berry_bush.place");
        }

    }

    static class SoundsEntityImpl extends Minecraft1130PlatformImpl.SoundsEntityImpl implements SoundsEntity {

        public SoundsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catBegForFood() {
            return get("entity.cat.beg_for_food");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catEat() {
            return get("entity.cat.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> catStrayAmbient() {
            return get("entity.cat.stray_ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> evokerCelebrate() {
            return get("entity.evoker.celebrate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> foxAggro() {
            return get("entity.fox.aggro");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> foxAmbient() {
            return get("entity.fox.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> foxBite() {
            return get("entity.fox.bite");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> foxDeath() {
            return get("entity.fox.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> foxEat() {
            return get("entity.fox.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> foxHurt() {
            return get("entity.fox.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> foxScreech() {
            return get("entity.fox.screech");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> foxSleep() {
            return get("entity.fox.sleep");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> foxSniff() {
            return get("entity.fox.sniff");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> foxSpit() {
            return get("entity.fox.spit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mooshroomConvert() {
            return get("entity.mooshroom.convert");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mooshroomEat() {
            return get("entity.mooshroom.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mooshroomMilk() {
            return get("entity.mooshroom.milk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> mooshroomSuspiciousMilk() {
            return get("entity.mooshroom.suspicious_milk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ocelotAmbient() {
            return get("entity.ocelot.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ocelotDeath() {
            return get("entity.ocelot.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ocelotHurt() {
            return get("entity.ocelot.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pandaAggressiveAmbient() {
            return get("entity.panda.aggressive_ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pandaAmbient() {
            return get("entity.panda.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pandaBite() {
            return get("entity.panda.bite");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pandaCantBreed() {
            return get("entity.panda.cant_breed");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pandaDeath() {
            return get("entity.panda.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pandaEat() {
            return get("entity.panda.eat");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pandaHurt() {
            return get("entity.panda.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pandaPreSneeze() {
            return get("entity.panda.pre_sneeze");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pandaSneeze() {
            return get("entity.panda.sneeze");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pandaStep() {
            return get("entity.panda.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pandaWorriedAmbient() {
            return get("entity.panda.worried_ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateGuardian() {
            return get("entity.parrot.imitate.guardian");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitatePanda() {
            return get("entity.panda.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitatePillager() {
            return get("entity.parrot.imitate.pillager");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> parrotImitateRavager() {
            return get("entity.parrot.imitate.ravager");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pillagerAmbient() {
            return get("entity.pillager.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pillagerCelebrate() {
            return get("entity.pillager.celebrate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pillagerDeath() {
            return get("entity.pillager.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> pillagerHurt() {
            return get("entity.pillager.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> playerHurtSweetBerryBush() {
            return get("entity.player.hurt_sweet_berry_bush");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ravagerAmbient() {
            return get("entity.ravager.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ravagerAttack() {
            return get("entity.ravager.attack");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ravagerCelebrate() {
            return get("entity.ravager.celebrate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ravagerDeath() {
            return get("entity.ravager.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ravagerHurt() {
            return get("entity.ravager.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ravagerRoar() {
            return get("entity.ravager.roar");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ravagerStep() {
            return get("entity.ravager.step");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> ravagerStunned() {
            return get("entity.ravager.stunned");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerCelebrate() {
            return get("entity.villager.celebrate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerWorkArmorer() {
            return get("entity.villager.work_armorer");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerWorkButcher() {
            return get("entity.villager.work_butcher");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerWorkCartographer() {
            return get("entity.villager.work_cartographer");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerWorkCleric() {
            return get("entity.villager.work_cleric");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerWorkFarmer() {
            return get("entity.villager.work_farmer");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerWorkFisherman() {
            return get("entity.villager.work_fisherman");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerWorkFletcher() {
            return get("entity.villager.work_fletcher");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerWorkLeatherworker() {
            return get("entity.villager.work_leatherworker");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerWorkLibrarian() {
            return get("entity.villager.work_librarian");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerWorkMason() {
            return get("entity.villager.work_mason");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerWorkShepherd() {
            return get("entity.villager.work_shepherd");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerWorkToolsmith() {
            return get("entity.villager.work_toolsmith");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> villagerWorkWeaponsmith() {
            return get("entity.villager.work_weaponsmith");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> vindicatorCelebrate() {
            return get("entity.vindicator.celebrate");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wanderingTraderAmbient() {
            return get("entity.wandering_trader.ambient");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wanderingTraderDeath() {
            return get("entity.wandering_trader.death");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wanderingTraderDisappeared() {
            return get("entity.wandering_trader.disappeared");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wanderingTraderDrinkMilk() {
            return get("entity.wandering_trader.drink_milk");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wanderingTraderDrinkPotion() {
            return get("entity.wandering_trader.drink_potion");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wanderingTraderHurt() {
            return get("entity.wandering_trader.hurt");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wanderingTraderNo() {
            return get("entity.wandering_trader.no");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wanderingTraderReappeared() {
            return get("entity.wandering_trader.reappeared");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wanderingTraderTrade() {
            return get("entity.wandering_trader.trade");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> wanderingTraderYes() {
            return get("entity.wandering_trader.yes");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> witchCelebrate() {
            return get("entity.witch.celebrate");
        }

    }

    static class SoundsEventImpl implements SoundsEvent {

        protected final @NotNull NexoMinecraft nexo;

        public SoundsEventImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> raidHorn() {
            return get("event.raid.horn");
        }

        protected @NotNull Feature.Identity<SoundBase> get(@NotNull String id) {
            return this.nexo.features().get(Feature.Type.SOUND, Location.of("minecraft", id));
        }

    }

    static class SoundsItemImpl extends Minecraft1130PlatformImpl.SoundsItemImpl implements SoundsItem {

        public SoundsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bookPageTurn() {
            return get("item.book.page_turn");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> bookPut() {
            return get("item.book.put");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cropPlant() {
            return get("item.crop.plant");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> crossbowHit() {
            return get("item.crossbow.hit");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> crossbowLoadingEnd() {
            return get("item.crossbow.loading_end");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> crossbowLoadingMiddle() {
            return get("item.crossbow.loading_middle");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> crossbowLoadingStart() {
            return get("item.crossbow.loading_start");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> crossbowQuickCharge1() {
            return get("item.crossbow.quick_charge_1");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> crossbowQuickCharge2() {
            return get("item.crossbow.quick_charge_2");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> crossbowQuickCharge3() {
            return get("item.crossbow.quick_charge_3");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> crossbowShoot() {
            return get("item.crossbow.shoot");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> netherWartPlant() {
            return get("item.nether_wart.plant");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> sweetBerriesPickFromBush() {
            return get("block.sweet_berry_bush.pick_berries");
        }

    }

    static class SoundsUiImpl extends Minecraft1120PlatformImpl.SoundsUiImpl implements SoundsUi {

        public SoundsUiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> cartographyTableTakeResult() {
            return get("ui.cartography_table.take_result");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> loomSelectPattern() {
            return get("ui.loom.select_pattern");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> loomTakeResult() {
            return get("ui.loom.take_result");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stonecutterSelectRecipe() {
            return get("ui.stonecutter.select_recipe");
        }

        @Override
        public @NotNull Feature.Identity<SoundBase> stonecutterTakeResult() {
            return get("ui.stonecutter.take_result");
        }

    }

    static class ParticlesImpl extends Minecraft1130PlatformImpl.ParticlesImpl implements Particles {

        public ParticlesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> campfireCosySmoke() {
            return get("campfire_cosy_smoke");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> campfireSignalSmoke() {
            return get("campfire_signal_smoke");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> composter() {
            return get("composter");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingLava() {
            return get("falling_lava");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> fallingWater() {
            return get("falling_water");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> flash() {
            return get("flash");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> landingLava() {
            return get("landing_lava");
        }

        @Override
        public @NotNull Feature.Identity<ParticleBase> sneeze() {
            return get("sneeze");
        }

    }

    static class LootsBlockImpl extends Minecraft1131PlatformImpl.LootsBlockImpl implements LootsBlock {

        public LootsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> acaciaSign() {
            return get("blocks/acacia_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> andesiteSlab() {
            return get("blocks/andesite_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> andesiteStairs() {
            return get("blocks/andesite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> andesiteWall() {
            return get("blocks/andesite_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bamboo() {
            return get("blocks/bamboo");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bambooSapling() {
            return get("blocks/bamboo_sapling");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> barrel() {
            return get("blocks/barrel");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> bell() {
            return get("blocks/bell");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> birchSign() {
            return get("blocks/birch_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> blastFurnace() {
            return get("blocks/blast_furnace");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> brickWall() {
            return get("blocks/brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> campfire() {
            return get("blocks/campfire");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cartographyTable() {
            return get("blocks/cartography_table");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> composter() {
            return get("blocks/composter");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cornflower() {
            return get("blocks/cornflower");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cutRedSandstoneSlab() {
            return get("blocks/cut_red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cutSandstoneSlab() {
            return get("blocks/cut_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> darkOakSign() {
            return get("blocks/dark_oak_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dioriteSlab() {
            return get("blocks/diorite_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dioriteStairs() {
            return get("blocks/diorite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> dioriteWall() {
            return get("blocks/diorite_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> endStoneBrickSlab() {
            return get("blocks/end_stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> endStoneBrickStairs() {
            return get("blocks/end_stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> endStoneBrickWall() {
            return get("blocks/end_stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> fletchingTable() {
            return get("blocks/fletching_table");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> graniteSlab() {
            return get("blocks/granite_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> graniteStairs() {
            return get("blocks/granite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> graniteWall() {
            return get("blocks/granite_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> grindstone() {
            return get("blocks/grindstone");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> jungleSign() {
            return get("blocks/jungle_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lantern() {
            return get("blocks/lantern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lectern() {
            return get("blocks/lectern");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> lilyOfTheValley() {
            return get("blocks/lily_of_the_valley");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> loom() {
            return get("blocks/loom");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mossyCobblestoneSlab() {
            return get("blocks/mossy_cobblestone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mossyCobblestoneStairs() {
            return get("blocks/mossy_cobblestone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mossyStoneBrickSlab() {
            return get("blocks/mossy_stone_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mossyStoneBrickStairs() {
            return get("blocks/mossy_stone_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> mossyStoneBrickWall() {
            return get("blocks/mossy_stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> netherBrickWall() {
            return get("blocks/nether_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedAndesiteSlab() {
            return get("blocks/polished_andesite_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedAndesiteStairs() {
            return get("blocks/polished_andesite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedDioriteSlab() {
            return get("blocks/polished_diorite_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedDioriteStairs() {
            return get("blocks/polished_diorite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedGraniteSlab() {
            return get("blocks/polished_granite_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> polishedGraniteStairs() {
            return get("blocks/polished_granite_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedBamboo() {
            return get("blocks/potted_bamboo");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedCornflower() {
            return get("blocks/potted_cornflower");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedLilyOfTheValley() {
            return get("blocks/potted_lily_of_the_valley");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pottedWitherRose() {
            return get("blocks/potted_wither_rose");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> prismarineWall() {
            return get("blocks/prismarine_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redNetherBrickSlab() {
            return get("blocks/red_nether_brick_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redNetherBrickStairs() {
            return get("blocks/red_nether_brick_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redNetherBrickWall() {
            return get("blocks/red_nether_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> redSandstoneWall() {
            return get("blocks/red_sandstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sandstoneWall() {
            return get("blocks/sandstone_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> scaffolding() {
            return get("blocks/scaffolding");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smithingTable() {
            return get("blocks/smithing_table");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smoker() {
            return get("blocks/smoker");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smoothQuartzSlab() {
            return get("blocks/smooth_quartz_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smoothQuartzStairs() {
            return get("blocks/smooth_quartz_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smoothRedSandstoneSlab() {
            return get("blocks/smooth_red_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smoothRedSandstoneStairs() {
            return get("blocks/smooth_red_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smoothSandstoneSlab() {
            return get("blocks/smooth_sandstone_slab");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> smoothSandstoneStairs() {
            return get("blocks/smooth_sandstone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> spruceSign() {
            return get("blocks/spruce_sign");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> stoneBrickWall() {
            return get("blocks/stone_brick_wall");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> stoneStairs() {
            return get("blocks/stone_stairs");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> stonecutter() {
            return get("blocks/stonecutter");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> sweetBerryBush() {
            return get("blocks/sweet_berry_bush");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> witherRose() {
            return get("blocks/wither_rose");
        }

    }

    static class LootsChestImpl extends Minecraft1130PlatformImpl.LootsChestImpl implements LootsChest {

        public LootsChestImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pillagerOutpost() {
            return get("chests/pillager_outpost");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageArmorer() {
            return get("chests/village/village_armorer");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageButcher() {
            return get("chests/village/village_butcher");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageCartographer() {
            return get("chests/village/village_cartographer");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageDesertHouse() {
            return get("chests/village/village_desert_house");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageFisher() {
            return get("chests/village/village_fisher");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageFletcher() {
            return get("chests/village/village_fletcher");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageMason() {
            return get("chests/village/village_mason");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillagePlainsHouse() {
            return get("chests/village/village_plains_house");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageSavannaHouse() {
            return get("chests/village/village_savanna_house");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageShepherd() {
            return get("chests/village/village_shepherd");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageSnowyHouse() {
            return get("chests/village/village_snowy_house");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageTaigaHouse() {
            return get("chests/village/village_taiga_house");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageTannery() {
            return get("chests/village/village_tannery");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageTemple() {
            return get("chests/village/village_temple");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> villageVillageToolsmith() {
            return get("chests/village/village_toolsmith");
        }

    }

    static class LootsEntityImpl extends Minecraft1130PlatformImpl.LootsEntityImpl implements LootsEntity {

        public LootsEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> cat() {
            return get("entities/cat");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> fox() {
            return get("entities/fox");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> illusioner() {
            return get("entities/illusioner");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> panda() {
            return get("entities/panda");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> pillager() {
            return get("entities/pillager");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> player() {
            return get("entities/player");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> ravager() {
            return get("entities/ravager");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> traderLlama() {
            return get("entities/trader_llama");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> wanderingTrader() {
            return get("entities/wandering_trader");
        }

    }

    static class LootsGameplayImpl extends Minecraft172PlatformImpl.LootsGameplayImpl implements LootsGameplay {

        public LootsGameplayImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<LootBase> catMorningGift() {
            return get("gameplay/cat_morning_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageArmorerGift() {
            return get("gameplay/hero_of_the_village/armorer_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageButcherGift() {
            return get("gameplay/hero_of_the_village/butcher_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageCartographerGift() {
            return get("gameplay/hero_of_the_village/cartographer_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageClericGift() {
            return get("gameplay/hero_of_the_village/cleric_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageFarmerGift() {
            return get("gameplay/hero_of_the_village/farmer_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageFishermanGift() {
            return get("gameplay/hero_of_the_village/fisherman_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageFletcherGift() {
            return get("gameplay/hero_of_the_village/fletcher_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageLeatherworkerGift() {
            return get("gameplay/hero_of_the_village/leatherworker_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageLibrarianGift() {
            return get("gameplay/hero_of_the_village/librarian_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageMasonGift() {
            return get("gameplay/hero_of_the_village/mason_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageShepherdGift() {
            return get("gameplay/hero_of_the_village/shepherd_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageToolsmithGift() {
            return get("gameplay/hero_of_the_village/toolsmith_gift");
        }

        @Override
        public @NotNull Feature.Identity<LootBase> heroOfTheVillageWeaponsmithGift() {
            return get("gameplay/hero_of_the_village/weaponsmith_gift");
        }

    }

    static class BiomesImpl extends Minecraft1130PlatformImpl.BiomesImpl implements Biomes {

        public BiomesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> bambooJungle() {
            return get("bamboo_jungle");
        }

        @Override
        public @NotNull Feature.Identity<BiomeBase> bambooJungleHills() {
            return get("bamboo_jungle");
        }

    }

    static class DecorationsImpl extends Minecraft1120PlatformImpl.DecorationsImpl implements Decorations {

        public DecorationsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> bamboo() {
            return get("bamboo");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> bambooLight() {
            return get("bamboo_light");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> bambooVegetation() {
            return get("bamboo_vegetation");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> blueIce() {
            return get("blue_ice");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> freezeTopLayer() {
            return get("freeze_top_layer");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> icebergBlue() {
            return get("iceberg_blue");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> icebergPacked() {
            return get("iceberg_packed");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> kelpCold() {
            return get("kelp_cold");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> kelpWarm() {
            return get("kelp_warm");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchBerryCommon() {
            return get("patch_berry_common");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> patchBerryRare() {
            return get("patch_berry_rare");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seaPickle() {
            return get("sea_pickle");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassCold() {
            return get("seagrass_cold");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassDeep() {
            return get("seagrass_deep");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassDeepCold() {
            return get("seagrass_deep_cold");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassDeepWarm() {
            return get("seagrass_deep_warm");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassNormal() {
            return get("seagrass_normal");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassRiver() {
            return get("seagrass_river");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassSimple() {
            return get("seagrass_simple");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassSwamp() {
            return get("seagrass_swamp");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> seagrassWarm() {
            return get("seagrass_warm");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesWater() {
            return get("trees_water");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesWindsweptForest() {
            return get("trees_windswept_forest");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesWindsweptHills() {
            return get("trees_windswept_hills");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> treesWindsweptSavanna() {
            return get("trees_windswept_savanna");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> voidStartPlatform() {
            return get("void_start_platform");
        }

        @Override
        public @NotNull Feature.Identity<DecorationBase> warmOceanVegetation() {
            return get("warm_ocean_vegetation");
        }

    }

    static class StructuresImpl extends Minecraft1130PlatformImpl.StructuresImpl implements Structures {

        public StructuresImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> endcity() {
            return get("end_city");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> oceanRuin() {
            return get("ocean_ruin_cold");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> pillagerOutpost() {
            return get("pillager_outpost");
        }

        @Override
        public @NotNull Feature.Identity<StructureBase> village() {
            return get("village_plains");
        }

    }

    static class CommandsImpl extends Minecraft1131PlatformImpl.CommandsImpl implements Commands {

        public CommandsImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> loot() {
            return get("loot");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> schedule() {
            return get("schedule");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> teammsg() {
            return get("teammsg");
        }

        @Override
        public @NotNull Feature.Identity<CommandBase> tm() {
            return get("tm");
        }

    }

    static class AttributesImpl extends Minecraft1120PlatformImpl.AttributesImpl implements Attributes {

        public AttributesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase<Double>> genericAttackKnockback() {
            return getDouble("generic/attack_knockback");
        }

    }

    static class PropertiesBlockImpl extends Minecraft1130PlatformImpl.PropertiesBlockImpl implements PropertiesBlock {

        public PropertiesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSignRotation() {
            return getConstrained("acacia_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSignWaterlogged() {
            return getConstrained("acacia_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallSignFacing() {
            return getConstrained("acacia_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallSignWaterlogged() {
            return getConstrained("acacia_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteSlabType() {
            return getConstrained("andesite_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteSlabWaterlogged() {
            return getConstrained("andesite_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsFacing() {
            return getConstrained("andesite_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsHalf() {
            return getConstrained("andesite_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsShape() {
            return getConstrained("andesite_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsWaterlogged() {
            return getConstrained("andesite_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallUp() {
            return getConstrained("andesite_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallWaterlogged() {
            return getConstrained("andesite_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooAge() {
            return getConstrained("bamboo/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooLeaves() {
            return getConstrained("bamboo/leaves");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStage() {
            return getConstrained("bamboo/stage");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> barrelFacing() {
            return getConstrained("barrel/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> barrelOpen() {
            return getConstrained("barrel/open");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bellAttachment() {
            return getConstrained("bell/attachment");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bellFacing() {
            return getConstrained("bell/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchSignRotation() {
            return getConstrained("birch_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchSignWaterlogged() {
            return getConstrained("birch_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallSignFacing() {
            return getConstrained("birch_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallSignWaterlogged() {
            return getConstrained("birch_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blastFurnaceFacing() {
            return getConstrained("blast_furnace/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> blastFurnaceLit() {
            return getConstrained("blast_furnace/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralWaterlogged() {
            return getConstrained("brain_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallUp() {
            return getConstrained("brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallWaterlogged() {
            return getConstrained("brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWaterlogged() {
            return getConstrained("bubble_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> campfireFacing() {
            return getConstrained("campfire/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> campfireLit() {
            return getConstrained("campfire/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> campfireSignalFire() {
            return getConstrained("campfire/signal_fire");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> campfireWaterlogged() {
            return getConstrained("campfire/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> composterLevel() {
            return getConstrained("composter/level");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> conduitWaterlogged() {
            return getConstrained("conduit/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutRedSandstoneSlabType() {
            return getConstrained("cut_red_sandstone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutRedSandstoneSlabWaterlogged() {
            return getConstrained("cut_red_sandstone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutSandstoneSlabType() {
            return getConstrained("cut_sandstone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> cutSandstoneSlabWaterlogged() {
            return getConstrained("cut_sandstone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSignRotation() {
            return getConstrained("dark_oak_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSignWaterlogged() {
            return getConstrained("dark_oak_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallSignFacing() {
            return getConstrained("dark_oak_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallSignWaterlogged() {
            return getConstrained("dark_oak_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWaterlogged() {
            return getConstrained("dead_brain_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWaterlogged() {
            return getConstrained("dead_bubble_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWaterlogged() {
            return getConstrained("dead_fire_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWaterlogged() {
            return getConstrained("dead_horn_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWaterlogged() {
            return getConstrained("dead_tube_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteSlabType() {
            return getConstrained("diorite_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteSlabWaterlogged() {
            return getConstrained("diorite_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsFacing() {
            return getConstrained("diorite_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsHalf() {
            return getConstrained("diorite_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsShape() {
            return getConstrained("diorite_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsWaterlogged() {
            return getConstrained("diorite_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallUp() {
            return getConstrained("diorite_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallWaterlogged() {
            return getConstrained("diorite_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickSlabType() {
            return getConstrained("end_stone_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickSlabWaterlogged() {
            return getConstrained("end_stone_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsFacing() {
            return getConstrained("end_stone_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsHalf() {
            return getConstrained("end_stone_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsShape() {
            return getConstrained("end_stone_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsWaterlogged() {
            return getConstrained("end_stone_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallUp() {
            return getConstrained("end_stone_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallWaterlogged() {
            return getConstrained("end_stone_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWaterlogged() {
            return getConstrained("fire_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteSlabType() {
            return getConstrained("granite_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteSlabWaterlogged() {
            return getConstrained("granite_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsFacing() {
            return getConstrained("granite_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsHalf() {
            return getConstrained("granite_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsShape() {
            return getConstrained("granite_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsWaterlogged() {
            return getConstrained("granite_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallUp() {
            return getConstrained("granite_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallWaterlogged() {
            return getConstrained("granite_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grindstoneFace() {
            return getConstrained("grindstone/face");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> grindstoneFacing() {
            return getConstrained("grindstone/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWaterlogged() {
            return getConstrained("horn_coral/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jigsawFacing() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jigsaw/facing"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSignRotation() {
            return getConstrained("jungle_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSignWaterlogged() {
            return getConstrained("jungle_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallSignFacing() {
            return getConstrained("jungle_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallSignWaterlogged() {
            return getConstrained("jungle_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lanternHanging() {
            return getConstrained("lantern/hanging");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lecternFacing() {
            return getConstrained("lectern/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lecternHasBook() {
            return getConstrained("lectern/has_book");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> lecternPowered() {
            return getConstrained("lectern/powered");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> loomFacing() {
            return getConstrained("loom/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneSlabType() {
            return getConstrained("mossy_cobblestone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneSlabWaterlogged() {
            return getConstrained("mossy_cobblestone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsFacing() {
            return getConstrained("mossy_cobblestone_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsHalf() {
            return getConstrained("mossy_cobblestone_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsShape() {
            return getConstrained("mossy_cobblestone_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsWaterlogged() {
            return getConstrained("mossy_cobblestone_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickSlabType() {
            return getConstrained("mossy_stone_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickSlabWaterlogged() {
            return getConstrained("mossy_stone_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsFacing() {
            return getConstrained("mossy_stone_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsHalf() {
            return getConstrained("mossy_stone_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsShape() {
            return getConstrained("mossy_stone_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsWaterlogged() {
            return getConstrained("mossy_stone_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallUp() {
            return getConstrained("mossy_stone_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallWaterlogged() {
            return getConstrained("mossy_stone_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallUp() {
            return getConstrained("nether_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallWaterlogged() {
            return getConstrained("nether_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakSignRotation() {
            return getConstrained("oak_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakSignWaterlogged() {
            return getConstrained("oak_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallSignFacing() {
            return getConstrained("oak_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallSignWaterlogged() {
            return getConstrained("oak_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteSlabType() {
            return getConstrained("polished_andesite_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteSlabWaterlogged() {
            return getConstrained("polished_andesite_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsFacing() {
            return getConstrained("polished_andesite_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsHalf() {
            return getConstrained("polished_andesite_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsShape() {
            return getConstrained("polished_andesite_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsWaterlogged() {
            return getConstrained("polished_andesite_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteSlabType() {
            return getConstrained("polished_diorite_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteSlabWaterlogged() {
            return getConstrained("polished_diorite_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsFacing() {
            return getConstrained("polished_diorite_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsHalf() {
            return getConstrained("polished_diorite_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsShape() {
            return getConstrained("polished_diorite_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsWaterlogged() {
            return getConstrained("polished_diorite_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteSlabType() {
            return getConstrained("polished_granite_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteSlabWaterlogged() {
            return getConstrained("polished_granite_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsFacing() {
            return getConstrained("polished_granite_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsHalf() {
            return getConstrained("polished_granite_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsShape() {
            return getConstrained("polished_granite_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsWaterlogged() {
            return getConstrained("polished_granite_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallUp() {
            return getConstrained("prismarine_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallWaterlogged() {
            return getConstrained("prismarine_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickSlabType() {
            return getConstrained("red_nether_brick_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickSlabWaterlogged() {
            return getConstrained("red_nether_brick_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsFacing() {
            return getConstrained("red_nether_brick_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsHalf() {
            return getConstrained("red_nether_brick_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsShape() {
            return getConstrained("red_nether_brick_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsWaterlogged() {
            return getConstrained("red_nether_brick_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallUp() {
            return getConstrained("red_nether_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallWaterlogged() {
            return getConstrained("red_nether_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallUp() {
            return getConstrained("red_sandstone_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallWaterlogged() {
            return getConstrained("red_sandstone_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallUp() {
            return getConstrained("sandstone_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallWaterlogged() {
            return getConstrained("sandstone_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> scaffoldingBottom() {
            return getConstrained("scaffolding/bottom");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> scaffoldingDistance() {
            return getConstrained("scaffolding/distance");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> scaffoldingWaterlogged() {
            return getConstrained("scaffolding/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smokerFacing() {
            return getConstrained("smoker/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smokerLit() {
            return getConstrained("smoker/lit");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzSlabType() {
            return getConstrained("smooth_quartz_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzSlabWaterlogged() {
            return getConstrained("smooth_quartz_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsFacing() {
            return getConstrained("smooth_quartz_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsHalf() {
            return getConstrained("smooth_quartz_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsShape() {
            return getConstrained("smooth_quartz_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsWaterlogged() {
            return getConstrained("smooth_quartz_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneSlabType() {
            return getConstrained("smooth_red_sandstone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneSlabWaterlogged() {
            return getConstrained("smooth_red_sandstone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsFacing() {
            return getConstrained("smooth_red_sandstone_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsHalf() {
            return getConstrained("smooth_red_sandstone_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsShape() {
            return getConstrained("smooth_red_sandstone_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsWaterlogged() {
            return getConstrained("smooth_red_sandstone_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneSlabType() {
            return getConstrained("smooth_sandstone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneSlabWaterlogged() {
            return getConstrained("smooth_sandstone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsFacing() {
            return getConstrained("smooth_sandstone_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsHalf() {
            return getConstrained("smooth_sandstone_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsShape() {
            return getConstrained("smooth_sandstone_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsWaterlogged() {
            return getConstrained("smooth_sandstone_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothStoneSlabType() {
            return getConstrained("smooth_stone_slab/type");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> smoothStoneSlabWaterlogged() {
            return getConstrained("smooth_stone_slab/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSignRotation() {
            return getConstrained("spruce_sign/rotation");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSignWaterlogged() {
            return getConstrained("spruce_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallSignFacing() {
            return getConstrained("spruce_wall_sign/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallSignWaterlogged() {
            return getConstrained("spruce_wall_sign/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallEast() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/east"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallNorth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/north"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallSouth() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/south"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallUp() {
            return getConstrained("stone_brick_wall/up");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallWaterlogged() {
            return getConstrained("stone_brick_wall/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallWest() {
            return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/west"));
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsFacing() {
            return getConstrained("stone_stairs/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsHalf() {
            return getConstrained("stone_stairs/half");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsShape() {
            return getConstrained("stone_stairs/shape");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsWaterlogged() {
            return getConstrained("stone_stairs/waterlogged");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> stonecutterFacing() {
            return getConstrained("stonecutter/facing");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> sweetBerryBushAge() {
            return getConstrained("sweet_berry_bush/age");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tntUnstable() {
            return getConstrained("tnt/unstable");
        }

        @Override
        public @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWaterlogged() {
            return getConstrained("tube_coral/waterlogged");
        }

    }

    static class ImagesBlockImpl extends Minecraft1131PlatformImpl.ImagesBlockImpl implements ImagesBlock {

        public ImagesBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> bambooLargeLeaves() {
            return get("textures/block/bamboo_large_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> bambooSingleleaf() {
            return get("textures/block/bamboo_singleleaf.png");
        }

        @Override
        public @Nullable Resource<Image> bambooSmallLeaves() {
            return get("textures/block/bamboo_small_leaves.png");
        }

        @Override
        public @Nullable Resource<Image> bambooStage0() {
            return get("textures/block/bamboo_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> bambooStalk() {
            return get("textures/block/bamboo_stalk.png");
        }

        @Override
        public @Nullable Resource<Image> barrelBottom() {
            return get("textures/block/barrel_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> barrelSide() {
            return get("textures/block/barrel_side.png");
        }

        @Override
        public @Nullable Resource<Image> barrelTop() {
            return get("textures/block/barrel_top.png");
        }

        @Override
        public @Nullable Resource<Image> barrelTopOpen() {
            return get("textures/block/barrel_top_open.png");
        }

        @Override
        public @Nullable Resource<Image> bellBottom() {
            return get("textures/block/bell_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> bellSide() {
            return get("textures/block/bell_side.png");
        }

        @Override
        public @Nullable Resource<Image> bellTop() {
            return get("textures/block/bell_top.png");
        }

        @Override
        public @Nullable Resource<Image> blastFurnaceFront() {
            return get("textures/block/blast_furnace_front.png");
        }

        @Override
        public @Nullable Resource<Image> blastFurnaceFrontOn() {
            return get("textures/block/blast_furnace_front_on.png");
        }

        @Override
        public @Nullable Resource<Image> blastFurnaceSide() {
            return get("textures/block/blast_furnace_side.png");
        }

        @Override
        public @Nullable Resource<Image> blastFurnaceTop() {
            return get("textures/block/blast_furnace_top.png");
        }

        @Override
        public @Nullable Resource<Image> campfireFire() {
            return get("textures/block/campfire_fire.png");
        }

        @Override
        public @Nullable Resource<Image> campfireLog() {
            return get("textures/block/campfire_log.png");
        }

        @Override
        public @Nullable Resource<Image> campfireLogLit() {
            return get("textures/block/campfire_log_lit.png");
        }

        @Override
        public @Nullable Resource<Image> cartographyTableSide1() {
            return get("textures/block/cartography_table_side1.png");
        }

        @Override
        public @Nullable Resource<Image> cartographyTableSide2() {
            return get("textures/block/cartography_table_side2.png");
        }

        @Override
        public @Nullable Resource<Image> cartographyTableSide3() {
            return get("textures/block/cartography_table_side3.png");
        }

        @Override
        public @Nullable Resource<Image> cartographyTableTop() {
            return get("textures/block/cartography_table_top.png");
        }

        @Override
        public @Nullable Resource<Image> composterBottom() {
            return get("textures/block/composter_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> composterCompost() {
            return get("textures/block/composter_compost.png");
        }

        @Override
        public @Nullable Resource<Image> composterReady() {
            return get("textures/block/composter_ready.png");
        }

        @Override
        public @Nullable Resource<Image> composterSide() {
            return get("textures/block/composter_side.png");
        }

        @Override
        public @Nullable Resource<Image> composterTop() {
            return get("textures/block/composter_top.png");
        }

        @Override
        public @Nullable Resource<Image> cornflower() {
            return get("textures/block/cornflower.png");
        }

        @Override
        public @Nullable Resource<Image> fletchingTableFront() {
            return get("textures/block/fletching_table_front.png");
        }

        @Override
        public @Nullable Resource<Image> fletchingTableSide() {
            return get("textures/block/fletching_table_side.png");
        }

        @Override
        public @Nullable Resource<Image> fletchingTableTop() {
            return get("textures/block/fletching_table_top.png");
        }

        @Override
        public @Nullable Resource<Image> grindstonePivot() {
            return get("textures/block/grindstone_pivot.png");
        }

        @Override
        public @Nullable Resource<Image> grindstoneRound() {
            return get("textures/block/grindstone_round.png");
        }

        @Override
        public @Nullable Resource<Image> grindstoneSide() {
            return get("textures/block/grindstone_side.png");
        }

        @Override
        public @Nullable Resource<Image> jigsawBottom() {
            return get("textures/block/jigsaw_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> jigsawSide() {
            return get("textures/block/jigsaw_side.png");
        }

        @Override
        public @Nullable Resource<Image> jigsawTop() {
            return get("textures/block/jigsaw_top.png");
        }

        @Override
        public @Nullable Resource<Image> lantern() {
            return get("textures/block/lantern.png");
        }

        @Override
        public @Nullable Resource<Image> lecternBase() {
            return get("textures/block/lectern_base.png");
        }

        @Override
        public @Nullable Resource<Image> lecternFront() {
            return get("textures/block/lectern_front.png");
        }

        @Override
        public @Nullable Resource<Image> lecternSides() {
            return get("textures/block/lectern_sides.png");
        }

        @Override
        public @Nullable Resource<Image> lecternTop() {
            return get("textures/block/lectern_top.png");
        }

        @Override
        public @Nullable Resource<Image> lilyOfTheValley() {
            return get("textures/block/lily_of_the_valley.png");
        }

        @Override
        public @Nullable Resource<Image> loomBottom() {
            return get("textures/block/loom_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> loomFront() {
            return get("textures/block/loom_front.png");
        }

        @Override
        public @Nullable Resource<Image> loomSide() {
            return get("textures/block/loom_side.png");
        }

        @Override
        public @Nullable Resource<Image> loomTop() {
            return get("textures/block/loom_top.png");
        }

        @Override
        public @Nullable Resource<Image> scaffoldingBottom() {
            return get("textures/block/scaffolding_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> scaffoldingSide() {
            return get("textures/block/scaffolding_side.png");
        }

        @Override
        public @Nullable Resource<Image> scaffoldingTop() {
            return get("textures/block/scaffolding_top.png");
        }

        @Override
        public @Nullable Resource<Image> smithingTableBottom() {
            return get("textures/block/smithing_table_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> smithingTableFront() {
            return get("textures/block/smithing_table_front.png");
        }

        @Override
        public @Nullable Resource<Image> smithingTableSide() {
            return get("textures/block/smithing_table_side.png");
        }

        @Override
        public @Nullable Resource<Image> smithingTableTop() {
            return get("textures/block/smithing_table_top.png");
        }

        @Override
        public @Nullable Resource<Image> smokerBottom() {
            return get("textures/block/smoker_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> smokerFront() {
            return get("textures/block/smoker_front.png");
        }

        @Override
        public @Nullable Resource<Image> smokerFrontOn() {
            return get("textures/block/smoker_front_on.png");
        }

        @Override
        public @Nullable Resource<Image> smokerSide() {
            return get("textures/block/smoker_side.png");
        }

        @Override
        public @Nullable Resource<Image> smokerTop() {
            return get("textures/block/smoker_top.png");
        }

        @Override
        public @Nullable Resource<Image> smoothStone() {
            return get("textures/block/smooth_stone.png");
        }

        @Override
        public @Nullable Resource<Image> smoothStoneSlabSide() {
            return get("textures/block/smooth_stone_slab_side.png");
        }

        @Override
        public @Nullable Resource<Image> stonecutterBottom() {
            return get("textures/block/stonecutter_bottom.png");
        }

        @Override
        public @Nullable Resource<Image> stonecutterSaw() {
            return get("textures/block/stonecutter_saw.png");
        }

        @Override
        public @Nullable Resource<Image> stonecutterSide() {
            return get("textures/block/stonecutter_side.png");
        }

        @Override
        public @Nullable Resource<Image> stonecutterTop() {
            return get("textures/block/stonecutter_top.png");
        }

        @Override
        public @Nullable Resource<Image> sweetBerryBushStage0() {
            return get("textures/block/sweet_berry_bush_stage0.png");
        }

        @Override
        public @Nullable Resource<Image> sweetBerryBushStage1() {
            return get("textures/block/sweet_berry_bush_stage1.png");
        }

        @Override
        public @Nullable Resource<Image> sweetBerryBushStage2() {
            return get("textures/block/sweet_berry_bush_stage2.png");
        }

        @Override
        public @Nullable Resource<Image> sweetBerryBushStage3() {
            return get("textures/block/sweet_berry_bush_stage3.png");
        }

        @Override
        public @Nullable Resource<Image> witherRose() {
            return get("textures/block/wither_rose.png");
        }

    }

    static class ImagesEntityImpl extends Minecraft1130PlatformImpl.ImagesEntityImpl implements ImagesEntity {

        public ImagesEntityImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> bannerGlobe() {
            return get("textures/entity/banner/globe.png");
        }

        @Override
        public @Nullable Resource<Image> bellBellBody() {
            return get("textures/entity/bell/bell_body.png");
        }

        @Override
        public @Nullable Resource<Image> catAllBlack() {
            return get("textures/entity/cat/all_black.png");
        }

        @Override
        public @Nullable Resource<Image> catBritishShorthair() {
            return get("textures/entity/cat/british_shorthair.png");
        }

        @Override
        public @Nullable Resource<Image> catCalico() {
            return get("textures/entity/cat/calico.png");
        }

        @Override
        public @Nullable Resource<Image> catCatCollar() {
            return get("textures/entity/cat/cat_collar.png");
        }

        @Override
        public @Nullable Resource<Image> catJellie() {
            return get("textures/entity/cat/jellie.png");
        }

        @Override
        public @Nullable Resource<Image> catPersian() {
            return get("textures/entity/cat/persian.png");
        }

        @Override
        public @Nullable Resource<Image> catRagdoll() {
            return get("textures/entity/cat/ragdoll.png");
        }

        @Override
        public @Nullable Resource<Image> catTabby() {
            return get("textures/entity/cat/tabby.png");
        }

        @Override
        public @Nullable Resource<Image> catWhite() {
            return get("textures/entity/cat/white.png");
        }

        @Override
        public @Nullable Resource<Image> cowBrownMooshroom() {
            return get("textures/entity/cow/brown_mooshroom.png");
        }

        @Override
        public @Nullable Resource<Image> cowRedMooshroom() {
            return get("textures/entity/cow/red_mooshroom.png");
        }

        @Override
        public @Nullable Resource<Image> fishingHook() {
            return get("textures/entity/fishing_hook.png");
        }

        @Override
        public @Nullable Resource<Image> foxFox() {
            return get("textures/entity/fox/fox.png");
        }

        @Override
        public @Nullable Resource<Image> foxFoxSleep() {
            return get("textures/entity/fox/fox_sleep.png");
        }

        @Override
        public @Nullable Resource<Image> foxSnowFox() {
            return get("textures/entity/fox/snow_fox.png");
        }

        @Override
        public @Nullable Resource<Image> foxSnowFoxSleep() {
            return get("textures/entity/fox/snow_fox_sleep.png");
        }

        @Override
        public @Nullable Resource<Image> horseArmorHorseArmorLeather() {
            return get("textures/entity/horse/armor/horse_armor_leather.png");
        }

        @Override
        public @Nullable Resource<Image> illagerPillager() {
            return get("textures/entity/illager/pillager.png");
        }

        @Override
        public @Nullable Resource<Image> illagerRavager() {
            return get("textures/entity/illager/ravager.png");
        }

        @Override
        public @Nullable Resource<Image> llamaDecorTraderLlama() {
            return get("textures/entity/llama/decor/trader_llama.png");
        }

        @Override
        public @Nullable Resource<Image> pandaAggressivePanda() {
            return get("textures/entity/panda/aggressive_panda.png");
        }

        @Override
        public @Nullable Resource<Image> pandaBrownPanda() {
            return get("textures/entity/panda/brown_panda.png");
        }

        @Override
        public @Nullable Resource<Image> pandaLazyPanda() {
            return get("textures/entity/panda/lazy_panda.png");
        }

        @Override
        public @Nullable Resource<Image> pandaPanda() {
            return get("textures/entity/panda/panda.png");
        }

        @Override
        public @Nullable Resource<Image> pandaPlayfulPanda() {
            return get("textures/entity/panda/playful_panda.png");
        }

        @Override
        public @Nullable Resource<Image> pandaWeakPanda() {
            return get("textures/entity/panda/weak_panda.png");
        }

        @Override
        public @Nullable Resource<Image> pandaWorriedPanda() {
            return get("textures/entity/panda/worried_panda.png");
        }

        @Override
        public @Nullable Resource<Image> shieldGlobe() {
            return get("textures/entity/shield/globe.png");
        }

        @Override
        public @Nullable Resource<Image> signsAcacia() {
            return get("textures/entity/signs/acacia.png");
        }

        @Override
        public @Nullable Resource<Image> signsBirch() {
            return get("textures/entity/signs/birch.png");
        }

        @Override
        public @Nullable Resource<Image> signsDarkOak() {
            return get("textures/entity/signs/dark_oak.png");
        }

        @Override
        public @Nullable Resource<Image> signsJungle() {
            return get("textures/entity/signs/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> signsOak() {
            return get("textures/entity/signs/oak.png");
        }

        @Override
        public @Nullable Resource<Image> signsSpruce() {
            return get("textures/entity/signs/spruce.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionArmorer() {
            return get("textures/entity/villager/profession/armorer.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionButcher() {
            return get("textures/entity/villager/profession/butcher.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionCartographer() {
            return get("textures/entity/villager/profession/cartographer.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionCleric() {
            return get("textures/entity/villager/profession/cleric.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionFarmer() {
            return get("textures/entity/villager/profession/farmer.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionFisherman() {
            return get("textures/entity/villager/profession/fisherman.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionFletcher() {
            return get("textures/entity/villager/profession/fletcher.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionLeatherworker() {
            return get("textures/entity/villager/profession/leatherworker.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionLibrarian() {
            return get("textures/entity/villager/profession/librarian.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionMason() {
            return get("textures/entity/villager/profession/mason.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionNitwit() {
            return get("textures/entity/villager/profession/nitwit.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionShepherd() {
            return get("textures/entity/villager/profession/shepherd.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionToolsmith() {
            return get("textures/entity/villager/profession/toolsmith.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionWeaponsmith() {
            return get("textures/entity/villager/profession/weaponsmith.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionLevelDiamond() {
            return get("textures/entity/villager/profession_level/diamond.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionLevelEmerald() {
            return get("textures/entity/villager/profession_level/emerald.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionLevelGold() {
            return get("textures/entity/villager/profession_level/gold.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionLevelIron() {
            return get("textures/entity/villager/profession_level/iron.png");
        }

        @Override
        public @Nullable Resource<Image> villagerProfessionLevelStone() {
            return get("textures/entity/villager/profession_level/stone.png");
        }

        @Override
        public @Nullable Resource<Image> villagerTypeDesert() {
            return get("textures/entity/villager/type/desert.png");
        }

        @Override
        public @Nullable Resource<Image> villagerTypeJungle() {
            return get("textures/entity/villager/type/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> villagerTypePlains() {
            return get("textures/entity/villager/type/plains.png");
        }

        @Override
        public @Nullable Resource<Image> villagerTypeSavanna() {
            return get("textures/entity/villager/type/savanna.png");
        }

        @Override
        public @Nullable Resource<Image> villagerTypeSnow() {
            return get("textures/entity/villager/type/snow.png");
        }

        @Override
        public @Nullable Resource<Image> villagerTypeSwamp() {
            return get("textures/entity/villager/type/swamp.png");
        }

        @Override
        public @Nullable Resource<Image> villagerTypeTaiga() {
            return get("textures/entity/villager/type/taiga.png");
        }

        @Override
        public @Nullable Resource<Image> wanderingTrader() {
            return get("textures/entity/wandering_trader.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionArmorer() {
            return get("textures/entity/zombie_villager/profession/armorer.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionButcher() {
            return get("textures/entity/zombie_villager/profession/butcher.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionCartographer() {
            return get("textures/entity/zombie_villager/profession/cartographer.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionCleric() {
            return get("textures/entity/zombie_villager/profession/cleric.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionFarmer() {
            return get("textures/entity/zombie_villager/profession/farmer.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionFisherman() {
            return get("textures/entity/zombie_villager/profession/fisherman.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionFletcher() {
            return get("textures/entity/zombie_villager/profession/fletcher.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionLeatherworker() {
            return get("textures/entity/zombie_villager/profession/leatherworker.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionLibrarian() {
            return get("textures/entity/zombie_villager/profession/librarian.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionMason() {
            return get("textures/entity/zombie_villager/profession/mason.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionNitwit() {
            return get("textures/entity/zombie_villager/profession/nitwit.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionShepherd() {
            return get("textures/entity/zombie_villager/profession/shepherd.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionToolsmith() {
            return get("textures/entity/zombie_villager/profession/toolsmith.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionWeaponsmith() {
            return get("textures/entity/zombie_villager/profession/weaponsmith.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionLevelDiamond() {
            return get("textures/entity/zombie_villager/profession_level/diamond.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionLevelEmerald() {
            return get("textures/entity/zombie_villager/profession_level/emerald.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionLevelGold() {
            return get("textures/entity/zombie_villager/profession_level/gold.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionLevelIron() {
            return get("textures/entity/zombie_villager/profession_level/iron.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerProfessionLevelStone() {
            return get("textures/entity/zombie_villager/profession_level/stone.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerTypeDesert() {
            return get("textures/entity/zombie_villager/type/desert.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerTypeJungle() {
            return get("textures/entity/zombie_villager/type/jungle.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerTypePlains() {
            return get("textures/entity/zombie_villager/type/plains.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerTypeSavanna() {
            return get("textures/entity/zombie_villager/type/savanna.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerTypeSnow() {
            return get("textures/entity/zombie_villager/type/snow.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerTypeSwamp() {
            return get("textures/entity/zombie_villager/type/swamp.png");
        }

        @Override
        public @Nullable Resource<Image> zombieVillagerTypeTaiga() {
            return get("textures/entity/zombie_villager/type/taiga.png");
        }

    }

    static class ImagesGuiImpl extends Minecraft1130PlatformImpl.ImagesGuiImpl implements ImagesGui {

        public ImagesGuiImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> accessibility() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> checkbox() {
            return null;
        }

        @Override
        public @Nullable Resource<Image> containerBlastFurnace() {
            return get("textures/gui/container/blast_furnace.png");
        }

        @Override
        public @Nullable Resource<Image> containerCartographyTable() {
            return get("textures/gui/container/cartography_table.png");
        }

        @Override
        public @Nullable Resource<Image> containerGrindstone() {
            return get("textures/gui/container/grindstone.png");
        }

        @Override
        public @Nullable Resource<Image> containerLoom() {
            return get("textures/gui/container/loom.png");
        }

        @Override
        public @Nullable Resource<Image> containerSmoker() {
            return get("textures/gui/container/smoker.png");
        }

        @Override
        public @Nullable Resource<Image> containerStonecutter() {
            return get("textures/gui/container/stonecutter.png");
        }

        @Override
        public @Nullable Resource<Image> containerVillager2() {
            return get("textures/gui/container/villager.png");
        }

    }

    static class ImagesItemImpl extends Minecraft1130PlatformImpl.ImagesItemImpl implements ImagesItem {

        public ImagesItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> acaciaSign() {
            return get("textures/item/acacia_sign.png");
        }

        @Override
        public @Nullable Resource<Image> bamboo() {
            return get("textures/item/bamboo.png");
        }

        @Override
        public @Nullable Resource<Image> bell() {
            return get("textures/item/bell.png");
        }

        @Override
        public @Nullable Resource<Image> birchSign() {
            return get("textures/item/birch_sign.png");
        }

        @Override
        public @Nullable Resource<Image> blackDye() {
            return get("textures/item/black_dye.png");
        }

        @Override
        public @Nullable Resource<Image> blueDye() {
            return get("textures/item/blue_dye.png");
        }

        @Override
        public @Nullable Resource<Image> brownDye() {
            return get("textures/item/brown_dye.png");
        }

        @Override
        public @Nullable Resource<Image> campfire() {
            return get("textures/item/campfire.png");
        }

        @Override
        public @Nullable Resource<Image> creeperBannerPattern() {
            return get("textures/item/creeper_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> crossbowArrow() {
            return get("textures/item/crossbow_arrow.png");
        }

        @Override
        public @Nullable Resource<Image> crossbowFirework() {
            return get("textures/item/crossbow_firework.png");
        }

        @Override
        public @Nullable Resource<Image> crossbowPulling0() {
            return get("textures/item/crossbow_pulling_0.png");
        }

        @Override
        public @Nullable Resource<Image> crossbowPulling1() {
            return get("textures/item/crossbow_pulling_1.png");
        }

        @Override
        public @Nullable Resource<Image> crossbowPulling2() {
            return get("textures/item/crossbow_pulling_2.png");
        }

        @Override
        public @Nullable Resource<Image> crossbowStandby() {
            return get("textures/item/crossbow_standby.png");
        }

        @Override
        public @Nullable Resource<Image> darkOakSign() {
            return get("textures/item/dark_oak_sign.png");
        }

        @Override
        public @Nullable Resource<Image> flowerBannerPattern() {
            return get("textures/item/flower_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> globeBannerPattern() {
            return get("textures/item/globe_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> greenDye() {
            return get("textures/item/green_dye.png");
        }

        @Override
        public @Nullable Resource<Image> jungleSign() {
            return get("textures/item/jungle_sign.png");
        }

        @Override
        public @Nullable Resource<Image> lantern() {
            return get("textures/item/lantern.png");
        }

        @Override
        public @Nullable Resource<Image> leatherHorseArmor() {
            return get("textures/item/leather_horse_armor.png");
        }

        @Override
        public @Nullable Resource<Image> mojangBannerPattern() {
            return get("textures/item/mojang_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> oakSign() {
            return get("textures/item/oak_sign.png");
        }

        @Override
        public @Nullable Resource<Image> redDye() {
            return get("textures/item/red_dye.png");
        }

        @Override
        public @Nullable Resource<Image> skullBannerPattern() {
            return get("textures/item/skull_banner_pattern.png");
        }

        @Override
        public @Nullable Resource<Image> spruceSign() {
            return get("textures/item/spruce_sign.png");
        }

        @Override
        public @Nullable Resource<Image> suspiciousStew() {
            return get("textures/item/suspicious_stew.png");
        }

        @Override
        public @Nullable Resource<Image> sweetBerries() {
            return get("textures/item/sweet_berries.png");
        }

        @Override
        public @Nullable Resource<Image> whiteDye() {
            return get("textures/item/white_dye.png");
        }

        @Override
        public @Nullable Resource<Image> yellowDye() {
            return get("textures/item/yellow_dye.png");
        }

    }

    static class ImagesMobEffectImpl implements ImagesMobEffect {

        protected final @NotNull NexoMinecraft nexo;

        public ImagesMobEffectImpl(@NotNull NexoMinecraft nexo) {
            this.nexo = nexo;
        }

        @Override
        public @Nullable Resource<Image> absorption() {
            return get("textures/mob_effect/absorption.png");
        }

        @Override
        public @Nullable Resource<Image> badOmen() {
            return get("textures/mob_effect/bad_omen.png");
        }

        @Override
        public @Nullable Resource<Image> blindness() {
            return get("textures/mob_effect/blindness.png");
        }

        @Override
        public @Nullable Resource<Image> conduitPower() {
            return get("textures/mob_effect/conduit_power.png");
        }

        @Override
        public @Nullable Resource<Image> dolphinsGrace() {
            return get("textures/mob_effect/dolphins_grace.png");
        }

        @Override
        public @Nullable Resource<Image> fireResistance() {
            return get("textures/mob_effect/fire_resistance.png");
        }

        @Override
        public @Nullable Resource<Image> glowing() {
            return get("textures/mob_effect/glowing.png");
        }

        @Override
        public @Nullable Resource<Image> haste() {
            return get("textures/mob_effect/haste.png");
        }

        @Override
        public @Nullable Resource<Image> healthBoost() {
            return get("textures/mob_effect/health_boost.png");
        }

        @Override
        public @Nullable Resource<Image> heroOfTheVillage() {
            return get("textures/mob_effect/hero_of_the_village.png");
        }

        @Override
        public @Nullable Resource<Image> hunger() {
            return get("textures/mob_effect/hunger.png");
        }

        @Override
        public @Nullable Resource<Image> instantDamage() {
            return get("textures/mob_effect/instant_damage.png");
        }

        @Override
        public @Nullable Resource<Image> instantHealth() {
            return get("textures/mob_effect/instant_health.png");
        }

        @Override
        public @Nullable Resource<Image> invisibility() {
            return get("textures/mob_effect/invisibility.png");
        }

        @Override
        public @Nullable Resource<Image> jumpBoost() {
            return get("textures/mob_effect/jump_boost.png");
        }

        @Override
        public @Nullable Resource<Image> levitation() {
            return get("textures/mob_effect/levitation.png");
        }

        @Override
        public @Nullable Resource<Image> luck() {
            return get("textures/mob_effect/luck.png");
        }

        @Override
        public @Nullable Resource<Image> miningFatigue() {
            return get("textures/mob_effect/mining_fatigue.png");
        }

        @Override
        public @Nullable Resource<Image> nausea() {
            return get("textures/mob_effect/nausea.png");
        }

        @Override
        public @Nullable Resource<Image> nightVision() {
            return get("textures/mob_effect/night_vision.png");
        }

        @Override
        public @Nullable Resource<Image> poison() {
            return get("textures/mob_effect/poison.png");
        }

        @Override
        public @Nullable Resource<Image> regeneration() {
            return get("textures/mob_effect/regeneration.png");
        }

        @Override
        public @Nullable Resource<Image> resistance() {
            return get("textures/mob_effect/resistance.png");
        }

        @Override
        public @Nullable Resource<Image> saturation() {
            return get("textures/mob_effect/saturation.png");
        }

        @Override
        public @Nullable Resource<Image> slowFalling() {
            return get("textures/mob_effect/slow_falling.png");
        }

        @Override
        public @Nullable Resource<Image> slowness() {
            return get("textures/mob_effect/slowness.png");
        }

        @Override
        public @Nullable Resource<Image> speed() {
            return get("textures/mob_effect/speed.png");
        }

        @Override
        public @Nullable Resource<Image> strength() {
            return get("textures/mob_effect/strength.png");
        }

        @Override
        public @Nullable Resource<Image> unluck() {
            return get("textures/mob_effect/unluck.png");
        }

        @Override
        public @Nullable Resource<Image> waterBreathing() {
            return get("textures/mob_effect/water_breathing.png");
        }

        @Override
        public @Nullable Resource<Image> weakness() {
            return get("textures/mob_effect/weakness.png");
        }

        @Override
        public @Nullable Resource<Image> wither() {
            return get("textures/mob_effect/wither.png");
        }

        protected @Nullable Resource<Image> get(@NotNull String path) {
            return this.nexo.resources().get(Resource.Type.IMAGE, Location.of("minecraft", path), this.nexo.minecraft().v1211());
        }

    }

    static class ImagesPaintingImpl extends Minecraft161PlatformImpl.ImagesPaintingImpl implements ImagesPainting {

        public ImagesPaintingImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> alban() {
            return get("textures/painting/alban.png");
        }

        @Override
        public @Nullable Resource<Image> aztec() {
            return get("textures/painting/aztec.png");
        }

        @Override
        public @Nullable Resource<Image> aztec2() {
            return get("textures/painting/aztec2.png");
        }

        @Override
        public @Nullable Resource<Image> back() {
            return get("textures/painting/back.png");
        }

        @Override
        public @Nullable Resource<Image> bomb() {
            return get("textures/painting/bomb.png");
        }

        @Override
        public @Nullable Resource<Image> burningSkull() {
            return get("textures/painting/burning_skull.png");
        }

        @Override
        public @Nullable Resource<Image> bust() {
            return get("textures/painting/bust.png");
        }

        @Override
        public @Nullable Resource<Image> courbet() {
            return get("textures/painting/courbet.png");
        }

        @Override
        public @Nullable Resource<Image> creebet() {
            return get("textures/painting/creebet.png");
        }

        @Override
        public @Nullable Resource<Image> donkeyKong() {
            return get("textures/painting/donkey_kong.png");
        }

        @Override
        public @Nullable Resource<Image> fighters() {
            return get("textures/painting/fighters.png");
        }

        @Override
        public @Nullable Resource<Image> graham() {
            return get("textures/painting/graham.png");
        }

        @Override
        public @Nullable Resource<Image> kebab() {
            return get("textures/painting/kebab.png");
        }

        @Override
        public @Nullable Resource<Image> match() {
            return get("textures/painting/match.png");
        }

        @Override
        public @Nullable Resource<Image> pigscene() {
            return get("textures/painting/pigscene.png");
        }

        @Override
        public @Nullable Resource<Image> plant() {
            return get("textures/painting/plant.png");
        }

        @Override
        public @Nullable Resource<Image> pointer() {
            return get("textures/painting/pointer.png");
        }

        @Override
        public @Nullable Resource<Image> pool() {
            return get("textures/painting/pool.png");
        }

        @Override
        public @Nullable Resource<Image> sea() {
            return get("textures/painting/sea.png");
        }

        @Override
        public @Nullable Resource<Image> skeleton() {
            return get("textures/painting/skeleton.png");
        }

        @Override
        public @Nullable Resource<Image> skullAndRoses() {
            return get("textures/painting/skull_and_roses.png");
        }

        @Override
        public @Nullable Resource<Image> stage() {
            return get("textures/painting/stage.png");
        }

        @Override
        public @Nullable Resource<Image> sunset() {
            return get("textures/painting/sunset.png");
        }

        @Override
        public @Nullable Resource<Image> empty() {
            return get("textures/painting/void.png");
        }

        @Override
        public @Nullable Resource<Image> wanderer() {
            return get("textures/painting/wanderer.png");
        }

        @Override
        public @Nullable Resource<Image> wasteland() {
            return get("textures/painting/wasteland.png");
        }

        @Override
        public @Nullable Resource<Image> wither() {
            return get("textures/painting/wither.png");
        }

    }

    static class ImagesParticleImpl extends Minecraft161PlatformImpl.ImagesParticleImpl implements ImagesParticle {

        public ImagesParticleImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Image> angry() {
            return get("textures/particle/angry.png");
        }

        @Override
        public @Nullable Resource<Image> bigSmoke0() {
            return get("textures/particle/big_smoke_0.png");
        }

        @Override
        public @Nullable Resource<Image> bigSmoke1() {
            return get("textures/particle/big_smoke_1.png");
        }

        @Override
        public @Nullable Resource<Image> bigSmoke10() {
            return get("textures/particle/big_smoke_10.png");
        }

        @Override
        public @Nullable Resource<Image> bigSmoke11() {
            return get("textures/particle/big_smoke_11.png");
        }

        @Override
        public @Nullable Resource<Image> bigSmoke2() {
            return get("textures/particle/big_smoke_2.png");
        }

        @Override
        public @Nullable Resource<Image> bigSmoke3() {
            return get("textures/particle/big_smoke_3.png");
        }

        @Override
        public @Nullable Resource<Image> bigSmoke4() {
            return get("textures/particle/big_smoke_4.png");
        }

        @Override
        public @Nullable Resource<Image> bigSmoke5() {
            return get("textures/particle/big_smoke_5.png");
        }

        @Override
        public @Nullable Resource<Image> bigSmoke6() {
            return get("textures/particle/big_smoke_6.png");
        }

        @Override
        public @Nullable Resource<Image> bigSmoke7() {
            return get("textures/particle/big_smoke_7.png");
        }

        @Override
        public @Nullable Resource<Image> bigSmoke8() {
            return get("textures/particle/big_smoke_8.png");
        }

        @Override
        public @Nullable Resource<Image> bigSmoke9() {
            return get("textures/particle/big_smoke_9.png");
        }

        @Override
        public @Nullable Resource<Image> bubble() {
            return get("textures/particle/bubble.png");
        }

        @Override
        public @Nullable Resource<Image> bubblePop0() {
            return get("textures/particle/bubble_pop_0.png");
        }

        @Override
        public @Nullable Resource<Image> bubblePop1() {
            return get("textures/particle/bubble_pop_1.png");
        }

        @Override
        public @Nullable Resource<Image> bubblePop2() {
            return get("textures/particle/bubble_pop_2.png");
        }

        @Override
        public @Nullable Resource<Image> bubblePop3() {
            return get("textures/particle/bubble_pop_3.png");
        }

        @Override
        public @Nullable Resource<Image> bubblePop4() {
            return get("textures/particle/bubble_pop_4.png");
        }

        @Override
        public @Nullable Resource<Image> criticalHit() {
            return get("textures/particle/critical_hit.png");
        }

        @Override
        public @Nullable Resource<Image> damage() {
            return get("textures/particle/damage.png");
        }

        @Override
        public @Nullable Resource<Image> dripFall() {
            return get("textures/particle/drip_fall.png");
        }

        @Override
        public @Nullable Resource<Image> dripHang() {
            return get("textures/particle/drip_hang.png");
        }

        @Override
        public @Nullable Resource<Image> dripLand() {
            return get("textures/particle/drip_land.png");
        }

        @Override
        public @Nullable Resource<Image> effect0() {
            return get("textures/particle/effect_0.png");
        }

        @Override
        public @Nullable Resource<Image> effect1() {
            return get("textures/particle/effect_1.png");
        }

        @Override
        public @Nullable Resource<Image> effect2() {
            return get("textures/particle/effect_2.png");
        }

        @Override
        public @Nullable Resource<Image> effect3() {
            return get("textures/particle/effect_3.png");
        }

        @Override
        public @Nullable Resource<Image> effect4() {
            return get("textures/particle/effect_4.png");
        }

        @Override
        public @Nullable Resource<Image> effect5() {
            return get("textures/particle/effect_5.png");
        }

        @Override
        public @Nullable Resource<Image> effect6() {
            return get("textures/particle/effect_6.png");
        }

        @Override
        public @Nullable Resource<Image> effect7() {
            return get("textures/particle/effect_7.png");
        }

        @Override
        public @Nullable Resource<Image> enchantedHit() {
            return get("textures/particle/enchanted_hit.png");
        }

        @Override
        public @Nullable Resource<Image> explosion0() {
            return get("textures/particle/explosion_0.png");
        }

        @Override
        public @Nullable Resource<Image> explosion1() {
            return get("textures/particle/explosion_1.png");
        }

        @Override
        public @Nullable Resource<Image> explosion10() {
            return get("textures/particle/explosion_10.png");
        }

        @Override
        public @Nullable Resource<Image> explosion11() {
            return get("textures/particle/explosion_11.png");
        }

        @Override
        public @Nullable Resource<Image> explosion12() {
            return get("textures/particle/explosion_12.png");
        }

        @Override
        public @Nullable Resource<Image> explosion13() {
            return get("textures/particle/explosion_13.png");
        }

        @Override
        public @Nullable Resource<Image> explosion14() {
            return get("textures/particle/explosion_14.png");
        }

        @Override
        public @Nullable Resource<Image> explosion15() {
            return get("textures/particle/explosion_15.png");
        }

        @Override
        public @Nullable Resource<Image> explosion2() {
            return get("textures/particle/explosion_2.png");
        }

        @Override
        public @Nullable Resource<Image> explosion3() {
            return get("textures/particle/explosion_3.png");
        }

        @Override
        public @Nullable Resource<Image> explosion4() {
            return get("textures/particle/explosion_4.png");
        }

        @Override
        public @Nullable Resource<Image> explosion5() {
            return get("textures/particle/explosion_5.png");
        }

        @Override
        public @Nullable Resource<Image> explosion6() {
            return get("textures/particle/explosion_6.png");
        }

        @Override
        public @Nullable Resource<Image> explosion7() {
            return get("textures/particle/explosion_7.png");
        }

        @Override
        public @Nullable Resource<Image> explosion8() {
            return get("textures/particle/explosion_8.png");
        }

        @Override
        public @Nullable Resource<Image> explosion9() {
            return get("textures/particle/explosion_9.png");
        }

        @Override
        public @Nullable Resource<Image> flame() {
            return get("textures/particle/flame.png");
        }

        @Override
        public @Nullable Resource<Image> flash() {
            return get("textures/particle/flash.png");
        }

        @Override
        public @Nullable Resource<Image> generic0() {
            return get("textures/particle/generic_0.png");
        }

        @Override
        public @Nullable Resource<Image> generic1() {
            return get("textures/particle/generic_1.png");
        }

        @Override
        public @Nullable Resource<Image> generic2() {
            return get("textures/particle/generic_2.png");
        }

        @Override
        public @Nullable Resource<Image> generic3() {
            return get("textures/particle/generic_3.png");
        }

        @Override
        public @Nullable Resource<Image> generic4() {
            return get("textures/particle/generic_4.png");
        }

        @Override
        public @Nullable Resource<Image> generic5() {
            return get("textures/particle/generic_5.png");
        }

        @Override
        public @Nullable Resource<Image> generic6() {
            return get("textures/particle/generic_6.png");
        }

        @Override
        public @Nullable Resource<Image> generic7() {
            return get("textures/particle/generic_7.png");
        }

        @Override
        public @Nullable Resource<Image> glint() {
            return get("textures/particle/glint.png");
        }

        @Override
        public @Nullable Resource<Image> glitter0() {
            return get("textures/particle/glitter_0.png");
        }

        @Override
        public @Nullable Resource<Image> glitter1() {
            return get("textures/particle/glitter_1.png");
        }

        @Override
        public @Nullable Resource<Image> glitter2() {
            return get("textures/particle/glitter_2.png");
        }

        @Override
        public @Nullable Resource<Image> glitter3() {
            return get("textures/particle/glitter_3.png");
        }

        @Override
        public @Nullable Resource<Image> glitter4() {
            return get("textures/particle/glitter_4.png");
        }

        @Override
        public @Nullable Resource<Image> glitter5() {
            return get("textures/particle/glitter_5.png");
        }

        @Override
        public @Nullable Resource<Image> glitter6() {
            return get("textures/particle/glitter_6.png");
        }

        @Override
        public @Nullable Resource<Image> glitter7() {
            return get("textures/particle/glitter_7.png");
        }

        @Override
        public @Nullable Resource<Image> heart() {
            return get("textures/particle/heart.png");
        }

        @Override
        public @Nullable Resource<Image> lava() {
            return get("textures/particle/lava.png");
        }

        @Override
        public @Nullable Resource<Image> nautilus() {
            return get("textures/particle/nautilus.png");
        }

        @Override
        public @Nullable Resource<Image> note() {
            return get("textures/particle/note.png");
        }

        @Override
        public @Nullable Resource<Image> sgaA() {
            return get("textures/particle/sga_a.png");
        }

        @Override
        public @Nullable Resource<Image> sgaB() {
            return get("textures/particle/sga_b.png");
        }

        @Override
        public @Nullable Resource<Image> sgaC() {
            return get("textures/particle/sga_c.png");
        }

        @Override
        public @Nullable Resource<Image> sgaD() {
            return get("textures/particle/sga_d.png");
        }

        @Override
        public @Nullable Resource<Image> sgaE() {
            return get("textures/particle/sga_e.png");
        }

        @Override
        public @Nullable Resource<Image> sgaF() {
            return get("textures/particle/sga_f.png");
        }

        @Override
        public @Nullable Resource<Image> sgaG() {
            return get("textures/particle/sga_g.png");
        }

        @Override
        public @Nullable Resource<Image> sgaH() {
            return get("textures/particle/sga_h.png");
        }

        @Override
        public @Nullable Resource<Image> sgaI() {
            return get("textures/particle/sga_i.png");
        }

        @Override
        public @Nullable Resource<Image> sgaJ() {
            return get("textures/particle/sga_j.png");
        }

        @Override
        public @Nullable Resource<Image> sgaK() {
            return get("textures/particle/sga_k.png");
        }

        @Override
        public @Nullable Resource<Image> sgaL() {
            return get("textures/particle/sga_l.png");
        }

        @Override
        public @Nullable Resource<Image> sgaM() {
            return get("textures/particle/sga_m.png");
        }

        @Override
        public @Nullable Resource<Image> sgaN() {
            return get("textures/particle/sga_n.png");
        }

        @Override
        public @Nullable Resource<Image> sgaO() {
            return get("textures/particle/sga_o.png");
        }

        @Override
        public @Nullable Resource<Image> sgaP() {
            return get("textures/particle/sga_p.png");
        }

        @Override
        public @Nullable Resource<Image> sgaQ() {
            return get("textures/particle/sga_q.png");
        }

        @Override
        public @Nullable Resource<Image> sgaR() {
            return get("textures/particle/sga_r.png");
        }

        @Override
        public @Nullable Resource<Image> sgaS() {
            return get("textures/particle/sga_s.png");
        }

        @Override
        public @Nullable Resource<Image> sgaT() {
            return get("textures/particle/sga_t.png");
        }

        @Override
        public @Nullable Resource<Image> sgaU() {
            return get("textures/particle/sga_u.png");
        }

        @Override
        public @Nullable Resource<Image> sgaV() {
            return get("textures/particle/sga_v.png");
        }

        @Override
        public @Nullable Resource<Image> sgaW() {
            return get("textures/particle/sga_w.png");
        }

        @Override
        public @Nullable Resource<Image> sgaX() {
            return get("textures/particle/sga_x.png");
        }

        @Override
        public @Nullable Resource<Image> sgaY() {
            return get("textures/particle/sga_y.png");
        }

        @Override
        public @Nullable Resource<Image> sgaZ() {
            return get("textures/particle/sga_z.png");
        }

        @Override
        public @Nullable Resource<Image> spark0() {
            return get("textures/particle/spark_0.png");
        }

        @Override
        public @Nullable Resource<Image> spark1() {
            return get("textures/particle/spark_1.png");
        }

        @Override
        public @Nullable Resource<Image> spark2() {
            return get("textures/particle/spark_2.png");
        }

        @Override
        public @Nullable Resource<Image> spark3() {
            return get("textures/particle/spark_3.png");
        }

        @Override
        public @Nullable Resource<Image> spark4() {
            return get("textures/particle/spark_4.png");
        }

        @Override
        public @Nullable Resource<Image> spark5() {
            return get("textures/particle/spark_5.png");
        }

        @Override
        public @Nullable Resource<Image> spark6() {
            return get("textures/particle/spark_6.png");
        }

        @Override
        public @Nullable Resource<Image> spark7() {
            return get("textures/particle/spark_7.png");
        }

        @Override
        public @Nullable Resource<Image> spell0() {
            return get("textures/particle/spell_0.png");
        }

        @Override
        public @Nullable Resource<Image> spell1() {
            return get("textures/particle/spell_1.png");
        }

        @Override
        public @Nullable Resource<Image> spell2() {
            return get("textures/particle/spell_2.png");
        }

        @Override
        public @Nullable Resource<Image> spell3() {
            return get("textures/particle/spell_3.png");
        }

        @Override
        public @Nullable Resource<Image> spell4() {
            return get("textures/particle/spell_4.png");
        }

        @Override
        public @Nullable Resource<Image> spell5() {
            return get("textures/particle/spell_5.png");
        }

        @Override
        public @Nullable Resource<Image> spell6() {
            return get("textures/particle/spell_6.png");
        }

        @Override
        public @Nullable Resource<Image> spell7() {
            return get("textures/particle/spell_7.png");
        }

        @Override
        public @Nullable Resource<Image> splash0() {
            return get("textures/particle/splash_0.png");
        }

        @Override
        public @Nullable Resource<Image> splash1() {
            return get("textures/particle/splash_1.png");
        }

        @Override
        public @Nullable Resource<Image> splash2() {
            return get("textures/particle/splash_2.png");
        }

        @Override
        public @Nullable Resource<Image> splash3() {
            return get("textures/particle/splash_3.png");
        }

        @Override
        public @Nullable Resource<Image> sweep0() {
            return get("textures/particle/sweep_0.png");
        }

        @Override
        public @Nullable Resource<Image> sweep1() {
            return get("textures/particle/sweep_1.png");
        }

        @Override
        public @Nullable Resource<Image> sweep2() {
            return get("textures/particle/sweep_2.png");
        }

        @Override
        public @Nullable Resource<Image> sweep3() {
            return get("textures/particle/sweep_3.png");
        }

        @Override
        public @Nullable Resource<Image> sweep4() {
            return get("textures/particle/sweep_4.png");
        }

        @Override
        public @Nullable Resource<Image> sweep5() {
            return get("textures/particle/sweep_5.png");
        }

        @Override
        public @Nullable Resource<Image> sweep6() {
            return get("textures/particle/sweep_6.png");
        }

        @Override
        public @Nullable Resource<Image> sweep7() {
            return get("textures/particle/sweep_7.png");
        }

    }

    static class ModelsBlockImpl extends Minecraft1131PlatformImpl.ModelsBlockImpl implements ModelsBlock {

        public ModelsBlockImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaSign() {
            return get("models/block/acacia_sign.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteSlab() {
            return get("models/block/andesite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteSlabTop() {
            return get("models/block/andesite_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteStairs() {
            return get("models/block/andesite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteStairsInner() {
            return get("models/block/andesite_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteStairsOuter() {
            return get("models/block/andesite_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteWallInventory() {
            return get("models/block/andesite_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteWallPost() {
            return get("models/block/andesite_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteWallSide() {
            return get("models/block/andesite_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> bamboo1Age0() {
            return get("models/block/bamboo1_age0.json");
        }

        @Override
        public @Nullable Resource<Model> bamboo1Age1() {
            return get("models/block/bamboo1_age1.json");
        }

        @Override
        public @Nullable Resource<Model> bamboo2Age0() {
            return get("models/block/bamboo2_age0.json");
        }

        @Override
        public @Nullable Resource<Model> bamboo2Age1() {
            return get("models/block/bamboo2_age1.json");
        }

        @Override
        public @Nullable Resource<Model> bamboo3Age0() {
            return get("models/block/bamboo3_age0.json");
        }

        @Override
        public @Nullable Resource<Model> bamboo3Age1() {
            return get("models/block/bamboo3_age1.json");
        }

        @Override
        public @Nullable Resource<Model> bamboo4Age0() {
            return get("models/block/bamboo4_age0.json");
        }

        @Override
        public @Nullable Resource<Model> bamboo4Age1() {
            return get("models/block/bamboo4_age1.json");
        }

        @Override
        public @Nullable Resource<Model> bambooLargeLeaves() {
            return get("models/block/bamboo_large_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> bambooSapling() {
            return get("models/block/bamboo_sapling.json");
        }

        @Override
        public @Nullable Resource<Model> bambooSmallLeaves() {
            return get("models/block/bamboo_small_leaves.json");
        }

        @Override
        public @Nullable Resource<Model> barrel() {
            return get("models/block/barrel.json");
        }

        @Override
        public @Nullable Resource<Model> barrelOpen() {
            return get("models/block/barrel_open.json");
        }

        @Override
        public @Nullable Resource<Model> bellBetweenWalls() {
            return get("models/block/bell_between_walls.json");
        }

        @Override
        public @Nullable Resource<Model> bellCeiling() {
            return get("models/block/bell_ceiling.json");
        }

        @Override
        public @Nullable Resource<Model> bellFloor() {
            return get("models/block/bell_floor.json");
        }

        @Override
        public @Nullable Resource<Model> bellWall() {
            return get("models/block/bell_wall.json");
        }

        @Override
        public @Nullable Resource<Model> birchSign() {
            return get("models/block/birch_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blastFurnace() {
            return get("models/block/blast_furnace.json");
        }

        @Override
        public @Nullable Resource<Model> blastFurnaceOn() {
            return get("models/block/blast_furnace_on.json");
        }

        @Override
        public @Nullable Resource<Model> brickWallInventory() {
            return get("models/block/brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> brickWallPost() {
            return get("models/block/brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> brickWallSide() {
            return get("models/block/brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> campfire() {
            return get("models/block/campfire.json");
        }

        @Override
        public @Nullable Resource<Model> campfireOff() {
            return get("models/block/campfire_off.json");
        }

        @Override
        public @Nullable Resource<Model> cartographyTable() {
            return get("models/block/cartography_table.json");
        }

        @Override
        public @Nullable Resource<Model> composter() {
            return get("models/block/composter.json");
        }

        @Override
        public @Nullable Resource<Model> composterContents1() {
            return get("models/block/composter_contents1.json");
        }

        @Override
        public @Nullable Resource<Model> composterContents2() {
            return get("models/block/composter_contents2.json");
        }

        @Override
        public @Nullable Resource<Model> composterContents3() {
            return get("models/block/composter_contents3.json");
        }

        @Override
        public @Nullable Resource<Model> composterContents4() {
            return get("models/block/composter_contents4.json");
        }

        @Override
        public @Nullable Resource<Model> composterContents5() {
            return get("models/block/composter_contents5.json");
        }

        @Override
        public @Nullable Resource<Model> composterContents6() {
            return get("models/block/composter_contents6.json");
        }

        @Override
        public @Nullable Resource<Model> composterContents7() {
            return get("models/block/composter_contents7.json");
        }

        @Override
        public @Nullable Resource<Model> composterContentsReady() {
            return get("models/block/composter_contents_ready.json");
        }

        @Override
        public @Nullable Resource<Model> cornflower() {
            return get("models/block/cornflower.json");
        }

        @Override
        public @Nullable Resource<Model> cutRedSandstoneSlab() {
            return get("models/block/cut_red_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> cutRedSandstoneSlabTop() {
            return get("models/block/cut_red_sandstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> cutSandstoneSlab() {
            return get("models/block/cut_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> cutSandstoneSlabTop() {
            return get("models/block/cut_sandstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakSign() {
            return get("models/block/dark_oak_sign.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteSlab() {
            return get("models/block/diorite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteSlabTop() {
            return get("models/block/diorite_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteStairs() {
            return get("models/block/diorite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteStairsInner() {
            return get("models/block/diorite_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteStairsOuter() {
            return get("models/block/diorite_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteWallInventory() {
            return get("models/block/diorite_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteWallPost() {
            return get("models/block/diorite_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteWallSide() {
            return get("models/block/diorite_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBrickSlab() {
            return get("models/block/end_stone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBrickSlabTop() {
            return get("models/block/end_stone_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBrickStairs() {
            return get("models/block/end_stone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBrickStairsInner() {
            return get("models/block/end_stone_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBrickStairsOuter() {
            return get("models/block/end_stone_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBrickWallInventory() {
            return get("models/block/end_stone_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBrickWallPost() {
            return get("models/block/end_stone_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBrickWallSide() {
            return get("models/block/end_stone_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> fletchingTable() {
            return get("models/block/fletching_table.json");
        }

        @Override
        public @Nullable Resource<Model> graniteSlab() {
            return get("models/block/granite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> graniteSlabTop() {
            return get("models/block/granite_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> graniteStairs() {
            return get("models/block/granite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> graniteStairsInner() {
            return get("models/block/granite_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> graniteStairsOuter() {
            return get("models/block/granite_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> graniteWallInventory() {
            return get("models/block/granite_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> graniteWallPost() {
            return get("models/block/granite_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> graniteWallSide() {
            return get("models/block/granite_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> grindstone() {
            return get("models/block/grindstone.json");
        }

        @Override
        public @Nullable Resource<Model> hangingLantern() {
            return get("models/block/lantern_hanging.json");
        }

        @Override
        public @Nullable Resource<Model> jigsaw() {
            return get("models/block/jigsaw.json");
        }

        @Override
        public @Nullable Resource<Model> jungleSign() {
            return get("models/block/jungle_sign.json");
        }

        @Override
        public @Nullable Resource<Model> lantern() {
            return get("models/block/lantern.json");
        }

        @Override
        public @Nullable Resource<Model> lectern() {
            return get("models/block/lectern.json");
        }

        @Override
        public @Nullable Resource<Model> lilyOfTheValley() {
            return get("models/block/lily_of_the_valley.json");
        }

        @Override
        public @Nullable Resource<Model> loom() {
            return get("models/block/loom.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestoneSlab() {
            return get("models/block/mossy_cobblestone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestoneSlabTop() {
            return get("models/block/mossy_cobblestone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestoneStairs() {
            return get("models/block/mossy_cobblestone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestoneStairsInner() {
            return get("models/block/mossy_cobblestone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestoneStairsOuter() {
            return get("models/block/mossy_cobblestone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBrickSlab() {
            return get("models/block/mossy_stone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBrickSlabTop() {
            return get("models/block/mossy_stone_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBrickStairs() {
            return get("models/block/mossy_stone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBrickStairsInner() {
            return get("models/block/mossy_stone_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBrickStairsOuter() {
            return get("models/block/mossy_stone_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBrickWallInventory() {
            return get("models/block/mossy_stone_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBrickWallPost() {
            return get("models/block/mossy_stone_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBrickWallSide() {
            return get("models/block/mossy_stone_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickWallInventory() {
            return get("models/block/nether_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickWallPost() {
            return get("models/block/nether_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickWallSide() {
            return get("models/block/nether_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> orientableWithBottom() {
            return get("models/block/orientable_with_bottom.json");
        }

        @Override
        public @Nullable Resource<Model> polishedAndesiteSlab() {
            return get("models/block/polished_andesite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedAndesiteSlabTop() {
            return get("models/block/polished_andesite_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> polishedAndesiteStairs() {
            return get("models/block/polished_andesite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> polishedAndesiteStairsInner() {
            return get("models/block/polished_andesite_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> polishedAndesiteStairsOuter() {
            return get("models/block/polished_andesite_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDioriteSlab() {
            return get("models/block/polished_diorite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDioriteSlabTop() {
            return get("models/block/polished_diorite_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDioriteStairs() {
            return get("models/block/polished_diorite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDioriteStairsInner() {
            return get("models/block/polished_diorite_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDioriteStairsOuter() {
            return get("models/block/polished_diorite_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> polishedGraniteSlab() {
            return get("models/block/polished_granite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedGraniteSlabTop() {
            return get("models/block/polished_granite_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> polishedGraniteStairs() {
            return get("models/block/polished_granite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> polishedGraniteStairsInner() {
            return get("models/block/polished_granite_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> polishedGraniteStairsOuter() {
            return get("models/block/polished_granite_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> pottedBamboo() {
            return get("models/block/potted_bamboo.json");
        }

        @Override
        public @Nullable Resource<Model> pottedCornflower() {
            return get("models/block/potted_cornflower.json");
        }

        @Override
        public @Nullable Resource<Model> pottedLilyOfTheValley() {
            return get("models/block/potted_lily_of_the_valley.json");
        }

        @Override
        public @Nullable Resource<Model> pottedWitherRose() {
            return get("models/block/potted_wither_rose.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineWallInventory() {
            return get("models/block/prismarine_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineWallPost() {
            return get("models/block/prismarine_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineWallSide() {
            return get("models/block/prismarine_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrickSlab() {
            return get("models/block/red_nether_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrickSlabTop() {
            return get("models/block/red_nether_brick_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrickStairs() {
            return get("models/block/red_nether_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrickStairsInner() {
            return get("models/block/red_nether_brick_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrickStairsOuter() {
            return get("models/block/red_nether_brick_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrickWallInventory() {
            return get("models/block/red_nether_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrickWallPost() {
            return get("models/block/red_nether_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrickWallSide() {
            return get("models/block/red_nether_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstoneWallInventory() {
            return get("models/block/red_sandstone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstoneWallPost() {
            return get("models/block/red_sandstone_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstoneWallSide() {
            return get("models/block/red_sandstone_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneWallInventory() {
            return get("models/block/sandstone_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneWallPost() {
            return get("models/block/sandstone_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneWallSide() {
            return get("models/block/sandstone_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> scaffoldingStable() {
            return get("models/block/scaffolding_stable.json");
        }

        @Override
        public @Nullable Resource<Model> scaffoldingUnstable() {
            return get("models/block/scaffolding_unstable.json");
        }

        @Override
        public @Nullable Resource<Model> smithingTable() {
            return get("models/block/smithing_table.json");
        }

        @Override
        public @Nullable Resource<Model> smoker() {
            return get("models/block/smoker.json");
        }

        @Override
        public @Nullable Resource<Model> smokerOn() {
            return get("models/block/smoker_on.json");
        }

        @Override
        public @Nullable Resource<Model> smoothQuartzSlab() {
            return get("models/block/smooth_quartz_slab.json");
        }

        @Override
        public @Nullable Resource<Model> smoothQuartzSlabTop() {
            return get("models/block/smooth_quartz_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> smoothQuartzStairs() {
            return get("models/block/smooth_quartz_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> smoothQuartzStairsInner() {
            return get("models/block/smooth_quartz_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> smoothQuartzStairsOuter() {
            return get("models/block/smooth_quartz_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> smoothRedSandstoneSlab() {
            return get("models/block/smooth_red_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> smoothRedSandstoneSlabTop() {
            return get("models/block/smooth_red_sandstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> smoothRedSandstoneStairs() {
            return get("models/block/smooth_red_sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> smoothRedSandstoneStairsInner() {
            return get("models/block/smooth_red_sandstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> smoothRedSandstoneStairsOuter() {
            return get("models/block/smooth_red_sandstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> smoothSandstoneSlab() {
            return get("models/block/smooth_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> smoothSandstoneSlabTop() {
            return get("models/block/smooth_sandstone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> smoothSandstoneStairs() {
            return get("models/block/smooth_sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> smoothSandstoneStairsInner() {
            return get("models/block/smooth_sandstone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> smoothSandstoneStairsOuter() {
            return get("models/block/smooth_sandstone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> smoothStoneSlabDouble() {
            return get("models/block/smooth_stone_slab_double.json");
        }

        @Override
        public @Nullable Resource<Model> smoothStoneSlabTop() {
            return get("models/block/smooth_stone_slab_top.json");
        }

        @Override
        public @Nullable Resource<Model> spruceSign() {
            return get("models/block/spruce_sign.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickWallInventory() {
            return get("models/block/stone_brick_wall_inventory.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickWallPost() {
            return get("models/block/stone_brick_wall_post.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickWallSide() {
            return get("models/block/stone_brick_wall_side.json");
        }

        @Override
        public @Nullable Resource<Model> stoneStairsInner() {
            return get("models/block/stone_stairs_inner.json");
        }

        @Override
        public @Nullable Resource<Model> stoneStairsOuter() {
            return get("models/block/stone_stairs_outer.json");
        }

        @Override
        public @Nullable Resource<Model> stonecutter() {
            return get("models/block/stonecutter.json");
        }

        @Override
        public @Nullable Resource<Model> sweetBerryBushStage0() {
            return get("models/block/sweet_berry_bush_stage0.json");
        }

        @Override
        public @Nullable Resource<Model> sweetBerryBushStage1() {
            return get("models/block/sweet_berry_bush_stage1.json");
        }

        @Override
        public @Nullable Resource<Model> sweetBerryBushStage2() {
            return get("models/block/sweet_berry_bush_stage2.json");
        }

        @Override
        public @Nullable Resource<Model> sweetBerryBushStage3() {
            return get("models/block/sweet_berry_bush_stage3.json");
        }

        @Override
        public @Nullable Resource<Model> witherRose() {
            return get("models/block/wither_rose.json");
        }

    }

    static class ModelsItemImpl extends Minecraft1131PlatformImpl.ModelsItemImpl implements ModelsItem {

        public ModelsItemImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Model> acaciaSign() {
            return get("models/item/acacia_sign.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteSlab() {
            return get("models/item/andesite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteStairs() {
            return get("models/item/andesite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> andesiteWall() {
            return get("models/item/andesite_wall.json");
        }

        @Override
        public @Nullable Resource<Model> bamboo() {
            return get("models/item/bamboo.json");
        }

        @Override
        public @Nullable Resource<Model> barrel() {
            return get("models/item/barrel.json");
        }

        @Override
        public @Nullable Resource<Model> bell() {
            return get("models/item/bell.json");
        }

        @Override
        public @Nullable Resource<Model> birchSign() {
            return get("models/item/birch_sign.json");
        }

        @Override
        public @Nullable Resource<Model> blackDye() {
            return get("models/item/black_dye.json");
        }

        @Override
        public @Nullable Resource<Model> blastFurnace() {
            return get("models/item/blast_furnace.json");
        }

        @Override
        public @Nullable Resource<Model> blueDye() {
            return get("models/item/blue_dye.json");
        }

        @Override
        public @Nullable Resource<Model> brickWall() {
            return get("models/item/brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> brownDye() {
            return get("models/item/brown_dye.json");
        }

        @Override
        public @Nullable Resource<Model> campfire() {
            return get("models/item/campfire.json");
        }

        @Override
        public @Nullable Resource<Model> cartographyTable() {
            return get("models/item/cartography_table.json");
        }

        @Override
        public @Nullable Resource<Model> catSpawnEgg() {
            return get("models/item/cat_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> composter() {
            return get("models/item/composter.json");
        }

        @Override
        public @Nullable Resource<Model> cornflower() {
            return get("models/item/cornflower.json");
        }

        @Override
        public @Nullable Resource<Model> creeperBannerPattern() {
            return get("models/item/creeper_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> crossbow() {
            return get("models/item/crossbow.json");
        }

        @Override
        public @Nullable Resource<Model> crossbowArrow() {
            return get("models/item/crossbow_arrow.json");
        }

        @Override
        public @Nullable Resource<Model> crossbowFirework() {
            return get("models/item/crossbow_firework.json");
        }

        @Override
        public @Nullable Resource<Model> crossbowPulling0() {
            return get("models/item/crossbow_pulling_0.json");
        }

        @Override
        public @Nullable Resource<Model> crossbowPulling1() {
            return get("models/item/crossbow_pulling_1.json");
        }

        @Override
        public @Nullable Resource<Model> crossbowPulling2() {
            return get("models/item/crossbow_pulling_2.json");
        }

        @Override
        public @Nullable Resource<Model> cutRedSandstoneSlab() {
            return get("models/item/cut_red_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> cutSandstoneSlab() {
            return get("models/item/cut_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> darkOakSign() {
            return get("models/item/dark_oak_sign.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteSlab() {
            return get("models/item/diorite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteStairs() {
            return get("models/item/diorite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> dioriteWall() {
            return get("models/item/diorite_wall.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBrickSlab() {
            return get("models/item/end_stone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBrickStairs() {
            return get("models/item/end_stone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> endStoneBrickWall() {
            return get("models/item/end_stone_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> fletchingTable() {
            return get("models/item/fletching_table.json");
        }

        @Override
        public @Nullable Resource<Model> flowerBannerPattern() {
            return get("models/item/flower_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> foxSpawnEgg() {
            return get("models/item/fox_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> globeBannerPattern() {
            return get("models/item/globe_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> graniteSlab() {
            return get("models/item/granite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> graniteStairs() {
            return get("models/item/granite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> graniteWall() {
            return get("models/item/granite_wall.json");
        }

        @Override
        public @Nullable Resource<Model> grindstone() {
            return get("models/item/grindstone.json");
        }

        @Override
        public @Nullable Resource<Model> jigsaw() {
            return get("models/item/jigsaw.json");
        }

        @Override
        public @Nullable Resource<Model> jungleSign() {
            return get("models/item/jungle_sign.json");
        }

        @Override
        public @Nullable Resource<Model> lantern() {
            return get("models/item/lantern.json");
        }

        @Override
        public @Nullable Resource<Model> leatherHorseArmor() {
            return get("models/item/leather_horse_armor.json");
        }

        @Override
        public @Nullable Resource<Model> lectern() {
            return get("models/item/lectern.json");
        }

        @Override
        public @Nullable Resource<Model> lilyOfTheValley() {
            return get("models/item/lily_of_the_valley.json");
        }

        @Override
        public @Nullable Resource<Model> loom() {
            return get("models/item/loom.json");
        }

        @Override
        public @Nullable Resource<Model> mojangBannerPattern() {
            return get("models/item/mojang_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestoneSlab() {
            return get("models/item/mossy_cobblestone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> mossyCobblestoneStairs() {
            return get("models/item/mossy_cobblestone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBrickSlab() {
            return get("models/item/mossy_stone_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBrickStairs() {
            return get("models/item/mossy_stone_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> mossyStoneBrickWall() {
            return get("models/item/mossy_stone_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> netherBrickWall() {
            return get("models/item/nether_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> pandaSpawnEgg() {
            return get("models/item/panda_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> pillagerSpawnEgg() {
            return get("models/item/pillager_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> polishedAndesiteSlab() {
            return get("models/item/polished_andesite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedAndesiteStairs() {
            return get("models/item/polished_andesite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDioriteSlab() {
            return get("models/item/polished_diorite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedDioriteStairs() {
            return get("models/item/polished_diorite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> polishedGraniteSlab() {
            return get("models/item/polished_granite_slab.json");
        }

        @Override
        public @Nullable Resource<Model> polishedGraniteStairs() {
            return get("models/item/polished_granite_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> prismarineWall() {
            return get("models/item/prismarine_wall.json");
        }

        @Override
        public @Nullable Resource<Model> ravagerSpawnEgg() {
            return get("models/item/ravager_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrickSlab() {
            return get("models/item/red_nether_brick_slab.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrickStairs() {
            return get("models/item/red_nether_brick_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> redNetherBrickWall() {
            return get("models/item/red_nether_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> redSandstoneWall() {
            return get("models/item/red_sandstone_wall.json");
        }

        @Override
        public @Nullable Resource<Model> sandstoneWall() {
            return get("models/item/sandstone_wall.json");
        }

        @Override
        public @Nullable Resource<Model> scaffolding() {
            return get("models/item/scaffolding.json");
        }

        @Override
        public @Nullable Resource<Model> skullBannerPattern() {
            return get("models/item/skull_banner_pattern.json");
        }

        @Override
        public @Nullable Resource<Model> smithingTable() {
            return get("models/item/smithing_table.json");
        }

        @Override
        public @Nullable Resource<Model> smoker() {
            return get("models/item/smoker.json");
        }

        @Override
        public @Nullable Resource<Model> smoothQuartzSlab() {
            return get("models/item/smooth_quartz_slab.json");
        }

        @Override
        public @Nullable Resource<Model> smoothQuartzStairs() {
            return get("models/item/smooth_quartz_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> smoothRedSandstoneSlab() {
            return get("models/item/smooth_red_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> smoothRedSandstoneStairs() {
            return get("models/item/smooth_red_sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> smoothSandstoneSlab() {
            return get("models/item/smooth_sandstone_slab.json");
        }

        @Override
        public @Nullable Resource<Model> smoothSandstoneStairs() {
            return get("models/item/smooth_sandstone_stairs.json");
        }

        @Override
        public @Nullable Resource<Model> spruceSign() {
            return get("models/item/spruce_sign.json");
        }

        @Override
        public @Nullable Resource<Model> stoneBrickWall() {
            return get("models/item/stone_brick_wall.json");
        }

        @Override
        public @Nullable Resource<Model> stonecutter() {
            return get("models/item/stonecutter.json");
        }

        @Override
        public @Nullable Resource<Model> suspiciousStew() {
            return get("models/item/suspicious_stew.json");
        }

        @Override
        public @Nullable Resource<Model> sweetBerries() {
            return get("models/item/sweet_berries.json");
        }

        @Override
        public @Nullable Resource<Model> traderLlamaSpawnEgg() {
            return get("models/item/trader_llama_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> wanderingTraderSpawnEgg() {
            return get("models/item/wandering_trader_spawn_egg.json");
        }

        @Override
        public @Nullable Resource<Model> whiteDye() {
            return get("models/item/white_dye.json");
        }

        @Override
        public @Nullable Resource<Model> witherRose() {
            return get("models/item/wither_rose.json");
        }

    }

    static class LanguagesImpl extends Minecraft1131PlatformImpl.LanguagesImpl implements Languages {

        public LanguagesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @Nullable Resource<Language> baRu() {
            return get("lang/ba_ru.json");
        }

        @Override
        public @Nullable Resource<Language> esEc() {
            return get("lang/es_ec.json");
        }

        @Override
        public @Nullable Resource<Language> esan() {
            return get("lang/esan.json");
        }

        @Override
        public @Nullable Resource<Language> gotDe() {
            return get("lang/got_de.json");
        }

        @Override
        public @Nullable Resource<Language> isv() {
            return get("lang/isv.json");
        }

        @Override
        public @Nullable Resource<Language> scn() {
            return null;
        }

        @Override
        public @Nullable Resource<Language> tlPh() {
            return get("lang/tl_ph.json");
        }

        @Override
        public @Nullable Resource<Language> yiDe() {
            return get("lang/yi_de.json");
        }

    }

    static class BlockTagsImpl extends Minecraft1131PlatformImpl.BlockTagsImpl implements BlockTags {

        @Override
        public @NotNull Feature.Tag bambooPlantableOn() {
            return Feature.Tag.of("minecraft", "bamboo_plantable_on");
        }

        @Override
        public @NotNull Feature.Tag beds() {
            return Feature.Tag.of("minecraft", "beds");
        }

        @Override
        public @NotNull Feature.Tag dirtLike() {
            return Feature.Tag.of("minecraft", "dirt_like");
        }

        @Override
        public @NotNull Feature.Tag dragonImmune() {
            return Feature.Tag.of("minecraft", "dragon_immune");
        }

        @Override
        public @NotNull Feature.Tag fences() {
            return Feature.Tag.of("minecraft", "fences");
        }

        @Override
        public @NotNull Feature.Tag signs() {
            return Feature.Tag.of("minecraft", "signs");
        }

        @Override
        public @NotNull Feature.Tag smallFlowers() {
            return Feature.Tag.of("minecraft", "small_flowers");
        }

        @Override
        public @NotNull Feature.Tag standingSigns() {
            return Feature.Tag.of("minecraft", "standing_signs");
        }

        @Override
        public @NotNull Feature.Tag wallSigns() {
            return Feature.Tag.of("minecraft", "wall_signs");
        }

        @Override
        public @NotNull Feature.Tag walls() {
            return Feature.Tag.of("minecraft", "walls");
        }

        @Override
        public @NotNull Feature.Tag witherImmune() {
            return Feature.Tag.of("minecraft", "wither_immune");
        }

        @Override
        public @NotNull Feature.Tag woodenFences() {
            return Feature.Tag.of("minecraft", "wooden_fences");
        }

    }

    static class ItemTagsImpl extends Minecraft1130PlatformImpl.ItemTagsImpl implements ItemTags {

        @Override
        public @NotNull Feature.Tag arrows() {
            return Feature.Tag.of("minecraft", "arrows");
        }

        @Override
        public @NotNull Feature.Tag beds() {
            return Feature.Tag.of("minecraft", "beds");
        }

        @Override
        public @NotNull Feature.Tag coals() {
            return Feature.Tag.of("minecraft", "coals");
        }

        @Override
        public @NotNull Feature.Tag fences() {
            return Feature.Tag.of("minecraft", "fences");
        }

        @Override
        public @NotNull Feature.Tag musicDiscs() {
            return Feature.Tag.of("minecraft", "music_discs");
        }

        @Override
        public @NotNull Feature.Tag signs() {
            return Feature.Tag.of("minecraft", "signs");
        }

        @Override
        public @NotNull Feature.Tag smallFlowers() {
            return Feature.Tag.of("minecraft", "small_flowers");
        }

        @Override
        public @NotNull Feature.Tag walls() {
            return Feature.Tag.of("minecraft", "walls");
        }

        @Override
        public @NotNull Feature.Tag woodenFences() {
            return Feature.Tag.of("minecraft", "wooden_fences");
        }

    }

    static class EntityTagsImpl extends Minecraft100PlatformImpl.EntityTagsImpl implements EntityTags {

        @Override
        public @NotNull Feature.Tag raiders() {
            return Feature.Tag.of("minecraft", "raiders");
        }

        @Override
        public @NotNull Feature.Tag skeletons() {
            return Feature.Tag.of("minecraft", "skeletons");
        }

    }

    static class RecipeTagsImpl extends Minecraft100PlatformImpl.RecipeTagsImpl implements RecipeTags {

        @Override
        public @NotNull Feature.Tag blasting() {
            return Feature.Tag.of("minecraft", "blasting");
        }

        @Override
        public @NotNull Feature.Tag campfireCooking() {
            return Feature.Tag.of("minecraft", "campfire_cooking");
        }

        @Override
        public @NotNull Feature.Tag crafting() {
            return Feature.Tag.of("minecraft", "crafting");
        }

        @Override
        public @NotNull Feature.Tag smelting() {
            return Feature.Tag.of("minecraft", "smelting");
        }

        @Override
        public @NotNull Feature.Tag smoking() {
            return Feature.Tag.of("minecraft", "smoking");
        }

        @Override
        public @NotNull Feature.Tag stonecutting() {
            return Feature.Tag.of("minecraft", "stonecutting");
        }

    }

    static class SpawnCategoriesImpl extends Minecraft142PlatformImpl.SpawnCategoriesImpl implements SpawnCategories {

        public SpawnCategoriesImpl(@NotNull NexoMinecraft nexo) {
            super(nexo);
        }

        @Override
        public @NotNull Key<Key.SpawnCategory> misc() {
            return this.nexo.createKey("minecraft", "misc");
        }

    }

    static class ColorsSignImpl implements ColorsSign {

        @Override
        public @Nullable Color black() {
            return MinecraftColors.resolve("sign/black");
        }

        @Override
        public @Nullable Color blue() {
            return MinecraftColors.resolve("sign/blue");
        }

        @Override
        public @Nullable Color brown() {
            return MinecraftColors.resolve("sign/brown");
        }

        @Override
        public @Nullable Color cyan() {
            return MinecraftColors.resolve("sign/cyan");
        }

        @Override
        public @Nullable Color gray() {
            return MinecraftColors.resolve("sign/gray");
        }

        @Override
        public @Nullable Color green() {
            return MinecraftColors.resolve("sign/green");
        }

        @Override
        public @Nullable Color lightBlue() {
            return MinecraftColors.resolve("sign/light_blue");
        }

        @Override
        public @Nullable Color lightGray() {
            return MinecraftColors.resolve("sign/light_gray");
        }

        @Override
        public @Nullable Color lime() {
            return MinecraftColors.resolve("sign/lime");
        }

        @Override
        public @Nullable Color magenta() {
            return MinecraftColors.resolve("sign/magenta");
        }

        @Override
        public @Nullable Color orange() {
            return MinecraftColors.resolve("sign/orange");
        }

        @Override
        public @Nullable Color pink() {
            return MinecraftColors.resolve("sign/pink");
        }

        @Override
        public @Nullable Color purple() {
            return MinecraftColors.resolve("sign/purple");
        }

        @Override
        public @Nullable Color red() {
            return MinecraftColors.resolve("sign/red");
        }

        @Override
        public @Nullable Color white() {
            return MinecraftColors.resolve("sign/white");
        }

        @Override
        public @Nullable Color yellow() {
            return MinecraftColors.resolve("sign/yellow");
        }

    }

}
