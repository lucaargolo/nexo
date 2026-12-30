package dev.lucaargolo.nexo.api.platform.minecraft.feature.loot;

import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftLoots {

    default @NotNull Feature.Identity<LootBase> archaeologyDesertPyramid() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "archaeology_desert_pyramid"));
    }

    default @NotNull Feature.Identity<LootBase> archaeologyDesertWell() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "archaeology_desert_well"));
    }

    default @NotNull Feature.Identity<LootBase> archaeologyOceanRuinCold() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "archaeology_ocean_ruin_cold"));
    }

    default @NotNull Feature.Identity<LootBase> archaeologyOceanRuinWarm() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "archaeology_ocean_ruin_warm"));
    }

    default @NotNull Feature.Identity<LootBase> archaeologyTrailRuinsCommon() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "archaeology_trail_ruins_common"));
    }

    default @NotNull Feature.Identity<LootBase> archaeologyTrailRuinsRare() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "archaeology_trail_ruins_rare"));
    }

    default @NotNull Feature.Identity<LootBase> barrelsAbandonedCampBarrel() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "barrels_abandoned_camp_barrel"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaFenceGate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_fence_gate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaHangingSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_hanging_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaPlanks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_planks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaShelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_shelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAcaciaWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_acacia_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksActivatorRail() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_activator_rail"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAllium() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_allium"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAmethystBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_amethyst_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAmethystCluster() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_amethyst_cluster"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAncientDebris() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_ancient_debris"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAndesite() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_andesite"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAndesiteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_andesite_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAndesiteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_andesite_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAndesiteWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_andesite_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAnvil() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_anvil"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAttachedMelonStem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_attached_melon_stem"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAttachedPumpkinStem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_attached_pumpkin_stem"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAzalea() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_azalea"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAzaleaLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_azalea_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksAzureBluet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_azure_bluet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBamboo() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooFenceGate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_fence_gate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooHangingSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_hanging_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooMosaic() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_mosaic"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooMosaicSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_mosaic_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooMosaicStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_mosaic_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooPlanks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_planks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooShelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_shelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBambooTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bamboo_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBarrel() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_barrel"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBasalt() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_basalt"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBeacon() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_beacon"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBeeNest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bee_nest"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBeehive() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_beehive"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBeetroots() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_beetroots"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBell() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bell"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBigDripleaf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_big_dripleaf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBigDripleafStem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_big_dripleaf_stem"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchFenceGate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_fence_gate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchHangingSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_hanging_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchPlanks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_planks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchShelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_shelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBirchWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_birch_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_black_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blackstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blackstone_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blackstone_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlackstoneWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blackstone_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlastFurnace() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blast_furnace"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueIce() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_ice"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueOrchid() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_orchid"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBlueWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_blue_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBoneBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bone_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBookshelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bookshelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrainCoral() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brain_coral"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrainCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brain_coral_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrainCoralFan() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brain_coral_fan"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrewingStand() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brewing_stand"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrittleIce() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brittle_ice"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownMushroom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_mushroom"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownMushroomBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_mushroom_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBrownWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_brown_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBubbleCoral() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bubble_coral"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBubbleCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bubble_coral_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBubbleCoralFan() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bubble_coral_fan"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBuddingAmethyst() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_budding_amethyst"));
    }

    default @NotNull Feature.Identity<LootBase> blocksBush() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_bush"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCactus() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cactus"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCactusFlower() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cactus_flower"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCalcite() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_calcite"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCalcitePillar() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_calcite_pillar"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCalciteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_calcite_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCalciteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_calcite_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCalciteWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_calcite_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCalibratedSculkSensor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_calibrated_sculk_sensor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCampfire() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_campfire"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCarrots() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_carrots"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCartographyTable() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cartography_table"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCarvedPumpkin() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_carved_pumpkin"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCauldron() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cauldron"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCaveVines() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cave_vines"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCaveVinesPlant() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cave_vines_plant"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChain() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chain"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherryButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherryDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherryFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherryFenceGate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_fence_gate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherryHangingSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_hanging_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherryLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherryLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherryPlanks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_planks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherryPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherrySapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherryShelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_shelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherrySign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherrySlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherryStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherryTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCherryWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cherry_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chest"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChippedAnvil() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chipped_anvil"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledBookshelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_bookshelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledCinnabar() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_cinnabar"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledDeepslate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_deepslate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledNetherBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_nether_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledPackedIce() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_packed_ice"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledPolishedBlackstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_polished_blackstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledQuartzBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_quartz_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledRedSandstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_red_sandstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledResinBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_resin_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledSandstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_sandstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledSoulshale() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_soulshale"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_stone_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledSulfur() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_sulfur"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledTuff() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_tuff"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChiseledTuffBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chiseled_tuff_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChorusFlower() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chorus_flower"));
    }

    default @NotNull Feature.Identity<LootBase> blocksChorusPlant() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_chorus_plant"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCinnabar() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cinnabar"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCinnabarBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cinnabar_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCinnabarBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cinnabar_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCinnabarBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cinnabar_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCinnabarBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cinnabar_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCinnabarSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cinnabar_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCinnabarStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cinnabar_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCinnabarWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cinnabar_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksClay() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_clay"));
    }

    default @NotNull Feature.Identity<LootBase> blocksClosedEyeblossom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_closed_eyeblossom"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCoalBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_coal_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCoalOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_coal_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCoarseDirt() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_coarse_dirt"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCobbledDeepslate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cobbled_deepslate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCobbledDeepslateSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cobbled_deepslate_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCobbledDeepslateStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cobbled_deepslate_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCobbledDeepslateWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cobbled_deepslate_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCobblestone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cobblestone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCobblestoneSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cobblestone_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCobblestoneStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cobblestone_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCobblestoneWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cobblestone_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCobweb() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cobweb"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCocoa() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cocoa"));
    }

    default @NotNull Feature.Identity<LootBase> blocksComparator() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_comparator"));
    }

    default @NotNull Feature.Identity<LootBase> blocksComposter() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_composter"));
    }

    default @NotNull Feature.Identity<LootBase> blocksConduit() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_conduit"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCopperBars() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_copper_bars"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCopperBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_copper_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_copper_bulb"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCopperChain() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_copper_chain"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCopperChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_copper_chest"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_copper_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_copper_grate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_copper_lantern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCopperOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_copper_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCopperTorch() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_copper_torch"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCornflower() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cornflower"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrackedDeepslateBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cracked_deepslate_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrackedDeepslateTiles() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cracked_deepslate_tiles"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrackedNetherBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cracked_nether_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrackedPolishedBlackstoneBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cracked_polished_blackstone_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrackedStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cracked_stone_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrafter() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crafter"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCraftingTable() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crafting_table"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCreakingHeart() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_creaking_heart"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCreeperHead() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_creeper_head"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonFenceGate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_fence_gate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonFungus() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_fungus"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonHangingSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_hanging_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonHyphae() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_hyphae"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonNylium() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_nylium"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonPlanks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_planks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonRoots() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_roots"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonShelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_shelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonStem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_stem"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCrimsonTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crimson_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCryingObsidian() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_crying_obsidian"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCutCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cut_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCutRedSandstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cut_red_sandstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCutRedSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cut_red_sandstone_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCutSandstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cut_sandstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCutSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cut_sandstone_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksCyanWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_cyan_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDamagedAnvil() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_damaged_anvil"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDandelion() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dandelion"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakFenceGate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_fence_gate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakHangingSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_hanging_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakPlanks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_planks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakShelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_shelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkOakWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_oak_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkPrismarine() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_prismarine"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkPrismarineSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_prismarine_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDarkPrismarineStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dark_prismarine_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDaylightDetector() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_daylight_detector"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadBrainCoral() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_brain_coral"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadBrainCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_brain_coral_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadBrainCoralFan() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_brain_coral_fan"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoral() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_bubble_coral"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_bubble_coral_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoralFan() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_bubble_coral_fan"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadBush() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_bush"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadFireCoral() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_fire_coral"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadFireCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_fire_coral_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadFireCoralFan() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_fire_coral_fan"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadHornCoral() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_horn_coral"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadHornCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_horn_coral_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadHornCoralFan() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_horn_coral_fan"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadTubeCoral() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_tube_coral"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadTubeCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_tube_coral_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeadTubeCoralFan() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dead_tube_coral_fan"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDecoratedPot() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_decorated_pot"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateCoalOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_coal_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateCopperOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_copper_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateDiamondOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_diamond_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateEmeraldOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_emerald_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateGoldOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_gold_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateIronOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_iron_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateLapisOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_lapis_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateRedstoneOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_redstone_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateTileSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_tile_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateTileStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_tile_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateTileWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_tile_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDeepslateTiles() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_deepslate_tiles"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDetectorRail() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_detector_rail"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDiamondBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_diamond_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDiamondOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_diamond_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDiorite() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_diorite"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDioriteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_diorite_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDioriteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_diorite_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDioriteWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_diorite_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDirt() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dirt"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDirtPath() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dirt_path"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDispenser() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dispenser"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDragonEgg() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dragon_egg"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDragonHead() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dragon_head"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDriedGhast() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dried_ghast"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDriedKelpBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dried_kelp_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDripstoneBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dripstone_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksDropper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_dropper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksEmeraldBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_emerald_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksEmeraldOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_emerald_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksEnchantingTable() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_enchanting_table"));
    }

    default @NotNull Feature.Identity<LootBase> blocksEndRod() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_end_rod"));
    }

    default @NotNull Feature.Identity<LootBase> blocksEndStone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_end_stone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksEndStoneBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_end_stone_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksEndStoneBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_end_stone_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksEndStoneBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_end_stone_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksEndStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_end_stone_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksEnderChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_ender_chest"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_chiseled_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_copper_bars"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_copper_bulb"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_copper_chain"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_copper_chest"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_copper_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_copper_grate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_copper_lantern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_cut_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksExposedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_exposed_lightning_rod"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFarmland() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_farmland"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_fern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFire() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_fire"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFireCoral() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_fire_coral"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFireCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_fire_coral_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFireCoralFan() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_fire_coral_fan"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFireflyBush() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_firefly_bush"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFletchingTable() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_fletching_table"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFlowerPot() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_flower_pot"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFloweringAzalea() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_flowering_azalea"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFloweringAzaleaLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_flowering_azalea_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFrogspawn() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_frogspawn"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFrostedIce() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_frosted_ice"));
    }

    default @NotNull Feature.Identity<LootBase> blocksFurnace() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_furnace"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGildedBlackstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gilded_blackstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGlowLichen() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_glow_lichen"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGlowstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_glowstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGoldBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gold_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGoldOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gold_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGoldenDandelion() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_golden_dandelion"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGranite() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_granite"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGraniteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_granite_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGraniteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_granite_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGraniteWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_granite_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrassBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_grass_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGravel() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gravel"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrayWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_gray_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGreenWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_green_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksGrindstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_grindstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksHangingRoots() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_hanging_roots"));
    }

    default @NotNull Feature.Identity<LootBase> blocksHayBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_hay_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksHeavyCore() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_heavy_core"));
    }

    default @NotNull Feature.Identity<LootBase> blocksHeavyWeightedPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_heavy_weighted_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksHoneyBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_honey_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksHoneycombBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_honeycomb_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksHopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_hopper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksHornCoral() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_horn_coral"));
    }

    default @NotNull Feature.Identity<LootBase> blocksHornCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_horn_coral_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksHornCoralFan() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_horn_coral_fan"));
    }

    default @NotNull Feature.Identity<LootBase> blocksIce() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_ice"));
    }

    default @NotNull Feature.Identity<LootBase> blocksIceCrystal() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_ice_crystal"));
    }

    default @NotNull Feature.Identity<LootBase> blocksIcicle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_icicle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksInfestedChiseledStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_infested_chiseled_stone_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksInfestedCobblestone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_infested_cobblestone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksInfestedCrackedStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_infested_cracked_stone_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksInfestedDeepslate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_infested_deepslate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksInfestedMossyStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_infested_mossy_stone_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksInfestedStone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_infested_stone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksInfestedStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_infested_stone_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksIronBars() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_iron_bars"));
    }

    default @NotNull Feature.Identity<LootBase> blocksIronBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_iron_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksIronChain() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_iron_chain"));
    }

    default @NotNull Feature.Identity<LootBase> blocksIronDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_iron_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksIronOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_iron_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksIronTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_iron_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJackOLantern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jack_olantern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJukebox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jukebox"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleFenceGate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_fence_gate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleHangingSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_hanging_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJunglePlanks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_planks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJunglePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleShelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_shelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksJungleWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_jungle_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksKelp() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_kelp"));
    }

    default @NotNull Feature.Identity<LootBase> blocksKelpPlant() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_kelp_plant"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLadder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_ladder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLantern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lantern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLapisBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lapis_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLapisOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lapis_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLargeAmethystBud() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_large_amethyst_bud"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLargeFern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_large_fern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLavaCauldron() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lava_cauldron"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLeafLitter() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_leaf_litter"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLectern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lectern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLever() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lever"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightBlueWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_blue_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightGrayWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_gray_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightWeightedPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_light_weighted_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLightningRod() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lightning_rod"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLilac() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lilac"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLilyOfTheValley() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lily_of_the_valley"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLilyPad() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lily_pad"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLimeWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lime_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLodestone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_lodestone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksLoom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_loom"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagentaWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magenta_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMagmaBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_magma_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveFenceGate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_fence_gate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveHangingSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_hanging_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangrovePlanks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_planks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangrovePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangrovePropagule() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_propagule"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveRoots() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_roots"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveShelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_shelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMangroveWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mangrove_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMediumAmethystBud() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_medium_amethyst_bud"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMelon() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_melon"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMelonStem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_melon_stem"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMossBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_moss_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMossCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_moss_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMossyCobblestone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mossy_cobblestone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mossy_cobblestone_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mossy_cobblestone_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mossy_cobblestone_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMossyStoneBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mossy_stone_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMossyStoneBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mossy_stone_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMossyStoneBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mossy_stone_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMossyStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mossy_stone_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMud() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mud"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMudBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mud_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMudBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mud_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMudBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mud_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMudBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mud_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMuddyMangroveRoots() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_muddy_mangrove_roots"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMushroomStem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mushroom_stem"));
    }

    default @NotNull Feature.Identity<LootBase> blocksMycelium() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_mycelium"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNetherBrickFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_nether_brick_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNetherBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_nether_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNetherBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_nether_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNetherBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_nether_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNetherBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_nether_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNetherGoldOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_nether_gold_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNetherPortal() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_nether_portal"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNetherQuartzOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_nether_quartz_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNetherSprouts() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_nether_sprouts"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNetherWart() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_nether_wart"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNetherWartBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_nether_wart_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNetheriteBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_netherite_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNetherrack() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_netherrack"));
    }

    default @NotNull Feature.Identity<LootBase> blocksNoteBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_note_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakFenceGate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_fence_gate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakHangingSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_hanging_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakPlanks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_planks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakShelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_shelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOakWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oak_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksObserver() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_observer"));
    }

    default @NotNull Feature.Identity<LootBase> blocksObsidian() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_obsidian"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOchreFroglight() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_ochre_froglight"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOpenEyeblossom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_open_eyeblossom"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangePoplarLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_poplar_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeTulip() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_tulip"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOrangeWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_orange_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxeyeDaisy() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxeye_daisy"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_chiseled_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_copper_bars"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_copper_bulb"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_copper_chain"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_copper_chest"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_copper_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_copper_grate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_copper_lantern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_cut_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksOxidizedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_oxidized_lightning_rod"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPackedIce() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_packed_ice"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPackedIceBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_packed_ice_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPackedIceBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_packed_ice_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPackedIceBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_packed_ice_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPackedIceBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_packed_ice_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPackedMud() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_packed_mud"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleHangingMoss() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_hanging_moss"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleMossBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_moss_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleMossCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_moss_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakFenceGate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_fence_gate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakHangingSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_hanging_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakPlanks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_planks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakShelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_shelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPaleOakWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pale_oak_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPearlescentFroglight() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pearlescent_froglight"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPeony() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_peony"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPetrifiedOakSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_petrified_oak_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPiglinHead() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_piglin_head"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkPetals() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_petals"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkTulip() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_tulip"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPinkWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pink_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPiston() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_piston"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPitcherCrop() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pitcher_crop"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPitcherPlant() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pitcher_plant"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPlayerHead() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_player_head"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPodzol() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_podzol"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPointedDripstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pointed_dripstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedAndesite() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_andesite"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedAndesiteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_andesite_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedAndesiteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_andesite_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedBasalt() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_basalt"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedBlackstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_blackstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_blackstone_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_blackstone_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_blackstone_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_blackstone_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_blackstone_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedBlackstonePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_blackstone_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_blackstone_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_blackstone_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_blackstone_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedCalcite() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_calcite"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedCalciteBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_calcite_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedCalciteBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_calcite_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedCalciteBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_calcite_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedCalciteBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_calcite_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedCalciteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_calcite_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedCalciteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_calcite_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedCalciteWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_calcite_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedCinnabar() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_cinnabar"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedCinnabarSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_cinnabar_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedCinnabarStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_cinnabar_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedCinnabarWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_cinnabar_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedDeepslate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_deepslate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedDeepslateSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_deepslate_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedDeepslateStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_deepslate_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedDeepslateWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_deepslate_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedDiorite() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_diorite"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedDioriteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_diorite_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedDioriteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_diorite_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedGranite() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_granite"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedGraniteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_granite_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedGraniteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_granite_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedSulfur() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_sulfur"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedSulfurSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_sulfur_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedSulfurStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_sulfur_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedSulfurWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_sulfur_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedTuff() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_tuff"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedTuffSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_tuff_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedTuffStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_tuff_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPolishedTuffWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_polished_tuff_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarFenceGate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_fence_gate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarHangingSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_hanging_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarPlanks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_planks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarShelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_shelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoplarWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poplar_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoppy() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_poppy"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPotatoes() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potatoes"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPotentSulfur() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potent_sulfur"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedAcaciaSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_acacia_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedAllium() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_allium"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedAzaleaBush() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_azalea_bush"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedAzureBluet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_azure_bluet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedBamboo() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_bamboo"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedBirchSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_birch_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedBlueOrchid() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_blue_orchid"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedBrownMushroom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_brown_mushroom"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedCactus() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_cactus"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedCherrySapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_cherry_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedClosedEyeblossom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_closed_eyeblossom"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedCornflower() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_cornflower"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedCrimsonFungus() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_crimson_fungus"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedCrimsonRoots() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_crimson_roots"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedDandelion() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_dandelion"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedDarkOakSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_dark_oak_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedDeadBush() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_dead_bush"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedFern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_fern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedFloweringAzaleaBush() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_flowering_azalea_bush"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedGoldenDandelion() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_golden_dandelion"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedJungleSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_jungle_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedLilyOfTheValley() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_lily_of_the_valley"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedMangrovePropagule() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_mangrove_propagule"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedOakSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_oak_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedOpenEyeblossom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_open_eyeblossom"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedOrangeTulip() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_orange_tulip"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedOxeyeDaisy() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_oxeye_daisy"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedPaleOakSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_pale_oak_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedPinkTulip() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_pink_tulip"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedPoplarSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_poplar_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedPoppy() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_poppy"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedRedMushroom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_red_mushroom"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedRedTulip() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_red_tulip"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedSpruceSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_spruce_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedTorchflower() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_torchflower"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedWarpedFungus() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_warped_fungus"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedWarpedRoots() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_warped_roots"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedWhiteTulip() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_white_tulip"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPottedWitherRose() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_potted_wither_rose"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPowderSnow() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_powder_snow"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPowderSnowCauldron() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_powder_snow_cauldron"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPoweredRail() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_powered_rail"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPrismarine() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_prismarine"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPrismarineBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_prismarine_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPrismarineBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_prismarine_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPrismarineBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_prismarine_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPrismarineSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_prismarine_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPrismarineStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_prismarine_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPrismarineWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_prismarine_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPumpkin() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pumpkin"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPumpkinStem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_pumpkin_stem"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpleWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purple_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpurBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purpur_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpurPillar() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purpur_pillar"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpurSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purpur_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksPurpurStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_purpur_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksQuartzBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_quartz_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksQuartzBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_quartz_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksQuartzPillar() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_quartz_pillar"));
    }

    default @NotNull Feature.Identity<LootBase> blocksQuartzSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_quartz_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksQuartzStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_quartz_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRail() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_rail"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRawCopperBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_raw_copper_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRawGoldBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_raw_gold_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRawIronBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_raw_iron_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedMushroom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_mushroom"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedMushroomBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_mushroom_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedNetherBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_nether_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedNetherBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_nether_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedNetherBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_nether_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedNetherBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_nether_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedPoplarLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_poplar_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedSand() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_sand"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedSandstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_sandstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_sandstone_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedSandstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_sandstone_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedSandstoneWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_sandstone_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedShrub() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_shrub"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedTulip() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_tulip"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_red_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedstoneBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_redstone_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedstoneLamp() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_redstone_lamp"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedstoneOre() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_redstone_ore"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedstoneTorch() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_redstone_torch"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRedstoneWire() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_redstone_wire"));
    }

    default @NotNull Feature.Identity<LootBase> blocksReinforcedDeepslate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_reinforced_deepslate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRepeater() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_repeater"));
    }

    default @NotNull Feature.Identity<LootBase> blocksResinBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_resin_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksResinBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_resin_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksResinBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_resin_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksResinBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_resin_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksResinBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_resin_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksResinClump() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_resin_clump"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRespawnAnchor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_respawn_anchor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRootedDirt() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_rooted_dirt"));
    }

    default @NotNull Feature.Identity<LootBase> blocksRoseBush() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_rose_bush"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSand() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sand"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSandstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sandstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sandstone_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSandstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sandstone_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSandstoneWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sandstone_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksScaffolding() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_scaffolding"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSculk() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sculk"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSculkCatalyst() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sculk_catalyst"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSculkSensor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sculk_sensor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSculkShrieker() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sculk_shrieker"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSculkVein() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sculk_vein"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSeaLantern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sea_lantern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSeaPickle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sea_pickle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSeagrass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_seagrass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksShelfMushroom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_shelf_mushroom"));
    }

    default @NotNull Feature.Identity<LootBase> blocksShortDryGrass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_short_dry_grass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksShortGrass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_short_grass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksShroomlight() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_shroomlight"));
    }

    default @NotNull Feature.Identity<LootBase> blocksShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSkeletonSkull() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_skeleton_skull"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSlimeBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_slime_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmallAmethystBud() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_small_amethyst_bud"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmallDripleaf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_small_dripleaf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmithingTable() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smithing_table"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmoker() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smoker"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmoothBasalt() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smooth_basalt"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmoothQuartz() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smooth_quartz"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmoothQuartzSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smooth_quartz_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmoothQuartzStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smooth_quartz_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smooth_red_sandstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smooth_red_sandstone_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smooth_red_sandstone_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmoothSandstone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smooth_sandstone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmoothSandstoneSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smooth_sandstone_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmoothSandstoneStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smooth_sandstone_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmoothStone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smooth_stone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSmoothStoneSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_smooth_stone_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSnifferEgg() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sniffer_egg"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSnow() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_snow"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSnowBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_snow_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSnowBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_snow_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSnowBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_snow_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSnowBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_snow_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSnowBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_snow_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSoulCampfire() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_soul_campfire"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSoulFire() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_soul_fire"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSoulLantern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_soul_lantern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSoulSand() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_soul_sand"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSoulSoil() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_soul_soil"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSoulTorch() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_soul_torch"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpawner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spawner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSponge() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sponge"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSporeBlossom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spore_blossom"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceFenceGate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_fence_gate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceHangingSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_hanging_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSprucePlanks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_planks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSprucePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceSapling() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_sapling"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceShelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_shelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSpruceWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_spruce_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStickyPiston() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sticky_piston"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStone() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stone"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStoneBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stone_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStoneBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stone_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStoneBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stone_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStoneBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stone_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStoneButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stone_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStonePressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stone_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStoneSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stone_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStoneStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stone_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStonecutter() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stonecutter"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrawBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_straw_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedAcaciaLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_acacia_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedAcaciaWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_acacia_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedBambooBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_bamboo_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedBirchLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_birch_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedBirchWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_birch_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedCherryLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_cherry_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedCherryWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_cherry_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedCrimsonHyphae() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_crimson_hyphae"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedCrimsonStem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_crimson_stem"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedDarkOakLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_dark_oak_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedDarkOakWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_dark_oak_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedJungleLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_jungle_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedJungleWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_jungle_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedMangroveLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_mangrove_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedMangroveWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_mangrove_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedOakLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_oak_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedOakWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_oak_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedPaleOakLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_pale_oak_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedPaleOakWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_pale_oak_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedPoplarLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_poplar_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedPoplarWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_poplar_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedSpruceLog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_spruce_log"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedSpruceWood() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_spruce_wood"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedWarpedHyphae() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_warped_hyphae"));
    }

    default @NotNull Feature.Identity<LootBase> blocksStrippedWarpedStem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_stripped_warped_stem"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSugarCane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sugar_cane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSulfur() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sulfur"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSulfurBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sulfur_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSulfurBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sulfur_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSulfurBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sulfur_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSulfurBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sulfur_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSulfurSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sulfur_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSulfurSpike() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sulfur_spike"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSulfurStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sulfur_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSulfurWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sulfur_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSunflower() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sunflower"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSuspiciousGravel() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_suspicious_gravel"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSuspiciousSand() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_suspicious_sand"));
    }

    default @NotNull Feature.Identity<LootBase> blocksSweetBerryBush() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_sweet_berry_bush"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTallDryGrass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tall_dry_grass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTallGrass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tall_grass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTallSeagrass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tall_seagrass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTarget() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_target"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTintedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tinted_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTnt() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tnt"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTorch() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_torch"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTorchflower() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_torchflower"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTorchflowerCrop() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_torchflower_crop"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTrappedChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_trapped_chest"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTrialSpawner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_trial_spawner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTripwire() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tripwire"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTripwireHook() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tripwire_hook"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTubeCoral() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tube_coral"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTubeCoralBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tube_coral_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTubeCoralFan() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tube_coral_fan"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTuff() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tuff"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTuffBrickSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tuff_brick_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTuffBrickStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tuff_brick_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTuffBrickWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tuff_brick_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTuffBricks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tuff_bricks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTuffSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tuff_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTuffStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tuff_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTuffWall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_tuff_wall"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTurtleEgg() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_turtle_egg"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTwistingVines() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_twisting_vines"));
    }

    default @NotNull Feature.Identity<LootBase> blocksTwistingVinesPlant() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_twisting_vines_plant"));
    }

    default @NotNull Feature.Identity<LootBase> blocksVault() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_vault"));
    }

    default @NotNull Feature.Identity<LootBase> blocksVerdantFroglight() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_verdant_froglight"));
    }

    default @NotNull Feature.Identity<LootBase> blocksVine() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_vine"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedButton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_button"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedFence() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_fence"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedFenceGate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_fence_gate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedFungus() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_fungus"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedHangingSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_hanging_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedHyphae() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_hyphae"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedNylium() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_nylium"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedPlanks() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_planks"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedPressurePlate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_pressure_plate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedRoots() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_roots"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedShelf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_shelf"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedSign() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_sign"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedStem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_stem"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWarpedWartBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_warped_wart_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaterCauldron() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_water_cauldron"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_chiseled_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_copper_bars"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedCopperBlock() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_copper_block"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_copper_bulb"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_copper_chain"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_copper_chest"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_copper_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_copper_grate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_copper_lantern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_cut_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_chiseled_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_copper_bars"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_copper_bulb"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_copper_chain"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_copper_chest"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_copper_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_copper_grate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_copper_lantern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_cut_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedExposedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_exposed_lightning_rod"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_lightning_rod"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_chiseled_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperBars() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_copper_bars"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_copper_bulb"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperChain() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_copper_chain"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_copper_chest"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_copper_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_copper_grate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_copper_lantern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_cut_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedLightningRod() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_oxidized_lightning_rod"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_chiseled_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperBars() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_copper_bars"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_copper_bulb"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperChain() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_copper_chain"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_copper_chest"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_copper_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_copper_grate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_copper_lantern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_cut_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredLightningRod() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_waxed_weathered_lightning_rod"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredChiseledCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_chiseled_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredCopperBars() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_copper_bars"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredCopperBulb() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_copper_bulb"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredCopperChain() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_copper_chain"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredCopperChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_copper_chest"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredCopperDoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_copper_door"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredCopperGolemStatue() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_copper_golem_statue"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredCopperGrate() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_copper_grate"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredCopperLantern() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_copper_lantern"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredCopperTrapdoor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_copper_trapdoor"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_cut_copper"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopperSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_cut_copper_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopperStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_cut_copper_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeatheredLightningRod() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weathered_lightning_rod"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeepingVines() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weeping_vines"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWeepingVinesPlant() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_weeping_vines_plant"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWetSponge() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_wet_sponge"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWheat() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_wheat"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteTulip() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_tulip"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWhiteWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_white_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWildflowers() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_wildflowers"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWitherRose() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_wither_rose"));
    }

    default @NotNull Feature.Identity<LootBase> blocksWitherSkeletonSkull() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_wither_skeleton_skull"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowBanner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_banner"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowBed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_bed"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowCandle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_candle"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowCandleCake() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_candle_cake"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowCarpet() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_carpet"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowConcrete() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_concrete"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowConcretePowder() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_concrete_powder"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowConcreteSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_concrete_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowConcreteStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_concrete_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowGlazedTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_glazed_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowPoplarLeaves() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_poplar_leaves"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowShulkerBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_shulker_box"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowStainedGlass() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_stained_glass"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowStainedGlassPane() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_stained_glass_pane"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowTerracotta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_terracotta"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowWool() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_wool"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowWoolSlab() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_wool_slab"));
    }

    default @NotNull Feature.Identity<LootBase> blocksYellowWoolStairs() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_yellow_wool_stairs"));
    }

    default @NotNull Feature.Identity<LootBase> blocksZombieHead() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "blocks_zombie_head"));
    }

    default @NotNull Feature.Identity<LootBase> brushArmadillo() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "brush_armadillo"));
    }

    default @NotNull Feature.Identity<LootBase> carvePumpkin() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "carve_pumpkin"));
    }

    default @NotNull Feature.Identity<LootBase> chargedCreeperCreeper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper_creeper"));
    }

    default @NotNull Feature.Identity<LootBase> chargedCreeperPiglin() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper_piglin"));
    }

    default @NotNull Feature.Identity<LootBase> chargedCreeperRoot() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper_root"));
    }

    default @NotNull Feature.Identity<LootBase> chargedCreeperSkeleton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper_skeleton"));
    }

    default @NotNull Feature.Identity<LootBase> chargedCreeperWitherSkeleton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper_wither_skeleton"));
    }

    default @NotNull Feature.Identity<LootBase> chargedCreeperZombie() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "charged_creeper_zombie"));
    }

    default @NotNull Feature.Identity<LootBase> chestsAbandonedCampCommonChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_abandoned_camp_common_chest"));
    }

    default @NotNull Feature.Identity<LootBase> chestsAbandonedCampSecretChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_abandoned_camp_secret_chest"));
    }

    default @NotNull Feature.Identity<LootBase> chestsAbandonedMineshaft() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_abandoned_mineshaft"));
    }

    default @NotNull Feature.Identity<LootBase> chestsAncientCity() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_ancient_city"));
    }

    default @NotNull Feature.Identity<LootBase> chestsAncientCityIceBox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_ancient_city_ice_box"));
    }

    default @NotNull Feature.Identity<LootBase> chestsBastionBridge() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_bastion_bridge"));
    }

    default @NotNull Feature.Identity<LootBase> chestsBastionHoglinStable() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_bastion_hoglin_stable"));
    }

    default @NotNull Feature.Identity<LootBase> chestsBastionOther() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_bastion_other"));
    }

    default @NotNull Feature.Identity<LootBase> chestsBastionTreasure() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_bastion_treasure"));
    }

    default @NotNull Feature.Identity<LootBase> chestsBuriedTreasure() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_buried_treasure"));
    }

    default @NotNull Feature.Identity<LootBase> chestsDesertPyramid() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_desert_pyramid"));
    }

    default @NotNull Feature.Identity<LootBase> chestsEndCityTreasure() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_end_city_treasure"));
    }

    default @NotNull Feature.Identity<LootBase> chestsIglooChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_igloo_chest"));
    }

    default @NotNull Feature.Identity<LootBase> chestsJungleTemple() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_jungle_temple"));
    }

    default @NotNull Feature.Identity<LootBase> chestsJungleTempleDispenser() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_jungle_temple_dispenser"));
    }

    default @NotNull Feature.Identity<LootBase> chestsNetherBridge() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_nether_bridge"));
    }

    default @NotNull Feature.Identity<LootBase> chestsPillagerOutpost() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_pillager_outpost"));
    }

    default @NotNull Feature.Identity<LootBase> chestsRuinedPortal() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_ruined_portal"));
    }

    default @NotNull Feature.Identity<LootBase> chestsShipwreckMap() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_shipwreck_map"));
    }

    default @NotNull Feature.Identity<LootBase> chestsShipwreckSupply() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_shipwreck_supply"));
    }

    default @NotNull Feature.Identity<LootBase> chestsShipwreckTreasure() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_shipwreck_treasure"));
    }

    default @NotNull Feature.Identity<LootBase> chestsSimpleDungeon() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_simple_dungeon"));
    }

    default @NotNull Feature.Identity<LootBase> chestsSpawnBonusChest() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_spawn_bonus_chest"));
    }

    default @NotNull Feature.Identity<LootBase> chestsStrongholdCorridor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_stronghold_corridor"));
    }

    default @NotNull Feature.Identity<LootBase> chestsStrongholdCrossing() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_stronghold_crossing"));
    }

    default @NotNull Feature.Identity<LootBase> chestsStrongholdLibrary() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_stronghold_library"));
    }

    default @NotNull Feature.Identity<LootBase> chestsTrialChambersCorridor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_trial_chambers_corridor"));
    }

    default @NotNull Feature.Identity<LootBase> chestsTrialChambersEntrance() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_trial_chambers_entrance"));
    }

    default @NotNull Feature.Identity<LootBase> chestsTrialChambersIntersection() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_trial_chambers_intersection"));
    }

    default @NotNull Feature.Identity<LootBase> chestsTrialChambersIntersectionBarrel() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_trial_chambers_intersection_barrel"));
    }

    default @NotNull Feature.Identity<LootBase> chestsTrialChambersReward() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_trial_chambers_reward"));
    }

    default @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardCommon() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_trial_chambers_reward_common"));
    }

    default @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminous() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_trial_chambers_reward_ominous"));
    }

    default @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousCommon() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_trial_chambers_reward_ominous_common"));
    }

    default @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousRare() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_trial_chambers_reward_ominous_rare"));
    }

    default @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousUnique() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_trial_chambers_reward_ominous_unique"));
    }

    default @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardRare() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_trial_chambers_reward_rare"));
    }

    default @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardUnique() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_trial_chambers_reward_unique"));
    }

    default @NotNull Feature.Identity<LootBase> chestsTrialChambersSupply() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_trial_chambers_supply"));
    }

    default @NotNull Feature.Identity<LootBase> chestsUnderwaterRuinBig() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_underwater_ruin_big"));
    }

    default @NotNull Feature.Identity<LootBase> chestsUnderwaterRuinSmall() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_underwater_ruin_small"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageArmorer() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_armorer"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageButcher() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_butcher"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageCartographer() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_cartographer"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageDesertHouse() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_desert_house"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageFisher() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_fisher"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageFletcher() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_fletcher"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageMason() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_mason"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillagePlainsHouse() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_plains_house"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageSavannaHouse() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_savanna_house"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageShepherd() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_shepherd"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageSnowyHouse() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_snowy_house"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageTaigaHouse() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_taiga_house"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageTannery() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_tannery"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageTemple() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_temple"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageToolsmith() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_toolsmith"));
    }

    default @NotNull Feature.Identity<LootBase> chestsVillageVillageWeaponsmith() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_village_village_weaponsmith"));
    }

    default @NotNull Feature.Identity<LootBase> chestsWoodlandMansion() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "chests_woodland_mansion"));
    }

    default @NotNull Feature.Identity<LootBase> dispensersTrialChambersChamber() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "dispensers_trial_chambers_chamber"));
    }

    default @NotNull Feature.Identity<LootBase> dispensersTrialChambersCorridor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "dispensers_trial_chambers_corridor"));
    }

    default @NotNull Feature.Identity<LootBase> dispensersTrialChambersWater() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "dispensers_trial_chambers_water"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesAllay() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_allay"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesArmadillo() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_armadillo"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesArmorStand() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_armor_stand"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesAxolotl() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_axolotl"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesBat() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_bat"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesBee() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_bee"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesBlaze() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_blaze"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesBogged() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_bogged"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesBreeze() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_breeze"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesCamel() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_camel"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesCamelHusk() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_camel_husk"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesCat() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_cat"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesCaveSpider() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_cave_spider"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesChicken() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_chicken"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesCod() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_cod"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesCopperGolem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_copper_golem"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesCow() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_cow"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesCreaking() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_creaking"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesCreeper() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_creeper"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesDolphin() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_dolphin"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesDonkey() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_donkey"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesDrowned() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_drowned"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesElderGuardian() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_elder_guardian"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesEnderDragon() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_ender_dragon"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesEnderman() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_enderman"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesEndermite() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_endermite"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesEvoker() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_evoker"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesFox() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_fox"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesFrog() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_frog"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesFrostbite() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_frostbite"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesGhast() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_ghast"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesGiant() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_giant"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesGlowSquid() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_glow_squid"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesGoat() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_goat"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesGuardian() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_guardian"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesHappyGhast() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_happy_ghast"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesHoglin() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_hoglin"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesHorse() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_horse"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesHusk() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_husk"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesIllusioner() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_illusioner"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesIronGolem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_iron_golem"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesLlama() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_llama"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesMagmaCube() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_magma_cube"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesMannequin() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_mannequin"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesMooshroom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_mooshroom"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesMule() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_mule"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesNautilus() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_nautilus"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesOcelot() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_ocelot"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesPanda() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_panda"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesParched() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_parched"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesParrot() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_parrot"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesPhantom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_phantom"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesPig() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_pig"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesPiglin() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_piglin"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesPiglinBrute() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_piglin_brute"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesPillager() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_pillager"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesPlayer() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_player"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesPolarBear() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_polar_bear"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesPufferfish() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_pufferfish"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesRabbit() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_rabbit"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesRavager() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_ravager"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSalmon() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_salmon"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheep() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepBlack() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_black"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepBlue() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_blue"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepBrown() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_brown"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepCyan() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_cyan"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepGray() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_gray"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepGreen() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_green"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepLightBlue() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_light_blue"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepLightGray() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_light_gray"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepLime() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_lime"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepMagenta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_magenta"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepOrange() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_orange"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepPink() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_pink"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepPurple() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_purple"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepRed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_red"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepWhite() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_white"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSheepYellow() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sheep_yellow"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesShulker() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_shulker"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSilverfish() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_silverfish"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSkeleton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_skeleton"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSkeletonHorse() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_skeleton_horse"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSlime() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_slime"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSniffer() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sniffer"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSnowGolem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_snow_golem"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSpider() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_spider"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSquid() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_squid"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesStray() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_stray"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesStrider() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_strider"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesSulfurCube() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_sulfur_cube"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesTadpole() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_tadpole"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesTraderLlama() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_trader_llama"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesTropicalFish() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_tropical_fish"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesTurtle() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_turtle"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesVex() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_vex"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesVillager() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_villager"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesVindicator() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_vindicator"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesWanderingTrader() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_wandering_trader"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesWarden() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_warden"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesWitch() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_witch"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesWither() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_wither"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesWitherSkeleton() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_wither_skeleton"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesWolf() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_wolf"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesZoglin() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_zoglin"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesZombie() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_zombie"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesZombieHorse() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_zombie_horse"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesZombieNautilus() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_zombie_nautilus"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesZombieVillager() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_zombie_villager"));
    }

    default @NotNull Feature.Identity<LootBase> entitiesZombifiedPiglin() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "entities_zombified_piglin"));
    }

    default @NotNull Feature.Identity<LootBase> equipmentTrialChamber() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "equipment_trial_chamber"));
    }

    default @NotNull Feature.Identity<LootBase> equipmentTrialChamberMelee() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "equipment_trial_chamber_melee"));
    }

    default @NotNull Feature.Identity<LootBase> equipmentTrialChamberRanged() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "equipment_trial_chamber_ranged"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayArmadilloShed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_armadillo_shed"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayCatMorningGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_cat_morning_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayChickenLay() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_chicken_lay"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayFishing() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_fishing"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayFishingFish() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_fishing_fish"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayFishingJunk() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_fishing_junk"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayFishingTreasure() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_fishing_treasure"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageArmorerGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_armorer_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageBabyGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_baby_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageButcherGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_butcher_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageCartographerGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_cartographer_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageClericGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_cleric_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageFarmerGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_farmer_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageFishermanGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_fisherman_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageFletcherGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_fletcher_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageLeatherworkerGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_leatherworker_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageLibrarianGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_librarian_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageMasonGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_mason_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageShepherdGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_shepherd_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageToolsmithGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_toolsmith_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageUnemployedGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_unemployed_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageWeaponsmithGift() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_hero_of_the_village_weaponsmith_gift"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayPandaSneeze() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_panda_sneeze"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayPiglinBartering() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_piglin_bartering"));
    }

    default @NotNull Feature.Identity<LootBase> gameplaySnifferDigging() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_sniffer_digging"));
    }

    default @NotNull Feature.Identity<LootBase> gameplayTurtleGrow() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "gameplay_turtle_grow"));
    }

    default @NotNull Feature.Identity<LootBase> harvestBeehive() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "harvest_beehive"));
    }

    default @NotNull Feature.Identity<LootBase> harvestCaveVine() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "harvest_cave_vine"));
    }

    default @NotNull Feature.Identity<LootBase> harvestSweetBerryBush() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "harvest_sweet_berry_bush"));
    }

    default @NotNull Feature.Identity<LootBase> potsTrialChambersCorridor() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "pots_trial_chambers_corridor"));
    }

    default @NotNull Feature.Identity<LootBase> shearingBogged() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_bogged"));
    }

    default @NotNull Feature.Identity<LootBase> shearingMooshroom() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_mooshroom"));
    }

    default @NotNull Feature.Identity<LootBase> shearingMooshroomBrown() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_mooshroom_brown"));
    }

    default @NotNull Feature.Identity<LootBase> shearingMooshroomRed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_mooshroom_red"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheep() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepBlack() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_black"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepBlue() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_blue"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepBrown() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_brown"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepCyan() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_cyan"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepGray() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_gray"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepGreen() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_green"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepLightBlue() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_light_blue"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepLightGray() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_light_gray"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepLime() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_lime"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepMagenta() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_magenta"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepOrange() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_orange"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepPink() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_pink"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepPurple() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_purple"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepRed() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_red"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepWhite() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_white"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSheepYellow() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_sheep_yellow"));
    }

    default @NotNull Feature.Identity<LootBase> shearingSnowGolem() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "shearing_snow_golem"));
    }

    default @NotNull Feature.Identity<LootBase> spawnersOminousTrialChamberConsumables() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "spawners_ominous_trial_chamber_consumables"));
    }

    default @NotNull Feature.Identity<LootBase> spawnersOminousTrialChamberKey() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "spawners_ominous_trial_chamber_key"));
    }

    default @NotNull Feature.Identity<LootBase> spawnersTrialChamberConsumables() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "spawners_trial_chamber_consumables"));
    }

    default @NotNull Feature.Identity<LootBase> spawnersTrialChamberItemsToDropWhenOminous() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "spawners_trial_chamber_items_to_drop_when_ominous"));
    }

    default @NotNull Feature.Identity<LootBase> spawnersTrialChamberKey() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "spawners_trial_chamber_key"));
    }

    default @NotNull Feature.Identity<LootBase> tillRootedDirt() {
        return Feature.Identity.unbound(Feature.Type.LOOT, Location.of("minecraft", "till_rooted_dirt"));
    }

}
