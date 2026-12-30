package dev.lucaargolo.nexo.platform.minecraft.feature.world.decoration;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.world.decoration.MinecraftDecorations;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public final class MinecraftDecorationsImpl implements MinecraftDecorations {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftDecorationsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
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
    public @NotNull Feature.Identity<DecorationBase> amethystGeode() {
        return get("amethyst_geode");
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
    public @NotNull Feature.Identity<DecorationBase> basaltBlobs() {
        return get("basalt_blobs");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> basaltPillar() {
        return get("basalt_pillar");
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
    public @NotNull Feature.Identity<DecorationBase> birchTall() {
        return get("birch_tall");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> blackstoneBlobs() {
        return get("blackstone_blobs");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> blueIce() {
        return get("blue_ice");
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
    public @NotNull Feature.Identity<DecorationBase> caveVines() {
        return get("cave_vines");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> cherryBees005() {
        return get("cherry_bees_005");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> cherryChecked() {
        return get("cherry_checked");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> chorusPlant() {
        return get("chorus_plant");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> classicVinesCaveFeature() {
        return get("classic_vines_cave_feature");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> crimsonForestVegetation() {
        return get("crimson_forest_vegetation");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> crimsonFungi() {
        return get("crimson_fungi");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> darkForestVegetation() {
        return get("dark_forest_vegetation");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> darkOakChecked() {
        return get("dark_oak_checked");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> delta() {
        return get("delta");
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
    public @NotNull Feature.Identity<DecorationBase> diskGrass() {
        return get("disk_grass");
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
    public @NotNull Feature.Identity<DecorationBase> dripstoneCluster() {
        return get("dripstone_cluster");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> endGatewayReturn() {
        return get("end_gateway_return");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> endIslandDecorated() {
        return get("end_island_decorated");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> endPlatform() {
        return get("end_platform");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> endSpike() {
        return get("end_spike");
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
    public @NotNull Feature.Identity<DecorationBase> flowerCherry() {
        return get("flower_cherry");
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
    public @NotNull Feature.Identity<DecorationBase> flowerMeadow() {
        return get("flower_meadow");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> flowerPlain() {
        return get("flower_plain");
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
    public @NotNull Feature.Identity<DecorationBase> fossilLower() {
        return get("fossil_lower");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> fossilUpper() {
        return get("fossil_upper");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> freezeTopLayer() {
        return get("freeze_top_layer");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> glowLichen() {
        return get("glow_lichen");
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
    public @NotNull Feature.Identity<DecorationBase> grassBonemeal() {
        return get("grass_bonemeal");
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
    public @NotNull Feature.Identity<DecorationBase> icebergBlue() {
        return get("iceberg_blue");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> icebergPacked() {
        return get("iceberg_packed");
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
    public @NotNull Feature.Identity<DecorationBase> kelpCold() {
        return get("kelp_cold");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> kelpWarm() {
        return get("kelp_warm");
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
    public @NotNull Feature.Identity<DecorationBase> largeBasaltColumns() {
        return get("large_basalt_columns");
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
    public @NotNull Feature.Identity<DecorationBase> mangroveChecked() {
        return get("mangrove_checked");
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
    public @NotNull Feature.Identity<DecorationBase> monsterRoom() {
        return get("monster_room");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> monsterRoomDeep() {
        return get("monster_room_deep");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> mushroomIslandVegetation() {
        return get("mushroom_island_vegetation");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> netherSprouts() {
        return get("nether_sprouts");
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
    public @NotNull Feature.Identity<DecorationBase> oreAncientDebrisLarge() {
        return get("ore_ancient_debris_large");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreAndesiteLower() {
        return get("ore_andesite_lower");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreAndesiteUpper() {
        return get("ore_andesite_upper");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreBlackstone() {
        return get("ore_blackstone");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreClay() {
        return get("ore_clay");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreCoalLower() {
        return get("ore_coal_lower");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreCoalUpper() {
        return get("ore_coal_upper");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreCopper() {
        return get("ore_copper");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreCopperLarge() {
        return get("ore_copper_large");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreDebrisSmall() {
        return get("ore_debris_small");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreDiamond() {
        return get("ore_diamond");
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
    public @NotNull Feature.Identity<DecorationBase> oreDiamondMedium() {
        return get("ore_diamond_medium");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreDioriteLower() {
        return get("ore_diorite_lower");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreDioriteUpper() {
        return get("ore_diorite_upper");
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
    public @NotNull Feature.Identity<DecorationBase> oreGold() {
        return get("ore_gold");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreGoldDeltas() {
        return get("ore_gold_deltas");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreGoldExtra() {
        return get("ore_gold_extra");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreGoldLower() {
        return get("ore_gold_lower");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreGoldNether() {
        return get("ore_gold_nether");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreGraniteLower() {
        return get("ore_granite_lower");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreGraniteUpper() {
        return get("ore_granite_upper");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreGravel() {
        return get("ore_gravel");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreGravelNether() {
        return get("ore_gravel_nether");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreInfested() {
        return get("ore_infested");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreIronMiddle() {
        return get("ore_iron_middle");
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
    public @NotNull Feature.Identity<DecorationBase> oreLapis() {
        return get("ore_lapis");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreLapisBuried() {
        return get("ore_lapis_buried");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreMagma() {
        return get("ore_magma");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreQuartzDeltas() {
        return get("ore_quartz_deltas");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreQuartzNether() {
        return get("ore_quartz_nether");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreRedstone() {
        return get("ore_redstone");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreRedstoneLower() {
        return get("ore_redstone_lower");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreSoulSand() {
        return get("ore_soul_sand");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> oreTuff() {
        return get("ore_tuff");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> patchBerryBush() {
        return get("patch_berry_bush");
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
    public @NotNull Feature.Identity<DecorationBase> patchCactus() {
        return get("patch_cactus");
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
    public @NotNull Feature.Identity<DecorationBase> patchCrimsonRoots() {
        return get("patch_crimson_roots");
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
    public @NotNull Feature.Identity<DecorationBase> patchMelonSparse() {
        return get("patch_melon_sparse");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> patchPumpkin() {
        return get("patch_pumpkin");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> patchSoulFire() {
        return get("patch_soul_fire");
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
    public @NotNull Feature.Identity<DecorationBase> patchTaigaGrass() {
        return get("patch_taiga_grass");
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
    public @NotNull Feature.Identity<DecorationBase> pointedDripstone() {
        return get("pointed_dripstone");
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
    public @NotNull Feature.Identity<DecorationBase> rootedAzaleaTree() {
        return get("rooted_azalea_tree");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> sculkPatchAncientCity() {
        return get("sculk_patch_ancient_city");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> sculkPatchDeepDark() {
        return get("sculk_patch_deep_dark");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> sculkVein() {
        return get("sculk_vein");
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
    public @NotNull Feature.Identity<DecorationBase> smallBasaltColumns() {
        return get("small_basalt_columns");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> sporeBlossom() {
        return get("spore_blossom");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> springClosed() {
        return get("spring_closed");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> springClosedDouble() {
        return get("spring_closed_double");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> springDelta() {
        return get("spring_delta");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> springLava() {
        return get("spring_lava");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> springLavaFrozen() {
        return get("spring_lava_frozen");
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
    public @NotNull Feature.Identity<DecorationBase> tallMangroveChecked() {
        return get("tall_mangrove_checked");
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
    public @NotNull Feature.Identity<DecorationBase> treesBirchAndOak() {
        return get("trees_birch_and_oak");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> treesCherry() {
        return get("trees_cherry");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> treesFlowerForest() {
        return get("trees_flower_forest");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> treesGrove() {
        return get("trees_grove");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> treesJungle() {
        return get("trees_jungle");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> treesMangrove() {
        return get("trees_mangrove");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> treesMeadow() {
        return get("trees_meadow");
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
    public @NotNull Feature.Identity<DecorationBase> twistingVines() {
        return get("twisting_vines");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> underwaterMagma() {
        return get("underwater_magma");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> vines() {
        return get("vines");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> voidStartPlatform() {
        return get("void_start_platform");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> warmOceanVegetation() {
        return get("warm_ocean_vegetation");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> warpedForestVegetation() {
        return get("warped_forest_vegetation");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> warpedFungi() {
        return get("warped_fungi");
    }

    @Override
    public @NotNull Feature.Identity<DecorationBase> weepingVines() {
        return get("weeping_vines");
    }

    private @NotNull Feature.Identity<DecorationBase> get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.DECORATION, Location.of("minecraft", id));
    }

}
