package dev.lucaargolo.nexo.api.platform.minecraft.feature.world.decoration;

import dev.lucaargolo.nexo.api.feature.world.decoration.DecorationBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftDecorations {

    default @NotNull Feature.Identity<DecorationBase> acacia() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "acacia"));
    }

    default @NotNull Feature.Identity<DecorationBase> acaciaChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "acacia_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> amethystGeode() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "amethyst_geode"));
    }

    default @NotNull Feature.Identity<DecorationBase> bamboo() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "bamboo"));
    }

    default @NotNull Feature.Identity<DecorationBase> bambooInStructure() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "bamboo_in_structure"));
    }

    default @NotNull Feature.Identity<DecorationBase> bambooLight() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "bamboo_light"));
    }

    default @NotNull Feature.Identity<DecorationBase> bambooVegetation() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "bamboo_vegetation"));
    }

    default @NotNull Feature.Identity<DecorationBase> basaltBlobs() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "basalt_blobs"));
    }

    default @NotNull Feature.Identity<DecorationBase> basaltPillar() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "basalt_pillar"));
    }

    default @NotNull Feature.Identity<DecorationBase> birchBees0002() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "birch_bees0002"));
    }

    default @NotNull Feature.Identity<DecorationBase> birchBees0002LeafLitter() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "birch_bees0002_leaf_litter"));
    }

    default @NotNull Feature.Identity<DecorationBase> birchBees002() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "birch_bees002"));
    }

    default @NotNull Feature.Identity<DecorationBase> birchChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "birch_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> birchLeafLitter() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "birch_leaf_litter"));
    }

    default @NotNull Feature.Identity<DecorationBase> birchTall() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "birch_tall"));
    }

    default @NotNull Feature.Identity<DecorationBase> blackstoneBlobs() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "blackstone_blobs"));
    }

    default @NotNull Feature.Identity<DecorationBase> blueIce() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "blue_ice"));
    }

    default @NotNull Feature.Identity<DecorationBase> brownMushroomDappledForest() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "brown_mushroom_dappled_forest"));
    }

    default @NotNull Feature.Identity<DecorationBase> brownMushroomNether() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "brown_mushroom_nether"));
    }

    default @NotNull Feature.Identity<DecorationBase> brownMushroomNormal() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "brown_mushroom_normal"));
    }

    default @NotNull Feature.Identity<DecorationBase> brownMushroomOldGrowth() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "brown_mushroom_old_growth"));
    }

    default @NotNull Feature.Identity<DecorationBase> brownMushroomSwamp() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "brown_mushroom_swamp"));
    }

    default @NotNull Feature.Identity<DecorationBase> brownMushroomTaiga() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "brown_mushroom_taiga"));
    }

    default @NotNull Feature.Identity<DecorationBase> caveVines() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "cave_vines"));
    }

    default @NotNull Feature.Identity<DecorationBase> cherryBees005() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "cherry_bees005"));
    }

    default @NotNull Feature.Identity<DecorationBase> cherryChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "cherry_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> chorusPlant() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "chorus_plant"));
    }

    default @NotNull Feature.Identity<DecorationBase> classicVinesCaveFeature() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "classic_vines_cave_feature"));
    }

    default @NotNull Feature.Identity<DecorationBase> crimsonForestVegetation() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "crimson_forest_vegetation"));
    }

    default @NotNull Feature.Identity<DecorationBase> crimsonFungi() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "crimson_fungi"));
    }

    default @NotNull Feature.Identity<DecorationBase> darkForestVegetation() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "dark_forest_vegetation"));
    }

    default @NotNull Feature.Identity<DecorationBase> darkOakChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "dark_oak_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> darkOakLeafLitter() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "dark_oak_leaf_litter"));
    }

    default @NotNull Feature.Identity<DecorationBase> delta() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "delta"));
    }

    default @NotNull Feature.Identity<DecorationBase> desertWell() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "desert_well"));
    }

    default @NotNull Feature.Identity<DecorationBase> diskClay() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "disk_clay"));
    }

    default @NotNull Feature.Identity<DecorationBase> diskGrass() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "disk_grass"));
    }

    default @NotNull Feature.Identity<DecorationBase> diskGravel() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "disk_gravel"));
    }

    default @NotNull Feature.Identity<DecorationBase> diskSand() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "disk_sand"));
    }

    default @NotNull Feature.Identity<DecorationBase> dripstoneCluster() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "dripstone_cluster"));
    }

    default @NotNull Feature.Identity<DecorationBase> endGatewayReturn() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "end_gateway_return"));
    }

    default @NotNull Feature.Identity<DecorationBase> endIslandDecorated() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "end_island_decorated"));
    }

    default @NotNull Feature.Identity<DecorationBase> endPlatform() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "end_platform"));
    }

    default @NotNull Feature.Identity<DecorationBase> endSpike() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "end_spike"));
    }

    default @NotNull Feature.Identity<DecorationBase> fallenBirchTree() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_birch_tree"));
    }

    default @NotNull Feature.Identity<DecorationBase> fallenJungleTree() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_jungle_tree"));
    }

    default @NotNull Feature.Identity<DecorationBase> fallenOakTree() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_oak_tree"));
    }

    default @NotNull Feature.Identity<DecorationBase> fallenPoplarTree() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_poplar_tree"));
    }

    default @NotNull Feature.Identity<DecorationBase> fallenSpruceTree() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_spruce_tree"));
    }

    default @NotNull Feature.Identity<DecorationBase> fallenSuperBirchTree() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fallen_super_birch_tree"));
    }

    default @NotNull Feature.Identity<DecorationBase> fancyOakBees() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fancy_oak_bees"));
    }

    default @NotNull Feature.Identity<DecorationBase> fancyOakBees0002() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fancy_oak_bees0002"));
    }

    default @NotNull Feature.Identity<DecorationBase> fancyOakBees0002LeafLitter() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fancy_oak_bees0002_leaf_litter"));
    }

    default @NotNull Feature.Identity<DecorationBase> fancyOakBees002() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fancy_oak_bees002"));
    }

    default @NotNull Feature.Identity<DecorationBase> fancyOakChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fancy_oak_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> fancyOakLeafLitter() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fancy_oak_leaf_litter"));
    }

    default @NotNull Feature.Identity<DecorationBase> flowerCherry() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "flower_cherry"));
    }

    default @NotNull Feature.Identity<DecorationBase> flowerDefault() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "flower_default"));
    }

    default @NotNull Feature.Identity<DecorationBase> flowerFlowerForest() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "flower_flower_forest"));
    }

    default @NotNull Feature.Identity<DecorationBase> flowerForestFlowers() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "flower_forest_flowers"));
    }

    default @NotNull Feature.Identity<DecorationBase> flowerMeadow() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "flower_meadow"));
    }

    default @NotNull Feature.Identity<DecorationBase> flowerPaleGarden() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "flower_pale_garden"));
    }

    default @NotNull Feature.Identity<DecorationBase> flowerPlain() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "flower_plain"));
    }

    default @NotNull Feature.Identity<DecorationBase> flowerPlains() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "flower_plains"));
    }

    default @NotNull Feature.Identity<DecorationBase> flowerSwamp() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "flower_swamp"));
    }

    default @NotNull Feature.Identity<DecorationBase> flowerWarm() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "flower_warm"));
    }

    default @NotNull Feature.Identity<DecorationBase> forestFlowers() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "forest_flowers"));
    }

    default @NotNull Feature.Identity<DecorationBase> forestRock() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "forest_rock"));
    }

    default @NotNull Feature.Identity<DecorationBase> fossilLower() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fossil_lower"));
    }

    default @NotNull Feature.Identity<DecorationBase> fossilUpper() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "fossil_upper"));
    }

    default @NotNull Feature.Identity<DecorationBase> freezeTopLayer() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "freeze_top_layer"));
    }

    default @NotNull Feature.Identity<DecorationBase> glowLichen() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "glow_lichen"));
    }

    default @NotNull Feature.Identity<DecorationBase> glowstone() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "glowstone"));
    }

    default @NotNull Feature.Identity<DecorationBase> glowstoneExtra() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "glowstone_extra"));
    }

    default @NotNull Feature.Identity<DecorationBase> grassBonemeal() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "grass_bonemeal"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreAndesiteLower() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_andesite_lower"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreAndesiteUpper() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_andesite_upper"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreCoalLower() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_coal_lower"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreCoalUpper() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_coal_upper"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreCopper() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_copper"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamond() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diamond"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondBuried() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diamond_buried"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondLarge() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diamond_large"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreDiamondMedium() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diamond_medium"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreDioriteLower() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diorite_lower"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreDioriteUpper() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_diorite_upper"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreGold() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_gold"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreGoldLower() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_gold_lower"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreGravel() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_gravel"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreIronMiddle() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_iron_middle"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreIronSmall() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_iron_small"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreIronUpper() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_iron_upper"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreLapis() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_lapis"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreLapisBuried() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_lapis_buried"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreRedstone() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_redstone"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCaveOreRedstoneLower() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_cave_ore_redstone_lower"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCrevasse() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_crevasse"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceCrystals() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_crystals"));
    }

    default @NotNull Feature.Identity<DecorationBase> icePatch() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_patch"));
    }

    default @NotNull Feature.Identity<DecorationBase> iceSpike() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ice_spike"));
    }

    default @NotNull Feature.Identity<DecorationBase> icebergBlue() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "iceberg_blue"));
    }

    default @NotNull Feature.Identity<DecorationBase> icebergPacked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "iceberg_packed"));
    }

    default @NotNull Feature.Identity<DecorationBase> icicleCluster() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "icicle_cluster"));
    }

    default @NotNull Feature.Identity<DecorationBase> jungleBush() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "jungle_bush"));
    }

    default @NotNull Feature.Identity<DecorationBase> jungleTree() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "jungle_tree"));
    }

    default @NotNull Feature.Identity<DecorationBase> kelpCold() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "kelp_cold"));
    }

    default @NotNull Feature.Identity<DecorationBase> kelpWarm() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "kelp_warm"));
    }

    default @NotNull Feature.Identity<DecorationBase> lakeLavaSurface() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "lake_lava_surface"));
    }

    default @NotNull Feature.Identity<DecorationBase> lakeLavaUnderground() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "lake_lava_underground"));
    }

    default @NotNull Feature.Identity<DecorationBase> largeBasaltColumns() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "large_basalt_columns"));
    }

    default @NotNull Feature.Identity<DecorationBase> largeDripstone() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "large_dripstone"));
    }

    default @NotNull Feature.Identity<DecorationBase> largeIcicle() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "large_icicle"));
    }

    default @NotNull Feature.Identity<DecorationBase> lushCavesCeilingVegetation() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "lush_caves_ceiling_vegetation"));
    }

    default @NotNull Feature.Identity<DecorationBase> lushCavesClay() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "lush_caves_clay"));
    }

    default @NotNull Feature.Identity<DecorationBase> lushCavesVegetation() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "lush_caves_vegetation"));
    }

    default @NotNull Feature.Identity<DecorationBase> mangroveChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "mangrove_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> megaJungleTreeChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "mega_jungle_tree_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> megaPineChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "mega_pine_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> megaSpruceChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "mega_spruce_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> monsterRoom() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "monster_room"));
    }

    default @NotNull Feature.Identity<DecorationBase> monsterRoomDeep() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "monster_room_deep"));
    }

    default @NotNull Feature.Identity<DecorationBase> mushroomIslandVegetation() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "mushroom_island_vegetation"));
    }

    default @NotNull Feature.Identity<DecorationBase> netherSprouts() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "nether_sprouts"));
    }

    default @NotNull Feature.Identity<DecorationBase> oak() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "oak"));
    }

    default @NotNull Feature.Identity<DecorationBase> oakBees0002() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "oak_bees0002"));
    }

    default @NotNull Feature.Identity<DecorationBase> oakBees0002LeafLitter() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "oak_bees0002_leaf_litter"));
    }

    default @NotNull Feature.Identity<DecorationBase> oakBees002() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "oak_bees002"));
    }

    default @NotNull Feature.Identity<DecorationBase> oakChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "oak_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> oakLeafLitter() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "oak_leaf_litter"));
    }

    default @NotNull Feature.Identity<DecorationBase> orangePoplar() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "orange_poplar"));
    }

    default @NotNull Feature.Identity<DecorationBase> orangePoplarLeafLitter() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "orange_poplar_leaf_litter"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreAncientDebrisLarge() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_ancient_debris_large"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreAndesiteLower() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_andesite_lower"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreAndesiteUpper() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_andesite_upper"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreBlackstone() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_blackstone"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreClay() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_clay"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreCoalLower() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_coal_lower"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreCoalUpper() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_coal_upper"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreCopper() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_copper"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreCopperLarge() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_copper_large"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreDebrisSmall() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_debris_small"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreDiamond() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_diamond"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreDiamondBuried() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_diamond_buried"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreDiamondLarge() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_diamond_large"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreDiamondMedium() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_diamond_medium"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreDioriteLower() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_diorite_lower"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreDioriteUpper() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_diorite_upper"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreDirt() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_dirt"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreEmerald() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_emerald"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreGold() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_gold"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreGoldDeltas() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_gold_deltas"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreGoldExtra() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_gold_extra"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreGoldLower() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_gold_lower"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreGoldNether() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_gold_nether"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreGraniteLower() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_granite_lower"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreGraniteUpper() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_granite_upper"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreGravel() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_gravel"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreGravelNether() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_gravel_nether"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreInfested() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_infested"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreIronMiddle() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_iron_middle"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreIronSmall() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_iron_small"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreIronUpper() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_iron_upper"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreLapis() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_lapis"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreLapisBuried() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_lapis_buried"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreMagma() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_magma"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreQuartzDeltas() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_quartz_deltas"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreQuartzNether() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_quartz_nether"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreRedstone() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_redstone"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreRedstoneLower() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_redstone_lower"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreSoulSand() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_soul_sand"));
    }

    default @NotNull Feature.Identity<DecorationBase> oreTuff() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "ore_tuff"));
    }

    default @NotNull Feature.Identity<DecorationBase> paleGardenFlowers() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_garden_flowers"));
    }

    default @NotNull Feature.Identity<DecorationBase> paleGardenVegetation() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_garden_vegetation"));
    }

    default @NotNull Feature.Identity<DecorationBase> paleMossPatch() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_moss_patch"));
    }

    default @NotNull Feature.Identity<DecorationBase> paleOakChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_oak_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> paleOakCreakingChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pale_oak_creaking_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchBerryBush() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_berry_bush"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchBerryCommon() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_berry_common"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchBerryRare() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_berry_rare"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchBush() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_bush"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchCactus() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_cactus"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchCactusDecorated() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_cactus_decorated"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchCactusDesert() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_cactus_desert"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchCrimsonRoots() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_crimson_roots"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchDeadBush() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_dead_bush"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchDeadBush2() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_dead_bush2"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchDeadBushBadlands() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_dead_bush_badlands"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchDryGrassBadlands() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_dry_grass_badlands"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchDryGrassDesert() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_dry_grass_desert"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchFire() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_fire"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchFireflyBushNearWater() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_firefly_bush_near_water"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchFireflyBushNearWaterSwamp() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_firefly_bush_near_water_swamp"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchFireflyBushSwamp() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_firefly_bush_swamp"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchGrassBadlands() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_grass_badlands"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchGrassForest() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_grass_forest"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchGrassJungle() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_grass_jungle"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchGrassMeadow() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_grass_meadow"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchGrassNormal() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_grass_normal"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchGrassPlain() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_grass_plain"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchGrassSavanna() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_grass_savanna"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchGrassTaiga() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_grass_taiga"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchGrassTaiga2() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_grass_taiga2"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchLargeFern() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_large_fern"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchLeafLitter() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_leaf_litter"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchMelon() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_melon"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchMelonSparse() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_melon_sparse"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchPumpkin() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_pumpkin"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchRedShrub() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_red_shrub"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchSoulFire() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_soul_fire"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchSugarCane() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_sugar_cane"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchSugarCaneBadlands() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_sugar_cane_badlands"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchSugarCaneDesert() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_sugar_cane_desert"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchSugarCaneSwamp() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_sugar_cane_swamp"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchSunflower() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_sunflower"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchTaigaGrass() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_taiga_grass"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchTallGrass() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_tall_grass"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchTallGrass2() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_tall_grass2"));
    }

    default @NotNull Feature.Identity<DecorationBase> patchWaterlily() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "patch_waterlily"));
    }

    default @NotNull Feature.Identity<DecorationBase> pileHay() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pile_hay"));
    }

    default @NotNull Feature.Identity<DecorationBase> pileIce() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pile_ice"));
    }

    default @NotNull Feature.Identity<DecorationBase> pileMelon() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pile_melon"));
    }

    default @NotNull Feature.Identity<DecorationBase> pilePumpkin() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pile_pumpkin"));
    }

    default @NotNull Feature.Identity<DecorationBase> pileSnow() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pile_snow"));
    }

    default @NotNull Feature.Identity<DecorationBase> pine() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pine"));
    }

    default @NotNull Feature.Identity<DecorationBase> pineChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pine_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> pineOnSnow() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pine_on_snow"));
    }

    default @NotNull Feature.Identity<DecorationBase> pointedDripstone() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "pointed_dripstone"));
    }

    default @NotNull Feature.Identity<DecorationBase> redMushroomNether() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "red_mushroom_nether"));
    }

    default @NotNull Feature.Identity<DecorationBase> redMushroomNormal() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "red_mushroom_normal"));
    }

    default @NotNull Feature.Identity<DecorationBase> redMushroomOldGrowth() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "red_mushroom_old_growth"));
    }

    default @NotNull Feature.Identity<DecorationBase> redMushroomSwamp() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "red_mushroom_swamp"));
    }

    default @NotNull Feature.Identity<DecorationBase> redMushroomTaiga() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "red_mushroom_taiga"));
    }

    default @NotNull Feature.Identity<DecorationBase> redPoplar() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "red_poplar"));
    }

    default @NotNull Feature.Identity<DecorationBase> redPoplarLeafLitter() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "red_poplar_leaf_litter"));
    }

    default @NotNull Feature.Identity<DecorationBase> rootedAzaleaTree() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "rooted_azalea_tree"));
    }

    default @NotNull Feature.Identity<DecorationBase> rootedSulfurSpring() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "rooted_sulfur_spring"));
    }

    default @NotNull Feature.Identity<DecorationBase> sculkPatchAncientCity() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "sculk_patch_ancient_city"));
    }

    default @NotNull Feature.Identity<DecorationBase> sculkPatchDeepDark() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "sculk_patch_deep_dark"));
    }

    default @NotNull Feature.Identity<DecorationBase> sculkVein() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "sculk_vein"));
    }

    default @NotNull Feature.Identity<DecorationBase> seaPickle() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "sea_pickle"));
    }

    default @NotNull Feature.Identity<DecorationBase> seagrassCold() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "seagrass_cold"));
    }

    default @NotNull Feature.Identity<DecorationBase> seagrassDeep() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "seagrass_deep"));
    }

    default @NotNull Feature.Identity<DecorationBase> seagrassDeepCold() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "seagrass_deep_cold"));
    }

    default @NotNull Feature.Identity<DecorationBase> seagrassDeepWarm() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "seagrass_deep_warm"));
    }

    default @NotNull Feature.Identity<DecorationBase> seagrassNormal() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "seagrass_normal"));
    }

    default @NotNull Feature.Identity<DecorationBase> seagrassRiver() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "seagrass_river"));
    }

    default @NotNull Feature.Identity<DecorationBase> seagrassSimple() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "seagrass_simple"));
    }

    default @NotNull Feature.Identity<DecorationBase> seagrassSwamp() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "seagrass_swamp"));
    }

    default @NotNull Feature.Identity<DecorationBase> seagrassWarm() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "seagrass_warm"));
    }

    default @NotNull Feature.Identity<DecorationBase> smallBasaltColumns() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "small_basalt_columns"));
    }

    default @NotNull Feature.Identity<DecorationBase> snowLayers() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "snow_layers"));
    }

    default @NotNull Feature.Identity<DecorationBase> sporeBlossom() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "spore_blossom"));
    }

    default @NotNull Feature.Identity<DecorationBase> springClosed() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "spring_closed"));
    }

    default @NotNull Feature.Identity<DecorationBase> springClosedDouble() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "spring_closed_double"));
    }

    default @NotNull Feature.Identity<DecorationBase> springDelta() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "spring_delta"));
    }

    default @NotNull Feature.Identity<DecorationBase> springLava() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "spring_lava"));
    }

    default @NotNull Feature.Identity<DecorationBase> springLavaFrozen() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "spring_lava_frozen"));
    }

    default @NotNull Feature.Identity<DecorationBase> springOpen() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "spring_open"));
    }

    default @NotNull Feature.Identity<DecorationBase> springWater() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "spring_water"));
    }

    default @NotNull Feature.Identity<DecorationBase> spruce() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "spruce"));
    }

    default @NotNull Feature.Identity<DecorationBase> spruceChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "spruce_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> spruceOnSnow() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "spruce_on_snow"));
    }

    default @NotNull Feature.Identity<DecorationBase> sulfurPool() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "sulfur_pool"));
    }

    default @NotNull Feature.Identity<DecorationBase> sulfurSpike() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "sulfur_spike"));
    }

    default @NotNull Feature.Identity<DecorationBase> sulfurSpikeCluster() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "sulfur_spike_cluster"));
    }

    default @NotNull Feature.Identity<DecorationBase> superBirchBees() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "super_birch_bees"));
    }

    default @NotNull Feature.Identity<DecorationBase> superBirchBees0002() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "super_birch_bees0002"));
    }

    default @NotNull Feature.Identity<DecorationBase> tallMangroveChecked() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "tall_mangrove_checked"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesBadlands() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_badlands"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesBirch() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_birch"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesBirchAndOak() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_birch_and_oak"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesBirchAndOakLeafLitter() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_birch_and_oak_leaf_litter"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesCherry() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_cherry"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesDappledForest() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_dappled_forest"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesFlowerForest() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_flower_forest"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesGrove() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_grove"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesJungle() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_jungle"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesMangrove() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_mangrove"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesMeadow() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_meadow"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesOldGrowthPineTaiga() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_old_growth_pine_taiga"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesOldGrowthSpruceTaiga() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_old_growth_spruce_taiga"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesPlains() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_plains"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesSavanna() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_savanna"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesSnowy() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_snowy"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesSparseJungle() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_sparse_jungle"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesSwamp() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_swamp"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesTaiga() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_taiga"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesWater() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_water"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesWindsweptForest() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_windswept_forest"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesWindsweptHills() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_windswept_hills"));
    }

    default @NotNull Feature.Identity<DecorationBase> treesWindsweptSavanna() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "trees_windswept_savanna"));
    }

    default @NotNull Feature.Identity<DecorationBase> twistingVines() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "twisting_vines"));
    }

    default @NotNull Feature.Identity<DecorationBase> underwaterMagma() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "underwater_magma"));
    }

    default @NotNull Feature.Identity<DecorationBase> vines() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "vines"));
    }

    default @NotNull Feature.Identity<DecorationBase> voidStartPlatform() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "void_start_platform"));
    }

    default @NotNull Feature.Identity<DecorationBase> warmOceanVegetation() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "warm_ocean_vegetation"));
    }

    default @NotNull Feature.Identity<DecorationBase> warpedForestVegetation() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "warped_forest_vegetation"));
    }

    default @NotNull Feature.Identity<DecorationBase> warpedFungi() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "warped_fungi"));
    }

    default @NotNull Feature.Identity<DecorationBase> weepingVines() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "weeping_vines"));
    }

    default @NotNull Feature.Identity<DecorationBase> wildflowersBirchForest() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "wildflowers_birch_forest"));
    }

    default @NotNull Feature.Identity<DecorationBase> wildflowersMeadow() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "wildflowers_meadow"));
    }

    default @NotNull Feature.Identity<DecorationBase> yellowPoplar() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "yellow_poplar"));
    }

    default @NotNull Feature.Identity<DecorationBase> yellowPoplarLeafLitter() {
        return Feature.Identity.unbound(Feature.Type.DECORATION, Location.of("minecraft", "yellow_poplar_leaf_litter"));
    }

}
