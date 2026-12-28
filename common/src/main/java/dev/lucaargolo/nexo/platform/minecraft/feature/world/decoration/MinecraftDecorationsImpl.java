package dev.lucaargolo.nexo.platform.minecraft.feature.world.decoration;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.decoration.MinecraftDecorations;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftDecorationsImpl implements MinecraftDecorations {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftDecorationsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable DecorationBase acacia() {
        return get("acacia");
    }

    @Override
    public @Nullable DecorationBase acaciaChecked() {
        return get("acacia_checked");
    }

    @Override
    public @Nullable DecorationBase amethystGeode() {
        return get("amethyst_geode");
    }

    @Override
    public @Nullable DecorationBase bamboo() {
        return get("bamboo");
    }

    @Override
    public @Nullable DecorationBase bambooLight() {
        return get("bamboo_light");
    }

    @Override
    public @Nullable DecorationBase bambooVegetation() {
        return get("bamboo_vegetation");
    }

    @Override
    public @Nullable DecorationBase basaltBlobs() {
        return get("basalt_blobs");
    }

    @Override
    public @Nullable DecorationBase basaltPillar() {
        return get("basalt_pillar");
    }

    @Override
    public @Nullable DecorationBase birchBees0002() {
        return get("birch_bees_0002");
    }

    @Override
    public @Nullable DecorationBase birchBees002() {
        return get("birch_bees_002");
    }

    @Override
    public @Nullable DecorationBase birchChecked() {
        return get("birch_checked");
    }

    @Override
    public @Nullable DecorationBase birchTall() {
        return get("birch_tall");
    }

    @Override
    public @Nullable DecorationBase blackstoneBlobs() {
        return get("blackstone_blobs");
    }

    @Override
    public @Nullable DecorationBase blueIce() {
        return get("blue_ice");
    }

    @Override
    public @Nullable DecorationBase brownMushroomNether() {
        return get("brown_mushroom_nether");
    }

    @Override
    public @Nullable DecorationBase brownMushroomNormal() {
        return get("brown_mushroom_normal");
    }

    @Override
    public @Nullable DecorationBase brownMushroomOldGrowth() {
        return get("brown_mushroom_old_growth");
    }

    @Override
    public @Nullable DecorationBase brownMushroomSwamp() {
        return get("brown_mushroom_swamp");
    }

    @Override
    public @Nullable DecorationBase brownMushroomTaiga() {
        return get("brown_mushroom_taiga");
    }

    @Override
    public @Nullable DecorationBase caveVines() {
        return get("cave_vines");
    }

    @Override
    public @Nullable DecorationBase cherryBees005() {
        return get("cherry_bees_005");
    }

    @Override
    public @Nullable DecorationBase cherryChecked() {
        return get("cherry_checked");
    }

    @Override
    public @Nullable DecorationBase chorusPlant() {
        return get("chorus_plant");
    }

    @Override
    public @Nullable DecorationBase classicVinesCaveFeature() {
        return get("classic_vines_cave_feature");
    }

    @Override
    public @Nullable DecorationBase crimsonForestVegetation() {
        return get("crimson_forest_vegetation");
    }

    @Override
    public @Nullable DecorationBase crimsonFungi() {
        return get("crimson_fungi");
    }

    @Override
    public @Nullable DecorationBase darkForestVegetation() {
        return get("dark_forest_vegetation");
    }

    @Override
    public @Nullable DecorationBase darkOakChecked() {
        return get("dark_oak_checked");
    }

    @Override
    public @Nullable DecorationBase delta() {
        return get("delta");
    }

    @Override
    public @Nullable DecorationBase desertWell() {
        return get("desert_well");
    }

    @Override
    public @Nullable DecorationBase diskClay() {
        return get("disk_clay");
    }

    @Override
    public @Nullable DecorationBase diskGrass() {
        return get("disk_grass");
    }

    @Override
    public @Nullable DecorationBase diskGravel() {
        return get("disk_gravel");
    }

    @Override
    public @Nullable DecorationBase diskSand() {
        return get("disk_sand");
    }

    @Override
    public @Nullable DecorationBase dripstoneCluster() {
        return get("dripstone_cluster");
    }

    @Override
    public @Nullable DecorationBase endGatewayReturn() {
        return get("end_gateway_return");
    }

    @Override
    public @Nullable DecorationBase endIslandDecorated() {
        return get("end_island_decorated");
    }

    @Override
    public @Nullable DecorationBase endPlatform() {
        return get("end_platform");
    }

    @Override
    public @Nullable DecorationBase endSpike() {
        return get("end_spike");
    }

    @Override
    public @Nullable DecorationBase fancyOakBees() {
        return get("fancy_oak_bees");
    }

    @Override
    public @Nullable DecorationBase fancyOakBees0002() {
        return get("fancy_oak_bees_0002");
    }

    @Override
    public @Nullable DecorationBase fancyOakBees002() {
        return get("fancy_oak_bees_002");
    }

    @Override
    public @Nullable DecorationBase fancyOakChecked() {
        return get("fancy_oak_checked");
    }

    @Override
    public @Nullable DecorationBase flowerCherry() {
        return get("flower_cherry");
    }

    @Override
    public @Nullable DecorationBase flowerDefault() {
        return get("flower_default");
    }

    @Override
    public @Nullable DecorationBase flowerFlowerForest() {
        return get("flower_flower_forest");
    }

    @Override
    public @Nullable DecorationBase flowerForestFlowers() {
        return get("flower_forest_flowers");
    }

    @Override
    public @Nullable DecorationBase flowerMeadow() {
        return get("flower_meadow");
    }

    @Override
    public @Nullable DecorationBase flowerPlain() {
        return get("flower_plain");
    }

    @Override
    public @Nullable DecorationBase flowerPlains() {
        return get("flower_plains");
    }

    @Override
    public @Nullable DecorationBase flowerSwamp() {
        return get("flower_swamp");
    }

    @Override
    public @Nullable DecorationBase flowerWarm() {
        return get("flower_warm");
    }

    @Override
    public @Nullable DecorationBase forestFlowers() {
        return get("forest_flowers");
    }

    @Override
    public @Nullable DecorationBase forestRock() {
        return get("forest_rock");
    }

    @Override
    public @Nullable DecorationBase fossilLower() {
        return get("fossil_lower");
    }

    @Override
    public @Nullable DecorationBase fossilUpper() {
        return get("fossil_upper");
    }

    @Override
    public @Nullable DecorationBase freezeTopLayer() {
        return get("freeze_top_layer");
    }

    @Override
    public @Nullable DecorationBase glowLichen() {
        return get("glow_lichen");
    }

    @Override
    public @Nullable DecorationBase glowstone() {
        return get("glowstone");
    }

    @Override
    public @Nullable DecorationBase glowstoneExtra() {
        return get("glowstone_extra");
    }

    @Override
    public @Nullable DecorationBase grassBonemeal() {
        return get("grass_bonemeal");
    }

    @Override
    public @Nullable DecorationBase icePatch() {
        return get("ice_patch");
    }

    @Override
    public @Nullable DecorationBase iceSpike() {
        return get("ice_spike");
    }

    @Override
    public @Nullable DecorationBase icebergBlue() {
        return get("iceberg_blue");
    }

    @Override
    public @Nullable DecorationBase icebergPacked() {
        return get("iceberg_packed");
    }

    @Override
    public @Nullable DecorationBase jungleBush() {
        return get("jungle_bush");
    }

    @Override
    public @Nullable DecorationBase jungleTree() {
        return get("jungle_tree");
    }

    @Override
    public @Nullable DecorationBase kelpCold() {
        return get("kelp_cold");
    }

    @Override
    public @Nullable DecorationBase kelpWarm() {
        return get("kelp_warm");
    }

    @Override
    public @Nullable DecorationBase lakeLavaSurface() {
        return get("lake_lava_surface");
    }

    @Override
    public @Nullable DecorationBase lakeLavaUnderground() {
        return get("lake_lava_underground");
    }

    @Override
    public @Nullable DecorationBase largeBasaltColumns() {
        return get("large_basalt_columns");
    }

    @Override
    public @Nullable DecorationBase largeDripstone() {
        return get("large_dripstone");
    }

    @Override
    public @Nullable DecorationBase lushCavesCeilingVegetation() {
        return get("lush_caves_ceiling_vegetation");
    }

    @Override
    public @Nullable DecorationBase lushCavesClay() {
        return get("lush_caves_clay");
    }

    @Override
    public @Nullable DecorationBase lushCavesVegetation() {
        return get("lush_caves_vegetation");
    }

    @Override
    public @Nullable DecorationBase mangroveChecked() {
        return get("mangrove_checked");
    }

    @Override
    public @Nullable DecorationBase megaJungleTreeChecked() {
        return get("mega_jungle_tree_checked");
    }

    @Override
    public @Nullable DecorationBase megaPineChecked() {
        return get("mega_pine_checked");
    }

    @Override
    public @Nullable DecorationBase megaSpruceChecked() {
        return get("mega_spruce_checked");
    }

    @Override
    public @Nullable DecorationBase monsterRoom() {
        return get("monster_room");
    }

    @Override
    public @Nullable DecorationBase monsterRoomDeep() {
        return get("monster_room_deep");
    }

    @Override
    public @Nullable DecorationBase mushroomIslandVegetation() {
        return get("mushroom_island_vegetation");
    }

    @Override
    public @Nullable DecorationBase netherSprouts() {
        return get("nether_sprouts");
    }

    @Override
    public @Nullable DecorationBase oak() {
        return get("oak");
    }

    @Override
    public @Nullable DecorationBase oakBees0002() {
        return get("oak_bees_0002");
    }

    @Override
    public @Nullable DecorationBase oakBees002() {
        return get("oak_bees_002");
    }

    @Override
    public @Nullable DecorationBase oakChecked() {
        return get("oak_checked");
    }

    @Override
    public @Nullable DecorationBase oreAncientDebrisLarge() {
        return get("ore_ancient_debris_large");
    }

    @Override
    public @Nullable DecorationBase oreAndesiteLower() {
        return get("ore_andesite_lower");
    }

    @Override
    public @Nullable DecorationBase oreAndesiteUpper() {
        return get("ore_andesite_upper");
    }

    @Override
    public @Nullable DecorationBase oreBlackstone() {
        return get("ore_blackstone");
    }

    @Override
    public @Nullable DecorationBase oreClay() {
        return get("ore_clay");
    }

    @Override
    public @Nullable DecorationBase oreCoalLower() {
        return get("ore_coal_lower");
    }

    @Override
    public @Nullable DecorationBase oreCoalUpper() {
        return get("ore_coal_upper");
    }

    @Override
    public @Nullable DecorationBase oreCopper() {
        return get("ore_copper");
    }

    @Override
    public @Nullable DecorationBase oreCopperLarge() {
        return get("ore_copper_large");
    }

    @Override
    public @Nullable DecorationBase oreDebrisSmall() {
        return get("ore_debris_small");
    }

    @Override
    public @Nullable DecorationBase oreDiamond() {
        return get("ore_diamond");
    }

    @Override
    public @Nullable DecorationBase oreDiamondBuried() {
        return get("ore_diamond_buried");
    }

    @Override
    public @Nullable DecorationBase oreDiamondLarge() {
        return get("ore_diamond_large");
    }

    @Override
    public @Nullable DecorationBase oreDiamondMedium() {
        return get("ore_diamond_medium");
    }

    @Override
    public @Nullable DecorationBase oreDioriteLower() {
        return get("ore_diorite_lower");
    }

    @Override
    public @Nullable DecorationBase oreDioriteUpper() {
        return get("ore_diorite_upper");
    }

    @Override
    public @Nullable DecorationBase oreDirt() {
        return get("ore_dirt");
    }

    @Override
    public @Nullable DecorationBase oreEmerald() {
        return get("ore_emerald");
    }

    @Override
    public @Nullable DecorationBase oreGold() {
        return get("ore_gold");
    }

    @Override
    public @Nullable DecorationBase oreGoldDeltas() {
        return get("ore_gold_deltas");
    }

    @Override
    public @Nullable DecorationBase oreGoldExtra() {
        return get("ore_gold_extra");
    }

    @Override
    public @Nullable DecorationBase oreGoldLower() {
        return get("ore_gold_lower");
    }

    @Override
    public @Nullable DecorationBase oreGoldNether() {
        return get("ore_gold_nether");
    }

    @Override
    public @Nullable DecorationBase oreGraniteLower() {
        return get("ore_granite_lower");
    }

    @Override
    public @Nullable DecorationBase oreGraniteUpper() {
        return get("ore_granite_upper");
    }

    @Override
    public @Nullable DecorationBase oreGravel() {
        return get("ore_gravel");
    }

    @Override
    public @Nullable DecorationBase oreGravelNether() {
        return get("ore_gravel_nether");
    }

    @Override
    public @Nullable DecorationBase oreInfested() {
        return get("ore_infested");
    }

    @Override
    public @Nullable DecorationBase oreIronMiddle() {
        return get("ore_iron_middle");
    }

    @Override
    public @Nullable DecorationBase oreIronSmall() {
        return get("ore_iron_small");
    }

    @Override
    public @Nullable DecorationBase oreIronUpper() {
        return get("ore_iron_upper");
    }

    @Override
    public @Nullable DecorationBase oreLapis() {
        return get("ore_lapis");
    }

    @Override
    public @Nullable DecorationBase oreLapisBuried() {
        return get("ore_lapis_buried");
    }

    @Override
    public @Nullable DecorationBase oreMagma() {
        return get("ore_magma");
    }

    @Override
    public @Nullable DecorationBase oreQuartzDeltas() {
        return get("ore_quartz_deltas");
    }

    @Override
    public @Nullable DecorationBase oreQuartzNether() {
        return get("ore_quartz_nether");
    }

    @Override
    public @Nullable DecorationBase oreRedstone() {
        return get("ore_redstone");
    }

    @Override
    public @Nullable DecorationBase oreRedstoneLower() {
        return get("ore_redstone_lower");
    }

    @Override
    public @Nullable DecorationBase oreSoulSand() {
        return get("ore_soul_sand");
    }

    @Override
    public @Nullable DecorationBase oreTuff() {
        return get("ore_tuff");
    }

    @Override
    public @Nullable DecorationBase patchBerryBush() {
        return get("patch_berry_bush");
    }

    @Override
    public @Nullable DecorationBase patchBerryCommon() {
        return get("patch_berry_common");
    }

    @Override
    public @Nullable DecorationBase patchBerryRare() {
        return get("patch_berry_rare");
    }

    @Override
    public @Nullable DecorationBase patchCactus() {
        return get("patch_cactus");
    }

    @Override
    public @Nullable DecorationBase patchCactusDecorated() {
        return get("patch_cactus_decorated");
    }

    @Override
    public @Nullable DecorationBase patchCactusDesert() {
        return get("patch_cactus_desert");
    }

    @Override
    public @Nullable DecorationBase patchCrimsonRoots() {
        return get("patch_crimson_roots");
    }

    @Override
    public @Nullable DecorationBase patchDeadBush() {
        return get("patch_dead_bush");
    }

    @Override
    public @Nullable DecorationBase patchDeadBush2() {
        return get("patch_dead_bush_2");
    }

    @Override
    public @Nullable DecorationBase patchDeadBushBadlands() {
        return get("patch_dead_bush_badlands");
    }

    @Override
    public @Nullable DecorationBase patchFire() {
        return get("patch_fire");
    }

    @Override
    public @Nullable DecorationBase patchGrassBadlands() {
        return get("patch_grass_badlands");
    }

    @Override
    public @Nullable DecorationBase patchGrassForest() {
        return get("patch_grass_forest");
    }

    @Override
    public @Nullable DecorationBase patchGrassJungle() {
        return get("patch_grass_jungle");
    }

    @Override
    public @Nullable DecorationBase patchGrassNormal() {
        return get("patch_grass_normal");
    }

    @Override
    public @Nullable DecorationBase patchGrassPlain() {
        return get("patch_grass_plain");
    }

    @Override
    public @Nullable DecorationBase patchGrassSavanna() {
        return get("patch_grass_savanna");
    }

    @Override
    public @Nullable DecorationBase patchGrassTaiga() {
        return get("patch_grass_taiga");
    }

    @Override
    public @Nullable DecorationBase patchGrassTaiga2() {
        return get("patch_grass_taiga_2");
    }

    @Override
    public @Nullable DecorationBase patchLargeFern() {
        return get("patch_large_fern");
    }

    @Override
    public @Nullable DecorationBase patchMelon() {
        return get("patch_melon");
    }

    @Override
    public @Nullable DecorationBase patchMelonSparse() {
        return get("patch_melon_sparse");
    }

    @Override
    public @Nullable DecorationBase patchPumpkin() {
        return get("patch_pumpkin");
    }

    @Override
    public @Nullable DecorationBase patchSoulFire() {
        return get("patch_soul_fire");
    }

    @Override
    public @Nullable DecorationBase patchSugarCane() {
        return get("patch_sugar_cane");
    }

    @Override
    public @Nullable DecorationBase patchSugarCaneBadlands() {
        return get("patch_sugar_cane_badlands");
    }

    @Override
    public @Nullable DecorationBase patchSugarCaneDesert() {
        return get("patch_sugar_cane_desert");
    }

    @Override
    public @Nullable DecorationBase patchSugarCaneSwamp() {
        return get("patch_sugar_cane_swamp");
    }

    @Override
    public @Nullable DecorationBase patchSunflower() {
        return get("patch_sunflower");
    }

    @Override
    public @Nullable DecorationBase patchTaigaGrass() {
        return get("patch_taiga_grass");
    }

    @Override
    public @Nullable DecorationBase patchTallGrass() {
        return get("patch_tall_grass");
    }

    @Override
    public @Nullable DecorationBase patchTallGrass2() {
        return get("patch_tall_grass_2");
    }

    @Override
    public @Nullable DecorationBase patchWaterlily() {
        return get("patch_waterlily");
    }

    @Override
    public @Nullable DecorationBase pileHay() {
        return get("pile_hay");
    }

    @Override
    public @Nullable DecorationBase pileIce() {
        return get("pile_ice");
    }

    @Override
    public @Nullable DecorationBase pileMelon() {
        return get("pile_melon");
    }

    @Override
    public @Nullable DecorationBase pilePumpkin() {
        return get("pile_pumpkin");
    }

    @Override
    public @Nullable DecorationBase pileSnow() {
        return get("pile_snow");
    }

    @Override
    public @Nullable DecorationBase pine() {
        return get("pine");
    }

    @Override
    public @Nullable DecorationBase pineChecked() {
        return get("pine_checked");
    }

    @Override
    public @Nullable DecorationBase pineOnSnow() {
        return get("pine_on_snow");
    }

    @Override
    public @Nullable DecorationBase pointedDripstone() {
        return get("pointed_dripstone");
    }

    @Override
    public @Nullable DecorationBase redMushroomNether() {
        return get("red_mushroom_nether");
    }

    @Override
    public @Nullable DecorationBase redMushroomNormal() {
        return get("red_mushroom_normal");
    }

    @Override
    public @Nullable DecorationBase redMushroomOldGrowth() {
        return get("red_mushroom_old_growth");
    }

    @Override
    public @Nullable DecorationBase redMushroomSwamp() {
        return get("red_mushroom_swamp");
    }

    @Override
    public @Nullable DecorationBase redMushroomTaiga() {
        return get("red_mushroom_taiga");
    }

    @Override
    public @Nullable DecorationBase rootedAzaleaTree() {
        return get("rooted_azalea_tree");
    }

    @Override
    public @Nullable DecorationBase sculkPatchAncientCity() {
        return get("sculk_patch_ancient_city");
    }

    @Override
    public @Nullable DecorationBase sculkPatchDeepDark() {
        return get("sculk_patch_deep_dark");
    }

    @Override
    public @Nullable DecorationBase sculkVein() {
        return get("sculk_vein");
    }

    @Override
    public @Nullable DecorationBase seaPickle() {
        return get("sea_pickle");
    }

    @Override
    public @Nullable DecorationBase seagrassCold() {
        return get("seagrass_cold");
    }

    @Override
    public @Nullable DecorationBase seagrassDeep() {
        return get("seagrass_deep");
    }

    @Override
    public @Nullable DecorationBase seagrassDeepCold() {
        return get("seagrass_deep_cold");
    }

    @Override
    public @Nullable DecorationBase seagrassDeepWarm() {
        return get("seagrass_deep_warm");
    }

    @Override
    public @Nullable DecorationBase seagrassNormal() {
        return get("seagrass_normal");
    }

    @Override
    public @Nullable DecorationBase seagrassRiver() {
        return get("seagrass_river");
    }

    @Override
    public @Nullable DecorationBase seagrassSimple() {
        return get("seagrass_simple");
    }

    @Override
    public @Nullable DecorationBase seagrassSwamp() {
        return get("seagrass_swamp");
    }

    @Override
    public @Nullable DecorationBase seagrassWarm() {
        return get("seagrass_warm");
    }

    @Override
    public @Nullable DecorationBase smallBasaltColumns() {
        return get("small_basalt_columns");
    }

    @Override
    public @Nullable DecorationBase sporeBlossom() {
        return get("spore_blossom");
    }

    @Override
    public @Nullable DecorationBase springClosed() {
        return get("spring_closed");
    }

    @Override
    public @Nullable DecorationBase springClosedDouble() {
        return get("spring_closed_double");
    }

    @Override
    public @Nullable DecorationBase springDelta() {
        return get("spring_delta");
    }

    @Override
    public @Nullable DecorationBase springLava() {
        return get("spring_lava");
    }

    @Override
    public @Nullable DecorationBase springLavaFrozen() {
        return get("spring_lava_frozen");
    }

    @Override
    public @Nullable DecorationBase springOpen() {
        return get("spring_open");
    }

    @Override
    public @Nullable DecorationBase springWater() {
        return get("spring_water");
    }

    @Override
    public @Nullable DecorationBase spruce() {
        return get("spruce");
    }

    @Override
    public @Nullable DecorationBase spruceChecked() {
        return get("spruce_checked");
    }

    @Override
    public @Nullable DecorationBase spruceOnSnow() {
        return get("spruce_on_snow");
    }

    @Override
    public @Nullable DecorationBase superBirchBees() {
        return get("super_birch_bees");
    }

    @Override
    public @Nullable DecorationBase superBirchBees0002() {
        return get("super_birch_bees_0002");
    }

    @Override
    public @Nullable DecorationBase tallMangroveChecked() {
        return get("tall_mangrove_checked");
    }

    @Override
    public @Nullable DecorationBase treesBadlands() {
        return get("trees_badlands");
    }

    @Override
    public @Nullable DecorationBase treesBirch() {
        return get("trees_birch");
    }

    @Override
    public @Nullable DecorationBase treesBirchAndOak() {
        return get("trees_birch_and_oak");
    }

    @Override
    public @Nullable DecorationBase treesCherry() {
        return get("trees_cherry");
    }

    @Override
    public @Nullable DecorationBase treesFlowerForest() {
        return get("trees_flower_forest");
    }

    @Override
    public @Nullable DecorationBase treesGrove() {
        return get("trees_grove");
    }

    @Override
    public @Nullable DecorationBase treesJungle() {
        return get("trees_jungle");
    }

    @Override
    public @Nullable DecorationBase treesMangrove() {
        return get("trees_mangrove");
    }

    @Override
    public @Nullable DecorationBase treesMeadow() {
        return get("trees_meadow");
    }

    @Override
    public @Nullable DecorationBase treesOldGrowthPineTaiga() {
        return get("trees_old_growth_pine_taiga");
    }

    @Override
    public @Nullable DecorationBase treesOldGrowthSpruceTaiga() {
        return get("trees_old_growth_spruce_taiga");
    }

    @Override
    public @Nullable DecorationBase treesPlains() {
        return get("trees_plains");
    }

    @Override
    public @Nullable DecorationBase treesSavanna() {
        return get("trees_savanna");
    }

    @Override
    public @Nullable DecorationBase treesSnowy() {
        return get("trees_snowy");
    }

    @Override
    public @Nullable DecorationBase treesSparseJungle() {
        return get("trees_sparse_jungle");
    }

    @Override
    public @Nullable DecorationBase treesSwamp() {
        return get("trees_swamp");
    }

    @Override
    public @Nullable DecorationBase treesTaiga() {
        return get("trees_taiga");
    }

    @Override
    public @Nullable DecorationBase treesWater() {
        return get("trees_water");
    }

    @Override
    public @Nullable DecorationBase treesWindsweptForest() {
        return get("trees_windswept_forest");
    }

    @Override
    public @Nullable DecorationBase treesWindsweptHills() {
        return get("trees_windswept_hills");
    }

    @Override
    public @Nullable DecorationBase treesWindsweptSavanna() {
        return get("trees_windswept_savanna");
    }

    @Override
    public @Nullable DecorationBase twistingVines() {
        return get("twisting_vines");
    }

    @Override
    public @Nullable DecorationBase underwaterMagma() {
        return get("underwater_magma");
    }

    @Override
    public @Nullable DecorationBase vines() {
        return get("vines");
    }

    @Override
    public @Nullable DecorationBase voidStartPlatform() {
        return get("void_start_platform");
    }

    @Override
    public @Nullable DecorationBase warmOceanVegetation() {
        return get("warm_ocean_vegetation");
    }

    @Override
    public @Nullable DecorationBase warpedForestVegetation() {
        return get("warped_forest_vegetation");
    }

    @Override
    public @Nullable DecorationBase warpedFungi() {
        return get("warped_fungi");
    }

    @Override
    public @Nullable DecorationBase weepingVines() {
        return get("weeping_vines");
    }

    private @Nullable DecorationBase get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.DECORATION, Location.of("minecraft", id));
    }

}
