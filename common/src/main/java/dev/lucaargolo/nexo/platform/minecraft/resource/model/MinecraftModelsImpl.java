package dev.lucaargolo.nexo.platform.minecraft.resource.model;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.resource.model.MinecraftModels;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.ModelResource;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftModelsImpl implements MinecraftModels {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftModelsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable ModelResource blockAcaciaButton() {
        return get("models/block/acacia_button.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaButtonInventory() {
        return get("models/block/acacia_button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaButtonPressed() {
        return get("models/block/acacia_button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaDoorBottomLeft() {
        return get("models/block/acacia_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaDoorBottomLeftOpen() {
        return get("models/block/acacia_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaDoorBottomRight() {
        return get("models/block/acacia_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaDoorBottomRightOpen() {
        return get("models/block/acacia_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaDoorTopLeft() {
        return get("models/block/acacia_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaDoorTopLeftOpen() {
        return get("models/block/acacia_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaDoorTopRight() {
        return get("models/block/acacia_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaDoorTopRightOpen() {
        return get("models/block/acacia_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaFenceGate() {
        return get("models/block/acacia_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaFenceGateOpen() {
        return get("models/block/acacia_fence_gate_open.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaFenceGateWall() {
        return get("models/block/acacia_fence_gate_wall.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaFenceGateWallOpen() {
        return get("models/block/acacia_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaFenceInventory() {
        return get("models/block/acacia_fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaFencePost() {
        return get("models/block/acacia_fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaFenceSide() {
        return get("models/block/acacia_fence_side.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaHangingSign() {
        return get("models/block/acacia_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaLeaves() {
        return get("models/block/acacia_leaves.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaLog() {
        return get("models/block/acacia_log.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaLogHorizontal() {
        return get("models/block/acacia_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaPlanks() {
        return get("models/block/acacia_planks.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaPressurePlate() {
        return get("models/block/acacia_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaPressurePlateDown() {
        return get("models/block/acacia_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaSapling() {
        return get("models/block/acacia_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaSign() {
        return get("models/block/acacia_sign.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaSlab() {
        return get("models/block/acacia_slab.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaSlabTop() {
        return get("models/block/acacia_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaStairs() {
        return get("models/block/acacia_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaStairsInner() {
        return get("models/block/acacia_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaStairsOuter() {
        return get("models/block/acacia_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaTrapdoorBottom() {
        return get("models/block/acacia_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaTrapdoorOpen() {
        return get("models/block/acacia_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaTrapdoorTop() {
        return get("models/block/acacia_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockAcaciaWood() {
        return get("models/block/acacia_wood.json");
    }

    @Override
    public @Nullable ModelResource blockActivatorRail() {
        return get("models/block/activator_rail.json");
    }

    @Override
    public @Nullable ModelResource blockActivatorRailOn() {
        return get("models/block/activator_rail_on.json");
    }

    @Override
    public @Nullable ModelResource blockActivatorRailOnRaisedNe() {
        return get("models/block/activator_rail_on_raised_ne.json");
    }

    @Override
    public @Nullable ModelResource blockActivatorRailOnRaisedSw() {
        return get("models/block/activator_rail_on_raised_sw.json");
    }

    @Override
    public @Nullable ModelResource blockActivatorRailRaisedNe() {
        return get("models/block/activator_rail_raised_ne.json");
    }

    @Override
    public @Nullable ModelResource blockActivatorRailRaisedSw() {
        return get("models/block/activator_rail_raised_sw.json");
    }

    @Override
    public @Nullable ModelResource blockAir() {
        return get("models/block/air.json");
    }

    @Override
    public @Nullable ModelResource blockAllium() {
        return get("models/block/allium.json");
    }

    @Override
    public @Nullable ModelResource blockAmethystBlock() {
        return get("models/block/amethyst_block.json");
    }

    @Override
    public @Nullable ModelResource blockAmethystCluster() {
        return get("models/block/amethyst_cluster.json");
    }

    @Override
    public @Nullable ModelResource blockAncientDebris() {
        return get("models/block/ancient_debris.json");
    }

    @Override
    public @Nullable ModelResource blockAndesite() {
        return get("models/block/andesite.json");
    }

    @Override
    public @Nullable ModelResource blockAndesiteSlab() {
        return get("models/block/andesite_slab.json");
    }

    @Override
    public @Nullable ModelResource blockAndesiteSlabTop() {
        return get("models/block/andesite_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockAndesiteStairs() {
        return get("models/block/andesite_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockAndesiteStairsInner() {
        return get("models/block/andesite_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockAndesiteStairsOuter() {
        return get("models/block/andesite_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockAndesiteWallInventory() {
        return get("models/block/andesite_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockAndesiteWallPost() {
        return get("models/block/andesite_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockAndesiteWallSide() {
        return get("models/block/andesite_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockAndesiteWallSideTall() {
        return get("models/block/andesite_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockAnvil() {
        return get("models/block/anvil.json");
    }

    @Override
    public @Nullable ModelResource blockAttachedMelonStem() {
        return get("models/block/attached_melon_stem.json");
    }

    @Override
    public @Nullable ModelResource blockAttachedPumpkinStem() {
        return get("models/block/attached_pumpkin_stem.json");
    }

    @Override
    public @Nullable ModelResource blockAzalea() {
        return get("models/block/azalea.json");
    }

    @Override
    public @Nullable ModelResource blockAzaleaLeaves() {
        return get("models/block/azalea_leaves.json");
    }

    @Override
    public @Nullable ModelResource blockAzureBluet() {
        return get("models/block/azure_bluet.json");
    }

    @Override
    public @Nullable ModelResource blockBamboo1Age0() {
        return get("models/block/bamboo1_age0.json");
    }

    @Override
    public @Nullable ModelResource blockBamboo1Age1() {
        return get("models/block/bamboo1_age1.json");
    }

    @Override
    public @Nullable ModelResource blockBamboo2Age0() {
        return get("models/block/bamboo2_age0.json");
    }

    @Override
    public @Nullable ModelResource blockBamboo2Age1() {
        return get("models/block/bamboo2_age1.json");
    }

    @Override
    public @Nullable ModelResource blockBamboo3Age0() {
        return get("models/block/bamboo3_age0.json");
    }

    @Override
    public @Nullable ModelResource blockBamboo3Age1() {
        return get("models/block/bamboo3_age1.json");
    }

    @Override
    public @Nullable ModelResource blockBamboo4Age0() {
        return get("models/block/bamboo4_age0.json");
    }

    @Override
    public @Nullable ModelResource blockBamboo4Age1() {
        return get("models/block/bamboo4_age1.json");
    }

    @Override
    public @Nullable ModelResource blockBambooBlock() {
        return get("models/block/bamboo_block.json");
    }

    @Override
    public @Nullable ModelResource blockBambooBlockX() {
        return get("models/block/bamboo_block_x.json");
    }

    @Override
    public @Nullable ModelResource blockBambooBlockY() {
        return get("models/block/bamboo_block_y.json");
    }

    @Override
    public @Nullable ModelResource blockBambooBlockZ() {
        return get("models/block/bamboo_block_z.json");
    }

    @Override
    public @Nullable ModelResource blockBambooButton() {
        return get("models/block/bamboo_button.json");
    }

    @Override
    public @Nullable ModelResource blockBambooButtonInventory() {
        return get("models/block/bamboo_button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockBambooButtonPressed() {
        return get("models/block/bamboo_button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockBambooDoorBottomLeft() {
        return get("models/block/bamboo_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockBambooDoorBottomLeftOpen() {
        return get("models/block/bamboo_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockBambooDoorBottomRight() {
        return get("models/block/bamboo_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockBambooDoorBottomRightOpen() {
        return get("models/block/bamboo_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockBambooDoorTopLeft() {
        return get("models/block/bamboo_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockBambooDoorTopLeftOpen() {
        return get("models/block/bamboo_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockBambooDoorTopRight() {
        return get("models/block/bamboo_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockBambooDoorTopRightOpen() {
        return get("models/block/bamboo_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockBambooFenceGate() {
        return get("models/block/bamboo_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource blockBambooFenceGateOpen() {
        return get("models/block/bamboo_fence_gate_open.json");
    }

    @Override
    public @Nullable ModelResource blockBambooFenceGateWall() {
        return get("models/block/bamboo_fence_gate_wall.json");
    }

    @Override
    public @Nullable ModelResource blockBambooFenceGateWallOpen() {
        return get("models/block/bamboo_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable ModelResource blockBambooFenceInventory() {
        return get("models/block/bamboo_fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockBambooFencePost() {
        return get("models/block/bamboo_fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockBambooFenceSideEast() {
        return get("models/block/bamboo_fence_side_east.json");
    }

    @Override
    public @Nullable ModelResource blockBambooFenceSideNorth() {
        return get("models/block/bamboo_fence_side_north.json");
    }

    @Override
    public @Nullable ModelResource blockBambooFenceSideSouth() {
        return get("models/block/bamboo_fence_side_south.json");
    }

    @Override
    public @Nullable ModelResource blockBambooFenceSideWest() {
        return get("models/block/bamboo_fence_side_west.json");
    }

    @Override
    public @Nullable ModelResource blockBambooHangingSign() {
        return get("models/block/bamboo_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource blockBambooLargeLeaves() {
        return get("models/block/bamboo_large_leaves.json");
    }

    @Override
    public @Nullable ModelResource blockBambooMosaic() {
        return get("models/block/bamboo_mosaic.json");
    }

    @Override
    public @Nullable ModelResource blockBambooMosaicSlab() {
        return get("models/block/bamboo_mosaic_slab.json");
    }

    @Override
    public @Nullable ModelResource blockBambooMosaicSlabTop() {
        return get("models/block/bamboo_mosaic_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockBambooMosaicStairs() {
        return get("models/block/bamboo_mosaic_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockBambooMosaicStairsInner() {
        return get("models/block/bamboo_mosaic_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockBambooMosaicStairsOuter() {
        return get("models/block/bamboo_mosaic_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockBambooPlanks() {
        return get("models/block/bamboo_planks.json");
    }

    @Override
    public @Nullable ModelResource blockBambooPressurePlate() {
        return get("models/block/bamboo_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockBambooPressurePlateDown() {
        return get("models/block/bamboo_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockBambooSapling() {
        return get("models/block/bamboo_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockBambooSign() {
        return get("models/block/bamboo_sign.json");
    }

    @Override
    public @Nullable ModelResource blockBambooSlab() {
        return get("models/block/bamboo_slab.json");
    }

    @Override
    public @Nullable ModelResource blockBambooSlabTop() {
        return get("models/block/bamboo_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockBambooSmallLeaves() {
        return get("models/block/bamboo_small_leaves.json");
    }

    @Override
    public @Nullable ModelResource blockBambooStairs() {
        return get("models/block/bamboo_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockBambooStairsInner() {
        return get("models/block/bamboo_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockBambooStairsOuter() {
        return get("models/block/bamboo_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockBambooTrapdoorBottom() {
        return get("models/block/bamboo_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockBambooTrapdoorOpen() {
        return get("models/block/bamboo_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockBambooTrapdoorTop() {
        return get("models/block/bamboo_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockBanner() {
        return get("models/block/banner.json");
    }

    @Override
    public @Nullable ModelResource blockBarrel() {
        return get("models/block/barrel.json");
    }

    @Override
    public @Nullable ModelResource blockBarrelOpen() {
        return get("models/block/barrel_open.json");
    }

    @Override
    public @Nullable ModelResource blockBarrier() {
        return get("models/block/barrier.json");
    }

    @Override
    public @Nullable ModelResource blockBasalt() {
        return get("models/block/basalt.json");
    }

    @Override
    public @Nullable ModelResource blockBeacon() {
        return get("models/block/beacon.json");
    }

    @Override
    public @Nullable ModelResource blockBed() {
        return get("models/block/bed.json");
    }

    @Override
    public @Nullable ModelResource blockBedrock() {
        return get("models/block/bedrock.json");
    }

    @Override
    public @Nullable ModelResource blockBedrockMirrored() {
        return get("models/block/bedrock_mirrored.json");
    }

    @Override
    public @Nullable ModelResource blockBeeNest() {
        return get("models/block/bee_nest.json");
    }

    @Override
    public @Nullable ModelResource blockBeeNestHoney() {
        return get("models/block/bee_nest_honey.json");
    }

    @Override
    public @Nullable ModelResource blockBeehive() {
        return get("models/block/beehive.json");
    }

    @Override
    public @Nullable ModelResource blockBeehiveHoney() {
        return get("models/block/beehive_honey.json");
    }

    @Override
    public @Nullable ModelResource blockBeetrootsStage0() {
        return get("models/block/beetroots_stage0.json");
    }

    @Override
    public @Nullable ModelResource blockBeetrootsStage1() {
        return get("models/block/beetroots_stage1.json");
    }

    @Override
    public @Nullable ModelResource blockBeetrootsStage2() {
        return get("models/block/beetroots_stage2.json");
    }

    @Override
    public @Nullable ModelResource blockBeetrootsStage3() {
        return get("models/block/beetroots_stage3.json");
    }

    @Override
    public @Nullable ModelResource blockBellBetweenWalls() {
        return get("models/block/bell_between_walls.json");
    }

    @Override
    public @Nullable ModelResource blockBellCeiling() {
        return get("models/block/bell_ceiling.json");
    }

    @Override
    public @Nullable ModelResource blockBellFloor() {
        return get("models/block/bell_floor.json");
    }

    @Override
    public @Nullable ModelResource blockBellWall() {
        return get("models/block/bell_wall.json");
    }

    @Override
    public @Nullable ModelResource blockBigDripleaf() {
        return get("models/block/big_dripleaf.json");
    }

    @Override
    public @Nullable ModelResource blockBigDripleafFullTilt() {
        return get("models/block/big_dripleaf_full_tilt.json");
    }

    @Override
    public @Nullable ModelResource blockBigDripleafPartialTilt() {
        return get("models/block/big_dripleaf_partial_tilt.json");
    }

    @Override
    public @Nullable ModelResource blockBigDripleafStem() {
        return get("models/block/big_dripleaf_stem.json");
    }

    @Override
    public @Nullable ModelResource blockBirchButton() {
        return get("models/block/birch_button.json");
    }

    @Override
    public @Nullable ModelResource blockBirchButtonInventory() {
        return get("models/block/birch_button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockBirchButtonPressed() {
        return get("models/block/birch_button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockBirchDoorBottomLeft() {
        return get("models/block/birch_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockBirchDoorBottomLeftOpen() {
        return get("models/block/birch_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockBirchDoorBottomRight() {
        return get("models/block/birch_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockBirchDoorBottomRightOpen() {
        return get("models/block/birch_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockBirchDoorTopLeft() {
        return get("models/block/birch_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockBirchDoorTopLeftOpen() {
        return get("models/block/birch_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockBirchDoorTopRight() {
        return get("models/block/birch_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockBirchDoorTopRightOpen() {
        return get("models/block/birch_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockBirchFenceGate() {
        return get("models/block/birch_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource blockBirchFenceGateOpen() {
        return get("models/block/birch_fence_gate_open.json");
    }

    @Override
    public @Nullable ModelResource blockBirchFenceGateWall() {
        return get("models/block/birch_fence_gate_wall.json");
    }

    @Override
    public @Nullable ModelResource blockBirchFenceGateWallOpen() {
        return get("models/block/birch_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable ModelResource blockBirchFenceInventory() {
        return get("models/block/birch_fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockBirchFencePost() {
        return get("models/block/birch_fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockBirchFenceSide() {
        return get("models/block/birch_fence_side.json");
    }

    @Override
    public @Nullable ModelResource blockBirchHangingSign() {
        return get("models/block/birch_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource blockBirchLeaves() {
        return get("models/block/birch_leaves.json");
    }

    @Override
    public @Nullable ModelResource blockBirchLog() {
        return get("models/block/birch_log.json");
    }

    @Override
    public @Nullable ModelResource blockBirchLogHorizontal() {
        return get("models/block/birch_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockBirchPlanks() {
        return get("models/block/birch_planks.json");
    }

    @Override
    public @Nullable ModelResource blockBirchPressurePlate() {
        return get("models/block/birch_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockBirchPressurePlateDown() {
        return get("models/block/birch_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockBirchSapling() {
        return get("models/block/birch_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockBirchSign() {
        return get("models/block/birch_sign.json");
    }

    @Override
    public @Nullable ModelResource blockBirchSlab() {
        return get("models/block/birch_slab.json");
    }

    @Override
    public @Nullable ModelResource blockBirchSlabTop() {
        return get("models/block/birch_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockBirchStairs() {
        return get("models/block/birch_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockBirchStairsInner() {
        return get("models/block/birch_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockBirchStairsOuter() {
        return get("models/block/birch_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockBirchTrapdoorBottom() {
        return get("models/block/birch_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockBirchTrapdoorOpen() {
        return get("models/block/birch_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockBirchTrapdoorTop() {
        return get("models/block/birch_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockBirchWood() {
        return get("models/block/birch_wood.json");
    }

    @Override
    public @Nullable ModelResource blockBlackCandleCake() {
        return get("models/block/black_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockBlackCandleCakeLit() {
        return get("models/block/black_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBlackCandleFourCandles() {
        return get("models/block/black_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockBlackCandleFourCandlesLit() {
        return get("models/block/black_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBlackCandleOneCandle() {
        return get("models/block/black_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockBlackCandleOneCandleLit() {
        return get("models/block/black_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBlackCandleThreeCandles() {
        return get("models/block/black_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockBlackCandleThreeCandlesLit() {
        return get("models/block/black_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBlackCandleTwoCandles() {
        return get("models/block/black_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockBlackCandleTwoCandlesLit() {
        return get("models/block/black_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBlackCarpet() {
        return get("models/block/black_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockBlackConcrete() {
        return get("models/block/black_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockBlackConcretePowder() {
        return get("models/block/black_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockBlackGlazedTerracotta() {
        return get("models/block/black_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockBlackShulkerBox() {
        return get("models/block/black_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockBlackStainedGlass() {
        return get("models/block/black_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockBlackStainedGlassPaneNoside() {
        return get("models/block/black_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockBlackStainedGlassPaneNosideAlt() {
        return get("models/block/black_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockBlackStainedGlassPanePost() {
        return get("models/block/black_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockBlackStainedGlassPaneSide() {
        return get("models/block/black_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockBlackStainedGlassPaneSideAlt() {
        return get("models/block/black_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockBlackTerracotta() {
        return get("models/block/black_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockBlackWool() {
        return get("models/block/black_wool.json");
    }

    @Override
    public @Nullable ModelResource blockBlackstone() {
        return get("models/block/blackstone.json");
    }

    @Override
    public @Nullable ModelResource blockBlackstoneSlab() {
        return get("models/block/blackstone_slab.json");
    }

    @Override
    public @Nullable ModelResource blockBlackstoneSlabTop() {
        return get("models/block/blackstone_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockBlackstoneStairs() {
        return get("models/block/blackstone_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockBlackstoneStairsInner() {
        return get("models/block/blackstone_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockBlackstoneStairsOuter() {
        return get("models/block/blackstone_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockBlackstoneWallInventory() {
        return get("models/block/blackstone_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockBlackstoneWallPost() {
        return get("models/block/blackstone_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockBlackstoneWallSide() {
        return get("models/block/blackstone_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockBlackstoneWallSideTall() {
        return get("models/block/blackstone_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockBlastFurnace() {
        return get("models/block/blast_furnace.json");
    }

    @Override
    public @Nullable ModelResource blockBlastFurnaceOn() {
        return get("models/block/blast_furnace_on.json");
    }

    @Override
    public @Nullable ModelResource blockBlock() {
        return get("models/block/block.json");
    }

    @Override
    public @Nullable ModelResource blockBlueCandleCake() {
        return get("models/block/blue_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockBlueCandleCakeLit() {
        return get("models/block/blue_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBlueCandleFourCandles() {
        return get("models/block/blue_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockBlueCandleFourCandlesLit() {
        return get("models/block/blue_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBlueCandleOneCandle() {
        return get("models/block/blue_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockBlueCandleOneCandleLit() {
        return get("models/block/blue_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBlueCandleThreeCandles() {
        return get("models/block/blue_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockBlueCandleThreeCandlesLit() {
        return get("models/block/blue_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBlueCandleTwoCandles() {
        return get("models/block/blue_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockBlueCandleTwoCandlesLit() {
        return get("models/block/blue_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBlueCarpet() {
        return get("models/block/blue_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockBlueConcrete() {
        return get("models/block/blue_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockBlueConcretePowder() {
        return get("models/block/blue_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockBlueGlazedTerracotta() {
        return get("models/block/blue_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockBlueIce() {
        return get("models/block/blue_ice.json");
    }

    @Override
    public @Nullable ModelResource blockBlueOrchid() {
        return get("models/block/blue_orchid.json");
    }

    @Override
    public @Nullable ModelResource blockBlueShulkerBox() {
        return get("models/block/blue_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockBlueStainedGlass() {
        return get("models/block/blue_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockBlueStainedGlassPaneNoside() {
        return get("models/block/blue_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockBlueStainedGlassPaneNosideAlt() {
        return get("models/block/blue_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockBlueStainedGlassPanePost() {
        return get("models/block/blue_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockBlueStainedGlassPaneSide() {
        return get("models/block/blue_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockBlueStainedGlassPaneSideAlt() {
        return get("models/block/blue_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockBlueTerracotta() {
        return get("models/block/blue_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockBlueWool() {
        return get("models/block/blue_wool.json");
    }

    @Override
    public @Nullable ModelResource blockBoneBlock() {
        return get("models/block/bone_block.json");
    }

    @Override
    public @Nullable ModelResource blockBookshelf() {
        return get("models/block/bookshelf.json");
    }

    @Override
    public @Nullable ModelResource blockBrainCoral() {
        return get("models/block/brain_coral.json");
    }

    @Override
    public @Nullable ModelResource blockBrainCoralBlock() {
        return get("models/block/brain_coral_block.json");
    }

    @Override
    public @Nullable ModelResource blockBrainCoralFan() {
        return get("models/block/brain_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource blockBrainCoralWallFan() {
        return get("models/block/brain_coral_wall_fan.json");
    }

    @Override
    public @Nullable ModelResource blockBrewingStand() {
        return get("models/block/brewing_stand.json");
    }

    @Override
    public @Nullable ModelResource blockBrewingStandBottle0() {
        return get("models/block/brewing_stand_bottle0.json");
    }

    @Override
    public @Nullable ModelResource blockBrewingStandBottle1() {
        return get("models/block/brewing_stand_bottle1.json");
    }

    @Override
    public @Nullable ModelResource blockBrewingStandBottle2() {
        return get("models/block/brewing_stand_bottle2.json");
    }

    @Override
    public @Nullable ModelResource blockBrewingStandEmpty0() {
        return get("models/block/brewing_stand_empty0.json");
    }

    @Override
    public @Nullable ModelResource blockBrewingStandEmpty1() {
        return get("models/block/brewing_stand_empty1.json");
    }

    @Override
    public @Nullable ModelResource blockBrewingStandEmpty2() {
        return get("models/block/brewing_stand_empty2.json");
    }

    @Override
    public @Nullable ModelResource blockBrickSlab() {
        return get("models/block/brick_slab.json");
    }

    @Override
    public @Nullable ModelResource blockBrickSlabTop() {
        return get("models/block/brick_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockBrickStairs() {
        return get("models/block/brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockBrickStairsInner() {
        return get("models/block/brick_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockBrickStairsOuter() {
        return get("models/block/brick_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockBrickWallInventory() {
        return get("models/block/brick_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockBrickWallPost() {
        return get("models/block/brick_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockBrickWallSide() {
        return get("models/block/brick_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockBrickWallSideTall() {
        return get("models/block/brick_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockBricks() {
        return get("models/block/bricks.json");
    }

    @Override
    public @Nullable ModelResource blockBrownCandleCake() {
        return get("models/block/brown_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockBrownCandleCakeLit() {
        return get("models/block/brown_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBrownCandleFourCandles() {
        return get("models/block/brown_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockBrownCandleFourCandlesLit() {
        return get("models/block/brown_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBrownCandleOneCandle() {
        return get("models/block/brown_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockBrownCandleOneCandleLit() {
        return get("models/block/brown_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBrownCandleThreeCandles() {
        return get("models/block/brown_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockBrownCandleThreeCandlesLit() {
        return get("models/block/brown_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBrownCandleTwoCandles() {
        return get("models/block/brown_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockBrownCandleTwoCandlesLit() {
        return get("models/block/brown_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockBrownCarpet() {
        return get("models/block/brown_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockBrownConcrete() {
        return get("models/block/brown_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockBrownConcretePowder() {
        return get("models/block/brown_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockBrownGlazedTerracotta() {
        return get("models/block/brown_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockBrownMushroom() {
        return get("models/block/brown_mushroom.json");
    }

    @Override
    public @Nullable ModelResource blockBrownMushroomBlock() {
        return get("models/block/brown_mushroom_block.json");
    }

    @Override
    public @Nullable ModelResource blockBrownMushroomBlockInventory() {
        return get("models/block/brown_mushroom_block_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockBrownShulkerBox() {
        return get("models/block/brown_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockBrownStainedGlass() {
        return get("models/block/brown_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockBrownStainedGlassPaneNoside() {
        return get("models/block/brown_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockBrownStainedGlassPaneNosideAlt() {
        return get("models/block/brown_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockBrownStainedGlassPanePost() {
        return get("models/block/brown_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockBrownStainedGlassPaneSide() {
        return get("models/block/brown_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockBrownStainedGlassPaneSideAlt() {
        return get("models/block/brown_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockBrownTerracotta() {
        return get("models/block/brown_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockBrownWool() {
        return get("models/block/brown_wool.json");
    }

    @Override
    public @Nullable ModelResource blockBubbleCoral() {
        return get("models/block/bubble_coral.json");
    }

    @Override
    public @Nullable ModelResource blockBubbleCoralBlock() {
        return get("models/block/bubble_coral_block.json");
    }

    @Override
    public @Nullable ModelResource blockBubbleCoralFan() {
        return get("models/block/bubble_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource blockBubbleCoralWallFan() {
        return get("models/block/bubble_coral_wall_fan.json");
    }

    @Override
    public @Nullable ModelResource blockBuddingAmethyst() {
        return get("models/block/budding_amethyst.json");
    }

    @Override
    public @Nullable ModelResource blockButton() {
        return get("models/block/button.json");
    }

    @Override
    public @Nullable ModelResource blockButtonInventory() {
        return get("models/block/button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockButtonPressed() {
        return get("models/block/button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockCactus() {
        return get("models/block/cactus.json");
    }

    @Override
    public @Nullable ModelResource blockCake() {
        return get("models/block/cake.json");
    }

    @Override
    public @Nullable ModelResource blockCakeSlice1() {
        return get("models/block/cake_slice1.json");
    }

    @Override
    public @Nullable ModelResource blockCakeSlice2() {
        return get("models/block/cake_slice2.json");
    }

    @Override
    public @Nullable ModelResource blockCakeSlice3() {
        return get("models/block/cake_slice3.json");
    }

    @Override
    public @Nullable ModelResource blockCakeSlice4() {
        return get("models/block/cake_slice4.json");
    }

    @Override
    public @Nullable ModelResource blockCakeSlice5() {
        return get("models/block/cake_slice5.json");
    }

    @Override
    public @Nullable ModelResource blockCakeSlice6() {
        return get("models/block/cake_slice6.json");
    }

    @Override
    public @Nullable ModelResource blockCalcite() {
        return get("models/block/calcite.json");
    }

    @Override
    public @Nullable ModelResource blockCalibratedSculkSensor() {
        return get("models/block/calibrated_sculk_sensor.json");
    }

    @Override
    public @Nullable ModelResource blockCalibratedSculkSensorActive() {
        return get("models/block/calibrated_sculk_sensor_active.json");
    }

    @Override
    public @Nullable ModelResource blockCalibratedSculkSensorInactive() {
        return get("models/block/calibrated_sculk_sensor_inactive.json");
    }

    @Override
    public @Nullable ModelResource blockCampfire() {
        return get("models/block/campfire.json");
    }

    @Override
    public @Nullable ModelResource blockCampfireOff() {
        return get("models/block/campfire_off.json");
    }

    @Override
    public @Nullable ModelResource blockCandleCake() {
        return get("models/block/candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockCandleCakeLit() {
        return get("models/block/candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockCandleFourCandles() {
        return get("models/block/candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockCandleFourCandlesLit() {
        return get("models/block/candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockCandleOneCandle() {
        return get("models/block/candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockCandleOneCandleLit() {
        return get("models/block/candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockCandleThreeCandles() {
        return get("models/block/candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockCandleThreeCandlesLit() {
        return get("models/block/candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockCandleTwoCandles() {
        return get("models/block/candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockCandleTwoCandlesLit() {
        return get("models/block/candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockCarpet() {
        return get("models/block/carpet.json");
    }

    @Override
    public @Nullable ModelResource blockCarrotsStage0() {
        return get("models/block/carrots_stage0.json");
    }

    @Override
    public @Nullable ModelResource blockCarrotsStage1() {
        return get("models/block/carrots_stage1.json");
    }

    @Override
    public @Nullable ModelResource blockCarrotsStage2() {
        return get("models/block/carrots_stage2.json");
    }

    @Override
    public @Nullable ModelResource blockCarrotsStage3() {
        return get("models/block/carrots_stage3.json");
    }

    @Override
    public @Nullable ModelResource blockCartographyTable() {
        return get("models/block/cartography_table.json");
    }

    @Override
    public @Nullable ModelResource blockCarvedPumpkin() {
        return get("models/block/carved_pumpkin.json");
    }

    @Override
    public @Nullable ModelResource blockCauldron() {
        return get("models/block/cauldron.json");
    }

    @Override
    public @Nullable ModelResource blockCaveVines() {
        return get("models/block/cave_vines.json");
    }

    @Override
    public @Nullable ModelResource blockCaveVinesLit() {
        return get("models/block/cave_vines_lit.json");
    }

    @Override
    public @Nullable ModelResource blockCaveVinesPlant() {
        return get("models/block/cave_vines_plant.json");
    }

    @Override
    public @Nullable ModelResource blockCaveVinesPlantLit() {
        return get("models/block/cave_vines_plant_lit.json");
    }

    @Override
    public @Nullable ModelResource blockChain() {
        return get("models/block/chain.json");
    }

    @Override
    public @Nullable ModelResource blockChainCommandBlock() {
        return get("models/block/chain_command_block.json");
    }

    @Override
    public @Nullable ModelResource blockChainCommandBlockConditional() {
        return get("models/block/chain_command_block_conditional.json");
    }

    @Override
    public @Nullable ModelResource blockCherryButton() {
        return get("models/block/cherry_button.json");
    }

    @Override
    public @Nullable ModelResource blockCherryButtonInventory() {
        return get("models/block/cherry_button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockCherryButtonPressed() {
        return get("models/block/cherry_button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockCherryDoorBottomLeft() {
        return get("models/block/cherry_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockCherryDoorBottomLeftOpen() {
        return get("models/block/cherry_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockCherryDoorBottomRight() {
        return get("models/block/cherry_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockCherryDoorBottomRightOpen() {
        return get("models/block/cherry_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockCherryDoorTopLeft() {
        return get("models/block/cherry_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockCherryDoorTopLeftOpen() {
        return get("models/block/cherry_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockCherryDoorTopRight() {
        return get("models/block/cherry_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockCherryDoorTopRightOpen() {
        return get("models/block/cherry_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockCherryFenceGate() {
        return get("models/block/cherry_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource blockCherryFenceGateOpen() {
        return get("models/block/cherry_fence_gate_open.json");
    }

    @Override
    public @Nullable ModelResource blockCherryFenceGateWall() {
        return get("models/block/cherry_fence_gate_wall.json");
    }

    @Override
    public @Nullable ModelResource blockCherryFenceGateWallOpen() {
        return get("models/block/cherry_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable ModelResource blockCherryFenceInventory() {
        return get("models/block/cherry_fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockCherryFencePost() {
        return get("models/block/cherry_fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockCherryFenceSide() {
        return get("models/block/cherry_fence_side.json");
    }

    @Override
    public @Nullable ModelResource blockCherryHangingSign() {
        return get("models/block/cherry_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource blockCherryLeaves() {
        return get("models/block/cherry_leaves.json");
    }

    @Override
    public @Nullable ModelResource blockCherryLog() {
        return get("models/block/cherry_log.json");
    }

    @Override
    public @Nullable ModelResource blockCherryLogX() {
        return get("models/block/cherry_log_x.json");
    }

    @Override
    public @Nullable ModelResource blockCherryLogY() {
        return get("models/block/cherry_log_y.json");
    }

    @Override
    public @Nullable ModelResource blockCherryLogZ() {
        return get("models/block/cherry_log_z.json");
    }

    @Override
    public @Nullable ModelResource blockCherryPlanks() {
        return get("models/block/cherry_planks.json");
    }

    @Override
    public @Nullable ModelResource blockCherryPressurePlate() {
        return get("models/block/cherry_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockCherryPressurePlateDown() {
        return get("models/block/cherry_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockCherrySapling() {
        return get("models/block/cherry_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockCherrySign() {
        return get("models/block/cherry_sign.json");
    }

    @Override
    public @Nullable ModelResource blockCherrySlab() {
        return get("models/block/cherry_slab.json");
    }

    @Override
    public @Nullable ModelResource blockCherrySlabTop() {
        return get("models/block/cherry_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockCherryStairs() {
        return get("models/block/cherry_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockCherryStairsInner() {
        return get("models/block/cherry_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockCherryStairsOuter() {
        return get("models/block/cherry_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockCherryTrapdoorBottom() {
        return get("models/block/cherry_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockCherryTrapdoorOpen() {
        return get("models/block/cherry_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockCherryTrapdoorTop() {
        return get("models/block/cherry_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockCherryWood() {
        return get("models/block/cherry_wood.json");
    }

    @Override
    public @Nullable ModelResource blockChest() {
        return get("models/block/chest.json");
    }

    @Override
    public @Nullable ModelResource blockChippedAnvil() {
        return get("models/block/chipped_anvil.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelf() {
        return get("models/block/chiseled_bookshelf.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelfEmptySlotBottomLeft() {
        return get("models/block/chiseled_bookshelf_empty_slot_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelfEmptySlotBottomMid() {
        return get("models/block/chiseled_bookshelf_empty_slot_bottom_mid.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelfEmptySlotBottomRight() {
        return get("models/block/chiseled_bookshelf_empty_slot_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelfEmptySlotTopLeft() {
        return get("models/block/chiseled_bookshelf_empty_slot_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelfEmptySlotTopMid() {
        return get("models/block/chiseled_bookshelf_empty_slot_top_mid.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelfEmptySlotTopRight() {
        return get("models/block/chiseled_bookshelf_empty_slot_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelfInventory() {
        return get("models/block/chiseled_bookshelf_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelfOccupiedSlotBottomLeft() {
        return get("models/block/chiseled_bookshelf_occupied_slot_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelfOccupiedSlotBottomMid() {
        return get("models/block/chiseled_bookshelf_occupied_slot_bottom_mid.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelfOccupiedSlotBottomRight() {
        return get("models/block/chiseled_bookshelf_occupied_slot_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelfOccupiedSlotTopLeft() {
        return get("models/block/chiseled_bookshelf_occupied_slot_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelfOccupiedSlotTopMid() {
        return get("models/block/chiseled_bookshelf_occupied_slot_top_mid.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledBookshelfOccupiedSlotTopRight() {
        return get("models/block/chiseled_bookshelf_occupied_slot_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledCopper() {
        return get("models/block/chiseled_copper.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledDeepslate() {
        return get("models/block/chiseled_deepslate.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledNetherBricks() {
        return get("models/block/chiseled_nether_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledPolishedBlackstone() {
        return get("models/block/chiseled_polished_blackstone.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledQuartzBlock() {
        return get("models/block/chiseled_quartz_block.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledRedSandstone() {
        return get("models/block/chiseled_red_sandstone.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledSandstone() {
        return get("models/block/chiseled_sandstone.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledStoneBricks() {
        return get("models/block/chiseled_stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledTuff() {
        return get("models/block/chiseled_tuff.json");
    }

    @Override
    public @Nullable ModelResource blockChiseledTuffBricks() {
        return get("models/block/chiseled_tuff_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockChorusFlower() {
        return get("models/block/chorus_flower.json");
    }

    @Override
    public @Nullable ModelResource blockChorusFlowerDead() {
        return get("models/block/chorus_flower_dead.json");
    }

    @Override
    public @Nullable ModelResource blockChorusPlant() {
        return get("models/block/chorus_plant.json");
    }

    @Override
    public @Nullable ModelResource blockChorusPlantNoside() {
        return get("models/block/chorus_plant_noside.json");
    }

    @Override
    public @Nullable ModelResource blockChorusPlantNoside1() {
        return get("models/block/chorus_plant_noside1.json");
    }

    @Override
    public @Nullable ModelResource blockChorusPlantNoside2() {
        return get("models/block/chorus_plant_noside2.json");
    }

    @Override
    public @Nullable ModelResource blockChorusPlantNoside3() {
        return get("models/block/chorus_plant_noside3.json");
    }

    @Override
    public @Nullable ModelResource blockChorusPlantSide() {
        return get("models/block/chorus_plant_side.json");
    }

    @Override
    public @Nullable ModelResource blockClay() {
        return get("models/block/clay.json");
    }

    @Override
    public @Nullable ModelResource blockCoalBlock() {
        return get("models/block/coal_block.json");
    }

    @Override
    public @Nullable ModelResource blockCoalOre() {
        return get("models/block/coal_ore.json");
    }

    @Override
    public @Nullable ModelResource blockCoarseDirt() {
        return get("models/block/coarse_dirt.json");
    }

    @Override
    public @Nullable ModelResource blockCobbledDeepslate() {
        return get("models/block/cobbled_deepslate.json");
    }

    @Override
    public @Nullable ModelResource blockCobbledDeepslateSlab() {
        return get("models/block/cobbled_deepslate_slab.json");
    }

    @Override
    public @Nullable ModelResource blockCobbledDeepslateSlabTop() {
        return get("models/block/cobbled_deepslate_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockCobbledDeepslateStairs() {
        return get("models/block/cobbled_deepslate_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockCobbledDeepslateStairsInner() {
        return get("models/block/cobbled_deepslate_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockCobbledDeepslateStairsOuter() {
        return get("models/block/cobbled_deepslate_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockCobbledDeepslateWallInventory() {
        return get("models/block/cobbled_deepslate_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockCobbledDeepslateWallPost() {
        return get("models/block/cobbled_deepslate_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockCobbledDeepslateWallSide() {
        return get("models/block/cobbled_deepslate_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockCobbledDeepslateWallSideTall() {
        return get("models/block/cobbled_deepslate_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockCobblestone() {
        return get("models/block/cobblestone.json");
    }

    @Override
    public @Nullable ModelResource blockCobblestoneSlab() {
        return get("models/block/cobblestone_slab.json");
    }

    @Override
    public @Nullable ModelResource blockCobblestoneSlabTop() {
        return get("models/block/cobblestone_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockCobblestoneStairs() {
        return get("models/block/cobblestone_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockCobblestoneStairsInner() {
        return get("models/block/cobblestone_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockCobblestoneStairsOuter() {
        return get("models/block/cobblestone_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockCobblestoneWallInventory() {
        return get("models/block/cobblestone_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockCobblestoneWallPost() {
        return get("models/block/cobblestone_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockCobblestoneWallSide() {
        return get("models/block/cobblestone_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockCobblestoneWallSideTall() {
        return get("models/block/cobblestone_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockCobweb() {
        return get("models/block/cobweb.json");
    }

    @Override
    public @Nullable ModelResource blockCocoaStage0() {
        return get("models/block/cocoa_stage0.json");
    }

    @Override
    public @Nullable ModelResource blockCocoaStage1() {
        return get("models/block/cocoa_stage1.json");
    }

    @Override
    public @Nullable ModelResource blockCocoaStage2() {
        return get("models/block/cocoa_stage2.json");
    }

    @Override
    public @Nullable ModelResource blockCommandBlock() {
        return get("models/block/command_block.json");
    }

    @Override
    public @Nullable ModelResource blockCommandBlockConditional() {
        return get("models/block/command_block_conditional.json");
    }

    @Override
    public @Nullable ModelResource blockComparator() {
        return get("models/block/comparator.json");
    }

    @Override
    public @Nullable ModelResource blockComparatorOn() {
        return get("models/block/comparator_on.json");
    }

    @Override
    public @Nullable ModelResource blockComparatorOnSubtract() {
        return get("models/block/comparator_on_subtract.json");
    }

    @Override
    public @Nullable ModelResource blockComparatorSubtract() {
        return get("models/block/comparator_subtract.json");
    }

    @Override
    public @Nullable ModelResource blockComposter() {
        return get("models/block/composter.json");
    }

    @Override
    public @Nullable ModelResource blockComposterContents1() {
        return get("models/block/composter_contents1.json");
    }

    @Override
    public @Nullable ModelResource blockComposterContents2() {
        return get("models/block/composter_contents2.json");
    }

    @Override
    public @Nullable ModelResource blockComposterContents3() {
        return get("models/block/composter_contents3.json");
    }

    @Override
    public @Nullable ModelResource blockComposterContents4() {
        return get("models/block/composter_contents4.json");
    }

    @Override
    public @Nullable ModelResource blockComposterContents5() {
        return get("models/block/composter_contents5.json");
    }

    @Override
    public @Nullable ModelResource blockComposterContents6() {
        return get("models/block/composter_contents6.json");
    }

    @Override
    public @Nullable ModelResource blockComposterContents7() {
        return get("models/block/composter_contents7.json");
    }

    @Override
    public @Nullable ModelResource blockComposterContentsReady() {
        return get("models/block/composter_contents_ready.json");
    }

    @Override
    public @Nullable ModelResource blockConduit() {
        return get("models/block/conduit.json");
    }

    @Override
    public @Nullable ModelResource blockCopperBlock() {
        return get("models/block/copper_block.json");
    }

    @Override
    public @Nullable ModelResource blockCopperBulb() {
        return get("models/block/copper_bulb.json");
    }

    @Override
    public @Nullable ModelResource blockCopperBulbLit() {
        return get("models/block/copper_bulb_lit.json");
    }

    @Override
    public @Nullable ModelResource blockCopperBulbLitPowered() {
        return get("models/block/copper_bulb_lit_powered.json");
    }

    @Override
    public @Nullable ModelResource blockCopperBulbPowered() {
        return get("models/block/copper_bulb_powered.json");
    }

    @Override
    public @Nullable ModelResource blockCopperDoorBottomLeft() {
        return get("models/block/copper_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockCopperDoorBottomLeftOpen() {
        return get("models/block/copper_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockCopperDoorBottomRight() {
        return get("models/block/copper_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockCopperDoorBottomRightOpen() {
        return get("models/block/copper_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockCopperDoorTopLeft() {
        return get("models/block/copper_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockCopperDoorTopLeftOpen() {
        return get("models/block/copper_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockCopperDoorTopRight() {
        return get("models/block/copper_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockCopperDoorTopRightOpen() {
        return get("models/block/copper_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockCopperGrate() {
        return get("models/block/copper_grate.json");
    }

    @Override
    public @Nullable ModelResource blockCopperOre() {
        return get("models/block/copper_ore.json");
    }

    @Override
    public @Nullable ModelResource blockCopperTrapdoorBottom() {
        return get("models/block/copper_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockCopperTrapdoorOpen() {
        return get("models/block/copper_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockCopperTrapdoorTop() {
        return get("models/block/copper_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockCoralFan() {
        return get("models/block/coral_fan.json");
    }

    @Override
    public @Nullable ModelResource blockCoralWallFan() {
        return get("models/block/coral_wall_fan.json");
    }

    @Override
    public @Nullable ModelResource blockCornflower() {
        return get("models/block/cornflower.json");
    }

    @Override
    public @Nullable ModelResource blockCrackedDeepslateBricks() {
        return get("models/block/cracked_deepslate_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockCrackedDeepslateTiles() {
        return get("models/block/cracked_deepslate_tiles.json");
    }

    @Override
    public @Nullable ModelResource blockCrackedNetherBricks() {
        return get("models/block/cracked_nether_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockCrackedPolishedBlackstoneBricks() {
        return get("models/block/cracked_polished_blackstone_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockCrackedStoneBricks() {
        return get("models/block/cracked_stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockCrafter() {
        return get("models/block/crafter.json");
    }

    @Override
    public @Nullable ModelResource blockCrafterCrafting() {
        return get("models/block/crafter_crafting.json");
    }

    @Override
    public @Nullable ModelResource blockCrafterCraftingTriggered() {
        return get("models/block/crafter_crafting_triggered.json");
    }

    @Override
    public @Nullable ModelResource blockCrafterTriggered() {
        return get("models/block/crafter_triggered.json");
    }

    @Override
    public @Nullable ModelResource blockCraftingTable() {
        return get("models/block/crafting_table.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonButton() {
        return get("models/block/crimson_button.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonButtonInventory() {
        return get("models/block/crimson_button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonButtonPressed() {
        return get("models/block/crimson_button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonDoorBottomLeft() {
        return get("models/block/crimson_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonDoorBottomLeftOpen() {
        return get("models/block/crimson_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonDoorBottomRight() {
        return get("models/block/crimson_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonDoorBottomRightOpen() {
        return get("models/block/crimson_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonDoorTopLeft() {
        return get("models/block/crimson_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonDoorTopLeftOpen() {
        return get("models/block/crimson_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonDoorTopRight() {
        return get("models/block/crimson_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonDoorTopRightOpen() {
        return get("models/block/crimson_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonFenceGate() {
        return get("models/block/crimson_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonFenceGateOpen() {
        return get("models/block/crimson_fence_gate_open.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonFenceGateWall() {
        return get("models/block/crimson_fence_gate_wall.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonFenceGateWallOpen() {
        return get("models/block/crimson_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonFenceInventory() {
        return get("models/block/crimson_fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonFencePost() {
        return get("models/block/crimson_fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonFenceSide() {
        return get("models/block/crimson_fence_side.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonFungus() {
        return get("models/block/crimson_fungus.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonHangingSign() {
        return get("models/block/crimson_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonHyphae() {
        return get("models/block/crimson_hyphae.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonNylium() {
        return get("models/block/crimson_nylium.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonPlanks() {
        return get("models/block/crimson_planks.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonPressurePlate() {
        return get("models/block/crimson_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonPressurePlateDown() {
        return get("models/block/crimson_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonRoots() {
        return get("models/block/crimson_roots.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonSign() {
        return get("models/block/crimson_sign.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonSlab() {
        return get("models/block/crimson_slab.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonSlabTop() {
        return get("models/block/crimson_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonStairs() {
        return get("models/block/crimson_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonStairsInner() {
        return get("models/block/crimson_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonStairsOuter() {
        return get("models/block/crimson_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonStem() {
        return get("models/block/crimson_stem.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonTrapdoorBottom() {
        return get("models/block/crimson_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonTrapdoorOpen() {
        return get("models/block/crimson_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockCrimsonTrapdoorTop() {
        return get("models/block/crimson_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockCrop() {
        return get("models/block/crop.json");
    }

    @Override
    public @Nullable ModelResource blockCross() {
        return get("models/block/cross.json");
    }

    @Override
    public @Nullable ModelResource blockCryingObsidian() {
        return get("models/block/crying_obsidian.json");
    }

    @Override
    public @Nullable ModelResource blockCube() {
        return get("models/block/cube.json");
    }

    @Override
    public @Nullable ModelResource blockCubeAll() {
        return get("models/block/cube_all.json");
    }

    @Override
    public @Nullable ModelResource blockCubeAllInnerFaces() {
        return get("models/block/cube_all_inner_faces.json");
    }

    @Override
    public @Nullable ModelResource blockCubeBottomTop() {
        return get("models/block/cube_bottom_top.json");
    }

    @Override
    public @Nullable ModelResource blockCubeBottomTopInnerFaces() {
        return get("models/block/cube_bottom_top_inner_faces.json");
    }

    @Override
    public @Nullable ModelResource blockCubeColumn() {
        return get("models/block/cube_column.json");
    }

    @Override
    public @Nullable ModelResource blockCubeColumnHorizontal() {
        return get("models/block/cube_column_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockCubeColumnMirrored() {
        return get("models/block/cube_column_mirrored.json");
    }

    @Override
    public @Nullable ModelResource blockCubeColumnUvLockedX() {
        return get("models/block/cube_column_uv_locked_x.json");
    }

    @Override
    public @Nullable ModelResource blockCubeColumnUvLockedY() {
        return get("models/block/cube_column_uv_locked_y.json");
    }

    @Override
    public @Nullable ModelResource blockCubeColumnUvLockedZ() {
        return get("models/block/cube_column_uv_locked_z.json");
    }

    @Override
    public @Nullable ModelResource blockCubeDirectional() {
        return get("models/block/cube_directional.json");
    }

    @Override
    public @Nullable ModelResource blockCubeMirrored() {
        return get("models/block/cube_mirrored.json");
    }

    @Override
    public @Nullable ModelResource blockCubeMirroredAll() {
        return get("models/block/cube_mirrored_all.json");
    }

    @Override
    public @Nullable ModelResource blockCubeNorthWestMirrored() {
        return get("models/block/cube_north_west_mirrored.json");
    }

    @Override
    public @Nullable ModelResource blockCubeNorthWestMirroredAll() {
        return get("models/block/cube_north_west_mirrored_all.json");
    }

    @Override
    public @Nullable ModelResource blockCubeTop() {
        return get("models/block/cube_top.json");
    }

    @Override
    public @Nullable ModelResource blockCustomFenceInventory() {
        return get("models/block/custom_fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockCustomFencePost() {
        return get("models/block/custom_fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockCustomFenceSideEast() {
        return get("models/block/custom_fence_side_east.json");
    }

    @Override
    public @Nullable ModelResource blockCustomFenceSideNorth() {
        return get("models/block/custom_fence_side_north.json");
    }

    @Override
    public @Nullable ModelResource blockCustomFenceSideSouth() {
        return get("models/block/custom_fence_side_south.json");
    }

    @Override
    public @Nullable ModelResource blockCustomFenceSideWest() {
        return get("models/block/custom_fence_side_west.json");
    }

    @Override
    public @Nullable ModelResource blockCutCopper() {
        return get("models/block/cut_copper.json");
    }

    @Override
    public @Nullable ModelResource blockCutCopperSlab() {
        return get("models/block/cut_copper_slab.json");
    }

    @Override
    public @Nullable ModelResource blockCutCopperSlabTop() {
        return get("models/block/cut_copper_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockCutCopperStairs() {
        return get("models/block/cut_copper_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockCutCopperStairsInner() {
        return get("models/block/cut_copper_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockCutCopperStairsOuter() {
        return get("models/block/cut_copper_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockCutRedSandstone() {
        return get("models/block/cut_red_sandstone.json");
    }

    @Override
    public @Nullable ModelResource blockCutRedSandstoneSlab() {
        return get("models/block/cut_red_sandstone_slab.json");
    }

    @Override
    public @Nullable ModelResource blockCutRedSandstoneSlabTop() {
        return get("models/block/cut_red_sandstone_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockCutSandstone() {
        return get("models/block/cut_sandstone.json");
    }

    @Override
    public @Nullable ModelResource blockCutSandstoneSlab() {
        return get("models/block/cut_sandstone_slab.json");
    }

    @Override
    public @Nullable ModelResource blockCutSandstoneSlabTop() {
        return get("models/block/cut_sandstone_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockCyanCandleCake() {
        return get("models/block/cyan_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockCyanCandleCakeLit() {
        return get("models/block/cyan_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockCyanCandleFourCandles() {
        return get("models/block/cyan_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockCyanCandleFourCandlesLit() {
        return get("models/block/cyan_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockCyanCandleOneCandle() {
        return get("models/block/cyan_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockCyanCandleOneCandleLit() {
        return get("models/block/cyan_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockCyanCandleThreeCandles() {
        return get("models/block/cyan_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockCyanCandleThreeCandlesLit() {
        return get("models/block/cyan_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockCyanCandleTwoCandles() {
        return get("models/block/cyan_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockCyanCandleTwoCandlesLit() {
        return get("models/block/cyan_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockCyanCarpet() {
        return get("models/block/cyan_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockCyanConcrete() {
        return get("models/block/cyan_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockCyanConcretePowder() {
        return get("models/block/cyan_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockCyanGlazedTerracotta() {
        return get("models/block/cyan_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockCyanShulkerBox() {
        return get("models/block/cyan_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockCyanStainedGlass() {
        return get("models/block/cyan_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockCyanStainedGlassPaneNoside() {
        return get("models/block/cyan_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockCyanStainedGlassPaneNosideAlt() {
        return get("models/block/cyan_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockCyanStainedGlassPanePost() {
        return get("models/block/cyan_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockCyanStainedGlassPaneSide() {
        return get("models/block/cyan_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockCyanStainedGlassPaneSideAlt() {
        return get("models/block/cyan_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockCyanTerracotta() {
        return get("models/block/cyan_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockCyanWool() {
        return get("models/block/cyan_wool.json");
    }

    @Override
    public @Nullable ModelResource blockDamagedAnvil() {
        return get("models/block/damaged_anvil.json");
    }

    @Override
    public @Nullable ModelResource blockDandelion() {
        return get("models/block/dandelion.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakButton() {
        return get("models/block/dark_oak_button.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakButtonInventory() {
        return get("models/block/dark_oak_button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakButtonPressed() {
        return get("models/block/dark_oak_button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakDoorBottomLeft() {
        return get("models/block/dark_oak_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakDoorBottomLeftOpen() {
        return get("models/block/dark_oak_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakDoorBottomRight() {
        return get("models/block/dark_oak_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakDoorBottomRightOpen() {
        return get("models/block/dark_oak_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakDoorTopLeft() {
        return get("models/block/dark_oak_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakDoorTopLeftOpen() {
        return get("models/block/dark_oak_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakDoorTopRight() {
        return get("models/block/dark_oak_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakDoorTopRightOpen() {
        return get("models/block/dark_oak_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakFenceGate() {
        return get("models/block/dark_oak_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakFenceGateOpen() {
        return get("models/block/dark_oak_fence_gate_open.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakFenceGateWall() {
        return get("models/block/dark_oak_fence_gate_wall.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakFenceGateWallOpen() {
        return get("models/block/dark_oak_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakFenceInventory() {
        return get("models/block/dark_oak_fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakFencePost() {
        return get("models/block/dark_oak_fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakFenceSide() {
        return get("models/block/dark_oak_fence_side.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakHangingSign() {
        return get("models/block/dark_oak_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakLeaves() {
        return get("models/block/dark_oak_leaves.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakLog() {
        return get("models/block/dark_oak_log.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakLogHorizontal() {
        return get("models/block/dark_oak_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakPlanks() {
        return get("models/block/dark_oak_planks.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakPressurePlate() {
        return get("models/block/dark_oak_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakPressurePlateDown() {
        return get("models/block/dark_oak_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakSapling() {
        return get("models/block/dark_oak_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakSign() {
        return get("models/block/dark_oak_sign.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakSlab() {
        return get("models/block/dark_oak_slab.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakSlabTop() {
        return get("models/block/dark_oak_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakStairs() {
        return get("models/block/dark_oak_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakStairsInner() {
        return get("models/block/dark_oak_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakStairsOuter() {
        return get("models/block/dark_oak_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakTrapdoorBottom() {
        return get("models/block/dark_oak_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakTrapdoorOpen() {
        return get("models/block/dark_oak_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakTrapdoorTop() {
        return get("models/block/dark_oak_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockDarkOakWood() {
        return get("models/block/dark_oak_wood.json");
    }

    @Override
    public @Nullable ModelResource blockDarkPrismarine() {
        return get("models/block/dark_prismarine.json");
    }

    @Override
    public @Nullable ModelResource blockDarkPrismarineSlab() {
        return get("models/block/dark_prismarine_slab.json");
    }

    @Override
    public @Nullable ModelResource blockDarkPrismarineSlabTop() {
        return get("models/block/dark_prismarine_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockDarkPrismarineStairs() {
        return get("models/block/dark_prismarine_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockDarkPrismarineStairsInner() {
        return get("models/block/dark_prismarine_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockDarkPrismarineStairsOuter() {
        return get("models/block/dark_prismarine_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockDaylightDetector() {
        return get("models/block/daylight_detector.json");
    }

    @Override
    public @Nullable ModelResource blockDaylightDetectorInverted() {
        return get("models/block/daylight_detector_inverted.json");
    }

    @Override
    public @Nullable ModelResource blockDeadBrainCoral() {
        return get("models/block/dead_brain_coral.json");
    }

    @Override
    public @Nullable ModelResource blockDeadBrainCoralBlock() {
        return get("models/block/dead_brain_coral_block.json");
    }

    @Override
    public @Nullable ModelResource blockDeadBrainCoralFan() {
        return get("models/block/dead_brain_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource blockDeadBrainCoralWallFan() {
        return get("models/block/dead_brain_coral_wall_fan.json");
    }

    @Override
    public @Nullable ModelResource blockDeadBubbleCoral() {
        return get("models/block/dead_bubble_coral.json");
    }

    @Override
    public @Nullable ModelResource blockDeadBubbleCoralBlock() {
        return get("models/block/dead_bubble_coral_block.json");
    }

    @Override
    public @Nullable ModelResource blockDeadBubbleCoralFan() {
        return get("models/block/dead_bubble_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource blockDeadBubbleCoralWallFan() {
        return get("models/block/dead_bubble_coral_wall_fan.json");
    }

    @Override
    public @Nullable ModelResource blockDeadBush() {
        return get("models/block/dead_bush.json");
    }

    @Override
    public @Nullable ModelResource blockDeadFireCoral() {
        return get("models/block/dead_fire_coral.json");
    }

    @Override
    public @Nullable ModelResource blockDeadFireCoralBlock() {
        return get("models/block/dead_fire_coral_block.json");
    }

    @Override
    public @Nullable ModelResource blockDeadFireCoralFan() {
        return get("models/block/dead_fire_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource blockDeadFireCoralWallFan() {
        return get("models/block/dead_fire_coral_wall_fan.json");
    }

    @Override
    public @Nullable ModelResource blockDeadHornCoral() {
        return get("models/block/dead_horn_coral.json");
    }

    @Override
    public @Nullable ModelResource blockDeadHornCoralBlock() {
        return get("models/block/dead_horn_coral_block.json");
    }

    @Override
    public @Nullable ModelResource blockDeadHornCoralFan() {
        return get("models/block/dead_horn_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource blockDeadHornCoralWallFan() {
        return get("models/block/dead_horn_coral_wall_fan.json");
    }

    @Override
    public @Nullable ModelResource blockDeadSeaPickle() {
        return get("models/block/dead_sea_pickle.json");
    }

    @Override
    public @Nullable ModelResource blockDeadTubeCoral() {
        return get("models/block/dead_tube_coral.json");
    }

    @Override
    public @Nullable ModelResource blockDeadTubeCoralBlock() {
        return get("models/block/dead_tube_coral_block.json");
    }

    @Override
    public @Nullable ModelResource blockDeadTubeCoralFan() {
        return get("models/block/dead_tube_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource blockDeadTubeCoralWallFan() {
        return get("models/block/dead_tube_coral_wall_fan.json");
    }

    @Override
    public @Nullable ModelResource blockDecoratedPot() {
        return get("models/block/decorated_pot.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslate() {
        return get("models/block/deepslate.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateBrickSlab() {
        return get("models/block/deepslate_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateBrickSlabTop() {
        return get("models/block/deepslate_brick_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateBrickStairs() {
        return get("models/block/deepslate_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateBrickStairsInner() {
        return get("models/block/deepslate_brick_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateBrickStairsOuter() {
        return get("models/block/deepslate_brick_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateBrickWallInventory() {
        return get("models/block/deepslate_brick_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateBrickWallPost() {
        return get("models/block/deepslate_brick_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateBrickWallSide() {
        return get("models/block/deepslate_brick_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateBrickWallSideTall() {
        return get("models/block/deepslate_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateBricks() {
        return get("models/block/deepslate_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateCoalOre() {
        return get("models/block/deepslate_coal_ore.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateCopperOre() {
        return get("models/block/deepslate_copper_ore.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateDiamondOre() {
        return get("models/block/deepslate_diamond_ore.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateEmeraldOre() {
        return get("models/block/deepslate_emerald_ore.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateGoldOre() {
        return get("models/block/deepslate_gold_ore.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateIronOre() {
        return get("models/block/deepslate_iron_ore.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateLapisOre() {
        return get("models/block/deepslate_lapis_ore.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateMirrored() {
        return get("models/block/deepslate_mirrored.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateRedstoneOre() {
        return get("models/block/deepslate_redstone_ore.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateTileSlab() {
        return get("models/block/deepslate_tile_slab.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateTileSlabTop() {
        return get("models/block/deepslate_tile_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateTileStairs() {
        return get("models/block/deepslate_tile_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateTileStairsInner() {
        return get("models/block/deepslate_tile_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateTileStairsOuter() {
        return get("models/block/deepslate_tile_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateTileWallInventory() {
        return get("models/block/deepslate_tile_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateTileWallPost() {
        return get("models/block/deepslate_tile_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateTileWallSide() {
        return get("models/block/deepslate_tile_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateTileWallSideTall() {
        return get("models/block/deepslate_tile_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockDeepslateTiles() {
        return get("models/block/deepslate_tiles.json");
    }

    @Override
    public @Nullable ModelResource blockDetectorRail() {
        return get("models/block/detector_rail.json");
    }

    @Override
    public @Nullable ModelResource blockDetectorRailOn() {
        return get("models/block/detector_rail_on.json");
    }

    @Override
    public @Nullable ModelResource blockDetectorRailOnRaisedNe() {
        return get("models/block/detector_rail_on_raised_ne.json");
    }

    @Override
    public @Nullable ModelResource blockDetectorRailOnRaisedSw() {
        return get("models/block/detector_rail_on_raised_sw.json");
    }

    @Override
    public @Nullable ModelResource blockDetectorRailRaisedNe() {
        return get("models/block/detector_rail_raised_ne.json");
    }

    @Override
    public @Nullable ModelResource blockDetectorRailRaisedSw() {
        return get("models/block/detector_rail_raised_sw.json");
    }

    @Override
    public @Nullable ModelResource blockDiamondBlock() {
        return get("models/block/diamond_block.json");
    }

    @Override
    public @Nullable ModelResource blockDiamondOre() {
        return get("models/block/diamond_ore.json");
    }

    @Override
    public @Nullable ModelResource blockDiorite() {
        return get("models/block/diorite.json");
    }

    @Override
    public @Nullable ModelResource blockDioriteSlab() {
        return get("models/block/diorite_slab.json");
    }

    @Override
    public @Nullable ModelResource blockDioriteSlabTop() {
        return get("models/block/diorite_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockDioriteStairs() {
        return get("models/block/diorite_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockDioriteStairsInner() {
        return get("models/block/diorite_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockDioriteStairsOuter() {
        return get("models/block/diorite_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockDioriteWallInventory() {
        return get("models/block/diorite_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockDioriteWallPost() {
        return get("models/block/diorite_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockDioriteWallSide() {
        return get("models/block/diorite_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockDioriteWallSideTall() {
        return get("models/block/diorite_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockDirt() {
        return get("models/block/dirt.json");
    }

    @Override
    public @Nullable ModelResource blockDirtPath() {
        return get("models/block/dirt_path.json");
    }

    @Override
    public @Nullable ModelResource blockDispenser() {
        return get("models/block/dispenser.json");
    }

    @Override
    public @Nullable ModelResource blockDispenserVertical() {
        return get("models/block/dispenser_vertical.json");
    }

    @Override
    public @Nullable ModelResource blockDoorBottomLeft() {
        return get("models/block/door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockDoorBottomLeftOpen() {
        return get("models/block/door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockDoorBottomRight() {
        return get("models/block/door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockDoorBottomRightOpen() {
        return get("models/block/door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockDoorTopLeft() {
        return get("models/block/door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockDoorTopLeftOpen() {
        return get("models/block/door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockDoorTopRight() {
        return get("models/block/door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockDoorTopRightOpen() {
        return get("models/block/door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockDragonEgg() {
        return get("models/block/dragon_egg.json");
    }

    @Override
    public @Nullable ModelResource blockDriedKelpBlock() {
        return get("models/block/dried_kelp_block.json");
    }

    @Override
    public @Nullable ModelResource blockDripstoneBlock() {
        return get("models/block/dripstone_block.json");
    }

    @Override
    public @Nullable ModelResource blockDropper() {
        return get("models/block/dropper.json");
    }

    @Override
    public @Nullable ModelResource blockDropperVertical() {
        return get("models/block/dropper_vertical.json");
    }

    @Override
    public @Nullable ModelResource blockEmeraldBlock() {
        return get("models/block/emerald_block.json");
    }

    @Override
    public @Nullable ModelResource blockEmeraldOre() {
        return get("models/block/emerald_ore.json");
    }

    @Override
    public @Nullable ModelResource blockEnchantingTable() {
        return get("models/block/enchanting_table.json");
    }

    @Override
    public @Nullable ModelResource blockEndPortal() {
        return get("models/block/end_portal.json");
    }

    @Override
    public @Nullable ModelResource blockEndPortalFrame() {
        return get("models/block/end_portal_frame.json");
    }

    @Override
    public @Nullable ModelResource blockEndPortalFrameFilled() {
        return get("models/block/end_portal_frame_filled.json");
    }

    @Override
    public @Nullable ModelResource blockEndRod() {
        return get("models/block/end_rod.json");
    }

    @Override
    public @Nullable ModelResource blockEndStone() {
        return get("models/block/end_stone.json");
    }

    @Override
    public @Nullable ModelResource blockEndStoneBrickSlab() {
        return get("models/block/end_stone_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource blockEndStoneBrickSlabTop() {
        return get("models/block/end_stone_brick_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockEndStoneBrickStairs() {
        return get("models/block/end_stone_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockEndStoneBrickStairsInner() {
        return get("models/block/end_stone_brick_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockEndStoneBrickStairsOuter() {
        return get("models/block/end_stone_brick_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockEndStoneBrickWallInventory() {
        return get("models/block/end_stone_brick_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockEndStoneBrickWallPost() {
        return get("models/block/end_stone_brick_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockEndStoneBrickWallSide() {
        return get("models/block/end_stone_brick_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockEndStoneBrickWallSideTall() {
        return get("models/block/end_stone_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockEndStoneBricks() {
        return get("models/block/end_stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockEnderChest() {
        return get("models/block/ender_chest.json");
    }

    @Override
    public @Nullable ModelResource blockExposedChiseledCopper() {
        return get("models/block/exposed_chiseled_copper.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopper() {
        return get("models/block/exposed_copper.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperBulb() {
        return get("models/block/exposed_copper_bulb.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperBulbLit() {
        return get("models/block/exposed_copper_bulb_lit.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperBulbLitPowered() {
        return get("models/block/exposed_copper_bulb_lit_powered.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperBulbPowered() {
        return get("models/block/exposed_copper_bulb_powered.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperDoorBottomLeft() {
        return get("models/block/exposed_copper_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperDoorBottomLeftOpen() {
        return get("models/block/exposed_copper_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperDoorBottomRight() {
        return get("models/block/exposed_copper_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperDoorBottomRightOpen() {
        return get("models/block/exposed_copper_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperDoorTopLeft() {
        return get("models/block/exposed_copper_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperDoorTopLeftOpen() {
        return get("models/block/exposed_copper_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperDoorTopRight() {
        return get("models/block/exposed_copper_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperDoorTopRightOpen() {
        return get("models/block/exposed_copper_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperGrate() {
        return get("models/block/exposed_copper_grate.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperTrapdoorBottom() {
        return get("models/block/exposed_copper_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperTrapdoorOpen() {
        return get("models/block/exposed_copper_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCopperTrapdoorTop() {
        return get("models/block/exposed_copper_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCutCopper() {
        return get("models/block/exposed_cut_copper.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCutCopperSlab() {
        return get("models/block/exposed_cut_copper_slab.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCutCopperSlabTop() {
        return get("models/block/exposed_cut_copper_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCutCopperStairs() {
        return get("models/block/exposed_cut_copper_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCutCopperStairsInner() {
        return get("models/block/exposed_cut_copper_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockExposedCutCopperStairsOuter() {
        return get("models/block/exposed_cut_copper_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockFarmland() {
        return get("models/block/farmland.json");
    }

    @Override
    public @Nullable ModelResource blockFarmlandMoist() {
        return get("models/block/farmland_moist.json");
    }

    @Override
    public @Nullable ModelResource blockFenceInventory() {
        return get("models/block/fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockFencePost() {
        return get("models/block/fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockFenceSide() {
        return get("models/block/fence_side.json");
    }

    @Override
    public @Nullable ModelResource blockFern() {
        return get("models/block/fern.json");
    }

    @Override
    public @Nullable ModelResource blockFireCoral() {
        return get("models/block/fire_coral.json");
    }

    @Override
    public @Nullable ModelResource blockFireCoralBlock() {
        return get("models/block/fire_coral_block.json");
    }

    @Override
    public @Nullable ModelResource blockFireCoralFan() {
        return get("models/block/fire_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource blockFireCoralWallFan() {
        return get("models/block/fire_coral_wall_fan.json");
    }

    @Override
    public @Nullable ModelResource blockFireFloor0() {
        return get("models/block/fire_floor0.json");
    }

    @Override
    public @Nullable ModelResource blockFireFloor1() {
        return get("models/block/fire_floor1.json");
    }

    @Override
    public @Nullable ModelResource blockFireSide0() {
        return get("models/block/fire_side0.json");
    }

    @Override
    public @Nullable ModelResource blockFireSide1() {
        return get("models/block/fire_side1.json");
    }

    @Override
    public @Nullable ModelResource blockFireSideAlt0() {
        return get("models/block/fire_side_alt0.json");
    }

    @Override
    public @Nullable ModelResource blockFireSideAlt1() {
        return get("models/block/fire_side_alt1.json");
    }

    @Override
    public @Nullable ModelResource blockFireUp0() {
        return get("models/block/fire_up0.json");
    }

    @Override
    public @Nullable ModelResource blockFireUp1() {
        return get("models/block/fire_up1.json");
    }

    @Override
    public @Nullable ModelResource blockFireUpAlt0() {
        return get("models/block/fire_up_alt0.json");
    }

    @Override
    public @Nullable ModelResource blockFireUpAlt1() {
        return get("models/block/fire_up_alt1.json");
    }

    @Override
    public @Nullable ModelResource blockFletchingTable() {
        return get("models/block/fletching_table.json");
    }

    @Override
    public @Nullable ModelResource blockFlowerPot() {
        return get("models/block/flower_pot.json");
    }

    @Override
    public @Nullable ModelResource blockFlowerPotCross() {
        return get("models/block/flower_pot_cross.json");
    }

    @Override
    public @Nullable ModelResource blockFlowerbed1() {
        return get("models/block/flowerbed_1.json");
    }

    @Override
    public @Nullable ModelResource blockFlowerbed2() {
        return get("models/block/flowerbed_2.json");
    }

    @Override
    public @Nullable ModelResource blockFlowerbed3() {
        return get("models/block/flowerbed_3.json");
    }

    @Override
    public @Nullable ModelResource blockFlowerbed4() {
        return get("models/block/flowerbed_4.json");
    }

    @Override
    public @Nullable ModelResource blockFloweringAzalea() {
        return get("models/block/flowering_azalea.json");
    }

    @Override
    public @Nullable ModelResource blockFloweringAzaleaLeaves() {
        return get("models/block/flowering_azalea_leaves.json");
    }

    @Override
    public @Nullable ModelResource blockFourDeadSeaPickles() {
        return get("models/block/four_dead_sea_pickles.json");
    }

    @Override
    public @Nullable ModelResource blockFourSeaPickles() {
        return get("models/block/four_sea_pickles.json");
    }

    @Override
    public @Nullable ModelResource blockFourSlightlyCrackedTurtleEggs() {
        return get("models/block/four_slightly_cracked_turtle_eggs.json");
    }

    @Override
    public @Nullable ModelResource blockFourTurtleEggs() {
        return get("models/block/four_turtle_eggs.json");
    }

    @Override
    public @Nullable ModelResource blockFourVeryCrackedTurtleEggs() {
        return get("models/block/four_very_cracked_turtle_eggs.json");
    }

    @Override
    public @Nullable ModelResource blockFrogspawn() {
        return get("models/block/frogspawn.json");
    }

    @Override
    public @Nullable ModelResource blockFrostedIce0() {
        return get("models/block/frosted_ice_0.json");
    }

    @Override
    public @Nullable ModelResource blockFrostedIce1() {
        return get("models/block/frosted_ice_1.json");
    }

    @Override
    public @Nullable ModelResource blockFrostedIce2() {
        return get("models/block/frosted_ice_2.json");
    }

    @Override
    public @Nullable ModelResource blockFrostedIce3() {
        return get("models/block/frosted_ice_3.json");
    }

    @Override
    public @Nullable ModelResource blockFurnace() {
        return get("models/block/furnace.json");
    }

    @Override
    public @Nullable ModelResource blockFurnaceOn() {
        return get("models/block/furnace_on.json");
    }

    @Override
    public @Nullable ModelResource blockGildedBlackstone() {
        return get("models/block/gilded_blackstone.json");
    }

    @Override
    public @Nullable ModelResource blockGlass() {
        return get("models/block/glass.json");
    }

    @Override
    public @Nullable ModelResource blockGlassPaneNoside() {
        return get("models/block/glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockGlassPaneNosideAlt() {
        return get("models/block/glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockGlassPanePost() {
        return get("models/block/glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockGlassPaneSide() {
        return get("models/block/glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockGlassPaneSideAlt() {
        return get("models/block/glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockGlowItemFrame() {
        return get("models/block/glow_item_frame.json");
    }

    @Override
    public @Nullable ModelResource blockGlowItemFrameMap() {
        return get("models/block/glow_item_frame_map.json");
    }

    @Override
    public @Nullable ModelResource blockGlowLichen() {
        return get("models/block/glow_lichen.json");
    }

    @Override
    public @Nullable ModelResource blockGlowstone() {
        return get("models/block/glowstone.json");
    }

    @Override
    public @Nullable ModelResource blockGoldBlock() {
        return get("models/block/gold_block.json");
    }

    @Override
    public @Nullable ModelResource blockGoldOre() {
        return get("models/block/gold_ore.json");
    }

    @Override
    public @Nullable ModelResource blockGranite() {
        return get("models/block/granite.json");
    }

    @Override
    public @Nullable ModelResource blockGraniteSlab() {
        return get("models/block/granite_slab.json");
    }

    @Override
    public @Nullable ModelResource blockGraniteSlabTop() {
        return get("models/block/granite_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockGraniteStairs() {
        return get("models/block/granite_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockGraniteStairsInner() {
        return get("models/block/granite_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockGraniteStairsOuter() {
        return get("models/block/granite_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockGraniteWallInventory() {
        return get("models/block/granite_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockGraniteWallPost() {
        return get("models/block/granite_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockGraniteWallSide() {
        return get("models/block/granite_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockGraniteWallSideTall() {
        return get("models/block/granite_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockGrassBlock() {
        return get("models/block/grass_block.json");
    }

    @Override
    public @Nullable ModelResource blockGrassBlockSnow() {
        return get("models/block/grass_block_snow.json");
    }

    @Override
    public @Nullable ModelResource blockGravel() {
        return get("models/block/gravel.json");
    }

    @Override
    public @Nullable ModelResource blockGrayCandleCake() {
        return get("models/block/gray_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockGrayCandleCakeLit() {
        return get("models/block/gray_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockGrayCandleFourCandles() {
        return get("models/block/gray_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockGrayCandleFourCandlesLit() {
        return get("models/block/gray_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockGrayCandleOneCandle() {
        return get("models/block/gray_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockGrayCandleOneCandleLit() {
        return get("models/block/gray_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockGrayCandleThreeCandles() {
        return get("models/block/gray_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockGrayCandleThreeCandlesLit() {
        return get("models/block/gray_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockGrayCandleTwoCandles() {
        return get("models/block/gray_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockGrayCandleTwoCandlesLit() {
        return get("models/block/gray_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockGrayCarpet() {
        return get("models/block/gray_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockGrayConcrete() {
        return get("models/block/gray_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockGrayConcretePowder() {
        return get("models/block/gray_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockGrayGlazedTerracotta() {
        return get("models/block/gray_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockGrayShulkerBox() {
        return get("models/block/gray_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockGrayStainedGlass() {
        return get("models/block/gray_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockGrayStainedGlassPaneNoside() {
        return get("models/block/gray_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockGrayStainedGlassPaneNosideAlt() {
        return get("models/block/gray_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockGrayStainedGlassPanePost() {
        return get("models/block/gray_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockGrayStainedGlassPaneSide() {
        return get("models/block/gray_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockGrayStainedGlassPaneSideAlt() {
        return get("models/block/gray_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockGrayTerracotta() {
        return get("models/block/gray_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockGrayWool() {
        return get("models/block/gray_wool.json");
    }

    @Override
    public @Nullable ModelResource blockGreenCandleCake() {
        return get("models/block/green_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockGreenCandleCakeLit() {
        return get("models/block/green_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockGreenCandleFourCandles() {
        return get("models/block/green_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockGreenCandleFourCandlesLit() {
        return get("models/block/green_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockGreenCandleOneCandle() {
        return get("models/block/green_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockGreenCandleOneCandleLit() {
        return get("models/block/green_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockGreenCandleThreeCandles() {
        return get("models/block/green_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockGreenCandleThreeCandlesLit() {
        return get("models/block/green_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockGreenCandleTwoCandles() {
        return get("models/block/green_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockGreenCandleTwoCandlesLit() {
        return get("models/block/green_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockGreenCarpet() {
        return get("models/block/green_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockGreenConcrete() {
        return get("models/block/green_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockGreenConcretePowder() {
        return get("models/block/green_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockGreenGlazedTerracotta() {
        return get("models/block/green_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockGreenShulkerBox() {
        return get("models/block/green_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockGreenStainedGlass() {
        return get("models/block/green_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockGreenStainedGlassPaneNoside() {
        return get("models/block/green_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockGreenStainedGlassPaneNosideAlt() {
        return get("models/block/green_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockGreenStainedGlassPanePost() {
        return get("models/block/green_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockGreenStainedGlassPaneSide() {
        return get("models/block/green_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockGreenStainedGlassPaneSideAlt() {
        return get("models/block/green_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockGreenTerracotta() {
        return get("models/block/green_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockGreenWool() {
        return get("models/block/green_wool.json");
    }

    @Override
    public @Nullable ModelResource blockGrindstone() {
        return get("models/block/grindstone.json");
    }

    @Override
    public @Nullable ModelResource blockHangingRoots() {
        return get("models/block/hanging_roots.json");
    }

    @Override
    public @Nullable ModelResource blockHayBlock() {
        return get("models/block/hay_block.json");
    }

    @Override
    public @Nullable ModelResource blockHayBlockHorizontal() {
        return get("models/block/hay_block_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockHeavyCore() {
        return get("models/block/heavy_core.json");
    }

    @Override
    public @Nullable ModelResource blockHeavyWeightedPressurePlate() {
        return get("models/block/heavy_weighted_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockHeavyWeightedPressurePlateDown() {
        return get("models/block/heavy_weighted_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockHoneyBlock() {
        return get("models/block/honey_block.json");
    }

    @Override
    public @Nullable ModelResource blockHoneycombBlock() {
        return get("models/block/honeycomb_block.json");
    }

    @Override
    public @Nullable ModelResource blockHopper() {
        return get("models/block/hopper.json");
    }

    @Override
    public @Nullable ModelResource blockHopperSide() {
        return get("models/block/hopper_side.json");
    }

    @Override
    public @Nullable ModelResource blockHornCoral() {
        return get("models/block/horn_coral.json");
    }

    @Override
    public @Nullable ModelResource blockHornCoralBlock() {
        return get("models/block/horn_coral_block.json");
    }

    @Override
    public @Nullable ModelResource blockHornCoralFan() {
        return get("models/block/horn_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource blockHornCoralWallFan() {
        return get("models/block/horn_coral_wall_fan.json");
    }

    @Override
    public @Nullable ModelResource blockIce() {
        return get("models/block/ice.json");
    }

    @Override
    public @Nullable ModelResource blockInnerStairs() {
        return get("models/block/inner_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockIronBarsCap() {
        return get("models/block/iron_bars_cap.json");
    }

    @Override
    public @Nullable ModelResource blockIronBarsCapAlt() {
        return get("models/block/iron_bars_cap_alt.json");
    }

    @Override
    public @Nullable ModelResource blockIronBarsPost() {
        return get("models/block/iron_bars_post.json");
    }

    @Override
    public @Nullable ModelResource blockIronBarsPostEnds() {
        return get("models/block/iron_bars_post_ends.json");
    }

    @Override
    public @Nullable ModelResource blockIronBarsSide() {
        return get("models/block/iron_bars_side.json");
    }

    @Override
    public @Nullable ModelResource blockIronBarsSideAlt() {
        return get("models/block/iron_bars_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockIronBlock() {
        return get("models/block/iron_block.json");
    }

    @Override
    public @Nullable ModelResource blockIronDoorBottomLeft() {
        return get("models/block/iron_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockIronDoorBottomLeftOpen() {
        return get("models/block/iron_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockIronDoorBottomRight() {
        return get("models/block/iron_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockIronDoorBottomRightOpen() {
        return get("models/block/iron_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockIronDoorTopLeft() {
        return get("models/block/iron_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockIronDoorTopLeftOpen() {
        return get("models/block/iron_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockIronDoorTopRight() {
        return get("models/block/iron_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockIronDoorTopRightOpen() {
        return get("models/block/iron_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockIronOre() {
        return get("models/block/iron_ore.json");
    }

    @Override
    public @Nullable ModelResource blockIronTrapdoorBottom() {
        return get("models/block/iron_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockIronTrapdoorOpen() {
        return get("models/block/iron_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockIronTrapdoorTop() {
        return get("models/block/iron_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockItemFrame() {
        return get("models/block/item_frame.json");
    }

    @Override
    public @Nullable ModelResource blockItemFrameMap() {
        return get("models/block/item_frame_map.json");
    }

    @Override
    public @Nullable ModelResource blockJackOLantern() {
        return get("models/block/jack_o_lantern.json");
    }

    @Override
    public @Nullable ModelResource blockJigsaw() {
        return get("models/block/jigsaw.json");
    }

    @Override
    public @Nullable ModelResource blockJukebox() {
        return get("models/block/jukebox.json");
    }

    @Override
    public @Nullable ModelResource blockJungleButton() {
        return get("models/block/jungle_button.json");
    }

    @Override
    public @Nullable ModelResource blockJungleButtonInventory() {
        return get("models/block/jungle_button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockJungleButtonPressed() {
        return get("models/block/jungle_button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockJungleDoorBottomLeft() {
        return get("models/block/jungle_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockJungleDoorBottomLeftOpen() {
        return get("models/block/jungle_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockJungleDoorBottomRight() {
        return get("models/block/jungle_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockJungleDoorBottomRightOpen() {
        return get("models/block/jungle_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockJungleDoorTopLeft() {
        return get("models/block/jungle_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockJungleDoorTopLeftOpen() {
        return get("models/block/jungle_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockJungleDoorTopRight() {
        return get("models/block/jungle_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockJungleDoorTopRightOpen() {
        return get("models/block/jungle_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockJungleFenceGate() {
        return get("models/block/jungle_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource blockJungleFenceGateOpen() {
        return get("models/block/jungle_fence_gate_open.json");
    }

    @Override
    public @Nullable ModelResource blockJungleFenceGateWall() {
        return get("models/block/jungle_fence_gate_wall.json");
    }

    @Override
    public @Nullable ModelResource blockJungleFenceGateWallOpen() {
        return get("models/block/jungle_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable ModelResource blockJungleFenceInventory() {
        return get("models/block/jungle_fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockJungleFencePost() {
        return get("models/block/jungle_fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockJungleFenceSide() {
        return get("models/block/jungle_fence_side.json");
    }

    @Override
    public @Nullable ModelResource blockJungleHangingSign() {
        return get("models/block/jungle_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource blockJungleLeaves() {
        return get("models/block/jungle_leaves.json");
    }

    @Override
    public @Nullable ModelResource blockJungleLog() {
        return get("models/block/jungle_log.json");
    }

    @Override
    public @Nullable ModelResource blockJungleLogHorizontal() {
        return get("models/block/jungle_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockJunglePlanks() {
        return get("models/block/jungle_planks.json");
    }

    @Override
    public @Nullable ModelResource blockJunglePressurePlate() {
        return get("models/block/jungle_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockJunglePressurePlateDown() {
        return get("models/block/jungle_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockJungleSapling() {
        return get("models/block/jungle_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockJungleSign() {
        return get("models/block/jungle_sign.json");
    }

    @Override
    public @Nullable ModelResource blockJungleSlab() {
        return get("models/block/jungle_slab.json");
    }

    @Override
    public @Nullable ModelResource blockJungleSlabTop() {
        return get("models/block/jungle_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockJungleStairs() {
        return get("models/block/jungle_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockJungleStairsInner() {
        return get("models/block/jungle_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockJungleStairsOuter() {
        return get("models/block/jungle_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockJungleTrapdoorBottom() {
        return get("models/block/jungle_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockJungleTrapdoorOpen() {
        return get("models/block/jungle_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockJungleTrapdoorTop() {
        return get("models/block/jungle_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockJungleWood() {
        return get("models/block/jungle_wood.json");
    }

    @Override
    public @Nullable ModelResource blockKelp() {
        return get("models/block/kelp.json");
    }

    @Override
    public @Nullable ModelResource blockKelpPlant() {
        return get("models/block/kelp_plant.json");
    }

    @Override
    public @Nullable ModelResource blockLadder() {
        return get("models/block/ladder.json");
    }

    @Override
    public @Nullable ModelResource blockLantern() {
        return get("models/block/lantern.json");
    }

    @Override
    public @Nullable ModelResource blockLanternHanging() {
        return get("models/block/lantern_hanging.json");
    }

    @Override
    public @Nullable ModelResource blockLapisBlock() {
        return get("models/block/lapis_block.json");
    }

    @Override
    public @Nullable ModelResource blockLapisOre() {
        return get("models/block/lapis_ore.json");
    }

    @Override
    public @Nullable ModelResource blockLargeAmethystBud() {
        return get("models/block/large_amethyst_bud.json");
    }

    @Override
    public @Nullable ModelResource blockLargeFernBottom() {
        return get("models/block/large_fern_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockLargeFernTop() {
        return get("models/block/large_fern_top.json");
    }

    @Override
    public @Nullable ModelResource blockLava() {
        return get("models/block/lava.json");
    }

    @Override
    public @Nullable ModelResource blockLavaCauldron() {
        return get("models/block/lava_cauldron.json");
    }

    @Override
    public @Nullable ModelResource blockLeaves() {
        return get("models/block/leaves.json");
    }

    @Override
    public @Nullable ModelResource blockLectern() {
        return get("models/block/lectern.json");
    }

    @Override
    public @Nullable ModelResource blockLever() {
        return get("models/block/lever.json");
    }

    @Override
    public @Nullable ModelResource blockLeverOn() {
        return get("models/block/lever_on.json");
    }

    @Override
    public @Nullable ModelResource blockLight00() {
        return get("models/block/light_00.json");
    }

    @Override
    public @Nullable ModelResource blockLight01() {
        return get("models/block/light_01.json");
    }

    @Override
    public @Nullable ModelResource blockLight02() {
        return get("models/block/light_02.json");
    }

    @Override
    public @Nullable ModelResource blockLight03() {
        return get("models/block/light_03.json");
    }

    @Override
    public @Nullable ModelResource blockLight04() {
        return get("models/block/light_04.json");
    }

    @Override
    public @Nullable ModelResource blockLight05() {
        return get("models/block/light_05.json");
    }

    @Override
    public @Nullable ModelResource blockLight06() {
        return get("models/block/light_06.json");
    }

    @Override
    public @Nullable ModelResource blockLight07() {
        return get("models/block/light_07.json");
    }

    @Override
    public @Nullable ModelResource blockLight08() {
        return get("models/block/light_08.json");
    }

    @Override
    public @Nullable ModelResource blockLight09() {
        return get("models/block/light_09.json");
    }

    @Override
    public @Nullable ModelResource blockLight10() {
        return get("models/block/light_10.json");
    }

    @Override
    public @Nullable ModelResource blockLight11() {
        return get("models/block/light_11.json");
    }

    @Override
    public @Nullable ModelResource blockLight12() {
        return get("models/block/light_12.json");
    }

    @Override
    public @Nullable ModelResource blockLight13() {
        return get("models/block/light_13.json");
    }

    @Override
    public @Nullable ModelResource blockLight14() {
        return get("models/block/light_14.json");
    }

    @Override
    public @Nullable ModelResource blockLight15() {
        return get("models/block/light_15.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueCandleCake() {
        return get("models/block/light_blue_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueCandleCakeLit() {
        return get("models/block/light_blue_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueCandleFourCandles() {
        return get("models/block/light_blue_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueCandleFourCandlesLit() {
        return get("models/block/light_blue_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueCandleOneCandle() {
        return get("models/block/light_blue_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueCandleOneCandleLit() {
        return get("models/block/light_blue_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueCandleThreeCandles() {
        return get("models/block/light_blue_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueCandleThreeCandlesLit() {
        return get("models/block/light_blue_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueCandleTwoCandles() {
        return get("models/block/light_blue_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueCandleTwoCandlesLit() {
        return get("models/block/light_blue_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueCarpet() {
        return get("models/block/light_blue_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueConcrete() {
        return get("models/block/light_blue_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueConcretePowder() {
        return get("models/block/light_blue_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueGlazedTerracotta() {
        return get("models/block/light_blue_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueShulkerBox() {
        return get("models/block/light_blue_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueStainedGlass() {
        return get("models/block/light_blue_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueStainedGlassPaneNoside() {
        return get("models/block/light_blue_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueStainedGlassPaneNosideAlt() {
        return get("models/block/light_blue_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueStainedGlassPanePost() {
        return get("models/block/light_blue_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueStainedGlassPaneSide() {
        return get("models/block/light_blue_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueStainedGlassPaneSideAlt() {
        return get("models/block/light_blue_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueTerracotta() {
        return get("models/block/light_blue_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockLightBlueWool() {
        return get("models/block/light_blue_wool.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayCandleCake() {
        return get("models/block/light_gray_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayCandleCakeLit() {
        return get("models/block/light_gray_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayCandleFourCandles() {
        return get("models/block/light_gray_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayCandleFourCandlesLit() {
        return get("models/block/light_gray_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayCandleOneCandle() {
        return get("models/block/light_gray_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayCandleOneCandleLit() {
        return get("models/block/light_gray_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayCandleThreeCandles() {
        return get("models/block/light_gray_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayCandleThreeCandlesLit() {
        return get("models/block/light_gray_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayCandleTwoCandles() {
        return get("models/block/light_gray_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayCandleTwoCandlesLit() {
        return get("models/block/light_gray_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayCarpet() {
        return get("models/block/light_gray_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayConcrete() {
        return get("models/block/light_gray_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayConcretePowder() {
        return get("models/block/light_gray_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayGlazedTerracotta() {
        return get("models/block/light_gray_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayShulkerBox() {
        return get("models/block/light_gray_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayStainedGlass() {
        return get("models/block/light_gray_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayStainedGlassPaneNoside() {
        return get("models/block/light_gray_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayStainedGlassPaneNosideAlt() {
        return get("models/block/light_gray_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayStainedGlassPanePost() {
        return get("models/block/light_gray_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayStainedGlassPaneSide() {
        return get("models/block/light_gray_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayStainedGlassPaneSideAlt() {
        return get("models/block/light_gray_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayTerracotta() {
        return get("models/block/light_gray_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockLightGrayWool() {
        return get("models/block/light_gray_wool.json");
    }

    @Override
    public @Nullable ModelResource blockLightWeightedPressurePlate() {
        return get("models/block/light_weighted_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockLightWeightedPressurePlateDown() {
        return get("models/block/light_weighted_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockLightningRod() {
        return get("models/block/lightning_rod.json");
    }

    @Override
    public @Nullable ModelResource blockLightningRodOn() {
        return get("models/block/lightning_rod_on.json");
    }

    @Override
    public @Nullable ModelResource blockLilacBottom() {
        return get("models/block/lilac_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockLilacTop() {
        return get("models/block/lilac_top.json");
    }

    @Override
    public @Nullable ModelResource blockLilyOfTheValley() {
        return get("models/block/lily_of_the_valley.json");
    }

    @Override
    public @Nullable ModelResource blockLilyPad() {
        return get("models/block/lily_pad.json");
    }

    @Override
    public @Nullable ModelResource blockLimeCandleCake() {
        return get("models/block/lime_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockLimeCandleCakeLit() {
        return get("models/block/lime_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLimeCandleFourCandles() {
        return get("models/block/lime_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockLimeCandleFourCandlesLit() {
        return get("models/block/lime_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLimeCandleOneCandle() {
        return get("models/block/lime_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockLimeCandleOneCandleLit() {
        return get("models/block/lime_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLimeCandleThreeCandles() {
        return get("models/block/lime_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockLimeCandleThreeCandlesLit() {
        return get("models/block/lime_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLimeCandleTwoCandles() {
        return get("models/block/lime_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockLimeCandleTwoCandlesLit() {
        return get("models/block/lime_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockLimeCarpet() {
        return get("models/block/lime_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockLimeConcrete() {
        return get("models/block/lime_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockLimeConcretePowder() {
        return get("models/block/lime_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockLimeGlazedTerracotta() {
        return get("models/block/lime_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockLimeShulkerBox() {
        return get("models/block/lime_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockLimeStainedGlass() {
        return get("models/block/lime_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockLimeStainedGlassPaneNoside() {
        return get("models/block/lime_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockLimeStainedGlassPaneNosideAlt() {
        return get("models/block/lime_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockLimeStainedGlassPanePost() {
        return get("models/block/lime_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockLimeStainedGlassPaneSide() {
        return get("models/block/lime_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockLimeStainedGlassPaneSideAlt() {
        return get("models/block/lime_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockLimeTerracotta() {
        return get("models/block/lime_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockLimeWool() {
        return get("models/block/lime_wool.json");
    }

    @Override
    public @Nullable ModelResource blockLodestone() {
        return get("models/block/lodestone.json");
    }

    @Override
    public @Nullable ModelResource blockLoom() {
        return get("models/block/loom.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaCandleCake() {
        return get("models/block/magenta_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaCandleCakeLit() {
        return get("models/block/magenta_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaCandleFourCandles() {
        return get("models/block/magenta_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaCandleFourCandlesLit() {
        return get("models/block/magenta_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaCandleOneCandle() {
        return get("models/block/magenta_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaCandleOneCandleLit() {
        return get("models/block/magenta_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaCandleThreeCandles() {
        return get("models/block/magenta_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaCandleThreeCandlesLit() {
        return get("models/block/magenta_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaCandleTwoCandles() {
        return get("models/block/magenta_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaCandleTwoCandlesLit() {
        return get("models/block/magenta_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaCarpet() {
        return get("models/block/magenta_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaConcrete() {
        return get("models/block/magenta_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaConcretePowder() {
        return get("models/block/magenta_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaGlazedTerracotta() {
        return get("models/block/magenta_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaShulkerBox() {
        return get("models/block/magenta_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaStainedGlass() {
        return get("models/block/magenta_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaStainedGlassPaneNoside() {
        return get("models/block/magenta_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaStainedGlassPaneNosideAlt() {
        return get("models/block/magenta_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaStainedGlassPanePost() {
        return get("models/block/magenta_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaStainedGlassPaneSide() {
        return get("models/block/magenta_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaStainedGlassPaneSideAlt() {
        return get("models/block/magenta_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaTerracotta() {
        return get("models/block/magenta_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockMagentaWool() {
        return get("models/block/magenta_wool.json");
    }

    @Override
    public @Nullable ModelResource blockMagmaBlock() {
        return get("models/block/magma_block.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveButton() {
        return get("models/block/mangrove_button.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveButtonInventory() {
        return get("models/block/mangrove_button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveButtonPressed() {
        return get("models/block/mangrove_button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveDoorBottomLeft() {
        return get("models/block/mangrove_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveDoorBottomLeftOpen() {
        return get("models/block/mangrove_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveDoorBottomRight() {
        return get("models/block/mangrove_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveDoorBottomRightOpen() {
        return get("models/block/mangrove_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveDoorTopLeft() {
        return get("models/block/mangrove_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveDoorTopLeftOpen() {
        return get("models/block/mangrove_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveDoorTopRight() {
        return get("models/block/mangrove_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveDoorTopRightOpen() {
        return get("models/block/mangrove_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveFenceGate() {
        return get("models/block/mangrove_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveFenceGateOpen() {
        return get("models/block/mangrove_fence_gate_open.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveFenceGateWall() {
        return get("models/block/mangrove_fence_gate_wall.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveFenceGateWallOpen() {
        return get("models/block/mangrove_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveFenceInventory() {
        return get("models/block/mangrove_fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveFencePost() {
        return get("models/block/mangrove_fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveFenceSide() {
        return get("models/block/mangrove_fence_side.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveHangingSign() {
        return get("models/block/mangrove_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveLeaves() {
        return get("models/block/mangrove_leaves.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveLog() {
        return get("models/block/mangrove_log.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveLogHorizontal() {
        return get("models/block/mangrove_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockMangrovePlanks() {
        return get("models/block/mangrove_planks.json");
    }

    @Override
    public @Nullable ModelResource blockMangrovePressurePlate() {
        return get("models/block/mangrove_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockMangrovePressurePlateDown() {
        return get("models/block/mangrove_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockMangrovePropagule() {
        return get("models/block/mangrove_propagule.json");
    }

    @Override
    public @Nullable ModelResource blockMangrovePropaguleHanging0() {
        return get("models/block/mangrove_propagule_hanging_0.json");
    }

    @Override
    public @Nullable ModelResource blockMangrovePropaguleHanging1() {
        return get("models/block/mangrove_propagule_hanging_1.json");
    }

    @Override
    public @Nullable ModelResource blockMangrovePropaguleHanging2() {
        return get("models/block/mangrove_propagule_hanging_2.json");
    }

    @Override
    public @Nullable ModelResource blockMangrovePropaguleHanging3() {
        return get("models/block/mangrove_propagule_hanging_3.json");
    }

    @Override
    public @Nullable ModelResource blockMangrovePropaguleHanging4() {
        return get("models/block/mangrove_propagule_hanging_4.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveRoots() {
        return get("models/block/mangrove_roots.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveSign() {
        return get("models/block/mangrove_sign.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveSlab() {
        return get("models/block/mangrove_slab.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveSlabTop() {
        return get("models/block/mangrove_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveStairs() {
        return get("models/block/mangrove_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveStairsInner() {
        return get("models/block/mangrove_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveStairsOuter() {
        return get("models/block/mangrove_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveTrapdoorBottom() {
        return get("models/block/mangrove_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveTrapdoorOpen() {
        return get("models/block/mangrove_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveTrapdoorTop() {
        return get("models/block/mangrove_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockMangroveWood() {
        return get("models/block/mangrove_wood.json");
    }

    @Override
    public @Nullable ModelResource blockMediumAmethystBud() {
        return get("models/block/medium_amethyst_bud.json");
    }

    @Override
    public @Nullable ModelResource blockMelon() {
        return get("models/block/melon.json");
    }

    @Override
    public @Nullable ModelResource blockMelonStemStage0() {
        return get("models/block/melon_stem_stage0.json");
    }

    @Override
    public @Nullable ModelResource blockMelonStemStage1() {
        return get("models/block/melon_stem_stage1.json");
    }

    @Override
    public @Nullable ModelResource blockMelonStemStage2() {
        return get("models/block/melon_stem_stage2.json");
    }

    @Override
    public @Nullable ModelResource blockMelonStemStage3() {
        return get("models/block/melon_stem_stage3.json");
    }

    @Override
    public @Nullable ModelResource blockMelonStemStage4() {
        return get("models/block/melon_stem_stage4.json");
    }

    @Override
    public @Nullable ModelResource blockMelonStemStage5() {
        return get("models/block/melon_stem_stage5.json");
    }

    @Override
    public @Nullable ModelResource blockMelonStemStage6() {
        return get("models/block/melon_stem_stage6.json");
    }

    @Override
    public @Nullable ModelResource blockMelonStemStage7() {
        return get("models/block/melon_stem_stage7.json");
    }

    @Override
    public @Nullable ModelResource blockMossBlock() {
        return get("models/block/moss_block.json");
    }

    @Override
    public @Nullable ModelResource blockMossCarpet() {
        return get("models/block/moss_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockMossyCobblestone() {
        return get("models/block/mossy_cobblestone.json");
    }

    @Override
    public @Nullable ModelResource blockMossyCobblestoneSlab() {
        return get("models/block/mossy_cobblestone_slab.json");
    }

    @Override
    public @Nullable ModelResource blockMossyCobblestoneSlabTop() {
        return get("models/block/mossy_cobblestone_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockMossyCobblestoneStairs() {
        return get("models/block/mossy_cobblestone_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockMossyCobblestoneStairsInner() {
        return get("models/block/mossy_cobblestone_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockMossyCobblestoneStairsOuter() {
        return get("models/block/mossy_cobblestone_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockMossyCobblestoneWallInventory() {
        return get("models/block/mossy_cobblestone_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockMossyCobblestoneWallPost() {
        return get("models/block/mossy_cobblestone_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockMossyCobblestoneWallSide() {
        return get("models/block/mossy_cobblestone_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockMossyCobblestoneWallSideTall() {
        return get("models/block/mossy_cobblestone_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockMossyStoneBrickSlab() {
        return get("models/block/mossy_stone_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource blockMossyStoneBrickSlabTop() {
        return get("models/block/mossy_stone_brick_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockMossyStoneBrickStairs() {
        return get("models/block/mossy_stone_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockMossyStoneBrickStairsInner() {
        return get("models/block/mossy_stone_brick_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockMossyStoneBrickStairsOuter() {
        return get("models/block/mossy_stone_brick_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockMossyStoneBrickWallInventory() {
        return get("models/block/mossy_stone_brick_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockMossyStoneBrickWallPost() {
        return get("models/block/mossy_stone_brick_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockMossyStoneBrickWallSide() {
        return get("models/block/mossy_stone_brick_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockMossyStoneBrickWallSideTall() {
        return get("models/block/mossy_stone_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockMossyStoneBricks() {
        return get("models/block/mossy_stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockMovingPiston() {
        return get("models/block/moving_piston.json");
    }

    @Override
    public @Nullable ModelResource blockMud() {
        return get("models/block/mud.json");
    }

    @Override
    public @Nullable ModelResource blockMudBrickSlab() {
        return get("models/block/mud_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource blockMudBrickSlabTop() {
        return get("models/block/mud_brick_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockMudBrickStairs() {
        return get("models/block/mud_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockMudBrickStairsInner() {
        return get("models/block/mud_brick_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockMudBrickStairsOuter() {
        return get("models/block/mud_brick_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockMudBrickWallInventory() {
        return get("models/block/mud_brick_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockMudBrickWallPost() {
        return get("models/block/mud_brick_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockMudBrickWallSide() {
        return get("models/block/mud_brick_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockMudBrickWallSideTall() {
        return get("models/block/mud_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockMudBricks() {
        return get("models/block/mud_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockMudBricksNorthWestMirrored() {
        return get("models/block/mud_bricks_north_west_mirrored.json");
    }

    @Override
    public @Nullable ModelResource blockMuddyMangroveRoots() {
        return get("models/block/muddy_mangrove_roots.json");
    }

    @Override
    public @Nullable ModelResource blockMushroomBlockInside() {
        return get("models/block/mushroom_block_inside.json");
    }

    @Override
    public @Nullable ModelResource blockMushroomStem() {
        return get("models/block/mushroom_stem.json");
    }

    @Override
    public @Nullable ModelResource blockMushroomStemInventory() {
        return get("models/block/mushroom_stem_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockMycelium() {
        return get("models/block/mycelium.json");
    }

    @Override
    public @Nullable ModelResource blockNetherBrickFenceInventory() {
        return get("models/block/nether_brick_fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockNetherBrickFencePost() {
        return get("models/block/nether_brick_fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockNetherBrickFenceSide() {
        return get("models/block/nether_brick_fence_side.json");
    }

    @Override
    public @Nullable ModelResource blockNetherBrickSlab() {
        return get("models/block/nether_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource blockNetherBrickSlabTop() {
        return get("models/block/nether_brick_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockNetherBrickStairs() {
        return get("models/block/nether_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockNetherBrickStairsInner() {
        return get("models/block/nether_brick_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockNetherBrickStairsOuter() {
        return get("models/block/nether_brick_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockNetherBrickWallInventory() {
        return get("models/block/nether_brick_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockNetherBrickWallPost() {
        return get("models/block/nether_brick_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockNetherBrickWallSide() {
        return get("models/block/nether_brick_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockNetherBrickWallSideTall() {
        return get("models/block/nether_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockNetherBricks() {
        return get("models/block/nether_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockNetherGoldOre() {
        return get("models/block/nether_gold_ore.json");
    }

    @Override
    public @Nullable ModelResource blockNetherPortalEw() {
        return get("models/block/nether_portal_ew.json");
    }

    @Override
    public @Nullable ModelResource blockNetherPortalNs() {
        return get("models/block/nether_portal_ns.json");
    }

    @Override
    public @Nullable ModelResource blockNetherQuartzOre() {
        return get("models/block/nether_quartz_ore.json");
    }

    @Override
    public @Nullable ModelResource blockNetherSprouts() {
        return get("models/block/nether_sprouts.json");
    }

    @Override
    public @Nullable ModelResource blockNetherWartBlock() {
        return get("models/block/nether_wart_block.json");
    }

    @Override
    public @Nullable ModelResource blockNetherWartStage0() {
        return get("models/block/nether_wart_stage0.json");
    }

    @Override
    public @Nullable ModelResource blockNetherWartStage1() {
        return get("models/block/nether_wart_stage1.json");
    }

    @Override
    public @Nullable ModelResource blockNetherWartStage2() {
        return get("models/block/nether_wart_stage2.json");
    }

    @Override
    public @Nullable ModelResource blockNetheriteBlock() {
        return get("models/block/netherite_block.json");
    }

    @Override
    public @Nullable ModelResource blockNetherrack() {
        return get("models/block/netherrack.json");
    }

    @Override
    public @Nullable ModelResource blockNoteBlock() {
        return get("models/block/note_block.json");
    }

    @Override
    public @Nullable ModelResource blockOakButton() {
        return get("models/block/oak_button.json");
    }

    @Override
    public @Nullable ModelResource blockOakButtonInventory() {
        return get("models/block/oak_button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockOakButtonPressed() {
        return get("models/block/oak_button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockOakDoorBottomLeft() {
        return get("models/block/oak_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockOakDoorBottomLeftOpen() {
        return get("models/block/oak_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockOakDoorBottomRight() {
        return get("models/block/oak_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockOakDoorBottomRightOpen() {
        return get("models/block/oak_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockOakDoorTopLeft() {
        return get("models/block/oak_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockOakDoorTopLeftOpen() {
        return get("models/block/oak_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockOakDoorTopRight() {
        return get("models/block/oak_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockOakDoorTopRightOpen() {
        return get("models/block/oak_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockOakFenceGate() {
        return get("models/block/oak_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource blockOakFenceGateOpen() {
        return get("models/block/oak_fence_gate_open.json");
    }

    @Override
    public @Nullable ModelResource blockOakFenceGateWall() {
        return get("models/block/oak_fence_gate_wall.json");
    }

    @Override
    public @Nullable ModelResource blockOakFenceGateWallOpen() {
        return get("models/block/oak_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable ModelResource blockOakFenceInventory() {
        return get("models/block/oak_fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockOakFencePost() {
        return get("models/block/oak_fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockOakFenceSide() {
        return get("models/block/oak_fence_side.json");
    }

    @Override
    public @Nullable ModelResource blockOakHangingSign() {
        return get("models/block/oak_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource blockOakLeaves() {
        return get("models/block/oak_leaves.json");
    }

    @Override
    public @Nullable ModelResource blockOakLog() {
        return get("models/block/oak_log.json");
    }

    @Override
    public @Nullable ModelResource blockOakLogHorizontal() {
        return get("models/block/oak_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockOakPlanks() {
        return get("models/block/oak_planks.json");
    }

    @Override
    public @Nullable ModelResource blockOakPressurePlate() {
        return get("models/block/oak_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockOakPressurePlateDown() {
        return get("models/block/oak_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockOakSapling() {
        return get("models/block/oak_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockOakSign() {
        return get("models/block/oak_sign.json");
    }

    @Override
    public @Nullable ModelResource blockOakSlab() {
        return get("models/block/oak_slab.json");
    }

    @Override
    public @Nullable ModelResource blockOakSlabTop() {
        return get("models/block/oak_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockOakStairs() {
        return get("models/block/oak_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockOakStairsInner() {
        return get("models/block/oak_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockOakStairsOuter() {
        return get("models/block/oak_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockOakTrapdoorBottom() {
        return get("models/block/oak_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockOakTrapdoorOpen() {
        return get("models/block/oak_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockOakTrapdoorTop() {
        return get("models/block/oak_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockOakWood() {
        return get("models/block/oak_wood.json");
    }

    @Override
    public @Nullable ModelResource blockObserver() {
        return get("models/block/observer.json");
    }

    @Override
    public @Nullable ModelResource blockObserverOn() {
        return get("models/block/observer_on.json");
    }

    @Override
    public @Nullable ModelResource blockObsidian() {
        return get("models/block/obsidian.json");
    }

    @Override
    public @Nullable ModelResource blockOchreFroglight() {
        return get("models/block/ochre_froglight.json");
    }

    @Override
    public @Nullable ModelResource blockOchreFroglightHorizontal() {
        return get("models/block/ochre_froglight_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeCandleCake() {
        return get("models/block/orange_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeCandleCakeLit() {
        return get("models/block/orange_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeCandleFourCandles() {
        return get("models/block/orange_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeCandleFourCandlesLit() {
        return get("models/block/orange_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeCandleOneCandle() {
        return get("models/block/orange_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeCandleOneCandleLit() {
        return get("models/block/orange_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeCandleThreeCandles() {
        return get("models/block/orange_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeCandleThreeCandlesLit() {
        return get("models/block/orange_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeCandleTwoCandles() {
        return get("models/block/orange_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeCandleTwoCandlesLit() {
        return get("models/block/orange_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeCarpet() {
        return get("models/block/orange_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeConcrete() {
        return get("models/block/orange_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeConcretePowder() {
        return get("models/block/orange_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeGlazedTerracotta() {
        return get("models/block/orange_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeShulkerBox() {
        return get("models/block/orange_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeStainedGlass() {
        return get("models/block/orange_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeStainedGlassPaneNoside() {
        return get("models/block/orange_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeStainedGlassPaneNosideAlt() {
        return get("models/block/orange_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeStainedGlassPanePost() {
        return get("models/block/orange_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeStainedGlassPaneSide() {
        return get("models/block/orange_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeStainedGlassPaneSideAlt() {
        return get("models/block/orange_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeTerracotta() {
        return get("models/block/orange_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeTulip() {
        return get("models/block/orange_tulip.json");
    }

    @Override
    public @Nullable ModelResource blockOrangeWool() {
        return get("models/block/orange_wool.json");
    }

    @Override
    public @Nullable ModelResource blockOrientable() {
        return get("models/block/orientable.json");
    }

    @Override
    public @Nullable ModelResource blockOrientableVertical() {
        return get("models/block/orientable_vertical.json");
    }

    @Override
    public @Nullable ModelResource blockOrientableWithBottom() {
        return get("models/block/orientable_with_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockOuterStairs() {
        return get("models/block/outer_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockOxeyeDaisy() {
        return get("models/block/oxeye_daisy.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedChiseledCopper() {
        return get("models/block/oxidized_chiseled_copper.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopper() {
        return get("models/block/oxidized_copper.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperBulb() {
        return get("models/block/oxidized_copper_bulb.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperBulbLit() {
        return get("models/block/oxidized_copper_bulb_lit.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperBulbLitPowered() {
        return get("models/block/oxidized_copper_bulb_lit_powered.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperBulbPowered() {
        return get("models/block/oxidized_copper_bulb_powered.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperDoorBottomLeft() {
        return get("models/block/oxidized_copper_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperDoorBottomLeftOpen() {
        return get("models/block/oxidized_copper_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperDoorBottomRight() {
        return get("models/block/oxidized_copper_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperDoorBottomRightOpen() {
        return get("models/block/oxidized_copper_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperDoorTopLeft() {
        return get("models/block/oxidized_copper_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperDoorTopLeftOpen() {
        return get("models/block/oxidized_copper_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperDoorTopRight() {
        return get("models/block/oxidized_copper_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperDoorTopRightOpen() {
        return get("models/block/oxidized_copper_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperGrate() {
        return get("models/block/oxidized_copper_grate.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperTrapdoorBottom() {
        return get("models/block/oxidized_copper_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperTrapdoorOpen() {
        return get("models/block/oxidized_copper_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCopperTrapdoorTop() {
        return get("models/block/oxidized_copper_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCutCopper() {
        return get("models/block/oxidized_cut_copper.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCutCopperSlab() {
        return get("models/block/oxidized_cut_copper_slab.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCutCopperSlabTop() {
        return get("models/block/oxidized_cut_copper_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCutCopperStairs() {
        return get("models/block/oxidized_cut_copper_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCutCopperStairsInner() {
        return get("models/block/oxidized_cut_copper_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockOxidizedCutCopperStairsOuter() {
        return get("models/block/oxidized_cut_copper_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockPackedIce() {
        return get("models/block/packed_ice.json");
    }

    @Override
    public @Nullable ModelResource blockPackedMud() {
        return get("models/block/packed_mud.json");
    }

    @Override
    public @Nullable ModelResource blockPearlescentFroglight() {
        return get("models/block/pearlescent_froglight.json");
    }

    @Override
    public @Nullable ModelResource blockPearlescentFroglightHorizontal() {
        return get("models/block/pearlescent_froglight_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockPeonyBottom() {
        return get("models/block/peony_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockPeonyTop() {
        return get("models/block/peony_top.json");
    }

    @Override
    public @Nullable ModelResource blockPetrifiedOakSlab() {
        return get("models/block/petrified_oak_slab.json");
    }

    @Override
    public @Nullable ModelResource blockPetrifiedOakSlabTop() {
        return get("models/block/petrified_oak_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockPinkCandleCake() {
        return get("models/block/pink_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockPinkCandleCakeLit() {
        return get("models/block/pink_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockPinkCandleFourCandles() {
        return get("models/block/pink_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockPinkCandleFourCandlesLit() {
        return get("models/block/pink_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockPinkCandleOneCandle() {
        return get("models/block/pink_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockPinkCandleOneCandleLit() {
        return get("models/block/pink_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockPinkCandleThreeCandles() {
        return get("models/block/pink_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockPinkCandleThreeCandlesLit() {
        return get("models/block/pink_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockPinkCandleTwoCandles() {
        return get("models/block/pink_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockPinkCandleTwoCandlesLit() {
        return get("models/block/pink_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockPinkCarpet() {
        return get("models/block/pink_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockPinkConcrete() {
        return get("models/block/pink_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockPinkConcretePowder() {
        return get("models/block/pink_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockPinkGlazedTerracotta() {
        return get("models/block/pink_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockPinkPetals1() {
        return get("models/block/pink_petals_1.json");
    }

    @Override
    public @Nullable ModelResource blockPinkPetals2() {
        return get("models/block/pink_petals_2.json");
    }

    @Override
    public @Nullable ModelResource blockPinkPetals3() {
        return get("models/block/pink_petals_3.json");
    }

    @Override
    public @Nullable ModelResource blockPinkPetals4() {
        return get("models/block/pink_petals_4.json");
    }

    @Override
    public @Nullable ModelResource blockPinkShulkerBox() {
        return get("models/block/pink_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockPinkStainedGlass() {
        return get("models/block/pink_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockPinkStainedGlassPaneNoside() {
        return get("models/block/pink_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockPinkStainedGlassPaneNosideAlt() {
        return get("models/block/pink_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockPinkStainedGlassPanePost() {
        return get("models/block/pink_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockPinkStainedGlassPaneSide() {
        return get("models/block/pink_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockPinkStainedGlassPaneSideAlt() {
        return get("models/block/pink_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockPinkTerracotta() {
        return get("models/block/pink_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockPinkTulip() {
        return get("models/block/pink_tulip.json");
    }

    @Override
    public @Nullable ModelResource blockPinkWool() {
        return get("models/block/pink_wool.json");
    }

    @Override
    public @Nullable ModelResource blockPiston() {
        return get("models/block/piston.json");
    }

    @Override
    public @Nullable ModelResource blockPistonBase() {
        return get("models/block/piston_base.json");
    }

    @Override
    public @Nullable ModelResource blockPistonExtended() {
        return get("models/block/piston_extended.json");
    }

    @Override
    public @Nullable ModelResource blockPistonHead() {
        return get("models/block/piston_head.json");
    }

    @Override
    public @Nullable ModelResource blockPistonHeadShort() {
        return get("models/block/piston_head_short.json");
    }

    @Override
    public @Nullable ModelResource blockPistonHeadShortSticky() {
        return get("models/block/piston_head_short_sticky.json");
    }

    @Override
    public @Nullable ModelResource blockPistonHeadSticky() {
        return get("models/block/piston_head_sticky.json");
    }

    @Override
    public @Nullable ModelResource blockPistonInventory() {
        return get("models/block/piston_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockPitcherCropBottomStage0() {
        return get("models/block/pitcher_crop_bottom_stage_0.json");
    }

    @Override
    public @Nullable ModelResource blockPitcherCropBottomStage1() {
        return get("models/block/pitcher_crop_bottom_stage_1.json");
    }

    @Override
    public @Nullable ModelResource blockPitcherCropBottomStage2() {
        return get("models/block/pitcher_crop_bottom_stage_2.json");
    }

    @Override
    public @Nullable ModelResource blockPitcherCropBottomStage3() {
        return get("models/block/pitcher_crop_bottom_stage_3.json");
    }

    @Override
    public @Nullable ModelResource blockPitcherCropBottomStage4() {
        return get("models/block/pitcher_crop_bottom_stage_4.json");
    }

    @Override
    public @Nullable ModelResource blockPitcherCropTopStage0() {
        return get("models/block/pitcher_crop_top_stage_0.json");
    }

    @Override
    public @Nullable ModelResource blockPitcherCropTopStage1() {
        return get("models/block/pitcher_crop_top_stage_1.json");
    }

    @Override
    public @Nullable ModelResource blockPitcherCropTopStage2() {
        return get("models/block/pitcher_crop_top_stage_2.json");
    }

    @Override
    public @Nullable ModelResource blockPitcherCropTopStage3() {
        return get("models/block/pitcher_crop_top_stage_3.json");
    }

    @Override
    public @Nullable ModelResource blockPitcherCropTopStage4() {
        return get("models/block/pitcher_crop_top_stage_4.json");
    }

    @Override
    public @Nullable ModelResource blockPitcherPlantBottom() {
        return get("models/block/pitcher_plant_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockPitcherPlantTop() {
        return get("models/block/pitcher_plant_top.json");
    }

    @Override
    public @Nullable ModelResource blockPodzol() {
        return get("models/block/podzol.json");
    }

    @Override
    public @Nullable ModelResource blockPointedDripstone() {
        return get("models/block/pointed_dripstone.json");
    }

    @Override
    public @Nullable ModelResource blockPointedDripstoneDownBase() {
        return get("models/block/pointed_dripstone_down_base.json");
    }

    @Override
    public @Nullable ModelResource blockPointedDripstoneDownFrustum() {
        return get("models/block/pointed_dripstone_down_frustum.json");
    }

    @Override
    public @Nullable ModelResource blockPointedDripstoneDownMiddle() {
        return get("models/block/pointed_dripstone_down_middle.json");
    }

    @Override
    public @Nullable ModelResource blockPointedDripstoneDownTip() {
        return get("models/block/pointed_dripstone_down_tip.json");
    }

    @Override
    public @Nullable ModelResource blockPointedDripstoneDownTipMerge() {
        return get("models/block/pointed_dripstone_down_tip_merge.json");
    }

    @Override
    public @Nullable ModelResource blockPointedDripstoneUpBase() {
        return get("models/block/pointed_dripstone_up_base.json");
    }

    @Override
    public @Nullable ModelResource blockPointedDripstoneUpFrustum() {
        return get("models/block/pointed_dripstone_up_frustum.json");
    }

    @Override
    public @Nullable ModelResource blockPointedDripstoneUpMiddle() {
        return get("models/block/pointed_dripstone_up_middle.json");
    }

    @Override
    public @Nullable ModelResource blockPointedDripstoneUpTip() {
        return get("models/block/pointed_dripstone_up_tip.json");
    }

    @Override
    public @Nullable ModelResource blockPointedDripstoneUpTipMerge() {
        return get("models/block/pointed_dripstone_up_tip_merge.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedAndesite() {
        return get("models/block/polished_andesite.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedAndesiteSlab() {
        return get("models/block/polished_andesite_slab.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedAndesiteSlabTop() {
        return get("models/block/polished_andesite_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedAndesiteStairs() {
        return get("models/block/polished_andesite_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedAndesiteStairsInner() {
        return get("models/block/polished_andesite_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedAndesiteStairsOuter() {
        return get("models/block/polished_andesite_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBasalt() {
        return get("models/block/polished_basalt.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstone() {
        return get("models/block/polished_blackstone.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneBrickSlab() {
        return get("models/block/polished_blackstone_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneBrickSlabTop() {
        return get("models/block/polished_blackstone_brick_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneBrickStairs() {
        return get("models/block/polished_blackstone_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneBrickStairsInner() {
        return get("models/block/polished_blackstone_brick_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneBrickStairsOuter() {
        return get("models/block/polished_blackstone_brick_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneBrickWallInventory() {
        return get("models/block/polished_blackstone_brick_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneBrickWallPost() {
        return get("models/block/polished_blackstone_brick_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneBrickWallSide() {
        return get("models/block/polished_blackstone_brick_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneBrickWallSideTall() {
        return get("models/block/polished_blackstone_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneBricks() {
        return get("models/block/polished_blackstone_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneButton() {
        return get("models/block/polished_blackstone_button.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneButtonInventory() {
        return get("models/block/polished_blackstone_button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneButtonPressed() {
        return get("models/block/polished_blackstone_button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstonePressurePlate() {
        return get("models/block/polished_blackstone_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstonePressurePlateDown() {
        return get("models/block/polished_blackstone_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneSlab() {
        return get("models/block/polished_blackstone_slab.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneSlabTop() {
        return get("models/block/polished_blackstone_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneStairs() {
        return get("models/block/polished_blackstone_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneStairsInner() {
        return get("models/block/polished_blackstone_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneStairsOuter() {
        return get("models/block/polished_blackstone_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneWallInventory() {
        return get("models/block/polished_blackstone_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneWallPost() {
        return get("models/block/polished_blackstone_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneWallSide() {
        return get("models/block/polished_blackstone_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedBlackstoneWallSideTall() {
        return get("models/block/polished_blackstone_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDeepslate() {
        return get("models/block/polished_deepslate.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDeepslateSlab() {
        return get("models/block/polished_deepslate_slab.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDeepslateSlabTop() {
        return get("models/block/polished_deepslate_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDeepslateStairs() {
        return get("models/block/polished_deepslate_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDeepslateStairsInner() {
        return get("models/block/polished_deepslate_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDeepslateStairsOuter() {
        return get("models/block/polished_deepslate_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDeepslateWallInventory() {
        return get("models/block/polished_deepslate_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDeepslateWallPost() {
        return get("models/block/polished_deepslate_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDeepslateWallSide() {
        return get("models/block/polished_deepslate_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDeepslateWallSideTall() {
        return get("models/block/polished_deepslate_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDiorite() {
        return get("models/block/polished_diorite.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDioriteSlab() {
        return get("models/block/polished_diorite_slab.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDioriteSlabTop() {
        return get("models/block/polished_diorite_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDioriteStairs() {
        return get("models/block/polished_diorite_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDioriteStairsInner() {
        return get("models/block/polished_diorite_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedDioriteStairsOuter() {
        return get("models/block/polished_diorite_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedGranite() {
        return get("models/block/polished_granite.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedGraniteSlab() {
        return get("models/block/polished_granite_slab.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedGraniteSlabTop() {
        return get("models/block/polished_granite_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedGraniteStairs() {
        return get("models/block/polished_granite_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedGraniteStairsInner() {
        return get("models/block/polished_granite_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedGraniteStairsOuter() {
        return get("models/block/polished_granite_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedTuff() {
        return get("models/block/polished_tuff.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedTuffSlab() {
        return get("models/block/polished_tuff_slab.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedTuffSlabTop() {
        return get("models/block/polished_tuff_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedTuffStairs() {
        return get("models/block/polished_tuff_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedTuffStairsInner() {
        return get("models/block/polished_tuff_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedTuffStairsOuter() {
        return get("models/block/polished_tuff_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedTuffWallInventory() {
        return get("models/block/polished_tuff_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedTuffWallPost() {
        return get("models/block/polished_tuff_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedTuffWallSide() {
        return get("models/block/polished_tuff_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockPolishedTuffWallSideTall() {
        return get("models/block/polished_tuff_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockPoppy() {
        return get("models/block/poppy.json");
    }

    @Override
    public @Nullable ModelResource blockPotatoesStage0() {
        return get("models/block/potatoes_stage0.json");
    }

    @Override
    public @Nullable ModelResource blockPotatoesStage1() {
        return get("models/block/potatoes_stage1.json");
    }

    @Override
    public @Nullable ModelResource blockPotatoesStage2() {
        return get("models/block/potatoes_stage2.json");
    }

    @Override
    public @Nullable ModelResource blockPotatoesStage3() {
        return get("models/block/potatoes_stage3.json");
    }

    @Override
    public @Nullable ModelResource blockPottedAcaciaSapling() {
        return get("models/block/potted_acacia_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockPottedAllium() {
        return get("models/block/potted_allium.json");
    }

    @Override
    public @Nullable ModelResource blockPottedAzaleaBush() {
        return get("models/block/potted_azalea_bush.json");
    }

    @Override
    public @Nullable ModelResource blockPottedAzureBluet() {
        return get("models/block/potted_azure_bluet.json");
    }

    @Override
    public @Nullable ModelResource blockPottedBamboo() {
        return get("models/block/potted_bamboo.json");
    }

    @Override
    public @Nullable ModelResource blockPottedBirchSapling() {
        return get("models/block/potted_birch_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockPottedBlueOrchid() {
        return get("models/block/potted_blue_orchid.json");
    }

    @Override
    public @Nullable ModelResource blockPottedBrownMushroom() {
        return get("models/block/potted_brown_mushroom.json");
    }

    @Override
    public @Nullable ModelResource blockPottedCactus() {
        return get("models/block/potted_cactus.json");
    }

    @Override
    public @Nullable ModelResource blockPottedCherrySapling() {
        return get("models/block/potted_cherry_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockPottedCornflower() {
        return get("models/block/potted_cornflower.json");
    }

    @Override
    public @Nullable ModelResource blockPottedCrimsonFungus() {
        return get("models/block/potted_crimson_fungus.json");
    }

    @Override
    public @Nullable ModelResource blockPottedCrimsonRoots() {
        return get("models/block/potted_crimson_roots.json");
    }

    @Override
    public @Nullable ModelResource blockPottedDandelion() {
        return get("models/block/potted_dandelion.json");
    }

    @Override
    public @Nullable ModelResource blockPottedDarkOakSapling() {
        return get("models/block/potted_dark_oak_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockPottedDeadBush() {
        return get("models/block/potted_dead_bush.json");
    }

    @Override
    public @Nullable ModelResource blockPottedFern() {
        return get("models/block/potted_fern.json");
    }

    @Override
    public @Nullable ModelResource blockPottedFloweringAzaleaBush() {
        return get("models/block/potted_flowering_azalea_bush.json");
    }

    @Override
    public @Nullable ModelResource blockPottedJungleSapling() {
        return get("models/block/potted_jungle_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockPottedLilyOfTheValley() {
        return get("models/block/potted_lily_of_the_valley.json");
    }

    @Override
    public @Nullable ModelResource blockPottedMangrovePropagule() {
        return get("models/block/potted_mangrove_propagule.json");
    }

    @Override
    public @Nullable ModelResource blockPottedOakSapling() {
        return get("models/block/potted_oak_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockPottedOrangeTulip() {
        return get("models/block/potted_orange_tulip.json");
    }

    @Override
    public @Nullable ModelResource blockPottedOxeyeDaisy() {
        return get("models/block/potted_oxeye_daisy.json");
    }

    @Override
    public @Nullable ModelResource blockPottedPinkTulip() {
        return get("models/block/potted_pink_tulip.json");
    }

    @Override
    public @Nullable ModelResource blockPottedPoppy() {
        return get("models/block/potted_poppy.json");
    }

    @Override
    public @Nullable ModelResource blockPottedRedMushroom() {
        return get("models/block/potted_red_mushroom.json");
    }

    @Override
    public @Nullable ModelResource blockPottedRedTulip() {
        return get("models/block/potted_red_tulip.json");
    }

    @Override
    public @Nullable ModelResource blockPottedSpruceSapling() {
        return get("models/block/potted_spruce_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockPottedTorchflower() {
        return get("models/block/potted_torchflower.json");
    }

    @Override
    public @Nullable ModelResource blockPottedWarpedFungus() {
        return get("models/block/potted_warped_fungus.json");
    }

    @Override
    public @Nullable ModelResource blockPottedWarpedRoots() {
        return get("models/block/potted_warped_roots.json");
    }

    @Override
    public @Nullable ModelResource blockPottedWhiteTulip() {
        return get("models/block/potted_white_tulip.json");
    }

    @Override
    public @Nullable ModelResource blockPottedWitherRose() {
        return get("models/block/potted_wither_rose.json");
    }

    @Override
    public @Nullable ModelResource blockPowderSnow() {
        return get("models/block/powder_snow.json");
    }

    @Override
    public @Nullable ModelResource blockPowderSnowCauldronFull() {
        return get("models/block/powder_snow_cauldron_full.json");
    }

    @Override
    public @Nullable ModelResource blockPowderSnowCauldronLevel1() {
        return get("models/block/powder_snow_cauldron_level1.json");
    }

    @Override
    public @Nullable ModelResource blockPowderSnowCauldronLevel2() {
        return get("models/block/powder_snow_cauldron_level2.json");
    }

    @Override
    public @Nullable ModelResource blockPoweredRail() {
        return get("models/block/powered_rail.json");
    }

    @Override
    public @Nullable ModelResource blockPoweredRailOn() {
        return get("models/block/powered_rail_on.json");
    }

    @Override
    public @Nullable ModelResource blockPoweredRailOnRaisedNe() {
        return get("models/block/powered_rail_on_raised_ne.json");
    }

    @Override
    public @Nullable ModelResource blockPoweredRailOnRaisedSw() {
        return get("models/block/powered_rail_on_raised_sw.json");
    }

    @Override
    public @Nullable ModelResource blockPoweredRailRaisedNe() {
        return get("models/block/powered_rail_raised_ne.json");
    }

    @Override
    public @Nullable ModelResource blockPoweredRailRaisedSw() {
        return get("models/block/powered_rail_raised_sw.json");
    }

    @Override
    public @Nullable ModelResource blockPressurePlateDown() {
        return get("models/block/pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockPressurePlateUp() {
        return get("models/block/pressure_plate_up.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarine() {
        return get("models/block/prismarine.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineBrickSlab() {
        return get("models/block/prismarine_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineBrickSlabTop() {
        return get("models/block/prismarine_brick_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineBrickStairs() {
        return get("models/block/prismarine_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineBrickStairsInner() {
        return get("models/block/prismarine_brick_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineBrickStairsOuter() {
        return get("models/block/prismarine_brick_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineBricks() {
        return get("models/block/prismarine_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineSlab() {
        return get("models/block/prismarine_slab.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineSlabTop() {
        return get("models/block/prismarine_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineStairs() {
        return get("models/block/prismarine_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineStairsInner() {
        return get("models/block/prismarine_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineStairsOuter() {
        return get("models/block/prismarine_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineWallInventory() {
        return get("models/block/prismarine_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineWallPost() {
        return get("models/block/prismarine_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineWallSide() {
        return get("models/block/prismarine_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockPrismarineWallSideTall() {
        return get("models/block/prismarine_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockPumpkin() {
        return get("models/block/pumpkin.json");
    }

    @Override
    public @Nullable ModelResource blockPumpkinStemStage0() {
        return get("models/block/pumpkin_stem_stage0.json");
    }

    @Override
    public @Nullable ModelResource blockPumpkinStemStage1() {
        return get("models/block/pumpkin_stem_stage1.json");
    }

    @Override
    public @Nullable ModelResource blockPumpkinStemStage2() {
        return get("models/block/pumpkin_stem_stage2.json");
    }

    @Override
    public @Nullable ModelResource blockPumpkinStemStage3() {
        return get("models/block/pumpkin_stem_stage3.json");
    }

    @Override
    public @Nullable ModelResource blockPumpkinStemStage4() {
        return get("models/block/pumpkin_stem_stage4.json");
    }

    @Override
    public @Nullable ModelResource blockPumpkinStemStage5() {
        return get("models/block/pumpkin_stem_stage5.json");
    }

    @Override
    public @Nullable ModelResource blockPumpkinStemStage6() {
        return get("models/block/pumpkin_stem_stage6.json");
    }

    @Override
    public @Nullable ModelResource blockPumpkinStemStage7() {
        return get("models/block/pumpkin_stem_stage7.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleCandleCake() {
        return get("models/block/purple_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleCandleCakeLit() {
        return get("models/block/purple_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleCandleFourCandles() {
        return get("models/block/purple_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleCandleFourCandlesLit() {
        return get("models/block/purple_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleCandleOneCandle() {
        return get("models/block/purple_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleCandleOneCandleLit() {
        return get("models/block/purple_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleCandleThreeCandles() {
        return get("models/block/purple_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleCandleThreeCandlesLit() {
        return get("models/block/purple_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleCandleTwoCandles() {
        return get("models/block/purple_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleCandleTwoCandlesLit() {
        return get("models/block/purple_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleCarpet() {
        return get("models/block/purple_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleConcrete() {
        return get("models/block/purple_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleConcretePowder() {
        return get("models/block/purple_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleGlazedTerracotta() {
        return get("models/block/purple_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleShulkerBox() {
        return get("models/block/purple_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleStainedGlass() {
        return get("models/block/purple_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleStainedGlassPaneNoside() {
        return get("models/block/purple_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleStainedGlassPaneNosideAlt() {
        return get("models/block/purple_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleStainedGlassPanePost() {
        return get("models/block/purple_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleStainedGlassPaneSide() {
        return get("models/block/purple_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleStainedGlassPaneSideAlt() {
        return get("models/block/purple_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleTerracotta() {
        return get("models/block/purple_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockPurpleWool() {
        return get("models/block/purple_wool.json");
    }

    @Override
    public @Nullable ModelResource blockPurpurBlock() {
        return get("models/block/purpur_block.json");
    }

    @Override
    public @Nullable ModelResource blockPurpurPillar() {
        return get("models/block/purpur_pillar.json");
    }

    @Override
    public @Nullable ModelResource blockPurpurPillarHorizontal() {
        return get("models/block/purpur_pillar_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockPurpurSlab() {
        return get("models/block/purpur_slab.json");
    }

    @Override
    public @Nullable ModelResource blockPurpurSlabTop() {
        return get("models/block/purpur_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockPurpurStairs() {
        return get("models/block/purpur_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockPurpurStairsInner() {
        return get("models/block/purpur_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockPurpurStairsOuter() {
        return get("models/block/purpur_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockQuartzBlock() {
        return get("models/block/quartz_block.json");
    }

    @Override
    public @Nullable ModelResource blockQuartzBricks() {
        return get("models/block/quartz_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockQuartzPillar() {
        return get("models/block/quartz_pillar.json");
    }

    @Override
    public @Nullable ModelResource blockQuartzPillarHorizontal() {
        return get("models/block/quartz_pillar_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockQuartzSlab() {
        return get("models/block/quartz_slab.json");
    }

    @Override
    public @Nullable ModelResource blockQuartzSlabTop() {
        return get("models/block/quartz_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockQuartzStairs() {
        return get("models/block/quartz_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockQuartzStairsInner() {
        return get("models/block/quartz_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockQuartzStairsOuter() {
        return get("models/block/quartz_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockRail() {
        return get("models/block/rail.json");
    }

    @Override
    public @Nullable ModelResource blockRailCorner() {
        return get("models/block/rail_corner.json");
    }

    @Override
    public @Nullable ModelResource blockRailCurved() {
        return get("models/block/rail_curved.json");
    }

    @Override
    public @Nullable ModelResource blockRailFlat() {
        return get("models/block/rail_flat.json");
    }

    @Override
    public @Nullable ModelResource blockRailRaisedNe() {
        return get("models/block/rail_raised_ne.json");
    }

    @Override
    public @Nullable ModelResource blockRailRaisedSw() {
        return get("models/block/rail_raised_sw.json");
    }

    @Override
    public @Nullable ModelResource blockRawCopperBlock() {
        return get("models/block/raw_copper_block.json");
    }

    @Override
    public @Nullable ModelResource blockRawGoldBlock() {
        return get("models/block/raw_gold_block.json");
    }

    @Override
    public @Nullable ModelResource blockRawIronBlock() {
        return get("models/block/raw_iron_block.json");
    }

    @Override
    public @Nullable ModelResource blockRedCandleCake() {
        return get("models/block/red_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockRedCandleCakeLit() {
        return get("models/block/red_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockRedCandleFourCandles() {
        return get("models/block/red_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockRedCandleFourCandlesLit() {
        return get("models/block/red_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockRedCandleOneCandle() {
        return get("models/block/red_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockRedCandleOneCandleLit() {
        return get("models/block/red_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockRedCandleThreeCandles() {
        return get("models/block/red_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockRedCandleThreeCandlesLit() {
        return get("models/block/red_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockRedCandleTwoCandles() {
        return get("models/block/red_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockRedCandleTwoCandlesLit() {
        return get("models/block/red_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockRedCarpet() {
        return get("models/block/red_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockRedConcrete() {
        return get("models/block/red_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockRedConcretePowder() {
        return get("models/block/red_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockRedGlazedTerracotta() {
        return get("models/block/red_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockRedMushroom() {
        return get("models/block/red_mushroom.json");
    }

    @Override
    public @Nullable ModelResource blockRedMushroomBlock() {
        return get("models/block/red_mushroom_block.json");
    }

    @Override
    public @Nullable ModelResource blockRedMushroomBlockInventory() {
        return get("models/block/red_mushroom_block_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockRedNetherBrickSlab() {
        return get("models/block/red_nether_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource blockRedNetherBrickSlabTop() {
        return get("models/block/red_nether_brick_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockRedNetherBrickStairs() {
        return get("models/block/red_nether_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockRedNetherBrickStairsInner() {
        return get("models/block/red_nether_brick_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockRedNetherBrickStairsOuter() {
        return get("models/block/red_nether_brick_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockRedNetherBrickWallInventory() {
        return get("models/block/red_nether_brick_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockRedNetherBrickWallPost() {
        return get("models/block/red_nether_brick_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockRedNetherBrickWallSide() {
        return get("models/block/red_nether_brick_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockRedNetherBrickWallSideTall() {
        return get("models/block/red_nether_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockRedNetherBricks() {
        return get("models/block/red_nether_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockRedSand() {
        return get("models/block/red_sand.json");
    }

    @Override
    public @Nullable ModelResource blockRedSandstone() {
        return get("models/block/red_sandstone.json");
    }

    @Override
    public @Nullable ModelResource blockRedSandstoneSlab() {
        return get("models/block/red_sandstone_slab.json");
    }

    @Override
    public @Nullable ModelResource blockRedSandstoneSlabTop() {
        return get("models/block/red_sandstone_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockRedSandstoneStairs() {
        return get("models/block/red_sandstone_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockRedSandstoneStairsInner() {
        return get("models/block/red_sandstone_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockRedSandstoneStairsOuter() {
        return get("models/block/red_sandstone_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockRedSandstoneWallInventory() {
        return get("models/block/red_sandstone_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockRedSandstoneWallPost() {
        return get("models/block/red_sandstone_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockRedSandstoneWallSide() {
        return get("models/block/red_sandstone_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockRedSandstoneWallSideTall() {
        return get("models/block/red_sandstone_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockRedShulkerBox() {
        return get("models/block/red_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockRedStainedGlass() {
        return get("models/block/red_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockRedStainedGlassPaneNoside() {
        return get("models/block/red_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockRedStainedGlassPaneNosideAlt() {
        return get("models/block/red_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockRedStainedGlassPanePost() {
        return get("models/block/red_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockRedStainedGlassPaneSide() {
        return get("models/block/red_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockRedStainedGlassPaneSideAlt() {
        return get("models/block/red_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockRedTerracotta() {
        return get("models/block/red_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockRedTulip() {
        return get("models/block/red_tulip.json");
    }

    @Override
    public @Nullable ModelResource blockRedWool() {
        return get("models/block/red_wool.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneBlock() {
        return get("models/block/redstone_block.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneDustDot() {
        return get("models/block/redstone_dust_dot.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneDustSide() {
        return get("models/block/redstone_dust_side.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneDustSide0() {
        return get("models/block/redstone_dust_side0.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneDustSide1() {
        return get("models/block/redstone_dust_side1.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneDustSideAlt() {
        return get("models/block/redstone_dust_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneDustSideAlt0() {
        return get("models/block/redstone_dust_side_alt0.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneDustSideAlt1() {
        return get("models/block/redstone_dust_side_alt1.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneDustUp() {
        return get("models/block/redstone_dust_up.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneLamp() {
        return get("models/block/redstone_lamp.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneLampOn() {
        return get("models/block/redstone_lamp_on.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneOre() {
        return get("models/block/redstone_ore.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneTorch() {
        return get("models/block/redstone_torch.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneTorchOff() {
        return get("models/block/redstone_torch_off.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneWallTorch() {
        return get("models/block/redstone_wall_torch.json");
    }

    @Override
    public @Nullable ModelResource blockRedstoneWallTorchOff() {
        return get("models/block/redstone_wall_torch_off.json");
    }

    @Override
    public @Nullable ModelResource blockReinforcedDeepslate() {
        return get("models/block/reinforced_deepslate.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater1tick() {
        return get("models/block/repeater_1tick.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater1tickLocked() {
        return get("models/block/repeater_1tick_locked.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater1tickOn() {
        return get("models/block/repeater_1tick_on.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater1tickOnLocked() {
        return get("models/block/repeater_1tick_on_locked.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater2tick() {
        return get("models/block/repeater_2tick.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater2tickLocked() {
        return get("models/block/repeater_2tick_locked.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater2tickOn() {
        return get("models/block/repeater_2tick_on.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater2tickOnLocked() {
        return get("models/block/repeater_2tick_on_locked.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater3tick() {
        return get("models/block/repeater_3tick.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater3tickLocked() {
        return get("models/block/repeater_3tick_locked.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater3tickOn() {
        return get("models/block/repeater_3tick_on.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater3tickOnLocked() {
        return get("models/block/repeater_3tick_on_locked.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater4tick() {
        return get("models/block/repeater_4tick.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater4tickLocked() {
        return get("models/block/repeater_4tick_locked.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater4tickOn() {
        return get("models/block/repeater_4tick_on.json");
    }

    @Override
    public @Nullable ModelResource blockRepeater4tickOnLocked() {
        return get("models/block/repeater_4tick_on_locked.json");
    }

    @Override
    public @Nullable ModelResource blockRepeatingCommandBlock() {
        return get("models/block/repeating_command_block.json");
    }

    @Override
    public @Nullable ModelResource blockRepeatingCommandBlockConditional() {
        return get("models/block/repeating_command_block_conditional.json");
    }

    @Override
    public @Nullable ModelResource blockRespawnAnchor0() {
        return get("models/block/respawn_anchor_0.json");
    }

    @Override
    public @Nullable ModelResource blockRespawnAnchor1() {
        return get("models/block/respawn_anchor_1.json");
    }

    @Override
    public @Nullable ModelResource blockRespawnAnchor2() {
        return get("models/block/respawn_anchor_2.json");
    }

    @Override
    public @Nullable ModelResource blockRespawnAnchor3() {
        return get("models/block/respawn_anchor_3.json");
    }

    @Override
    public @Nullable ModelResource blockRespawnAnchor4() {
        return get("models/block/respawn_anchor_4.json");
    }

    @Override
    public @Nullable ModelResource blockRootedDirt() {
        return get("models/block/rooted_dirt.json");
    }

    @Override
    public @Nullable ModelResource blockRoseBushBottom() {
        return get("models/block/rose_bush_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockRoseBushTop() {
        return get("models/block/rose_bush_top.json");
    }

    @Override
    public @Nullable ModelResource blockSand() {
        return get("models/block/sand.json");
    }

    @Override
    public @Nullable ModelResource blockSandstone() {
        return get("models/block/sandstone.json");
    }

    @Override
    public @Nullable ModelResource blockSandstoneSlab() {
        return get("models/block/sandstone_slab.json");
    }

    @Override
    public @Nullable ModelResource blockSandstoneSlabTop() {
        return get("models/block/sandstone_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockSandstoneStairs() {
        return get("models/block/sandstone_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockSandstoneStairsInner() {
        return get("models/block/sandstone_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockSandstoneStairsOuter() {
        return get("models/block/sandstone_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockSandstoneWallInventory() {
        return get("models/block/sandstone_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockSandstoneWallPost() {
        return get("models/block/sandstone_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockSandstoneWallSide() {
        return get("models/block/sandstone_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockSandstoneWallSideTall() {
        return get("models/block/sandstone_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockScaffoldingStable() {
        return get("models/block/scaffolding_stable.json");
    }

    @Override
    public @Nullable ModelResource blockScaffoldingUnstable() {
        return get("models/block/scaffolding_unstable.json");
    }

    @Override
    public @Nullable ModelResource blockSculk() {
        return get("models/block/sculk.json");
    }

    @Override
    public @Nullable ModelResource blockSculkCatalyst() {
        return get("models/block/sculk_catalyst.json");
    }

    @Override
    public @Nullable ModelResource blockSculkCatalystBloom() {
        return get("models/block/sculk_catalyst_bloom.json");
    }

    @Override
    public @Nullable ModelResource blockSculkMirrored() {
        return get("models/block/sculk_mirrored.json");
    }

    @Override
    public @Nullable ModelResource blockSculkSensor() {
        return get("models/block/sculk_sensor.json");
    }

    @Override
    public @Nullable ModelResource blockSculkSensorActive() {
        return get("models/block/sculk_sensor_active.json");
    }

    @Override
    public @Nullable ModelResource blockSculkSensorInactive() {
        return get("models/block/sculk_sensor_inactive.json");
    }

    @Override
    public @Nullable ModelResource blockSculkShrieker() {
        return get("models/block/sculk_shrieker.json");
    }

    @Override
    public @Nullable ModelResource blockSculkShriekerCanSummon() {
        return get("models/block/sculk_shrieker_can_summon.json");
    }

    @Override
    public @Nullable ModelResource blockSculkVein() {
        return get("models/block/sculk_vein.json");
    }

    @Override
    public @Nullable ModelResource blockSeaLantern() {
        return get("models/block/sea_lantern.json");
    }

    @Override
    public @Nullable ModelResource blockSeaPickle() {
        return get("models/block/sea_pickle.json");
    }

    @Override
    public @Nullable ModelResource blockSeagrass() {
        return get("models/block/seagrass.json");
    }

    @Override
    public @Nullable ModelResource blockShortGrass() {
        return get("models/block/short_grass.json");
    }

    @Override
    public @Nullable ModelResource blockShroomlight() {
        return get("models/block/shroomlight.json");
    }

    @Override
    public @Nullable ModelResource blockShulkerBox() {
        return get("models/block/shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockSkull() {
        return get("models/block/skull.json");
    }

    @Override
    public @Nullable ModelResource blockSlab() {
        return get("models/block/slab.json");
    }

    @Override
    public @Nullable ModelResource blockSlabTop() {
        return get("models/block/slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockSlightlyCrackedTurtleEgg() {
        return get("models/block/slightly_cracked_turtle_egg.json");
    }

    @Override
    public @Nullable ModelResource blockSlimeBlock() {
        return get("models/block/slime_block.json");
    }

    @Override
    public @Nullable ModelResource blockSmallAmethystBud() {
        return get("models/block/small_amethyst_bud.json");
    }

    @Override
    public @Nullable ModelResource blockSmallDripleafBottom() {
        return get("models/block/small_dripleaf_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockSmallDripleafTop() {
        return get("models/block/small_dripleaf_top.json");
    }

    @Override
    public @Nullable ModelResource blockSmithingTable() {
        return get("models/block/smithing_table.json");
    }

    @Override
    public @Nullable ModelResource blockSmoker() {
        return get("models/block/smoker.json");
    }

    @Override
    public @Nullable ModelResource blockSmokerOn() {
        return get("models/block/smoker_on.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothBasalt() {
        return get("models/block/smooth_basalt.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothQuartz() {
        return get("models/block/smooth_quartz.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothQuartzSlab() {
        return get("models/block/smooth_quartz_slab.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothQuartzSlabTop() {
        return get("models/block/smooth_quartz_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothQuartzStairs() {
        return get("models/block/smooth_quartz_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothQuartzStairsInner() {
        return get("models/block/smooth_quartz_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothQuartzStairsOuter() {
        return get("models/block/smooth_quartz_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothRedSandstone() {
        return get("models/block/smooth_red_sandstone.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothRedSandstoneSlab() {
        return get("models/block/smooth_red_sandstone_slab.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothRedSandstoneSlabTop() {
        return get("models/block/smooth_red_sandstone_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothRedSandstoneStairs() {
        return get("models/block/smooth_red_sandstone_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothRedSandstoneStairsInner() {
        return get("models/block/smooth_red_sandstone_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothRedSandstoneStairsOuter() {
        return get("models/block/smooth_red_sandstone_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothSandstone() {
        return get("models/block/smooth_sandstone.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothSandstoneSlab() {
        return get("models/block/smooth_sandstone_slab.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothSandstoneSlabTop() {
        return get("models/block/smooth_sandstone_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothSandstoneStairs() {
        return get("models/block/smooth_sandstone_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothSandstoneStairsInner() {
        return get("models/block/smooth_sandstone_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothSandstoneStairsOuter() {
        return get("models/block/smooth_sandstone_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothStone() {
        return get("models/block/smooth_stone.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothStoneSlab() {
        return get("models/block/smooth_stone_slab.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothStoneSlabDouble() {
        return get("models/block/smooth_stone_slab_double.json");
    }

    @Override
    public @Nullable ModelResource blockSmoothStoneSlabTop() {
        return get("models/block/smooth_stone_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockSnifferEgg() {
        return get("models/block/sniffer_egg.json");
    }

    @Override
    public @Nullable ModelResource blockSnifferEggNotCracked() {
        return get("models/block/sniffer_egg_not_cracked.json");
    }

    @Override
    public @Nullable ModelResource blockSnifferEggSlightlyCracked() {
        return get("models/block/sniffer_egg_slightly_cracked.json");
    }

    @Override
    public @Nullable ModelResource blockSnifferEggVeryCracked() {
        return get("models/block/sniffer_egg_very_cracked.json");
    }

    @Override
    public @Nullable ModelResource blockSnowBlock() {
        return get("models/block/snow_block.json");
    }

    @Override
    public @Nullable ModelResource blockSnowHeight10() {
        return get("models/block/snow_height10.json");
    }

    @Override
    public @Nullable ModelResource blockSnowHeight12() {
        return get("models/block/snow_height12.json");
    }

    @Override
    public @Nullable ModelResource blockSnowHeight14() {
        return get("models/block/snow_height14.json");
    }

    @Override
    public @Nullable ModelResource blockSnowHeight2() {
        return get("models/block/snow_height2.json");
    }

    @Override
    public @Nullable ModelResource blockSnowHeight4() {
        return get("models/block/snow_height4.json");
    }

    @Override
    public @Nullable ModelResource blockSnowHeight6() {
        return get("models/block/snow_height6.json");
    }

    @Override
    public @Nullable ModelResource blockSnowHeight8() {
        return get("models/block/snow_height8.json");
    }

    @Override
    public @Nullable ModelResource blockSoulCampfire() {
        return get("models/block/soul_campfire.json");
    }

    @Override
    public @Nullable ModelResource blockSoulFireFloor0() {
        return get("models/block/soul_fire_floor0.json");
    }

    @Override
    public @Nullable ModelResource blockSoulFireFloor1() {
        return get("models/block/soul_fire_floor1.json");
    }

    @Override
    public @Nullable ModelResource blockSoulFireSide0() {
        return get("models/block/soul_fire_side0.json");
    }

    @Override
    public @Nullable ModelResource blockSoulFireSide1() {
        return get("models/block/soul_fire_side1.json");
    }

    @Override
    public @Nullable ModelResource blockSoulFireSideAlt0() {
        return get("models/block/soul_fire_side_alt0.json");
    }

    @Override
    public @Nullable ModelResource blockSoulFireSideAlt1() {
        return get("models/block/soul_fire_side_alt1.json");
    }

    @Override
    public @Nullable ModelResource blockSoulLantern() {
        return get("models/block/soul_lantern.json");
    }

    @Override
    public @Nullable ModelResource blockSoulLanternHanging() {
        return get("models/block/soul_lantern_hanging.json");
    }

    @Override
    public @Nullable ModelResource blockSoulSand() {
        return get("models/block/soul_sand.json");
    }

    @Override
    public @Nullable ModelResource blockSoulSoil() {
        return get("models/block/soul_soil.json");
    }

    @Override
    public @Nullable ModelResource blockSoulTorch() {
        return get("models/block/soul_torch.json");
    }

    @Override
    public @Nullable ModelResource blockSoulWallTorch() {
        return get("models/block/soul_wall_torch.json");
    }

    @Override
    public @Nullable ModelResource blockSpawner() {
        return get("models/block/spawner.json");
    }

    @Override
    public @Nullable ModelResource blockSponge() {
        return get("models/block/sponge.json");
    }

    @Override
    public @Nullable ModelResource blockSporeBlossom() {
        return get("models/block/spore_blossom.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceButton() {
        return get("models/block/spruce_button.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceButtonInventory() {
        return get("models/block/spruce_button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceButtonPressed() {
        return get("models/block/spruce_button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceDoorBottomLeft() {
        return get("models/block/spruce_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceDoorBottomLeftOpen() {
        return get("models/block/spruce_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceDoorBottomRight() {
        return get("models/block/spruce_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceDoorBottomRightOpen() {
        return get("models/block/spruce_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceDoorTopLeft() {
        return get("models/block/spruce_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceDoorTopLeftOpen() {
        return get("models/block/spruce_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceDoorTopRight() {
        return get("models/block/spruce_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceDoorTopRightOpen() {
        return get("models/block/spruce_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceFenceGate() {
        return get("models/block/spruce_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceFenceGateOpen() {
        return get("models/block/spruce_fence_gate_open.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceFenceGateWall() {
        return get("models/block/spruce_fence_gate_wall.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceFenceGateWallOpen() {
        return get("models/block/spruce_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceFenceInventory() {
        return get("models/block/spruce_fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceFencePost() {
        return get("models/block/spruce_fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceFenceSide() {
        return get("models/block/spruce_fence_side.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceHangingSign() {
        return get("models/block/spruce_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceLeaves() {
        return get("models/block/spruce_leaves.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceLog() {
        return get("models/block/spruce_log.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceLogHorizontal() {
        return get("models/block/spruce_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockSprucePlanks() {
        return get("models/block/spruce_planks.json");
    }

    @Override
    public @Nullable ModelResource blockSprucePressurePlate() {
        return get("models/block/spruce_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockSprucePressurePlateDown() {
        return get("models/block/spruce_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceSapling() {
        return get("models/block/spruce_sapling.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceSign() {
        return get("models/block/spruce_sign.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceSlab() {
        return get("models/block/spruce_slab.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceSlabTop() {
        return get("models/block/spruce_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceStairs() {
        return get("models/block/spruce_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceStairsInner() {
        return get("models/block/spruce_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceStairsOuter() {
        return get("models/block/spruce_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceTrapdoorBottom() {
        return get("models/block/spruce_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceTrapdoorOpen() {
        return get("models/block/spruce_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceTrapdoorTop() {
        return get("models/block/spruce_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockSpruceWood() {
        return get("models/block/spruce_wood.json");
    }

    @Override
    public @Nullable ModelResource blockStairs() {
        return get("models/block/stairs.json");
    }

    @Override
    public @Nullable ModelResource blockStemFruit() {
        return get("models/block/stem_fruit.json");
    }

    @Override
    public @Nullable ModelResource blockStemGrowth0() {
        return get("models/block/stem_growth0.json");
    }

    @Override
    public @Nullable ModelResource blockStemGrowth1() {
        return get("models/block/stem_growth1.json");
    }

    @Override
    public @Nullable ModelResource blockStemGrowth2() {
        return get("models/block/stem_growth2.json");
    }

    @Override
    public @Nullable ModelResource blockStemGrowth3() {
        return get("models/block/stem_growth3.json");
    }

    @Override
    public @Nullable ModelResource blockStemGrowth4() {
        return get("models/block/stem_growth4.json");
    }

    @Override
    public @Nullable ModelResource blockStemGrowth5() {
        return get("models/block/stem_growth5.json");
    }

    @Override
    public @Nullable ModelResource blockStemGrowth6() {
        return get("models/block/stem_growth6.json");
    }

    @Override
    public @Nullable ModelResource blockStemGrowth7() {
        return get("models/block/stem_growth7.json");
    }

    @Override
    public @Nullable ModelResource blockStickyPiston() {
        return get("models/block/sticky_piston.json");
    }

    @Override
    public @Nullable ModelResource blockStickyPistonInventory() {
        return get("models/block/sticky_piston_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockStone() {
        return get("models/block/stone.json");
    }

    @Override
    public @Nullable ModelResource blockStoneBrickSlab() {
        return get("models/block/stone_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource blockStoneBrickSlabTop() {
        return get("models/block/stone_brick_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockStoneBrickStairs() {
        return get("models/block/stone_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockStoneBrickStairsInner() {
        return get("models/block/stone_brick_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockStoneBrickStairsOuter() {
        return get("models/block/stone_brick_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockStoneBrickWallInventory() {
        return get("models/block/stone_brick_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockStoneBrickWallPost() {
        return get("models/block/stone_brick_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockStoneBrickWallSide() {
        return get("models/block/stone_brick_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockStoneBrickWallSideTall() {
        return get("models/block/stone_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockStoneBricks() {
        return get("models/block/stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockStoneButton() {
        return get("models/block/stone_button.json");
    }

    @Override
    public @Nullable ModelResource blockStoneButtonInventory() {
        return get("models/block/stone_button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockStoneButtonPressed() {
        return get("models/block/stone_button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockStoneMirrored() {
        return get("models/block/stone_mirrored.json");
    }

    @Override
    public @Nullable ModelResource blockStonePressurePlate() {
        return get("models/block/stone_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockStonePressurePlateDown() {
        return get("models/block/stone_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockStoneSlab() {
        return get("models/block/stone_slab.json");
    }

    @Override
    public @Nullable ModelResource blockStoneSlabTop() {
        return get("models/block/stone_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockStoneStairs() {
        return get("models/block/stone_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockStoneStairsInner() {
        return get("models/block/stone_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockStoneStairsOuter() {
        return get("models/block/stone_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockStonecutter() {
        return get("models/block/stonecutter.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedAcaciaLog() {
        return get("models/block/stripped_acacia_log.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedAcaciaLogHorizontal() {
        return get("models/block/stripped_acacia_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedAcaciaWood() {
        return get("models/block/stripped_acacia_wood.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedBambooBlock() {
        return get("models/block/stripped_bamboo_block.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedBambooBlockX() {
        return get("models/block/stripped_bamboo_block_x.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedBambooBlockY() {
        return get("models/block/stripped_bamboo_block_y.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedBambooBlockZ() {
        return get("models/block/stripped_bamboo_block_z.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedBirchLog() {
        return get("models/block/stripped_birch_log.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedBirchLogHorizontal() {
        return get("models/block/stripped_birch_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedBirchWood() {
        return get("models/block/stripped_birch_wood.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedCherryLog() {
        return get("models/block/stripped_cherry_log.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedCherryLogX() {
        return get("models/block/stripped_cherry_log_x.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedCherryLogY() {
        return get("models/block/stripped_cherry_log_y.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedCherryLogZ() {
        return get("models/block/stripped_cherry_log_z.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedCherryWood() {
        return get("models/block/stripped_cherry_wood.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedCrimsonHyphae() {
        return get("models/block/stripped_crimson_hyphae.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedCrimsonStem() {
        return get("models/block/stripped_crimson_stem.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedDarkOakLog() {
        return get("models/block/stripped_dark_oak_log.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedDarkOakLogHorizontal() {
        return get("models/block/stripped_dark_oak_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedDarkOakWood() {
        return get("models/block/stripped_dark_oak_wood.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedJungleLog() {
        return get("models/block/stripped_jungle_log.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedJungleLogHorizontal() {
        return get("models/block/stripped_jungle_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedJungleWood() {
        return get("models/block/stripped_jungle_wood.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedMangroveLog() {
        return get("models/block/stripped_mangrove_log.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedMangroveLogHorizontal() {
        return get("models/block/stripped_mangrove_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedMangroveWood() {
        return get("models/block/stripped_mangrove_wood.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedOakLog() {
        return get("models/block/stripped_oak_log.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedOakLogHorizontal() {
        return get("models/block/stripped_oak_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedOakWood() {
        return get("models/block/stripped_oak_wood.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedSpruceLog() {
        return get("models/block/stripped_spruce_log.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedSpruceLogHorizontal() {
        return get("models/block/stripped_spruce_log_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedSpruceWood() {
        return get("models/block/stripped_spruce_wood.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedWarpedHyphae() {
        return get("models/block/stripped_warped_hyphae.json");
    }

    @Override
    public @Nullable ModelResource blockStrippedWarpedStem() {
        return get("models/block/stripped_warped_stem.json");
    }

    @Override
    public @Nullable ModelResource blockStructureBlock() {
        return get("models/block/structure_block.json");
    }

    @Override
    public @Nullable ModelResource blockStructureBlockCorner() {
        return get("models/block/structure_block_corner.json");
    }

    @Override
    public @Nullable ModelResource blockStructureBlockData() {
        return get("models/block/structure_block_data.json");
    }

    @Override
    public @Nullable ModelResource blockStructureBlockLoad() {
        return get("models/block/structure_block_load.json");
    }

    @Override
    public @Nullable ModelResource blockStructureBlockSave() {
        return get("models/block/structure_block_save.json");
    }

    @Override
    public @Nullable ModelResource blockStructureVoid() {
        return get("models/block/structure_void.json");
    }

    @Override
    public @Nullable ModelResource blockSugarCane() {
        return get("models/block/sugar_cane.json");
    }

    @Override
    public @Nullable ModelResource blockSunflowerBottom() {
        return get("models/block/sunflower_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockSunflowerTop() {
        return get("models/block/sunflower_top.json");
    }

    @Override
    public @Nullable ModelResource blockSuspiciousGravel0() {
        return get("models/block/suspicious_gravel_0.json");
    }

    @Override
    public @Nullable ModelResource blockSuspiciousGravel1() {
        return get("models/block/suspicious_gravel_1.json");
    }

    @Override
    public @Nullable ModelResource blockSuspiciousGravel2() {
        return get("models/block/suspicious_gravel_2.json");
    }

    @Override
    public @Nullable ModelResource blockSuspiciousGravel3() {
        return get("models/block/suspicious_gravel_3.json");
    }

    @Override
    public @Nullable ModelResource blockSuspiciousSand0() {
        return get("models/block/suspicious_sand_0.json");
    }

    @Override
    public @Nullable ModelResource blockSuspiciousSand1() {
        return get("models/block/suspicious_sand_1.json");
    }

    @Override
    public @Nullable ModelResource blockSuspiciousSand2() {
        return get("models/block/suspicious_sand_2.json");
    }

    @Override
    public @Nullable ModelResource blockSuspiciousSand3() {
        return get("models/block/suspicious_sand_3.json");
    }

    @Override
    public @Nullable ModelResource blockSweetBerryBushStage0() {
        return get("models/block/sweet_berry_bush_stage0.json");
    }

    @Override
    public @Nullable ModelResource blockSweetBerryBushStage1() {
        return get("models/block/sweet_berry_bush_stage1.json");
    }

    @Override
    public @Nullable ModelResource blockSweetBerryBushStage2() {
        return get("models/block/sweet_berry_bush_stage2.json");
    }

    @Override
    public @Nullable ModelResource blockSweetBerryBushStage3() {
        return get("models/block/sweet_berry_bush_stage3.json");
    }

    @Override
    public @Nullable ModelResource blockTallGrassBottom() {
        return get("models/block/tall_grass_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockTallGrassTop() {
        return get("models/block/tall_grass_top.json");
    }

    @Override
    public @Nullable ModelResource blockTallSeagrassBottom() {
        return get("models/block/tall_seagrass_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockTallSeagrassTop() {
        return get("models/block/tall_seagrass_top.json");
    }

    @Override
    public @Nullable ModelResource blockTarget() {
        return get("models/block/target.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateAnvil() {
        return get("models/block/template_anvil.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateAzalea() {
        return get("models/block/template_azalea.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateCakeWithCandle() {
        return get("models/block/template_cake_with_candle.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateCampfire() {
        return get("models/block/template_campfire.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateCandle() {
        return get("models/block/template_candle.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateCauldronFull() {
        return get("models/block/template_cauldron_full.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateCauldronLevel1() {
        return get("models/block/template_cauldron_level1.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateCauldronLevel2() {
        return get("models/block/template_cauldron_level2.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateChiseledBookshelfSlotBottomLeft() {
        return get("models/block/template_chiseled_bookshelf_slot_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateChiseledBookshelfSlotBottomMid() {
        return get("models/block/template_chiseled_bookshelf_slot_bottom_mid.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateChiseledBookshelfSlotBottomRight() {
        return get("models/block/template_chiseled_bookshelf_slot_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateChiseledBookshelfSlotTopLeft() {
        return get("models/block/template_chiseled_bookshelf_slot_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateChiseledBookshelfSlotTopMid() {
        return get("models/block/template_chiseled_bookshelf_slot_top_mid.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateChiseledBookshelfSlotTopRight() {
        return get("models/block/template_chiseled_bookshelf_slot_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateChorusFlower() {
        return get("models/block/template_chorus_flower.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateCommandBlock() {
        return get("models/block/template_command_block.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateCustomFenceGate() {
        return get("models/block/template_custom_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateCustomFenceGateOpen() {
        return get("models/block/template_custom_fence_gate_open.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateCustomFenceGateWall() {
        return get("models/block/template_custom_fence_gate_wall.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateCustomFenceGateWallOpen() {
        return get("models/block/template_custom_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateDaylightDetector() {
        return get("models/block/template_daylight_detector.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateFarmland() {
        return get("models/block/template_farmland.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateFenceGate() {
        return get("models/block/template_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateFenceGateOpen() {
        return get("models/block/template_fence_gate_open.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateFenceGateWall() {
        return get("models/block/template_fence_gate_wall.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateFenceGateWallOpen() {
        return get("models/block/template_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateFireFloor() {
        return get("models/block/template_fire_floor.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateFireSide() {
        return get("models/block/template_fire_side.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateFireSideAlt() {
        return get("models/block/template_fire_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateFireUp() {
        return get("models/block/template_fire_up.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateFireUpAlt() {
        return get("models/block/template_fire_up_alt.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateFourCandles() {
        return get("models/block/template_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateFourTurtleEggs() {
        return get("models/block/template_four_turtle_eggs.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateGlassPaneNoside() {
        return get("models/block/template_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateGlassPaneNosideAlt() {
        return get("models/block/template_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateGlassPanePost() {
        return get("models/block/template_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateGlassPaneSide() {
        return get("models/block/template_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateGlassPaneSideAlt() {
        return get("models/block/template_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateGlazedTerracotta() {
        return get("models/block/template_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateHangingLantern() {
        return get("models/block/template_hanging_lantern.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateItemFrame() {
        return get("models/block/template_item_frame.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateItemFrameMap() {
        return get("models/block/template_item_frame_map.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateLantern() {
        return get("models/block/template_lantern.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateOrientableTrapdoorBottom() {
        return get("models/block/template_orientable_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateOrientableTrapdoorOpen() {
        return get("models/block/template_orientable_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateOrientableTrapdoorTop() {
        return get("models/block/template_orientable_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockTemplatePiston() {
        return get("models/block/template_piston.json");
    }

    @Override
    public @Nullable ModelResource blockTemplatePistonHead() {
        return get("models/block/template_piston_head.json");
    }

    @Override
    public @Nullable ModelResource blockTemplatePistonHeadShort() {
        return get("models/block/template_piston_head_short.json");
    }

    @Override
    public @Nullable ModelResource blockTemplatePottedAzaleaBush() {
        return get("models/block/template_potted_azalea_bush.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateRailRaisedNe() {
        return get("models/block/template_rail_raised_ne.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateRailRaisedSw() {
        return get("models/block/template_rail_raised_sw.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateSculkShrieker() {
        return get("models/block/template_sculk_shrieker.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateSeagrass() {
        return get("models/block/template_seagrass.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateSingleFace() {
        return get("models/block/template_single_face.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateThreeCandles() {
        return get("models/block/template_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateThreeTurtleEggs() {
        return get("models/block/template_three_turtle_eggs.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateTorch() {
        return get("models/block/template_torch.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateTorchWall() {
        return get("models/block/template_torch_wall.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateTrapdoorBottom() {
        return get("models/block/template_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateTrapdoorOpen() {
        return get("models/block/template_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateTrapdoorTop() {
        return get("models/block/template_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateTurtleEgg() {
        return get("models/block/template_turtle_egg.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateTwoCandles() {
        return get("models/block/template_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateTwoTurtleEggs() {
        return get("models/block/template_two_turtle_eggs.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateVault() {
        return get("models/block/template_vault.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateWallPost() {
        return get("models/block/template_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateWallSide() {
        return get("models/block/template_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockTemplateWallSideTall() {
        return get("models/block/template_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockTerracotta() {
        return get("models/block/terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockThinBlock() {
        return get("models/block/thin_block.json");
    }

    @Override
    public @Nullable ModelResource blockThreeDeadSeaPickles() {
        return get("models/block/three_dead_sea_pickles.json");
    }

    @Override
    public @Nullable ModelResource blockThreeSeaPickles() {
        return get("models/block/three_sea_pickles.json");
    }

    @Override
    public @Nullable ModelResource blockThreeSlightlyCrackedTurtleEggs() {
        return get("models/block/three_slightly_cracked_turtle_eggs.json");
    }

    @Override
    public @Nullable ModelResource blockThreeTurtleEggs() {
        return get("models/block/three_turtle_eggs.json");
    }

    @Override
    public @Nullable ModelResource blockThreeVeryCrackedTurtleEggs() {
        return get("models/block/three_very_cracked_turtle_eggs.json");
    }

    @Override
    public @Nullable ModelResource blockTintedCross() {
        return get("models/block/tinted_cross.json");
    }

    @Override
    public @Nullable ModelResource blockTintedFlowerPotCross() {
        return get("models/block/tinted_flower_pot_cross.json");
    }

    @Override
    public @Nullable ModelResource blockTintedGlass() {
        return get("models/block/tinted_glass.json");
    }

    @Override
    public @Nullable ModelResource blockTnt() {
        return get("models/block/tnt.json");
    }

    @Override
    public @Nullable ModelResource blockTorch() {
        return get("models/block/torch.json");
    }

    @Override
    public @Nullable ModelResource blockTorchflower() {
        return get("models/block/torchflower.json");
    }

    @Override
    public @Nullable ModelResource blockTorchflowerCropStage0() {
        return get("models/block/torchflower_crop_stage0.json");
    }

    @Override
    public @Nullable ModelResource blockTorchflowerCropStage1() {
        return get("models/block/torchflower_crop_stage1.json");
    }

    @Override
    public @Nullable ModelResource blockTrialSpawner() {
        return get("models/block/trial_spawner.json");
    }

    @Override
    public @Nullable ModelResource blockTrialSpawnerActive() {
        return get("models/block/trial_spawner_active.json");
    }

    @Override
    public @Nullable ModelResource blockTrialSpawnerActiveOminous() {
        return get("models/block/trial_spawner_active_ominous.json");
    }

    @Override
    public @Nullable ModelResource blockTrialSpawnerEjectingReward() {
        return get("models/block/trial_spawner_ejecting_reward.json");
    }

    @Override
    public @Nullable ModelResource blockTrialSpawnerEjectingRewardOminous() {
        return get("models/block/trial_spawner_ejecting_reward_ominous.json");
    }

    @Override
    public @Nullable ModelResource blockTrialSpawnerInactiveOminous() {
        return get("models/block/trial_spawner_inactive_ominous.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireAttachedN() {
        return get("models/block/tripwire_attached_n.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireAttachedNe() {
        return get("models/block/tripwire_attached_ne.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireAttachedNs() {
        return get("models/block/tripwire_attached_ns.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireAttachedNse() {
        return get("models/block/tripwire_attached_nse.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireAttachedNsew() {
        return get("models/block/tripwire_attached_nsew.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireHook() {
        return get("models/block/tripwire_hook.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireHookAttached() {
        return get("models/block/tripwire_hook_attached.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireHookAttachedOn() {
        return get("models/block/tripwire_hook_attached_on.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireHookOn() {
        return get("models/block/tripwire_hook_on.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireN() {
        return get("models/block/tripwire_n.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireNe() {
        return get("models/block/tripwire_ne.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireNs() {
        return get("models/block/tripwire_ns.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireNse() {
        return get("models/block/tripwire_nse.json");
    }

    @Override
    public @Nullable ModelResource blockTripwireNsew() {
        return get("models/block/tripwire_nsew.json");
    }

    @Override
    public @Nullable ModelResource blockTubeCoral() {
        return get("models/block/tube_coral.json");
    }

    @Override
    public @Nullable ModelResource blockTubeCoralBlock() {
        return get("models/block/tube_coral_block.json");
    }

    @Override
    public @Nullable ModelResource blockTubeCoralFan() {
        return get("models/block/tube_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource blockTubeCoralWallFan() {
        return get("models/block/tube_coral_wall_fan.json");
    }

    @Override
    public @Nullable ModelResource blockTuff() {
        return get("models/block/tuff.json");
    }

    @Override
    public @Nullable ModelResource blockTuffBrickSlab() {
        return get("models/block/tuff_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource blockTuffBrickSlabTop() {
        return get("models/block/tuff_brick_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockTuffBrickStairs() {
        return get("models/block/tuff_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockTuffBrickStairsInner() {
        return get("models/block/tuff_brick_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockTuffBrickStairsOuter() {
        return get("models/block/tuff_brick_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockTuffBrickWallInventory() {
        return get("models/block/tuff_brick_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockTuffBrickWallPost() {
        return get("models/block/tuff_brick_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockTuffBrickWallSide() {
        return get("models/block/tuff_brick_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockTuffBrickWallSideTall() {
        return get("models/block/tuff_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockTuffBricks() {
        return get("models/block/tuff_bricks.json");
    }

    @Override
    public @Nullable ModelResource blockTuffSlab() {
        return get("models/block/tuff_slab.json");
    }

    @Override
    public @Nullable ModelResource blockTuffSlabTop() {
        return get("models/block/tuff_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockTuffStairs() {
        return get("models/block/tuff_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockTuffStairsInner() {
        return get("models/block/tuff_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockTuffStairsOuter() {
        return get("models/block/tuff_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockTuffWallInventory() {
        return get("models/block/tuff_wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockTuffWallPost() {
        return get("models/block/tuff_wall_post.json");
    }

    @Override
    public @Nullable ModelResource blockTuffWallSide() {
        return get("models/block/tuff_wall_side.json");
    }

    @Override
    public @Nullable ModelResource blockTuffWallSideTall() {
        return get("models/block/tuff_wall_side_tall.json");
    }

    @Override
    public @Nullable ModelResource blockTurtleEgg() {
        return get("models/block/turtle_egg.json");
    }

    @Override
    public @Nullable ModelResource blockTwistingVines() {
        return get("models/block/twisting_vines.json");
    }

    @Override
    public @Nullable ModelResource blockTwistingVinesPlant() {
        return get("models/block/twisting_vines_plant.json");
    }

    @Override
    public @Nullable ModelResource blockTwoDeadSeaPickles() {
        return get("models/block/two_dead_sea_pickles.json");
    }

    @Override
    public @Nullable ModelResource blockTwoSeaPickles() {
        return get("models/block/two_sea_pickles.json");
    }

    @Override
    public @Nullable ModelResource blockTwoSlightlyCrackedTurtleEggs() {
        return get("models/block/two_slightly_cracked_turtle_eggs.json");
    }

    @Override
    public @Nullable ModelResource blockTwoTurtleEggs() {
        return get("models/block/two_turtle_eggs.json");
    }

    @Override
    public @Nullable ModelResource blockTwoVeryCrackedTurtleEggs() {
        return get("models/block/two_very_cracked_turtle_eggs.json");
    }

    @Override
    public @Nullable ModelResource blockVault() {
        return get("models/block/vault.json");
    }

    @Override
    public @Nullable ModelResource blockVaultActive() {
        return get("models/block/vault_active.json");
    }

    @Override
    public @Nullable ModelResource blockVaultActiveOminous() {
        return get("models/block/vault_active_ominous.json");
    }

    @Override
    public @Nullable ModelResource blockVaultEjectingReward() {
        return get("models/block/vault_ejecting_reward.json");
    }

    @Override
    public @Nullable ModelResource blockVaultEjectingRewardOminous() {
        return get("models/block/vault_ejecting_reward_ominous.json");
    }

    @Override
    public @Nullable ModelResource blockVaultOminous() {
        return get("models/block/vault_ominous.json");
    }

    @Override
    public @Nullable ModelResource blockVaultUnlocking() {
        return get("models/block/vault_unlocking.json");
    }

    @Override
    public @Nullable ModelResource blockVaultUnlockingOminous() {
        return get("models/block/vault_unlocking_ominous.json");
    }

    @Override
    public @Nullable ModelResource blockVerdantFroglight() {
        return get("models/block/verdant_froglight.json");
    }

    @Override
    public @Nullable ModelResource blockVerdantFroglightHorizontal() {
        return get("models/block/verdant_froglight_horizontal.json");
    }

    @Override
    public @Nullable ModelResource blockVeryCrackedTurtleEgg() {
        return get("models/block/very_cracked_turtle_egg.json");
    }

    @Override
    public @Nullable ModelResource blockVine() {
        return get("models/block/vine.json");
    }

    @Override
    public @Nullable ModelResource blockWallInventory() {
        return get("models/block/wall_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockWallTorch() {
        return get("models/block/wall_torch.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedButton() {
        return get("models/block/warped_button.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedButtonInventory() {
        return get("models/block/warped_button_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedButtonPressed() {
        return get("models/block/warped_button_pressed.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedDoorBottomLeft() {
        return get("models/block/warped_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedDoorBottomLeftOpen() {
        return get("models/block/warped_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedDoorBottomRight() {
        return get("models/block/warped_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedDoorBottomRightOpen() {
        return get("models/block/warped_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedDoorTopLeft() {
        return get("models/block/warped_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedDoorTopLeftOpen() {
        return get("models/block/warped_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedDoorTopRight() {
        return get("models/block/warped_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedDoorTopRightOpen() {
        return get("models/block/warped_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedFenceGate() {
        return get("models/block/warped_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedFenceGateOpen() {
        return get("models/block/warped_fence_gate_open.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedFenceGateWall() {
        return get("models/block/warped_fence_gate_wall.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedFenceGateWallOpen() {
        return get("models/block/warped_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedFenceInventory() {
        return get("models/block/warped_fence_inventory.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedFencePost() {
        return get("models/block/warped_fence_post.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedFenceSide() {
        return get("models/block/warped_fence_side.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedFungus() {
        return get("models/block/warped_fungus.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedHangingSign() {
        return get("models/block/warped_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedHyphae() {
        return get("models/block/warped_hyphae.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedNylium() {
        return get("models/block/warped_nylium.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedPlanks() {
        return get("models/block/warped_planks.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedPressurePlate() {
        return get("models/block/warped_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedPressurePlateDown() {
        return get("models/block/warped_pressure_plate_down.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedRoots() {
        return get("models/block/warped_roots.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedSign() {
        return get("models/block/warped_sign.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedSlab() {
        return get("models/block/warped_slab.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedSlabTop() {
        return get("models/block/warped_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedStairs() {
        return get("models/block/warped_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedStairsInner() {
        return get("models/block/warped_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedStairsOuter() {
        return get("models/block/warped_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedStem() {
        return get("models/block/warped_stem.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedTrapdoorBottom() {
        return get("models/block/warped_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedTrapdoorOpen() {
        return get("models/block/warped_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedTrapdoorTop() {
        return get("models/block/warped_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockWarpedWartBlock() {
        return get("models/block/warped_wart_block.json");
    }

    @Override
    public @Nullable ModelResource blockWater() {
        return get("models/block/water.json");
    }

    @Override
    public @Nullable ModelResource blockWaterCauldronFull() {
        return get("models/block/water_cauldron_full.json");
    }

    @Override
    public @Nullable ModelResource blockWaterCauldronLevel1() {
        return get("models/block/water_cauldron_level1.json");
    }

    @Override
    public @Nullable ModelResource blockWaterCauldronLevel2() {
        return get("models/block/water_cauldron_level2.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredChiseledCopper() {
        return get("models/block/weathered_chiseled_copper.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopper() {
        return get("models/block/weathered_copper.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperBulb() {
        return get("models/block/weathered_copper_bulb.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperBulbLit() {
        return get("models/block/weathered_copper_bulb_lit.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperBulbLitPowered() {
        return get("models/block/weathered_copper_bulb_lit_powered.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperBulbPowered() {
        return get("models/block/weathered_copper_bulb_powered.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperDoorBottomLeft() {
        return get("models/block/weathered_copper_door_bottom_left.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperDoorBottomLeftOpen() {
        return get("models/block/weathered_copper_door_bottom_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperDoorBottomRight() {
        return get("models/block/weathered_copper_door_bottom_right.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperDoorBottomRightOpen() {
        return get("models/block/weathered_copper_door_bottom_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperDoorTopLeft() {
        return get("models/block/weathered_copper_door_top_left.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperDoorTopLeftOpen() {
        return get("models/block/weathered_copper_door_top_left_open.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperDoorTopRight() {
        return get("models/block/weathered_copper_door_top_right.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperDoorTopRightOpen() {
        return get("models/block/weathered_copper_door_top_right_open.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperGrate() {
        return get("models/block/weathered_copper_grate.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperTrapdoorBottom() {
        return get("models/block/weathered_copper_trapdoor_bottom.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperTrapdoorOpen() {
        return get("models/block/weathered_copper_trapdoor_open.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCopperTrapdoorTop() {
        return get("models/block/weathered_copper_trapdoor_top.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCutCopper() {
        return get("models/block/weathered_cut_copper.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCutCopperSlab() {
        return get("models/block/weathered_cut_copper_slab.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCutCopperSlabTop() {
        return get("models/block/weathered_cut_copper_slab_top.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCutCopperStairs() {
        return get("models/block/weathered_cut_copper_stairs.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCutCopperStairsInner() {
        return get("models/block/weathered_cut_copper_stairs_inner.json");
    }

    @Override
    public @Nullable ModelResource blockWeatheredCutCopperStairsOuter() {
        return get("models/block/weathered_cut_copper_stairs_outer.json");
    }

    @Override
    public @Nullable ModelResource blockWeepingVines() {
        return get("models/block/weeping_vines.json");
    }

    @Override
    public @Nullable ModelResource blockWeepingVinesPlant() {
        return get("models/block/weeping_vines_plant.json");
    }

    @Override
    public @Nullable ModelResource blockWetSponge() {
        return get("models/block/wet_sponge.json");
    }

    @Override
    public @Nullable ModelResource blockWheatStage0() {
        return get("models/block/wheat_stage0.json");
    }

    @Override
    public @Nullable ModelResource blockWheatStage1() {
        return get("models/block/wheat_stage1.json");
    }

    @Override
    public @Nullable ModelResource blockWheatStage2() {
        return get("models/block/wheat_stage2.json");
    }

    @Override
    public @Nullable ModelResource blockWheatStage3() {
        return get("models/block/wheat_stage3.json");
    }

    @Override
    public @Nullable ModelResource blockWheatStage4() {
        return get("models/block/wheat_stage4.json");
    }

    @Override
    public @Nullable ModelResource blockWheatStage5() {
        return get("models/block/wheat_stage5.json");
    }

    @Override
    public @Nullable ModelResource blockWheatStage6() {
        return get("models/block/wheat_stage6.json");
    }

    @Override
    public @Nullable ModelResource blockWheatStage7() {
        return get("models/block/wheat_stage7.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteCandleCake() {
        return get("models/block/white_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteCandleCakeLit() {
        return get("models/block/white_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteCandleFourCandles() {
        return get("models/block/white_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteCandleFourCandlesLit() {
        return get("models/block/white_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteCandleOneCandle() {
        return get("models/block/white_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteCandleOneCandleLit() {
        return get("models/block/white_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteCandleThreeCandles() {
        return get("models/block/white_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteCandleThreeCandlesLit() {
        return get("models/block/white_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteCandleTwoCandles() {
        return get("models/block/white_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteCandleTwoCandlesLit() {
        return get("models/block/white_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteCarpet() {
        return get("models/block/white_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteConcrete() {
        return get("models/block/white_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteConcretePowder() {
        return get("models/block/white_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteGlazedTerracotta() {
        return get("models/block/white_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteShulkerBox() {
        return get("models/block/white_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteStainedGlass() {
        return get("models/block/white_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteStainedGlassPaneNoside() {
        return get("models/block/white_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteStainedGlassPaneNosideAlt() {
        return get("models/block/white_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteStainedGlassPanePost() {
        return get("models/block/white_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteStainedGlassPaneSide() {
        return get("models/block/white_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteStainedGlassPaneSideAlt() {
        return get("models/block/white_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteTerracotta() {
        return get("models/block/white_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteTulip() {
        return get("models/block/white_tulip.json");
    }

    @Override
    public @Nullable ModelResource blockWhiteWool() {
        return get("models/block/white_wool.json");
    }

    @Override
    public @Nullable ModelResource blockWitherRose() {
        return get("models/block/wither_rose.json");
    }

    @Override
    public @Nullable ModelResource blockYellowCandleCake() {
        return get("models/block/yellow_candle_cake.json");
    }

    @Override
    public @Nullable ModelResource blockYellowCandleCakeLit() {
        return get("models/block/yellow_candle_cake_lit.json");
    }

    @Override
    public @Nullable ModelResource blockYellowCandleFourCandles() {
        return get("models/block/yellow_candle_four_candles.json");
    }

    @Override
    public @Nullable ModelResource blockYellowCandleFourCandlesLit() {
        return get("models/block/yellow_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockYellowCandleOneCandle() {
        return get("models/block/yellow_candle_one_candle.json");
    }

    @Override
    public @Nullable ModelResource blockYellowCandleOneCandleLit() {
        return get("models/block/yellow_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable ModelResource blockYellowCandleThreeCandles() {
        return get("models/block/yellow_candle_three_candles.json");
    }

    @Override
    public @Nullable ModelResource blockYellowCandleThreeCandlesLit() {
        return get("models/block/yellow_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockYellowCandleTwoCandles() {
        return get("models/block/yellow_candle_two_candles.json");
    }

    @Override
    public @Nullable ModelResource blockYellowCandleTwoCandlesLit() {
        return get("models/block/yellow_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable ModelResource blockYellowCarpet() {
        return get("models/block/yellow_carpet.json");
    }

    @Override
    public @Nullable ModelResource blockYellowConcrete() {
        return get("models/block/yellow_concrete.json");
    }

    @Override
    public @Nullable ModelResource blockYellowConcretePowder() {
        return get("models/block/yellow_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource blockYellowGlazedTerracotta() {
        return get("models/block/yellow_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockYellowShulkerBox() {
        return get("models/block/yellow_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource blockYellowStainedGlass() {
        return get("models/block/yellow_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource blockYellowStainedGlassPaneNoside() {
        return get("models/block/yellow_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable ModelResource blockYellowStainedGlassPaneNosideAlt() {
        return get("models/block/yellow_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable ModelResource blockYellowStainedGlassPanePost() {
        return get("models/block/yellow_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable ModelResource blockYellowStainedGlassPaneSide() {
        return get("models/block/yellow_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable ModelResource blockYellowStainedGlassPaneSideAlt() {
        return get("models/block/yellow_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable ModelResource blockYellowTerracotta() {
        return get("models/block/yellow_terracotta.json");
    }

    @Override
    public @Nullable ModelResource blockYellowWool() {
        return get("models/block/yellow_wool.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaBoat() {
        return get("models/item/acacia_boat.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaButton() {
        return get("models/item/acacia_button.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaChestBoat() {
        return get("models/item/acacia_chest_boat.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaDoor() {
        return get("models/item/acacia_door.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaFence() {
        return get("models/item/acacia_fence.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaFenceGate() {
        return get("models/item/acacia_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaHangingSign() {
        return get("models/item/acacia_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaLeaves() {
        return get("models/item/acacia_leaves.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaLog() {
        return get("models/item/acacia_log.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaPlanks() {
        return get("models/item/acacia_planks.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaPressurePlate() {
        return get("models/item/acacia_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaSapling() {
        return get("models/item/acacia_sapling.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaSign() {
        return get("models/item/acacia_sign.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaSlab() {
        return get("models/item/acacia_slab.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaStairs() {
        return get("models/item/acacia_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaTrapdoor() {
        return get("models/item/acacia_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemAcaciaWood() {
        return get("models/item/acacia_wood.json");
    }

    @Override
    public @Nullable ModelResource itemActivatorRail() {
        return get("models/item/activator_rail.json");
    }

    @Override
    public @Nullable ModelResource itemAir() {
        return get("models/item/air.json");
    }

    @Override
    public @Nullable ModelResource itemAllaySpawnEgg() {
        return get("models/item/allay_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemAllium() {
        return get("models/item/allium.json");
    }

    @Override
    public @Nullable ModelResource itemAmethystBlock() {
        return get("models/item/amethyst_block.json");
    }

    @Override
    public @Nullable ModelResource itemAmethystBud() {
        return get("models/item/amethyst_bud.json");
    }

    @Override
    public @Nullable ModelResource itemAmethystCluster() {
        return get("models/item/amethyst_cluster.json");
    }

    @Override
    public @Nullable ModelResource itemAmethystShard() {
        return get("models/item/amethyst_shard.json");
    }

    @Override
    public @Nullable ModelResource itemAncientDebris() {
        return get("models/item/ancient_debris.json");
    }

    @Override
    public @Nullable ModelResource itemAndesite() {
        return get("models/item/andesite.json");
    }

    @Override
    public @Nullable ModelResource itemAndesiteSlab() {
        return get("models/item/andesite_slab.json");
    }

    @Override
    public @Nullable ModelResource itemAndesiteStairs() {
        return get("models/item/andesite_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemAndesiteWall() {
        return get("models/item/andesite_wall.json");
    }

    @Override
    public @Nullable ModelResource itemAnglerPotterySherd() {
        return get("models/item/angler_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemAnvil() {
        return get("models/item/anvil.json");
    }

    @Override
    public @Nullable ModelResource itemApple() {
        return get("models/item/apple.json");
    }

    @Override
    public @Nullable ModelResource itemArcherPotterySherd() {
        return get("models/item/archer_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemArmadilloScute() {
        return get("models/item/armadillo_scute.json");
    }

    @Override
    public @Nullable ModelResource itemArmadilloSpawnEgg() {
        return get("models/item/armadillo_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemArmorStand() {
        return get("models/item/armor_stand.json");
    }

    @Override
    public @Nullable ModelResource itemArmsUpPotterySherd() {
        return get("models/item/arms_up_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemArrow() {
        return get("models/item/arrow.json");
    }

    @Override
    public @Nullable ModelResource itemAxolotlBucket() {
        return get("models/item/axolotl_bucket.json");
    }

    @Override
    public @Nullable ModelResource itemAxolotlSpawnEgg() {
        return get("models/item/axolotl_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemAzalea() {
        return get("models/item/azalea.json");
    }

    @Override
    public @Nullable ModelResource itemAzaleaLeaves() {
        return get("models/item/azalea_leaves.json");
    }

    @Override
    public @Nullable ModelResource itemAzureBluet() {
        return get("models/item/azure_bluet.json");
    }

    @Override
    public @Nullable ModelResource itemBakedPotato() {
        return get("models/item/baked_potato.json");
    }

    @Override
    public @Nullable ModelResource itemBamboo() {
        return get("models/item/bamboo.json");
    }

    @Override
    public @Nullable ModelResource itemBambooBlock() {
        return get("models/item/bamboo_block.json");
    }

    @Override
    public @Nullable ModelResource itemBambooButton() {
        return get("models/item/bamboo_button.json");
    }

    @Override
    public @Nullable ModelResource itemBambooChestRaft() {
        return get("models/item/bamboo_chest_raft.json");
    }

    @Override
    public @Nullable ModelResource itemBambooDoor() {
        return get("models/item/bamboo_door.json");
    }

    @Override
    public @Nullable ModelResource itemBambooFence() {
        return get("models/item/bamboo_fence.json");
    }

    @Override
    public @Nullable ModelResource itemBambooFenceGate() {
        return get("models/item/bamboo_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource itemBambooHangingSign() {
        return get("models/item/bamboo_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource itemBambooMosaic() {
        return get("models/item/bamboo_mosaic.json");
    }

    @Override
    public @Nullable ModelResource itemBambooMosaicSlab() {
        return get("models/item/bamboo_mosaic_slab.json");
    }

    @Override
    public @Nullable ModelResource itemBambooMosaicStairs() {
        return get("models/item/bamboo_mosaic_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemBambooPlanks() {
        return get("models/item/bamboo_planks.json");
    }

    @Override
    public @Nullable ModelResource itemBambooPressurePlate() {
        return get("models/item/bamboo_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemBambooRaft() {
        return get("models/item/bamboo_raft.json");
    }

    @Override
    public @Nullable ModelResource itemBambooSign() {
        return get("models/item/bamboo_sign.json");
    }

    @Override
    public @Nullable ModelResource itemBambooSlab() {
        return get("models/item/bamboo_slab.json");
    }

    @Override
    public @Nullable ModelResource itemBambooStairs() {
        return get("models/item/bamboo_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemBambooTrapdoor() {
        return get("models/item/bamboo_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemBarrel() {
        return get("models/item/barrel.json");
    }

    @Override
    public @Nullable ModelResource itemBarrier() {
        return get("models/item/barrier.json");
    }

    @Override
    public @Nullable ModelResource itemBasalt() {
        return get("models/item/basalt.json");
    }

    @Override
    public @Nullable ModelResource itemBatSpawnEgg() {
        return get("models/item/bat_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemBeacon() {
        return get("models/item/beacon.json");
    }

    @Override
    public @Nullable ModelResource itemBedrock() {
        return get("models/item/bedrock.json");
    }

    @Override
    public @Nullable ModelResource itemBeeNest() {
        return get("models/item/bee_nest.json");
    }

    @Override
    public @Nullable ModelResource itemBeeSpawnEgg() {
        return get("models/item/bee_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemBeef() {
        return get("models/item/beef.json");
    }

    @Override
    public @Nullable ModelResource itemBeehive() {
        return get("models/item/beehive.json");
    }

    @Override
    public @Nullable ModelResource itemBeetroot() {
        return get("models/item/beetroot.json");
    }

    @Override
    public @Nullable ModelResource itemBeetrootSeeds() {
        return get("models/item/beetroot_seeds.json");
    }

    @Override
    public @Nullable ModelResource itemBeetrootSoup() {
        return get("models/item/beetroot_soup.json");
    }

    @Override
    public @Nullable ModelResource itemBell() {
        return get("models/item/bell.json");
    }

    @Override
    public @Nullable ModelResource itemBigDripleaf() {
        return get("models/item/big_dripleaf.json");
    }

    @Override
    public @Nullable ModelResource itemBirchBoat() {
        return get("models/item/birch_boat.json");
    }

    @Override
    public @Nullable ModelResource itemBirchButton() {
        return get("models/item/birch_button.json");
    }

    @Override
    public @Nullable ModelResource itemBirchChestBoat() {
        return get("models/item/birch_chest_boat.json");
    }

    @Override
    public @Nullable ModelResource itemBirchDoor() {
        return get("models/item/birch_door.json");
    }

    @Override
    public @Nullable ModelResource itemBirchFence() {
        return get("models/item/birch_fence.json");
    }

    @Override
    public @Nullable ModelResource itemBirchFenceGate() {
        return get("models/item/birch_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource itemBirchHangingSign() {
        return get("models/item/birch_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource itemBirchLeaves() {
        return get("models/item/birch_leaves.json");
    }

    @Override
    public @Nullable ModelResource itemBirchLog() {
        return get("models/item/birch_log.json");
    }

    @Override
    public @Nullable ModelResource itemBirchPlanks() {
        return get("models/item/birch_planks.json");
    }

    @Override
    public @Nullable ModelResource itemBirchPressurePlate() {
        return get("models/item/birch_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemBirchSapling() {
        return get("models/item/birch_sapling.json");
    }

    @Override
    public @Nullable ModelResource itemBirchSign() {
        return get("models/item/birch_sign.json");
    }

    @Override
    public @Nullable ModelResource itemBirchSlab() {
        return get("models/item/birch_slab.json");
    }

    @Override
    public @Nullable ModelResource itemBirchStairs() {
        return get("models/item/birch_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemBirchTrapdoor() {
        return get("models/item/birch_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemBirchWood() {
        return get("models/item/birch_wood.json");
    }

    @Override
    public @Nullable ModelResource itemBlackBanner() {
        return get("models/item/black_banner.json");
    }

    @Override
    public @Nullable ModelResource itemBlackBed() {
        return get("models/item/black_bed.json");
    }

    @Override
    public @Nullable ModelResource itemBlackCandle() {
        return get("models/item/black_candle.json");
    }

    @Override
    public @Nullable ModelResource itemBlackCarpet() {
        return get("models/item/black_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemBlackConcrete() {
        return get("models/item/black_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemBlackConcretePowder() {
        return get("models/item/black_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemBlackDye() {
        return get("models/item/black_dye.json");
    }

    @Override
    public @Nullable ModelResource itemBlackGlazedTerracotta() {
        return get("models/item/black_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemBlackShulkerBox() {
        return get("models/item/black_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemBlackStainedGlass() {
        return get("models/item/black_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemBlackStainedGlassPane() {
        return get("models/item/black_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemBlackTerracotta() {
        return get("models/item/black_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemBlackWool() {
        return get("models/item/black_wool.json");
    }

    @Override
    public @Nullable ModelResource itemBlackstone() {
        return get("models/item/blackstone.json");
    }

    @Override
    public @Nullable ModelResource itemBlackstoneSlab() {
        return get("models/item/blackstone_slab.json");
    }

    @Override
    public @Nullable ModelResource itemBlackstoneStairs() {
        return get("models/item/blackstone_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemBlackstoneWall() {
        return get("models/item/blackstone_wall.json");
    }

    @Override
    public @Nullable ModelResource itemBladePotterySherd() {
        return get("models/item/blade_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemBlastFurnace() {
        return get("models/item/blast_furnace.json");
    }

    @Override
    public @Nullable ModelResource itemBlazePowder() {
        return get("models/item/blaze_powder.json");
    }

    @Override
    public @Nullable ModelResource itemBlazeRod() {
        return get("models/item/blaze_rod.json");
    }

    @Override
    public @Nullable ModelResource itemBlazeSpawnEgg() {
        return get("models/item/blaze_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemBlueBanner() {
        return get("models/item/blue_banner.json");
    }

    @Override
    public @Nullable ModelResource itemBlueBed() {
        return get("models/item/blue_bed.json");
    }

    @Override
    public @Nullable ModelResource itemBlueCandle() {
        return get("models/item/blue_candle.json");
    }

    @Override
    public @Nullable ModelResource itemBlueCarpet() {
        return get("models/item/blue_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemBlueConcrete() {
        return get("models/item/blue_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemBlueConcretePowder() {
        return get("models/item/blue_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemBlueDye() {
        return get("models/item/blue_dye.json");
    }

    @Override
    public @Nullable ModelResource itemBlueGlazedTerracotta() {
        return get("models/item/blue_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemBlueIce() {
        return get("models/item/blue_ice.json");
    }

    @Override
    public @Nullable ModelResource itemBlueOrchid() {
        return get("models/item/blue_orchid.json");
    }

    @Override
    public @Nullable ModelResource itemBlueShulkerBox() {
        return get("models/item/blue_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemBlueStainedGlass() {
        return get("models/item/blue_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemBlueStainedGlassPane() {
        return get("models/item/blue_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemBlueTerracotta() {
        return get("models/item/blue_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemBlueWool() {
        return get("models/item/blue_wool.json");
    }

    @Override
    public @Nullable ModelResource itemBoggedSpawnEgg() {
        return get("models/item/bogged_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemBoltArmorTrimSmithingTemplate() {
        return get("models/item/bolt_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemBone() {
        return get("models/item/bone.json");
    }

    @Override
    public @Nullable ModelResource itemBoneBlock() {
        return get("models/item/bone_block.json");
    }

    @Override
    public @Nullable ModelResource itemBoneMeal() {
        return get("models/item/bone_meal.json");
    }

    @Override
    public @Nullable ModelResource itemBook() {
        return get("models/item/book.json");
    }

    @Override
    public @Nullable ModelResource itemBookshelf() {
        return get("models/item/bookshelf.json");
    }

    @Override
    public @Nullable ModelResource itemBow() {
        return get("models/item/bow.json");
    }

    @Override
    public @Nullable ModelResource itemBowPulling0() {
        return get("models/item/bow_pulling_0.json");
    }

    @Override
    public @Nullable ModelResource itemBowPulling1() {
        return get("models/item/bow_pulling_1.json");
    }

    @Override
    public @Nullable ModelResource itemBowPulling2() {
        return get("models/item/bow_pulling_2.json");
    }

    @Override
    public @Nullable ModelResource itemBowl() {
        return get("models/item/bowl.json");
    }

    @Override
    public @Nullable ModelResource itemBrainCoral() {
        return get("models/item/brain_coral.json");
    }

    @Override
    public @Nullable ModelResource itemBrainCoralBlock() {
        return get("models/item/brain_coral_block.json");
    }

    @Override
    public @Nullable ModelResource itemBrainCoralFan() {
        return get("models/item/brain_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource itemBread() {
        return get("models/item/bread.json");
    }

    @Override
    public @Nullable ModelResource itemBreezeRod() {
        return get("models/item/breeze_rod.json");
    }

    @Override
    public @Nullable ModelResource itemBreezeSpawnEgg() {
        return get("models/item/breeze_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemBrewerPotterySherd() {
        return get("models/item/brewer_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemBrewingStand() {
        return get("models/item/brewing_stand.json");
    }

    @Override
    public @Nullable ModelResource itemBrick() {
        return get("models/item/brick.json");
    }

    @Override
    public @Nullable ModelResource itemBrickSlab() {
        return get("models/item/brick_slab.json");
    }

    @Override
    public @Nullable ModelResource itemBrickStairs() {
        return get("models/item/brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemBrickWall() {
        return get("models/item/brick_wall.json");
    }

    @Override
    public @Nullable ModelResource itemBricks() {
        return get("models/item/bricks.json");
    }

    @Override
    public @Nullable ModelResource itemBrokenElytra() {
        return get("models/item/broken_elytra.json");
    }

    @Override
    public @Nullable ModelResource itemBrownBanner() {
        return get("models/item/brown_banner.json");
    }

    @Override
    public @Nullable ModelResource itemBrownBed() {
        return get("models/item/brown_bed.json");
    }

    @Override
    public @Nullable ModelResource itemBrownCandle() {
        return get("models/item/brown_candle.json");
    }

    @Override
    public @Nullable ModelResource itemBrownCarpet() {
        return get("models/item/brown_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemBrownConcrete() {
        return get("models/item/brown_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemBrownConcretePowder() {
        return get("models/item/brown_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemBrownDye() {
        return get("models/item/brown_dye.json");
    }

    @Override
    public @Nullable ModelResource itemBrownGlazedTerracotta() {
        return get("models/item/brown_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemBrownMushroom() {
        return get("models/item/brown_mushroom.json");
    }

    @Override
    public @Nullable ModelResource itemBrownMushroomBlock() {
        return get("models/item/brown_mushroom_block.json");
    }

    @Override
    public @Nullable ModelResource itemBrownShulkerBox() {
        return get("models/item/brown_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemBrownStainedGlass() {
        return get("models/item/brown_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemBrownStainedGlassPane() {
        return get("models/item/brown_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemBrownTerracotta() {
        return get("models/item/brown_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemBrownWool() {
        return get("models/item/brown_wool.json");
    }

    @Override
    public @Nullable ModelResource itemBrush() {
        return get("models/item/brush.json");
    }

    @Override
    public @Nullable ModelResource itemBrushBrushing0() {
        return get("models/item/brush_brushing_0.json");
    }

    @Override
    public @Nullable ModelResource itemBrushBrushing1() {
        return get("models/item/brush_brushing_1.json");
    }

    @Override
    public @Nullable ModelResource itemBrushBrushing2() {
        return get("models/item/brush_brushing_2.json");
    }

    @Override
    public @Nullable ModelResource itemBubbleCoral() {
        return get("models/item/bubble_coral.json");
    }

    @Override
    public @Nullable ModelResource itemBubbleCoralBlock() {
        return get("models/item/bubble_coral_block.json");
    }

    @Override
    public @Nullable ModelResource itemBubbleCoralFan() {
        return get("models/item/bubble_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource itemBucket() {
        return get("models/item/bucket.json");
    }

    @Override
    public @Nullable ModelResource itemBuddingAmethyst() {
        return get("models/item/budding_amethyst.json");
    }

    @Override
    public @Nullable ModelResource itemBundle() {
        return get("models/item/bundle.json");
    }

    @Override
    public @Nullable ModelResource itemBundleFilled() {
        return get("models/item/bundle_filled.json");
    }

    @Override
    public @Nullable ModelResource itemBurnPotterySherd() {
        return get("models/item/burn_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemCactus() {
        return get("models/item/cactus.json");
    }

    @Override
    public @Nullable ModelResource itemCake() {
        return get("models/item/cake.json");
    }

    @Override
    public @Nullable ModelResource itemCalcite() {
        return get("models/item/calcite.json");
    }

    @Override
    public @Nullable ModelResource itemCalibratedSculkSensor() {
        return get("models/item/calibrated_sculk_sensor.json");
    }

    @Override
    public @Nullable ModelResource itemCamelSpawnEgg() {
        return get("models/item/camel_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemCampfire() {
        return get("models/item/campfire.json");
    }

    @Override
    public @Nullable ModelResource itemCandle() {
        return get("models/item/candle.json");
    }

    @Override
    public @Nullable ModelResource itemCarrot() {
        return get("models/item/carrot.json");
    }

    @Override
    public @Nullable ModelResource itemCarrotOnAStick() {
        return get("models/item/carrot_on_a_stick.json");
    }

    @Override
    public @Nullable ModelResource itemCartographyTable() {
        return get("models/item/cartography_table.json");
    }

    @Override
    public @Nullable ModelResource itemCarvedPumpkin() {
        return get("models/item/carved_pumpkin.json");
    }

    @Override
    public @Nullable ModelResource itemCatSpawnEgg() {
        return get("models/item/cat_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemCauldron() {
        return get("models/item/cauldron.json");
    }

    @Override
    public @Nullable ModelResource itemCaveSpiderSpawnEgg() {
        return get("models/item/cave_spider_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemChain() {
        return get("models/item/chain.json");
    }

    @Override
    public @Nullable ModelResource itemChainCommandBlock() {
        return get("models/item/chain_command_block.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailBoots() {
        return get("models/item/chainmail_boots.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailBootsAmethystTrim() {
        return get("models/item/chainmail_boots_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailBootsCopperTrim() {
        return get("models/item/chainmail_boots_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailBootsDiamondTrim() {
        return get("models/item/chainmail_boots_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailBootsEmeraldTrim() {
        return get("models/item/chainmail_boots_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailBootsGoldTrim() {
        return get("models/item/chainmail_boots_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailBootsIronTrim() {
        return get("models/item/chainmail_boots_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailBootsLapisTrim() {
        return get("models/item/chainmail_boots_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailBootsNetheriteTrim() {
        return get("models/item/chainmail_boots_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailBootsQuartzTrim() {
        return get("models/item/chainmail_boots_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailBootsRedstoneTrim() {
        return get("models/item/chainmail_boots_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailChestplate() {
        return get("models/item/chainmail_chestplate.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailChestplateAmethystTrim() {
        return get("models/item/chainmail_chestplate_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailChestplateCopperTrim() {
        return get("models/item/chainmail_chestplate_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailChestplateDiamondTrim() {
        return get("models/item/chainmail_chestplate_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailChestplateEmeraldTrim() {
        return get("models/item/chainmail_chestplate_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailChestplateGoldTrim() {
        return get("models/item/chainmail_chestplate_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailChestplateIronTrim() {
        return get("models/item/chainmail_chestplate_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailChestplateLapisTrim() {
        return get("models/item/chainmail_chestplate_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailChestplateNetheriteTrim() {
        return get("models/item/chainmail_chestplate_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailChestplateQuartzTrim() {
        return get("models/item/chainmail_chestplate_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailChestplateRedstoneTrim() {
        return get("models/item/chainmail_chestplate_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailHelmet() {
        return get("models/item/chainmail_helmet.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailHelmetAmethystTrim() {
        return get("models/item/chainmail_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailHelmetCopperTrim() {
        return get("models/item/chainmail_helmet_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailHelmetDiamondTrim() {
        return get("models/item/chainmail_helmet_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailHelmetEmeraldTrim() {
        return get("models/item/chainmail_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailHelmetGoldTrim() {
        return get("models/item/chainmail_helmet_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailHelmetIronTrim() {
        return get("models/item/chainmail_helmet_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailHelmetLapisTrim() {
        return get("models/item/chainmail_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailHelmetNetheriteTrim() {
        return get("models/item/chainmail_helmet_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailHelmetQuartzTrim() {
        return get("models/item/chainmail_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailHelmetRedstoneTrim() {
        return get("models/item/chainmail_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailLeggings() {
        return get("models/item/chainmail_leggings.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailLeggingsAmethystTrim() {
        return get("models/item/chainmail_leggings_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailLeggingsCopperTrim() {
        return get("models/item/chainmail_leggings_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailLeggingsDiamondTrim() {
        return get("models/item/chainmail_leggings_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailLeggingsEmeraldTrim() {
        return get("models/item/chainmail_leggings_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailLeggingsGoldTrim() {
        return get("models/item/chainmail_leggings_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailLeggingsIronTrim() {
        return get("models/item/chainmail_leggings_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailLeggingsLapisTrim() {
        return get("models/item/chainmail_leggings_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailLeggingsNetheriteTrim() {
        return get("models/item/chainmail_leggings_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailLeggingsQuartzTrim() {
        return get("models/item/chainmail_leggings_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemChainmailLeggingsRedstoneTrim() {
        return get("models/item/chainmail_leggings_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemCharcoal() {
        return get("models/item/charcoal.json");
    }

    @Override
    public @Nullable ModelResource itemCherryBoat() {
        return get("models/item/cherry_boat.json");
    }

    @Override
    public @Nullable ModelResource itemCherryButton() {
        return get("models/item/cherry_button.json");
    }

    @Override
    public @Nullable ModelResource itemCherryChestBoat() {
        return get("models/item/cherry_chest_boat.json");
    }

    @Override
    public @Nullable ModelResource itemCherryDoor() {
        return get("models/item/cherry_door.json");
    }

    @Override
    public @Nullable ModelResource itemCherryFence() {
        return get("models/item/cherry_fence.json");
    }

    @Override
    public @Nullable ModelResource itemCherryFenceGate() {
        return get("models/item/cherry_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource itemCherryHangingSign() {
        return get("models/item/cherry_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource itemCherryLeaves() {
        return get("models/item/cherry_leaves.json");
    }

    @Override
    public @Nullable ModelResource itemCherryLog() {
        return get("models/item/cherry_log.json");
    }

    @Override
    public @Nullable ModelResource itemCherryPlanks() {
        return get("models/item/cherry_planks.json");
    }

    @Override
    public @Nullable ModelResource itemCherryPressurePlate() {
        return get("models/item/cherry_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemCherrySapling() {
        return get("models/item/cherry_sapling.json");
    }

    @Override
    public @Nullable ModelResource itemCherrySign() {
        return get("models/item/cherry_sign.json");
    }

    @Override
    public @Nullable ModelResource itemCherrySlab() {
        return get("models/item/cherry_slab.json");
    }

    @Override
    public @Nullable ModelResource itemCherryStairs() {
        return get("models/item/cherry_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemCherryTrapdoor() {
        return get("models/item/cherry_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemCherryWood() {
        return get("models/item/cherry_wood.json");
    }

    @Override
    public @Nullable ModelResource itemChest() {
        return get("models/item/chest.json");
    }

    @Override
    public @Nullable ModelResource itemChestMinecart() {
        return get("models/item/chest_minecart.json");
    }

    @Override
    public @Nullable ModelResource itemChicken() {
        return get("models/item/chicken.json");
    }

    @Override
    public @Nullable ModelResource itemChickenSpawnEgg() {
        return get("models/item/chicken_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemChippedAnvil() {
        return get("models/item/chipped_anvil.json");
    }

    @Override
    public @Nullable ModelResource itemChiseledBookshelf() {
        return get("models/item/chiseled_bookshelf.json");
    }

    @Override
    public @Nullable ModelResource itemChiseledCopper() {
        return get("models/item/chiseled_copper.json");
    }

    @Override
    public @Nullable ModelResource itemChiseledDeepslate() {
        return get("models/item/chiseled_deepslate.json");
    }

    @Override
    public @Nullable ModelResource itemChiseledNetherBricks() {
        return get("models/item/chiseled_nether_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemChiseledPolishedBlackstone() {
        return get("models/item/chiseled_polished_blackstone.json");
    }

    @Override
    public @Nullable ModelResource itemChiseledQuartzBlock() {
        return get("models/item/chiseled_quartz_block.json");
    }

    @Override
    public @Nullable ModelResource itemChiseledRedSandstone() {
        return get("models/item/chiseled_red_sandstone.json");
    }

    @Override
    public @Nullable ModelResource itemChiseledSandstone() {
        return get("models/item/chiseled_sandstone.json");
    }

    @Override
    public @Nullable ModelResource itemChiseledStoneBricks() {
        return get("models/item/chiseled_stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemChiseledTuff() {
        return get("models/item/chiseled_tuff.json");
    }

    @Override
    public @Nullable ModelResource itemChiseledTuffBricks() {
        return get("models/item/chiseled_tuff_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemChorusFlower() {
        return get("models/item/chorus_flower.json");
    }

    @Override
    public @Nullable ModelResource itemChorusFruit() {
        return get("models/item/chorus_fruit.json");
    }

    @Override
    public @Nullable ModelResource itemChorusPlant() {
        return get("models/item/chorus_plant.json");
    }

    @Override
    public @Nullable ModelResource itemClay() {
        return get("models/item/clay.json");
    }

    @Override
    public @Nullable ModelResource itemClayBall() {
        return get("models/item/clay_ball.json");
    }

    @Override
    public @Nullable ModelResource itemClock() {
        return get("models/item/clock.json");
    }

    @Override
    public @Nullable ModelResource itemClock01() {
        return get("models/item/clock_01.json");
    }

    @Override
    public @Nullable ModelResource itemClock02() {
        return get("models/item/clock_02.json");
    }

    @Override
    public @Nullable ModelResource itemClock03() {
        return get("models/item/clock_03.json");
    }

    @Override
    public @Nullable ModelResource itemClock04() {
        return get("models/item/clock_04.json");
    }

    @Override
    public @Nullable ModelResource itemClock05() {
        return get("models/item/clock_05.json");
    }

    @Override
    public @Nullable ModelResource itemClock06() {
        return get("models/item/clock_06.json");
    }

    @Override
    public @Nullable ModelResource itemClock07() {
        return get("models/item/clock_07.json");
    }

    @Override
    public @Nullable ModelResource itemClock08() {
        return get("models/item/clock_08.json");
    }

    @Override
    public @Nullable ModelResource itemClock09() {
        return get("models/item/clock_09.json");
    }

    @Override
    public @Nullable ModelResource itemClock10() {
        return get("models/item/clock_10.json");
    }

    @Override
    public @Nullable ModelResource itemClock11() {
        return get("models/item/clock_11.json");
    }

    @Override
    public @Nullable ModelResource itemClock12() {
        return get("models/item/clock_12.json");
    }

    @Override
    public @Nullable ModelResource itemClock13() {
        return get("models/item/clock_13.json");
    }

    @Override
    public @Nullable ModelResource itemClock14() {
        return get("models/item/clock_14.json");
    }

    @Override
    public @Nullable ModelResource itemClock15() {
        return get("models/item/clock_15.json");
    }

    @Override
    public @Nullable ModelResource itemClock16() {
        return get("models/item/clock_16.json");
    }

    @Override
    public @Nullable ModelResource itemClock17() {
        return get("models/item/clock_17.json");
    }

    @Override
    public @Nullable ModelResource itemClock18() {
        return get("models/item/clock_18.json");
    }

    @Override
    public @Nullable ModelResource itemClock19() {
        return get("models/item/clock_19.json");
    }

    @Override
    public @Nullable ModelResource itemClock20() {
        return get("models/item/clock_20.json");
    }

    @Override
    public @Nullable ModelResource itemClock21() {
        return get("models/item/clock_21.json");
    }

    @Override
    public @Nullable ModelResource itemClock22() {
        return get("models/item/clock_22.json");
    }

    @Override
    public @Nullable ModelResource itemClock23() {
        return get("models/item/clock_23.json");
    }

    @Override
    public @Nullable ModelResource itemClock24() {
        return get("models/item/clock_24.json");
    }

    @Override
    public @Nullable ModelResource itemClock25() {
        return get("models/item/clock_25.json");
    }

    @Override
    public @Nullable ModelResource itemClock26() {
        return get("models/item/clock_26.json");
    }

    @Override
    public @Nullable ModelResource itemClock27() {
        return get("models/item/clock_27.json");
    }

    @Override
    public @Nullable ModelResource itemClock28() {
        return get("models/item/clock_28.json");
    }

    @Override
    public @Nullable ModelResource itemClock29() {
        return get("models/item/clock_29.json");
    }

    @Override
    public @Nullable ModelResource itemClock30() {
        return get("models/item/clock_30.json");
    }

    @Override
    public @Nullable ModelResource itemClock31() {
        return get("models/item/clock_31.json");
    }

    @Override
    public @Nullable ModelResource itemClock32() {
        return get("models/item/clock_32.json");
    }

    @Override
    public @Nullable ModelResource itemClock33() {
        return get("models/item/clock_33.json");
    }

    @Override
    public @Nullable ModelResource itemClock34() {
        return get("models/item/clock_34.json");
    }

    @Override
    public @Nullable ModelResource itemClock35() {
        return get("models/item/clock_35.json");
    }

    @Override
    public @Nullable ModelResource itemClock36() {
        return get("models/item/clock_36.json");
    }

    @Override
    public @Nullable ModelResource itemClock37() {
        return get("models/item/clock_37.json");
    }

    @Override
    public @Nullable ModelResource itemClock38() {
        return get("models/item/clock_38.json");
    }

    @Override
    public @Nullable ModelResource itemClock39() {
        return get("models/item/clock_39.json");
    }

    @Override
    public @Nullable ModelResource itemClock40() {
        return get("models/item/clock_40.json");
    }

    @Override
    public @Nullable ModelResource itemClock41() {
        return get("models/item/clock_41.json");
    }

    @Override
    public @Nullable ModelResource itemClock42() {
        return get("models/item/clock_42.json");
    }

    @Override
    public @Nullable ModelResource itemClock43() {
        return get("models/item/clock_43.json");
    }

    @Override
    public @Nullable ModelResource itemClock44() {
        return get("models/item/clock_44.json");
    }

    @Override
    public @Nullable ModelResource itemClock45() {
        return get("models/item/clock_45.json");
    }

    @Override
    public @Nullable ModelResource itemClock46() {
        return get("models/item/clock_46.json");
    }

    @Override
    public @Nullable ModelResource itemClock47() {
        return get("models/item/clock_47.json");
    }

    @Override
    public @Nullable ModelResource itemClock48() {
        return get("models/item/clock_48.json");
    }

    @Override
    public @Nullable ModelResource itemClock49() {
        return get("models/item/clock_49.json");
    }

    @Override
    public @Nullable ModelResource itemClock50() {
        return get("models/item/clock_50.json");
    }

    @Override
    public @Nullable ModelResource itemClock51() {
        return get("models/item/clock_51.json");
    }

    @Override
    public @Nullable ModelResource itemClock52() {
        return get("models/item/clock_52.json");
    }

    @Override
    public @Nullable ModelResource itemClock53() {
        return get("models/item/clock_53.json");
    }

    @Override
    public @Nullable ModelResource itemClock54() {
        return get("models/item/clock_54.json");
    }

    @Override
    public @Nullable ModelResource itemClock55() {
        return get("models/item/clock_55.json");
    }

    @Override
    public @Nullable ModelResource itemClock56() {
        return get("models/item/clock_56.json");
    }

    @Override
    public @Nullable ModelResource itemClock57() {
        return get("models/item/clock_57.json");
    }

    @Override
    public @Nullable ModelResource itemClock58() {
        return get("models/item/clock_58.json");
    }

    @Override
    public @Nullable ModelResource itemClock59() {
        return get("models/item/clock_59.json");
    }

    @Override
    public @Nullable ModelResource itemClock60() {
        return get("models/item/clock_60.json");
    }

    @Override
    public @Nullable ModelResource itemClock61() {
        return get("models/item/clock_61.json");
    }

    @Override
    public @Nullable ModelResource itemClock62() {
        return get("models/item/clock_62.json");
    }

    @Override
    public @Nullable ModelResource itemClock63() {
        return get("models/item/clock_63.json");
    }

    @Override
    public @Nullable ModelResource itemCoal() {
        return get("models/item/coal.json");
    }

    @Override
    public @Nullable ModelResource itemCoalBlock() {
        return get("models/item/coal_block.json");
    }

    @Override
    public @Nullable ModelResource itemCoalOre() {
        return get("models/item/coal_ore.json");
    }

    @Override
    public @Nullable ModelResource itemCoarseDirt() {
        return get("models/item/coarse_dirt.json");
    }

    @Override
    public @Nullable ModelResource itemCoastArmorTrimSmithingTemplate() {
        return get("models/item/coast_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemCobbledDeepslate() {
        return get("models/item/cobbled_deepslate.json");
    }

    @Override
    public @Nullable ModelResource itemCobbledDeepslateSlab() {
        return get("models/item/cobbled_deepslate_slab.json");
    }

    @Override
    public @Nullable ModelResource itemCobbledDeepslateStairs() {
        return get("models/item/cobbled_deepslate_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemCobbledDeepslateWall() {
        return get("models/item/cobbled_deepslate_wall.json");
    }

    @Override
    public @Nullable ModelResource itemCobblestone() {
        return get("models/item/cobblestone.json");
    }

    @Override
    public @Nullable ModelResource itemCobblestoneSlab() {
        return get("models/item/cobblestone_slab.json");
    }

    @Override
    public @Nullable ModelResource itemCobblestoneStairs() {
        return get("models/item/cobblestone_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemCobblestoneWall() {
        return get("models/item/cobblestone_wall.json");
    }

    @Override
    public @Nullable ModelResource itemCobweb() {
        return get("models/item/cobweb.json");
    }

    @Override
    public @Nullable ModelResource itemCocoaBeans() {
        return get("models/item/cocoa_beans.json");
    }

    @Override
    public @Nullable ModelResource itemCod() {
        return get("models/item/cod.json");
    }

    @Override
    public @Nullable ModelResource itemCodBucket() {
        return get("models/item/cod_bucket.json");
    }

    @Override
    public @Nullable ModelResource itemCodSpawnEgg() {
        return get("models/item/cod_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemCommandBlock() {
        return get("models/item/command_block.json");
    }

    @Override
    public @Nullable ModelResource itemCommandBlockMinecart() {
        return get("models/item/command_block_minecart.json");
    }

    @Override
    public @Nullable ModelResource itemComparator() {
        return get("models/item/comparator.json");
    }

    @Override
    public @Nullable ModelResource itemCompass() {
        return get("models/item/compass.json");
    }

    @Override
    public @Nullable ModelResource itemCompass00() {
        return get("models/item/compass_00.json");
    }

    @Override
    public @Nullable ModelResource itemCompass01() {
        return get("models/item/compass_01.json");
    }

    @Override
    public @Nullable ModelResource itemCompass02() {
        return get("models/item/compass_02.json");
    }

    @Override
    public @Nullable ModelResource itemCompass03() {
        return get("models/item/compass_03.json");
    }

    @Override
    public @Nullable ModelResource itemCompass04() {
        return get("models/item/compass_04.json");
    }

    @Override
    public @Nullable ModelResource itemCompass05() {
        return get("models/item/compass_05.json");
    }

    @Override
    public @Nullable ModelResource itemCompass06() {
        return get("models/item/compass_06.json");
    }

    @Override
    public @Nullable ModelResource itemCompass07() {
        return get("models/item/compass_07.json");
    }

    @Override
    public @Nullable ModelResource itemCompass08() {
        return get("models/item/compass_08.json");
    }

    @Override
    public @Nullable ModelResource itemCompass09() {
        return get("models/item/compass_09.json");
    }

    @Override
    public @Nullable ModelResource itemCompass10() {
        return get("models/item/compass_10.json");
    }

    @Override
    public @Nullable ModelResource itemCompass11() {
        return get("models/item/compass_11.json");
    }

    @Override
    public @Nullable ModelResource itemCompass12() {
        return get("models/item/compass_12.json");
    }

    @Override
    public @Nullable ModelResource itemCompass13() {
        return get("models/item/compass_13.json");
    }

    @Override
    public @Nullable ModelResource itemCompass14() {
        return get("models/item/compass_14.json");
    }

    @Override
    public @Nullable ModelResource itemCompass15() {
        return get("models/item/compass_15.json");
    }

    @Override
    public @Nullable ModelResource itemCompass17() {
        return get("models/item/compass_17.json");
    }

    @Override
    public @Nullable ModelResource itemCompass18() {
        return get("models/item/compass_18.json");
    }

    @Override
    public @Nullable ModelResource itemCompass19() {
        return get("models/item/compass_19.json");
    }

    @Override
    public @Nullable ModelResource itemCompass20() {
        return get("models/item/compass_20.json");
    }

    @Override
    public @Nullable ModelResource itemCompass21() {
        return get("models/item/compass_21.json");
    }

    @Override
    public @Nullable ModelResource itemCompass22() {
        return get("models/item/compass_22.json");
    }

    @Override
    public @Nullable ModelResource itemCompass23() {
        return get("models/item/compass_23.json");
    }

    @Override
    public @Nullable ModelResource itemCompass24() {
        return get("models/item/compass_24.json");
    }

    @Override
    public @Nullable ModelResource itemCompass25() {
        return get("models/item/compass_25.json");
    }

    @Override
    public @Nullable ModelResource itemCompass26() {
        return get("models/item/compass_26.json");
    }

    @Override
    public @Nullable ModelResource itemCompass27() {
        return get("models/item/compass_27.json");
    }

    @Override
    public @Nullable ModelResource itemCompass28() {
        return get("models/item/compass_28.json");
    }

    @Override
    public @Nullable ModelResource itemCompass29() {
        return get("models/item/compass_29.json");
    }

    @Override
    public @Nullable ModelResource itemCompass30() {
        return get("models/item/compass_30.json");
    }

    @Override
    public @Nullable ModelResource itemCompass31() {
        return get("models/item/compass_31.json");
    }

    @Override
    public @Nullable ModelResource itemComposter() {
        return get("models/item/composter.json");
    }

    @Override
    public @Nullable ModelResource itemConduit() {
        return get("models/item/conduit.json");
    }

    @Override
    public @Nullable ModelResource itemCookedBeef() {
        return get("models/item/cooked_beef.json");
    }

    @Override
    public @Nullable ModelResource itemCookedChicken() {
        return get("models/item/cooked_chicken.json");
    }

    @Override
    public @Nullable ModelResource itemCookedCod() {
        return get("models/item/cooked_cod.json");
    }

    @Override
    public @Nullable ModelResource itemCookedMutton() {
        return get("models/item/cooked_mutton.json");
    }

    @Override
    public @Nullable ModelResource itemCookedPorkchop() {
        return get("models/item/cooked_porkchop.json");
    }

    @Override
    public @Nullable ModelResource itemCookedRabbit() {
        return get("models/item/cooked_rabbit.json");
    }

    @Override
    public @Nullable ModelResource itemCookedSalmon() {
        return get("models/item/cooked_salmon.json");
    }

    @Override
    public @Nullable ModelResource itemCookie() {
        return get("models/item/cookie.json");
    }

    @Override
    public @Nullable ModelResource itemCopperBlock() {
        return get("models/item/copper_block.json");
    }

    @Override
    public @Nullable ModelResource itemCopperBulb() {
        return get("models/item/copper_bulb.json");
    }

    @Override
    public @Nullable ModelResource itemCopperDoor() {
        return get("models/item/copper_door.json");
    }

    @Override
    public @Nullable ModelResource itemCopperGrate() {
        return get("models/item/copper_grate.json");
    }

    @Override
    public @Nullable ModelResource itemCopperIngot() {
        return get("models/item/copper_ingot.json");
    }

    @Override
    public @Nullable ModelResource itemCopperOre() {
        return get("models/item/copper_ore.json");
    }

    @Override
    public @Nullable ModelResource itemCopperTrapdoor() {
        return get("models/item/copper_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemCornflower() {
        return get("models/item/cornflower.json");
    }

    @Override
    public @Nullable ModelResource itemCowSpawnEgg() {
        return get("models/item/cow_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemCrackedDeepslateBricks() {
        return get("models/item/cracked_deepslate_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemCrackedDeepslateTiles() {
        return get("models/item/cracked_deepslate_tiles.json");
    }

    @Override
    public @Nullable ModelResource itemCrackedNetherBricks() {
        return get("models/item/cracked_nether_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemCrackedPolishedBlackstoneBricks() {
        return get("models/item/cracked_polished_blackstone_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemCrackedStoneBricks() {
        return get("models/item/cracked_stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemCrafter() {
        return get("models/item/crafter.json");
    }

    @Override
    public @Nullable ModelResource itemCraftingTable() {
        return get("models/item/crafting_table.json");
    }

    @Override
    public @Nullable ModelResource itemCreeperBannerPattern() {
        return get("models/item/creeper_banner_pattern.json");
    }

    @Override
    public @Nullable ModelResource itemCreeperHead() {
        return get("models/item/creeper_head.json");
    }

    @Override
    public @Nullable ModelResource itemCreeperSpawnEgg() {
        return get("models/item/creeper_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonButton() {
        return get("models/item/crimson_button.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonDoor() {
        return get("models/item/crimson_door.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonFence() {
        return get("models/item/crimson_fence.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonFenceGate() {
        return get("models/item/crimson_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonFungus() {
        return get("models/item/crimson_fungus.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonHangingSign() {
        return get("models/item/crimson_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonHyphae() {
        return get("models/item/crimson_hyphae.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonNylium() {
        return get("models/item/crimson_nylium.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonPlanks() {
        return get("models/item/crimson_planks.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonPressurePlate() {
        return get("models/item/crimson_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonRoots() {
        return get("models/item/crimson_roots.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonSign() {
        return get("models/item/crimson_sign.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonSlab() {
        return get("models/item/crimson_slab.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonStairs() {
        return get("models/item/crimson_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonStem() {
        return get("models/item/crimson_stem.json");
    }

    @Override
    public @Nullable ModelResource itemCrimsonTrapdoor() {
        return get("models/item/crimson_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemCrossbow() {
        return get("models/item/crossbow.json");
    }

    @Override
    public @Nullable ModelResource itemCrossbowArrow() {
        return get("models/item/crossbow_arrow.json");
    }

    @Override
    public @Nullable ModelResource itemCrossbowFirework() {
        return get("models/item/crossbow_firework.json");
    }

    @Override
    public @Nullable ModelResource itemCrossbowPulling0() {
        return get("models/item/crossbow_pulling_0.json");
    }

    @Override
    public @Nullable ModelResource itemCrossbowPulling1() {
        return get("models/item/crossbow_pulling_1.json");
    }

    @Override
    public @Nullable ModelResource itemCrossbowPulling2() {
        return get("models/item/crossbow_pulling_2.json");
    }

    @Override
    public @Nullable ModelResource itemCryingObsidian() {
        return get("models/item/crying_obsidian.json");
    }

    @Override
    public @Nullable ModelResource itemCutCopper() {
        return get("models/item/cut_copper.json");
    }

    @Override
    public @Nullable ModelResource itemCutCopperSlab() {
        return get("models/item/cut_copper_slab.json");
    }

    @Override
    public @Nullable ModelResource itemCutCopperStairs() {
        return get("models/item/cut_copper_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemCutRedSandstone() {
        return get("models/item/cut_red_sandstone.json");
    }

    @Override
    public @Nullable ModelResource itemCutRedSandstoneSlab() {
        return get("models/item/cut_red_sandstone_slab.json");
    }

    @Override
    public @Nullable ModelResource itemCutSandstone() {
        return get("models/item/cut_sandstone.json");
    }

    @Override
    public @Nullable ModelResource itemCutSandstoneSlab() {
        return get("models/item/cut_sandstone_slab.json");
    }

    @Override
    public @Nullable ModelResource itemCyanBanner() {
        return get("models/item/cyan_banner.json");
    }

    @Override
    public @Nullable ModelResource itemCyanBed() {
        return get("models/item/cyan_bed.json");
    }

    @Override
    public @Nullable ModelResource itemCyanCandle() {
        return get("models/item/cyan_candle.json");
    }

    @Override
    public @Nullable ModelResource itemCyanCarpet() {
        return get("models/item/cyan_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemCyanConcrete() {
        return get("models/item/cyan_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemCyanConcretePowder() {
        return get("models/item/cyan_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemCyanDye() {
        return get("models/item/cyan_dye.json");
    }

    @Override
    public @Nullable ModelResource itemCyanGlazedTerracotta() {
        return get("models/item/cyan_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemCyanShulkerBox() {
        return get("models/item/cyan_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemCyanStainedGlass() {
        return get("models/item/cyan_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemCyanStainedGlassPane() {
        return get("models/item/cyan_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemCyanTerracotta() {
        return get("models/item/cyan_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemCyanWool() {
        return get("models/item/cyan_wool.json");
    }

    @Override
    public @Nullable ModelResource itemDamagedAnvil() {
        return get("models/item/damaged_anvil.json");
    }

    @Override
    public @Nullable ModelResource itemDandelion() {
        return get("models/item/dandelion.json");
    }

    @Override
    public @Nullable ModelResource itemDangerPotterySherd() {
        return get("models/item/danger_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakBoat() {
        return get("models/item/dark_oak_boat.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakButton() {
        return get("models/item/dark_oak_button.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakChestBoat() {
        return get("models/item/dark_oak_chest_boat.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakDoor() {
        return get("models/item/dark_oak_door.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakFence() {
        return get("models/item/dark_oak_fence.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakFenceGate() {
        return get("models/item/dark_oak_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakHangingSign() {
        return get("models/item/dark_oak_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakLeaves() {
        return get("models/item/dark_oak_leaves.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakLog() {
        return get("models/item/dark_oak_log.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakPlanks() {
        return get("models/item/dark_oak_planks.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakPressurePlate() {
        return get("models/item/dark_oak_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakSapling() {
        return get("models/item/dark_oak_sapling.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakSign() {
        return get("models/item/dark_oak_sign.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakSlab() {
        return get("models/item/dark_oak_slab.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakStairs() {
        return get("models/item/dark_oak_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakTrapdoor() {
        return get("models/item/dark_oak_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemDarkOakWood() {
        return get("models/item/dark_oak_wood.json");
    }

    @Override
    public @Nullable ModelResource itemDarkPrismarine() {
        return get("models/item/dark_prismarine.json");
    }

    @Override
    public @Nullable ModelResource itemDarkPrismarineSlab() {
        return get("models/item/dark_prismarine_slab.json");
    }

    @Override
    public @Nullable ModelResource itemDarkPrismarineStairs() {
        return get("models/item/dark_prismarine_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemDaylightDetector() {
        return get("models/item/daylight_detector.json");
    }

    @Override
    public @Nullable ModelResource itemDeadBrainCoral() {
        return get("models/item/dead_brain_coral.json");
    }

    @Override
    public @Nullable ModelResource itemDeadBrainCoralBlock() {
        return get("models/item/dead_brain_coral_block.json");
    }

    @Override
    public @Nullable ModelResource itemDeadBrainCoralFan() {
        return get("models/item/dead_brain_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource itemDeadBubbleCoral() {
        return get("models/item/dead_bubble_coral.json");
    }

    @Override
    public @Nullable ModelResource itemDeadBubbleCoralBlock() {
        return get("models/item/dead_bubble_coral_block.json");
    }

    @Override
    public @Nullable ModelResource itemDeadBubbleCoralFan() {
        return get("models/item/dead_bubble_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource itemDeadBush() {
        return get("models/item/dead_bush.json");
    }

    @Override
    public @Nullable ModelResource itemDeadFireCoral() {
        return get("models/item/dead_fire_coral.json");
    }

    @Override
    public @Nullable ModelResource itemDeadFireCoralBlock() {
        return get("models/item/dead_fire_coral_block.json");
    }

    @Override
    public @Nullable ModelResource itemDeadFireCoralFan() {
        return get("models/item/dead_fire_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource itemDeadHornCoral() {
        return get("models/item/dead_horn_coral.json");
    }

    @Override
    public @Nullable ModelResource itemDeadHornCoralBlock() {
        return get("models/item/dead_horn_coral_block.json");
    }

    @Override
    public @Nullable ModelResource itemDeadHornCoralFan() {
        return get("models/item/dead_horn_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource itemDeadTubeCoral() {
        return get("models/item/dead_tube_coral.json");
    }

    @Override
    public @Nullable ModelResource itemDeadTubeCoralBlock() {
        return get("models/item/dead_tube_coral_block.json");
    }

    @Override
    public @Nullable ModelResource itemDeadTubeCoralFan() {
        return get("models/item/dead_tube_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource itemDebugStick() {
        return get("models/item/debug_stick.json");
    }

    @Override
    public @Nullable ModelResource itemDecoratedPot() {
        return get("models/item/decorated_pot.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslate() {
        return get("models/item/deepslate.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateBrickSlab() {
        return get("models/item/deepslate_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateBrickStairs() {
        return get("models/item/deepslate_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateBrickWall() {
        return get("models/item/deepslate_brick_wall.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateBricks() {
        return get("models/item/deepslate_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateCoalOre() {
        return get("models/item/deepslate_coal_ore.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateCopperOre() {
        return get("models/item/deepslate_copper_ore.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateDiamondOre() {
        return get("models/item/deepslate_diamond_ore.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateEmeraldOre() {
        return get("models/item/deepslate_emerald_ore.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateGoldOre() {
        return get("models/item/deepslate_gold_ore.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateIronOre() {
        return get("models/item/deepslate_iron_ore.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateLapisOre() {
        return get("models/item/deepslate_lapis_ore.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateRedstoneOre() {
        return get("models/item/deepslate_redstone_ore.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateTileSlab() {
        return get("models/item/deepslate_tile_slab.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateTileStairs() {
        return get("models/item/deepslate_tile_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateTileWall() {
        return get("models/item/deepslate_tile_wall.json");
    }

    @Override
    public @Nullable ModelResource itemDeepslateTiles() {
        return get("models/item/deepslate_tiles.json");
    }

    @Override
    public @Nullable ModelResource itemDetectorRail() {
        return get("models/item/detector_rail.json");
    }

    @Override
    public @Nullable ModelResource itemDiamond() {
        return get("models/item/diamond.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondAxe() {
        return get("models/item/diamond_axe.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondBlock() {
        return get("models/item/diamond_block.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondBoots() {
        return get("models/item/diamond_boots.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondBootsAmethystTrim() {
        return get("models/item/diamond_boots_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondBootsCopperTrim() {
        return get("models/item/diamond_boots_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondBootsDiamondDarkerTrim() {
        return get("models/item/diamond_boots_diamond_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondBootsEmeraldTrim() {
        return get("models/item/diamond_boots_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondBootsGoldTrim() {
        return get("models/item/diamond_boots_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondBootsIronTrim() {
        return get("models/item/diamond_boots_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondBootsLapisTrim() {
        return get("models/item/diamond_boots_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondBootsNetheriteTrim() {
        return get("models/item/diamond_boots_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondBootsQuartzTrim() {
        return get("models/item/diamond_boots_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondBootsRedstoneTrim() {
        return get("models/item/diamond_boots_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondChestplate() {
        return get("models/item/diamond_chestplate.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondChestplateAmethystTrim() {
        return get("models/item/diamond_chestplate_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondChestplateCopperTrim() {
        return get("models/item/diamond_chestplate_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondChestplateDiamondDarkerTrim() {
        return get("models/item/diamond_chestplate_diamond_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondChestplateEmeraldTrim() {
        return get("models/item/diamond_chestplate_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondChestplateGoldTrim() {
        return get("models/item/diamond_chestplate_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondChestplateIronTrim() {
        return get("models/item/diamond_chestplate_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondChestplateLapisTrim() {
        return get("models/item/diamond_chestplate_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondChestplateNetheriteTrim() {
        return get("models/item/diamond_chestplate_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondChestplateQuartzTrim() {
        return get("models/item/diamond_chestplate_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondChestplateRedstoneTrim() {
        return get("models/item/diamond_chestplate_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondHelmet() {
        return get("models/item/diamond_helmet.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondHelmetAmethystTrim() {
        return get("models/item/diamond_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondHelmetCopperTrim() {
        return get("models/item/diamond_helmet_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondHelmetDiamondDarkerTrim() {
        return get("models/item/diamond_helmet_diamond_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondHelmetEmeraldTrim() {
        return get("models/item/diamond_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondHelmetGoldTrim() {
        return get("models/item/diamond_helmet_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondHelmetIronTrim() {
        return get("models/item/diamond_helmet_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondHelmetLapisTrim() {
        return get("models/item/diamond_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondHelmetNetheriteTrim() {
        return get("models/item/diamond_helmet_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondHelmetQuartzTrim() {
        return get("models/item/diamond_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondHelmetRedstoneTrim() {
        return get("models/item/diamond_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondHoe() {
        return get("models/item/diamond_hoe.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondHorseArmor() {
        return get("models/item/diamond_horse_armor.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondLeggings() {
        return get("models/item/diamond_leggings.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondLeggingsAmethystTrim() {
        return get("models/item/diamond_leggings_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondLeggingsCopperTrim() {
        return get("models/item/diamond_leggings_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondLeggingsDiamondDarkerTrim() {
        return get("models/item/diamond_leggings_diamond_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondLeggingsEmeraldTrim() {
        return get("models/item/diamond_leggings_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondLeggingsGoldTrim() {
        return get("models/item/diamond_leggings_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondLeggingsIronTrim() {
        return get("models/item/diamond_leggings_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondLeggingsLapisTrim() {
        return get("models/item/diamond_leggings_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondLeggingsNetheriteTrim() {
        return get("models/item/diamond_leggings_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondLeggingsQuartzTrim() {
        return get("models/item/diamond_leggings_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondLeggingsRedstoneTrim() {
        return get("models/item/diamond_leggings_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondOre() {
        return get("models/item/diamond_ore.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondPickaxe() {
        return get("models/item/diamond_pickaxe.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondShovel() {
        return get("models/item/diamond_shovel.json");
    }

    @Override
    public @Nullable ModelResource itemDiamondSword() {
        return get("models/item/diamond_sword.json");
    }

    @Override
    public @Nullable ModelResource itemDiorite() {
        return get("models/item/diorite.json");
    }

    @Override
    public @Nullable ModelResource itemDioriteSlab() {
        return get("models/item/diorite_slab.json");
    }

    @Override
    public @Nullable ModelResource itemDioriteStairs() {
        return get("models/item/diorite_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemDioriteWall() {
        return get("models/item/diorite_wall.json");
    }

    @Override
    public @Nullable ModelResource itemDirt() {
        return get("models/item/dirt.json");
    }

    @Override
    public @Nullable ModelResource itemDirtPath() {
        return get("models/item/dirt_path.json");
    }

    @Override
    public @Nullable ModelResource itemDiscFragment5() {
        return get("models/item/disc_fragment_5.json");
    }

    @Override
    public @Nullable ModelResource itemDispenser() {
        return get("models/item/dispenser.json");
    }

    @Override
    public @Nullable ModelResource itemDolphinSpawnEgg() {
        return get("models/item/dolphin_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemDonkeySpawnEgg() {
        return get("models/item/donkey_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemDragonBreath() {
        return get("models/item/dragon_breath.json");
    }

    @Override
    public @Nullable ModelResource itemDragonEgg() {
        return get("models/item/dragon_egg.json");
    }

    @Override
    public @Nullable ModelResource itemDragonHead() {
        return get("models/item/dragon_head.json");
    }

    @Override
    public @Nullable ModelResource itemDriedKelp() {
        return get("models/item/dried_kelp.json");
    }

    @Override
    public @Nullable ModelResource itemDriedKelpBlock() {
        return get("models/item/dried_kelp_block.json");
    }

    @Override
    public @Nullable ModelResource itemDripstoneBlock() {
        return get("models/item/dripstone_block.json");
    }

    @Override
    public @Nullable ModelResource itemDropper() {
        return get("models/item/dropper.json");
    }

    @Override
    public @Nullable ModelResource itemDrownedSpawnEgg() {
        return get("models/item/drowned_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemDuneArmorTrimSmithingTemplate() {
        return get("models/item/dune_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemEchoShard() {
        return get("models/item/echo_shard.json");
    }

    @Override
    public @Nullable ModelResource itemEgg() {
        return get("models/item/egg.json");
    }

    @Override
    public @Nullable ModelResource itemElderGuardianSpawnEgg() {
        return get("models/item/elder_guardian_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemElytra() {
        return get("models/item/elytra.json");
    }

    @Override
    public @Nullable ModelResource itemEmerald() {
        return get("models/item/emerald.json");
    }

    @Override
    public @Nullable ModelResource itemEmeraldBlock() {
        return get("models/item/emerald_block.json");
    }

    @Override
    public @Nullable ModelResource itemEmeraldOre() {
        return get("models/item/emerald_ore.json");
    }

    @Override
    public @Nullable ModelResource itemEnchantedBook() {
        return get("models/item/enchanted_book.json");
    }

    @Override
    public @Nullable ModelResource itemEnchantedGoldenApple() {
        return get("models/item/enchanted_golden_apple.json");
    }

    @Override
    public @Nullable ModelResource itemEnchantingTable() {
        return get("models/item/enchanting_table.json");
    }

    @Override
    public @Nullable ModelResource itemEndCrystal() {
        return get("models/item/end_crystal.json");
    }

    @Override
    public @Nullable ModelResource itemEndPortalFrame() {
        return get("models/item/end_portal_frame.json");
    }

    @Override
    public @Nullable ModelResource itemEndRod() {
        return get("models/item/end_rod.json");
    }

    @Override
    public @Nullable ModelResource itemEndStone() {
        return get("models/item/end_stone.json");
    }

    @Override
    public @Nullable ModelResource itemEndStoneBrickSlab() {
        return get("models/item/end_stone_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource itemEndStoneBrickStairs() {
        return get("models/item/end_stone_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemEndStoneBrickWall() {
        return get("models/item/end_stone_brick_wall.json");
    }

    @Override
    public @Nullable ModelResource itemEndStoneBricks() {
        return get("models/item/end_stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemEnderChest() {
        return get("models/item/ender_chest.json");
    }

    @Override
    public @Nullable ModelResource itemEnderDragonSpawnEgg() {
        return get("models/item/ender_dragon_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemEnderEye() {
        return get("models/item/ender_eye.json");
    }

    @Override
    public @Nullable ModelResource itemEnderPearl() {
        return get("models/item/ender_pearl.json");
    }

    @Override
    public @Nullable ModelResource itemEndermanSpawnEgg() {
        return get("models/item/enderman_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemEndermiteSpawnEgg() {
        return get("models/item/endermite_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemEvokerSpawnEgg() {
        return get("models/item/evoker_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemExperienceBottle() {
        return get("models/item/experience_bottle.json");
    }

    @Override
    public @Nullable ModelResource itemExplorerPotterySherd() {
        return get("models/item/explorer_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemExposedChiseledCopper() {
        return get("models/item/exposed_chiseled_copper.json");
    }

    @Override
    public @Nullable ModelResource itemExposedCopper() {
        return get("models/item/exposed_copper.json");
    }

    @Override
    public @Nullable ModelResource itemExposedCopperBulb() {
        return get("models/item/exposed_copper_bulb.json");
    }

    @Override
    public @Nullable ModelResource itemExposedCopperDoor() {
        return get("models/item/exposed_copper_door.json");
    }

    @Override
    public @Nullable ModelResource itemExposedCopperGrate() {
        return get("models/item/exposed_copper_grate.json");
    }

    @Override
    public @Nullable ModelResource itemExposedCopperTrapdoor() {
        return get("models/item/exposed_copper_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemExposedCutCopper() {
        return get("models/item/exposed_cut_copper.json");
    }

    @Override
    public @Nullable ModelResource itemExposedCutCopperSlab() {
        return get("models/item/exposed_cut_copper_slab.json");
    }

    @Override
    public @Nullable ModelResource itemExposedCutCopperStairs() {
        return get("models/item/exposed_cut_copper_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemEyeArmorTrimSmithingTemplate() {
        return get("models/item/eye_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemFarmland() {
        return get("models/item/farmland.json");
    }

    @Override
    public @Nullable ModelResource itemFeather() {
        return get("models/item/feather.json");
    }

    @Override
    public @Nullable ModelResource itemFermentedSpiderEye() {
        return get("models/item/fermented_spider_eye.json");
    }

    @Override
    public @Nullable ModelResource itemFern() {
        return get("models/item/fern.json");
    }

    @Override
    public @Nullable ModelResource itemFilledMap() {
        return get("models/item/filled_map.json");
    }

    @Override
    public @Nullable ModelResource itemFireCharge() {
        return get("models/item/fire_charge.json");
    }

    @Override
    public @Nullable ModelResource itemFireCoral() {
        return get("models/item/fire_coral.json");
    }

    @Override
    public @Nullable ModelResource itemFireCoralBlock() {
        return get("models/item/fire_coral_block.json");
    }

    @Override
    public @Nullable ModelResource itemFireCoralFan() {
        return get("models/item/fire_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource itemFireworkRocket() {
        return get("models/item/firework_rocket.json");
    }

    @Override
    public @Nullable ModelResource itemFireworkStar() {
        return get("models/item/firework_star.json");
    }

    @Override
    public @Nullable ModelResource itemFishingRod() {
        return get("models/item/fishing_rod.json");
    }

    @Override
    public @Nullable ModelResource itemFishingRodCast() {
        return get("models/item/fishing_rod_cast.json");
    }

    @Override
    public @Nullable ModelResource itemFletchingTable() {
        return get("models/item/fletching_table.json");
    }

    @Override
    public @Nullable ModelResource itemFlint() {
        return get("models/item/flint.json");
    }

    @Override
    public @Nullable ModelResource itemFlintAndSteel() {
        return get("models/item/flint_and_steel.json");
    }

    @Override
    public @Nullable ModelResource itemFlowArmorTrimSmithingTemplate() {
        return get("models/item/flow_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemFlowBannerPattern() {
        return get("models/item/flow_banner_pattern.json");
    }

    @Override
    public @Nullable ModelResource itemFlowPotterySherd() {
        return get("models/item/flow_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemFlowerBannerPattern() {
        return get("models/item/flower_banner_pattern.json");
    }

    @Override
    public @Nullable ModelResource itemFlowerPot() {
        return get("models/item/flower_pot.json");
    }

    @Override
    public @Nullable ModelResource itemFloweringAzalea() {
        return get("models/item/flowering_azalea.json");
    }

    @Override
    public @Nullable ModelResource itemFloweringAzaleaLeaves() {
        return get("models/item/flowering_azalea_leaves.json");
    }

    @Override
    public @Nullable ModelResource itemFoxSpawnEgg() {
        return get("models/item/fox_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemFriendPotterySherd() {
        return get("models/item/friend_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemFrogSpawnEgg() {
        return get("models/item/frog_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemFrogspawn() {
        return get("models/item/frogspawn.json");
    }

    @Override
    public @Nullable ModelResource itemFurnace() {
        return get("models/item/furnace.json");
    }

    @Override
    public @Nullable ModelResource itemFurnaceMinecart() {
        return get("models/item/furnace_minecart.json");
    }

    @Override
    public @Nullable ModelResource itemGenerated() {
        return get("models/item/generated.json");
    }

    @Override
    public @Nullable ModelResource itemGhastSpawnEgg() {
        return get("models/item/ghast_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemGhastTear() {
        return get("models/item/ghast_tear.json");
    }

    @Override
    public @Nullable ModelResource itemGildedBlackstone() {
        return get("models/item/gilded_blackstone.json");
    }

    @Override
    public @Nullable ModelResource itemGlass() {
        return get("models/item/glass.json");
    }

    @Override
    public @Nullable ModelResource itemGlassBottle() {
        return get("models/item/glass_bottle.json");
    }

    @Override
    public @Nullable ModelResource itemGlassPane() {
        return get("models/item/glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemGlisteringMelonSlice() {
        return get("models/item/glistering_melon_slice.json");
    }

    @Override
    public @Nullable ModelResource itemGlobeBannerPattern() {
        return get("models/item/globe_banner_pattern.json");
    }

    @Override
    public @Nullable ModelResource itemGlowBerries() {
        return get("models/item/glow_berries.json");
    }

    @Override
    public @Nullable ModelResource itemGlowInkSac() {
        return get("models/item/glow_ink_sac.json");
    }

    @Override
    public @Nullable ModelResource itemGlowItemFrame() {
        return get("models/item/glow_item_frame.json");
    }

    @Override
    public @Nullable ModelResource itemGlowLichen() {
        return get("models/item/glow_lichen.json");
    }

    @Override
    public @Nullable ModelResource itemGlowSquidSpawnEgg() {
        return get("models/item/glow_squid_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemGlowstone() {
        return get("models/item/glowstone.json");
    }

    @Override
    public @Nullable ModelResource itemGlowstoneDust() {
        return get("models/item/glowstone_dust.json");
    }

    @Override
    public @Nullable ModelResource itemGoatHorn() {
        return get("models/item/goat_horn.json");
    }

    @Override
    public @Nullable ModelResource itemGoatSpawnEgg() {
        return get("models/item/goat_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemGoldBlock() {
        return get("models/item/gold_block.json");
    }

    @Override
    public @Nullable ModelResource itemGoldIngot() {
        return get("models/item/gold_ingot.json");
    }

    @Override
    public @Nullable ModelResource itemGoldNugget() {
        return get("models/item/gold_nugget.json");
    }

    @Override
    public @Nullable ModelResource itemGoldOre() {
        return get("models/item/gold_ore.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenApple() {
        return get("models/item/golden_apple.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenAxe() {
        return get("models/item/golden_axe.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenBoots() {
        return get("models/item/golden_boots.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenBootsAmethystTrim() {
        return get("models/item/golden_boots_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenBootsCopperTrim() {
        return get("models/item/golden_boots_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenBootsDiamondTrim() {
        return get("models/item/golden_boots_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenBootsEmeraldTrim() {
        return get("models/item/golden_boots_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenBootsGoldDarkerTrim() {
        return get("models/item/golden_boots_gold_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenBootsIronTrim() {
        return get("models/item/golden_boots_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenBootsLapisTrim() {
        return get("models/item/golden_boots_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenBootsNetheriteTrim() {
        return get("models/item/golden_boots_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenBootsQuartzTrim() {
        return get("models/item/golden_boots_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenBootsRedstoneTrim() {
        return get("models/item/golden_boots_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenCarrot() {
        return get("models/item/golden_carrot.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenChestplate() {
        return get("models/item/golden_chestplate.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenChestplateAmethystTrim() {
        return get("models/item/golden_chestplate_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenChestplateCopperTrim() {
        return get("models/item/golden_chestplate_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenChestplateDiamondTrim() {
        return get("models/item/golden_chestplate_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenChestplateEmeraldTrim() {
        return get("models/item/golden_chestplate_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenChestplateGoldDarkerTrim() {
        return get("models/item/golden_chestplate_gold_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenChestplateIronTrim() {
        return get("models/item/golden_chestplate_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenChestplateLapisTrim() {
        return get("models/item/golden_chestplate_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenChestplateNetheriteTrim() {
        return get("models/item/golden_chestplate_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenChestplateQuartzTrim() {
        return get("models/item/golden_chestplate_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenChestplateRedstoneTrim() {
        return get("models/item/golden_chestplate_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenHelmet() {
        return get("models/item/golden_helmet.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenHelmetAmethystTrim() {
        return get("models/item/golden_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenHelmetCopperTrim() {
        return get("models/item/golden_helmet_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenHelmetDiamondTrim() {
        return get("models/item/golden_helmet_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenHelmetEmeraldTrim() {
        return get("models/item/golden_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenHelmetGoldDarkerTrim() {
        return get("models/item/golden_helmet_gold_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenHelmetIronTrim() {
        return get("models/item/golden_helmet_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenHelmetLapisTrim() {
        return get("models/item/golden_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenHelmetNetheriteTrim() {
        return get("models/item/golden_helmet_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenHelmetQuartzTrim() {
        return get("models/item/golden_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenHelmetRedstoneTrim() {
        return get("models/item/golden_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenHoe() {
        return get("models/item/golden_hoe.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenHorseArmor() {
        return get("models/item/golden_horse_armor.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenLeggings() {
        return get("models/item/golden_leggings.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenLeggingsAmethystTrim() {
        return get("models/item/golden_leggings_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenLeggingsCopperTrim() {
        return get("models/item/golden_leggings_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenLeggingsDiamondTrim() {
        return get("models/item/golden_leggings_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenLeggingsEmeraldTrim() {
        return get("models/item/golden_leggings_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenLeggingsGoldDarkerTrim() {
        return get("models/item/golden_leggings_gold_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenLeggingsIronTrim() {
        return get("models/item/golden_leggings_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenLeggingsLapisTrim() {
        return get("models/item/golden_leggings_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenLeggingsNetheriteTrim() {
        return get("models/item/golden_leggings_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenLeggingsQuartzTrim() {
        return get("models/item/golden_leggings_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenLeggingsRedstoneTrim() {
        return get("models/item/golden_leggings_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenPickaxe() {
        return get("models/item/golden_pickaxe.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenShovel() {
        return get("models/item/golden_shovel.json");
    }

    @Override
    public @Nullable ModelResource itemGoldenSword() {
        return get("models/item/golden_sword.json");
    }

    @Override
    public @Nullable ModelResource itemGranite() {
        return get("models/item/granite.json");
    }

    @Override
    public @Nullable ModelResource itemGraniteSlab() {
        return get("models/item/granite_slab.json");
    }

    @Override
    public @Nullable ModelResource itemGraniteStairs() {
        return get("models/item/granite_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemGraniteWall() {
        return get("models/item/granite_wall.json");
    }

    @Override
    public @Nullable ModelResource itemGrassBlock() {
        return get("models/item/grass_block.json");
    }

    @Override
    public @Nullable ModelResource itemGravel() {
        return get("models/item/gravel.json");
    }

    @Override
    public @Nullable ModelResource itemGrayBanner() {
        return get("models/item/gray_banner.json");
    }

    @Override
    public @Nullable ModelResource itemGrayBed() {
        return get("models/item/gray_bed.json");
    }

    @Override
    public @Nullable ModelResource itemGrayCandle() {
        return get("models/item/gray_candle.json");
    }

    @Override
    public @Nullable ModelResource itemGrayCarpet() {
        return get("models/item/gray_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemGrayConcrete() {
        return get("models/item/gray_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemGrayConcretePowder() {
        return get("models/item/gray_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemGrayDye() {
        return get("models/item/gray_dye.json");
    }

    @Override
    public @Nullable ModelResource itemGrayGlazedTerracotta() {
        return get("models/item/gray_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemGrayShulkerBox() {
        return get("models/item/gray_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemGrayStainedGlass() {
        return get("models/item/gray_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemGrayStainedGlassPane() {
        return get("models/item/gray_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemGrayTerracotta() {
        return get("models/item/gray_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemGrayWool() {
        return get("models/item/gray_wool.json");
    }

    @Override
    public @Nullable ModelResource itemGreenBanner() {
        return get("models/item/green_banner.json");
    }

    @Override
    public @Nullable ModelResource itemGreenBed() {
        return get("models/item/green_bed.json");
    }

    @Override
    public @Nullable ModelResource itemGreenCandle() {
        return get("models/item/green_candle.json");
    }

    @Override
    public @Nullable ModelResource itemGreenCarpet() {
        return get("models/item/green_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemGreenConcrete() {
        return get("models/item/green_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemGreenConcretePowder() {
        return get("models/item/green_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemGreenDye() {
        return get("models/item/green_dye.json");
    }

    @Override
    public @Nullable ModelResource itemGreenGlazedTerracotta() {
        return get("models/item/green_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemGreenShulkerBox() {
        return get("models/item/green_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemGreenStainedGlass() {
        return get("models/item/green_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemGreenStainedGlassPane() {
        return get("models/item/green_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemGreenTerracotta() {
        return get("models/item/green_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemGreenWool() {
        return get("models/item/green_wool.json");
    }

    @Override
    public @Nullable ModelResource itemGrindstone() {
        return get("models/item/grindstone.json");
    }

    @Override
    public @Nullable ModelResource itemGuardianSpawnEgg() {
        return get("models/item/guardian_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemGunpowder() {
        return get("models/item/gunpowder.json");
    }

    @Override
    public @Nullable ModelResource itemGusterBannerPattern() {
        return get("models/item/guster_banner_pattern.json");
    }

    @Override
    public @Nullable ModelResource itemGusterPotterySherd() {
        return get("models/item/guster_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemHandheld() {
        return get("models/item/handheld.json");
    }

    @Override
    public @Nullable ModelResource itemHandheldMace() {
        return get("models/item/handheld_mace.json");
    }

    @Override
    public @Nullable ModelResource itemHandheldRod() {
        return get("models/item/handheld_rod.json");
    }

    @Override
    public @Nullable ModelResource itemHangingRoots() {
        return get("models/item/hanging_roots.json");
    }

    @Override
    public @Nullable ModelResource itemHayBlock() {
        return get("models/item/hay_block.json");
    }

    @Override
    public @Nullable ModelResource itemHeartOfTheSea() {
        return get("models/item/heart_of_the_sea.json");
    }

    @Override
    public @Nullable ModelResource itemHeartPotterySherd() {
        return get("models/item/heart_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemHeartbreakPotterySherd() {
        return get("models/item/heartbreak_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemHeavyCore() {
        return get("models/item/heavy_core.json");
    }

    @Override
    public @Nullable ModelResource itemHeavyWeightedPressurePlate() {
        return get("models/item/heavy_weighted_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemHoglinSpawnEgg() {
        return get("models/item/hoglin_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemHoneyBlock() {
        return get("models/item/honey_block.json");
    }

    @Override
    public @Nullable ModelResource itemHoneyBottle() {
        return get("models/item/honey_bottle.json");
    }

    @Override
    public @Nullable ModelResource itemHoneycomb() {
        return get("models/item/honeycomb.json");
    }

    @Override
    public @Nullable ModelResource itemHoneycombBlock() {
        return get("models/item/honeycomb_block.json");
    }

    @Override
    public @Nullable ModelResource itemHopper() {
        return get("models/item/hopper.json");
    }

    @Override
    public @Nullable ModelResource itemHopperMinecart() {
        return get("models/item/hopper_minecart.json");
    }

    @Override
    public @Nullable ModelResource itemHornCoral() {
        return get("models/item/horn_coral.json");
    }

    @Override
    public @Nullable ModelResource itemHornCoralBlock() {
        return get("models/item/horn_coral_block.json");
    }

    @Override
    public @Nullable ModelResource itemHornCoralFan() {
        return get("models/item/horn_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource itemHorseSpawnEgg() {
        return get("models/item/horse_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemHostArmorTrimSmithingTemplate() {
        return get("models/item/host_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemHowlPotterySherd() {
        return get("models/item/howl_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemHuskSpawnEgg() {
        return get("models/item/husk_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemIce() {
        return get("models/item/ice.json");
    }

    @Override
    public @Nullable ModelResource itemInfestedChiseledStoneBricks() {
        return get("models/item/infested_chiseled_stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemInfestedCobblestone() {
        return get("models/item/infested_cobblestone.json");
    }

    @Override
    public @Nullable ModelResource itemInfestedCrackedStoneBricks() {
        return get("models/item/infested_cracked_stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemInfestedDeepslate() {
        return get("models/item/infested_deepslate.json");
    }

    @Override
    public @Nullable ModelResource itemInfestedMossyStoneBricks() {
        return get("models/item/infested_mossy_stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemInfestedStone() {
        return get("models/item/infested_stone.json");
    }

    @Override
    public @Nullable ModelResource itemInfestedStoneBricks() {
        return get("models/item/infested_stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemInkSac() {
        return get("models/item/ink_sac.json");
    }

    @Override
    public @Nullable ModelResource itemIronAxe() {
        return get("models/item/iron_axe.json");
    }

    @Override
    public @Nullable ModelResource itemIronBars() {
        return get("models/item/iron_bars.json");
    }

    @Override
    public @Nullable ModelResource itemIronBlock() {
        return get("models/item/iron_block.json");
    }

    @Override
    public @Nullable ModelResource itemIronBoots() {
        return get("models/item/iron_boots.json");
    }

    @Override
    public @Nullable ModelResource itemIronBootsAmethystTrim() {
        return get("models/item/iron_boots_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronBootsCopperTrim() {
        return get("models/item/iron_boots_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronBootsDiamondTrim() {
        return get("models/item/iron_boots_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronBootsEmeraldTrim() {
        return get("models/item/iron_boots_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronBootsGoldTrim() {
        return get("models/item/iron_boots_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronBootsIronDarkerTrim() {
        return get("models/item/iron_boots_iron_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronBootsLapisTrim() {
        return get("models/item/iron_boots_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronBootsNetheriteTrim() {
        return get("models/item/iron_boots_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronBootsQuartzTrim() {
        return get("models/item/iron_boots_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronBootsRedstoneTrim() {
        return get("models/item/iron_boots_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronChestplate() {
        return get("models/item/iron_chestplate.json");
    }

    @Override
    public @Nullable ModelResource itemIronChestplateAmethystTrim() {
        return get("models/item/iron_chestplate_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronChestplateCopperTrim() {
        return get("models/item/iron_chestplate_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronChestplateDiamondTrim() {
        return get("models/item/iron_chestplate_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronChestplateEmeraldTrim() {
        return get("models/item/iron_chestplate_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronChestplateGoldTrim() {
        return get("models/item/iron_chestplate_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronChestplateIronDarkerTrim() {
        return get("models/item/iron_chestplate_iron_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronChestplateLapisTrim() {
        return get("models/item/iron_chestplate_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronChestplateNetheriteTrim() {
        return get("models/item/iron_chestplate_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronChestplateQuartzTrim() {
        return get("models/item/iron_chestplate_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronChestplateRedstoneTrim() {
        return get("models/item/iron_chestplate_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronDoor() {
        return get("models/item/iron_door.json");
    }

    @Override
    public @Nullable ModelResource itemIronGolemSpawnEgg() {
        return get("models/item/iron_golem_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemIronHelmet() {
        return get("models/item/iron_helmet.json");
    }

    @Override
    public @Nullable ModelResource itemIronHelmetAmethystTrim() {
        return get("models/item/iron_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronHelmetCopperTrim() {
        return get("models/item/iron_helmet_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronHelmetDiamondTrim() {
        return get("models/item/iron_helmet_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronHelmetEmeraldTrim() {
        return get("models/item/iron_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronHelmetGoldTrim() {
        return get("models/item/iron_helmet_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronHelmetIronDarkerTrim() {
        return get("models/item/iron_helmet_iron_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronHelmetLapisTrim() {
        return get("models/item/iron_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronHelmetNetheriteTrim() {
        return get("models/item/iron_helmet_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronHelmetQuartzTrim() {
        return get("models/item/iron_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronHelmetRedstoneTrim() {
        return get("models/item/iron_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronHoe() {
        return get("models/item/iron_hoe.json");
    }

    @Override
    public @Nullable ModelResource itemIronHorseArmor() {
        return get("models/item/iron_horse_armor.json");
    }

    @Override
    public @Nullable ModelResource itemIronIngot() {
        return get("models/item/iron_ingot.json");
    }

    @Override
    public @Nullable ModelResource itemIronLeggings() {
        return get("models/item/iron_leggings.json");
    }

    @Override
    public @Nullable ModelResource itemIronLeggingsAmethystTrim() {
        return get("models/item/iron_leggings_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronLeggingsCopperTrim() {
        return get("models/item/iron_leggings_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronLeggingsDiamondTrim() {
        return get("models/item/iron_leggings_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronLeggingsEmeraldTrim() {
        return get("models/item/iron_leggings_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronLeggingsGoldTrim() {
        return get("models/item/iron_leggings_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronLeggingsIronDarkerTrim() {
        return get("models/item/iron_leggings_iron_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronLeggingsLapisTrim() {
        return get("models/item/iron_leggings_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronLeggingsNetheriteTrim() {
        return get("models/item/iron_leggings_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronLeggingsQuartzTrim() {
        return get("models/item/iron_leggings_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronLeggingsRedstoneTrim() {
        return get("models/item/iron_leggings_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemIronNugget() {
        return get("models/item/iron_nugget.json");
    }

    @Override
    public @Nullable ModelResource itemIronOre() {
        return get("models/item/iron_ore.json");
    }

    @Override
    public @Nullable ModelResource itemIronPickaxe() {
        return get("models/item/iron_pickaxe.json");
    }

    @Override
    public @Nullable ModelResource itemIronShovel() {
        return get("models/item/iron_shovel.json");
    }

    @Override
    public @Nullable ModelResource itemIronSword() {
        return get("models/item/iron_sword.json");
    }

    @Override
    public @Nullable ModelResource itemIronTrapdoor() {
        return get("models/item/iron_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemItemFrame() {
        return get("models/item/item_frame.json");
    }

    @Override
    public @Nullable ModelResource itemJackOLantern() {
        return get("models/item/jack_o_lantern.json");
    }

    @Override
    public @Nullable ModelResource itemJigsaw() {
        return get("models/item/jigsaw.json");
    }

    @Override
    public @Nullable ModelResource itemJukebox() {
        return get("models/item/jukebox.json");
    }

    @Override
    public @Nullable ModelResource itemJungleBoat() {
        return get("models/item/jungle_boat.json");
    }

    @Override
    public @Nullable ModelResource itemJungleButton() {
        return get("models/item/jungle_button.json");
    }

    @Override
    public @Nullable ModelResource itemJungleChestBoat() {
        return get("models/item/jungle_chest_boat.json");
    }

    @Override
    public @Nullable ModelResource itemJungleDoor() {
        return get("models/item/jungle_door.json");
    }

    @Override
    public @Nullable ModelResource itemJungleFence() {
        return get("models/item/jungle_fence.json");
    }

    @Override
    public @Nullable ModelResource itemJungleFenceGate() {
        return get("models/item/jungle_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource itemJungleHangingSign() {
        return get("models/item/jungle_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource itemJungleLeaves() {
        return get("models/item/jungle_leaves.json");
    }

    @Override
    public @Nullable ModelResource itemJungleLog() {
        return get("models/item/jungle_log.json");
    }

    @Override
    public @Nullable ModelResource itemJunglePlanks() {
        return get("models/item/jungle_planks.json");
    }

    @Override
    public @Nullable ModelResource itemJunglePressurePlate() {
        return get("models/item/jungle_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemJungleSapling() {
        return get("models/item/jungle_sapling.json");
    }

    @Override
    public @Nullable ModelResource itemJungleSign() {
        return get("models/item/jungle_sign.json");
    }

    @Override
    public @Nullable ModelResource itemJungleSlab() {
        return get("models/item/jungle_slab.json");
    }

    @Override
    public @Nullable ModelResource itemJungleStairs() {
        return get("models/item/jungle_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemJungleTrapdoor() {
        return get("models/item/jungle_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemJungleWood() {
        return get("models/item/jungle_wood.json");
    }

    @Override
    public @Nullable ModelResource itemKelp() {
        return get("models/item/kelp.json");
    }

    @Override
    public @Nullable ModelResource itemKnowledgeBook() {
        return get("models/item/knowledge_book.json");
    }

    @Override
    public @Nullable ModelResource itemLadder() {
        return get("models/item/ladder.json");
    }

    @Override
    public @Nullable ModelResource itemLantern() {
        return get("models/item/lantern.json");
    }

    @Override
    public @Nullable ModelResource itemLapisBlock() {
        return get("models/item/lapis_block.json");
    }

    @Override
    public @Nullable ModelResource itemLapisLazuli() {
        return get("models/item/lapis_lazuli.json");
    }

    @Override
    public @Nullable ModelResource itemLapisOre() {
        return get("models/item/lapis_ore.json");
    }

    @Override
    public @Nullable ModelResource itemLargeAmethystBud() {
        return get("models/item/large_amethyst_bud.json");
    }

    @Override
    public @Nullable ModelResource itemLargeFern() {
        return get("models/item/large_fern.json");
    }

    @Override
    public @Nullable ModelResource itemLavaBucket() {
        return get("models/item/lava_bucket.json");
    }

    @Override
    public @Nullable ModelResource itemLead() {
        return get("models/item/lead.json");
    }

    @Override
    public @Nullable ModelResource itemLeather() {
        return get("models/item/leather.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherBoots() {
        return get("models/item/leather_boots.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherBootsAmethystTrim() {
        return get("models/item/leather_boots_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherBootsCopperTrim() {
        return get("models/item/leather_boots_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherBootsDiamondTrim() {
        return get("models/item/leather_boots_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherBootsEmeraldTrim() {
        return get("models/item/leather_boots_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherBootsGoldTrim() {
        return get("models/item/leather_boots_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherBootsIronTrim() {
        return get("models/item/leather_boots_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherBootsLapisTrim() {
        return get("models/item/leather_boots_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherBootsNetheriteTrim() {
        return get("models/item/leather_boots_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherBootsQuartzTrim() {
        return get("models/item/leather_boots_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherBootsRedstoneTrim() {
        return get("models/item/leather_boots_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherChestplate() {
        return get("models/item/leather_chestplate.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherChestplateAmethystTrim() {
        return get("models/item/leather_chestplate_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherChestplateCopperTrim() {
        return get("models/item/leather_chestplate_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherChestplateDiamondTrim() {
        return get("models/item/leather_chestplate_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherChestplateEmeraldTrim() {
        return get("models/item/leather_chestplate_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherChestplateGoldTrim() {
        return get("models/item/leather_chestplate_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherChestplateIronTrim() {
        return get("models/item/leather_chestplate_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherChestplateLapisTrim() {
        return get("models/item/leather_chestplate_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherChestplateNetheriteTrim() {
        return get("models/item/leather_chestplate_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherChestplateQuartzTrim() {
        return get("models/item/leather_chestplate_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherChestplateRedstoneTrim() {
        return get("models/item/leather_chestplate_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherHelmet() {
        return get("models/item/leather_helmet.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherHelmetAmethystTrim() {
        return get("models/item/leather_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherHelmetCopperTrim() {
        return get("models/item/leather_helmet_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherHelmetDiamondTrim() {
        return get("models/item/leather_helmet_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherHelmetEmeraldTrim() {
        return get("models/item/leather_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherHelmetGoldTrim() {
        return get("models/item/leather_helmet_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherHelmetIronTrim() {
        return get("models/item/leather_helmet_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherHelmetLapisTrim() {
        return get("models/item/leather_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherHelmetNetheriteTrim() {
        return get("models/item/leather_helmet_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherHelmetQuartzTrim() {
        return get("models/item/leather_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherHelmetRedstoneTrim() {
        return get("models/item/leather_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherHorseArmor() {
        return get("models/item/leather_horse_armor.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherLeggings() {
        return get("models/item/leather_leggings.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherLeggingsAmethystTrim() {
        return get("models/item/leather_leggings_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherLeggingsCopperTrim() {
        return get("models/item/leather_leggings_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherLeggingsDiamondTrim() {
        return get("models/item/leather_leggings_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherLeggingsEmeraldTrim() {
        return get("models/item/leather_leggings_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherLeggingsGoldTrim() {
        return get("models/item/leather_leggings_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherLeggingsIronTrim() {
        return get("models/item/leather_leggings_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherLeggingsLapisTrim() {
        return get("models/item/leather_leggings_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherLeggingsNetheriteTrim() {
        return get("models/item/leather_leggings_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherLeggingsQuartzTrim() {
        return get("models/item/leather_leggings_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLeatherLeggingsRedstoneTrim() {
        return get("models/item/leather_leggings_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemLectern() {
        return get("models/item/lectern.json");
    }

    @Override
    public @Nullable ModelResource itemLever() {
        return get("models/item/lever.json");
    }

    @Override
    public @Nullable ModelResource itemLight() {
        return get("models/item/light.json");
    }

    @Override
    public @Nullable ModelResource itemLight00() {
        return get("models/item/light_00.json");
    }

    @Override
    public @Nullable ModelResource itemLight01() {
        return get("models/item/light_01.json");
    }

    @Override
    public @Nullable ModelResource itemLight02() {
        return get("models/item/light_02.json");
    }

    @Override
    public @Nullable ModelResource itemLight03() {
        return get("models/item/light_03.json");
    }

    @Override
    public @Nullable ModelResource itemLight04() {
        return get("models/item/light_04.json");
    }

    @Override
    public @Nullable ModelResource itemLight05() {
        return get("models/item/light_05.json");
    }

    @Override
    public @Nullable ModelResource itemLight06() {
        return get("models/item/light_06.json");
    }

    @Override
    public @Nullable ModelResource itemLight07() {
        return get("models/item/light_07.json");
    }

    @Override
    public @Nullable ModelResource itemLight08() {
        return get("models/item/light_08.json");
    }

    @Override
    public @Nullable ModelResource itemLight09() {
        return get("models/item/light_09.json");
    }

    @Override
    public @Nullable ModelResource itemLight10() {
        return get("models/item/light_10.json");
    }

    @Override
    public @Nullable ModelResource itemLight11() {
        return get("models/item/light_11.json");
    }

    @Override
    public @Nullable ModelResource itemLight12() {
        return get("models/item/light_12.json");
    }

    @Override
    public @Nullable ModelResource itemLight13() {
        return get("models/item/light_13.json");
    }

    @Override
    public @Nullable ModelResource itemLight14() {
        return get("models/item/light_14.json");
    }

    @Override
    public @Nullable ModelResource itemLight15() {
        return get("models/item/light_15.json");
    }

    @Override
    public @Nullable ModelResource itemLightBlueBanner() {
        return get("models/item/light_blue_banner.json");
    }

    @Override
    public @Nullable ModelResource itemLightBlueBed() {
        return get("models/item/light_blue_bed.json");
    }

    @Override
    public @Nullable ModelResource itemLightBlueCandle() {
        return get("models/item/light_blue_candle.json");
    }

    @Override
    public @Nullable ModelResource itemLightBlueCarpet() {
        return get("models/item/light_blue_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemLightBlueConcrete() {
        return get("models/item/light_blue_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemLightBlueConcretePowder() {
        return get("models/item/light_blue_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemLightBlueDye() {
        return get("models/item/light_blue_dye.json");
    }

    @Override
    public @Nullable ModelResource itemLightBlueGlazedTerracotta() {
        return get("models/item/light_blue_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemLightBlueShulkerBox() {
        return get("models/item/light_blue_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemLightBlueStainedGlass() {
        return get("models/item/light_blue_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemLightBlueStainedGlassPane() {
        return get("models/item/light_blue_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemLightBlueTerracotta() {
        return get("models/item/light_blue_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemLightBlueWool() {
        return get("models/item/light_blue_wool.json");
    }

    @Override
    public @Nullable ModelResource itemLightGrayBanner() {
        return get("models/item/light_gray_banner.json");
    }

    @Override
    public @Nullable ModelResource itemLightGrayBed() {
        return get("models/item/light_gray_bed.json");
    }

    @Override
    public @Nullable ModelResource itemLightGrayCandle() {
        return get("models/item/light_gray_candle.json");
    }

    @Override
    public @Nullable ModelResource itemLightGrayCarpet() {
        return get("models/item/light_gray_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemLightGrayConcrete() {
        return get("models/item/light_gray_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemLightGrayConcretePowder() {
        return get("models/item/light_gray_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemLightGrayDye() {
        return get("models/item/light_gray_dye.json");
    }

    @Override
    public @Nullable ModelResource itemLightGrayGlazedTerracotta() {
        return get("models/item/light_gray_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemLightGrayShulkerBox() {
        return get("models/item/light_gray_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemLightGrayStainedGlass() {
        return get("models/item/light_gray_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemLightGrayStainedGlassPane() {
        return get("models/item/light_gray_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemLightGrayTerracotta() {
        return get("models/item/light_gray_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemLightGrayWool() {
        return get("models/item/light_gray_wool.json");
    }

    @Override
    public @Nullable ModelResource itemLightWeightedPressurePlate() {
        return get("models/item/light_weighted_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemLightningRod() {
        return get("models/item/lightning_rod.json");
    }

    @Override
    public @Nullable ModelResource itemLilac() {
        return get("models/item/lilac.json");
    }

    @Override
    public @Nullable ModelResource itemLilyOfTheValley() {
        return get("models/item/lily_of_the_valley.json");
    }

    @Override
    public @Nullable ModelResource itemLilyPad() {
        return get("models/item/lily_pad.json");
    }

    @Override
    public @Nullable ModelResource itemLimeBanner() {
        return get("models/item/lime_banner.json");
    }

    @Override
    public @Nullable ModelResource itemLimeBed() {
        return get("models/item/lime_bed.json");
    }

    @Override
    public @Nullable ModelResource itemLimeCandle() {
        return get("models/item/lime_candle.json");
    }

    @Override
    public @Nullable ModelResource itemLimeCarpet() {
        return get("models/item/lime_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemLimeConcrete() {
        return get("models/item/lime_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemLimeConcretePowder() {
        return get("models/item/lime_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemLimeDye() {
        return get("models/item/lime_dye.json");
    }

    @Override
    public @Nullable ModelResource itemLimeGlazedTerracotta() {
        return get("models/item/lime_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemLimeShulkerBox() {
        return get("models/item/lime_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemLimeStainedGlass() {
        return get("models/item/lime_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemLimeStainedGlassPane() {
        return get("models/item/lime_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemLimeTerracotta() {
        return get("models/item/lime_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemLimeWool() {
        return get("models/item/lime_wool.json");
    }

    @Override
    public @Nullable ModelResource itemLingeringPotion() {
        return get("models/item/lingering_potion.json");
    }

    @Override
    public @Nullable ModelResource itemLlamaSpawnEgg() {
        return get("models/item/llama_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemLodestone() {
        return get("models/item/lodestone.json");
    }

    @Override
    public @Nullable ModelResource itemLoom() {
        return get("models/item/loom.json");
    }

    @Override
    public @Nullable ModelResource itemMace() {
        return get("models/item/mace.json");
    }

    @Override
    public @Nullable ModelResource itemMagentaBanner() {
        return get("models/item/magenta_banner.json");
    }

    @Override
    public @Nullable ModelResource itemMagentaBed() {
        return get("models/item/magenta_bed.json");
    }

    @Override
    public @Nullable ModelResource itemMagentaCandle() {
        return get("models/item/magenta_candle.json");
    }

    @Override
    public @Nullable ModelResource itemMagentaCarpet() {
        return get("models/item/magenta_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemMagentaConcrete() {
        return get("models/item/magenta_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemMagentaConcretePowder() {
        return get("models/item/magenta_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemMagentaDye() {
        return get("models/item/magenta_dye.json");
    }

    @Override
    public @Nullable ModelResource itemMagentaGlazedTerracotta() {
        return get("models/item/magenta_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemMagentaShulkerBox() {
        return get("models/item/magenta_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemMagentaStainedGlass() {
        return get("models/item/magenta_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemMagentaStainedGlassPane() {
        return get("models/item/magenta_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemMagentaTerracotta() {
        return get("models/item/magenta_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemMagentaWool() {
        return get("models/item/magenta_wool.json");
    }

    @Override
    public @Nullable ModelResource itemMagmaBlock() {
        return get("models/item/magma_block.json");
    }

    @Override
    public @Nullable ModelResource itemMagmaCream() {
        return get("models/item/magma_cream.json");
    }

    @Override
    public @Nullable ModelResource itemMagmaCubeSpawnEgg() {
        return get("models/item/magma_cube_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveBoat() {
        return get("models/item/mangrove_boat.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveButton() {
        return get("models/item/mangrove_button.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveChestBoat() {
        return get("models/item/mangrove_chest_boat.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveDoor() {
        return get("models/item/mangrove_door.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveFence() {
        return get("models/item/mangrove_fence.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveFenceGate() {
        return get("models/item/mangrove_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveHangingSign() {
        return get("models/item/mangrove_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveLeaves() {
        return get("models/item/mangrove_leaves.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveLog() {
        return get("models/item/mangrove_log.json");
    }

    @Override
    public @Nullable ModelResource itemMangrovePlanks() {
        return get("models/item/mangrove_planks.json");
    }

    @Override
    public @Nullable ModelResource itemMangrovePressurePlate() {
        return get("models/item/mangrove_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemMangrovePropagule() {
        return get("models/item/mangrove_propagule.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveRoots() {
        return get("models/item/mangrove_roots.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveSign() {
        return get("models/item/mangrove_sign.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveSlab() {
        return get("models/item/mangrove_slab.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveStairs() {
        return get("models/item/mangrove_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveTrapdoor() {
        return get("models/item/mangrove_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemMangroveWood() {
        return get("models/item/mangrove_wood.json");
    }

    @Override
    public @Nullable ModelResource itemMap() {
        return get("models/item/map.json");
    }

    @Override
    public @Nullable ModelResource itemMediumAmethystBud() {
        return get("models/item/medium_amethyst_bud.json");
    }

    @Override
    public @Nullable ModelResource itemMelon() {
        return get("models/item/melon.json");
    }

    @Override
    public @Nullable ModelResource itemMelonSeeds() {
        return get("models/item/melon_seeds.json");
    }

    @Override
    public @Nullable ModelResource itemMelonSlice() {
        return get("models/item/melon_slice.json");
    }

    @Override
    public @Nullable ModelResource itemMilkBucket() {
        return get("models/item/milk_bucket.json");
    }

    @Override
    public @Nullable ModelResource itemMinecart() {
        return get("models/item/minecart.json");
    }

    @Override
    public @Nullable ModelResource itemMinerPotterySherd() {
        return get("models/item/miner_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemMojangBannerPattern() {
        return get("models/item/mojang_banner_pattern.json");
    }

    @Override
    public @Nullable ModelResource itemMooshroomSpawnEgg() {
        return get("models/item/mooshroom_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemMossBlock() {
        return get("models/item/moss_block.json");
    }

    @Override
    public @Nullable ModelResource itemMossCarpet() {
        return get("models/item/moss_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemMossyCobblestone() {
        return get("models/item/mossy_cobblestone.json");
    }

    @Override
    public @Nullable ModelResource itemMossyCobblestoneSlab() {
        return get("models/item/mossy_cobblestone_slab.json");
    }

    @Override
    public @Nullable ModelResource itemMossyCobblestoneStairs() {
        return get("models/item/mossy_cobblestone_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemMossyCobblestoneWall() {
        return get("models/item/mossy_cobblestone_wall.json");
    }

    @Override
    public @Nullable ModelResource itemMossyStoneBrickSlab() {
        return get("models/item/mossy_stone_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource itemMossyStoneBrickStairs() {
        return get("models/item/mossy_stone_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemMossyStoneBrickWall() {
        return get("models/item/mossy_stone_brick_wall.json");
    }

    @Override
    public @Nullable ModelResource itemMossyStoneBricks() {
        return get("models/item/mossy_stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemMournerPotterySherd() {
        return get("models/item/mourner_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemMud() {
        return get("models/item/mud.json");
    }

    @Override
    public @Nullable ModelResource itemMudBrickSlab() {
        return get("models/item/mud_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource itemMudBrickStairs() {
        return get("models/item/mud_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemMudBrickWall() {
        return get("models/item/mud_brick_wall.json");
    }

    @Override
    public @Nullable ModelResource itemMudBricks() {
        return get("models/item/mud_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemMuddyMangroveRoots() {
        return get("models/item/muddy_mangrove_roots.json");
    }

    @Override
    public @Nullable ModelResource itemMuleSpawnEgg() {
        return get("models/item/mule_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemMushroomStem() {
        return get("models/item/mushroom_stem.json");
    }

    @Override
    public @Nullable ModelResource itemMushroomStew() {
        return get("models/item/mushroom_stew.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDisc11() {
        return get("models/item/music_disc_11.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDisc13() {
        return get("models/item/music_disc_13.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDisc5() {
        return get("models/item/music_disc_5.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscBlocks() {
        return get("models/item/music_disc_blocks.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscCat() {
        return get("models/item/music_disc_cat.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscChirp() {
        return get("models/item/music_disc_chirp.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscCreator() {
        return get("models/item/music_disc_creator.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscCreatorMusicBox() {
        return get("models/item/music_disc_creator_music_box.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscFar() {
        return get("models/item/music_disc_far.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscMall() {
        return get("models/item/music_disc_mall.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscMellohi() {
        return get("models/item/music_disc_mellohi.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscOtherside() {
        return get("models/item/music_disc_otherside.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscPigstep() {
        return get("models/item/music_disc_pigstep.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscPrecipice() {
        return get("models/item/music_disc_precipice.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscRelic() {
        return get("models/item/music_disc_relic.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscStal() {
        return get("models/item/music_disc_stal.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscStrad() {
        return get("models/item/music_disc_strad.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscWait() {
        return get("models/item/music_disc_wait.json");
    }

    @Override
    public @Nullable ModelResource itemMusicDiscWard() {
        return get("models/item/music_disc_ward.json");
    }

    @Override
    public @Nullable ModelResource itemMutton() {
        return get("models/item/mutton.json");
    }

    @Override
    public @Nullable ModelResource itemMycelium() {
        return get("models/item/mycelium.json");
    }

    @Override
    public @Nullable ModelResource itemNameTag() {
        return get("models/item/name_tag.json");
    }

    @Override
    public @Nullable ModelResource itemNautilusShell() {
        return get("models/item/nautilus_shell.json");
    }

    @Override
    public @Nullable ModelResource itemNetherBrick() {
        return get("models/item/nether_brick.json");
    }

    @Override
    public @Nullable ModelResource itemNetherBrickFence() {
        return get("models/item/nether_brick_fence.json");
    }

    @Override
    public @Nullable ModelResource itemNetherBrickSlab() {
        return get("models/item/nether_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource itemNetherBrickStairs() {
        return get("models/item/nether_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemNetherBrickWall() {
        return get("models/item/nether_brick_wall.json");
    }

    @Override
    public @Nullable ModelResource itemNetherBricks() {
        return get("models/item/nether_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemNetherGoldOre() {
        return get("models/item/nether_gold_ore.json");
    }

    @Override
    public @Nullable ModelResource itemNetherQuartzOre() {
        return get("models/item/nether_quartz_ore.json");
    }

    @Override
    public @Nullable ModelResource itemNetherSprouts() {
        return get("models/item/nether_sprouts.json");
    }

    @Override
    public @Nullable ModelResource itemNetherStar() {
        return get("models/item/nether_star.json");
    }

    @Override
    public @Nullable ModelResource itemNetherWart() {
        return get("models/item/nether_wart.json");
    }

    @Override
    public @Nullable ModelResource itemNetherWartBlock() {
        return get("models/item/nether_wart_block.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteAxe() {
        return get("models/item/netherite_axe.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteBlock() {
        return get("models/item/netherite_block.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteBoots() {
        return get("models/item/netherite_boots.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteBootsAmethystTrim() {
        return get("models/item/netherite_boots_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteBootsCopperTrim() {
        return get("models/item/netherite_boots_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteBootsDiamondTrim() {
        return get("models/item/netherite_boots_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteBootsEmeraldTrim() {
        return get("models/item/netherite_boots_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteBootsGoldTrim() {
        return get("models/item/netherite_boots_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteBootsIronTrim() {
        return get("models/item/netherite_boots_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteBootsLapisTrim() {
        return get("models/item/netherite_boots_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteBootsNetheriteDarkerTrim() {
        return get("models/item/netherite_boots_netherite_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteBootsQuartzTrim() {
        return get("models/item/netherite_boots_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteBootsRedstoneTrim() {
        return get("models/item/netherite_boots_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteChestplate() {
        return get("models/item/netherite_chestplate.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteChestplateAmethystTrim() {
        return get("models/item/netherite_chestplate_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteChestplateCopperTrim() {
        return get("models/item/netherite_chestplate_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteChestplateDiamondTrim() {
        return get("models/item/netherite_chestplate_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteChestplateEmeraldTrim() {
        return get("models/item/netherite_chestplate_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteChestplateGoldTrim() {
        return get("models/item/netherite_chestplate_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteChestplateIronTrim() {
        return get("models/item/netherite_chestplate_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteChestplateLapisTrim() {
        return get("models/item/netherite_chestplate_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteChestplateNetheriteDarkerTrim() {
        return get("models/item/netherite_chestplate_netherite_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteChestplateQuartzTrim() {
        return get("models/item/netherite_chestplate_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteChestplateRedstoneTrim() {
        return get("models/item/netherite_chestplate_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteHelmet() {
        return get("models/item/netherite_helmet.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteHelmetAmethystTrim() {
        return get("models/item/netherite_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteHelmetCopperTrim() {
        return get("models/item/netherite_helmet_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteHelmetDiamondTrim() {
        return get("models/item/netherite_helmet_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteHelmetEmeraldTrim() {
        return get("models/item/netherite_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteHelmetGoldTrim() {
        return get("models/item/netherite_helmet_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteHelmetIronTrim() {
        return get("models/item/netherite_helmet_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteHelmetLapisTrim() {
        return get("models/item/netherite_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteHelmetNetheriteDarkerTrim() {
        return get("models/item/netherite_helmet_netherite_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteHelmetQuartzTrim() {
        return get("models/item/netherite_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteHelmetRedstoneTrim() {
        return get("models/item/netherite_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteHoe() {
        return get("models/item/netherite_hoe.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteIngot() {
        return get("models/item/netherite_ingot.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteLeggings() {
        return get("models/item/netherite_leggings.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteLeggingsAmethystTrim() {
        return get("models/item/netherite_leggings_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteLeggingsCopperTrim() {
        return get("models/item/netherite_leggings_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteLeggingsDiamondTrim() {
        return get("models/item/netherite_leggings_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteLeggingsEmeraldTrim() {
        return get("models/item/netherite_leggings_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteLeggingsGoldTrim() {
        return get("models/item/netherite_leggings_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteLeggingsIronTrim() {
        return get("models/item/netherite_leggings_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteLeggingsLapisTrim() {
        return get("models/item/netherite_leggings_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteLeggingsNetheriteDarkerTrim() {
        return get("models/item/netherite_leggings_netherite_darker_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteLeggingsQuartzTrim() {
        return get("models/item/netherite_leggings_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteLeggingsRedstoneTrim() {
        return get("models/item/netherite_leggings_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemNetheritePickaxe() {
        return get("models/item/netherite_pickaxe.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteScrap() {
        return get("models/item/netherite_scrap.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteShovel() {
        return get("models/item/netherite_shovel.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteSword() {
        return get("models/item/netherite_sword.json");
    }

    @Override
    public @Nullable ModelResource itemNetheriteUpgradeSmithingTemplate() {
        return get("models/item/netherite_upgrade_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemNetherrack() {
        return get("models/item/netherrack.json");
    }

    @Override
    public @Nullable ModelResource itemNoteBlock() {
        return get("models/item/note_block.json");
    }

    @Override
    public @Nullable ModelResource itemOakBoat() {
        return get("models/item/oak_boat.json");
    }

    @Override
    public @Nullable ModelResource itemOakButton() {
        return get("models/item/oak_button.json");
    }

    @Override
    public @Nullable ModelResource itemOakChestBoat() {
        return get("models/item/oak_chest_boat.json");
    }

    @Override
    public @Nullable ModelResource itemOakDoor() {
        return get("models/item/oak_door.json");
    }

    @Override
    public @Nullable ModelResource itemOakFence() {
        return get("models/item/oak_fence.json");
    }

    @Override
    public @Nullable ModelResource itemOakFenceGate() {
        return get("models/item/oak_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource itemOakHangingSign() {
        return get("models/item/oak_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource itemOakLeaves() {
        return get("models/item/oak_leaves.json");
    }

    @Override
    public @Nullable ModelResource itemOakLog() {
        return get("models/item/oak_log.json");
    }

    @Override
    public @Nullable ModelResource itemOakPlanks() {
        return get("models/item/oak_planks.json");
    }

    @Override
    public @Nullable ModelResource itemOakPressurePlate() {
        return get("models/item/oak_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemOakSapling() {
        return get("models/item/oak_sapling.json");
    }

    @Override
    public @Nullable ModelResource itemOakSign() {
        return get("models/item/oak_sign.json");
    }

    @Override
    public @Nullable ModelResource itemOakSlab() {
        return get("models/item/oak_slab.json");
    }

    @Override
    public @Nullable ModelResource itemOakStairs() {
        return get("models/item/oak_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemOakTrapdoor() {
        return get("models/item/oak_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemOakWood() {
        return get("models/item/oak_wood.json");
    }

    @Override
    public @Nullable ModelResource itemObserver() {
        return get("models/item/observer.json");
    }

    @Override
    public @Nullable ModelResource itemObsidian() {
        return get("models/item/obsidian.json");
    }

    @Override
    public @Nullable ModelResource itemOcelotSpawnEgg() {
        return get("models/item/ocelot_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemOchreFroglight() {
        return get("models/item/ochre_froglight.json");
    }

    @Override
    public @Nullable ModelResource itemOminousBottle() {
        return get("models/item/ominous_bottle.json");
    }

    @Override
    public @Nullable ModelResource itemOminousTrialKey() {
        return get("models/item/ominous_trial_key.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeBanner() {
        return get("models/item/orange_banner.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeBed() {
        return get("models/item/orange_bed.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeCandle() {
        return get("models/item/orange_candle.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeCarpet() {
        return get("models/item/orange_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeConcrete() {
        return get("models/item/orange_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeConcretePowder() {
        return get("models/item/orange_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeDye() {
        return get("models/item/orange_dye.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeGlazedTerracotta() {
        return get("models/item/orange_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeShulkerBox() {
        return get("models/item/orange_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeStainedGlass() {
        return get("models/item/orange_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeStainedGlassPane() {
        return get("models/item/orange_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeTerracotta() {
        return get("models/item/orange_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeTulip() {
        return get("models/item/orange_tulip.json");
    }

    @Override
    public @Nullable ModelResource itemOrangeWool() {
        return get("models/item/orange_wool.json");
    }

    @Override
    public @Nullable ModelResource itemOxeyeDaisy() {
        return get("models/item/oxeye_daisy.json");
    }

    @Override
    public @Nullable ModelResource itemOxidizedChiseledCopper() {
        return get("models/item/oxidized_chiseled_copper.json");
    }

    @Override
    public @Nullable ModelResource itemOxidizedCopper() {
        return get("models/item/oxidized_copper.json");
    }

    @Override
    public @Nullable ModelResource itemOxidizedCopperBulb() {
        return get("models/item/oxidized_copper_bulb.json");
    }

    @Override
    public @Nullable ModelResource itemOxidizedCopperDoor() {
        return get("models/item/oxidized_copper_door.json");
    }

    @Override
    public @Nullable ModelResource itemOxidizedCopperGrate() {
        return get("models/item/oxidized_copper_grate.json");
    }

    @Override
    public @Nullable ModelResource itemOxidizedCopperTrapdoor() {
        return get("models/item/oxidized_copper_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemOxidizedCutCopper() {
        return get("models/item/oxidized_cut_copper.json");
    }

    @Override
    public @Nullable ModelResource itemOxidizedCutCopperSlab() {
        return get("models/item/oxidized_cut_copper_slab.json");
    }

    @Override
    public @Nullable ModelResource itemOxidizedCutCopperStairs() {
        return get("models/item/oxidized_cut_copper_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemPackedIce() {
        return get("models/item/packed_ice.json");
    }

    @Override
    public @Nullable ModelResource itemPackedMud() {
        return get("models/item/packed_mud.json");
    }

    @Override
    public @Nullable ModelResource itemPainting() {
        return get("models/item/painting.json");
    }

    @Override
    public @Nullable ModelResource itemPandaSpawnEgg() {
        return get("models/item/panda_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemPaper() {
        return get("models/item/paper.json");
    }

    @Override
    public @Nullable ModelResource itemParrotSpawnEgg() {
        return get("models/item/parrot_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemPearlescentFroglight() {
        return get("models/item/pearlescent_froglight.json");
    }

    @Override
    public @Nullable ModelResource itemPeony() {
        return get("models/item/peony.json");
    }

    @Override
    public @Nullable ModelResource itemPetrifiedOakSlab() {
        return get("models/item/petrified_oak_slab.json");
    }

    @Override
    public @Nullable ModelResource itemPhantomMembrane() {
        return get("models/item/phantom_membrane.json");
    }

    @Override
    public @Nullable ModelResource itemPhantomSpawnEgg() {
        return get("models/item/phantom_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemPigSpawnEgg() {
        return get("models/item/pig_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemPiglinBannerPattern() {
        return get("models/item/piglin_banner_pattern.json");
    }

    @Override
    public @Nullable ModelResource itemPiglinBruteSpawnEgg() {
        return get("models/item/piglin_brute_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemPiglinHead() {
        return get("models/item/piglin_head.json");
    }

    @Override
    public @Nullable ModelResource itemPiglinSpawnEgg() {
        return get("models/item/piglin_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemPillagerSpawnEgg() {
        return get("models/item/pillager_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemPinkBanner() {
        return get("models/item/pink_banner.json");
    }

    @Override
    public @Nullable ModelResource itemPinkBed() {
        return get("models/item/pink_bed.json");
    }

    @Override
    public @Nullable ModelResource itemPinkCandle() {
        return get("models/item/pink_candle.json");
    }

    @Override
    public @Nullable ModelResource itemPinkCarpet() {
        return get("models/item/pink_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemPinkConcrete() {
        return get("models/item/pink_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemPinkConcretePowder() {
        return get("models/item/pink_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemPinkDye() {
        return get("models/item/pink_dye.json");
    }

    @Override
    public @Nullable ModelResource itemPinkGlazedTerracotta() {
        return get("models/item/pink_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemPinkPetals() {
        return get("models/item/pink_petals.json");
    }

    @Override
    public @Nullable ModelResource itemPinkShulkerBox() {
        return get("models/item/pink_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemPinkStainedGlass() {
        return get("models/item/pink_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemPinkStainedGlassPane() {
        return get("models/item/pink_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemPinkTerracotta() {
        return get("models/item/pink_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemPinkTulip() {
        return get("models/item/pink_tulip.json");
    }

    @Override
    public @Nullable ModelResource itemPinkWool() {
        return get("models/item/pink_wool.json");
    }

    @Override
    public @Nullable ModelResource itemPiston() {
        return get("models/item/piston.json");
    }

    @Override
    public @Nullable ModelResource itemPitcherPlant() {
        return get("models/item/pitcher_plant.json");
    }

    @Override
    public @Nullable ModelResource itemPitcherPod() {
        return get("models/item/pitcher_pod.json");
    }

    @Override
    public @Nullable ModelResource itemPlayerHead() {
        return get("models/item/player_head.json");
    }

    @Override
    public @Nullable ModelResource itemPlentyPotterySherd() {
        return get("models/item/plenty_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemPodzol() {
        return get("models/item/podzol.json");
    }

    @Override
    public @Nullable ModelResource itemPointedDripstone() {
        return get("models/item/pointed_dripstone.json");
    }

    @Override
    public @Nullable ModelResource itemPoisonousPotato() {
        return get("models/item/poisonous_potato.json");
    }

    @Override
    public @Nullable ModelResource itemPolarBearSpawnEgg() {
        return get("models/item/polar_bear_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedAndesite() {
        return get("models/item/polished_andesite.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedAndesiteSlab() {
        return get("models/item/polished_andesite_slab.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedAndesiteStairs() {
        return get("models/item/polished_andesite_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedBasalt() {
        return get("models/item/polished_basalt.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedBlackstone() {
        return get("models/item/polished_blackstone.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedBlackstoneBrickSlab() {
        return get("models/item/polished_blackstone_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedBlackstoneBrickStairs() {
        return get("models/item/polished_blackstone_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedBlackstoneBrickWall() {
        return get("models/item/polished_blackstone_brick_wall.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedBlackstoneBricks() {
        return get("models/item/polished_blackstone_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedBlackstoneButton() {
        return get("models/item/polished_blackstone_button.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedBlackstonePressurePlate() {
        return get("models/item/polished_blackstone_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedBlackstoneSlab() {
        return get("models/item/polished_blackstone_slab.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedBlackstoneStairs() {
        return get("models/item/polished_blackstone_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedBlackstoneWall() {
        return get("models/item/polished_blackstone_wall.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedDeepslate() {
        return get("models/item/polished_deepslate.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedDeepslateSlab() {
        return get("models/item/polished_deepslate_slab.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedDeepslateStairs() {
        return get("models/item/polished_deepslate_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedDeepslateWall() {
        return get("models/item/polished_deepslate_wall.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedDiorite() {
        return get("models/item/polished_diorite.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedDioriteSlab() {
        return get("models/item/polished_diorite_slab.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedDioriteStairs() {
        return get("models/item/polished_diorite_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedGranite() {
        return get("models/item/polished_granite.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedGraniteSlab() {
        return get("models/item/polished_granite_slab.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedGraniteStairs() {
        return get("models/item/polished_granite_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedTuff() {
        return get("models/item/polished_tuff.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedTuffSlab() {
        return get("models/item/polished_tuff_slab.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedTuffStairs() {
        return get("models/item/polished_tuff_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemPolishedTuffWall() {
        return get("models/item/polished_tuff_wall.json");
    }

    @Override
    public @Nullable ModelResource itemPoppedChorusFruit() {
        return get("models/item/popped_chorus_fruit.json");
    }

    @Override
    public @Nullable ModelResource itemPoppy() {
        return get("models/item/poppy.json");
    }

    @Override
    public @Nullable ModelResource itemPorkchop() {
        return get("models/item/porkchop.json");
    }

    @Override
    public @Nullable ModelResource itemPotato() {
        return get("models/item/potato.json");
    }

    @Override
    public @Nullable ModelResource itemPotion() {
        return get("models/item/potion.json");
    }

    @Override
    public @Nullable ModelResource itemPowderSnowBucket() {
        return get("models/item/powder_snow_bucket.json");
    }

    @Override
    public @Nullable ModelResource itemPoweredRail() {
        return get("models/item/powered_rail.json");
    }

    @Override
    public @Nullable ModelResource itemPrismarine() {
        return get("models/item/prismarine.json");
    }

    @Override
    public @Nullable ModelResource itemPrismarineBrickSlab() {
        return get("models/item/prismarine_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource itemPrismarineBrickStairs() {
        return get("models/item/prismarine_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemPrismarineBricks() {
        return get("models/item/prismarine_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemPrismarineCrystals() {
        return get("models/item/prismarine_crystals.json");
    }

    @Override
    public @Nullable ModelResource itemPrismarineShard() {
        return get("models/item/prismarine_shard.json");
    }

    @Override
    public @Nullable ModelResource itemPrismarineSlab() {
        return get("models/item/prismarine_slab.json");
    }

    @Override
    public @Nullable ModelResource itemPrismarineStairs() {
        return get("models/item/prismarine_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemPrismarineWall() {
        return get("models/item/prismarine_wall.json");
    }

    @Override
    public @Nullable ModelResource itemPrizePotterySherd() {
        return get("models/item/prize_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemPufferfish() {
        return get("models/item/pufferfish.json");
    }

    @Override
    public @Nullable ModelResource itemPufferfishBucket() {
        return get("models/item/pufferfish_bucket.json");
    }

    @Override
    public @Nullable ModelResource itemPufferfishSpawnEgg() {
        return get("models/item/pufferfish_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemPumpkin() {
        return get("models/item/pumpkin.json");
    }

    @Override
    public @Nullable ModelResource itemPumpkinPie() {
        return get("models/item/pumpkin_pie.json");
    }

    @Override
    public @Nullable ModelResource itemPumpkinSeeds() {
        return get("models/item/pumpkin_seeds.json");
    }

    @Override
    public @Nullable ModelResource itemPurpleBanner() {
        return get("models/item/purple_banner.json");
    }

    @Override
    public @Nullable ModelResource itemPurpleBed() {
        return get("models/item/purple_bed.json");
    }

    @Override
    public @Nullable ModelResource itemPurpleCandle() {
        return get("models/item/purple_candle.json");
    }

    @Override
    public @Nullable ModelResource itemPurpleCarpet() {
        return get("models/item/purple_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemPurpleConcrete() {
        return get("models/item/purple_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemPurpleConcretePowder() {
        return get("models/item/purple_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemPurpleDye() {
        return get("models/item/purple_dye.json");
    }

    @Override
    public @Nullable ModelResource itemPurpleGlazedTerracotta() {
        return get("models/item/purple_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemPurpleShulkerBox() {
        return get("models/item/purple_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemPurpleStainedGlass() {
        return get("models/item/purple_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemPurpleStainedGlassPane() {
        return get("models/item/purple_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemPurpleTerracotta() {
        return get("models/item/purple_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemPurpleWool() {
        return get("models/item/purple_wool.json");
    }

    @Override
    public @Nullable ModelResource itemPurpurBlock() {
        return get("models/item/purpur_block.json");
    }

    @Override
    public @Nullable ModelResource itemPurpurPillar() {
        return get("models/item/purpur_pillar.json");
    }

    @Override
    public @Nullable ModelResource itemPurpurSlab() {
        return get("models/item/purpur_slab.json");
    }

    @Override
    public @Nullable ModelResource itemPurpurStairs() {
        return get("models/item/purpur_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemQuartz() {
        return get("models/item/quartz.json");
    }

    @Override
    public @Nullable ModelResource itemQuartzBlock() {
        return get("models/item/quartz_block.json");
    }

    @Override
    public @Nullable ModelResource itemQuartzBricks() {
        return get("models/item/quartz_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemQuartzPillar() {
        return get("models/item/quartz_pillar.json");
    }

    @Override
    public @Nullable ModelResource itemQuartzSlab() {
        return get("models/item/quartz_slab.json");
    }

    @Override
    public @Nullable ModelResource itemQuartzStairs() {
        return get("models/item/quartz_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemRabbit() {
        return get("models/item/rabbit.json");
    }

    @Override
    public @Nullable ModelResource itemRabbitFoot() {
        return get("models/item/rabbit_foot.json");
    }

    @Override
    public @Nullable ModelResource itemRabbitHide() {
        return get("models/item/rabbit_hide.json");
    }

    @Override
    public @Nullable ModelResource itemRabbitSpawnEgg() {
        return get("models/item/rabbit_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemRabbitStew() {
        return get("models/item/rabbit_stew.json");
    }

    @Override
    public @Nullable ModelResource itemRail() {
        return get("models/item/rail.json");
    }

    @Override
    public @Nullable ModelResource itemRaiserArmorTrimSmithingTemplate() {
        return get("models/item/raiser_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemRavagerSpawnEgg() {
        return get("models/item/ravager_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemRawCopper() {
        return get("models/item/raw_copper.json");
    }

    @Override
    public @Nullable ModelResource itemRawCopperBlock() {
        return get("models/item/raw_copper_block.json");
    }

    @Override
    public @Nullable ModelResource itemRawGold() {
        return get("models/item/raw_gold.json");
    }

    @Override
    public @Nullable ModelResource itemRawGoldBlock() {
        return get("models/item/raw_gold_block.json");
    }

    @Override
    public @Nullable ModelResource itemRawIron() {
        return get("models/item/raw_iron.json");
    }

    @Override
    public @Nullable ModelResource itemRawIronBlock() {
        return get("models/item/raw_iron_block.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass() {
        return get("models/item/recovery_compass.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass00() {
        return get("models/item/recovery_compass_00.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass01() {
        return get("models/item/recovery_compass_01.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass02() {
        return get("models/item/recovery_compass_02.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass03() {
        return get("models/item/recovery_compass_03.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass04() {
        return get("models/item/recovery_compass_04.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass05() {
        return get("models/item/recovery_compass_05.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass06() {
        return get("models/item/recovery_compass_06.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass07() {
        return get("models/item/recovery_compass_07.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass08() {
        return get("models/item/recovery_compass_08.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass09() {
        return get("models/item/recovery_compass_09.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass10() {
        return get("models/item/recovery_compass_10.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass11() {
        return get("models/item/recovery_compass_11.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass12() {
        return get("models/item/recovery_compass_12.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass13() {
        return get("models/item/recovery_compass_13.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass14() {
        return get("models/item/recovery_compass_14.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass15() {
        return get("models/item/recovery_compass_15.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass17() {
        return get("models/item/recovery_compass_17.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass18() {
        return get("models/item/recovery_compass_18.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass19() {
        return get("models/item/recovery_compass_19.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass20() {
        return get("models/item/recovery_compass_20.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass21() {
        return get("models/item/recovery_compass_21.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass22() {
        return get("models/item/recovery_compass_22.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass23() {
        return get("models/item/recovery_compass_23.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass24() {
        return get("models/item/recovery_compass_24.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass25() {
        return get("models/item/recovery_compass_25.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass26() {
        return get("models/item/recovery_compass_26.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass27() {
        return get("models/item/recovery_compass_27.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass28() {
        return get("models/item/recovery_compass_28.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass29() {
        return get("models/item/recovery_compass_29.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass30() {
        return get("models/item/recovery_compass_30.json");
    }

    @Override
    public @Nullable ModelResource itemRecoveryCompass31() {
        return get("models/item/recovery_compass_31.json");
    }

    @Override
    public @Nullable ModelResource itemRedBanner() {
        return get("models/item/red_banner.json");
    }

    @Override
    public @Nullable ModelResource itemRedBed() {
        return get("models/item/red_bed.json");
    }

    @Override
    public @Nullable ModelResource itemRedCandle() {
        return get("models/item/red_candle.json");
    }

    @Override
    public @Nullable ModelResource itemRedCarpet() {
        return get("models/item/red_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemRedConcrete() {
        return get("models/item/red_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemRedConcretePowder() {
        return get("models/item/red_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemRedDye() {
        return get("models/item/red_dye.json");
    }

    @Override
    public @Nullable ModelResource itemRedGlazedTerracotta() {
        return get("models/item/red_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemRedMushroom() {
        return get("models/item/red_mushroom.json");
    }

    @Override
    public @Nullable ModelResource itemRedMushroomBlock() {
        return get("models/item/red_mushroom_block.json");
    }

    @Override
    public @Nullable ModelResource itemRedNetherBrickSlab() {
        return get("models/item/red_nether_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource itemRedNetherBrickStairs() {
        return get("models/item/red_nether_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemRedNetherBrickWall() {
        return get("models/item/red_nether_brick_wall.json");
    }

    @Override
    public @Nullable ModelResource itemRedNetherBricks() {
        return get("models/item/red_nether_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemRedSand() {
        return get("models/item/red_sand.json");
    }

    @Override
    public @Nullable ModelResource itemRedSandstone() {
        return get("models/item/red_sandstone.json");
    }

    @Override
    public @Nullable ModelResource itemRedSandstoneSlab() {
        return get("models/item/red_sandstone_slab.json");
    }

    @Override
    public @Nullable ModelResource itemRedSandstoneStairs() {
        return get("models/item/red_sandstone_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemRedSandstoneWall() {
        return get("models/item/red_sandstone_wall.json");
    }

    @Override
    public @Nullable ModelResource itemRedShulkerBox() {
        return get("models/item/red_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemRedStainedGlass() {
        return get("models/item/red_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemRedStainedGlassPane() {
        return get("models/item/red_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemRedTerracotta() {
        return get("models/item/red_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemRedTulip() {
        return get("models/item/red_tulip.json");
    }

    @Override
    public @Nullable ModelResource itemRedWool() {
        return get("models/item/red_wool.json");
    }

    @Override
    public @Nullable ModelResource itemRedstone() {
        return get("models/item/redstone.json");
    }

    @Override
    public @Nullable ModelResource itemRedstoneBlock() {
        return get("models/item/redstone_block.json");
    }

    @Override
    public @Nullable ModelResource itemRedstoneLamp() {
        return get("models/item/redstone_lamp.json");
    }

    @Override
    public @Nullable ModelResource itemRedstoneOre() {
        return get("models/item/redstone_ore.json");
    }

    @Override
    public @Nullable ModelResource itemRedstoneTorch() {
        return get("models/item/redstone_torch.json");
    }

    @Override
    public @Nullable ModelResource itemReinforcedDeepslate() {
        return get("models/item/reinforced_deepslate.json");
    }

    @Override
    public @Nullable ModelResource itemRepeater() {
        return get("models/item/repeater.json");
    }

    @Override
    public @Nullable ModelResource itemRepeatingCommandBlock() {
        return get("models/item/repeating_command_block.json");
    }

    @Override
    public @Nullable ModelResource itemRespawnAnchor() {
        return get("models/item/respawn_anchor.json");
    }

    @Override
    public @Nullable ModelResource itemRibArmorTrimSmithingTemplate() {
        return get("models/item/rib_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemRootedDirt() {
        return get("models/item/rooted_dirt.json");
    }

    @Override
    public @Nullable ModelResource itemRoseBush() {
        return get("models/item/rose_bush.json");
    }

    @Override
    public @Nullable ModelResource itemRottenFlesh() {
        return get("models/item/rotten_flesh.json");
    }

    @Override
    public @Nullable ModelResource itemSaddle() {
        return get("models/item/saddle.json");
    }

    @Override
    public @Nullable ModelResource itemSalmon() {
        return get("models/item/salmon.json");
    }

    @Override
    public @Nullable ModelResource itemSalmonBucket() {
        return get("models/item/salmon_bucket.json");
    }

    @Override
    public @Nullable ModelResource itemSalmonSpawnEgg() {
        return get("models/item/salmon_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemSand() {
        return get("models/item/sand.json");
    }

    @Override
    public @Nullable ModelResource itemSandstone() {
        return get("models/item/sandstone.json");
    }

    @Override
    public @Nullable ModelResource itemSandstoneSlab() {
        return get("models/item/sandstone_slab.json");
    }

    @Override
    public @Nullable ModelResource itemSandstoneStairs() {
        return get("models/item/sandstone_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemSandstoneWall() {
        return get("models/item/sandstone_wall.json");
    }

    @Override
    public @Nullable ModelResource itemScaffolding() {
        return get("models/item/scaffolding.json");
    }

    @Override
    public @Nullable ModelResource itemScrapePotterySherd() {
        return get("models/item/scrape_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemSculk() {
        return get("models/item/sculk.json");
    }

    @Override
    public @Nullable ModelResource itemSculkCatalyst() {
        return get("models/item/sculk_catalyst.json");
    }

    @Override
    public @Nullable ModelResource itemSculkSensor() {
        return get("models/item/sculk_sensor.json");
    }

    @Override
    public @Nullable ModelResource itemSculkShrieker() {
        return get("models/item/sculk_shrieker.json");
    }

    @Override
    public @Nullable ModelResource itemSculkVein() {
        return get("models/item/sculk_vein.json");
    }

    @Override
    public @Nullable ModelResource itemSeaLantern() {
        return get("models/item/sea_lantern.json");
    }

    @Override
    public @Nullable ModelResource itemSeaPickle() {
        return get("models/item/sea_pickle.json");
    }

    @Override
    public @Nullable ModelResource itemSeagrass() {
        return get("models/item/seagrass.json");
    }

    @Override
    public @Nullable ModelResource itemSentryArmorTrimSmithingTemplate() {
        return get("models/item/sentry_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemShaperArmorTrimSmithingTemplate() {
        return get("models/item/shaper_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemSheafPotterySherd() {
        return get("models/item/sheaf_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemShears() {
        return get("models/item/shears.json");
    }

    @Override
    public @Nullable ModelResource itemSheepSpawnEgg() {
        return get("models/item/sheep_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemShelterPotterySherd() {
        return get("models/item/shelter_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemShield() {
        return get("models/item/shield.json");
    }

    @Override
    public @Nullable ModelResource itemShieldBlocking() {
        return get("models/item/shield_blocking.json");
    }

    @Override
    public @Nullable ModelResource itemShortGrass() {
        return get("models/item/short_grass.json");
    }

    @Override
    public @Nullable ModelResource itemShroomlight() {
        return get("models/item/shroomlight.json");
    }

    @Override
    public @Nullable ModelResource itemShulkerBox() {
        return get("models/item/shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemShulkerShell() {
        return get("models/item/shulker_shell.json");
    }

    @Override
    public @Nullable ModelResource itemShulkerSpawnEgg() {
        return get("models/item/shulker_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemSilenceArmorTrimSmithingTemplate() {
        return get("models/item/silence_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemSilverfishSpawnEgg() {
        return get("models/item/silverfish_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemSkeletonHorseSpawnEgg() {
        return get("models/item/skeleton_horse_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemSkeletonSkull() {
        return get("models/item/skeleton_skull.json");
    }

    @Override
    public @Nullable ModelResource itemSkeletonSpawnEgg() {
        return get("models/item/skeleton_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemSkullBannerPattern() {
        return get("models/item/skull_banner_pattern.json");
    }

    @Override
    public @Nullable ModelResource itemSkullPotterySherd() {
        return get("models/item/skull_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemSlimeBall() {
        return get("models/item/slime_ball.json");
    }

    @Override
    public @Nullable ModelResource itemSlimeBlock() {
        return get("models/item/slime_block.json");
    }

    @Override
    public @Nullable ModelResource itemSlimeSpawnEgg() {
        return get("models/item/slime_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemSmallAmethystBud() {
        return get("models/item/small_amethyst_bud.json");
    }

    @Override
    public @Nullable ModelResource itemSmallDripleaf() {
        return get("models/item/small_dripleaf.json");
    }

    @Override
    public @Nullable ModelResource itemSmithingTable() {
        return get("models/item/smithing_table.json");
    }

    @Override
    public @Nullable ModelResource itemSmoker() {
        return get("models/item/smoker.json");
    }

    @Override
    public @Nullable ModelResource itemSmoothBasalt() {
        return get("models/item/smooth_basalt.json");
    }

    @Override
    public @Nullable ModelResource itemSmoothQuartz() {
        return get("models/item/smooth_quartz.json");
    }

    @Override
    public @Nullable ModelResource itemSmoothQuartzSlab() {
        return get("models/item/smooth_quartz_slab.json");
    }

    @Override
    public @Nullable ModelResource itemSmoothQuartzStairs() {
        return get("models/item/smooth_quartz_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemSmoothRedSandstone() {
        return get("models/item/smooth_red_sandstone.json");
    }

    @Override
    public @Nullable ModelResource itemSmoothRedSandstoneSlab() {
        return get("models/item/smooth_red_sandstone_slab.json");
    }

    @Override
    public @Nullable ModelResource itemSmoothRedSandstoneStairs() {
        return get("models/item/smooth_red_sandstone_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemSmoothSandstone() {
        return get("models/item/smooth_sandstone.json");
    }

    @Override
    public @Nullable ModelResource itemSmoothSandstoneSlab() {
        return get("models/item/smooth_sandstone_slab.json");
    }

    @Override
    public @Nullable ModelResource itemSmoothSandstoneStairs() {
        return get("models/item/smooth_sandstone_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemSmoothStone() {
        return get("models/item/smooth_stone.json");
    }

    @Override
    public @Nullable ModelResource itemSmoothStoneSlab() {
        return get("models/item/smooth_stone_slab.json");
    }

    @Override
    public @Nullable ModelResource itemSnifferEgg() {
        return get("models/item/sniffer_egg.json");
    }

    @Override
    public @Nullable ModelResource itemSnifferSpawnEgg() {
        return get("models/item/sniffer_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemSnortPotterySherd() {
        return get("models/item/snort_pottery_sherd.json");
    }

    @Override
    public @Nullable ModelResource itemSnoutArmorTrimSmithingTemplate() {
        return get("models/item/snout_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemSnow() {
        return get("models/item/snow.json");
    }

    @Override
    public @Nullable ModelResource itemSnowBlock() {
        return get("models/item/snow_block.json");
    }

    @Override
    public @Nullable ModelResource itemSnowGolemSpawnEgg() {
        return get("models/item/snow_golem_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemSnowball() {
        return get("models/item/snowball.json");
    }

    @Override
    public @Nullable ModelResource itemSoulCampfire() {
        return get("models/item/soul_campfire.json");
    }

    @Override
    public @Nullable ModelResource itemSoulLantern() {
        return get("models/item/soul_lantern.json");
    }

    @Override
    public @Nullable ModelResource itemSoulSand() {
        return get("models/item/soul_sand.json");
    }

    @Override
    public @Nullable ModelResource itemSoulSoil() {
        return get("models/item/soul_soil.json");
    }

    @Override
    public @Nullable ModelResource itemSoulTorch() {
        return get("models/item/soul_torch.json");
    }

    @Override
    public @Nullable ModelResource itemSpawner() {
        return get("models/item/spawner.json");
    }

    @Override
    public @Nullable ModelResource itemSpectralArrow() {
        return get("models/item/spectral_arrow.json");
    }

    @Override
    public @Nullable ModelResource itemSpiderEye() {
        return get("models/item/spider_eye.json");
    }

    @Override
    public @Nullable ModelResource itemSpiderSpawnEgg() {
        return get("models/item/spider_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemSpireArmorTrimSmithingTemplate() {
        return get("models/item/spire_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemSplashPotion() {
        return get("models/item/splash_potion.json");
    }

    @Override
    public @Nullable ModelResource itemSponge() {
        return get("models/item/sponge.json");
    }

    @Override
    public @Nullable ModelResource itemSporeBlossom() {
        return get("models/item/spore_blossom.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceBoat() {
        return get("models/item/spruce_boat.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceButton() {
        return get("models/item/spruce_button.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceChestBoat() {
        return get("models/item/spruce_chest_boat.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceDoor() {
        return get("models/item/spruce_door.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceFence() {
        return get("models/item/spruce_fence.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceFenceGate() {
        return get("models/item/spruce_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceHangingSign() {
        return get("models/item/spruce_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceLeaves() {
        return get("models/item/spruce_leaves.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceLog() {
        return get("models/item/spruce_log.json");
    }

    @Override
    public @Nullable ModelResource itemSprucePlanks() {
        return get("models/item/spruce_planks.json");
    }

    @Override
    public @Nullable ModelResource itemSprucePressurePlate() {
        return get("models/item/spruce_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceSapling() {
        return get("models/item/spruce_sapling.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceSign() {
        return get("models/item/spruce_sign.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceSlab() {
        return get("models/item/spruce_slab.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceStairs() {
        return get("models/item/spruce_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceTrapdoor() {
        return get("models/item/spruce_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemSpruceWood() {
        return get("models/item/spruce_wood.json");
    }

    @Override
    public @Nullable ModelResource itemSpyglass() {
        return get("models/item/spyglass.json");
    }

    @Override
    public @Nullable ModelResource itemSpyglassInHand() {
        return get("models/item/spyglass_in_hand.json");
    }

    @Override
    public @Nullable ModelResource itemSquidSpawnEgg() {
        return get("models/item/squid_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemStick() {
        return get("models/item/stick.json");
    }

    @Override
    public @Nullable ModelResource itemStickyPiston() {
        return get("models/item/sticky_piston.json");
    }

    @Override
    public @Nullable ModelResource itemStone() {
        return get("models/item/stone.json");
    }

    @Override
    public @Nullable ModelResource itemStoneAxe() {
        return get("models/item/stone_axe.json");
    }

    @Override
    public @Nullable ModelResource itemStoneBrickSlab() {
        return get("models/item/stone_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource itemStoneBrickStairs() {
        return get("models/item/stone_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemStoneBrickWall() {
        return get("models/item/stone_brick_wall.json");
    }

    @Override
    public @Nullable ModelResource itemStoneBricks() {
        return get("models/item/stone_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemStoneButton() {
        return get("models/item/stone_button.json");
    }

    @Override
    public @Nullable ModelResource itemStoneHoe() {
        return get("models/item/stone_hoe.json");
    }

    @Override
    public @Nullable ModelResource itemStonePickaxe() {
        return get("models/item/stone_pickaxe.json");
    }

    @Override
    public @Nullable ModelResource itemStonePressurePlate() {
        return get("models/item/stone_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemStoneShovel() {
        return get("models/item/stone_shovel.json");
    }

    @Override
    public @Nullable ModelResource itemStoneSlab() {
        return get("models/item/stone_slab.json");
    }

    @Override
    public @Nullable ModelResource itemStoneStairs() {
        return get("models/item/stone_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemStoneSword() {
        return get("models/item/stone_sword.json");
    }

    @Override
    public @Nullable ModelResource itemStonecutter() {
        return get("models/item/stonecutter.json");
    }

    @Override
    public @Nullable ModelResource itemStraySpawnEgg() {
        return get("models/item/stray_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemStriderSpawnEgg() {
        return get("models/item/strider_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemString() {
        return get("models/item/string.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedAcaciaLog() {
        return get("models/item/stripped_acacia_log.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedAcaciaWood() {
        return get("models/item/stripped_acacia_wood.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedBambooBlock() {
        return get("models/item/stripped_bamboo_block.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedBirchLog() {
        return get("models/item/stripped_birch_log.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedBirchWood() {
        return get("models/item/stripped_birch_wood.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedCherryLog() {
        return get("models/item/stripped_cherry_log.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedCherryWood() {
        return get("models/item/stripped_cherry_wood.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedCrimsonHyphae() {
        return get("models/item/stripped_crimson_hyphae.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedCrimsonStem() {
        return get("models/item/stripped_crimson_stem.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedDarkOakLog() {
        return get("models/item/stripped_dark_oak_log.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedDarkOakWood() {
        return get("models/item/stripped_dark_oak_wood.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedJungleLog() {
        return get("models/item/stripped_jungle_log.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedJungleWood() {
        return get("models/item/stripped_jungle_wood.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedMangroveLog() {
        return get("models/item/stripped_mangrove_log.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedMangroveWood() {
        return get("models/item/stripped_mangrove_wood.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedOakLog() {
        return get("models/item/stripped_oak_log.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedOakWood() {
        return get("models/item/stripped_oak_wood.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedSpruceLog() {
        return get("models/item/stripped_spruce_log.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedSpruceWood() {
        return get("models/item/stripped_spruce_wood.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedWarpedHyphae() {
        return get("models/item/stripped_warped_hyphae.json");
    }

    @Override
    public @Nullable ModelResource itemStrippedWarpedStem() {
        return get("models/item/stripped_warped_stem.json");
    }

    @Override
    public @Nullable ModelResource itemStructureBlock() {
        return get("models/item/structure_block.json");
    }

    @Override
    public @Nullable ModelResource itemStructureVoid() {
        return get("models/item/structure_void.json");
    }

    @Override
    public @Nullable ModelResource itemSugar() {
        return get("models/item/sugar.json");
    }

    @Override
    public @Nullable ModelResource itemSugarCane() {
        return get("models/item/sugar_cane.json");
    }

    @Override
    public @Nullable ModelResource itemSunflower() {
        return get("models/item/sunflower.json");
    }

    @Override
    public @Nullable ModelResource itemSuspiciousGravel() {
        return get("models/item/suspicious_gravel.json");
    }

    @Override
    public @Nullable ModelResource itemSuspiciousSand() {
        return get("models/item/suspicious_sand.json");
    }

    @Override
    public @Nullable ModelResource itemSuspiciousStew() {
        return get("models/item/suspicious_stew.json");
    }

    @Override
    public @Nullable ModelResource itemSweetBerries() {
        return get("models/item/sweet_berries.json");
    }

    @Override
    public @Nullable ModelResource itemTadpoleBucket() {
        return get("models/item/tadpole_bucket.json");
    }

    @Override
    public @Nullable ModelResource itemTadpoleSpawnEgg() {
        return get("models/item/tadpole_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemTallGrass() {
        return get("models/item/tall_grass.json");
    }

    @Override
    public @Nullable ModelResource itemTarget() {
        return get("models/item/target.json");
    }

    @Override
    public @Nullable ModelResource itemTemplateBanner() {
        return get("models/item/template_banner.json");
    }

    @Override
    public @Nullable ModelResource itemTemplateBed() {
        return get("models/item/template_bed.json");
    }

    @Override
    public @Nullable ModelResource itemTemplateMusicDisc() {
        return get("models/item/template_music_disc.json");
    }

    @Override
    public @Nullable ModelResource itemTemplateShulkerBox() {
        return get("models/item/template_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemTemplateSkull() {
        return get("models/item/template_skull.json");
    }

    @Override
    public @Nullable ModelResource itemTemplateSpawnEgg() {
        return get("models/item/template_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemTerracotta() {
        return get("models/item/terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemTideArmorTrimSmithingTemplate() {
        return get("models/item/tide_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemTintedGlass() {
        return get("models/item/tinted_glass.json");
    }

    @Override
    public @Nullable ModelResource itemTippedArrow() {
        return get("models/item/tipped_arrow.json");
    }

    @Override
    public @Nullable ModelResource itemTnt() {
        return get("models/item/tnt.json");
    }

    @Override
    public @Nullable ModelResource itemTntMinecart() {
        return get("models/item/tnt_minecart.json");
    }

    @Override
    public @Nullable ModelResource itemTootingGoatHorn() {
        return get("models/item/tooting_goat_horn.json");
    }

    @Override
    public @Nullable ModelResource itemTorch() {
        return get("models/item/torch.json");
    }

    @Override
    public @Nullable ModelResource itemTorchflower() {
        return get("models/item/torchflower.json");
    }

    @Override
    public @Nullable ModelResource itemTorchflowerSeeds() {
        return get("models/item/torchflower_seeds.json");
    }

    @Override
    public @Nullable ModelResource itemTotemOfUndying() {
        return get("models/item/totem_of_undying.json");
    }

    @Override
    public @Nullable ModelResource itemTraderLlamaSpawnEgg() {
        return get("models/item/trader_llama_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemTrappedChest() {
        return get("models/item/trapped_chest.json");
    }

    @Override
    public @Nullable ModelResource itemTrialKey() {
        return get("models/item/trial_key.json");
    }

    @Override
    public @Nullable ModelResource itemTrialSpawner() {
        return get("models/item/trial_spawner.json");
    }

    @Override
    public @Nullable ModelResource itemTrident() {
        return get("models/item/trident.json");
    }

    @Override
    public @Nullable ModelResource itemTridentInHand() {
        return get("models/item/trident_in_hand.json");
    }

    @Override
    public @Nullable ModelResource itemTridentThrowing() {
        return get("models/item/trident_throwing.json");
    }

    @Override
    public @Nullable ModelResource itemTripwireHook() {
        return get("models/item/tripwire_hook.json");
    }

    @Override
    public @Nullable ModelResource itemTropicalFish() {
        return get("models/item/tropical_fish.json");
    }

    @Override
    public @Nullable ModelResource itemTropicalFishBucket() {
        return get("models/item/tropical_fish_bucket.json");
    }

    @Override
    public @Nullable ModelResource itemTropicalFishSpawnEgg() {
        return get("models/item/tropical_fish_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemTubeCoral() {
        return get("models/item/tube_coral.json");
    }

    @Override
    public @Nullable ModelResource itemTubeCoralBlock() {
        return get("models/item/tube_coral_block.json");
    }

    @Override
    public @Nullable ModelResource itemTubeCoralFan() {
        return get("models/item/tube_coral_fan.json");
    }

    @Override
    public @Nullable ModelResource itemTuff() {
        return get("models/item/tuff.json");
    }

    @Override
    public @Nullable ModelResource itemTuffBrickSlab() {
        return get("models/item/tuff_brick_slab.json");
    }

    @Override
    public @Nullable ModelResource itemTuffBrickStairs() {
        return get("models/item/tuff_brick_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemTuffBrickWall() {
        return get("models/item/tuff_brick_wall.json");
    }

    @Override
    public @Nullable ModelResource itemTuffBricks() {
        return get("models/item/tuff_bricks.json");
    }

    @Override
    public @Nullable ModelResource itemTuffSlab() {
        return get("models/item/tuff_slab.json");
    }

    @Override
    public @Nullable ModelResource itemTuffStairs() {
        return get("models/item/tuff_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemTuffWall() {
        return get("models/item/tuff_wall.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleEgg() {
        return get("models/item/turtle_egg.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleHelmet() {
        return get("models/item/turtle_helmet.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleHelmetAmethystTrim() {
        return get("models/item/turtle_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleHelmetCopperTrim() {
        return get("models/item/turtle_helmet_copper_trim.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleHelmetDiamondTrim() {
        return get("models/item/turtle_helmet_diamond_trim.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleHelmetEmeraldTrim() {
        return get("models/item/turtle_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleHelmetGoldTrim() {
        return get("models/item/turtle_helmet_gold_trim.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleHelmetIronTrim() {
        return get("models/item/turtle_helmet_iron_trim.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleHelmetLapisTrim() {
        return get("models/item/turtle_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleHelmetNetheriteTrim() {
        return get("models/item/turtle_helmet_netherite_trim.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleHelmetQuartzTrim() {
        return get("models/item/turtle_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleHelmetRedstoneTrim() {
        return get("models/item/turtle_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleScute() {
        return get("models/item/turtle_scute.json");
    }

    @Override
    public @Nullable ModelResource itemTurtleSpawnEgg() {
        return get("models/item/turtle_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemTwistingVines() {
        return get("models/item/twisting_vines.json");
    }

    @Override
    public @Nullable ModelResource itemVault() {
        return get("models/item/vault.json");
    }

    @Override
    public @Nullable ModelResource itemVerdantFroglight() {
        return get("models/item/verdant_froglight.json");
    }

    @Override
    public @Nullable ModelResource itemVexArmorTrimSmithingTemplate() {
        return get("models/item/vex_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemVexSpawnEgg() {
        return get("models/item/vex_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemVillagerSpawnEgg() {
        return get("models/item/villager_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemVindicatorSpawnEgg() {
        return get("models/item/vindicator_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemVine() {
        return get("models/item/vine.json");
    }

    @Override
    public @Nullable ModelResource itemWanderingTraderSpawnEgg() {
        return get("models/item/wandering_trader_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemWardArmorTrimSmithingTemplate() {
        return get("models/item/ward_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemWardenSpawnEgg() {
        return get("models/item/warden_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedButton() {
        return get("models/item/warped_button.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedDoor() {
        return get("models/item/warped_door.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedFence() {
        return get("models/item/warped_fence.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedFenceGate() {
        return get("models/item/warped_fence_gate.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedFungus() {
        return get("models/item/warped_fungus.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedFungusOnAStick() {
        return get("models/item/warped_fungus_on_a_stick.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedHangingSign() {
        return get("models/item/warped_hanging_sign.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedHyphae() {
        return get("models/item/warped_hyphae.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedNylium() {
        return get("models/item/warped_nylium.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedPlanks() {
        return get("models/item/warped_planks.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedPressurePlate() {
        return get("models/item/warped_pressure_plate.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedRoots() {
        return get("models/item/warped_roots.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedSign() {
        return get("models/item/warped_sign.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedSlab() {
        return get("models/item/warped_slab.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedStairs() {
        return get("models/item/warped_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedStem() {
        return get("models/item/warped_stem.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedTrapdoor() {
        return get("models/item/warped_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemWarpedWartBlock() {
        return get("models/item/warped_wart_block.json");
    }

    @Override
    public @Nullable ModelResource itemWaterBucket() {
        return get("models/item/water_bucket.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedChiseledCopper() {
        return get("models/item/waxed_chiseled_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedCopperBlock() {
        return get("models/item/waxed_copper_block.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedCopperBulb() {
        return get("models/item/waxed_copper_bulb.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedCopperDoor() {
        return get("models/item/waxed_copper_door.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedCopperGrate() {
        return get("models/item/waxed_copper_grate.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedCopperTrapdoor() {
        return get("models/item/waxed_copper_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedCutCopper() {
        return get("models/item/waxed_cut_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedCutCopperSlab() {
        return get("models/item/waxed_cut_copper_slab.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedCutCopperStairs() {
        return get("models/item/waxed_cut_copper_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedExposedChiseledCopper() {
        return get("models/item/waxed_exposed_chiseled_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedExposedCopper() {
        return get("models/item/waxed_exposed_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedExposedCopperBulb() {
        return get("models/item/waxed_exposed_copper_bulb.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedExposedCopperDoor() {
        return get("models/item/waxed_exposed_copper_door.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedExposedCopperGrate() {
        return get("models/item/waxed_exposed_copper_grate.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedExposedCopperTrapdoor() {
        return get("models/item/waxed_exposed_copper_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedExposedCutCopper() {
        return get("models/item/waxed_exposed_cut_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedExposedCutCopperSlab() {
        return get("models/item/waxed_exposed_cut_copper_slab.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedExposedCutCopperStairs() {
        return get("models/item/waxed_exposed_cut_copper_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedOxidizedChiseledCopper() {
        return get("models/item/waxed_oxidized_chiseled_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedOxidizedCopper() {
        return get("models/item/waxed_oxidized_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedOxidizedCopperBulb() {
        return get("models/item/waxed_oxidized_copper_bulb.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedOxidizedCopperDoor() {
        return get("models/item/waxed_oxidized_copper_door.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedOxidizedCopperGrate() {
        return get("models/item/waxed_oxidized_copper_grate.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedOxidizedCopperTrapdoor() {
        return get("models/item/waxed_oxidized_copper_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedOxidizedCutCopper() {
        return get("models/item/waxed_oxidized_cut_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedOxidizedCutCopperSlab() {
        return get("models/item/waxed_oxidized_cut_copper_slab.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedOxidizedCutCopperStairs() {
        return get("models/item/waxed_oxidized_cut_copper_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedWeatheredChiseledCopper() {
        return get("models/item/waxed_weathered_chiseled_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedWeatheredCopper() {
        return get("models/item/waxed_weathered_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedWeatheredCopperBulb() {
        return get("models/item/waxed_weathered_copper_bulb.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedWeatheredCopperDoor() {
        return get("models/item/waxed_weathered_copper_door.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedWeatheredCopperGrate() {
        return get("models/item/waxed_weathered_copper_grate.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedWeatheredCopperTrapdoor() {
        return get("models/item/waxed_weathered_copper_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedWeatheredCutCopper() {
        return get("models/item/waxed_weathered_cut_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedWeatheredCutCopperSlab() {
        return get("models/item/waxed_weathered_cut_copper_slab.json");
    }

    @Override
    public @Nullable ModelResource itemWaxedWeatheredCutCopperStairs() {
        return get("models/item/waxed_weathered_cut_copper_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemWayfinderArmorTrimSmithingTemplate() {
        return get("models/item/wayfinder_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemWeatheredChiseledCopper() {
        return get("models/item/weathered_chiseled_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWeatheredCopper() {
        return get("models/item/weathered_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWeatheredCopperBulb() {
        return get("models/item/weathered_copper_bulb.json");
    }

    @Override
    public @Nullable ModelResource itemWeatheredCopperDoor() {
        return get("models/item/weathered_copper_door.json");
    }

    @Override
    public @Nullable ModelResource itemWeatheredCopperGrate() {
        return get("models/item/weathered_copper_grate.json");
    }

    @Override
    public @Nullable ModelResource itemWeatheredCopperTrapdoor() {
        return get("models/item/weathered_copper_trapdoor.json");
    }

    @Override
    public @Nullable ModelResource itemWeatheredCutCopper() {
        return get("models/item/weathered_cut_copper.json");
    }

    @Override
    public @Nullable ModelResource itemWeatheredCutCopperSlab() {
        return get("models/item/weathered_cut_copper_slab.json");
    }

    @Override
    public @Nullable ModelResource itemWeatheredCutCopperStairs() {
        return get("models/item/weathered_cut_copper_stairs.json");
    }

    @Override
    public @Nullable ModelResource itemWeepingVines() {
        return get("models/item/weeping_vines.json");
    }

    @Override
    public @Nullable ModelResource itemWetSponge() {
        return get("models/item/wet_sponge.json");
    }

    @Override
    public @Nullable ModelResource itemWheat() {
        return get("models/item/wheat.json");
    }

    @Override
    public @Nullable ModelResource itemWheatSeeds() {
        return get("models/item/wheat_seeds.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteBanner() {
        return get("models/item/white_banner.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteBed() {
        return get("models/item/white_bed.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteCandle() {
        return get("models/item/white_candle.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteCarpet() {
        return get("models/item/white_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteConcrete() {
        return get("models/item/white_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteConcretePowder() {
        return get("models/item/white_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteDye() {
        return get("models/item/white_dye.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteGlazedTerracotta() {
        return get("models/item/white_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteShulkerBox() {
        return get("models/item/white_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteStainedGlass() {
        return get("models/item/white_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteStainedGlassPane() {
        return get("models/item/white_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteTerracotta() {
        return get("models/item/white_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteTulip() {
        return get("models/item/white_tulip.json");
    }

    @Override
    public @Nullable ModelResource itemWhiteWool() {
        return get("models/item/white_wool.json");
    }

    @Override
    public @Nullable ModelResource itemWildArmorTrimSmithingTemplate() {
        return get("models/item/wild_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable ModelResource itemWindCharge() {
        return get("models/item/wind_charge.json");
    }

    @Override
    public @Nullable ModelResource itemWitchSpawnEgg() {
        return get("models/item/witch_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemWitherRose() {
        return get("models/item/wither_rose.json");
    }

    @Override
    public @Nullable ModelResource itemWitherSkeletonSkull() {
        return get("models/item/wither_skeleton_skull.json");
    }

    @Override
    public @Nullable ModelResource itemWitherSkeletonSpawnEgg() {
        return get("models/item/wither_skeleton_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemWitherSpawnEgg() {
        return get("models/item/wither_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemWolfArmor() {
        return get("models/item/wolf_armor.json");
    }

    @Override
    public @Nullable ModelResource itemWolfSpawnEgg() {
        return get("models/item/wolf_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemWoodenAxe() {
        return get("models/item/wooden_axe.json");
    }

    @Override
    public @Nullable ModelResource itemWoodenHoe() {
        return get("models/item/wooden_hoe.json");
    }

    @Override
    public @Nullable ModelResource itemWoodenPickaxe() {
        return get("models/item/wooden_pickaxe.json");
    }

    @Override
    public @Nullable ModelResource itemWoodenShovel() {
        return get("models/item/wooden_shovel.json");
    }

    @Override
    public @Nullable ModelResource itemWoodenSword() {
        return get("models/item/wooden_sword.json");
    }

    @Override
    public @Nullable ModelResource itemWritableBook() {
        return get("models/item/writable_book.json");
    }

    @Override
    public @Nullable ModelResource itemWrittenBook() {
        return get("models/item/written_book.json");
    }

    @Override
    public @Nullable ModelResource itemYellowBanner() {
        return get("models/item/yellow_banner.json");
    }

    @Override
    public @Nullable ModelResource itemYellowBed() {
        return get("models/item/yellow_bed.json");
    }

    @Override
    public @Nullable ModelResource itemYellowCandle() {
        return get("models/item/yellow_candle.json");
    }

    @Override
    public @Nullable ModelResource itemYellowCarpet() {
        return get("models/item/yellow_carpet.json");
    }

    @Override
    public @Nullable ModelResource itemYellowConcrete() {
        return get("models/item/yellow_concrete.json");
    }

    @Override
    public @Nullable ModelResource itemYellowConcretePowder() {
        return get("models/item/yellow_concrete_powder.json");
    }

    @Override
    public @Nullable ModelResource itemYellowDye() {
        return get("models/item/yellow_dye.json");
    }

    @Override
    public @Nullable ModelResource itemYellowGlazedTerracotta() {
        return get("models/item/yellow_glazed_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemYellowShulkerBox() {
        return get("models/item/yellow_shulker_box.json");
    }

    @Override
    public @Nullable ModelResource itemYellowStainedGlass() {
        return get("models/item/yellow_stained_glass.json");
    }

    @Override
    public @Nullable ModelResource itemYellowStainedGlassPane() {
        return get("models/item/yellow_stained_glass_pane.json");
    }

    @Override
    public @Nullable ModelResource itemYellowTerracotta() {
        return get("models/item/yellow_terracotta.json");
    }

    @Override
    public @Nullable ModelResource itemYellowWool() {
        return get("models/item/yellow_wool.json");
    }

    @Override
    public @Nullable ModelResource itemZoglinSpawnEgg() {
        return get("models/item/zoglin_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemZombieHead() {
        return get("models/item/zombie_head.json");
    }

    @Override
    public @Nullable ModelResource itemZombieHorseSpawnEgg() {
        return get("models/item/zombie_horse_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemZombieSpawnEgg() {
        return get("models/item/zombie_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemZombieVillagerSpawnEgg() {
        return get("models/item/zombie_villager_spawn_egg.json");
    }

    @Override
    public @Nullable ModelResource itemZombifiedPiglinSpawnEgg() {
        return get("models/item/zombified_piglin_spawn_egg.json");
    }

    private @Nullable ModelResource get(@NotNull String path) {
        return this.nexo.getResource(Resource.Type.MODEL, Location.of("minecraft", path));
    }

}
