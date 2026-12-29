package dev.lucaargolo.nexo.platform.minecraft.resource.model;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.resource.model.MinecraftModels;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.model.Model;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftModelsImpl implements MinecraftModels {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftModelsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaButton() {
        return get("models/block/acacia_button.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaButtonInventory() {
        return get("models/block/acacia_button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaButtonPressed() {
        return get("models/block/acacia_button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaDoorBottomLeft() {
        return get("models/block/acacia_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaDoorBottomLeftOpen() {
        return get("models/block/acacia_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaDoorBottomRight() {
        return get("models/block/acacia_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaDoorBottomRightOpen() {
        return get("models/block/acacia_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaDoorTopLeft() {
        return get("models/block/acacia_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaDoorTopLeftOpen() {
        return get("models/block/acacia_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaDoorTopRight() {
        return get("models/block/acacia_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaDoorTopRightOpen() {
        return get("models/block/acacia_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaFenceGate() {
        return get("models/block/acacia_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaFenceGateOpen() {
        return get("models/block/acacia_fence_gate_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaFenceGateWall() {
        return get("models/block/acacia_fence_gate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaFenceGateWallOpen() {
        return get("models/block/acacia_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaFenceInventory() {
        return get("models/block/acacia_fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaFencePost() {
        return get("models/block/acacia_fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaFenceSide() {
        return get("models/block/acacia_fence_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaHangingSign() {
        return get("models/block/acacia_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaLeaves() {
        return get("models/block/acacia_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaLog() {
        return get("models/block/acacia_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaLogHorizontal() {
        return get("models/block/acacia_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaPlanks() {
        return get("models/block/acacia_planks.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaPressurePlate() {
        return get("models/block/acacia_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaPressurePlateDown() {
        return get("models/block/acacia_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaSapling() {
        return get("models/block/acacia_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaSign() {
        return get("models/block/acacia_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaSlab() {
        return get("models/block/acacia_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaSlabTop() {
        return get("models/block/acacia_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaStairs() {
        return get("models/block/acacia_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaStairsInner() {
        return get("models/block/acacia_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaStairsOuter() {
        return get("models/block/acacia_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaTrapdoorBottom() {
        return get("models/block/acacia_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaTrapdoorOpen() {
        return get("models/block/acacia_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaTrapdoorTop() {
        return get("models/block/acacia_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockAcaciaWood() {
        return get("models/block/acacia_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockActivatorRail() {
        return get("models/block/activator_rail.json");
    }

    @Override
    public @Nullable Resource<Model> blockActivatorRailOn() {
        return get("models/block/activator_rail_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockActivatorRailOnRaisedNe() {
        return get("models/block/activator_rail_on_raised_ne.json");
    }

    @Override
    public @Nullable Resource<Model> blockActivatorRailOnRaisedSw() {
        return get("models/block/activator_rail_on_raised_sw.json");
    }

    @Override
    public @Nullable Resource<Model> blockActivatorRailRaisedNe() {
        return get("models/block/activator_rail_raised_ne.json");
    }

    @Override
    public @Nullable Resource<Model> blockActivatorRailRaisedSw() {
        return get("models/block/activator_rail_raised_sw.json");
    }

    @Override
    public @Nullable Resource<Model> blockAir() {
        return get("models/block/air.json");
    }

    @Override
    public @Nullable Resource<Model> blockAllium() {
        return get("models/block/allium.json");
    }

    @Override
    public @Nullable Resource<Model> blockAmethystBlock() {
        return get("models/block/amethyst_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockAmethystCluster() {
        return get("models/block/amethyst_cluster.json");
    }

    @Override
    public @Nullable Resource<Model> blockAncientDebris() {
        return get("models/block/ancient_debris.json");
    }

    @Override
    public @Nullable Resource<Model> blockAndesite() {
        return get("models/block/andesite.json");
    }

    @Override
    public @Nullable Resource<Model> blockAndesiteSlab() {
        return get("models/block/andesite_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockAndesiteSlabTop() {
        return get("models/block/andesite_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockAndesiteStairs() {
        return get("models/block/andesite_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockAndesiteStairsInner() {
        return get("models/block/andesite_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockAndesiteStairsOuter() {
        return get("models/block/andesite_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockAndesiteWallInventory() {
        return get("models/block/andesite_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockAndesiteWallPost() {
        return get("models/block/andesite_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockAndesiteWallSide() {
        return get("models/block/andesite_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockAndesiteWallSideTall() {
        return get("models/block/andesite_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockAnvil() {
        return get("models/block/anvil.json");
    }

    @Override
    public @Nullable Resource<Model> blockAttachedMelonStem() {
        return get("models/block/attached_melon_stem.json");
    }

    @Override
    public @Nullable Resource<Model> blockAttachedPumpkinStem() {
        return get("models/block/attached_pumpkin_stem.json");
    }

    @Override
    public @Nullable Resource<Model> blockAzalea() {
        return get("models/block/azalea.json");
    }

    @Override
    public @Nullable Resource<Model> blockAzaleaLeaves() {
        return get("models/block/azalea_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> blockAzureBluet() {
        return get("models/block/azure_bluet.json");
    }

    @Override
    public @Nullable Resource<Model> blockBamboo1Age0() {
        return get("models/block/bamboo1_age0.json");
    }

    @Override
    public @Nullable Resource<Model> blockBamboo1Age1() {
        return get("models/block/bamboo1_age1.json");
    }

    @Override
    public @Nullable Resource<Model> blockBamboo2Age0() {
        return get("models/block/bamboo2_age0.json");
    }

    @Override
    public @Nullable Resource<Model> blockBamboo2Age1() {
        return get("models/block/bamboo2_age1.json");
    }

    @Override
    public @Nullable Resource<Model> blockBamboo3Age0() {
        return get("models/block/bamboo3_age0.json");
    }

    @Override
    public @Nullable Resource<Model> blockBamboo3Age1() {
        return get("models/block/bamboo3_age1.json");
    }

    @Override
    public @Nullable Resource<Model> blockBamboo4Age0() {
        return get("models/block/bamboo4_age0.json");
    }

    @Override
    public @Nullable Resource<Model> blockBamboo4Age1() {
        return get("models/block/bamboo4_age1.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooBlock() {
        return get("models/block/bamboo_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooBlockX() {
        return get("models/block/bamboo_block_x.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooBlockY() {
        return get("models/block/bamboo_block_y.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooBlockZ() {
        return get("models/block/bamboo_block_z.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooButton() {
        return get("models/block/bamboo_button.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooButtonInventory() {
        return get("models/block/bamboo_button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooButtonPressed() {
        return get("models/block/bamboo_button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooDoorBottomLeft() {
        return get("models/block/bamboo_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooDoorBottomLeftOpen() {
        return get("models/block/bamboo_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooDoorBottomRight() {
        return get("models/block/bamboo_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooDoorBottomRightOpen() {
        return get("models/block/bamboo_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooDoorTopLeft() {
        return get("models/block/bamboo_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooDoorTopLeftOpen() {
        return get("models/block/bamboo_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooDoorTopRight() {
        return get("models/block/bamboo_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooDoorTopRightOpen() {
        return get("models/block/bamboo_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooFenceGate() {
        return get("models/block/bamboo_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooFenceGateOpen() {
        return get("models/block/bamboo_fence_gate_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooFenceGateWall() {
        return get("models/block/bamboo_fence_gate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooFenceGateWallOpen() {
        return get("models/block/bamboo_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooFenceInventory() {
        return get("models/block/bamboo_fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooFencePost() {
        return get("models/block/bamboo_fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooFenceSideEast() {
        return get("models/block/bamboo_fence_side_east.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooFenceSideNorth() {
        return get("models/block/bamboo_fence_side_north.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooFenceSideSouth() {
        return get("models/block/bamboo_fence_side_south.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooFenceSideWest() {
        return get("models/block/bamboo_fence_side_west.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooHangingSign() {
        return get("models/block/bamboo_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooLargeLeaves() {
        return get("models/block/bamboo_large_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooMosaic() {
        return get("models/block/bamboo_mosaic.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooMosaicSlab() {
        return get("models/block/bamboo_mosaic_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooMosaicSlabTop() {
        return get("models/block/bamboo_mosaic_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooMosaicStairs() {
        return get("models/block/bamboo_mosaic_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooMosaicStairsInner() {
        return get("models/block/bamboo_mosaic_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooMosaicStairsOuter() {
        return get("models/block/bamboo_mosaic_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooPlanks() {
        return get("models/block/bamboo_planks.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooPressurePlate() {
        return get("models/block/bamboo_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooPressurePlateDown() {
        return get("models/block/bamboo_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooSapling() {
        return get("models/block/bamboo_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooSign() {
        return get("models/block/bamboo_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooSlab() {
        return get("models/block/bamboo_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooSlabTop() {
        return get("models/block/bamboo_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooSmallLeaves() {
        return get("models/block/bamboo_small_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooStairs() {
        return get("models/block/bamboo_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooStairsInner() {
        return get("models/block/bamboo_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooStairsOuter() {
        return get("models/block/bamboo_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooTrapdoorBottom() {
        return get("models/block/bamboo_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooTrapdoorOpen() {
        return get("models/block/bamboo_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBambooTrapdoorTop() {
        return get("models/block/bamboo_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockBanner() {
        return get("models/block/banner.json");
    }

    @Override
    public @Nullable Resource<Model> blockBarrel() {
        return get("models/block/barrel.json");
    }

    @Override
    public @Nullable Resource<Model> blockBarrelOpen() {
        return get("models/block/barrel_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBarrier() {
        return get("models/block/barrier.json");
    }

    @Override
    public @Nullable Resource<Model> blockBasalt() {
        return get("models/block/basalt.json");
    }

    @Override
    public @Nullable Resource<Model> blockBeacon() {
        return get("models/block/beacon.json");
    }

    @Override
    public @Nullable Resource<Model> blockBed() {
        return get("models/block/bed.json");
    }

    @Override
    public @Nullable Resource<Model> blockBedrock() {
        return get("models/block/bedrock.json");
    }

    @Override
    public @Nullable Resource<Model> blockBedrockMirrored() {
        return get("models/block/bedrock_mirrored.json");
    }

    @Override
    public @Nullable Resource<Model> blockBeeNest() {
        return get("models/block/bee_nest.json");
    }

    @Override
    public @Nullable Resource<Model> blockBeeNestHoney() {
        return get("models/block/bee_nest_honey.json");
    }

    @Override
    public @Nullable Resource<Model> blockBeehive() {
        return get("models/block/beehive.json");
    }

    @Override
    public @Nullable Resource<Model> blockBeehiveHoney() {
        return get("models/block/beehive_honey.json");
    }

    @Override
    public @Nullable Resource<Model> blockBeetrootsStage0() {
        return get("models/block/beetroots_stage0.json");
    }

    @Override
    public @Nullable Resource<Model> blockBeetrootsStage1() {
        return get("models/block/beetroots_stage1.json");
    }

    @Override
    public @Nullable Resource<Model> blockBeetrootsStage2() {
        return get("models/block/beetroots_stage2.json");
    }

    @Override
    public @Nullable Resource<Model> blockBeetrootsStage3() {
        return get("models/block/beetroots_stage3.json");
    }

    @Override
    public @Nullable Resource<Model> blockBellBetweenWalls() {
        return get("models/block/bell_between_walls.json");
    }

    @Override
    public @Nullable Resource<Model> blockBellCeiling() {
        return get("models/block/bell_ceiling.json");
    }

    @Override
    public @Nullable Resource<Model> blockBellFloor() {
        return get("models/block/bell_floor.json");
    }

    @Override
    public @Nullable Resource<Model> blockBellWall() {
        return get("models/block/bell_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockBigDripleaf() {
        return get("models/block/big_dripleaf.json");
    }

    @Override
    public @Nullable Resource<Model> blockBigDripleafFullTilt() {
        return get("models/block/big_dripleaf_full_tilt.json");
    }

    @Override
    public @Nullable Resource<Model> blockBigDripleafPartialTilt() {
        return get("models/block/big_dripleaf_partial_tilt.json");
    }

    @Override
    public @Nullable Resource<Model> blockBigDripleafStem() {
        return get("models/block/big_dripleaf_stem.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchButton() {
        return get("models/block/birch_button.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchButtonInventory() {
        return get("models/block/birch_button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchButtonPressed() {
        return get("models/block/birch_button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchDoorBottomLeft() {
        return get("models/block/birch_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchDoorBottomLeftOpen() {
        return get("models/block/birch_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchDoorBottomRight() {
        return get("models/block/birch_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchDoorBottomRightOpen() {
        return get("models/block/birch_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchDoorTopLeft() {
        return get("models/block/birch_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchDoorTopLeftOpen() {
        return get("models/block/birch_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchDoorTopRight() {
        return get("models/block/birch_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchDoorTopRightOpen() {
        return get("models/block/birch_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchFenceGate() {
        return get("models/block/birch_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchFenceGateOpen() {
        return get("models/block/birch_fence_gate_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchFenceGateWall() {
        return get("models/block/birch_fence_gate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchFenceGateWallOpen() {
        return get("models/block/birch_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchFenceInventory() {
        return get("models/block/birch_fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchFencePost() {
        return get("models/block/birch_fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchFenceSide() {
        return get("models/block/birch_fence_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchHangingSign() {
        return get("models/block/birch_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchLeaves() {
        return get("models/block/birch_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchLog() {
        return get("models/block/birch_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchLogHorizontal() {
        return get("models/block/birch_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchPlanks() {
        return get("models/block/birch_planks.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchPressurePlate() {
        return get("models/block/birch_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchPressurePlateDown() {
        return get("models/block/birch_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchSapling() {
        return get("models/block/birch_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchSign() {
        return get("models/block/birch_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchSlab() {
        return get("models/block/birch_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchSlabTop() {
        return get("models/block/birch_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchStairs() {
        return get("models/block/birch_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchStairsInner() {
        return get("models/block/birch_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchStairsOuter() {
        return get("models/block/birch_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchTrapdoorBottom() {
        return get("models/block/birch_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchTrapdoorOpen() {
        return get("models/block/birch_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchTrapdoorTop() {
        return get("models/block/birch_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockBirchWood() {
        return get("models/block/birch_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackCandleCake() {
        return get("models/block/black_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackCandleCakeLit() {
        return get("models/block/black_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackCandleFourCandles() {
        return get("models/block/black_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackCandleFourCandlesLit() {
        return get("models/block/black_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackCandleOneCandle() {
        return get("models/block/black_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackCandleOneCandleLit() {
        return get("models/block/black_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackCandleThreeCandles() {
        return get("models/block/black_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackCandleThreeCandlesLit() {
        return get("models/block/black_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackCandleTwoCandles() {
        return get("models/block/black_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackCandleTwoCandlesLit() {
        return get("models/block/black_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackCarpet() {
        return get("models/block/black_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackConcrete() {
        return get("models/block/black_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackConcretePowder() {
        return get("models/block/black_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackGlazedTerracotta() {
        return get("models/block/black_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackShulkerBox() {
        return get("models/block/black_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackStainedGlass() {
        return get("models/block/black_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackStainedGlassPaneNoside() {
        return get("models/block/black_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackStainedGlassPaneNosideAlt() {
        return get("models/block/black_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackStainedGlassPanePost() {
        return get("models/block/black_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackStainedGlassPaneSide() {
        return get("models/block/black_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackStainedGlassPaneSideAlt() {
        return get("models/block/black_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackTerracotta() {
        return get("models/block/black_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackWool() {
        return get("models/block/black_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackstone() {
        return get("models/block/blackstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackstoneSlab() {
        return get("models/block/blackstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackstoneSlabTop() {
        return get("models/block/blackstone_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackstoneStairs() {
        return get("models/block/blackstone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackstoneStairsInner() {
        return get("models/block/blackstone_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackstoneStairsOuter() {
        return get("models/block/blackstone_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackstoneWallInventory() {
        return get("models/block/blackstone_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackstoneWallPost() {
        return get("models/block/blackstone_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackstoneWallSide() {
        return get("models/block/blackstone_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlackstoneWallSideTall() {
        return get("models/block/blackstone_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlastFurnace() {
        return get("models/block/blast_furnace.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlastFurnaceOn() {
        return get("models/block/blast_furnace_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlock() {
        return get("models/block/block.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueCandleCake() {
        return get("models/block/blue_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueCandleCakeLit() {
        return get("models/block/blue_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueCandleFourCandles() {
        return get("models/block/blue_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueCandleFourCandlesLit() {
        return get("models/block/blue_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueCandleOneCandle() {
        return get("models/block/blue_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueCandleOneCandleLit() {
        return get("models/block/blue_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueCandleThreeCandles() {
        return get("models/block/blue_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueCandleThreeCandlesLit() {
        return get("models/block/blue_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueCandleTwoCandles() {
        return get("models/block/blue_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueCandleTwoCandlesLit() {
        return get("models/block/blue_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueCarpet() {
        return get("models/block/blue_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueConcrete() {
        return get("models/block/blue_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueConcretePowder() {
        return get("models/block/blue_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueGlazedTerracotta() {
        return get("models/block/blue_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueIce() {
        return get("models/block/blue_ice.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueOrchid() {
        return get("models/block/blue_orchid.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueShulkerBox() {
        return get("models/block/blue_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueStainedGlass() {
        return get("models/block/blue_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueStainedGlassPaneNoside() {
        return get("models/block/blue_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueStainedGlassPaneNosideAlt() {
        return get("models/block/blue_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueStainedGlassPanePost() {
        return get("models/block/blue_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueStainedGlassPaneSide() {
        return get("models/block/blue_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueStainedGlassPaneSideAlt() {
        return get("models/block/blue_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueTerracotta() {
        return get("models/block/blue_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockBlueWool() {
        return get("models/block/blue_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockBoneBlock() {
        return get("models/block/bone_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockBookshelf() {
        return get("models/block/bookshelf.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrainCoral() {
        return get("models/block/brain_coral.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrainCoralBlock() {
        return get("models/block/brain_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrainCoralFan() {
        return get("models/block/brain_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrainCoralWallFan() {
        return get("models/block/brain_coral_wall_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrewingStand() {
        return get("models/block/brewing_stand.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrewingStandBottle0() {
        return get("models/block/brewing_stand_bottle0.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrewingStandBottle1() {
        return get("models/block/brewing_stand_bottle1.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrewingStandBottle2() {
        return get("models/block/brewing_stand_bottle2.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrewingStandEmpty0() {
        return get("models/block/brewing_stand_empty0.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrewingStandEmpty1() {
        return get("models/block/brewing_stand_empty1.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrewingStandEmpty2() {
        return get("models/block/brewing_stand_empty2.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrickSlab() {
        return get("models/block/brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrickSlabTop() {
        return get("models/block/brick_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrickStairs() {
        return get("models/block/brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrickStairsInner() {
        return get("models/block/brick_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrickStairsOuter() {
        return get("models/block/brick_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrickWallInventory() {
        return get("models/block/brick_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrickWallPost() {
        return get("models/block/brick_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrickWallSide() {
        return get("models/block/brick_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrickWallSideTall() {
        return get("models/block/brick_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockBricks() {
        return get("models/block/bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownCandleCake() {
        return get("models/block/brown_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownCandleCakeLit() {
        return get("models/block/brown_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownCandleFourCandles() {
        return get("models/block/brown_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownCandleFourCandlesLit() {
        return get("models/block/brown_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownCandleOneCandle() {
        return get("models/block/brown_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownCandleOneCandleLit() {
        return get("models/block/brown_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownCandleThreeCandles() {
        return get("models/block/brown_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownCandleThreeCandlesLit() {
        return get("models/block/brown_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownCandleTwoCandles() {
        return get("models/block/brown_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownCandleTwoCandlesLit() {
        return get("models/block/brown_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownCarpet() {
        return get("models/block/brown_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownConcrete() {
        return get("models/block/brown_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownConcretePowder() {
        return get("models/block/brown_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownGlazedTerracotta() {
        return get("models/block/brown_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownMushroom() {
        return get("models/block/brown_mushroom.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownMushroomBlock() {
        return get("models/block/brown_mushroom_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownMushroomBlockInventory() {
        return get("models/block/brown_mushroom_block_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownShulkerBox() {
        return get("models/block/brown_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownStainedGlass() {
        return get("models/block/brown_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownStainedGlassPaneNoside() {
        return get("models/block/brown_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownStainedGlassPaneNosideAlt() {
        return get("models/block/brown_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownStainedGlassPanePost() {
        return get("models/block/brown_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownStainedGlassPaneSide() {
        return get("models/block/brown_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownStainedGlassPaneSideAlt() {
        return get("models/block/brown_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownTerracotta() {
        return get("models/block/brown_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockBrownWool() {
        return get("models/block/brown_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockBubbleCoral() {
        return get("models/block/bubble_coral.json");
    }

    @Override
    public @Nullable Resource<Model> blockBubbleCoralBlock() {
        return get("models/block/bubble_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockBubbleCoralFan() {
        return get("models/block/bubble_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockBubbleCoralWallFan() {
        return get("models/block/bubble_coral_wall_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockBuddingAmethyst() {
        return get("models/block/budding_amethyst.json");
    }

    @Override
    public @Nullable Resource<Model> blockButton() {
        return get("models/block/button.json");
    }

    @Override
    public @Nullable Resource<Model> blockButtonInventory() {
        return get("models/block/button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockButtonPressed() {
        return get("models/block/button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockCactus() {
        return get("models/block/cactus.json");
    }

    @Override
    public @Nullable Resource<Model> blockCake() {
        return get("models/block/cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockCakeSlice1() {
        return get("models/block/cake_slice1.json");
    }

    @Override
    public @Nullable Resource<Model> blockCakeSlice2() {
        return get("models/block/cake_slice2.json");
    }

    @Override
    public @Nullable Resource<Model> blockCakeSlice3() {
        return get("models/block/cake_slice3.json");
    }

    @Override
    public @Nullable Resource<Model> blockCakeSlice4() {
        return get("models/block/cake_slice4.json");
    }

    @Override
    public @Nullable Resource<Model> blockCakeSlice5() {
        return get("models/block/cake_slice5.json");
    }

    @Override
    public @Nullable Resource<Model> blockCakeSlice6() {
        return get("models/block/cake_slice6.json");
    }

    @Override
    public @Nullable Resource<Model> blockCalcite() {
        return get("models/block/calcite.json");
    }

    @Override
    public @Nullable Resource<Model> blockCalibratedSculkSensor() {
        return get("models/block/calibrated_sculk_sensor.json");
    }

    @Override
    public @Nullable Resource<Model> blockCalibratedSculkSensorActive() {
        return get("models/block/calibrated_sculk_sensor_active.json");
    }

    @Override
    public @Nullable Resource<Model> blockCalibratedSculkSensorInactive() {
        return get("models/block/calibrated_sculk_sensor_inactive.json");
    }

    @Override
    public @Nullable Resource<Model> blockCampfire() {
        return get("models/block/campfire.json");
    }

    @Override
    public @Nullable Resource<Model> blockCampfireOff() {
        return get("models/block/campfire_off.json");
    }

    @Override
    public @Nullable Resource<Model> blockCandleCake() {
        return get("models/block/candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockCandleCakeLit() {
        return get("models/block/candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockCandleFourCandles() {
        return get("models/block/candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockCandleFourCandlesLit() {
        return get("models/block/candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockCandleOneCandle() {
        return get("models/block/candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockCandleOneCandleLit() {
        return get("models/block/candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockCandleThreeCandles() {
        return get("models/block/candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockCandleThreeCandlesLit() {
        return get("models/block/candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockCandleTwoCandles() {
        return get("models/block/candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockCandleTwoCandlesLit() {
        return get("models/block/candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockCarpet() {
        return get("models/block/carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockCarrotsStage0() {
        return get("models/block/carrots_stage0.json");
    }

    @Override
    public @Nullable Resource<Model> blockCarrotsStage1() {
        return get("models/block/carrots_stage1.json");
    }

    @Override
    public @Nullable Resource<Model> blockCarrotsStage2() {
        return get("models/block/carrots_stage2.json");
    }

    @Override
    public @Nullable Resource<Model> blockCarrotsStage3() {
        return get("models/block/carrots_stage3.json");
    }

    @Override
    public @Nullable Resource<Model> blockCartographyTable() {
        return get("models/block/cartography_table.json");
    }

    @Override
    public @Nullable Resource<Model> blockCarvedPumpkin() {
        return get("models/block/carved_pumpkin.json");
    }

    @Override
    public @Nullable Resource<Model> blockCauldron() {
        return get("models/block/cauldron.json");
    }

    @Override
    public @Nullable Resource<Model> blockCaveVines() {
        return get("models/block/cave_vines.json");
    }

    @Override
    public @Nullable Resource<Model> blockCaveVinesLit() {
        return get("models/block/cave_vines_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockCaveVinesPlant() {
        return get("models/block/cave_vines_plant.json");
    }

    @Override
    public @Nullable Resource<Model> blockCaveVinesPlantLit() {
        return get("models/block/cave_vines_plant_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockChain() {
        return get("models/block/chain.json");
    }

    @Override
    public @Nullable Resource<Model> blockChainCommandBlock() {
        return get("models/block/chain_command_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockChainCommandBlockConditional() {
        return get("models/block/chain_command_block_conditional.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryButton() {
        return get("models/block/cherry_button.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryButtonInventory() {
        return get("models/block/cherry_button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryButtonPressed() {
        return get("models/block/cherry_button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryDoorBottomLeft() {
        return get("models/block/cherry_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryDoorBottomLeftOpen() {
        return get("models/block/cherry_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryDoorBottomRight() {
        return get("models/block/cherry_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryDoorBottomRightOpen() {
        return get("models/block/cherry_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryDoorTopLeft() {
        return get("models/block/cherry_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryDoorTopLeftOpen() {
        return get("models/block/cherry_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryDoorTopRight() {
        return get("models/block/cherry_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryDoorTopRightOpen() {
        return get("models/block/cherry_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryFenceGate() {
        return get("models/block/cherry_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryFenceGateOpen() {
        return get("models/block/cherry_fence_gate_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryFenceGateWall() {
        return get("models/block/cherry_fence_gate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryFenceGateWallOpen() {
        return get("models/block/cherry_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryFenceInventory() {
        return get("models/block/cherry_fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryFencePost() {
        return get("models/block/cherry_fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryFenceSide() {
        return get("models/block/cherry_fence_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryHangingSign() {
        return get("models/block/cherry_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryLeaves() {
        return get("models/block/cherry_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryLog() {
        return get("models/block/cherry_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryLogX() {
        return get("models/block/cherry_log_x.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryLogY() {
        return get("models/block/cherry_log_y.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryLogZ() {
        return get("models/block/cherry_log_z.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryPlanks() {
        return get("models/block/cherry_planks.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryPressurePlate() {
        return get("models/block/cherry_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryPressurePlateDown() {
        return get("models/block/cherry_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherrySapling() {
        return get("models/block/cherry_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherrySign() {
        return get("models/block/cherry_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherrySlab() {
        return get("models/block/cherry_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherrySlabTop() {
        return get("models/block/cherry_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryStairs() {
        return get("models/block/cherry_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryStairsInner() {
        return get("models/block/cherry_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryStairsOuter() {
        return get("models/block/cherry_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryTrapdoorBottom() {
        return get("models/block/cherry_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryTrapdoorOpen() {
        return get("models/block/cherry_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryTrapdoorTop() {
        return get("models/block/cherry_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockCherryWood() {
        return get("models/block/cherry_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockChest() {
        return get("models/block/chest.json");
    }

    @Override
    public @Nullable Resource<Model> blockChippedAnvil() {
        return get("models/block/chipped_anvil.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelf() {
        return get("models/block/chiseled_bookshelf.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelfEmptySlotBottomLeft() {
        return get("models/block/chiseled_bookshelf_empty_slot_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelfEmptySlotBottomMid() {
        return get("models/block/chiseled_bookshelf_empty_slot_bottom_mid.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelfEmptySlotBottomRight() {
        return get("models/block/chiseled_bookshelf_empty_slot_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelfEmptySlotTopLeft() {
        return get("models/block/chiseled_bookshelf_empty_slot_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelfEmptySlotTopMid() {
        return get("models/block/chiseled_bookshelf_empty_slot_top_mid.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelfEmptySlotTopRight() {
        return get("models/block/chiseled_bookshelf_empty_slot_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelfInventory() {
        return get("models/block/chiseled_bookshelf_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotBottomLeft() {
        return get("models/block/chiseled_bookshelf_occupied_slot_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotBottomMid() {
        return get("models/block/chiseled_bookshelf_occupied_slot_bottom_mid.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotBottomRight() {
        return get("models/block/chiseled_bookshelf_occupied_slot_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotTopLeft() {
        return get("models/block/chiseled_bookshelf_occupied_slot_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotTopMid() {
        return get("models/block/chiseled_bookshelf_occupied_slot_top_mid.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledBookshelfOccupiedSlotTopRight() {
        return get("models/block/chiseled_bookshelf_occupied_slot_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledCopper() {
        return get("models/block/chiseled_copper.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledDeepslate() {
        return get("models/block/chiseled_deepslate.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledNetherBricks() {
        return get("models/block/chiseled_nether_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledPolishedBlackstone() {
        return get("models/block/chiseled_polished_blackstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledQuartzBlock() {
        return get("models/block/chiseled_quartz_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledRedSandstone() {
        return get("models/block/chiseled_red_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledSandstone() {
        return get("models/block/chiseled_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledStoneBricks() {
        return get("models/block/chiseled_stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledTuff() {
        return get("models/block/chiseled_tuff.json");
    }

    @Override
    public @Nullable Resource<Model> blockChiseledTuffBricks() {
        return get("models/block/chiseled_tuff_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockChorusFlower() {
        return get("models/block/chorus_flower.json");
    }

    @Override
    public @Nullable Resource<Model> blockChorusFlowerDead() {
        return get("models/block/chorus_flower_dead.json");
    }

    @Override
    public @Nullable Resource<Model> blockChorusPlant() {
        return get("models/block/chorus_plant.json");
    }

    @Override
    public @Nullable Resource<Model> blockChorusPlantNoside() {
        return get("models/block/chorus_plant_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockChorusPlantNoside1() {
        return get("models/block/chorus_plant_noside1.json");
    }

    @Override
    public @Nullable Resource<Model> blockChorusPlantNoside2() {
        return get("models/block/chorus_plant_noside2.json");
    }

    @Override
    public @Nullable Resource<Model> blockChorusPlantNoside3() {
        return get("models/block/chorus_plant_noside3.json");
    }

    @Override
    public @Nullable Resource<Model> blockChorusPlantSide() {
        return get("models/block/chorus_plant_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockClay() {
        return get("models/block/clay.json");
    }

    @Override
    public @Nullable Resource<Model> blockCoalBlock() {
        return get("models/block/coal_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockCoalOre() {
        return get("models/block/coal_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockCoarseDirt() {
        return get("models/block/coarse_dirt.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobbledDeepslate() {
        return get("models/block/cobbled_deepslate.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobbledDeepslateSlab() {
        return get("models/block/cobbled_deepslate_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobbledDeepslateSlabTop() {
        return get("models/block/cobbled_deepslate_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobbledDeepslateStairs() {
        return get("models/block/cobbled_deepslate_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobbledDeepslateStairsInner() {
        return get("models/block/cobbled_deepslate_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobbledDeepslateStairsOuter() {
        return get("models/block/cobbled_deepslate_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobbledDeepslateWallInventory() {
        return get("models/block/cobbled_deepslate_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobbledDeepslateWallPost() {
        return get("models/block/cobbled_deepslate_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobbledDeepslateWallSide() {
        return get("models/block/cobbled_deepslate_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobbledDeepslateWallSideTall() {
        return get("models/block/cobbled_deepslate_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobblestone() {
        return get("models/block/cobblestone.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobblestoneSlab() {
        return get("models/block/cobblestone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobblestoneSlabTop() {
        return get("models/block/cobblestone_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobblestoneStairs() {
        return get("models/block/cobblestone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobblestoneStairsInner() {
        return get("models/block/cobblestone_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobblestoneStairsOuter() {
        return get("models/block/cobblestone_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobblestoneWallInventory() {
        return get("models/block/cobblestone_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobblestoneWallPost() {
        return get("models/block/cobblestone_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobblestoneWallSide() {
        return get("models/block/cobblestone_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobblestoneWallSideTall() {
        return get("models/block/cobblestone_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockCobweb() {
        return get("models/block/cobweb.json");
    }

    @Override
    public @Nullable Resource<Model> blockCocoaStage0() {
        return get("models/block/cocoa_stage0.json");
    }

    @Override
    public @Nullable Resource<Model> blockCocoaStage1() {
        return get("models/block/cocoa_stage1.json");
    }

    @Override
    public @Nullable Resource<Model> blockCocoaStage2() {
        return get("models/block/cocoa_stage2.json");
    }

    @Override
    public @Nullable Resource<Model> blockCommandBlock() {
        return get("models/block/command_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockCommandBlockConditional() {
        return get("models/block/command_block_conditional.json");
    }

    @Override
    public @Nullable Resource<Model> blockComparator() {
        return get("models/block/comparator.json");
    }

    @Override
    public @Nullable Resource<Model> blockComparatorOn() {
        return get("models/block/comparator_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockComparatorOnSubtract() {
        return get("models/block/comparator_on_subtract.json");
    }

    @Override
    public @Nullable Resource<Model> blockComparatorSubtract() {
        return get("models/block/comparator_subtract.json");
    }

    @Override
    public @Nullable Resource<Model> blockComposter() {
        return get("models/block/composter.json");
    }

    @Override
    public @Nullable Resource<Model> blockComposterContents1() {
        return get("models/block/composter_contents1.json");
    }

    @Override
    public @Nullable Resource<Model> blockComposterContents2() {
        return get("models/block/composter_contents2.json");
    }

    @Override
    public @Nullable Resource<Model> blockComposterContents3() {
        return get("models/block/composter_contents3.json");
    }

    @Override
    public @Nullable Resource<Model> blockComposterContents4() {
        return get("models/block/composter_contents4.json");
    }

    @Override
    public @Nullable Resource<Model> blockComposterContents5() {
        return get("models/block/composter_contents5.json");
    }

    @Override
    public @Nullable Resource<Model> blockComposterContents6() {
        return get("models/block/composter_contents6.json");
    }

    @Override
    public @Nullable Resource<Model> blockComposterContents7() {
        return get("models/block/composter_contents7.json");
    }

    @Override
    public @Nullable Resource<Model> blockComposterContentsReady() {
        return get("models/block/composter_contents_ready.json");
    }

    @Override
    public @Nullable Resource<Model> blockConduit() {
        return get("models/block/conduit.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperBlock() {
        return get("models/block/copper_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperBulb() {
        return get("models/block/copper_bulb.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperBulbLit() {
        return get("models/block/copper_bulb_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperBulbLitPowered() {
        return get("models/block/copper_bulb_lit_powered.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperBulbPowered() {
        return get("models/block/copper_bulb_powered.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperDoorBottomLeft() {
        return get("models/block/copper_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperDoorBottomLeftOpen() {
        return get("models/block/copper_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperDoorBottomRight() {
        return get("models/block/copper_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperDoorBottomRightOpen() {
        return get("models/block/copper_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperDoorTopLeft() {
        return get("models/block/copper_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperDoorTopLeftOpen() {
        return get("models/block/copper_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperDoorTopRight() {
        return get("models/block/copper_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperDoorTopRightOpen() {
        return get("models/block/copper_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperGrate() {
        return get("models/block/copper_grate.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperOre() {
        return get("models/block/copper_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperTrapdoorBottom() {
        return get("models/block/copper_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperTrapdoorOpen() {
        return get("models/block/copper_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCopperTrapdoorTop() {
        return get("models/block/copper_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockCoralFan() {
        return get("models/block/coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockCoralWallFan() {
        return get("models/block/coral_wall_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockCornflower() {
        return get("models/block/cornflower.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrackedDeepslateBricks() {
        return get("models/block/cracked_deepslate_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrackedDeepslateTiles() {
        return get("models/block/cracked_deepslate_tiles.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrackedNetherBricks() {
        return get("models/block/cracked_nether_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrackedPolishedBlackstoneBricks() {
        return get("models/block/cracked_polished_blackstone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrackedStoneBricks() {
        return get("models/block/cracked_stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrafter() {
        return get("models/block/crafter.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrafterCrafting() {
        return get("models/block/crafter_crafting.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrafterCraftingTriggered() {
        return get("models/block/crafter_crafting_triggered.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrafterTriggered() {
        return get("models/block/crafter_triggered.json");
    }

    @Override
    public @Nullable Resource<Model> blockCraftingTable() {
        return get("models/block/crafting_table.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonButton() {
        return get("models/block/crimson_button.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonButtonInventory() {
        return get("models/block/crimson_button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonButtonPressed() {
        return get("models/block/crimson_button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonDoorBottomLeft() {
        return get("models/block/crimson_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonDoorBottomLeftOpen() {
        return get("models/block/crimson_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonDoorBottomRight() {
        return get("models/block/crimson_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonDoorBottomRightOpen() {
        return get("models/block/crimson_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonDoorTopLeft() {
        return get("models/block/crimson_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonDoorTopLeftOpen() {
        return get("models/block/crimson_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonDoorTopRight() {
        return get("models/block/crimson_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonDoorTopRightOpen() {
        return get("models/block/crimson_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonFenceGate() {
        return get("models/block/crimson_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonFenceGateOpen() {
        return get("models/block/crimson_fence_gate_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonFenceGateWall() {
        return get("models/block/crimson_fence_gate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonFenceGateWallOpen() {
        return get("models/block/crimson_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonFenceInventory() {
        return get("models/block/crimson_fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonFencePost() {
        return get("models/block/crimson_fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonFenceSide() {
        return get("models/block/crimson_fence_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonFungus() {
        return get("models/block/crimson_fungus.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonHangingSign() {
        return get("models/block/crimson_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonHyphae() {
        return get("models/block/crimson_hyphae.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonNylium() {
        return get("models/block/crimson_nylium.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonPlanks() {
        return get("models/block/crimson_planks.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonPressurePlate() {
        return get("models/block/crimson_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonPressurePlateDown() {
        return get("models/block/crimson_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonRoots() {
        return get("models/block/crimson_roots.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonSign() {
        return get("models/block/crimson_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonSlab() {
        return get("models/block/crimson_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonSlabTop() {
        return get("models/block/crimson_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonStairs() {
        return get("models/block/crimson_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonStairsInner() {
        return get("models/block/crimson_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonStairsOuter() {
        return get("models/block/crimson_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonStem() {
        return get("models/block/crimson_stem.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonTrapdoorBottom() {
        return get("models/block/crimson_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonTrapdoorOpen() {
        return get("models/block/crimson_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrimsonTrapdoorTop() {
        return get("models/block/crimson_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockCrop() {
        return get("models/block/crop.json");
    }

    @Override
    public @Nullable Resource<Model> blockCross() {
        return get("models/block/cross.json");
    }

    @Override
    public @Nullable Resource<Model> blockCryingObsidian() {
        return get("models/block/crying_obsidian.json");
    }

    @Override
    public @Nullable Resource<Model> blockCube() {
        return get("models/block/cube.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeAll() {
        return get("models/block/cube_all.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeAllInnerFaces() {
        return get("models/block/cube_all_inner_faces.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeBottomTop() {
        return get("models/block/cube_bottom_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeBottomTopInnerFaces() {
        return get("models/block/cube_bottom_top_inner_faces.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeColumn() {
        return get("models/block/cube_column.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeColumnHorizontal() {
        return get("models/block/cube_column_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeColumnMirrored() {
        return get("models/block/cube_column_mirrored.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeColumnUvLockedX() {
        return get("models/block/cube_column_uv_locked_x.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeColumnUvLockedY() {
        return get("models/block/cube_column_uv_locked_y.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeColumnUvLockedZ() {
        return get("models/block/cube_column_uv_locked_z.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeDirectional() {
        return get("models/block/cube_directional.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeMirrored() {
        return get("models/block/cube_mirrored.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeMirroredAll() {
        return get("models/block/cube_mirrored_all.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeNorthWestMirrored() {
        return get("models/block/cube_north_west_mirrored.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeNorthWestMirroredAll() {
        return get("models/block/cube_north_west_mirrored_all.json");
    }

    @Override
    public @Nullable Resource<Model> blockCubeTop() {
        return get("models/block/cube_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockCustomFenceInventory() {
        return get("models/block/custom_fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockCustomFencePost() {
        return get("models/block/custom_fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockCustomFenceSideEast() {
        return get("models/block/custom_fence_side_east.json");
    }

    @Override
    public @Nullable Resource<Model> blockCustomFenceSideNorth() {
        return get("models/block/custom_fence_side_north.json");
    }

    @Override
    public @Nullable Resource<Model> blockCustomFenceSideSouth() {
        return get("models/block/custom_fence_side_south.json");
    }

    @Override
    public @Nullable Resource<Model> blockCustomFenceSideWest() {
        return get("models/block/custom_fence_side_west.json");
    }

    @Override
    public @Nullable Resource<Model> blockCutCopper() {
        return get("models/block/cut_copper.json");
    }

    @Override
    public @Nullable Resource<Model> blockCutCopperSlab() {
        return get("models/block/cut_copper_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockCutCopperSlabTop() {
        return get("models/block/cut_copper_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockCutCopperStairs() {
        return get("models/block/cut_copper_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockCutCopperStairsInner() {
        return get("models/block/cut_copper_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockCutCopperStairsOuter() {
        return get("models/block/cut_copper_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockCutRedSandstone() {
        return get("models/block/cut_red_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockCutRedSandstoneSlab() {
        return get("models/block/cut_red_sandstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockCutRedSandstoneSlabTop() {
        return get("models/block/cut_red_sandstone_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockCutSandstone() {
        return get("models/block/cut_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockCutSandstoneSlab() {
        return get("models/block/cut_sandstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockCutSandstoneSlabTop() {
        return get("models/block/cut_sandstone_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanCandleCake() {
        return get("models/block/cyan_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanCandleCakeLit() {
        return get("models/block/cyan_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanCandleFourCandles() {
        return get("models/block/cyan_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanCandleFourCandlesLit() {
        return get("models/block/cyan_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanCandleOneCandle() {
        return get("models/block/cyan_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanCandleOneCandleLit() {
        return get("models/block/cyan_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanCandleThreeCandles() {
        return get("models/block/cyan_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanCandleThreeCandlesLit() {
        return get("models/block/cyan_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanCandleTwoCandles() {
        return get("models/block/cyan_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanCandleTwoCandlesLit() {
        return get("models/block/cyan_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanCarpet() {
        return get("models/block/cyan_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanConcrete() {
        return get("models/block/cyan_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanConcretePowder() {
        return get("models/block/cyan_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanGlazedTerracotta() {
        return get("models/block/cyan_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanShulkerBox() {
        return get("models/block/cyan_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanStainedGlass() {
        return get("models/block/cyan_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanStainedGlassPaneNoside() {
        return get("models/block/cyan_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanStainedGlassPaneNosideAlt() {
        return get("models/block/cyan_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanStainedGlassPanePost() {
        return get("models/block/cyan_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanStainedGlassPaneSide() {
        return get("models/block/cyan_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanStainedGlassPaneSideAlt() {
        return get("models/block/cyan_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanTerracotta() {
        return get("models/block/cyan_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockCyanWool() {
        return get("models/block/cyan_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockDamagedAnvil() {
        return get("models/block/damaged_anvil.json");
    }

    @Override
    public @Nullable Resource<Model> blockDandelion() {
        return get("models/block/dandelion.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakButton() {
        return get("models/block/dark_oak_button.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakButtonInventory() {
        return get("models/block/dark_oak_button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakButtonPressed() {
        return get("models/block/dark_oak_button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakDoorBottomLeft() {
        return get("models/block/dark_oak_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakDoorBottomLeftOpen() {
        return get("models/block/dark_oak_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakDoorBottomRight() {
        return get("models/block/dark_oak_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakDoorBottomRightOpen() {
        return get("models/block/dark_oak_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakDoorTopLeft() {
        return get("models/block/dark_oak_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakDoorTopLeftOpen() {
        return get("models/block/dark_oak_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakDoorTopRight() {
        return get("models/block/dark_oak_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakDoorTopRightOpen() {
        return get("models/block/dark_oak_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakFenceGate() {
        return get("models/block/dark_oak_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakFenceGateOpen() {
        return get("models/block/dark_oak_fence_gate_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakFenceGateWall() {
        return get("models/block/dark_oak_fence_gate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakFenceGateWallOpen() {
        return get("models/block/dark_oak_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakFenceInventory() {
        return get("models/block/dark_oak_fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakFencePost() {
        return get("models/block/dark_oak_fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakFenceSide() {
        return get("models/block/dark_oak_fence_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakHangingSign() {
        return get("models/block/dark_oak_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakLeaves() {
        return get("models/block/dark_oak_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakLog() {
        return get("models/block/dark_oak_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakLogHorizontal() {
        return get("models/block/dark_oak_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakPlanks() {
        return get("models/block/dark_oak_planks.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakPressurePlate() {
        return get("models/block/dark_oak_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakPressurePlateDown() {
        return get("models/block/dark_oak_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakSapling() {
        return get("models/block/dark_oak_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakSign() {
        return get("models/block/dark_oak_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakSlab() {
        return get("models/block/dark_oak_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakSlabTop() {
        return get("models/block/dark_oak_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakStairs() {
        return get("models/block/dark_oak_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakStairsInner() {
        return get("models/block/dark_oak_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakStairsOuter() {
        return get("models/block/dark_oak_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakTrapdoorBottom() {
        return get("models/block/dark_oak_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakTrapdoorOpen() {
        return get("models/block/dark_oak_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakTrapdoorTop() {
        return get("models/block/dark_oak_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkOakWood() {
        return get("models/block/dark_oak_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkPrismarine() {
        return get("models/block/dark_prismarine.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkPrismarineSlab() {
        return get("models/block/dark_prismarine_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkPrismarineSlabTop() {
        return get("models/block/dark_prismarine_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkPrismarineStairs() {
        return get("models/block/dark_prismarine_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkPrismarineStairsInner() {
        return get("models/block/dark_prismarine_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockDarkPrismarineStairsOuter() {
        return get("models/block/dark_prismarine_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockDaylightDetector() {
        return get("models/block/daylight_detector.json");
    }

    @Override
    public @Nullable Resource<Model> blockDaylightDetectorInverted() {
        return get("models/block/daylight_detector_inverted.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadBrainCoral() {
        return get("models/block/dead_brain_coral.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadBrainCoralBlock() {
        return get("models/block/dead_brain_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadBrainCoralFan() {
        return get("models/block/dead_brain_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadBrainCoralWallFan() {
        return get("models/block/dead_brain_coral_wall_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadBubbleCoral() {
        return get("models/block/dead_bubble_coral.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadBubbleCoralBlock() {
        return get("models/block/dead_bubble_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadBubbleCoralFan() {
        return get("models/block/dead_bubble_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadBubbleCoralWallFan() {
        return get("models/block/dead_bubble_coral_wall_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadBush() {
        return get("models/block/dead_bush.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadFireCoral() {
        return get("models/block/dead_fire_coral.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadFireCoralBlock() {
        return get("models/block/dead_fire_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadFireCoralFan() {
        return get("models/block/dead_fire_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadFireCoralWallFan() {
        return get("models/block/dead_fire_coral_wall_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadHornCoral() {
        return get("models/block/dead_horn_coral.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadHornCoralBlock() {
        return get("models/block/dead_horn_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadHornCoralFan() {
        return get("models/block/dead_horn_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadHornCoralWallFan() {
        return get("models/block/dead_horn_coral_wall_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadSeaPickle() {
        return get("models/block/dead_sea_pickle.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadTubeCoral() {
        return get("models/block/dead_tube_coral.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadTubeCoralBlock() {
        return get("models/block/dead_tube_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadTubeCoralFan() {
        return get("models/block/dead_tube_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeadTubeCoralWallFan() {
        return get("models/block/dead_tube_coral_wall_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockDecoratedPot() {
        return get("models/block/decorated_pot.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslate() {
        return get("models/block/deepslate.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateBrickSlab() {
        return get("models/block/deepslate_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateBrickSlabTop() {
        return get("models/block/deepslate_brick_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateBrickStairs() {
        return get("models/block/deepslate_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateBrickStairsInner() {
        return get("models/block/deepslate_brick_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateBrickStairsOuter() {
        return get("models/block/deepslate_brick_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateBrickWallInventory() {
        return get("models/block/deepslate_brick_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateBrickWallPost() {
        return get("models/block/deepslate_brick_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateBrickWallSide() {
        return get("models/block/deepslate_brick_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateBrickWallSideTall() {
        return get("models/block/deepslate_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateBricks() {
        return get("models/block/deepslate_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateCoalOre() {
        return get("models/block/deepslate_coal_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateCopperOre() {
        return get("models/block/deepslate_copper_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateDiamondOre() {
        return get("models/block/deepslate_diamond_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateEmeraldOre() {
        return get("models/block/deepslate_emerald_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateGoldOre() {
        return get("models/block/deepslate_gold_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateIronOre() {
        return get("models/block/deepslate_iron_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateLapisOre() {
        return get("models/block/deepslate_lapis_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateMirrored() {
        return get("models/block/deepslate_mirrored.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateRedstoneOre() {
        return get("models/block/deepslate_redstone_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateTileSlab() {
        return get("models/block/deepslate_tile_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateTileSlabTop() {
        return get("models/block/deepslate_tile_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateTileStairs() {
        return get("models/block/deepslate_tile_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateTileStairsInner() {
        return get("models/block/deepslate_tile_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateTileStairsOuter() {
        return get("models/block/deepslate_tile_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateTileWallInventory() {
        return get("models/block/deepslate_tile_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateTileWallPost() {
        return get("models/block/deepslate_tile_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateTileWallSide() {
        return get("models/block/deepslate_tile_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateTileWallSideTall() {
        return get("models/block/deepslate_tile_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockDeepslateTiles() {
        return get("models/block/deepslate_tiles.json");
    }

    @Override
    public @Nullable Resource<Model> blockDetectorRail() {
        return get("models/block/detector_rail.json");
    }

    @Override
    public @Nullable Resource<Model> blockDetectorRailOn() {
        return get("models/block/detector_rail_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockDetectorRailOnRaisedNe() {
        return get("models/block/detector_rail_on_raised_ne.json");
    }

    @Override
    public @Nullable Resource<Model> blockDetectorRailOnRaisedSw() {
        return get("models/block/detector_rail_on_raised_sw.json");
    }

    @Override
    public @Nullable Resource<Model> blockDetectorRailRaisedNe() {
        return get("models/block/detector_rail_raised_ne.json");
    }

    @Override
    public @Nullable Resource<Model> blockDetectorRailRaisedSw() {
        return get("models/block/detector_rail_raised_sw.json");
    }

    @Override
    public @Nullable Resource<Model> blockDiamondBlock() {
        return get("models/block/diamond_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockDiamondOre() {
        return get("models/block/diamond_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockDiorite() {
        return get("models/block/diorite.json");
    }

    @Override
    public @Nullable Resource<Model> blockDioriteSlab() {
        return get("models/block/diorite_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockDioriteSlabTop() {
        return get("models/block/diorite_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockDioriteStairs() {
        return get("models/block/diorite_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockDioriteStairsInner() {
        return get("models/block/diorite_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockDioriteStairsOuter() {
        return get("models/block/diorite_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockDioriteWallInventory() {
        return get("models/block/diorite_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockDioriteWallPost() {
        return get("models/block/diorite_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockDioriteWallSide() {
        return get("models/block/diorite_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockDioriteWallSideTall() {
        return get("models/block/diorite_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockDirt() {
        return get("models/block/dirt.json");
    }

    @Override
    public @Nullable Resource<Model> blockDirtPath() {
        return get("models/block/dirt_path.json");
    }

    @Override
    public @Nullable Resource<Model> blockDispenser() {
        return get("models/block/dispenser.json");
    }

    @Override
    public @Nullable Resource<Model> blockDispenserVertical() {
        return get("models/block/dispenser_vertical.json");
    }

    @Override
    public @Nullable Resource<Model> blockDoorBottomLeft() {
        return get("models/block/door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockDoorBottomLeftOpen() {
        return get("models/block/door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockDoorBottomRight() {
        return get("models/block/door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockDoorBottomRightOpen() {
        return get("models/block/door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockDoorTopLeft() {
        return get("models/block/door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockDoorTopLeftOpen() {
        return get("models/block/door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockDoorTopRight() {
        return get("models/block/door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockDoorTopRightOpen() {
        return get("models/block/door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockDragonEgg() {
        return get("models/block/dragon_egg.json");
    }

    @Override
    public @Nullable Resource<Model> blockDriedKelpBlock() {
        return get("models/block/dried_kelp_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockDripstoneBlock() {
        return get("models/block/dripstone_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockDropper() {
        return get("models/block/dropper.json");
    }

    @Override
    public @Nullable Resource<Model> blockDropperVertical() {
        return get("models/block/dropper_vertical.json");
    }

    @Override
    public @Nullable Resource<Model> blockEmeraldBlock() {
        return get("models/block/emerald_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockEmeraldOre() {
        return get("models/block/emerald_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockEnchantingTable() {
        return get("models/block/enchanting_table.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndPortal() {
        return get("models/block/end_portal.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndPortalFrame() {
        return get("models/block/end_portal_frame.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndPortalFrameFilled() {
        return get("models/block/end_portal_frame_filled.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndRod() {
        return get("models/block/end_rod.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndStone() {
        return get("models/block/end_stone.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndStoneBrickSlab() {
        return get("models/block/end_stone_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndStoneBrickSlabTop() {
        return get("models/block/end_stone_brick_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndStoneBrickStairs() {
        return get("models/block/end_stone_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndStoneBrickStairsInner() {
        return get("models/block/end_stone_brick_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndStoneBrickStairsOuter() {
        return get("models/block/end_stone_brick_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndStoneBrickWallInventory() {
        return get("models/block/end_stone_brick_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndStoneBrickWallPost() {
        return get("models/block/end_stone_brick_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndStoneBrickWallSide() {
        return get("models/block/end_stone_brick_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndStoneBrickWallSideTall() {
        return get("models/block/end_stone_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockEndStoneBricks() {
        return get("models/block/end_stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockEnderChest() {
        return get("models/block/ender_chest.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedChiseledCopper() {
        return get("models/block/exposed_chiseled_copper.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopper() {
        return get("models/block/exposed_copper.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperBulb() {
        return get("models/block/exposed_copper_bulb.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperBulbLit() {
        return get("models/block/exposed_copper_bulb_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperBulbLitPowered() {
        return get("models/block/exposed_copper_bulb_lit_powered.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperBulbPowered() {
        return get("models/block/exposed_copper_bulb_powered.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperDoorBottomLeft() {
        return get("models/block/exposed_copper_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperDoorBottomLeftOpen() {
        return get("models/block/exposed_copper_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperDoorBottomRight() {
        return get("models/block/exposed_copper_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperDoorBottomRightOpen() {
        return get("models/block/exposed_copper_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperDoorTopLeft() {
        return get("models/block/exposed_copper_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperDoorTopLeftOpen() {
        return get("models/block/exposed_copper_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperDoorTopRight() {
        return get("models/block/exposed_copper_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperDoorTopRightOpen() {
        return get("models/block/exposed_copper_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperGrate() {
        return get("models/block/exposed_copper_grate.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperTrapdoorBottom() {
        return get("models/block/exposed_copper_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperTrapdoorOpen() {
        return get("models/block/exposed_copper_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCopperTrapdoorTop() {
        return get("models/block/exposed_copper_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCutCopper() {
        return get("models/block/exposed_cut_copper.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCutCopperSlab() {
        return get("models/block/exposed_cut_copper_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCutCopperSlabTop() {
        return get("models/block/exposed_cut_copper_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCutCopperStairs() {
        return get("models/block/exposed_cut_copper_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCutCopperStairsInner() {
        return get("models/block/exposed_cut_copper_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockExposedCutCopperStairsOuter() {
        return get("models/block/exposed_cut_copper_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockFarmland() {
        return get("models/block/farmland.json");
    }

    @Override
    public @Nullable Resource<Model> blockFarmlandMoist() {
        return get("models/block/farmland_moist.json");
    }

    @Override
    public @Nullable Resource<Model> blockFenceInventory() {
        return get("models/block/fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockFencePost() {
        return get("models/block/fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockFenceSide() {
        return get("models/block/fence_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockFern() {
        return get("models/block/fern.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireCoral() {
        return get("models/block/fire_coral.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireCoralBlock() {
        return get("models/block/fire_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireCoralFan() {
        return get("models/block/fire_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireCoralWallFan() {
        return get("models/block/fire_coral_wall_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireFloor0() {
        return get("models/block/fire_floor0.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireFloor1() {
        return get("models/block/fire_floor1.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireSide0() {
        return get("models/block/fire_side0.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireSide1() {
        return get("models/block/fire_side1.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireSideAlt0() {
        return get("models/block/fire_side_alt0.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireSideAlt1() {
        return get("models/block/fire_side_alt1.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireUp0() {
        return get("models/block/fire_up0.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireUp1() {
        return get("models/block/fire_up1.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireUpAlt0() {
        return get("models/block/fire_up_alt0.json");
    }

    @Override
    public @Nullable Resource<Model> blockFireUpAlt1() {
        return get("models/block/fire_up_alt1.json");
    }

    @Override
    public @Nullable Resource<Model> blockFletchingTable() {
        return get("models/block/fletching_table.json");
    }

    @Override
    public @Nullable Resource<Model> blockFlowerPot() {
        return get("models/block/flower_pot.json");
    }

    @Override
    public @Nullable Resource<Model> blockFlowerPotCross() {
        return get("models/block/flower_pot_cross.json");
    }

    @Override
    public @Nullable Resource<Model> blockFlowerbed1() {
        return get("models/block/flowerbed_1.json");
    }

    @Override
    public @Nullable Resource<Model> blockFlowerbed2() {
        return get("models/block/flowerbed_2.json");
    }

    @Override
    public @Nullable Resource<Model> blockFlowerbed3() {
        return get("models/block/flowerbed_3.json");
    }

    @Override
    public @Nullable Resource<Model> blockFlowerbed4() {
        return get("models/block/flowerbed_4.json");
    }

    @Override
    public @Nullable Resource<Model> blockFloweringAzalea() {
        return get("models/block/flowering_azalea.json");
    }

    @Override
    public @Nullable Resource<Model> blockFloweringAzaleaLeaves() {
        return get("models/block/flowering_azalea_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> blockFourDeadSeaPickles() {
        return get("models/block/four_dead_sea_pickles.json");
    }

    @Override
    public @Nullable Resource<Model> blockFourSeaPickles() {
        return get("models/block/four_sea_pickles.json");
    }

    @Override
    public @Nullable Resource<Model> blockFourSlightlyCrackedTurtleEggs() {
        return get("models/block/four_slightly_cracked_turtle_eggs.json");
    }

    @Override
    public @Nullable Resource<Model> blockFourTurtleEggs() {
        return get("models/block/four_turtle_eggs.json");
    }

    @Override
    public @Nullable Resource<Model> blockFourVeryCrackedTurtleEggs() {
        return get("models/block/four_very_cracked_turtle_eggs.json");
    }

    @Override
    public @Nullable Resource<Model> blockFrogspawn() {
        return get("models/block/frogspawn.json");
    }

    @Override
    public @Nullable Resource<Model> blockFrostedIce0() {
        return get("models/block/frosted_ice_0.json");
    }

    @Override
    public @Nullable Resource<Model> blockFrostedIce1() {
        return get("models/block/frosted_ice_1.json");
    }

    @Override
    public @Nullable Resource<Model> blockFrostedIce2() {
        return get("models/block/frosted_ice_2.json");
    }

    @Override
    public @Nullable Resource<Model> blockFrostedIce3() {
        return get("models/block/frosted_ice_3.json");
    }

    @Override
    public @Nullable Resource<Model> blockFurnace() {
        return get("models/block/furnace.json");
    }

    @Override
    public @Nullable Resource<Model> blockFurnaceOn() {
        return get("models/block/furnace_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockGildedBlackstone() {
        return get("models/block/gilded_blackstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockGlass() {
        return get("models/block/glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockGlassPaneNoside() {
        return get("models/block/glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockGlassPaneNosideAlt() {
        return get("models/block/glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockGlassPanePost() {
        return get("models/block/glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockGlassPaneSide() {
        return get("models/block/glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockGlassPaneSideAlt() {
        return get("models/block/glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockGlowItemFrame() {
        return get("models/block/glow_item_frame.json");
    }

    @Override
    public @Nullable Resource<Model> blockGlowItemFrameMap() {
        return get("models/block/glow_item_frame_map.json");
    }

    @Override
    public @Nullable Resource<Model> blockGlowLichen() {
        return get("models/block/glow_lichen.json");
    }

    @Override
    public @Nullable Resource<Model> blockGlowstone() {
        return get("models/block/glowstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockGoldBlock() {
        return get("models/block/gold_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockGoldOre() {
        return get("models/block/gold_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockGranite() {
        return get("models/block/granite.json");
    }

    @Override
    public @Nullable Resource<Model> blockGraniteSlab() {
        return get("models/block/granite_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockGraniteSlabTop() {
        return get("models/block/granite_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockGraniteStairs() {
        return get("models/block/granite_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockGraniteStairsInner() {
        return get("models/block/granite_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockGraniteStairsOuter() {
        return get("models/block/granite_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockGraniteWallInventory() {
        return get("models/block/granite_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockGraniteWallPost() {
        return get("models/block/granite_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockGraniteWallSide() {
        return get("models/block/granite_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockGraniteWallSideTall() {
        return get("models/block/granite_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrassBlock() {
        return get("models/block/grass_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrassBlockSnow() {
        return get("models/block/grass_block_snow.json");
    }

    @Override
    public @Nullable Resource<Model> blockGravel() {
        return get("models/block/gravel.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayCandleCake() {
        return get("models/block/gray_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayCandleCakeLit() {
        return get("models/block/gray_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayCandleFourCandles() {
        return get("models/block/gray_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayCandleFourCandlesLit() {
        return get("models/block/gray_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayCandleOneCandle() {
        return get("models/block/gray_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayCandleOneCandleLit() {
        return get("models/block/gray_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayCandleThreeCandles() {
        return get("models/block/gray_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayCandleThreeCandlesLit() {
        return get("models/block/gray_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayCandleTwoCandles() {
        return get("models/block/gray_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayCandleTwoCandlesLit() {
        return get("models/block/gray_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayCarpet() {
        return get("models/block/gray_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayConcrete() {
        return get("models/block/gray_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayConcretePowder() {
        return get("models/block/gray_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayGlazedTerracotta() {
        return get("models/block/gray_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayShulkerBox() {
        return get("models/block/gray_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayStainedGlass() {
        return get("models/block/gray_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayStainedGlassPaneNoside() {
        return get("models/block/gray_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayStainedGlassPaneNosideAlt() {
        return get("models/block/gray_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayStainedGlassPanePost() {
        return get("models/block/gray_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayStainedGlassPaneSide() {
        return get("models/block/gray_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayStainedGlassPaneSideAlt() {
        return get("models/block/gray_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayTerracotta() {
        return get("models/block/gray_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrayWool() {
        return get("models/block/gray_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenCandleCake() {
        return get("models/block/green_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenCandleCakeLit() {
        return get("models/block/green_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenCandleFourCandles() {
        return get("models/block/green_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenCandleFourCandlesLit() {
        return get("models/block/green_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenCandleOneCandle() {
        return get("models/block/green_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenCandleOneCandleLit() {
        return get("models/block/green_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenCandleThreeCandles() {
        return get("models/block/green_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenCandleThreeCandlesLit() {
        return get("models/block/green_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenCandleTwoCandles() {
        return get("models/block/green_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenCandleTwoCandlesLit() {
        return get("models/block/green_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenCarpet() {
        return get("models/block/green_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenConcrete() {
        return get("models/block/green_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenConcretePowder() {
        return get("models/block/green_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenGlazedTerracotta() {
        return get("models/block/green_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenShulkerBox() {
        return get("models/block/green_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenStainedGlass() {
        return get("models/block/green_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenStainedGlassPaneNoside() {
        return get("models/block/green_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenStainedGlassPaneNosideAlt() {
        return get("models/block/green_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenStainedGlassPanePost() {
        return get("models/block/green_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenStainedGlassPaneSide() {
        return get("models/block/green_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenStainedGlassPaneSideAlt() {
        return get("models/block/green_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenTerracotta() {
        return get("models/block/green_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockGreenWool() {
        return get("models/block/green_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockGrindstone() {
        return get("models/block/grindstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockHangingRoots() {
        return get("models/block/hanging_roots.json");
    }

    @Override
    public @Nullable Resource<Model> blockHayBlock() {
        return get("models/block/hay_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockHayBlockHorizontal() {
        return get("models/block/hay_block_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockHeavyCore() {
        return get("models/block/heavy_core.json");
    }

    @Override
    public @Nullable Resource<Model> blockHeavyWeightedPressurePlate() {
        return get("models/block/heavy_weighted_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockHeavyWeightedPressurePlateDown() {
        return get("models/block/heavy_weighted_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockHoneyBlock() {
        return get("models/block/honey_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockHoneycombBlock() {
        return get("models/block/honeycomb_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockHopper() {
        return get("models/block/hopper.json");
    }

    @Override
    public @Nullable Resource<Model> blockHopperSide() {
        return get("models/block/hopper_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockHornCoral() {
        return get("models/block/horn_coral.json");
    }

    @Override
    public @Nullable Resource<Model> blockHornCoralBlock() {
        return get("models/block/horn_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockHornCoralFan() {
        return get("models/block/horn_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockHornCoralWallFan() {
        return get("models/block/horn_coral_wall_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockIce() {
        return get("models/block/ice.json");
    }

    @Override
    public @Nullable Resource<Model> blockInnerStairs() {
        return get("models/block/inner_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronBarsCap() {
        return get("models/block/iron_bars_cap.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronBarsCapAlt() {
        return get("models/block/iron_bars_cap_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronBarsPost() {
        return get("models/block/iron_bars_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronBarsPostEnds() {
        return get("models/block/iron_bars_post_ends.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronBarsSide() {
        return get("models/block/iron_bars_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronBarsSideAlt() {
        return get("models/block/iron_bars_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronBlock() {
        return get("models/block/iron_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronDoorBottomLeft() {
        return get("models/block/iron_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronDoorBottomLeftOpen() {
        return get("models/block/iron_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronDoorBottomRight() {
        return get("models/block/iron_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronDoorBottomRightOpen() {
        return get("models/block/iron_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronDoorTopLeft() {
        return get("models/block/iron_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronDoorTopLeftOpen() {
        return get("models/block/iron_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronDoorTopRight() {
        return get("models/block/iron_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronDoorTopRightOpen() {
        return get("models/block/iron_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronOre() {
        return get("models/block/iron_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronTrapdoorBottom() {
        return get("models/block/iron_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronTrapdoorOpen() {
        return get("models/block/iron_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockIronTrapdoorTop() {
        return get("models/block/iron_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockItemFrame() {
        return get("models/block/item_frame.json");
    }

    @Override
    public @Nullable Resource<Model> blockItemFrameMap() {
        return get("models/block/item_frame_map.json");
    }

    @Override
    public @Nullable Resource<Model> blockJackOLantern() {
        return get("models/block/jack_o_lantern.json");
    }

    @Override
    public @Nullable Resource<Model> blockJigsaw() {
        return get("models/block/jigsaw.json");
    }

    @Override
    public @Nullable Resource<Model> blockJukebox() {
        return get("models/block/jukebox.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleButton() {
        return get("models/block/jungle_button.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleButtonInventory() {
        return get("models/block/jungle_button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleButtonPressed() {
        return get("models/block/jungle_button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleDoorBottomLeft() {
        return get("models/block/jungle_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleDoorBottomLeftOpen() {
        return get("models/block/jungle_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleDoorBottomRight() {
        return get("models/block/jungle_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleDoorBottomRightOpen() {
        return get("models/block/jungle_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleDoorTopLeft() {
        return get("models/block/jungle_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleDoorTopLeftOpen() {
        return get("models/block/jungle_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleDoorTopRight() {
        return get("models/block/jungle_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleDoorTopRightOpen() {
        return get("models/block/jungle_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleFenceGate() {
        return get("models/block/jungle_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleFenceGateOpen() {
        return get("models/block/jungle_fence_gate_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleFenceGateWall() {
        return get("models/block/jungle_fence_gate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleFenceGateWallOpen() {
        return get("models/block/jungle_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleFenceInventory() {
        return get("models/block/jungle_fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleFencePost() {
        return get("models/block/jungle_fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleFenceSide() {
        return get("models/block/jungle_fence_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleHangingSign() {
        return get("models/block/jungle_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleLeaves() {
        return get("models/block/jungle_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleLog() {
        return get("models/block/jungle_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleLogHorizontal() {
        return get("models/block/jungle_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockJunglePlanks() {
        return get("models/block/jungle_planks.json");
    }

    @Override
    public @Nullable Resource<Model> blockJunglePressurePlate() {
        return get("models/block/jungle_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockJunglePressurePlateDown() {
        return get("models/block/jungle_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleSapling() {
        return get("models/block/jungle_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleSign() {
        return get("models/block/jungle_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleSlab() {
        return get("models/block/jungle_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleSlabTop() {
        return get("models/block/jungle_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleStairs() {
        return get("models/block/jungle_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleStairsInner() {
        return get("models/block/jungle_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleStairsOuter() {
        return get("models/block/jungle_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleTrapdoorBottom() {
        return get("models/block/jungle_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleTrapdoorOpen() {
        return get("models/block/jungle_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleTrapdoorTop() {
        return get("models/block/jungle_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockJungleWood() {
        return get("models/block/jungle_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockKelp() {
        return get("models/block/kelp.json");
    }

    @Override
    public @Nullable Resource<Model> blockKelpPlant() {
        return get("models/block/kelp_plant.json");
    }

    @Override
    public @Nullable Resource<Model> blockLadder() {
        return get("models/block/ladder.json");
    }

    @Override
    public @Nullable Resource<Model> blockLantern() {
        return get("models/block/lantern.json");
    }

    @Override
    public @Nullable Resource<Model> blockLanternHanging() {
        return get("models/block/lantern_hanging.json");
    }

    @Override
    public @Nullable Resource<Model> blockLapisBlock() {
        return get("models/block/lapis_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockLapisOre() {
        return get("models/block/lapis_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockLargeAmethystBud() {
        return get("models/block/large_amethyst_bud.json");
    }

    @Override
    public @Nullable Resource<Model> blockLargeFernBottom() {
        return get("models/block/large_fern_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockLargeFernTop() {
        return get("models/block/large_fern_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockLava() {
        return get("models/block/lava.json");
    }

    @Override
    public @Nullable Resource<Model> blockLavaCauldron() {
        return get("models/block/lava_cauldron.json");
    }

    @Override
    public @Nullable Resource<Model> blockLeaves() {
        return get("models/block/leaves.json");
    }

    @Override
    public @Nullable Resource<Model> blockLectern() {
        return get("models/block/lectern.json");
    }

    @Override
    public @Nullable Resource<Model> blockLever() {
        return get("models/block/lever.json");
    }

    @Override
    public @Nullable Resource<Model> blockLeverOn() {
        return get("models/block/lever_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight00() {
        return get("models/block/light_00.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight01() {
        return get("models/block/light_01.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight02() {
        return get("models/block/light_02.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight03() {
        return get("models/block/light_03.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight04() {
        return get("models/block/light_04.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight05() {
        return get("models/block/light_05.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight06() {
        return get("models/block/light_06.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight07() {
        return get("models/block/light_07.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight08() {
        return get("models/block/light_08.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight09() {
        return get("models/block/light_09.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight10() {
        return get("models/block/light_10.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight11() {
        return get("models/block/light_11.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight12() {
        return get("models/block/light_12.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight13() {
        return get("models/block/light_13.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight14() {
        return get("models/block/light_14.json");
    }

    @Override
    public @Nullable Resource<Model> blockLight15() {
        return get("models/block/light_15.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueCandleCake() {
        return get("models/block/light_blue_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueCandleCakeLit() {
        return get("models/block/light_blue_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueCandleFourCandles() {
        return get("models/block/light_blue_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueCandleFourCandlesLit() {
        return get("models/block/light_blue_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueCandleOneCandle() {
        return get("models/block/light_blue_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueCandleOneCandleLit() {
        return get("models/block/light_blue_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueCandleThreeCandles() {
        return get("models/block/light_blue_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueCandleThreeCandlesLit() {
        return get("models/block/light_blue_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueCandleTwoCandles() {
        return get("models/block/light_blue_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueCandleTwoCandlesLit() {
        return get("models/block/light_blue_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueCarpet() {
        return get("models/block/light_blue_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueConcrete() {
        return get("models/block/light_blue_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueConcretePowder() {
        return get("models/block/light_blue_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueGlazedTerracotta() {
        return get("models/block/light_blue_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueShulkerBox() {
        return get("models/block/light_blue_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueStainedGlass() {
        return get("models/block/light_blue_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueStainedGlassPaneNoside() {
        return get("models/block/light_blue_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueStainedGlassPaneNosideAlt() {
        return get("models/block/light_blue_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueStainedGlassPanePost() {
        return get("models/block/light_blue_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueStainedGlassPaneSide() {
        return get("models/block/light_blue_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueStainedGlassPaneSideAlt() {
        return get("models/block/light_blue_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueTerracotta() {
        return get("models/block/light_blue_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightBlueWool() {
        return get("models/block/light_blue_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayCandleCake() {
        return get("models/block/light_gray_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayCandleCakeLit() {
        return get("models/block/light_gray_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayCandleFourCandles() {
        return get("models/block/light_gray_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayCandleFourCandlesLit() {
        return get("models/block/light_gray_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayCandleOneCandle() {
        return get("models/block/light_gray_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayCandleOneCandleLit() {
        return get("models/block/light_gray_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayCandleThreeCandles() {
        return get("models/block/light_gray_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayCandleThreeCandlesLit() {
        return get("models/block/light_gray_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayCandleTwoCandles() {
        return get("models/block/light_gray_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayCandleTwoCandlesLit() {
        return get("models/block/light_gray_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayCarpet() {
        return get("models/block/light_gray_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayConcrete() {
        return get("models/block/light_gray_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayConcretePowder() {
        return get("models/block/light_gray_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayGlazedTerracotta() {
        return get("models/block/light_gray_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayShulkerBox() {
        return get("models/block/light_gray_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayStainedGlass() {
        return get("models/block/light_gray_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayStainedGlassPaneNoside() {
        return get("models/block/light_gray_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayStainedGlassPaneNosideAlt() {
        return get("models/block/light_gray_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayStainedGlassPanePost() {
        return get("models/block/light_gray_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayStainedGlassPaneSide() {
        return get("models/block/light_gray_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayStainedGlassPaneSideAlt() {
        return get("models/block/light_gray_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayTerracotta() {
        return get("models/block/light_gray_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightGrayWool() {
        return get("models/block/light_gray_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightWeightedPressurePlate() {
        return get("models/block/light_weighted_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightWeightedPressurePlateDown() {
        return get("models/block/light_weighted_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightningRod() {
        return get("models/block/lightning_rod.json");
    }

    @Override
    public @Nullable Resource<Model> blockLightningRodOn() {
        return get("models/block/lightning_rod_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockLilacBottom() {
        return get("models/block/lilac_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockLilacTop() {
        return get("models/block/lilac_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockLilyOfTheValley() {
        return get("models/block/lily_of_the_valley.json");
    }

    @Override
    public @Nullable Resource<Model> blockLilyPad() {
        return get("models/block/lily_pad.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeCandleCake() {
        return get("models/block/lime_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeCandleCakeLit() {
        return get("models/block/lime_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeCandleFourCandles() {
        return get("models/block/lime_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeCandleFourCandlesLit() {
        return get("models/block/lime_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeCandleOneCandle() {
        return get("models/block/lime_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeCandleOneCandleLit() {
        return get("models/block/lime_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeCandleThreeCandles() {
        return get("models/block/lime_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeCandleThreeCandlesLit() {
        return get("models/block/lime_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeCandleTwoCandles() {
        return get("models/block/lime_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeCandleTwoCandlesLit() {
        return get("models/block/lime_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeCarpet() {
        return get("models/block/lime_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeConcrete() {
        return get("models/block/lime_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeConcretePowder() {
        return get("models/block/lime_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeGlazedTerracotta() {
        return get("models/block/lime_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeShulkerBox() {
        return get("models/block/lime_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeStainedGlass() {
        return get("models/block/lime_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeStainedGlassPaneNoside() {
        return get("models/block/lime_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeStainedGlassPaneNosideAlt() {
        return get("models/block/lime_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeStainedGlassPanePost() {
        return get("models/block/lime_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeStainedGlassPaneSide() {
        return get("models/block/lime_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeStainedGlassPaneSideAlt() {
        return get("models/block/lime_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeTerracotta() {
        return get("models/block/lime_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockLimeWool() {
        return get("models/block/lime_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockLodestone() {
        return get("models/block/lodestone.json");
    }

    @Override
    public @Nullable Resource<Model> blockLoom() {
        return get("models/block/loom.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaCandleCake() {
        return get("models/block/magenta_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaCandleCakeLit() {
        return get("models/block/magenta_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaCandleFourCandles() {
        return get("models/block/magenta_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaCandleFourCandlesLit() {
        return get("models/block/magenta_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaCandleOneCandle() {
        return get("models/block/magenta_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaCandleOneCandleLit() {
        return get("models/block/magenta_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaCandleThreeCandles() {
        return get("models/block/magenta_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaCandleThreeCandlesLit() {
        return get("models/block/magenta_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaCandleTwoCandles() {
        return get("models/block/magenta_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaCandleTwoCandlesLit() {
        return get("models/block/magenta_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaCarpet() {
        return get("models/block/magenta_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaConcrete() {
        return get("models/block/magenta_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaConcretePowder() {
        return get("models/block/magenta_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaGlazedTerracotta() {
        return get("models/block/magenta_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaShulkerBox() {
        return get("models/block/magenta_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaStainedGlass() {
        return get("models/block/magenta_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaStainedGlassPaneNoside() {
        return get("models/block/magenta_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaStainedGlassPaneNosideAlt() {
        return get("models/block/magenta_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaStainedGlassPanePost() {
        return get("models/block/magenta_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaStainedGlassPaneSide() {
        return get("models/block/magenta_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaStainedGlassPaneSideAlt() {
        return get("models/block/magenta_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaTerracotta() {
        return get("models/block/magenta_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagentaWool() {
        return get("models/block/magenta_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockMagmaBlock() {
        return get("models/block/magma_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveButton() {
        return get("models/block/mangrove_button.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveButtonInventory() {
        return get("models/block/mangrove_button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveButtonPressed() {
        return get("models/block/mangrove_button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveDoorBottomLeft() {
        return get("models/block/mangrove_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveDoorBottomLeftOpen() {
        return get("models/block/mangrove_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveDoorBottomRight() {
        return get("models/block/mangrove_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveDoorBottomRightOpen() {
        return get("models/block/mangrove_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveDoorTopLeft() {
        return get("models/block/mangrove_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveDoorTopLeftOpen() {
        return get("models/block/mangrove_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveDoorTopRight() {
        return get("models/block/mangrove_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveDoorTopRightOpen() {
        return get("models/block/mangrove_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveFenceGate() {
        return get("models/block/mangrove_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveFenceGateOpen() {
        return get("models/block/mangrove_fence_gate_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveFenceGateWall() {
        return get("models/block/mangrove_fence_gate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveFenceGateWallOpen() {
        return get("models/block/mangrove_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveFenceInventory() {
        return get("models/block/mangrove_fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveFencePost() {
        return get("models/block/mangrove_fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveFenceSide() {
        return get("models/block/mangrove_fence_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveHangingSign() {
        return get("models/block/mangrove_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveLeaves() {
        return get("models/block/mangrove_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveLog() {
        return get("models/block/mangrove_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveLogHorizontal() {
        return get("models/block/mangrove_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangrovePlanks() {
        return get("models/block/mangrove_planks.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangrovePressurePlate() {
        return get("models/block/mangrove_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangrovePressurePlateDown() {
        return get("models/block/mangrove_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangrovePropagule() {
        return get("models/block/mangrove_propagule.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangrovePropaguleHanging0() {
        return get("models/block/mangrove_propagule_hanging_0.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangrovePropaguleHanging1() {
        return get("models/block/mangrove_propagule_hanging_1.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangrovePropaguleHanging2() {
        return get("models/block/mangrove_propagule_hanging_2.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangrovePropaguleHanging3() {
        return get("models/block/mangrove_propagule_hanging_3.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangrovePropaguleHanging4() {
        return get("models/block/mangrove_propagule_hanging_4.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveRoots() {
        return get("models/block/mangrove_roots.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveSign() {
        return get("models/block/mangrove_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveSlab() {
        return get("models/block/mangrove_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveSlabTop() {
        return get("models/block/mangrove_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveStairs() {
        return get("models/block/mangrove_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveStairsInner() {
        return get("models/block/mangrove_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveStairsOuter() {
        return get("models/block/mangrove_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveTrapdoorBottom() {
        return get("models/block/mangrove_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveTrapdoorOpen() {
        return get("models/block/mangrove_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveTrapdoorTop() {
        return get("models/block/mangrove_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockMangroveWood() {
        return get("models/block/mangrove_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockMediumAmethystBud() {
        return get("models/block/medium_amethyst_bud.json");
    }

    @Override
    public @Nullable Resource<Model> blockMelon() {
        return get("models/block/melon.json");
    }

    @Override
    public @Nullable Resource<Model> blockMelonStemStage0() {
        return get("models/block/melon_stem_stage0.json");
    }

    @Override
    public @Nullable Resource<Model> blockMelonStemStage1() {
        return get("models/block/melon_stem_stage1.json");
    }

    @Override
    public @Nullable Resource<Model> blockMelonStemStage2() {
        return get("models/block/melon_stem_stage2.json");
    }

    @Override
    public @Nullable Resource<Model> blockMelonStemStage3() {
        return get("models/block/melon_stem_stage3.json");
    }

    @Override
    public @Nullable Resource<Model> blockMelonStemStage4() {
        return get("models/block/melon_stem_stage4.json");
    }

    @Override
    public @Nullable Resource<Model> blockMelonStemStage5() {
        return get("models/block/melon_stem_stage5.json");
    }

    @Override
    public @Nullable Resource<Model> blockMelonStemStage6() {
        return get("models/block/melon_stem_stage6.json");
    }

    @Override
    public @Nullable Resource<Model> blockMelonStemStage7() {
        return get("models/block/melon_stem_stage7.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossBlock() {
        return get("models/block/moss_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossCarpet() {
        return get("models/block/moss_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyCobblestone() {
        return get("models/block/mossy_cobblestone.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyCobblestoneSlab() {
        return get("models/block/mossy_cobblestone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyCobblestoneSlabTop() {
        return get("models/block/mossy_cobblestone_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyCobblestoneStairs() {
        return get("models/block/mossy_cobblestone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyCobblestoneStairsInner() {
        return get("models/block/mossy_cobblestone_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyCobblestoneStairsOuter() {
        return get("models/block/mossy_cobblestone_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyCobblestoneWallInventory() {
        return get("models/block/mossy_cobblestone_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyCobblestoneWallPost() {
        return get("models/block/mossy_cobblestone_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyCobblestoneWallSide() {
        return get("models/block/mossy_cobblestone_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyCobblestoneWallSideTall() {
        return get("models/block/mossy_cobblestone_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyStoneBrickSlab() {
        return get("models/block/mossy_stone_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyStoneBrickSlabTop() {
        return get("models/block/mossy_stone_brick_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyStoneBrickStairs() {
        return get("models/block/mossy_stone_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyStoneBrickStairsInner() {
        return get("models/block/mossy_stone_brick_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyStoneBrickStairsOuter() {
        return get("models/block/mossy_stone_brick_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyStoneBrickWallInventory() {
        return get("models/block/mossy_stone_brick_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyStoneBrickWallPost() {
        return get("models/block/mossy_stone_brick_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyStoneBrickWallSide() {
        return get("models/block/mossy_stone_brick_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyStoneBrickWallSideTall() {
        return get("models/block/mossy_stone_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockMossyStoneBricks() {
        return get("models/block/mossy_stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockMovingPiston() {
        return get("models/block/moving_piston.json");
    }

    @Override
    public @Nullable Resource<Model> blockMud() {
        return get("models/block/mud.json");
    }

    @Override
    public @Nullable Resource<Model> blockMudBrickSlab() {
        return get("models/block/mud_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockMudBrickSlabTop() {
        return get("models/block/mud_brick_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockMudBrickStairs() {
        return get("models/block/mud_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockMudBrickStairsInner() {
        return get("models/block/mud_brick_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockMudBrickStairsOuter() {
        return get("models/block/mud_brick_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockMudBrickWallInventory() {
        return get("models/block/mud_brick_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockMudBrickWallPost() {
        return get("models/block/mud_brick_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockMudBrickWallSide() {
        return get("models/block/mud_brick_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockMudBrickWallSideTall() {
        return get("models/block/mud_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockMudBricks() {
        return get("models/block/mud_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockMudBricksNorthWestMirrored() {
        return get("models/block/mud_bricks_north_west_mirrored.json");
    }

    @Override
    public @Nullable Resource<Model> blockMuddyMangroveRoots() {
        return get("models/block/muddy_mangrove_roots.json");
    }

    @Override
    public @Nullable Resource<Model> blockMushroomBlockInside() {
        return get("models/block/mushroom_block_inside.json");
    }

    @Override
    public @Nullable Resource<Model> blockMushroomStem() {
        return get("models/block/mushroom_stem.json");
    }

    @Override
    public @Nullable Resource<Model> blockMushroomStemInventory() {
        return get("models/block/mushroom_stem_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockMycelium() {
        return get("models/block/mycelium.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherBrickFenceInventory() {
        return get("models/block/nether_brick_fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherBrickFencePost() {
        return get("models/block/nether_brick_fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherBrickFenceSide() {
        return get("models/block/nether_brick_fence_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherBrickSlab() {
        return get("models/block/nether_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherBrickSlabTop() {
        return get("models/block/nether_brick_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherBrickStairs() {
        return get("models/block/nether_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherBrickStairsInner() {
        return get("models/block/nether_brick_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherBrickStairsOuter() {
        return get("models/block/nether_brick_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherBrickWallInventory() {
        return get("models/block/nether_brick_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherBrickWallPost() {
        return get("models/block/nether_brick_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherBrickWallSide() {
        return get("models/block/nether_brick_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherBrickWallSideTall() {
        return get("models/block/nether_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherBricks() {
        return get("models/block/nether_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherGoldOre() {
        return get("models/block/nether_gold_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherPortalEw() {
        return get("models/block/nether_portal_ew.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherPortalNs() {
        return get("models/block/nether_portal_ns.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherQuartzOre() {
        return get("models/block/nether_quartz_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherSprouts() {
        return get("models/block/nether_sprouts.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherWartBlock() {
        return get("models/block/nether_wart_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherWartStage0() {
        return get("models/block/nether_wart_stage0.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherWartStage1() {
        return get("models/block/nether_wart_stage1.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherWartStage2() {
        return get("models/block/nether_wart_stage2.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetheriteBlock() {
        return get("models/block/netherite_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockNetherrack() {
        return get("models/block/netherrack.json");
    }

    @Override
    public @Nullable Resource<Model> blockNoteBlock() {
        return get("models/block/note_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakButton() {
        return get("models/block/oak_button.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakButtonInventory() {
        return get("models/block/oak_button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakButtonPressed() {
        return get("models/block/oak_button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakDoorBottomLeft() {
        return get("models/block/oak_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakDoorBottomLeftOpen() {
        return get("models/block/oak_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakDoorBottomRight() {
        return get("models/block/oak_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakDoorBottomRightOpen() {
        return get("models/block/oak_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakDoorTopLeft() {
        return get("models/block/oak_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakDoorTopLeftOpen() {
        return get("models/block/oak_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakDoorTopRight() {
        return get("models/block/oak_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakDoorTopRightOpen() {
        return get("models/block/oak_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakFenceGate() {
        return get("models/block/oak_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakFenceGateOpen() {
        return get("models/block/oak_fence_gate_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakFenceGateWall() {
        return get("models/block/oak_fence_gate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakFenceGateWallOpen() {
        return get("models/block/oak_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakFenceInventory() {
        return get("models/block/oak_fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakFencePost() {
        return get("models/block/oak_fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakFenceSide() {
        return get("models/block/oak_fence_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakHangingSign() {
        return get("models/block/oak_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakLeaves() {
        return get("models/block/oak_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakLog() {
        return get("models/block/oak_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakLogHorizontal() {
        return get("models/block/oak_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakPlanks() {
        return get("models/block/oak_planks.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakPressurePlate() {
        return get("models/block/oak_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakPressurePlateDown() {
        return get("models/block/oak_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakSapling() {
        return get("models/block/oak_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakSign() {
        return get("models/block/oak_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakSlab() {
        return get("models/block/oak_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakSlabTop() {
        return get("models/block/oak_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakStairs() {
        return get("models/block/oak_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakStairsInner() {
        return get("models/block/oak_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakStairsOuter() {
        return get("models/block/oak_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakTrapdoorBottom() {
        return get("models/block/oak_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakTrapdoorOpen() {
        return get("models/block/oak_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakTrapdoorTop() {
        return get("models/block/oak_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockOakWood() {
        return get("models/block/oak_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockObserver() {
        return get("models/block/observer.json");
    }

    @Override
    public @Nullable Resource<Model> blockObserverOn() {
        return get("models/block/observer_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockObsidian() {
        return get("models/block/obsidian.json");
    }

    @Override
    public @Nullable Resource<Model> blockOchreFroglight() {
        return get("models/block/ochre_froglight.json");
    }

    @Override
    public @Nullable Resource<Model> blockOchreFroglightHorizontal() {
        return get("models/block/ochre_froglight_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeCandleCake() {
        return get("models/block/orange_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeCandleCakeLit() {
        return get("models/block/orange_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeCandleFourCandles() {
        return get("models/block/orange_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeCandleFourCandlesLit() {
        return get("models/block/orange_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeCandleOneCandle() {
        return get("models/block/orange_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeCandleOneCandleLit() {
        return get("models/block/orange_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeCandleThreeCandles() {
        return get("models/block/orange_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeCandleThreeCandlesLit() {
        return get("models/block/orange_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeCandleTwoCandles() {
        return get("models/block/orange_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeCandleTwoCandlesLit() {
        return get("models/block/orange_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeCarpet() {
        return get("models/block/orange_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeConcrete() {
        return get("models/block/orange_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeConcretePowder() {
        return get("models/block/orange_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeGlazedTerracotta() {
        return get("models/block/orange_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeShulkerBox() {
        return get("models/block/orange_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeStainedGlass() {
        return get("models/block/orange_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeStainedGlassPaneNoside() {
        return get("models/block/orange_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeStainedGlassPaneNosideAlt() {
        return get("models/block/orange_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeStainedGlassPanePost() {
        return get("models/block/orange_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeStainedGlassPaneSide() {
        return get("models/block/orange_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeStainedGlassPaneSideAlt() {
        return get("models/block/orange_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeTerracotta() {
        return get("models/block/orange_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeTulip() {
        return get("models/block/orange_tulip.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrangeWool() {
        return get("models/block/orange_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrientable() {
        return get("models/block/orientable.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrientableVertical() {
        return get("models/block/orientable_vertical.json");
    }

    @Override
    public @Nullable Resource<Model> blockOrientableWithBottom() {
        return get("models/block/orientable_with_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockOuterStairs() {
        return get("models/block/outer_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxeyeDaisy() {
        return get("models/block/oxeye_daisy.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedChiseledCopper() {
        return get("models/block/oxidized_chiseled_copper.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopper() {
        return get("models/block/oxidized_copper.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperBulb() {
        return get("models/block/oxidized_copper_bulb.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperBulbLit() {
        return get("models/block/oxidized_copper_bulb_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperBulbLitPowered() {
        return get("models/block/oxidized_copper_bulb_lit_powered.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperBulbPowered() {
        return get("models/block/oxidized_copper_bulb_powered.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperDoorBottomLeft() {
        return get("models/block/oxidized_copper_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperDoorBottomLeftOpen() {
        return get("models/block/oxidized_copper_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperDoorBottomRight() {
        return get("models/block/oxidized_copper_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperDoorBottomRightOpen() {
        return get("models/block/oxidized_copper_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperDoorTopLeft() {
        return get("models/block/oxidized_copper_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperDoorTopLeftOpen() {
        return get("models/block/oxidized_copper_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperDoorTopRight() {
        return get("models/block/oxidized_copper_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperDoorTopRightOpen() {
        return get("models/block/oxidized_copper_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperGrate() {
        return get("models/block/oxidized_copper_grate.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperTrapdoorBottom() {
        return get("models/block/oxidized_copper_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperTrapdoorOpen() {
        return get("models/block/oxidized_copper_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCopperTrapdoorTop() {
        return get("models/block/oxidized_copper_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCutCopper() {
        return get("models/block/oxidized_cut_copper.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCutCopperSlab() {
        return get("models/block/oxidized_cut_copper_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCutCopperSlabTop() {
        return get("models/block/oxidized_cut_copper_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCutCopperStairs() {
        return get("models/block/oxidized_cut_copper_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCutCopperStairsInner() {
        return get("models/block/oxidized_cut_copper_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockOxidizedCutCopperStairsOuter() {
        return get("models/block/oxidized_cut_copper_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockPackedIce() {
        return get("models/block/packed_ice.json");
    }

    @Override
    public @Nullable Resource<Model> blockPackedMud() {
        return get("models/block/packed_mud.json");
    }

    @Override
    public @Nullable Resource<Model> blockPearlescentFroglight() {
        return get("models/block/pearlescent_froglight.json");
    }

    @Override
    public @Nullable Resource<Model> blockPearlescentFroglightHorizontal() {
        return get("models/block/pearlescent_froglight_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockPeonyBottom() {
        return get("models/block/peony_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockPeonyTop() {
        return get("models/block/peony_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockPetrifiedOakSlab() {
        return get("models/block/petrified_oak_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockPetrifiedOakSlabTop() {
        return get("models/block/petrified_oak_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkCandleCake() {
        return get("models/block/pink_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkCandleCakeLit() {
        return get("models/block/pink_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkCandleFourCandles() {
        return get("models/block/pink_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkCandleFourCandlesLit() {
        return get("models/block/pink_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkCandleOneCandle() {
        return get("models/block/pink_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkCandleOneCandleLit() {
        return get("models/block/pink_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkCandleThreeCandles() {
        return get("models/block/pink_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkCandleThreeCandlesLit() {
        return get("models/block/pink_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkCandleTwoCandles() {
        return get("models/block/pink_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkCandleTwoCandlesLit() {
        return get("models/block/pink_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkCarpet() {
        return get("models/block/pink_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkConcrete() {
        return get("models/block/pink_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkConcretePowder() {
        return get("models/block/pink_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkGlazedTerracotta() {
        return get("models/block/pink_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkPetals1() {
        return get("models/block/pink_petals_1.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkPetals2() {
        return get("models/block/pink_petals_2.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkPetals3() {
        return get("models/block/pink_petals_3.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkPetals4() {
        return get("models/block/pink_petals_4.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkShulkerBox() {
        return get("models/block/pink_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkStainedGlass() {
        return get("models/block/pink_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkStainedGlassPaneNoside() {
        return get("models/block/pink_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkStainedGlassPaneNosideAlt() {
        return get("models/block/pink_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkStainedGlassPanePost() {
        return get("models/block/pink_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkStainedGlassPaneSide() {
        return get("models/block/pink_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkStainedGlassPaneSideAlt() {
        return get("models/block/pink_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkTerracotta() {
        return get("models/block/pink_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkTulip() {
        return get("models/block/pink_tulip.json");
    }

    @Override
    public @Nullable Resource<Model> blockPinkWool() {
        return get("models/block/pink_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockPiston() {
        return get("models/block/piston.json");
    }

    @Override
    public @Nullable Resource<Model> blockPistonBase() {
        return get("models/block/piston_base.json");
    }

    @Override
    public @Nullable Resource<Model> blockPistonExtended() {
        return get("models/block/piston_extended.json");
    }

    @Override
    public @Nullable Resource<Model> blockPistonHead() {
        return get("models/block/piston_head.json");
    }

    @Override
    public @Nullable Resource<Model> blockPistonHeadShort() {
        return get("models/block/piston_head_short.json");
    }

    @Override
    public @Nullable Resource<Model> blockPistonHeadShortSticky() {
        return get("models/block/piston_head_short_sticky.json");
    }

    @Override
    public @Nullable Resource<Model> blockPistonHeadSticky() {
        return get("models/block/piston_head_sticky.json");
    }

    @Override
    public @Nullable Resource<Model> blockPistonInventory() {
        return get("models/block/piston_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockPitcherCropBottomStage0() {
        return get("models/block/pitcher_crop_bottom_stage_0.json");
    }

    @Override
    public @Nullable Resource<Model> blockPitcherCropBottomStage1() {
        return get("models/block/pitcher_crop_bottom_stage_1.json");
    }

    @Override
    public @Nullable Resource<Model> blockPitcherCropBottomStage2() {
        return get("models/block/pitcher_crop_bottom_stage_2.json");
    }

    @Override
    public @Nullable Resource<Model> blockPitcherCropBottomStage3() {
        return get("models/block/pitcher_crop_bottom_stage_3.json");
    }

    @Override
    public @Nullable Resource<Model> blockPitcherCropBottomStage4() {
        return get("models/block/pitcher_crop_bottom_stage_4.json");
    }

    @Override
    public @Nullable Resource<Model> blockPitcherCropTopStage0() {
        return get("models/block/pitcher_crop_top_stage_0.json");
    }

    @Override
    public @Nullable Resource<Model> blockPitcherCropTopStage1() {
        return get("models/block/pitcher_crop_top_stage_1.json");
    }

    @Override
    public @Nullable Resource<Model> blockPitcherCropTopStage2() {
        return get("models/block/pitcher_crop_top_stage_2.json");
    }

    @Override
    public @Nullable Resource<Model> blockPitcherCropTopStage3() {
        return get("models/block/pitcher_crop_top_stage_3.json");
    }

    @Override
    public @Nullable Resource<Model> blockPitcherCropTopStage4() {
        return get("models/block/pitcher_crop_top_stage_4.json");
    }

    @Override
    public @Nullable Resource<Model> blockPitcherPlantBottom() {
        return get("models/block/pitcher_plant_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockPitcherPlantTop() {
        return get("models/block/pitcher_plant_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockPodzol() {
        return get("models/block/podzol.json");
    }

    @Override
    public @Nullable Resource<Model> blockPointedDripstone() {
        return get("models/block/pointed_dripstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockPointedDripstoneDownBase() {
        return get("models/block/pointed_dripstone_down_base.json");
    }

    @Override
    public @Nullable Resource<Model> blockPointedDripstoneDownFrustum() {
        return get("models/block/pointed_dripstone_down_frustum.json");
    }

    @Override
    public @Nullable Resource<Model> blockPointedDripstoneDownMiddle() {
        return get("models/block/pointed_dripstone_down_middle.json");
    }

    @Override
    public @Nullable Resource<Model> blockPointedDripstoneDownTip() {
        return get("models/block/pointed_dripstone_down_tip.json");
    }

    @Override
    public @Nullable Resource<Model> blockPointedDripstoneDownTipMerge() {
        return get("models/block/pointed_dripstone_down_tip_merge.json");
    }

    @Override
    public @Nullable Resource<Model> blockPointedDripstoneUpBase() {
        return get("models/block/pointed_dripstone_up_base.json");
    }

    @Override
    public @Nullable Resource<Model> blockPointedDripstoneUpFrustum() {
        return get("models/block/pointed_dripstone_up_frustum.json");
    }

    @Override
    public @Nullable Resource<Model> blockPointedDripstoneUpMiddle() {
        return get("models/block/pointed_dripstone_up_middle.json");
    }

    @Override
    public @Nullable Resource<Model> blockPointedDripstoneUpTip() {
        return get("models/block/pointed_dripstone_up_tip.json");
    }

    @Override
    public @Nullable Resource<Model> blockPointedDripstoneUpTipMerge() {
        return get("models/block/pointed_dripstone_up_tip_merge.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedAndesite() {
        return get("models/block/polished_andesite.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedAndesiteSlab() {
        return get("models/block/polished_andesite_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedAndesiteSlabTop() {
        return get("models/block/polished_andesite_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedAndesiteStairs() {
        return get("models/block/polished_andesite_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedAndesiteStairsInner() {
        return get("models/block/polished_andesite_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedAndesiteStairsOuter() {
        return get("models/block/polished_andesite_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBasalt() {
        return get("models/block/polished_basalt.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstone() {
        return get("models/block/polished_blackstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneBrickSlab() {
        return get("models/block/polished_blackstone_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneBrickSlabTop() {
        return get("models/block/polished_blackstone_brick_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneBrickStairs() {
        return get("models/block/polished_blackstone_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneBrickStairsInner() {
        return get("models/block/polished_blackstone_brick_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneBrickStairsOuter() {
        return get("models/block/polished_blackstone_brick_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneBrickWallInventory() {
        return get("models/block/polished_blackstone_brick_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneBrickWallPost() {
        return get("models/block/polished_blackstone_brick_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneBrickWallSide() {
        return get("models/block/polished_blackstone_brick_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneBrickWallSideTall() {
        return get("models/block/polished_blackstone_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneBricks() {
        return get("models/block/polished_blackstone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneButton() {
        return get("models/block/polished_blackstone_button.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneButtonInventory() {
        return get("models/block/polished_blackstone_button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneButtonPressed() {
        return get("models/block/polished_blackstone_button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstonePressurePlate() {
        return get("models/block/polished_blackstone_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstonePressurePlateDown() {
        return get("models/block/polished_blackstone_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneSlab() {
        return get("models/block/polished_blackstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneSlabTop() {
        return get("models/block/polished_blackstone_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneStairs() {
        return get("models/block/polished_blackstone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneStairsInner() {
        return get("models/block/polished_blackstone_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneStairsOuter() {
        return get("models/block/polished_blackstone_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneWallInventory() {
        return get("models/block/polished_blackstone_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneWallPost() {
        return get("models/block/polished_blackstone_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneWallSide() {
        return get("models/block/polished_blackstone_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedBlackstoneWallSideTall() {
        return get("models/block/polished_blackstone_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDeepslate() {
        return get("models/block/polished_deepslate.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDeepslateSlab() {
        return get("models/block/polished_deepslate_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDeepslateSlabTop() {
        return get("models/block/polished_deepslate_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDeepslateStairs() {
        return get("models/block/polished_deepslate_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDeepslateStairsInner() {
        return get("models/block/polished_deepslate_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDeepslateStairsOuter() {
        return get("models/block/polished_deepslate_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDeepslateWallInventory() {
        return get("models/block/polished_deepslate_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDeepslateWallPost() {
        return get("models/block/polished_deepslate_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDeepslateWallSide() {
        return get("models/block/polished_deepslate_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDeepslateWallSideTall() {
        return get("models/block/polished_deepslate_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDiorite() {
        return get("models/block/polished_diorite.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDioriteSlab() {
        return get("models/block/polished_diorite_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDioriteSlabTop() {
        return get("models/block/polished_diorite_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDioriteStairs() {
        return get("models/block/polished_diorite_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDioriteStairsInner() {
        return get("models/block/polished_diorite_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedDioriteStairsOuter() {
        return get("models/block/polished_diorite_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedGranite() {
        return get("models/block/polished_granite.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedGraniteSlab() {
        return get("models/block/polished_granite_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedGraniteSlabTop() {
        return get("models/block/polished_granite_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedGraniteStairs() {
        return get("models/block/polished_granite_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedGraniteStairsInner() {
        return get("models/block/polished_granite_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedGraniteStairsOuter() {
        return get("models/block/polished_granite_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedTuff() {
        return get("models/block/polished_tuff.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedTuffSlab() {
        return get("models/block/polished_tuff_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedTuffSlabTop() {
        return get("models/block/polished_tuff_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedTuffStairs() {
        return get("models/block/polished_tuff_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedTuffStairsInner() {
        return get("models/block/polished_tuff_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedTuffStairsOuter() {
        return get("models/block/polished_tuff_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedTuffWallInventory() {
        return get("models/block/polished_tuff_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedTuffWallPost() {
        return get("models/block/polished_tuff_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedTuffWallSide() {
        return get("models/block/polished_tuff_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockPolishedTuffWallSideTall() {
        return get("models/block/polished_tuff_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockPoppy() {
        return get("models/block/poppy.json");
    }

    @Override
    public @Nullable Resource<Model> blockPotatoesStage0() {
        return get("models/block/potatoes_stage0.json");
    }

    @Override
    public @Nullable Resource<Model> blockPotatoesStage1() {
        return get("models/block/potatoes_stage1.json");
    }

    @Override
    public @Nullable Resource<Model> blockPotatoesStage2() {
        return get("models/block/potatoes_stage2.json");
    }

    @Override
    public @Nullable Resource<Model> blockPotatoesStage3() {
        return get("models/block/potatoes_stage3.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedAcaciaSapling() {
        return get("models/block/potted_acacia_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedAllium() {
        return get("models/block/potted_allium.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedAzaleaBush() {
        return get("models/block/potted_azalea_bush.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedAzureBluet() {
        return get("models/block/potted_azure_bluet.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedBamboo() {
        return get("models/block/potted_bamboo.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedBirchSapling() {
        return get("models/block/potted_birch_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedBlueOrchid() {
        return get("models/block/potted_blue_orchid.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedBrownMushroom() {
        return get("models/block/potted_brown_mushroom.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedCactus() {
        return get("models/block/potted_cactus.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedCherrySapling() {
        return get("models/block/potted_cherry_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedCornflower() {
        return get("models/block/potted_cornflower.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedCrimsonFungus() {
        return get("models/block/potted_crimson_fungus.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedCrimsonRoots() {
        return get("models/block/potted_crimson_roots.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedDandelion() {
        return get("models/block/potted_dandelion.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedDarkOakSapling() {
        return get("models/block/potted_dark_oak_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedDeadBush() {
        return get("models/block/potted_dead_bush.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedFern() {
        return get("models/block/potted_fern.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedFloweringAzaleaBush() {
        return get("models/block/potted_flowering_azalea_bush.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedJungleSapling() {
        return get("models/block/potted_jungle_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedLilyOfTheValley() {
        return get("models/block/potted_lily_of_the_valley.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedMangrovePropagule() {
        return get("models/block/potted_mangrove_propagule.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedOakSapling() {
        return get("models/block/potted_oak_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedOrangeTulip() {
        return get("models/block/potted_orange_tulip.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedOxeyeDaisy() {
        return get("models/block/potted_oxeye_daisy.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedPinkTulip() {
        return get("models/block/potted_pink_tulip.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedPoppy() {
        return get("models/block/potted_poppy.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedRedMushroom() {
        return get("models/block/potted_red_mushroom.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedRedTulip() {
        return get("models/block/potted_red_tulip.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedSpruceSapling() {
        return get("models/block/potted_spruce_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedTorchflower() {
        return get("models/block/potted_torchflower.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedWarpedFungus() {
        return get("models/block/potted_warped_fungus.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedWarpedRoots() {
        return get("models/block/potted_warped_roots.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedWhiteTulip() {
        return get("models/block/potted_white_tulip.json");
    }

    @Override
    public @Nullable Resource<Model> blockPottedWitherRose() {
        return get("models/block/potted_wither_rose.json");
    }

    @Override
    public @Nullable Resource<Model> blockPowderSnow() {
        return get("models/block/powder_snow.json");
    }

    @Override
    public @Nullable Resource<Model> blockPowderSnowCauldronFull() {
        return get("models/block/powder_snow_cauldron_full.json");
    }

    @Override
    public @Nullable Resource<Model> blockPowderSnowCauldronLevel1() {
        return get("models/block/powder_snow_cauldron_level1.json");
    }

    @Override
    public @Nullable Resource<Model> blockPowderSnowCauldronLevel2() {
        return get("models/block/powder_snow_cauldron_level2.json");
    }

    @Override
    public @Nullable Resource<Model> blockPoweredRail() {
        return get("models/block/powered_rail.json");
    }

    @Override
    public @Nullable Resource<Model> blockPoweredRailOn() {
        return get("models/block/powered_rail_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockPoweredRailOnRaisedNe() {
        return get("models/block/powered_rail_on_raised_ne.json");
    }

    @Override
    public @Nullable Resource<Model> blockPoweredRailOnRaisedSw() {
        return get("models/block/powered_rail_on_raised_sw.json");
    }

    @Override
    public @Nullable Resource<Model> blockPoweredRailRaisedNe() {
        return get("models/block/powered_rail_raised_ne.json");
    }

    @Override
    public @Nullable Resource<Model> blockPoweredRailRaisedSw() {
        return get("models/block/powered_rail_raised_sw.json");
    }

    @Override
    public @Nullable Resource<Model> blockPressurePlateDown() {
        return get("models/block/pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockPressurePlateUp() {
        return get("models/block/pressure_plate_up.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarine() {
        return get("models/block/prismarine.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineBrickSlab() {
        return get("models/block/prismarine_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineBrickSlabTop() {
        return get("models/block/prismarine_brick_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineBrickStairs() {
        return get("models/block/prismarine_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineBrickStairsInner() {
        return get("models/block/prismarine_brick_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineBrickStairsOuter() {
        return get("models/block/prismarine_brick_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineBricks() {
        return get("models/block/prismarine_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineSlab() {
        return get("models/block/prismarine_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineSlabTop() {
        return get("models/block/prismarine_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineStairs() {
        return get("models/block/prismarine_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineStairsInner() {
        return get("models/block/prismarine_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineStairsOuter() {
        return get("models/block/prismarine_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineWallInventory() {
        return get("models/block/prismarine_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineWallPost() {
        return get("models/block/prismarine_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineWallSide() {
        return get("models/block/prismarine_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockPrismarineWallSideTall() {
        return get("models/block/prismarine_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockPumpkin() {
        return get("models/block/pumpkin.json");
    }

    @Override
    public @Nullable Resource<Model> blockPumpkinStemStage0() {
        return get("models/block/pumpkin_stem_stage0.json");
    }

    @Override
    public @Nullable Resource<Model> blockPumpkinStemStage1() {
        return get("models/block/pumpkin_stem_stage1.json");
    }

    @Override
    public @Nullable Resource<Model> blockPumpkinStemStage2() {
        return get("models/block/pumpkin_stem_stage2.json");
    }

    @Override
    public @Nullable Resource<Model> blockPumpkinStemStage3() {
        return get("models/block/pumpkin_stem_stage3.json");
    }

    @Override
    public @Nullable Resource<Model> blockPumpkinStemStage4() {
        return get("models/block/pumpkin_stem_stage4.json");
    }

    @Override
    public @Nullable Resource<Model> blockPumpkinStemStage5() {
        return get("models/block/pumpkin_stem_stage5.json");
    }

    @Override
    public @Nullable Resource<Model> blockPumpkinStemStage6() {
        return get("models/block/pumpkin_stem_stage6.json");
    }

    @Override
    public @Nullable Resource<Model> blockPumpkinStemStage7() {
        return get("models/block/pumpkin_stem_stage7.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleCandleCake() {
        return get("models/block/purple_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleCandleCakeLit() {
        return get("models/block/purple_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleCandleFourCandles() {
        return get("models/block/purple_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleCandleFourCandlesLit() {
        return get("models/block/purple_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleCandleOneCandle() {
        return get("models/block/purple_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleCandleOneCandleLit() {
        return get("models/block/purple_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleCandleThreeCandles() {
        return get("models/block/purple_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleCandleThreeCandlesLit() {
        return get("models/block/purple_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleCandleTwoCandles() {
        return get("models/block/purple_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleCandleTwoCandlesLit() {
        return get("models/block/purple_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleCarpet() {
        return get("models/block/purple_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleConcrete() {
        return get("models/block/purple_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleConcretePowder() {
        return get("models/block/purple_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleGlazedTerracotta() {
        return get("models/block/purple_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleShulkerBox() {
        return get("models/block/purple_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleStainedGlass() {
        return get("models/block/purple_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleStainedGlassPaneNoside() {
        return get("models/block/purple_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleStainedGlassPaneNosideAlt() {
        return get("models/block/purple_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleStainedGlassPanePost() {
        return get("models/block/purple_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleStainedGlassPaneSide() {
        return get("models/block/purple_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleStainedGlassPaneSideAlt() {
        return get("models/block/purple_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleTerracotta() {
        return get("models/block/purple_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpleWool() {
        return get("models/block/purple_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpurBlock() {
        return get("models/block/purpur_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpurPillar() {
        return get("models/block/purpur_pillar.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpurPillarHorizontal() {
        return get("models/block/purpur_pillar_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpurSlab() {
        return get("models/block/purpur_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpurSlabTop() {
        return get("models/block/purpur_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpurStairs() {
        return get("models/block/purpur_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpurStairsInner() {
        return get("models/block/purpur_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockPurpurStairsOuter() {
        return get("models/block/purpur_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockQuartzBlock() {
        return get("models/block/quartz_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockQuartzBricks() {
        return get("models/block/quartz_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockQuartzPillar() {
        return get("models/block/quartz_pillar.json");
    }

    @Override
    public @Nullable Resource<Model> blockQuartzPillarHorizontal() {
        return get("models/block/quartz_pillar_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockQuartzSlab() {
        return get("models/block/quartz_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockQuartzSlabTop() {
        return get("models/block/quartz_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockQuartzStairs() {
        return get("models/block/quartz_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockQuartzStairsInner() {
        return get("models/block/quartz_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockQuartzStairsOuter() {
        return get("models/block/quartz_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockRail() {
        return get("models/block/rail.json");
    }

    @Override
    public @Nullable Resource<Model> blockRailCorner() {
        return get("models/block/rail_corner.json");
    }

    @Override
    public @Nullable Resource<Model> blockRailCurved() {
        return get("models/block/rail_curved.json");
    }

    @Override
    public @Nullable Resource<Model> blockRailFlat() {
        return get("models/block/rail_flat.json");
    }

    @Override
    public @Nullable Resource<Model> blockRailRaisedNe() {
        return get("models/block/rail_raised_ne.json");
    }

    @Override
    public @Nullable Resource<Model> blockRailRaisedSw() {
        return get("models/block/rail_raised_sw.json");
    }

    @Override
    public @Nullable Resource<Model> blockRawCopperBlock() {
        return get("models/block/raw_copper_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockRawGoldBlock() {
        return get("models/block/raw_gold_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockRawIronBlock() {
        return get("models/block/raw_iron_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedCandleCake() {
        return get("models/block/red_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedCandleCakeLit() {
        return get("models/block/red_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedCandleFourCandles() {
        return get("models/block/red_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedCandleFourCandlesLit() {
        return get("models/block/red_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedCandleOneCandle() {
        return get("models/block/red_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedCandleOneCandleLit() {
        return get("models/block/red_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedCandleThreeCandles() {
        return get("models/block/red_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedCandleThreeCandlesLit() {
        return get("models/block/red_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedCandleTwoCandles() {
        return get("models/block/red_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedCandleTwoCandlesLit() {
        return get("models/block/red_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedCarpet() {
        return get("models/block/red_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedConcrete() {
        return get("models/block/red_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedConcretePowder() {
        return get("models/block/red_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedGlazedTerracotta() {
        return get("models/block/red_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedMushroom() {
        return get("models/block/red_mushroom.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedMushroomBlock() {
        return get("models/block/red_mushroom_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedMushroomBlockInventory() {
        return get("models/block/red_mushroom_block_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedNetherBrickSlab() {
        return get("models/block/red_nether_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedNetherBrickSlabTop() {
        return get("models/block/red_nether_brick_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedNetherBrickStairs() {
        return get("models/block/red_nether_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedNetherBrickStairsInner() {
        return get("models/block/red_nether_brick_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedNetherBrickStairsOuter() {
        return get("models/block/red_nether_brick_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedNetherBrickWallInventory() {
        return get("models/block/red_nether_brick_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedNetherBrickWallPost() {
        return get("models/block/red_nether_brick_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedNetherBrickWallSide() {
        return get("models/block/red_nether_brick_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedNetherBrickWallSideTall() {
        return get("models/block/red_nether_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedNetherBricks() {
        return get("models/block/red_nether_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedSand() {
        return get("models/block/red_sand.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedSandstone() {
        return get("models/block/red_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedSandstoneSlab() {
        return get("models/block/red_sandstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedSandstoneSlabTop() {
        return get("models/block/red_sandstone_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedSandstoneStairs() {
        return get("models/block/red_sandstone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedSandstoneStairsInner() {
        return get("models/block/red_sandstone_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedSandstoneStairsOuter() {
        return get("models/block/red_sandstone_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedSandstoneWallInventory() {
        return get("models/block/red_sandstone_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedSandstoneWallPost() {
        return get("models/block/red_sandstone_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedSandstoneWallSide() {
        return get("models/block/red_sandstone_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedSandstoneWallSideTall() {
        return get("models/block/red_sandstone_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedShulkerBox() {
        return get("models/block/red_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedStainedGlass() {
        return get("models/block/red_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedStainedGlassPaneNoside() {
        return get("models/block/red_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedStainedGlassPaneNosideAlt() {
        return get("models/block/red_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedStainedGlassPanePost() {
        return get("models/block/red_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedStainedGlassPaneSide() {
        return get("models/block/red_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedStainedGlassPaneSideAlt() {
        return get("models/block/red_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedTerracotta() {
        return get("models/block/red_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedTulip() {
        return get("models/block/red_tulip.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedWool() {
        return get("models/block/red_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneBlock() {
        return get("models/block/redstone_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneDustDot() {
        return get("models/block/redstone_dust_dot.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneDustSide() {
        return get("models/block/redstone_dust_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneDustSide0() {
        return get("models/block/redstone_dust_side0.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneDustSide1() {
        return get("models/block/redstone_dust_side1.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneDustSideAlt() {
        return get("models/block/redstone_dust_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneDustSideAlt0() {
        return get("models/block/redstone_dust_side_alt0.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneDustSideAlt1() {
        return get("models/block/redstone_dust_side_alt1.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneDustUp() {
        return get("models/block/redstone_dust_up.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneLamp() {
        return get("models/block/redstone_lamp.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneLampOn() {
        return get("models/block/redstone_lamp_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneOre() {
        return get("models/block/redstone_ore.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneTorch() {
        return get("models/block/redstone_torch.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneTorchOff() {
        return get("models/block/redstone_torch_off.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneWallTorch() {
        return get("models/block/redstone_wall_torch.json");
    }

    @Override
    public @Nullable Resource<Model> blockRedstoneWallTorchOff() {
        return get("models/block/redstone_wall_torch_off.json");
    }

    @Override
    public @Nullable Resource<Model> blockReinforcedDeepslate() {
        return get("models/block/reinforced_deepslate.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater1tick() {
        return get("models/block/repeater_1tick.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater1tickLocked() {
        return get("models/block/repeater_1tick_locked.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater1tickOn() {
        return get("models/block/repeater_1tick_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater1tickOnLocked() {
        return get("models/block/repeater_1tick_on_locked.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater2tick() {
        return get("models/block/repeater_2tick.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater2tickLocked() {
        return get("models/block/repeater_2tick_locked.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater2tickOn() {
        return get("models/block/repeater_2tick_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater2tickOnLocked() {
        return get("models/block/repeater_2tick_on_locked.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater3tick() {
        return get("models/block/repeater_3tick.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater3tickLocked() {
        return get("models/block/repeater_3tick_locked.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater3tickOn() {
        return get("models/block/repeater_3tick_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater3tickOnLocked() {
        return get("models/block/repeater_3tick_on_locked.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater4tick() {
        return get("models/block/repeater_4tick.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater4tickLocked() {
        return get("models/block/repeater_4tick_locked.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater4tickOn() {
        return get("models/block/repeater_4tick_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeater4tickOnLocked() {
        return get("models/block/repeater_4tick_on_locked.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeatingCommandBlock() {
        return get("models/block/repeating_command_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockRepeatingCommandBlockConditional() {
        return get("models/block/repeating_command_block_conditional.json");
    }

    @Override
    public @Nullable Resource<Model> blockRespawnAnchor0() {
        return get("models/block/respawn_anchor_0.json");
    }

    @Override
    public @Nullable Resource<Model> blockRespawnAnchor1() {
        return get("models/block/respawn_anchor_1.json");
    }

    @Override
    public @Nullable Resource<Model> blockRespawnAnchor2() {
        return get("models/block/respawn_anchor_2.json");
    }

    @Override
    public @Nullable Resource<Model> blockRespawnAnchor3() {
        return get("models/block/respawn_anchor_3.json");
    }

    @Override
    public @Nullable Resource<Model> blockRespawnAnchor4() {
        return get("models/block/respawn_anchor_4.json");
    }

    @Override
    public @Nullable Resource<Model> blockRootedDirt() {
        return get("models/block/rooted_dirt.json");
    }

    @Override
    public @Nullable Resource<Model> blockRoseBushBottom() {
        return get("models/block/rose_bush_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockRoseBushTop() {
        return get("models/block/rose_bush_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockSand() {
        return get("models/block/sand.json");
    }

    @Override
    public @Nullable Resource<Model> blockSandstone() {
        return get("models/block/sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockSandstoneSlab() {
        return get("models/block/sandstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockSandstoneSlabTop() {
        return get("models/block/sandstone_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockSandstoneStairs() {
        return get("models/block/sandstone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockSandstoneStairsInner() {
        return get("models/block/sandstone_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockSandstoneStairsOuter() {
        return get("models/block/sandstone_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockSandstoneWallInventory() {
        return get("models/block/sandstone_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockSandstoneWallPost() {
        return get("models/block/sandstone_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockSandstoneWallSide() {
        return get("models/block/sandstone_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockSandstoneWallSideTall() {
        return get("models/block/sandstone_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockScaffoldingStable() {
        return get("models/block/scaffolding_stable.json");
    }

    @Override
    public @Nullable Resource<Model> blockScaffoldingUnstable() {
        return get("models/block/scaffolding_unstable.json");
    }

    @Override
    public @Nullable Resource<Model> blockSculk() {
        return get("models/block/sculk.json");
    }

    @Override
    public @Nullable Resource<Model> blockSculkCatalyst() {
        return get("models/block/sculk_catalyst.json");
    }

    @Override
    public @Nullable Resource<Model> blockSculkCatalystBloom() {
        return get("models/block/sculk_catalyst_bloom.json");
    }

    @Override
    public @Nullable Resource<Model> blockSculkMirrored() {
        return get("models/block/sculk_mirrored.json");
    }

    @Override
    public @Nullable Resource<Model> blockSculkSensor() {
        return get("models/block/sculk_sensor.json");
    }

    @Override
    public @Nullable Resource<Model> blockSculkSensorActive() {
        return get("models/block/sculk_sensor_active.json");
    }

    @Override
    public @Nullable Resource<Model> blockSculkSensorInactive() {
        return get("models/block/sculk_sensor_inactive.json");
    }

    @Override
    public @Nullable Resource<Model> blockSculkShrieker() {
        return get("models/block/sculk_shrieker.json");
    }

    @Override
    public @Nullable Resource<Model> blockSculkShriekerCanSummon() {
        return get("models/block/sculk_shrieker_can_summon.json");
    }

    @Override
    public @Nullable Resource<Model> blockSculkVein() {
        return get("models/block/sculk_vein.json");
    }

    @Override
    public @Nullable Resource<Model> blockSeaLantern() {
        return get("models/block/sea_lantern.json");
    }

    @Override
    public @Nullable Resource<Model> blockSeaPickle() {
        return get("models/block/sea_pickle.json");
    }

    @Override
    public @Nullable Resource<Model> blockSeagrass() {
        return get("models/block/seagrass.json");
    }

    @Override
    public @Nullable Resource<Model> blockShortGrass() {
        return get("models/block/short_grass.json");
    }

    @Override
    public @Nullable Resource<Model> blockShroomlight() {
        return get("models/block/shroomlight.json");
    }

    @Override
    public @Nullable Resource<Model> blockShulkerBox() {
        return get("models/block/shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockSkull() {
        return get("models/block/skull.json");
    }

    @Override
    public @Nullable Resource<Model> blockSlab() {
        return get("models/block/slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockSlabTop() {
        return get("models/block/slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockSlightlyCrackedTurtleEgg() {
        return get("models/block/slightly_cracked_turtle_egg.json");
    }

    @Override
    public @Nullable Resource<Model> blockSlimeBlock() {
        return get("models/block/slime_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmallAmethystBud() {
        return get("models/block/small_amethyst_bud.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmallDripleafBottom() {
        return get("models/block/small_dripleaf_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmallDripleafTop() {
        return get("models/block/small_dripleaf_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmithingTable() {
        return get("models/block/smithing_table.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoker() {
        return get("models/block/smoker.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmokerOn() {
        return get("models/block/smoker_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothBasalt() {
        return get("models/block/smooth_basalt.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothQuartz() {
        return get("models/block/smooth_quartz.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothQuartzSlab() {
        return get("models/block/smooth_quartz_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothQuartzSlabTop() {
        return get("models/block/smooth_quartz_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothQuartzStairs() {
        return get("models/block/smooth_quartz_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothQuartzStairsInner() {
        return get("models/block/smooth_quartz_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothQuartzStairsOuter() {
        return get("models/block/smooth_quartz_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothRedSandstone() {
        return get("models/block/smooth_red_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothRedSandstoneSlab() {
        return get("models/block/smooth_red_sandstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothRedSandstoneSlabTop() {
        return get("models/block/smooth_red_sandstone_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothRedSandstoneStairs() {
        return get("models/block/smooth_red_sandstone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothRedSandstoneStairsInner() {
        return get("models/block/smooth_red_sandstone_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothRedSandstoneStairsOuter() {
        return get("models/block/smooth_red_sandstone_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothSandstone() {
        return get("models/block/smooth_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothSandstoneSlab() {
        return get("models/block/smooth_sandstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothSandstoneSlabTop() {
        return get("models/block/smooth_sandstone_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothSandstoneStairs() {
        return get("models/block/smooth_sandstone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothSandstoneStairsInner() {
        return get("models/block/smooth_sandstone_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothSandstoneStairsOuter() {
        return get("models/block/smooth_sandstone_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothStone() {
        return get("models/block/smooth_stone.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothStoneSlab() {
        return get("models/block/smooth_stone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothStoneSlabDouble() {
        return get("models/block/smooth_stone_slab_double.json");
    }

    @Override
    public @Nullable Resource<Model> blockSmoothStoneSlabTop() {
        return get("models/block/smooth_stone_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockSnifferEgg() {
        return get("models/block/sniffer_egg.json");
    }

    @Override
    public @Nullable Resource<Model> blockSnifferEggNotCracked() {
        return get("models/block/sniffer_egg_not_cracked.json");
    }

    @Override
    public @Nullable Resource<Model> blockSnifferEggSlightlyCracked() {
        return get("models/block/sniffer_egg_slightly_cracked.json");
    }

    @Override
    public @Nullable Resource<Model> blockSnifferEggVeryCracked() {
        return get("models/block/sniffer_egg_very_cracked.json");
    }

    @Override
    public @Nullable Resource<Model> blockSnowBlock() {
        return get("models/block/snow_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockSnowHeight10() {
        return get("models/block/snow_height10.json");
    }

    @Override
    public @Nullable Resource<Model> blockSnowHeight12() {
        return get("models/block/snow_height12.json");
    }

    @Override
    public @Nullable Resource<Model> blockSnowHeight14() {
        return get("models/block/snow_height14.json");
    }

    @Override
    public @Nullable Resource<Model> blockSnowHeight2() {
        return get("models/block/snow_height2.json");
    }

    @Override
    public @Nullable Resource<Model> blockSnowHeight4() {
        return get("models/block/snow_height4.json");
    }

    @Override
    public @Nullable Resource<Model> blockSnowHeight6() {
        return get("models/block/snow_height6.json");
    }

    @Override
    public @Nullable Resource<Model> blockSnowHeight8() {
        return get("models/block/snow_height8.json");
    }

    @Override
    public @Nullable Resource<Model> blockSoulCampfire() {
        return get("models/block/soul_campfire.json");
    }

    @Override
    public @Nullable Resource<Model> blockSoulFireFloor0() {
        return get("models/block/soul_fire_floor0.json");
    }

    @Override
    public @Nullable Resource<Model> blockSoulFireFloor1() {
        return get("models/block/soul_fire_floor1.json");
    }

    @Override
    public @Nullable Resource<Model> blockSoulFireSide0() {
        return get("models/block/soul_fire_side0.json");
    }

    @Override
    public @Nullable Resource<Model> blockSoulFireSide1() {
        return get("models/block/soul_fire_side1.json");
    }

    @Override
    public @Nullable Resource<Model> blockSoulFireSideAlt0() {
        return get("models/block/soul_fire_side_alt0.json");
    }

    @Override
    public @Nullable Resource<Model> blockSoulFireSideAlt1() {
        return get("models/block/soul_fire_side_alt1.json");
    }

    @Override
    public @Nullable Resource<Model> blockSoulLantern() {
        return get("models/block/soul_lantern.json");
    }

    @Override
    public @Nullable Resource<Model> blockSoulLanternHanging() {
        return get("models/block/soul_lantern_hanging.json");
    }

    @Override
    public @Nullable Resource<Model> blockSoulSand() {
        return get("models/block/soul_sand.json");
    }

    @Override
    public @Nullable Resource<Model> blockSoulSoil() {
        return get("models/block/soul_soil.json");
    }

    @Override
    public @Nullable Resource<Model> blockSoulTorch() {
        return get("models/block/soul_torch.json");
    }

    @Override
    public @Nullable Resource<Model> blockSoulWallTorch() {
        return get("models/block/soul_wall_torch.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpawner() {
        return get("models/block/spawner.json");
    }

    @Override
    public @Nullable Resource<Model> blockSponge() {
        return get("models/block/sponge.json");
    }

    @Override
    public @Nullable Resource<Model> blockSporeBlossom() {
        return get("models/block/spore_blossom.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceButton() {
        return get("models/block/spruce_button.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceButtonInventory() {
        return get("models/block/spruce_button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceButtonPressed() {
        return get("models/block/spruce_button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceDoorBottomLeft() {
        return get("models/block/spruce_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceDoorBottomLeftOpen() {
        return get("models/block/spruce_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceDoorBottomRight() {
        return get("models/block/spruce_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceDoorBottomRightOpen() {
        return get("models/block/spruce_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceDoorTopLeft() {
        return get("models/block/spruce_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceDoorTopLeftOpen() {
        return get("models/block/spruce_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceDoorTopRight() {
        return get("models/block/spruce_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceDoorTopRightOpen() {
        return get("models/block/spruce_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceFenceGate() {
        return get("models/block/spruce_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceFenceGateOpen() {
        return get("models/block/spruce_fence_gate_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceFenceGateWall() {
        return get("models/block/spruce_fence_gate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceFenceGateWallOpen() {
        return get("models/block/spruce_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceFenceInventory() {
        return get("models/block/spruce_fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceFencePost() {
        return get("models/block/spruce_fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceFenceSide() {
        return get("models/block/spruce_fence_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceHangingSign() {
        return get("models/block/spruce_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceLeaves() {
        return get("models/block/spruce_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceLog() {
        return get("models/block/spruce_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceLogHorizontal() {
        return get("models/block/spruce_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockSprucePlanks() {
        return get("models/block/spruce_planks.json");
    }

    @Override
    public @Nullable Resource<Model> blockSprucePressurePlate() {
        return get("models/block/spruce_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockSprucePressurePlateDown() {
        return get("models/block/spruce_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceSapling() {
        return get("models/block/spruce_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceSign() {
        return get("models/block/spruce_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceSlab() {
        return get("models/block/spruce_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceSlabTop() {
        return get("models/block/spruce_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceStairs() {
        return get("models/block/spruce_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceStairsInner() {
        return get("models/block/spruce_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceStairsOuter() {
        return get("models/block/spruce_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceTrapdoorBottom() {
        return get("models/block/spruce_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceTrapdoorOpen() {
        return get("models/block/spruce_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceTrapdoorTop() {
        return get("models/block/spruce_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockSpruceWood() {
        return get("models/block/spruce_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockStairs() {
        return get("models/block/stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockStemFruit() {
        return get("models/block/stem_fruit.json");
    }

    @Override
    public @Nullable Resource<Model> blockStemGrowth0() {
        return get("models/block/stem_growth0.json");
    }

    @Override
    public @Nullable Resource<Model> blockStemGrowth1() {
        return get("models/block/stem_growth1.json");
    }

    @Override
    public @Nullable Resource<Model> blockStemGrowth2() {
        return get("models/block/stem_growth2.json");
    }

    @Override
    public @Nullable Resource<Model> blockStemGrowth3() {
        return get("models/block/stem_growth3.json");
    }

    @Override
    public @Nullable Resource<Model> blockStemGrowth4() {
        return get("models/block/stem_growth4.json");
    }

    @Override
    public @Nullable Resource<Model> blockStemGrowth5() {
        return get("models/block/stem_growth5.json");
    }

    @Override
    public @Nullable Resource<Model> blockStemGrowth6() {
        return get("models/block/stem_growth6.json");
    }

    @Override
    public @Nullable Resource<Model> blockStemGrowth7() {
        return get("models/block/stem_growth7.json");
    }

    @Override
    public @Nullable Resource<Model> blockStickyPiston() {
        return get("models/block/sticky_piston.json");
    }

    @Override
    public @Nullable Resource<Model> blockStickyPistonInventory() {
        return get("models/block/sticky_piston_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockStone() {
        return get("models/block/stone.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneBrickSlab() {
        return get("models/block/stone_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneBrickSlabTop() {
        return get("models/block/stone_brick_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneBrickStairs() {
        return get("models/block/stone_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneBrickStairsInner() {
        return get("models/block/stone_brick_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneBrickStairsOuter() {
        return get("models/block/stone_brick_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneBrickWallInventory() {
        return get("models/block/stone_brick_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneBrickWallPost() {
        return get("models/block/stone_brick_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneBrickWallSide() {
        return get("models/block/stone_brick_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneBrickWallSideTall() {
        return get("models/block/stone_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneBricks() {
        return get("models/block/stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneButton() {
        return get("models/block/stone_button.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneButtonInventory() {
        return get("models/block/stone_button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneButtonPressed() {
        return get("models/block/stone_button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneMirrored() {
        return get("models/block/stone_mirrored.json");
    }

    @Override
    public @Nullable Resource<Model> blockStonePressurePlate() {
        return get("models/block/stone_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockStonePressurePlateDown() {
        return get("models/block/stone_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneSlab() {
        return get("models/block/stone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneSlabTop() {
        return get("models/block/stone_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneStairs() {
        return get("models/block/stone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneStairsInner() {
        return get("models/block/stone_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockStoneStairsOuter() {
        return get("models/block/stone_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockStonecutter() {
        return get("models/block/stonecutter.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedAcaciaLog() {
        return get("models/block/stripped_acacia_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedAcaciaLogHorizontal() {
        return get("models/block/stripped_acacia_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedAcaciaWood() {
        return get("models/block/stripped_acacia_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedBambooBlock() {
        return get("models/block/stripped_bamboo_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedBambooBlockX() {
        return get("models/block/stripped_bamboo_block_x.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedBambooBlockY() {
        return get("models/block/stripped_bamboo_block_y.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedBambooBlockZ() {
        return get("models/block/stripped_bamboo_block_z.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedBirchLog() {
        return get("models/block/stripped_birch_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedBirchLogHorizontal() {
        return get("models/block/stripped_birch_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedBirchWood() {
        return get("models/block/stripped_birch_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedCherryLog() {
        return get("models/block/stripped_cherry_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedCherryLogX() {
        return get("models/block/stripped_cherry_log_x.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedCherryLogY() {
        return get("models/block/stripped_cherry_log_y.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedCherryLogZ() {
        return get("models/block/stripped_cherry_log_z.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedCherryWood() {
        return get("models/block/stripped_cherry_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedCrimsonHyphae() {
        return get("models/block/stripped_crimson_hyphae.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedCrimsonStem() {
        return get("models/block/stripped_crimson_stem.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedDarkOakLog() {
        return get("models/block/stripped_dark_oak_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedDarkOakLogHorizontal() {
        return get("models/block/stripped_dark_oak_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedDarkOakWood() {
        return get("models/block/stripped_dark_oak_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedJungleLog() {
        return get("models/block/stripped_jungle_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedJungleLogHorizontal() {
        return get("models/block/stripped_jungle_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedJungleWood() {
        return get("models/block/stripped_jungle_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedMangroveLog() {
        return get("models/block/stripped_mangrove_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedMangroveLogHorizontal() {
        return get("models/block/stripped_mangrove_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedMangroveWood() {
        return get("models/block/stripped_mangrove_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedOakLog() {
        return get("models/block/stripped_oak_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedOakLogHorizontal() {
        return get("models/block/stripped_oak_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedOakWood() {
        return get("models/block/stripped_oak_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedSpruceLog() {
        return get("models/block/stripped_spruce_log.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedSpruceLogHorizontal() {
        return get("models/block/stripped_spruce_log_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedSpruceWood() {
        return get("models/block/stripped_spruce_wood.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedWarpedHyphae() {
        return get("models/block/stripped_warped_hyphae.json");
    }

    @Override
    public @Nullable Resource<Model> blockStrippedWarpedStem() {
        return get("models/block/stripped_warped_stem.json");
    }

    @Override
    public @Nullable Resource<Model> blockStructureBlock() {
        return get("models/block/structure_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockStructureBlockCorner() {
        return get("models/block/structure_block_corner.json");
    }

    @Override
    public @Nullable Resource<Model> blockStructureBlockData() {
        return get("models/block/structure_block_data.json");
    }

    @Override
    public @Nullable Resource<Model> blockStructureBlockLoad() {
        return get("models/block/structure_block_load.json");
    }

    @Override
    public @Nullable Resource<Model> blockStructureBlockSave() {
        return get("models/block/structure_block_save.json");
    }

    @Override
    public @Nullable Resource<Model> blockStructureVoid() {
        return get("models/block/structure_void.json");
    }

    @Override
    public @Nullable Resource<Model> blockSugarCane() {
        return get("models/block/sugar_cane.json");
    }

    @Override
    public @Nullable Resource<Model> blockSunflowerBottom() {
        return get("models/block/sunflower_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockSunflowerTop() {
        return get("models/block/sunflower_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockSuspiciousGravel0() {
        return get("models/block/suspicious_gravel_0.json");
    }

    @Override
    public @Nullable Resource<Model> blockSuspiciousGravel1() {
        return get("models/block/suspicious_gravel_1.json");
    }

    @Override
    public @Nullable Resource<Model> blockSuspiciousGravel2() {
        return get("models/block/suspicious_gravel_2.json");
    }

    @Override
    public @Nullable Resource<Model> blockSuspiciousGravel3() {
        return get("models/block/suspicious_gravel_3.json");
    }

    @Override
    public @Nullable Resource<Model> blockSuspiciousSand0() {
        return get("models/block/suspicious_sand_0.json");
    }

    @Override
    public @Nullable Resource<Model> blockSuspiciousSand1() {
        return get("models/block/suspicious_sand_1.json");
    }

    @Override
    public @Nullable Resource<Model> blockSuspiciousSand2() {
        return get("models/block/suspicious_sand_2.json");
    }

    @Override
    public @Nullable Resource<Model> blockSuspiciousSand3() {
        return get("models/block/suspicious_sand_3.json");
    }

    @Override
    public @Nullable Resource<Model> blockSweetBerryBushStage0() {
        return get("models/block/sweet_berry_bush_stage0.json");
    }

    @Override
    public @Nullable Resource<Model> blockSweetBerryBushStage1() {
        return get("models/block/sweet_berry_bush_stage1.json");
    }

    @Override
    public @Nullable Resource<Model> blockSweetBerryBushStage2() {
        return get("models/block/sweet_berry_bush_stage2.json");
    }

    @Override
    public @Nullable Resource<Model> blockSweetBerryBushStage3() {
        return get("models/block/sweet_berry_bush_stage3.json");
    }

    @Override
    public @Nullable Resource<Model> blockTallGrassBottom() {
        return get("models/block/tall_grass_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockTallGrassTop() {
        return get("models/block/tall_grass_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockTallSeagrassBottom() {
        return get("models/block/tall_seagrass_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockTallSeagrassTop() {
        return get("models/block/tall_seagrass_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockTarget() {
        return get("models/block/target.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateAnvil() {
        return get("models/block/template_anvil.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateAzalea() {
        return get("models/block/template_azalea.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateCakeWithCandle() {
        return get("models/block/template_cake_with_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateCampfire() {
        return get("models/block/template_campfire.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateCandle() {
        return get("models/block/template_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateCauldronFull() {
        return get("models/block/template_cauldron_full.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateCauldronLevel1() {
        return get("models/block/template_cauldron_level1.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateCauldronLevel2() {
        return get("models/block/template_cauldron_level2.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotBottomLeft() {
        return get("models/block/template_chiseled_bookshelf_slot_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotBottomMid() {
        return get("models/block/template_chiseled_bookshelf_slot_bottom_mid.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotBottomRight() {
        return get("models/block/template_chiseled_bookshelf_slot_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotTopLeft() {
        return get("models/block/template_chiseled_bookshelf_slot_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotTopMid() {
        return get("models/block/template_chiseled_bookshelf_slot_top_mid.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateChiseledBookshelfSlotTopRight() {
        return get("models/block/template_chiseled_bookshelf_slot_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateChorusFlower() {
        return get("models/block/template_chorus_flower.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateCommandBlock() {
        return get("models/block/template_command_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateCustomFenceGate() {
        return get("models/block/template_custom_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateCustomFenceGateOpen() {
        return get("models/block/template_custom_fence_gate_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateCustomFenceGateWall() {
        return get("models/block/template_custom_fence_gate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateCustomFenceGateWallOpen() {
        return get("models/block/template_custom_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateDaylightDetector() {
        return get("models/block/template_daylight_detector.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateFarmland() {
        return get("models/block/template_farmland.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateFenceGate() {
        return get("models/block/template_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateFenceGateOpen() {
        return get("models/block/template_fence_gate_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateFenceGateWall() {
        return get("models/block/template_fence_gate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateFenceGateWallOpen() {
        return get("models/block/template_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateFireFloor() {
        return get("models/block/template_fire_floor.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateFireSide() {
        return get("models/block/template_fire_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateFireSideAlt() {
        return get("models/block/template_fire_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateFireUp() {
        return get("models/block/template_fire_up.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateFireUpAlt() {
        return get("models/block/template_fire_up_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateFourCandles() {
        return get("models/block/template_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateFourTurtleEggs() {
        return get("models/block/template_four_turtle_eggs.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateGlassPaneNoside() {
        return get("models/block/template_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateGlassPaneNosideAlt() {
        return get("models/block/template_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateGlassPanePost() {
        return get("models/block/template_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateGlassPaneSide() {
        return get("models/block/template_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateGlassPaneSideAlt() {
        return get("models/block/template_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateGlazedTerracotta() {
        return get("models/block/template_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateHangingLantern() {
        return get("models/block/template_hanging_lantern.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateItemFrame() {
        return get("models/block/template_item_frame.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateItemFrameMap() {
        return get("models/block/template_item_frame_map.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateLantern() {
        return get("models/block/template_lantern.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateOrientableTrapdoorBottom() {
        return get("models/block/template_orientable_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateOrientableTrapdoorOpen() {
        return get("models/block/template_orientable_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateOrientableTrapdoorTop() {
        return get("models/block/template_orientable_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplatePiston() {
        return get("models/block/template_piston.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplatePistonHead() {
        return get("models/block/template_piston_head.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplatePistonHeadShort() {
        return get("models/block/template_piston_head_short.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplatePottedAzaleaBush() {
        return get("models/block/template_potted_azalea_bush.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateRailRaisedNe() {
        return get("models/block/template_rail_raised_ne.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateRailRaisedSw() {
        return get("models/block/template_rail_raised_sw.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateSculkShrieker() {
        return get("models/block/template_sculk_shrieker.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateSeagrass() {
        return get("models/block/template_seagrass.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateSingleFace() {
        return get("models/block/template_single_face.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateThreeCandles() {
        return get("models/block/template_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateThreeTurtleEggs() {
        return get("models/block/template_three_turtle_eggs.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateTorch() {
        return get("models/block/template_torch.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateTorchWall() {
        return get("models/block/template_torch_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateTrapdoorBottom() {
        return get("models/block/template_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateTrapdoorOpen() {
        return get("models/block/template_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateTrapdoorTop() {
        return get("models/block/template_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateTurtleEgg() {
        return get("models/block/template_turtle_egg.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateTwoCandles() {
        return get("models/block/template_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateTwoTurtleEggs() {
        return get("models/block/template_two_turtle_eggs.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateVault() {
        return get("models/block/template_vault.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateWallPost() {
        return get("models/block/template_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateWallSide() {
        return get("models/block/template_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockTemplateWallSideTall() {
        return get("models/block/template_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockTerracotta() {
        return get("models/block/terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockThinBlock() {
        return get("models/block/thin_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockThreeDeadSeaPickles() {
        return get("models/block/three_dead_sea_pickles.json");
    }

    @Override
    public @Nullable Resource<Model> blockThreeSeaPickles() {
        return get("models/block/three_sea_pickles.json");
    }

    @Override
    public @Nullable Resource<Model> blockThreeSlightlyCrackedTurtleEggs() {
        return get("models/block/three_slightly_cracked_turtle_eggs.json");
    }

    @Override
    public @Nullable Resource<Model> blockThreeTurtleEggs() {
        return get("models/block/three_turtle_eggs.json");
    }

    @Override
    public @Nullable Resource<Model> blockThreeVeryCrackedTurtleEggs() {
        return get("models/block/three_very_cracked_turtle_eggs.json");
    }

    @Override
    public @Nullable Resource<Model> blockTintedCross() {
        return get("models/block/tinted_cross.json");
    }

    @Override
    public @Nullable Resource<Model> blockTintedFlowerPotCross() {
        return get("models/block/tinted_flower_pot_cross.json");
    }

    @Override
    public @Nullable Resource<Model> blockTintedGlass() {
        return get("models/block/tinted_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockTnt() {
        return get("models/block/tnt.json");
    }

    @Override
    public @Nullable Resource<Model> blockTorch() {
        return get("models/block/torch.json");
    }

    @Override
    public @Nullable Resource<Model> blockTorchflower() {
        return get("models/block/torchflower.json");
    }

    @Override
    public @Nullable Resource<Model> blockTorchflowerCropStage0() {
        return get("models/block/torchflower_crop_stage0.json");
    }

    @Override
    public @Nullable Resource<Model> blockTorchflowerCropStage1() {
        return get("models/block/torchflower_crop_stage1.json");
    }

    @Override
    public @Nullable Resource<Model> blockTrialSpawner() {
        return get("models/block/trial_spawner.json");
    }

    @Override
    public @Nullable Resource<Model> blockTrialSpawnerActive() {
        return get("models/block/trial_spawner_active.json");
    }

    @Override
    public @Nullable Resource<Model> blockTrialSpawnerActiveOminous() {
        return get("models/block/trial_spawner_active_ominous.json");
    }

    @Override
    public @Nullable Resource<Model> blockTrialSpawnerEjectingReward() {
        return get("models/block/trial_spawner_ejecting_reward.json");
    }

    @Override
    public @Nullable Resource<Model> blockTrialSpawnerEjectingRewardOminous() {
        return get("models/block/trial_spawner_ejecting_reward_ominous.json");
    }

    @Override
    public @Nullable Resource<Model> blockTrialSpawnerInactiveOminous() {
        return get("models/block/trial_spawner_inactive_ominous.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireAttachedN() {
        return get("models/block/tripwire_attached_n.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireAttachedNe() {
        return get("models/block/tripwire_attached_ne.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireAttachedNs() {
        return get("models/block/tripwire_attached_ns.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireAttachedNse() {
        return get("models/block/tripwire_attached_nse.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireAttachedNsew() {
        return get("models/block/tripwire_attached_nsew.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireHook() {
        return get("models/block/tripwire_hook.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireHookAttached() {
        return get("models/block/tripwire_hook_attached.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireHookAttachedOn() {
        return get("models/block/tripwire_hook_attached_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireHookOn() {
        return get("models/block/tripwire_hook_on.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireN() {
        return get("models/block/tripwire_n.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireNe() {
        return get("models/block/tripwire_ne.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireNs() {
        return get("models/block/tripwire_ns.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireNse() {
        return get("models/block/tripwire_nse.json");
    }

    @Override
    public @Nullable Resource<Model> blockTripwireNsew() {
        return get("models/block/tripwire_nsew.json");
    }

    @Override
    public @Nullable Resource<Model> blockTubeCoral() {
        return get("models/block/tube_coral.json");
    }

    @Override
    public @Nullable Resource<Model> blockTubeCoralBlock() {
        return get("models/block/tube_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockTubeCoralFan() {
        return get("models/block/tube_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockTubeCoralWallFan() {
        return get("models/block/tube_coral_wall_fan.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuff() {
        return get("models/block/tuff.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffBrickSlab() {
        return get("models/block/tuff_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffBrickSlabTop() {
        return get("models/block/tuff_brick_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffBrickStairs() {
        return get("models/block/tuff_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffBrickStairsInner() {
        return get("models/block/tuff_brick_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffBrickStairsOuter() {
        return get("models/block/tuff_brick_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffBrickWallInventory() {
        return get("models/block/tuff_brick_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffBrickWallPost() {
        return get("models/block/tuff_brick_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffBrickWallSide() {
        return get("models/block/tuff_brick_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffBrickWallSideTall() {
        return get("models/block/tuff_brick_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffBricks() {
        return get("models/block/tuff_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffSlab() {
        return get("models/block/tuff_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffSlabTop() {
        return get("models/block/tuff_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffStairs() {
        return get("models/block/tuff_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffStairsInner() {
        return get("models/block/tuff_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffStairsOuter() {
        return get("models/block/tuff_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffWallInventory() {
        return get("models/block/tuff_wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffWallPost() {
        return get("models/block/tuff_wall_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffWallSide() {
        return get("models/block/tuff_wall_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockTuffWallSideTall() {
        return get("models/block/tuff_wall_side_tall.json");
    }

    @Override
    public @Nullable Resource<Model> blockTurtleEgg() {
        return get("models/block/turtle_egg.json");
    }

    @Override
    public @Nullable Resource<Model> blockTwistingVines() {
        return get("models/block/twisting_vines.json");
    }

    @Override
    public @Nullable Resource<Model> blockTwistingVinesPlant() {
        return get("models/block/twisting_vines_plant.json");
    }

    @Override
    public @Nullable Resource<Model> blockTwoDeadSeaPickles() {
        return get("models/block/two_dead_sea_pickles.json");
    }

    @Override
    public @Nullable Resource<Model> blockTwoSeaPickles() {
        return get("models/block/two_sea_pickles.json");
    }

    @Override
    public @Nullable Resource<Model> blockTwoSlightlyCrackedTurtleEggs() {
        return get("models/block/two_slightly_cracked_turtle_eggs.json");
    }

    @Override
    public @Nullable Resource<Model> blockTwoTurtleEggs() {
        return get("models/block/two_turtle_eggs.json");
    }

    @Override
    public @Nullable Resource<Model> blockTwoVeryCrackedTurtleEggs() {
        return get("models/block/two_very_cracked_turtle_eggs.json");
    }

    @Override
    public @Nullable Resource<Model> blockVault() {
        return get("models/block/vault.json");
    }

    @Override
    public @Nullable Resource<Model> blockVaultActive() {
        return get("models/block/vault_active.json");
    }

    @Override
    public @Nullable Resource<Model> blockVaultActiveOminous() {
        return get("models/block/vault_active_ominous.json");
    }

    @Override
    public @Nullable Resource<Model> blockVaultEjectingReward() {
        return get("models/block/vault_ejecting_reward.json");
    }

    @Override
    public @Nullable Resource<Model> blockVaultEjectingRewardOminous() {
        return get("models/block/vault_ejecting_reward_ominous.json");
    }

    @Override
    public @Nullable Resource<Model> blockVaultOminous() {
        return get("models/block/vault_ominous.json");
    }

    @Override
    public @Nullable Resource<Model> blockVaultUnlocking() {
        return get("models/block/vault_unlocking.json");
    }

    @Override
    public @Nullable Resource<Model> blockVaultUnlockingOminous() {
        return get("models/block/vault_unlocking_ominous.json");
    }

    @Override
    public @Nullable Resource<Model> blockVerdantFroglight() {
        return get("models/block/verdant_froglight.json");
    }

    @Override
    public @Nullable Resource<Model> blockVerdantFroglightHorizontal() {
        return get("models/block/verdant_froglight_horizontal.json");
    }

    @Override
    public @Nullable Resource<Model> blockVeryCrackedTurtleEgg() {
        return get("models/block/very_cracked_turtle_egg.json");
    }

    @Override
    public @Nullable Resource<Model> blockVine() {
        return get("models/block/vine.json");
    }

    @Override
    public @Nullable Resource<Model> blockWallInventory() {
        return get("models/block/wall_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockWallTorch() {
        return get("models/block/wall_torch.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedButton() {
        return get("models/block/warped_button.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedButtonInventory() {
        return get("models/block/warped_button_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedButtonPressed() {
        return get("models/block/warped_button_pressed.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedDoorBottomLeft() {
        return get("models/block/warped_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedDoorBottomLeftOpen() {
        return get("models/block/warped_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedDoorBottomRight() {
        return get("models/block/warped_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedDoorBottomRightOpen() {
        return get("models/block/warped_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedDoorTopLeft() {
        return get("models/block/warped_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedDoorTopLeftOpen() {
        return get("models/block/warped_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedDoorTopRight() {
        return get("models/block/warped_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedDoorTopRightOpen() {
        return get("models/block/warped_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedFenceGate() {
        return get("models/block/warped_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedFenceGateOpen() {
        return get("models/block/warped_fence_gate_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedFenceGateWall() {
        return get("models/block/warped_fence_gate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedFenceGateWallOpen() {
        return get("models/block/warped_fence_gate_wall_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedFenceInventory() {
        return get("models/block/warped_fence_inventory.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedFencePost() {
        return get("models/block/warped_fence_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedFenceSide() {
        return get("models/block/warped_fence_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedFungus() {
        return get("models/block/warped_fungus.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedHangingSign() {
        return get("models/block/warped_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedHyphae() {
        return get("models/block/warped_hyphae.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedNylium() {
        return get("models/block/warped_nylium.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedPlanks() {
        return get("models/block/warped_planks.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedPressurePlate() {
        return get("models/block/warped_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedPressurePlateDown() {
        return get("models/block/warped_pressure_plate_down.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedRoots() {
        return get("models/block/warped_roots.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedSign() {
        return get("models/block/warped_sign.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedSlab() {
        return get("models/block/warped_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedSlabTop() {
        return get("models/block/warped_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedStairs() {
        return get("models/block/warped_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedStairsInner() {
        return get("models/block/warped_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedStairsOuter() {
        return get("models/block/warped_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedStem() {
        return get("models/block/warped_stem.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedTrapdoorBottom() {
        return get("models/block/warped_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedTrapdoorOpen() {
        return get("models/block/warped_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedTrapdoorTop() {
        return get("models/block/warped_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockWarpedWartBlock() {
        return get("models/block/warped_wart_block.json");
    }

    @Override
    public @Nullable Resource<Model> blockWater() {
        return get("models/block/water.json");
    }

    @Override
    public @Nullable Resource<Model> blockWaterCauldronFull() {
        return get("models/block/water_cauldron_full.json");
    }

    @Override
    public @Nullable Resource<Model> blockWaterCauldronLevel1() {
        return get("models/block/water_cauldron_level1.json");
    }

    @Override
    public @Nullable Resource<Model> blockWaterCauldronLevel2() {
        return get("models/block/water_cauldron_level2.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredChiseledCopper() {
        return get("models/block/weathered_chiseled_copper.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopper() {
        return get("models/block/weathered_copper.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperBulb() {
        return get("models/block/weathered_copper_bulb.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperBulbLit() {
        return get("models/block/weathered_copper_bulb_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperBulbLitPowered() {
        return get("models/block/weathered_copper_bulb_lit_powered.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperBulbPowered() {
        return get("models/block/weathered_copper_bulb_powered.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperDoorBottomLeft() {
        return get("models/block/weathered_copper_door_bottom_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperDoorBottomLeftOpen() {
        return get("models/block/weathered_copper_door_bottom_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperDoorBottomRight() {
        return get("models/block/weathered_copper_door_bottom_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperDoorBottomRightOpen() {
        return get("models/block/weathered_copper_door_bottom_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperDoorTopLeft() {
        return get("models/block/weathered_copper_door_top_left.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperDoorTopLeftOpen() {
        return get("models/block/weathered_copper_door_top_left_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperDoorTopRight() {
        return get("models/block/weathered_copper_door_top_right.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperDoorTopRightOpen() {
        return get("models/block/weathered_copper_door_top_right_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperGrate() {
        return get("models/block/weathered_copper_grate.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperTrapdoorBottom() {
        return get("models/block/weathered_copper_trapdoor_bottom.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperTrapdoorOpen() {
        return get("models/block/weathered_copper_trapdoor_open.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCopperTrapdoorTop() {
        return get("models/block/weathered_copper_trapdoor_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCutCopper() {
        return get("models/block/weathered_cut_copper.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCutCopperSlab() {
        return get("models/block/weathered_cut_copper_slab.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCutCopperSlabTop() {
        return get("models/block/weathered_cut_copper_slab_top.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCutCopperStairs() {
        return get("models/block/weathered_cut_copper_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCutCopperStairsInner() {
        return get("models/block/weathered_cut_copper_stairs_inner.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeatheredCutCopperStairsOuter() {
        return get("models/block/weathered_cut_copper_stairs_outer.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeepingVines() {
        return get("models/block/weeping_vines.json");
    }

    @Override
    public @Nullable Resource<Model> blockWeepingVinesPlant() {
        return get("models/block/weeping_vines_plant.json");
    }

    @Override
    public @Nullable Resource<Model> blockWetSponge() {
        return get("models/block/wet_sponge.json");
    }

    @Override
    public @Nullable Resource<Model> blockWheatStage0() {
        return get("models/block/wheat_stage0.json");
    }

    @Override
    public @Nullable Resource<Model> blockWheatStage1() {
        return get("models/block/wheat_stage1.json");
    }

    @Override
    public @Nullable Resource<Model> blockWheatStage2() {
        return get("models/block/wheat_stage2.json");
    }

    @Override
    public @Nullable Resource<Model> blockWheatStage3() {
        return get("models/block/wheat_stage3.json");
    }

    @Override
    public @Nullable Resource<Model> blockWheatStage4() {
        return get("models/block/wheat_stage4.json");
    }

    @Override
    public @Nullable Resource<Model> blockWheatStage5() {
        return get("models/block/wheat_stage5.json");
    }

    @Override
    public @Nullable Resource<Model> blockWheatStage6() {
        return get("models/block/wheat_stage6.json");
    }

    @Override
    public @Nullable Resource<Model> blockWheatStage7() {
        return get("models/block/wheat_stage7.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteCandleCake() {
        return get("models/block/white_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteCandleCakeLit() {
        return get("models/block/white_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteCandleFourCandles() {
        return get("models/block/white_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteCandleFourCandlesLit() {
        return get("models/block/white_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteCandleOneCandle() {
        return get("models/block/white_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteCandleOneCandleLit() {
        return get("models/block/white_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteCandleThreeCandles() {
        return get("models/block/white_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteCandleThreeCandlesLit() {
        return get("models/block/white_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteCandleTwoCandles() {
        return get("models/block/white_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteCandleTwoCandlesLit() {
        return get("models/block/white_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteCarpet() {
        return get("models/block/white_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteConcrete() {
        return get("models/block/white_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteConcretePowder() {
        return get("models/block/white_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteGlazedTerracotta() {
        return get("models/block/white_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteShulkerBox() {
        return get("models/block/white_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteStainedGlass() {
        return get("models/block/white_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteStainedGlassPaneNoside() {
        return get("models/block/white_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteStainedGlassPaneNosideAlt() {
        return get("models/block/white_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteStainedGlassPanePost() {
        return get("models/block/white_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteStainedGlassPaneSide() {
        return get("models/block/white_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteStainedGlassPaneSideAlt() {
        return get("models/block/white_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteTerracotta() {
        return get("models/block/white_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteTulip() {
        return get("models/block/white_tulip.json");
    }

    @Override
    public @Nullable Resource<Model> blockWhiteWool() {
        return get("models/block/white_wool.json");
    }

    @Override
    public @Nullable Resource<Model> blockWitherRose() {
        return get("models/block/wither_rose.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowCandleCake() {
        return get("models/block/yellow_candle_cake.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowCandleCakeLit() {
        return get("models/block/yellow_candle_cake_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowCandleFourCandles() {
        return get("models/block/yellow_candle_four_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowCandleFourCandlesLit() {
        return get("models/block/yellow_candle_four_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowCandleOneCandle() {
        return get("models/block/yellow_candle_one_candle.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowCandleOneCandleLit() {
        return get("models/block/yellow_candle_one_candle_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowCandleThreeCandles() {
        return get("models/block/yellow_candle_three_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowCandleThreeCandlesLit() {
        return get("models/block/yellow_candle_three_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowCandleTwoCandles() {
        return get("models/block/yellow_candle_two_candles.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowCandleTwoCandlesLit() {
        return get("models/block/yellow_candle_two_candles_lit.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowCarpet() {
        return get("models/block/yellow_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowConcrete() {
        return get("models/block/yellow_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowConcretePowder() {
        return get("models/block/yellow_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowGlazedTerracotta() {
        return get("models/block/yellow_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowShulkerBox() {
        return get("models/block/yellow_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowStainedGlass() {
        return get("models/block/yellow_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowStainedGlassPaneNoside() {
        return get("models/block/yellow_stained_glass_pane_noside.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowStainedGlassPaneNosideAlt() {
        return get("models/block/yellow_stained_glass_pane_noside_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowStainedGlassPanePost() {
        return get("models/block/yellow_stained_glass_pane_post.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowStainedGlassPaneSide() {
        return get("models/block/yellow_stained_glass_pane_side.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowStainedGlassPaneSideAlt() {
        return get("models/block/yellow_stained_glass_pane_side_alt.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowTerracotta() {
        return get("models/block/yellow_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> blockYellowWool() {
        return get("models/block/yellow_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaBoat() {
        return get("models/item/acacia_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaButton() {
        return get("models/item/acacia_button.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaChestBoat() {
        return get("models/item/acacia_chest_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaDoor() {
        return get("models/item/acacia_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaFence() {
        return get("models/item/acacia_fence.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaFenceGate() {
        return get("models/item/acacia_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaHangingSign() {
        return get("models/item/acacia_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaLeaves() {
        return get("models/item/acacia_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaLog() {
        return get("models/item/acacia_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaPlanks() {
        return get("models/item/acacia_planks.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaPressurePlate() {
        return get("models/item/acacia_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaSapling() {
        return get("models/item/acacia_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaSign() {
        return get("models/item/acacia_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaSlab() {
        return get("models/item/acacia_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaStairs() {
        return get("models/item/acacia_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaTrapdoor() {
        return get("models/item/acacia_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemAcaciaWood() {
        return get("models/item/acacia_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemActivatorRail() {
        return get("models/item/activator_rail.json");
    }

    @Override
    public @Nullable Resource<Model> itemAir() {
        return get("models/item/air.json");
    }

    @Override
    public @Nullable Resource<Model> itemAllaySpawnEgg() {
        return get("models/item/allay_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemAllium() {
        return get("models/item/allium.json");
    }

    @Override
    public @Nullable Resource<Model> itemAmethystBlock() {
        return get("models/item/amethyst_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemAmethystBud() {
        return get("models/item/amethyst_bud.json");
    }

    @Override
    public @Nullable Resource<Model> itemAmethystCluster() {
        return get("models/item/amethyst_cluster.json");
    }

    @Override
    public @Nullable Resource<Model> itemAmethystShard() {
        return get("models/item/amethyst_shard.json");
    }

    @Override
    public @Nullable Resource<Model> itemAncientDebris() {
        return get("models/item/ancient_debris.json");
    }

    @Override
    public @Nullable Resource<Model> itemAndesite() {
        return get("models/item/andesite.json");
    }

    @Override
    public @Nullable Resource<Model> itemAndesiteSlab() {
        return get("models/item/andesite_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemAndesiteStairs() {
        return get("models/item/andesite_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemAndesiteWall() {
        return get("models/item/andesite_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemAnglerPotterySherd() {
        return get("models/item/angler_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemAnvil() {
        return get("models/item/anvil.json");
    }

    @Override
    public @Nullable Resource<Model> itemApple() {
        return get("models/item/apple.json");
    }

    @Override
    public @Nullable Resource<Model> itemArcherPotterySherd() {
        return get("models/item/archer_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemArmadilloScute() {
        return get("models/item/armadillo_scute.json");
    }

    @Override
    public @Nullable Resource<Model> itemArmadilloSpawnEgg() {
        return get("models/item/armadillo_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemArmorStand() {
        return get("models/item/armor_stand.json");
    }

    @Override
    public @Nullable Resource<Model> itemArmsUpPotterySherd() {
        return get("models/item/arms_up_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemArrow() {
        return get("models/item/arrow.json");
    }

    @Override
    public @Nullable Resource<Model> itemAxolotlBucket() {
        return get("models/item/axolotl_bucket.json");
    }

    @Override
    public @Nullable Resource<Model> itemAxolotlSpawnEgg() {
        return get("models/item/axolotl_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemAzalea() {
        return get("models/item/azalea.json");
    }

    @Override
    public @Nullable Resource<Model> itemAzaleaLeaves() {
        return get("models/item/azalea_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> itemAzureBluet() {
        return get("models/item/azure_bluet.json");
    }

    @Override
    public @Nullable Resource<Model> itemBakedPotato() {
        return get("models/item/baked_potato.json");
    }

    @Override
    public @Nullable Resource<Model> itemBamboo() {
        return get("models/item/bamboo.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooBlock() {
        return get("models/item/bamboo_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooButton() {
        return get("models/item/bamboo_button.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooChestRaft() {
        return get("models/item/bamboo_chest_raft.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooDoor() {
        return get("models/item/bamboo_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooFence() {
        return get("models/item/bamboo_fence.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooFenceGate() {
        return get("models/item/bamboo_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooHangingSign() {
        return get("models/item/bamboo_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooMosaic() {
        return get("models/item/bamboo_mosaic.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooMosaicSlab() {
        return get("models/item/bamboo_mosaic_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooMosaicStairs() {
        return get("models/item/bamboo_mosaic_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooPlanks() {
        return get("models/item/bamboo_planks.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooPressurePlate() {
        return get("models/item/bamboo_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooRaft() {
        return get("models/item/bamboo_raft.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooSign() {
        return get("models/item/bamboo_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooSlab() {
        return get("models/item/bamboo_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooStairs() {
        return get("models/item/bamboo_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemBambooTrapdoor() {
        return get("models/item/bamboo_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemBarrel() {
        return get("models/item/barrel.json");
    }

    @Override
    public @Nullable Resource<Model> itemBarrier() {
        return get("models/item/barrier.json");
    }

    @Override
    public @Nullable Resource<Model> itemBasalt() {
        return get("models/item/basalt.json");
    }

    @Override
    public @Nullable Resource<Model> itemBatSpawnEgg() {
        return get("models/item/bat_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemBeacon() {
        return get("models/item/beacon.json");
    }

    @Override
    public @Nullable Resource<Model> itemBedrock() {
        return get("models/item/bedrock.json");
    }

    @Override
    public @Nullable Resource<Model> itemBeeNest() {
        return get("models/item/bee_nest.json");
    }

    @Override
    public @Nullable Resource<Model> itemBeeSpawnEgg() {
        return get("models/item/bee_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemBeef() {
        return get("models/item/beef.json");
    }

    @Override
    public @Nullable Resource<Model> itemBeehive() {
        return get("models/item/beehive.json");
    }

    @Override
    public @Nullable Resource<Model> itemBeetroot() {
        return get("models/item/beetroot.json");
    }

    @Override
    public @Nullable Resource<Model> itemBeetrootSeeds() {
        return get("models/item/beetroot_seeds.json");
    }

    @Override
    public @Nullable Resource<Model> itemBeetrootSoup() {
        return get("models/item/beetroot_soup.json");
    }

    @Override
    public @Nullable Resource<Model> itemBell() {
        return get("models/item/bell.json");
    }

    @Override
    public @Nullable Resource<Model> itemBigDripleaf() {
        return get("models/item/big_dripleaf.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchBoat() {
        return get("models/item/birch_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchButton() {
        return get("models/item/birch_button.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchChestBoat() {
        return get("models/item/birch_chest_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchDoor() {
        return get("models/item/birch_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchFence() {
        return get("models/item/birch_fence.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchFenceGate() {
        return get("models/item/birch_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchHangingSign() {
        return get("models/item/birch_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchLeaves() {
        return get("models/item/birch_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchLog() {
        return get("models/item/birch_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchPlanks() {
        return get("models/item/birch_planks.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchPressurePlate() {
        return get("models/item/birch_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchSapling() {
        return get("models/item/birch_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchSign() {
        return get("models/item/birch_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchSlab() {
        return get("models/item/birch_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchStairs() {
        return get("models/item/birch_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchTrapdoor() {
        return get("models/item/birch_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemBirchWood() {
        return get("models/item/birch_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackBanner() {
        return get("models/item/black_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackBed() {
        return get("models/item/black_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackCandle() {
        return get("models/item/black_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackCarpet() {
        return get("models/item/black_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackConcrete() {
        return get("models/item/black_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackConcretePowder() {
        return get("models/item/black_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackDye() {
        return get("models/item/black_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackGlazedTerracotta() {
        return get("models/item/black_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackShulkerBox() {
        return get("models/item/black_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackStainedGlass() {
        return get("models/item/black_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackStainedGlassPane() {
        return get("models/item/black_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackTerracotta() {
        return get("models/item/black_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackWool() {
        return get("models/item/black_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackstone() {
        return get("models/item/blackstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackstoneSlab() {
        return get("models/item/blackstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackstoneStairs() {
        return get("models/item/blackstone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlackstoneWall() {
        return get("models/item/blackstone_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemBladePotterySherd() {
        return get("models/item/blade_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlastFurnace() {
        return get("models/item/blast_furnace.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlazePowder() {
        return get("models/item/blaze_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlazeRod() {
        return get("models/item/blaze_rod.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlazeSpawnEgg() {
        return get("models/item/blaze_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueBanner() {
        return get("models/item/blue_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueBed() {
        return get("models/item/blue_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueCandle() {
        return get("models/item/blue_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueCarpet() {
        return get("models/item/blue_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueConcrete() {
        return get("models/item/blue_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueConcretePowder() {
        return get("models/item/blue_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueDye() {
        return get("models/item/blue_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueGlazedTerracotta() {
        return get("models/item/blue_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueIce() {
        return get("models/item/blue_ice.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueOrchid() {
        return get("models/item/blue_orchid.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueShulkerBox() {
        return get("models/item/blue_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueStainedGlass() {
        return get("models/item/blue_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueStainedGlassPane() {
        return get("models/item/blue_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueTerracotta() {
        return get("models/item/blue_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemBlueWool() {
        return get("models/item/blue_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemBoggedSpawnEgg() {
        return get("models/item/bogged_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemBoltArmorTrimSmithingTemplate() {
        return get("models/item/bolt_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemBone() {
        return get("models/item/bone.json");
    }

    @Override
    public @Nullable Resource<Model> itemBoneBlock() {
        return get("models/item/bone_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemBoneMeal() {
        return get("models/item/bone_meal.json");
    }

    @Override
    public @Nullable Resource<Model> itemBook() {
        return get("models/item/book.json");
    }

    @Override
    public @Nullable Resource<Model> itemBookshelf() {
        return get("models/item/bookshelf.json");
    }

    @Override
    public @Nullable Resource<Model> itemBow() {
        return get("models/item/bow.json");
    }

    @Override
    public @Nullable Resource<Model> itemBowPulling0() {
        return get("models/item/bow_pulling_0.json");
    }

    @Override
    public @Nullable Resource<Model> itemBowPulling1() {
        return get("models/item/bow_pulling_1.json");
    }

    @Override
    public @Nullable Resource<Model> itemBowPulling2() {
        return get("models/item/bow_pulling_2.json");
    }

    @Override
    public @Nullable Resource<Model> itemBowl() {
        return get("models/item/bowl.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrainCoral() {
        return get("models/item/brain_coral.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrainCoralBlock() {
        return get("models/item/brain_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrainCoralFan() {
        return get("models/item/brain_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> itemBread() {
        return get("models/item/bread.json");
    }

    @Override
    public @Nullable Resource<Model> itemBreezeRod() {
        return get("models/item/breeze_rod.json");
    }

    @Override
    public @Nullable Resource<Model> itemBreezeSpawnEgg() {
        return get("models/item/breeze_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrewerPotterySherd() {
        return get("models/item/brewer_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrewingStand() {
        return get("models/item/brewing_stand.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrick() {
        return get("models/item/brick.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrickSlab() {
        return get("models/item/brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrickStairs() {
        return get("models/item/brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrickWall() {
        return get("models/item/brick_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemBricks() {
        return get("models/item/bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrokenElytra() {
        return get("models/item/broken_elytra.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownBanner() {
        return get("models/item/brown_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownBed() {
        return get("models/item/brown_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownCandle() {
        return get("models/item/brown_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownCarpet() {
        return get("models/item/brown_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownConcrete() {
        return get("models/item/brown_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownConcretePowder() {
        return get("models/item/brown_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownDye() {
        return get("models/item/brown_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownGlazedTerracotta() {
        return get("models/item/brown_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownMushroom() {
        return get("models/item/brown_mushroom.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownMushroomBlock() {
        return get("models/item/brown_mushroom_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownShulkerBox() {
        return get("models/item/brown_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownStainedGlass() {
        return get("models/item/brown_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownStainedGlassPane() {
        return get("models/item/brown_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownTerracotta() {
        return get("models/item/brown_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrownWool() {
        return get("models/item/brown_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrush() {
        return get("models/item/brush.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrushBrushing0() {
        return get("models/item/brush_brushing_0.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrushBrushing1() {
        return get("models/item/brush_brushing_1.json");
    }

    @Override
    public @Nullable Resource<Model> itemBrushBrushing2() {
        return get("models/item/brush_brushing_2.json");
    }

    @Override
    public @Nullable Resource<Model> itemBubbleCoral() {
        return get("models/item/bubble_coral.json");
    }

    @Override
    public @Nullable Resource<Model> itemBubbleCoralBlock() {
        return get("models/item/bubble_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemBubbleCoralFan() {
        return get("models/item/bubble_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> itemBucket() {
        return get("models/item/bucket.json");
    }

    @Override
    public @Nullable Resource<Model> itemBuddingAmethyst() {
        return get("models/item/budding_amethyst.json");
    }

    @Override
    public @Nullable Resource<Model> itemBundle() {
        return get("models/item/bundle.json");
    }

    @Override
    public @Nullable Resource<Model> itemBundleFilled() {
        return get("models/item/bundle_filled.json");
    }

    @Override
    public @Nullable Resource<Model> itemBurnPotterySherd() {
        return get("models/item/burn_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemCactus() {
        return get("models/item/cactus.json");
    }

    @Override
    public @Nullable Resource<Model> itemCake() {
        return get("models/item/cake.json");
    }

    @Override
    public @Nullable Resource<Model> itemCalcite() {
        return get("models/item/calcite.json");
    }

    @Override
    public @Nullable Resource<Model> itemCalibratedSculkSensor() {
        return get("models/item/calibrated_sculk_sensor.json");
    }

    @Override
    public @Nullable Resource<Model> itemCamelSpawnEgg() {
        return get("models/item/camel_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemCampfire() {
        return get("models/item/campfire.json");
    }

    @Override
    public @Nullable Resource<Model> itemCandle() {
        return get("models/item/candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemCarrot() {
        return get("models/item/carrot.json");
    }

    @Override
    public @Nullable Resource<Model> itemCarrotOnAStick() {
        return get("models/item/carrot_on_a_stick.json");
    }

    @Override
    public @Nullable Resource<Model> itemCartographyTable() {
        return get("models/item/cartography_table.json");
    }

    @Override
    public @Nullable Resource<Model> itemCarvedPumpkin() {
        return get("models/item/carved_pumpkin.json");
    }

    @Override
    public @Nullable Resource<Model> itemCatSpawnEgg() {
        return get("models/item/cat_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemCauldron() {
        return get("models/item/cauldron.json");
    }

    @Override
    public @Nullable Resource<Model> itemCaveSpiderSpawnEgg() {
        return get("models/item/cave_spider_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemChain() {
        return get("models/item/chain.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainCommandBlock() {
        return get("models/item/chain_command_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailBoots() {
        return get("models/item/chainmail_boots.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailBootsAmethystTrim() {
        return get("models/item/chainmail_boots_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailBootsCopperTrim() {
        return get("models/item/chainmail_boots_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailBootsDiamondTrim() {
        return get("models/item/chainmail_boots_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailBootsEmeraldTrim() {
        return get("models/item/chainmail_boots_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailBootsGoldTrim() {
        return get("models/item/chainmail_boots_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailBootsIronTrim() {
        return get("models/item/chainmail_boots_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailBootsLapisTrim() {
        return get("models/item/chainmail_boots_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailBootsNetheriteTrim() {
        return get("models/item/chainmail_boots_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailBootsQuartzTrim() {
        return get("models/item/chainmail_boots_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailBootsRedstoneTrim() {
        return get("models/item/chainmail_boots_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailChestplate() {
        return get("models/item/chainmail_chestplate.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailChestplateAmethystTrim() {
        return get("models/item/chainmail_chestplate_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailChestplateCopperTrim() {
        return get("models/item/chainmail_chestplate_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailChestplateDiamondTrim() {
        return get("models/item/chainmail_chestplate_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailChestplateEmeraldTrim() {
        return get("models/item/chainmail_chestplate_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailChestplateGoldTrim() {
        return get("models/item/chainmail_chestplate_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailChestplateIronTrim() {
        return get("models/item/chainmail_chestplate_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailChestplateLapisTrim() {
        return get("models/item/chainmail_chestplate_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailChestplateNetheriteTrim() {
        return get("models/item/chainmail_chestplate_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailChestplateQuartzTrim() {
        return get("models/item/chainmail_chestplate_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailChestplateRedstoneTrim() {
        return get("models/item/chainmail_chestplate_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailHelmet() {
        return get("models/item/chainmail_helmet.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailHelmetAmethystTrim() {
        return get("models/item/chainmail_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailHelmetCopperTrim() {
        return get("models/item/chainmail_helmet_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailHelmetDiamondTrim() {
        return get("models/item/chainmail_helmet_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailHelmetEmeraldTrim() {
        return get("models/item/chainmail_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailHelmetGoldTrim() {
        return get("models/item/chainmail_helmet_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailHelmetIronTrim() {
        return get("models/item/chainmail_helmet_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailHelmetLapisTrim() {
        return get("models/item/chainmail_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailHelmetNetheriteTrim() {
        return get("models/item/chainmail_helmet_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailHelmetQuartzTrim() {
        return get("models/item/chainmail_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailHelmetRedstoneTrim() {
        return get("models/item/chainmail_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailLeggings() {
        return get("models/item/chainmail_leggings.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailLeggingsAmethystTrim() {
        return get("models/item/chainmail_leggings_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailLeggingsCopperTrim() {
        return get("models/item/chainmail_leggings_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailLeggingsDiamondTrim() {
        return get("models/item/chainmail_leggings_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailLeggingsEmeraldTrim() {
        return get("models/item/chainmail_leggings_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailLeggingsGoldTrim() {
        return get("models/item/chainmail_leggings_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailLeggingsIronTrim() {
        return get("models/item/chainmail_leggings_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailLeggingsLapisTrim() {
        return get("models/item/chainmail_leggings_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailLeggingsNetheriteTrim() {
        return get("models/item/chainmail_leggings_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailLeggingsQuartzTrim() {
        return get("models/item/chainmail_leggings_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemChainmailLeggingsRedstoneTrim() {
        return get("models/item/chainmail_leggings_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemCharcoal() {
        return get("models/item/charcoal.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryBoat() {
        return get("models/item/cherry_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryButton() {
        return get("models/item/cherry_button.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryChestBoat() {
        return get("models/item/cherry_chest_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryDoor() {
        return get("models/item/cherry_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryFence() {
        return get("models/item/cherry_fence.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryFenceGate() {
        return get("models/item/cherry_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryHangingSign() {
        return get("models/item/cherry_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryLeaves() {
        return get("models/item/cherry_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryLog() {
        return get("models/item/cherry_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryPlanks() {
        return get("models/item/cherry_planks.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryPressurePlate() {
        return get("models/item/cherry_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherrySapling() {
        return get("models/item/cherry_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherrySign() {
        return get("models/item/cherry_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherrySlab() {
        return get("models/item/cherry_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryStairs() {
        return get("models/item/cherry_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryTrapdoor() {
        return get("models/item/cherry_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemCherryWood() {
        return get("models/item/cherry_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemChest() {
        return get("models/item/chest.json");
    }

    @Override
    public @Nullable Resource<Model> itemChestMinecart() {
        return get("models/item/chest_minecart.json");
    }

    @Override
    public @Nullable Resource<Model> itemChicken() {
        return get("models/item/chicken.json");
    }

    @Override
    public @Nullable Resource<Model> itemChickenSpawnEgg() {
        return get("models/item/chicken_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemChippedAnvil() {
        return get("models/item/chipped_anvil.json");
    }

    @Override
    public @Nullable Resource<Model> itemChiseledBookshelf() {
        return get("models/item/chiseled_bookshelf.json");
    }

    @Override
    public @Nullable Resource<Model> itemChiseledCopper() {
        return get("models/item/chiseled_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemChiseledDeepslate() {
        return get("models/item/chiseled_deepslate.json");
    }

    @Override
    public @Nullable Resource<Model> itemChiseledNetherBricks() {
        return get("models/item/chiseled_nether_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemChiseledPolishedBlackstone() {
        return get("models/item/chiseled_polished_blackstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemChiseledQuartzBlock() {
        return get("models/item/chiseled_quartz_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemChiseledRedSandstone() {
        return get("models/item/chiseled_red_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemChiseledSandstone() {
        return get("models/item/chiseled_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemChiseledStoneBricks() {
        return get("models/item/chiseled_stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemChiseledTuff() {
        return get("models/item/chiseled_tuff.json");
    }

    @Override
    public @Nullable Resource<Model> itemChiseledTuffBricks() {
        return get("models/item/chiseled_tuff_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemChorusFlower() {
        return get("models/item/chorus_flower.json");
    }

    @Override
    public @Nullable Resource<Model> itemChorusFruit() {
        return get("models/item/chorus_fruit.json");
    }

    @Override
    public @Nullable Resource<Model> itemChorusPlant() {
        return get("models/item/chorus_plant.json");
    }

    @Override
    public @Nullable Resource<Model> itemClay() {
        return get("models/item/clay.json");
    }

    @Override
    public @Nullable Resource<Model> itemClayBall() {
        return get("models/item/clay_ball.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock() {
        return get("models/item/clock.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock01() {
        return get("models/item/clock_01.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock02() {
        return get("models/item/clock_02.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock03() {
        return get("models/item/clock_03.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock04() {
        return get("models/item/clock_04.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock05() {
        return get("models/item/clock_05.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock06() {
        return get("models/item/clock_06.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock07() {
        return get("models/item/clock_07.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock08() {
        return get("models/item/clock_08.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock09() {
        return get("models/item/clock_09.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock10() {
        return get("models/item/clock_10.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock11() {
        return get("models/item/clock_11.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock12() {
        return get("models/item/clock_12.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock13() {
        return get("models/item/clock_13.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock14() {
        return get("models/item/clock_14.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock15() {
        return get("models/item/clock_15.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock16() {
        return get("models/item/clock_16.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock17() {
        return get("models/item/clock_17.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock18() {
        return get("models/item/clock_18.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock19() {
        return get("models/item/clock_19.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock20() {
        return get("models/item/clock_20.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock21() {
        return get("models/item/clock_21.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock22() {
        return get("models/item/clock_22.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock23() {
        return get("models/item/clock_23.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock24() {
        return get("models/item/clock_24.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock25() {
        return get("models/item/clock_25.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock26() {
        return get("models/item/clock_26.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock27() {
        return get("models/item/clock_27.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock28() {
        return get("models/item/clock_28.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock29() {
        return get("models/item/clock_29.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock30() {
        return get("models/item/clock_30.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock31() {
        return get("models/item/clock_31.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock32() {
        return get("models/item/clock_32.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock33() {
        return get("models/item/clock_33.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock34() {
        return get("models/item/clock_34.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock35() {
        return get("models/item/clock_35.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock36() {
        return get("models/item/clock_36.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock37() {
        return get("models/item/clock_37.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock38() {
        return get("models/item/clock_38.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock39() {
        return get("models/item/clock_39.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock40() {
        return get("models/item/clock_40.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock41() {
        return get("models/item/clock_41.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock42() {
        return get("models/item/clock_42.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock43() {
        return get("models/item/clock_43.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock44() {
        return get("models/item/clock_44.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock45() {
        return get("models/item/clock_45.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock46() {
        return get("models/item/clock_46.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock47() {
        return get("models/item/clock_47.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock48() {
        return get("models/item/clock_48.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock49() {
        return get("models/item/clock_49.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock50() {
        return get("models/item/clock_50.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock51() {
        return get("models/item/clock_51.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock52() {
        return get("models/item/clock_52.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock53() {
        return get("models/item/clock_53.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock54() {
        return get("models/item/clock_54.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock55() {
        return get("models/item/clock_55.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock56() {
        return get("models/item/clock_56.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock57() {
        return get("models/item/clock_57.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock58() {
        return get("models/item/clock_58.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock59() {
        return get("models/item/clock_59.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock60() {
        return get("models/item/clock_60.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock61() {
        return get("models/item/clock_61.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock62() {
        return get("models/item/clock_62.json");
    }

    @Override
    public @Nullable Resource<Model> itemClock63() {
        return get("models/item/clock_63.json");
    }

    @Override
    public @Nullable Resource<Model> itemCoal() {
        return get("models/item/coal.json");
    }

    @Override
    public @Nullable Resource<Model> itemCoalBlock() {
        return get("models/item/coal_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemCoalOre() {
        return get("models/item/coal_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemCoarseDirt() {
        return get("models/item/coarse_dirt.json");
    }

    @Override
    public @Nullable Resource<Model> itemCoastArmorTrimSmithingTemplate() {
        return get("models/item/coast_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemCobbledDeepslate() {
        return get("models/item/cobbled_deepslate.json");
    }

    @Override
    public @Nullable Resource<Model> itemCobbledDeepslateSlab() {
        return get("models/item/cobbled_deepslate_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemCobbledDeepslateStairs() {
        return get("models/item/cobbled_deepslate_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemCobbledDeepslateWall() {
        return get("models/item/cobbled_deepslate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemCobblestone() {
        return get("models/item/cobblestone.json");
    }

    @Override
    public @Nullable Resource<Model> itemCobblestoneSlab() {
        return get("models/item/cobblestone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemCobblestoneStairs() {
        return get("models/item/cobblestone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemCobblestoneWall() {
        return get("models/item/cobblestone_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemCobweb() {
        return get("models/item/cobweb.json");
    }

    @Override
    public @Nullable Resource<Model> itemCocoaBeans() {
        return get("models/item/cocoa_beans.json");
    }

    @Override
    public @Nullable Resource<Model> itemCod() {
        return get("models/item/cod.json");
    }

    @Override
    public @Nullable Resource<Model> itemCodBucket() {
        return get("models/item/cod_bucket.json");
    }

    @Override
    public @Nullable Resource<Model> itemCodSpawnEgg() {
        return get("models/item/cod_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemCommandBlock() {
        return get("models/item/command_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemCommandBlockMinecart() {
        return get("models/item/command_block_minecart.json");
    }

    @Override
    public @Nullable Resource<Model> itemComparator() {
        return get("models/item/comparator.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass() {
        return get("models/item/compass.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass00() {
        return get("models/item/compass_00.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass01() {
        return get("models/item/compass_01.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass02() {
        return get("models/item/compass_02.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass03() {
        return get("models/item/compass_03.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass04() {
        return get("models/item/compass_04.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass05() {
        return get("models/item/compass_05.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass06() {
        return get("models/item/compass_06.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass07() {
        return get("models/item/compass_07.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass08() {
        return get("models/item/compass_08.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass09() {
        return get("models/item/compass_09.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass10() {
        return get("models/item/compass_10.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass11() {
        return get("models/item/compass_11.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass12() {
        return get("models/item/compass_12.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass13() {
        return get("models/item/compass_13.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass14() {
        return get("models/item/compass_14.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass15() {
        return get("models/item/compass_15.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass17() {
        return get("models/item/compass_17.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass18() {
        return get("models/item/compass_18.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass19() {
        return get("models/item/compass_19.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass20() {
        return get("models/item/compass_20.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass21() {
        return get("models/item/compass_21.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass22() {
        return get("models/item/compass_22.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass23() {
        return get("models/item/compass_23.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass24() {
        return get("models/item/compass_24.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass25() {
        return get("models/item/compass_25.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass26() {
        return get("models/item/compass_26.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass27() {
        return get("models/item/compass_27.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass28() {
        return get("models/item/compass_28.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass29() {
        return get("models/item/compass_29.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass30() {
        return get("models/item/compass_30.json");
    }

    @Override
    public @Nullable Resource<Model> itemCompass31() {
        return get("models/item/compass_31.json");
    }

    @Override
    public @Nullable Resource<Model> itemComposter() {
        return get("models/item/composter.json");
    }

    @Override
    public @Nullable Resource<Model> itemConduit() {
        return get("models/item/conduit.json");
    }

    @Override
    public @Nullable Resource<Model> itemCookedBeef() {
        return get("models/item/cooked_beef.json");
    }

    @Override
    public @Nullable Resource<Model> itemCookedChicken() {
        return get("models/item/cooked_chicken.json");
    }

    @Override
    public @Nullable Resource<Model> itemCookedCod() {
        return get("models/item/cooked_cod.json");
    }

    @Override
    public @Nullable Resource<Model> itemCookedMutton() {
        return get("models/item/cooked_mutton.json");
    }

    @Override
    public @Nullable Resource<Model> itemCookedPorkchop() {
        return get("models/item/cooked_porkchop.json");
    }

    @Override
    public @Nullable Resource<Model> itemCookedRabbit() {
        return get("models/item/cooked_rabbit.json");
    }

    @Override
    public @Nullable Resource<Model> itemCookedSalmon() {
        return get("models/item/cooked_salmon.json");
    }

    @Override
    public @Nullable Resource<Model> itemCookie() {
        return get("models/item/cookie.json");
    }

    @Override
    public @Nullable Resource<Model> itemCopperBlock() {
        return get("models/item/copper_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemCopperBulb() {
        return get("models/item/copper_bulb.json");
    }

    @Override
    public @Nullable Resource<Model> itemCopperDoor() {
        return get("models/item/copper_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemCopperGrate() {
        return get("models/item/copper_grate.json");
    }

    @Override
    public @Nullable Resource<Model> itemCopperIngot() {
        return get("models/item/copper_ingot.json");
    }

    @Override
    public @Nullable Resource<Model> itemCopperOre() {
        return get("models/item/copper_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemCopperTrapdoor() {
        return get("models/item/copper_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemCornflower() {
        return get("models/item/cornflower.json");
    }

    @Override
    public @Nullable Resource<Model> itemCowSpawnEgg() {
        return get("models/item/cow_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrackedDeepslateBricks() {
        return get("models/item/cracked_deepslate_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrackedDeepslateTiles() {
        return get("models/item/cracked_deepslate_tiles.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrackedNetherBricks() {
        return get("models/item/cracked_nether_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrackedPolishedBlackstoneBricks() {
        return get("models/item/cracked_polished_blackstone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrackedStoneBricks() {
        return get("models/item/cracked_stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrafter() {
        return get("models/item/crafter.json");
    }

    @Override
    public @Nullable Resource<Model> itemCraftingTable() {
        return get("models/item/crafting_table.json");
    }

    @Override
    public @Nullable Resource<Model> itemCreeperBannerPattern() {
        return get("models/item/creeper_banner_pattern.json");
    }

    @Override
    public @Nullable Resource<Model> itemCreeperHead() {
        return get("models/item/creeper_head.json");
    }

    @Override
    public @Nullable Resource<Model> itemCreeperSpawnEgg() {
        return get("models/item/creeper_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonButton() {
        return get("models/item/crimson_button.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonDoor() {
        return get("models/item/crimson_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonFence() {
        return get("models/item/crimson_fence.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonFenceGate() {
        return get("models/item/crimson_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonFungus() {
        return get("models/item/crimson_fungus.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonHangingSign() {
        return get("models/item/crimson_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonHyphae() {
        return get("models/item/crimson_hyphae.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonNylium() {
        return get("models/item/crimson_nylium.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonPlanks() {
        return get("models/item/crimson_planks.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonPressurePlate() {
        return get("models/item/crimson_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonRoots() {
        return get("models/item/crimson_roots.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonSign() {
        return get("models/item/crimson_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonSlab() {
        return get("models/item/crimson_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonStairs() {
        return get("models/item/crimson_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonStem() {
        return get("models/item/crimson_stem.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrimsonTrapdoor() {
        return get("models/item/crimson_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrossbow() {
        return get("models/item/crossbow.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrossbowArrow() {
        return get("models/item/crossbow_arrow.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrossbowFirework() {
        return get("models/item/crossbow_firework.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrossbowPulling0() {
        return get("models/item/crossbow_pulling_0.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrossbowPulling1() {
        return get("models/item/crossbow_pulling_1.json");
    }

    @Override
    public @Nullable Resource<Model> itemCrossbowPulling2() {
        return get("models/item/crossbow_pulling_2.json");
    }

    @Override
    public @Nullable Resource<Model> itemCryingObsidian() {
        return get("models/item/crying_obsidian.json");
    }

    @Override
    public @Nullable Resource<Model> itemCutCopper() {
        return get("models/item/cut_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemCutCopperSlab() {
        return get("models/item/cut_copper_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemCutCopperStairs() {
        return get("models/item/cut_copper_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemCutRedSandstone() {
        return get("models/item/cut_red_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemCutRedSandstoneSlab() {
        return get("models/item/cut_red_sandstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemCutSandstone() {
        return get("models/item/cut_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemCutSandstoneSlab() {
        return get("models/item/cut_sandstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemCyanBanner() {
        return get("models/item/cyan_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemCyanBed() {
        return get("models/item/cyan_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemCyanCandle() {
        return get("models/item/cyan_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemCyanCarpet() {
        return get("models/item/cyan_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemCyanConcrete() {
        return get("models/item/cyan_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemCyanConcretePowder() {
        return get("models/item/cyan_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemCyanDye() {
        return get("models/item/cyan_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemCyanGlazedTerracotta() {
        return get("models/item/cyan_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemCyanShulkerBox() {
        return get("models/item/cyan_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemCyanStainedGlass() {
        return get("models/item/cyan_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemCyanStainedGlassPane() {
        return get("models/item/cyan_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemCyanTerracotta() {
        return get("models/item/cyan_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemCyanWool() {
        return get("models/item/cyan_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemDamagedAnvil() {
        return get("models/item/damaged_anvil.json");
    }

    @Override
    public @Nullable Resource<Model> itemDandelion() {
        return get("models/item/dandelion.json");
    }

    @Override
    public @Nullable Resource<Model> itemDangerPotterySherd() {
        return get("models/item/danger_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakBoat() {
        return get("models/item/dark_oak_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakButton() {
        return get("models/item/dark_oak_button.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakChestBoat() {
        return get("models/item/dark_oak_chest_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakDoor() {
        return get("models/item/dark_oak_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakFence() {
        return get("models/item/dark_oak_fence.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakFenceGate() {
        return get("models/item/dark_oak_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakHangingSign() {
        return get("models/item/dark_oak_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakLeaves() {
        return get("models/item/dark_oak_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakLog() {
        return get("models/item/dark_oak_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakPlanks() {
        return get("models/item/dark_oak_planks.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakPressurePlate() {
        return get("models/item/dark_oak_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakSapling() {
        return get("models/item/dark_oak_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakSign() {
        return get("models/item/dark_oak_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakSlab() {
        return get("models/item/dark_oak_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakStairs() {
        return get("models/item/dark_oak_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakTrapdoor() {
        return get("models/item/dark_oak_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkOakWood() {
        return get("models/item/dark_oak_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkPrismarine() {
        return get("models/item/dark_prismarine.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkPrismarineSlab() {
        return get("models/item/dark_prismarine_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemDarkPrismarineStairs() {
        return get("models/item/dark_prismarine_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemDaylightDetector() {
        return get("models/item/daylight_detector.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadBrainCoral() {
        return get("models/item/dead_brain_coral.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadBrainCoralBlock() {
        return get("models/item/dead_brain_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadBrainCoralFan() {
        return get("models/item/dead_brain_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadBubbleCoral() {
        return get("models/item/dead_bubble_coral.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadBubbleCoralBlock() {
        return get("models/item/dead_bubble_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadBubbleCoralFan() {
        return get("models/item/dead_bubble_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadBush() {
        return get("models/item/dead_bush.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadFireCoral() {
        return get("models/item/dead_fire_coral.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadFireCoralBlock() {
        return get("models/item/dead_fire_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadFireCoralFan() {
        return get("models/item/dead_fire_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadHornCoral() {
        return get("models/item/dead_horn_coral.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadHornCoralBlock() {
        return get("models/item/dead_horn_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadHornCoralFan() {
        return get("models/item/dead_horn_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadTubeCoral() {
        return get("models/item/dead_tube_coral.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadTubeCoralBlock() {
        return get("models/item/dead_tube_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeadTubeCoralFan() {
        return get("models/item/dead_tube_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> itemDebugStick() {
        return get("models/item/debug_stick.json");
    }

    @Override
    public @Nullable Resource<Model> itemDecoratedPot() {
        return get("models/item/decorated_pot.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslate() {
        return get("models/item/deepslate.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateBrickSlab() {
        return get("models/item/deepslate_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateBrickStairs() {
        return get("models/item/deepslate_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateBrickWall() {
        return get("models/item/deepslate_brick_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateBricks() {
        return get("models/item/deepslate_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateCoalOre() {
        return get("models/item/deepslate_coal_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateCopperOre() {
        return get("models/item/deepslate_copper_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateDiamondOre() {
        return get("models/item/deepslate_diamond_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateEmeraldOre() {
        return get("models/item/deepslate_emerald_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateGoldOre() {
        return get("models/item/deepslate_gold_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateIronOre() {
        return get("models/item/deepslate_iron_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateLapisOre() {
        return get("models/item/deepslate_lapis_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateRedstoneOre() {
        return get("models/item/deepslate_redstone_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateTileSlab() {
        return get("models/item/deepslate_tile_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateTileStairs() {
        return get("models/item/deepslate_tile_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateTileWall() {
        return get("models/item/deepslate_tile_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemDeepslateTiles() {
        return get("models/item/deepslate_tiles.json");
    }

    @Override
    public @Nullable Resource<Model> itemDetectorRail() {
        return get("models/item/detector_rail.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamond() {
        return get("models/item/diamond.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondAxe() {
        return get("models/item/diamond_axe.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondBlock() {
        return get("models/item/diamond_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondBoots() {
        return get("models/item/diamond_boots.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondBootsAmethystTrim() {
        return get("models/item/diamond_boots_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondBootsCopperTrim() {
        return get("models/item/diamond_boots_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondBootsDiamondDarkerTrim() {
        return get("models/item/diamond_boots_diamond_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondBootsEmeraldTrim() {
        return get("models/item/diamond_boots_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondBootsGoldTrim() {
        return get("models/item/diamond_boots_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondBootsIronTrim() {
        return get("models/item/diamond_boots_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondBootsLapisTrim() {
        return get("models/item/diamond_boots_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondBootsNetheriteTrim() {
        return get("models/item/diamond_boots_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondBootsQuartzTrim() {
        return get("models/item/diamond_boots_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondBootsRedstoneTrim() {
        return get("models/item/diamond_boots_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondChestplate() {
        return get("models/item/diamond_chestplate.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondChestplateAmethystTrim() {
        return get("models/item/diamond_chestplate_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondChestplateCopperTrim() {
        return get("models/item/diamond_chestplate_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondChestplateDiamondDarkerTrim() {
        return get("models/item/diamond_chestplate_diamond_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondChestplateEmeraldTrim() {
        return get("models/item/diamond_chestplate_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondChestplateGoldTrim() {
        return get("models/item/diamond_chestplate_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondChestplateIronTrim() {
        return get("models/item/diamond_chestplate_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondChestplateLapisTrim() {
        return get("models/item/diamond_chestplate_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondChestplateNetheriteTrim() {
        return get("models/item/diamond_chestplate_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondChestplateQuartzTrim() {
        return get("models/item/diamond_chestplate_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondChestplateRedstoneTrim() {
        return get("models/item/diamond_chestplate_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondHelmet() {
        return get("models/item/diamond_helmet.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondHelmetAmethystTrim() {
        return get("models/item/diamond_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondHelmetCopperTrim() {
        return get("models/item/diamond_helmet_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondHelmetDiamondDarkerTrim() {
        return get("models/item/diamond_helmet_diamond_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondHelmetEmeraldTrim() {
        return get("models/item/diamond_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondHelmetGoldTrim() {
        return get("models/item/diamond_helmet_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondHelmetIronTrim() {
        return get("models/item/diamond_helmet_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondHelmetLapisTrim() {
        return get("models/item/diamond_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondHelmetNetheriteTrim() {
        return get("models/item/diamond_helmet_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondHelmetQuartzTrim() {
        return get("models/item/diamond_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondHelmetRedstoneTrim() {
        return get("models/item/diamond_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondHoe() {
        return get("models/item/diamond_hoe.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondHorseArmor() {
        return get("models/item/diamond_horse_armor.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondLeggings() {
        return get("models/item/diamond_leggings.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondLeggingsAmethystTrim() {
        return get("models/item/diamond_leggings_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondLeggingsCopperTrim() {
        return get("models/item/diamond_leggings_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondLeggingsDiamondDarkerTrim() {
        return get("models/item/diamond_leggings_diamond_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondLeggingsEmeraldTrim() {
        return get("models/item/diamond_leggings_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondLeggingsGoldTrim() {
        return get("models/item/diamond_leggings_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondLeggingsIronTrim() {
        return get("models/item/diamond_leggings_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondLeggingsLapisTrim() {
        return get("models/item/diamond_leggings_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondLeggingsNetheriteTrim() {
        return get("models/item/diamond_leggings_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondLeggingsQuartzTrim() {
        return get("models/item/diamond_leggings_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondLeggingsRedstoneTrim() {
        return get("models/item/diamond_leggings_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondOre() {
        return get("models/item/diamond_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondPickaxe() {
        return get("models/item/diamond_pickaxe.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondShovel() {
        return get("models/item/diamond_shovel.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiamondSword() {
        return get("models/item/diamond_sword.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiorite() {
        return get("models/item/diorite.json");
    }

    @Override
    public @Nullable Resource<Model> itemDioriteSlab() {
        return get("models/item/diorite_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemDioriteStairs() {
        return get("models/item/diorite_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemDioriteWall() {
        return get("models/item/diorite_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemDirt() {
        return get("models/item/dirt.json");
    }

    @Override
    public @Nullable Resource<Model> itemDirtPath() {
        return get("models/item/dirt_path.json");
    }

    @Override
    public @Nullable Resource<Model> itemDiscFragment5() {
        return get("models/item/disc_fragment_5.json");
    }

    @Override
    public @Nullable Resource<Model> itemDispenser() {
        return get("models/item/dispenser.json");
    }

    @Override
    public @Nullable Resource<Model> itemDolphinSpawnEgg() {
        return get("models/item/dolphin_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemDonkeySpawnEgg() {
        return get("models/item/donkey_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemDragonBreath() {
        return get("models/item/dragon_breath.json");
    }

    @Override
    public @Nullable Resource<Model> itemDragonEgg() {
        return get("models/item/dragon_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemDragonHead() {
        return get("models/item/dragon_head.json");
    }

    @Override
    public @Nullable Resource<Model> itemDriedKelp() {
        return get("models/item/dried_kelp.json");
    }

    @Override
    public @Nullable Resource<Model> itemDriedKelpBlock() {
        return get("models/item/dried_kelp_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemDripstoneBlock() {
        return get("models/item/dripstone_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemDropper() {
        return get("models/item/dropper.json");
    }

    @Override
    public @Nullable Resource<Model> itemDrownedSpawnEgg() {
        return get("models/item/drowned_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemDuneArmorTrimSmithingTemplate() {
        return get("models/item/dune_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemEchoShard() {
        return get("models/item/echo_shard.json");
    }

    @Override
    public @Nullable Resource<Model> itemEgg() {
        return get("models/item/egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemElderGuardianSpawnEgg() {
        return get("models/item/elder_guardian_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemElytra() {
        return get("models/item/elytra.json");
    }

    @Override
    public @Nullable Resource<Model> itemEmerald() {
        return get("models/item/emerald.json");
    }

    @Override
    public @Nullable Resource<Model> itemEmeraldBlock() {
        return get("models/item/emerald_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemEmeraldOre() {
        return get("models/item/emerald_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemEnchantedBook() {
        return get("models/item/enchanted_book.json");
    }

    @Override
    public @Nullable Resource<Model> itemEnchantedGoldenApple() {
        return get("models/item/enchanted_golden_apple.json");
    }

    @Override
    public @Nullable Resource<Model> itemEnchantingTable() {
        return get("models/item/enchanting_table.json");
    }

    @Override
    public @Nullable Resource<Model> itemEndCrystal() {
        return get("models/item/end_crystal.json");
    }

    @Override
    public @Nullable Resource<Model> itemEndPortalFrame() {
        return get("models/item/end_portal_frame.json");
    }

    @Override
    public @Nullable Resource<Model> itemEndRod() {
        return get("models/item/end_rod.json");
    }

    @Override
    public @Nullable Resource<Model> itemEndStone() {
        return get("models/item/end_stone.json");
    }

    @Override
    public @Nullable Resource<Model> itemEndStoneBrickSlab() {
        return get("models/item/end_stone_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemEndStoneBrickStairs() {
        return get("models/item/end_stone_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemEndStoneBrickWall() {
        return get("models/item/end_stone_brick_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemEndStoneBricks() {
        return get("models/item/end_stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemEnderChest() {
        return get("models/item/ender_chest.json");
    }

    @Override
    public @Nullable Resource<Model> itemEnderDragonSpawnEgg() {
        return get("models/item/ender_dragon_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemEnderEye() {
        return get("models/item/ender_eye.json");
    }

    @Override
    public @Nullable Resource<Model> itemEnderPearl() {
        return get("models/item/ender_pearl.json");
    }

    @Override
    public @Nullable Resource<Model> itemEndermanSpawnEgg() {
        return get("models/item/enderman_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemEndermiteSpawnEgg() {
        return get("models/item/endermite_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemEvokerSpawnEgg() {
        return get("models/item/evoker_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemExperienceBottle() {
        return get("models/item/experience_bottle.json");
    }

    @Override
    public @Nullable Resource<Model> itemExplorerPotterySherd() {
        return get("models/item/explorer_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemExposedChiseledCopper() {
        return get("models/item/exposed_chiseled_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemExposedCopper() {
        return get("models/item/exposed_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemExposedCopperBulb() {
        return get("models/item/exposed_copper_bulb.json");
    }

    @Override
    public @Nullable Resource<Model> itemExposedCopperDoor() {
        return get("models/item/exposed_copper_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemExposedCopperGrate() {
        return get("models/item/exposed_copper_grate.json");
    }

    @Override
    public @Nullable Resource<Model> itemExposedCopperTrapdoor() {
        return get("models/item/exposed_copper_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemExposedCutCopper() {
        return get("models/item/exposed_cut_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemExposedCutCopperSlab() {
        return get("models/item/exposed_cut_copper_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemExposedCutCopperStairs() {
        return get("models/item/exposed_cut_copper_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemEyeArmorTrimSmithingTemplate() {
        return get("models/item/eye_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemFarmland() {
        return get("models/item/farmland.json");
    }

    @Override
    public @Nullable Resource<Model> itemFeather() {
        return get("models/item/feather.json");
    }

    @Override
    public @Nullable Resource<Model> itemFermentedSpiderEye() {
        return get("models/item/fermented_spider_eye.json");
    }

    @Override
    public @Nullable Resource<Model> itemFern() {
        return get("models/item/fern.json");
    }

    @Override
    public @Nullable Resource<Model> itemFilledMap() {
        return get("models/item/filled_map.json");
    }

    @Override
    public @Nullable Resource<Model> itemFireCharge() {
        return get("models/item/fire_charge.json");
    }

    @Override
    public @Nullable Resource<Model> itemFireCoral() {
        return get("models/item/fire_coral.json");
    }

    @Override
    public @Nullable Resource<Model> itemFireCoralBlock() {
        return get("models/item/fire_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemFireCoralFan() {
        return get("models/item/fire_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> itemFireworkRocket() {
        return get("models/item/firework_rocket.json");
    }

    @Override
    public @Nullable Resource<Model> itemFireworkStar() {
        return get("models/item/firework_star.json");
    }

    @Override
    public @Nullable Resource<Model> itemFishingRod() {
        return get("models/item/fishing_rod.json");
    }

    @Override
    public @Nullable Resource<Model> itemFishingRodCast() {
        return get("models/item/fishing_rod_cast.json");
    }

    @Override
    public @Nullable Resource<Model> itemFletchingTable() {
        return get("models/item/fletching_table.json");
    }

    @Override
    public @Nullable Resource<Model> itemFlint() {
        return get("models/item/flint.json");
    }

    @Override
    public @Nullable Resource<Model> itemFlintAndSteel() {
        return get("models/item/flint_and_steel.json");
    }

    @Override
    public @Nullable Resource<Model> itemFlowArmorTrimSmithingTemplate() {
        return get("models/item/flow_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemFlowBannerPattern() {
        return get("models/item/flow_banner_pattern.json");
    }

    @Override
    public @Nullable Resource<Model> itemFlowPotterySherd() {
        return get("models/item/flow_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemFlowerBannerPattern() {
        return get("models/item/flower_banner_pattern.json");
    }

    @Override
    public @Nullable Resource<Model> itemFlowerPot() {
        return get("models/item/flower_pot.json");
    }

    @Override
    public @Nullable Resource<Model> itemFloweringAzalea() {
        return get("models/item/flowering_azalea.json");
    }

    @Override
    public @Nullable Resource<Model> itemFloweringAzaleaLeaves() {
        return get("models/item/flowering_azalea_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> itemFoxSpawnEgg() {
        return get("models/item/fox_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemFriendPotterySherd() {
        return get("models/item/friend_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemFrogSpawnEgg() {
        return get("models/item/frog_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemFrogspawn() {
        return get("models/item/frogspawn.json");
    }

    @Override
    public @Nullable Resource<Model> itemFurnace() {
        return get("models/item/furnace.json");
    }

    @Override
    public @Nullable Resource<Model> itemFurnaceMinecart() {
        return get("models/item/furnace_minecart.json");
    }

    @Override
    public @Nullable Resource<Model> itemGenerated() {
        return get("models/item/generated.json");
    }

    @Override
    public @Nullable Resource<Model> itemGhastSpawnEgg() {
        return get("models/item/ghast_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemGhastTear() {
        return get("models/item/ghast_tear.json");
    }

    @Override
    public @Nullable Resource<Model> itemGildedBlackstone() {
        return get("models/item/gilded_blackstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemGlass() {
        return get("models/item/glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemGlassBottle() {
        return get("models/item/glass_bottle.json");
    }

    @Override
    public @Nullable Resource<Model> itemGlassPane() {
        return get("models/item/glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemGlisteringMelonSlice() {
        return get("models/item/glistering_melon_slice.json");
    }

    @Override
    public @Nullable Resource<Model> itemGlobeBannerPattern() {
        return get("models/item/globe_banner_pattern.json");
    }

    @Override
    public @Nullable Resource<Model> itemGlowBerries() {
        return get("models/item/glow_berries.json");
    }

    @Override
    public @Nullable Resource<Model> itemGlowInkSac() {
        return get("models/item/glow_ink_sac.json");
    }

    @Override
    public @Nullable Resource<Model> itemGlowItemFrame() {
        return get("models/item/glow_item_frame.json");
    }

    @Override
    public @Nullable Resource<Model> itemGlowLichen() {
        return get("models/item/glow_lichen.json");
    }

    @Override
    public @Nullable Resource<Model> itemGlowSquidSpawnEgg() {
        return get("models/item/glow_squid_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemGlowstone() {
        return get("models/item/glowstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemGlowstoneDust() {
        return get("models/item/glowstone_dust.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoatHorn() {
        return get("models/item/goat_horn.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoatSpawnEgg() {
        return get("models/item/goat_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldBlock() {
        return get("models/item/gold_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldIngot() {
        return get("models/item/gold_ingot.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldNugget() {
        return get("models/item/gold_nugget.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldOre() {
        return get("models/item/gold_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenApple() {
        return get("models/item/golden_apple.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenAxe() {
        return get("models/item/golden_axe.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenBoots() {
        return get("models/item/golden_boots.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenBootsAmethystTrim() {
        return get("models/item/golden_boots_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenBootsCopperTrim() {
        return get("models/item/golden_boots_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenBootsDiamondTrim() {
        return get("models/item/golden_boots_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenBootsEmeraldTrim() {
        return get("models/item/golden_boots_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenBootsGoldDarkerTrim() {
        return get("models/item/golden_boots_gold_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenBootsIronTrim() {
        return get("models/item/golden_boots_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenBootsLapisTrim() {
        return get("models/item/golden_boots_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenBootsNetheriteTrim() {
        return get("models/item/golden_boots_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenBootsQuartzTrim() {
        return get("models/item/golden_boots_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenBootsRedstoneTrim() {
        return get("models/item/golden_boots_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenCarrot() {
        return get("models/item/golden_carrot.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenChestplate() {
        return get("models/item/golden_chestplate.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenChestplateAmethystTrim() {
        return get("models/item/golden_chestplate_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenChestplateCopperTrim() {
        return get("models/item/golden_chestplate_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenChestplateDiamondTrim() {
        return get("models/item/golden_chestplate_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenChestplateEmeraldTrim() {
        return get("models/item/golden_chestplate_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenChestplateGoldDarkerTrim() {
        return get("models/item/golden_chestplate_gold_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenChestplateIronTrim() {
        return get("models/item/golden_chestplate_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenChestplateLapisTrim() {
        return get("models/item/golden_chestplate_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenChestplateNetheriteTrim() {
        return get("models/item/golden_chestplate_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenChestplateQuartzTrim() {
        return get("models/item/golden_chestplate_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenChestplateRedstoneTrim() {
        return get("models/item/golden_chestplate_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenHelmet() {
        return get("models/item/golden_helmet.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenHelmetAmethystTrim() {
        return get("models/item/golden_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenHelmetCopperTrim() {
        return get("models/item/golden_helmet_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenHelmetDiamondTrim() {
        return get("models/item/golden_helmet_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenHelmetEmeraldTrim() {
        return get("models/item/golden_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenHelmetGoldDarkerTrim() {
        return get("models/item/golden_helmet_gold_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenHelmetIronTrim() {
        return get("models/item/golden_helmet_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenHelmetLapisTrim() {
        return get("models/item/golden_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenHelmetNetheriteTrim() {
        return get("models/item/golden_helmet_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenHelmetQuartzTrim() {
        return get("models/item/golden_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenHelmetRedstoneTrim() {
        return get("models/item/golden_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenHoe() {
        return get("models/item/golden_hoe.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenHorseArmor() {
        return get("models/item/golden_horse_armor.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenLeggings() {
        return get("models/item/golden_leggings.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenLeggingsAmethystTrim() {
        return get("models/item/golden_leggings_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenLeggingsCopperTrim() {
        return get("models/item/golden_leggings_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenLeggingsDiamondTrim() {
        return get("models/item/golden_leggings_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenLeggingsEmeraldTrim() {
        return get("models/item/golden_leggings_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenLeggingsGoldDarkerTrim() {
        return get("models/item/golden_leggings_gold_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenLeggingsIronTrim() {
        return get("models/item/golden_leggings_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenLeggingsLapisTrim() {
        return get("models/item/golden_leggings_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenLeggingsNetheriteTrim() {
        return get("models/item/golden_leggings_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenLeggingsQuartzTrim() {
        return get("models/item/golden_leggings_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenLeggingsRedstoneTrim() {
        return get("models/item/golden_leggings_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenPickaxe() {
        return get("models/item/golden_pickaxe.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenShovel() {
        return get("models/item/golden_shovel.json");
    }

    @Override
    public @Nullable Resource<Model> itemGoldenSword() {
        return get("models/item/golden_sword.json");
    }

    @Override
    public @Nullable Resource<Model> itemGranite() {
        return get("models/item/granite.json");
    }

    @Override
    public @Nullable Resource<Model> itemGraniteSlab() {
        return get("models/item/granite_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemGraniteStairs() {
        return get("models/item/granite_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemGraniteWall() {
        return get("models/item/granite_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrassBlock() {
        return get("models/item/grass_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemGravel() {
        return get("models/item/gravel.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrayBanner() {
        return get("models/item/gray_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrayBed() {
        return get("models/item/gray_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrayCandle() {
        return get("models/item/gray_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrayCarpet() {
        return get("models/item/gray_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrayConcrete() {
        return get("models/item/gray_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrayConcretePowder() {
        return get("models/item/gray_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrayDye() {
        return get("models/item/gray_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrayGlazedTerracotta() {
        return get("models/item/gray_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrayShulkerBox() {
        return get("models/item/gray_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrayStainedGlass() {
        return get("models/item/gray_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrayStainedGlassPane() {
        return get("models/item/gray_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrayTerracotta() {
        return get("models/item/gray_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrayWool() {
        return get("models/item/gray_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemGreenBanner() {
        return get("models/item/green_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemGreenBed() {
        return get("models/item/green_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemGreenCandle() {
        return get("models/item/green_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemGreenCarpet() {
        return get("models/item/green_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemGreenConcrete() {
        return get("models/item/green_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemGreenConcretePowder() {
        return get("models/item/green_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemGreenDye() {
        return get("models/item/green_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemGreenGlazedTerracotta() {
        return get("models/item/green_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemGreenShulkerBox() {
        return get("models/item/green_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemGreenStainedGlass() {
        return get("models/item/green_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemGreenStainedGlassPane() {
        return get("models/item/green_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemGreenTerracotta() {
        return get("models/item/green_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemGreenWool() {
        return get("models/item/green_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemGrindstone() {
        return get("models/item/grindstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemGuardianSpawnEgg() {
        return get("models/item/guardian_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemGunpowder() {
        return get("models/item/gunpowder.json");
    }

    @Override
    public @Nullable Resource<Model> itemGusterBannerPattern() {
        return get("models/item/guster_banner_pattern.json");
    }

    @Override
    public @Nullable Resource<Model> itemGusterPotterySherd() {
        return get("models/item/guster_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemHandheld() {
        return get("models/item/handheld.json");
    }

    @Override
    public @Nullable Resource<Model> itemHandheldMace() {
        return get("models/item/handheld_mace.json");
    }

    @Override
    public @Nullable Resource<Model> itemHandheldRod() {
        return get("models/item/handheld_rod.json");
    }

    @Override
    public @Nullable Resource<Model> itemHangingRoots() {
        return get("models/item/hanging_roots.json");
    }

    @Override
    public @Nullable Resource<Model> itemHayBlock() {
        return get("models/item/hay_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemHeartOfTheSea() {
        return get("models/item/heart_of_the_sea.json");
    }

    @Override
    public @Nullable Resource<Model> itemHeartPotterySherd() {
        return get("models/item/heart_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemHeartbreakPotterySherd() {
        return get("models/item/heartbreak_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemHeavyCore() {
        return get("models/item/heavy_core.json");
    }

    @Override
    public @Nullable Resource<Model> itemHeavyWeightedPressurePlate() {
        return get("models/item/heavy_weighted_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemHoglinSpawnEgg() {
        return get("models/item/hoglin_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemHoneyBlock() {
        return get("models/item/honey_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemHoneyBottle() {
        return get("models/item/honey_bottle.json");
    }

    @Override
    public @Nullable Resource<Model> itemHoneycomb() {
        return get("models/item/honeycomb.json");
    }

    @Override
    public @Nullable Resource<Model> itemHoneycombBlock() {
        return get("models/item/honeycomb_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemHopper() {
        return get("models/item/hopper.json");
    }

    @Override
    public @Nullable Resource<Model> itemHopperMinecart() {
        return get("models/item/hopper_minecart.json");
    }

    @Override
    public @Nullable Resource<Model> itemHornCoral() {
        return get("models/item/horn_coral.json");
    }

    @Override
    public @Nullable Resource<Model> itemHornCoralBlock() {
        return get("models/item/horn_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemHornCoralFan() {
        return get("models/item/horn_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> itemHorseSpawnEgg() {
        return get("models/item/horse_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemHostArmorTrimSmithingTemplate() {
        return get("models/item/host_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemHowlPotterySherd() {
        return get("models/item/howl_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemHuskSpawnEgg() {
        return get("models/item/husk_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemIce() {
        return get("models/item/ice.json");
    }

    @Override
    public @Nullable Resource<Model> itemInfestedChiseledStoneBricks() {
        return get("models/item/infested_chiseled_stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemInfestedCobblestone() {
        return get("models/item/infested_cobblestone.json");
    }

    @Override
    public @Nullable Resource<Model> itemInfestedCrackedStoneBricks() {
        return get("models/item/infested_cracked_stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemInfestedDeepslate() {
        return get("models/item/infested_deepslate.json");
    }

    @Override
    public @Nullable Resource<Model> itemInfestedMossyStoneBricks() {
        return get("models/item/infested_mossy_stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemInfestedStone() {
        return get("models/item/infested_stone.json");
    }

    @Override
    public @Nullable Resource<Model> itemInfestedStoneBricks() {
        return get("models/item/infested_stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemInkSac() {
        return get("models/item/ink_sac.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronAxe() {
        return get("models/item/iron_axe.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronBars() {
        return get("models/item/iron_bars.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronBlock() {
        return get("models/item/iron_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronBoots() {
        return get("models/item/iron_boots.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronBootsAmethystTrim() {
        return get("models/item/iron_boots_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronBootsCopperTrim() {
        return get("models/item/iron_boots_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronBootsDiamondTrim() {
        return get("models/item/iron_boots_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronBootsEmeraldTrim() {
        return get("models/item/iron_boots_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronBootsGoldTrim() {
        return get("models/item/iron_boots_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronBootsIronDarkerTrim() {
        return get("models/item/iron_boots_iron_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronBootsLapisTrim() {
        return get("models/item/iron_boots_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronBootsNetheriteTrim() {
        return get("models/item/iron_boots_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronBootsQuartzTrim() {
        return get("models/item/iron_boots_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronBootsRedstoneTrim() {
        return get("models/item/iron_boots_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronChestplate() {
        return get("models/item/iron_chestplate.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronChestplateAmethystTrim() {
        return get("models/item/iron_chestplate_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronChestplateCopperTrim() {
        return get("models/item/iron_chestplate_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronChestplateDiamondTrim() {
        return get("models/item/iron_chestplate_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronChestplateEmeraldTrim() {
        return get("models/item/iron_chestplate_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronChestplateGoldTrim() {
        return get("models/item/iron_chestplate_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronChestplateIronDarkerTrim() {
        return get("models/item/iron_chestplate_iron_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronChestplateLapisTrim() {
        return get("models/item/iron_chestplate_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronChestplateNetheriteTrim() {
        return get("models/item/iron_chestplate_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronChestplateQuartzTrim() {
        return get("models/item/iron_chestplate_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronChestplateRedstoneTrim() {
        return get("models/item/iron_chestplate_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronDoor() {
        return get("models/item/iron_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronGolemSpawnEgg() {
        return get("models/item/iron_golem_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronHelmet() {
        return get("models/item/iron_helmet.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronHelmetAmethystTrim() {
        return get("models/item/iron_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronHelmetCopperTrim() {
        return get("models/item/iron_helmet_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronHelmetDiamondTrim() {
        return get("models/item/iron_helmet_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronHelmetEmeraldTrim() {
        return get("models/item/iron_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronHelmetGoldTrim() {
        return get("models/item/iron_helmet_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronHelmetIronDarkerTrim() {
        return get("models/item/iron_helmet_iron_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronHelmetLapisTrim() {
        return get("models/item/iron_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronHelmetNetheriteTrim() {
        return get("models/item/iron_helmet_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronHelmetQuartzTrim() {
        return get("models/item/iron_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronHelmetRedstoneTrim() {
        return get("models/item/iron_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronHoe() {
        return get("models/item/iron_hoe.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronHorseArmor() {
        return get("models/item/iron_horse_armor.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronIngot() {
        return get("models/item/iron_ingot.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronLeggings() {
        return get("models/item/iron_leggings.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronLeggingsAmethystTrim() {
        return get("models/item/iron_leggings_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronLeggingsCopperTrim() {
        return get("models/item/iron_leggings_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronLeggingsDiamondTrim() {
        return get("models/item/iron_leggings_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronLeggingsEmeraldTrim() {
        return get("models/item/iron_leggings_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronLeggingsGoldTrim() {
        return get("models/item/iron_leggings_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronLeggingsIronDarkerTrim() {
        return get("models/item/iron_leggings_iron_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronLeggingsLapisTrim() {
        return get("models/item/iron_leggings_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronLeggingsNetheriteTrim() {
        return get("models/item/iron_leggings_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronLeggingsQuartzTrim() {
        return get("models/item/iron_leggings_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronLeggingsRedstoneTrim() {
        return get("models/item/iron_leggings_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronNugget() {
        return get("models/item/iron_nugget.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronOre() {
        return get("models/item/iron_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronPickaxe() {
        return get("models/item/iron_pickaxe.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronShovel() {
        return get("models/item/iron_shovel.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronSword() {
        return get("models/item/iron_sword.json");
    }

    @Override
    public @Nullable Resource<Model> itemIronTrapdoor() {
        return get("models/item/iron_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemItemFrame() {
        return get("models/item/item_frame.json");
    }

    @Override
    public @Nullable Resource<Model> itemJackOLantern() {
        return get("models/item/jack_o_lantern.json");
    }

    @Override
    public @Nullable Resource<Model> itemJigsaw() {
        return get("models/item/jigsaw.json");
    }

    @Override
    public @Nullable Resource<Model> itemJukebox() {
        return get("models/item/jukebox.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleBoat() {
        return get("models/item/jungle_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleButton() {
        return get("models/item/jungle_button.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleChestBoat() {
        return get("models/item/jungle_chest_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleDoor() {
        return get("models/item/jungle_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleFence() {
        return get("models/item/jungle_fence.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleFenceGate() {
        return get("models/item/jungle_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleHangingSign() {
        return get("models/item/jungle_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleLeaves() {
        return get("models/item/jungle_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleLog() {
        return get("models/item/jungle_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemJunglePlanks() {
        return get("models/item/jungle_planks.json");
    }

    @Override
    public @Nullable Resource<Model> itemJunglePressurePlate() {
        return get("models/item/jungle_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleSapling() {
        return get("models/item/jungle_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleSign() {
        return get("models/item/jungle_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleSlab() {
        return get("models/item/jungle_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleStairs() {
        return get("models/item/jungle_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleTrapdoor() {
        return get("models/item/jungle_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemJungleWood() {
        return get("models/item/jungle_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemKelp() {
        return get("models/item/kelp.json");
    }

    @Override
    public @Nullable Resource<Model> itemKnowledgeBook() {
        return get("models/item/knowledge_book.json");
    }

    @Override
    public @Nullable Resource<Model> itemLadder() {
        return get("models/item/ladder.json");
    }

    @Override
    public @Nullable Resource<Model> itemLantern() {
        return get("models/item/lantern.json");
    }

    @Override
    public @Nullable Resource<Model> itemLapisBlock() {
        return get("models/item/lapis_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemLapisLazuli() {
        return get("models/item/lapis_lazuli.json");
    }

    @Override
    public @Nullable Resource<Model> itemLapisOre() {
        return get("models/item/lapis_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemLargeAmethystBud() {
        return get("models/item/large_amethyst_bud.json");
    }

    @Override
    public @Nullable Resource<Model> itemLargeFern() {
        return get("models/item/large_fern.json");
    }

    @Override
    public @Nullable Resource<Model> itemLavaBucket() {
        return get("models/item/lava_bucket.json");
    }

    @Override
    public @Nullable Resource<Model> itemLead() {
        return get("models/item/lead.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeather() {
        return get("models/item/leather.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherBoots() {
        return get("models/item/leather_boots.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherBootsAmethystTrim() {
        return get("models/item/leather_boots_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherBootsCopperTrim() {
        return get("models/item/leather_boots_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherBootsDiamondTrim() {
        return get("models/item/leather_boots_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherBootsEmeraldTrim() {
        return get("models/item/leather_boots_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherBootsGoldTrim() {
        return get("models/item/leather_boots_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherBootsIronTrim() {
        return get("models/item/leather_boots_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherBootsLapisTrim() {
        return get("models/item/leather_boots_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherBootsNetheriteTrim() {
        return get("models/item/leather_boots_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherBootsQuartzTrim() {
        return get("models/item/leather_boots_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherBootsRedstoneTrim() {
        return get("models/item/leather_boots_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherChestplate() {
        return get("models/item/leather_chestplate.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherChestplateAmethystTrim() {
        return get("models/item/leather_chestplate_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherChestplateCopperTrim() {
        return get("models/item/leather_chestplate_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherChestplateDiamondTrim() {
        return get("models/item/leather_chestplate_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherChestplateEmeraldTrim() {
        return get("models/item/leather_chestplate_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherChestplateGoldTrim() {
        return get("models/item/leather_chestplate_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherChestplateIronTrim() {
        return get("models/item/leather_chestplate_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherChestplateLapisTrim() {
        return get("models/item/leather_chestplate_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherChestplateNetheriteTrim() {
        return get("models/item/leather_chestplate_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherChestplateQuartzTrim() {
        return get("models/item/leather_chestplate_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherChestplateRedstoneTrim() {
        return get("models/item/leather_chestplate_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherHelmet() {
        return get("models/item/leather_helmet.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherHelmetAmethystTrim() {
        return get("models/item/leather_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherHelmetCopperTrim() {
        return get("models/item/leather_helmet_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherHelmetDiamondTrim() {
        return get("models/item/leather_helmet_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherHelmetEmeraldTrim() {
        return get("models/item/leather_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherHelmetGoldTrim() {
        return get("models/item/leather_helmet_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherHelmetIronTrim() {
        return get("models/item/leather_helmet_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherHelmetLapisTrim() {
        return get("models/item/leather_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherHelmetNetheriteTrim() {
        return get("models/item/leather_helmet_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherHelmetQuartzTrim() {
        return get("models/item/leather_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherHelmetRedstoneTrim() {
        return get("models/item/leather_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherHorseArmor() {
        return get("models/item/leather_horse_armor.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherLeggings() {
        return get("models/item/leather_leggings.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherLeggingsAmethystTrim() {
        return get("models/item/leather_leggings_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherLeggingsCopperTrim() {
        return get("models/item/leather_leggings_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherLeggingsDiamondTrim() {
        return get("models/item/leather_leggings_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherLeggingsEmeraldTrim() {
        return get("models/item/leather_leggings_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherLeggingsGoldTrim() {
        return get("models/item/leather_leggings_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherLeggingsIronTrim() {
        return get("models/item/leather_leggings_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherLeggingsLapisTrim() {
        return get("models/item/leather_leggings_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherLeggingsNetheriteTrim() {
        return get("models/item/leather_leggings_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherLeggingsQuartzTrim() {
        return get("models/item/leather_leggings_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLeatherLeggingsRedstoneTrim() {
        return get("models/item/leather_leggings_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemLectern() {
        return get("models/item/lectern.json");
    }

    @Override
    public @Nullable Resource<Model> itemLever() {
        return get("models/item/lever.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight() {
        return get("models/item/light.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight00() {
        return get("models/item/light_00.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight01() {
        return get("models/item/light_01.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight02() {
        return get("models/item/light_02.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight03() {
        return get("models/item/light_03.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight04() {
        return get("models/item/light_04.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight05() {
        return get("models/item/light_05.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight06() {
        return get("models/item/light_06.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight07() {
        return get("models/item/light_07.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight08() {
        return get("models/item/light_08.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight09() {
        return get("models/item/light_09.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight10() {
        return get("models/item/light_10.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight11() {
        return get("models/item/light_11.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight12() {
        return get("models/item/light_12.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight13() {
        return get("models/item/light_13.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight14() {
        return get("models/item/light_14.json");
    }

    @Override
    public @Nullable Resource<Model> itemLight15() {
        return get("models/item/light_15.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightBlueBanner() {
        return get("models/item/light_blue_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightBlueBed() {
        return get("models/item/light_blue_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightBlueCandle() {
        return get("models/item/light_blue_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightBlueCarpet() {
        return get("models/item/light_blue_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightBlueConcrete() {
        return get("models/item/light_blue_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightBlueConcretePowder() {
        return get("models/item/light_blue_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightBlueDye() {
        return get("models/item/light_blue_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightBlueGlazedTerracotta() {
        return get("models/item/light_blue_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightBlueShulkerBox() {
        return get("models/item/light_blue_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightBlueStainedGlass() {
        return get("models/item/light_blue_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightBlueStainedGlassPane() {
        return get("models/item/light_blue_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightBlueTerracotta() {
        return get("models/item/light_blue_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightBlueWool() {
        return get("models/item/light_blue_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightGrayBanner() {
        return get("models/item/light_gray_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightGrayBed() {
        return get("models/item/light_gray_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightGrayCandle() {
        return get("models/item/light_gray_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightGrayCarpet() {
        return get("models/item/light_gray_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightGrayConcrete() {
        return get("models/item/light_gray_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightGrayConcretePowder() {
        return get("models/item/light_gray_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightGrayDye() {
        return get("models/item/light_gray_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightGrayGlazedTerracotta() {
        return get("models/item/light_gray_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightGrayShulkerBox() {
        return get("models/item/light_gray_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightGrayStainedGlass() {
        return get("models/item/light_gray_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightGrayStainedGlassPane() {
        return get("models/item/light_gray_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightGrayTerracotta() {
        return get("models/item/light_gray_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightGrayWool() {
        return get("models/item/light_gray_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightWeightedPressurePlate() {
        return get("models/item/light_weighted_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemLightningRod() {
        return get("models/item/lightning_rod.json");
    }

    @Override
    public @Nullable Resource<Model> itemLilac() {
        return get("models/item/lilac.json");
    }

    @Override
    public @Nullable Resource<Model> itemLilyOfTheValley() {
        return get("models/item/lily_of_the_valley.json");
    }

    @Override
    public @Nullable Resource<Model> itemLilyPad() {
        return get("models/item/lily_pad.json");
    }

    @Override
    public @Nullable Resource<Model> itemLimeBanner() {
        return get("models/item/lime_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemLimeBed() {
        return get("models/item/lime_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemLimeCandle() {
        return get("models/item/lime_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemLimeCarpet() {
        return get("models/item/lime_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemLimeConcrete() {
        return get("models/item/lime_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemLimeConcretePowder() {
        return get("models/item/lime_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemLimeDye() {
        return get("models/item/lime_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemLimeGlazedTerracotta() {
        return get("models/item/lime_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemLimeShulkerBox() {
        return get("models/item/lime_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemLimeStainedGlass() {
        return get("models/item/lime_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemLimeStainedGlassPane() {
        return get("models/item/lime_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemLimeTerracotta() {
        return get("models/item/lime_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemLimeWool() {
        return get("models/item/lime_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemLingeringPotion() {
        return get("models/item/lingering_potion.json");
    }

    @Override
    public @Nullable Resource<Model> itemLlamaSpawnEgg() {
        return get("models/item/llama_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemLodestone() {
        return get("models/item/lodestone.json");
    }

    @Override
    public @Nullable Resource<Model> itemLoom() {
        return get("models/item/loom.json");
    }

    @Override
    public @Nullable Resource<Model> itemMace() {
        return get("models/item/mace.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagentaBanner() {
        return get("models/item/magenta_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagentaBed() {
        return get("models/item/magenta_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagentaCandle() {
        return get("models/item/magenta_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagentaCarpet() {
        return get("models/item/magenta_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagentaConcrete() {
        return get("models/item/magenta_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagentaConcretePowder() {
        return get("models/item/magenta_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagentaDye() {
        return get("models/item/magenta_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagentaGlazedTerracotta() {
        return get("models/item/magenta_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagentaShulkerBox() {
        return get("models/item/magenta_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagentaStainedGlass() {
        return get("models/item/magenta_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagentaStainedGlassPane() {
        return get("models/item/magenta_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagentaTerracotta() {
        return get("models/item/magenta_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagentaWool() {
        return get("models/item/magenta_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagmaBlock() {
        return get("models/item/magma_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagmaCream() {
        return get("models/item/magma_cream.json");
    }

    @Override
    public @Nullable Resource<Model> itemMagmaCubeSpawnEgg() {
        return get("models/item/magma_cube_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveBoat() {
        return get("models/item/mangrove_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveButton() {
        return get("models/item/mangrove_button.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveChestBoat() {
        return get("models/item/mangrove_chest_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveDoor() {
        return get("models/item/mangrove_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveFence() {
        return get("models/item/mangrove_fence.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveFenceGate() {
        return get("models/item/mangrove_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveHangingSign() {
        return get("models/item/mangrove_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveLeaves() {
        return get("models/item/mangrove_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveLog() {
        return get("models/item/mangrove_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangrovePlanks() {
        return get("models/item/mangrove_planks.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangrovePressurePlate() {
        return get("models/item/mangrove_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangrovePropagule() {
        return get("models/item/mangrove_propagule.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveRoots() {
        return get("models/item/mangrove_roots.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveSign() {
        return get("models/item/mangrove_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveSlab() {
        return get("models/item/mangrove_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveStairs() {
        return get("models/item/mangrove_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveTrapdoor() {
        return get("models/item/mangrove_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemMangroveWood() {
        return get("models/item/mangrove_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemMap() {
        return get("models/item/map.json");
    }

    @Override
    public @Nullable Resource<Model> itemMediumAmethystBud() {
        return get("models/item/medium_amethyst_bud.json");
    }

    @Override
    public @Nullable Resource<Model> itemMelon() {
        return get("models/item/melon.json");
    }

    @Override
    public @Nullable Resource<Model> itemMelonSeeds() {
        return get("models/item/melon_seeds.json");
    }

    @Override
    public @Nullable Resource<Model> itemMelonSlice() {
        return get("models/item/melon_slice.json");
    }

    @Override
    public @Nullable Resource<Model> itemMilkBucket() {
        return get("models/item/milk_bucket.json");
    }

    @Override
    public @Nullable Resource<Model> itemMinecart() {
        return get("models/item/minecart.json");
    }

    @Override
    public @Nullable Resource<Model> itemMinerPotterySherd() {
        return get("models/item/miner_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemMojangBannerPattern() {
        return get("models/item/mojang_banner_pattern.json");
    }

    @Override
    public @Nullable Resource<Model> itemMooshroomSpawnEgg() {
        return get("models/item/mooshroom_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemMossBlock() {
        return get("models/item/moss_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemMossCarpet() {
        return get("models/item/moss_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemMossyCobblestone() {
        return get("models/item/mossy_cobblestone.json");
    }

    @Override
    public @Nullable Resource<Model> itemMossyCobblestoneSlab() {
        return get("models/item/mossy_cobblestone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemMossyCobblestoneStairs() {
        return get("models/item/mossy_cobblestone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemMossyCobblestoneWall() {
        return get("models/item/mossy_cobblestone_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemMossyStoneBrickSlab() {
        return get("models/item/mossy_stone_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemMossyStoneBrickStairs() {
        return get("models/item/mossy_stone_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemMossyStoneBrickWall() {
        return get("models/item/mossy_stone_brick_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemMossyStoneBricks() {
        return get("models/item/mossy_stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemMournerPotterySherd() {
        return get("models/item/mourner_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemMud() {
        return get("models/item/mud.json");
    }

    @Override
    public @Nullable Resource<Model> itemMudBrickSlab() {
        return get("models/item/mud_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemMudBrickStairs() {
        return get("models/item/mud_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemMudBrickWall() {
        return get("models/item/mud_brick_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemMudBricks() {
        return get("models/item/mud_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemMuddyMangroveRoots() {
        return get("models/item/muddy_mangrove_roots.json");
    }

    @Override
    public @Nullable Resource<Model> itemMuleSpawnEgg() {
        return get("models/item/mule_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemMushroomStem() {
        return get("models/item/mushroom_stem.json");
    }

    @Override
    public @Nullable Resource<Model> itemMushroomStew() {
        return get("models/item/mushroom_stew.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDisc11() {
        return get("models/item/music_disc_11.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDisc13() {
        return get("models/item/music_disc_13.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDisc5() {
        return get("models/item/music_disc_5.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscBlocks() {
        return get("models/item/music_disc_blocks.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscCat() {
        return get("models/item/music_disc_cat.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscChirp() {
        return get("models/item/music_disc_chirp.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscCreator() {
        return get("models/item/music_disc_creator.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscCreatorMusicBox() {
        return get("models/item/music_disc_creator_music_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscFar() {
        return get("models/item/music_disc_far.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscMall() {
        return get("models/item/music_disc_mall.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscMellohi() {
        return get("models/item/music_disc_mellohi.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscOtherside() {
        return get("models/item/music_disc_otherside.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscPigstep() {
        return get("models/item/music_disc_pigstep.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscPrecipice() {
        return get("models/item/music_disc_precipice.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscRelic() {
        return get("models/item/music_disc_relic.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscStal() {
        return get("models/item/music_disc_stal.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscStrad() {
        return get("models/item/music_disc_strad.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscWait() {
        return get("models/item/music_disc_wait.json");
    }

    @Override
    public @Nullable Resource<Model> itemMusicDiscWard() {
        return get("models/item/music_disc_ward.json");
    }

    @Override
    public @Nullable Resource<Model> itemMutton() {
        return get("models/item/mutton.json");
    }

    @Override
    public @Nullable Resource<Model> itemMycelium() {
        return get("models/item/mycelium.json");
    }

    @Override
    public @Nullable Resource<Model> itemNameTag() {
        return get("models/item/name_tag.json");
    }

    @Override
    public @Nullable Resource<Model> itemNautilusShell() {
        return get("models/item/nautilus_shell.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetherBrick() {
        return get("models/item/nether_brick.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetherBrickFence() {
        return get("models/item/nether_brick_fence.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetherBrickSlab() {
        return get("models/item/nether_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetherBrickStairs() {
        return get("models/item/nether_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetherBrickWall() {
        return get("models/item/nether_brick_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetherBricks() {
        return get("models/item/nether_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetherGoldOre() {
        return get("models/item/nether_gold_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetherQuartzOre() {
        return get("models/item/nether_quartz_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetherSprouts() {
        return get("models/item/nether_sprouts.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetherStar() {
        return get("models/item/nether_star.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetherWart() {
        return get("models/item/nether_wart.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetherWartBlock() {
        return get("models/item/nether_wart_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteAxe() {
        return get("models/item/netherite_axe.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteBlock() {
        return get("models/item/netherite_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteBoots() {
        return get("models/item/netherite_boots.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteBootsAmethystTrim() {
        return get("models/item/netherite_boots_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteBootsCopperTrim() {
        return get("models/item/netherite_boots_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteBootsDiamondTrim() {
        return get("models/item/netherite_boots_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteBootsEmeraldTrim() {
        return get("models/item/netherite_boots_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteBootsGoldTrim() {
        return get("models/item/netherite_boots_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteBootsIronTrim() {
        return get("models/item/netherite_boots_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteBootsLapisTrim() {
        return get("models/item/netherite_boots_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteBootsNetheriteDarkerTrim() {
        return get("models/item/netherite_boots_netherite_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteBootsQuartzTrim() {
        return get("models/item/netherite_boots_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteBootsRedstoneTrim() {
        return get("models/item/netherite_boots_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteChestplate() {
        return get("models/item/netherite_chestplate.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteChestplateAmethystTrim() {
        return get("models/item/netherite_chestplate_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteChestplateCopperTrim() {
        return get("models/item/netherite_chestplate_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteChestplateDiamondTrim() {
        return get("models/item/netherite_chestplate_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteChestplateEmeraldTrim() {
        return get("models/item/netherite_chestplate_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteChestplateGoldTrim() {
        return get("models/item/netherite_chestplate_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteChestplateIronTrim() {
        return get("models/item/netherite_chestplate_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteChestplateLapisTrim() {
        return get("models/item/netherite_chestplate_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteChestplateNetheriteDarkerTrim() {
        return get("models/item/netherite_chestplate_netherite_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteChestplateQuartzTrim() {
        return get("models/item/netherite_chestplate_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteChestplateRedstoneTrim() {
        return get("models/item/netherite_chestplate_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteHelmet() {
        return get("models/item/netherite_helmet.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteHelmetAmethystTrim() {
        return get("models/item/netherite_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteHelmetCopperTrim() {
        return get("models/item/netherite_helmet_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteHelmetDiamondTrim() {
        return get("models/item/netherite_helmet_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteHelmetEmeraldTrim() {
        return get("models/item/netherite_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteHelmetGoldTrim() {
        return get("models/item/netherite_helmet_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteHelmetIronTrim() {
        return get("models/item/netherite_helmet_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteHelmetLapisTrim() {
        return get("models/item/netherite_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteHelmetNetheriteDarkerTrim() {
        return get("models/item/netherite_helmet_netherite_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteHelmetQuartzTrim() {
        return get("models/item/netherite_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteHelmetRedstoneTrim() {
        return get("models/item/netherite_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteHoe() {
        return get("models/item/netherite_hoe.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteIngot() {
        return get("models/item/netherite_ingot.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteLeggings() {
        return get("models/item/netherite_leggings.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteLeggingsAmethystTrim() {
        return get("models/item/netherite_leggings_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteLeggingsCopperTrim() {
        return get("models/item/netherite_leggings_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteLeggingsDiamondTrim() {
        return get("models/item/netherite_leggings_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteLeggingsEmeraldTrim() {
        return get("models/item/netherite_leggings_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteLeggingsGoldTrim() {
        return get("models/item/netherite_leggings_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteLeggingsIronTrim() {
        return get("models/item/netherite_leggings_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteLeggingsLapisTrim() {
        return get("models/item/netherite_leggings_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteLeggingsNetheriteDarkerTrim() {
        return get("models/item/netherite_leggings_netherite_darker_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteLeggingsQuartzTrim() {
        return get("models/item/netherite_leggings_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteLeggingsRedstoneTrim() {
        return get("models/item/netherite_leggings_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheritePickaxe() {
        return get("models/item/netherite_pickaxe.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteScrap() {
        return get("models/item/netherite_scrap.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteShovel() {
        return get("models/item/netherite_shovel.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteSword() {
        return get("models/item/netherite_sword.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetheriteUpgradeSmithingTemplate() {
        return get("models/item/netherite_upgrade_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemNetherrack() {
        return get("models/item/netherrack.json");
    }

    @Override
    public @Nullable Resource<Model> itemNoteBlock() {
        return get("models/item/note_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakBoat() {
        return get("models/item/oak_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakButton() {
        return get("models/item/oak_button.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakChestBoat() {
        return get("models/item/oak_chest_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakDoor() {
        return get("models/item/oak_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakFence() {
        return get("models/item/oak_fence.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakFenceGate() {
        return get("models/item/oak_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakHangingSign() {
        return get("models/item/oak_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakLeaves() {
        return get("models/item/oak_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakLog() {
        return get("models/item/oak_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakPlanks() {
        return get("models/item/oak_planks.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakPressurePlate() {
        return get("models/item/oak_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakSapling() {
        return get("models/item/oak_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakSign() {
        return get("models/item/oak_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakSlab() {
        return get("models/item/oak_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakStairs() {
        return get("models/item/oak_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakTrapdoor() {
        return get("models/item/oak_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemOakWood() {
        return get("models/item/oak_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemObserver() {
        return get("models/item/observer.json");
    }

    @Override
    public @Nullable Resource<Model> itemObsidian() {
        return get("models/item/obsidian.json");
    }

    @Override
    public @Nullable Resource<Model> itemOcelotSpawnEgg() {
        return get("models/item/ocelot_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemOchreFroglight() {
        return get("models/item/ochre_froglight.json");
    }

    @Override
    public @Nullable Resource<Model> itemOminousBottle() {
        return get("models/item/ominous_bottle.json");
    }

    @Override
    public @Nullable Resource<Model> itemOminousTrialKey() {
        return get("models/item/ominous_trial_key.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeBanner() {
        return get("models/item/orange_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeBed() {
        return get("models/item/orange_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeCandle() {
        return get("models/item/orange_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeCarpet() {
        return get("models/item/orange_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeConcrete() {
        return get("models/item/orange_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeConcretePowder() {
        return get("models/item/orange_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeDye() {
        return get("models/item/orange_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeGlazedTerracotta() {
        return get("models/item/orange_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeShulkerBox() {
        return get("models/item/orange_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeStainedGlass() {
        return get("models/item/orange_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeStainedGlassPane() {
        return get("models/item/orange_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeTerracotta() {
        return get("models/item/orange_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeTulip() {
        return get("models/item/orange_tulip.json");
    }

    @Override
    public @Nullable Resource<Model> itemOrangeWool() {
        return get("models/item/orange_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemOxeyeDaisy() {
        return get("models/item/oxeye_daisy.json");
    }

    @Override
    public @Nullable Resource<Model> itemOxidizedChiseledCopper() {
        return get("models/item/oxidized_chiseled_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemOxidizedCopper() {
        return get("models/item/oxidized_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemOxidizedCopperBulb() {
        return get("models/item/oxidized_copper_bulb.json");
    }

    @Override
    public @Nullable Resource<Model> itemOxidizedCopperDoor() {
        return get("models/item/oxidized_copper_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemOxidizedCopperGrate() {
        return get("models/item/oxidized_copper_grate.json");
    }

    @Override
    public @Nullable Resource<Model> itemOxidizedCopperTrapdoor() {
        return get("models/item/oxidized_copper_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemOxidizedCutCopper() {
        return get("models/item/oxidized_cut_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemOxidizedCutCopperSlab() {
        return get("models/item/oxidized_cut_copper_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemOxidizedCutCopperStairs() {
        return get("models/item/oxidized_cut_copper_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemPackedIce() {
        return get("models/item/packed_ice.json");
    }

    @Override
    public @Nullable Resource<Model> itemPackedMud() {
        return get("models/item/packed_mud.json");
    }

    @Override
    public @Nullable Resource<Model> itemPainting() {
        return get("models/item/painting.json");
    }

    @Override
    public @Nullable Resource<Model> itemPandaSpawnEgg() {
        return get("models/item/panda_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemPaper() {
        return get("models/item/paper.json");
    }

    @Override
    public @Nullable Resource<Model> itemParrotSpawnEgg() {
        return get("models/item/parrot_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemPearlescentFroglight() {
        return get("models/item/pearlescent_froglight.json");
    }

    @Override
    public @Nullable Resource<Model> itemPeony() {
        return get("models/item/peony.json");
    }

    @Override
    public @Nullable Resource<Model> itemPetrifiedOakSlab() {
        return get("models/item/petrified_oak_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemPhantomMembrane() {
        return get("models/item/phantom_membrane.json");
    }

    @Override
    public @Nullable Resource<Model> itemPhantomSpawnEgg() {
        return get("models/item/phantom_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemPigSpawnEgg() {
        return get("models/item/pig_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemPiglinBannerPattern() {
        return get("models/item/piglin_banner_pattern.json");
    }

    @Override
    public @Nullable Resource<Model> itemPiglinBruteSpawnEgg() {
        return get("models/item/piglin_brute_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemPiglinHead() {
        return get("models/item/piglin_head.json");
    }

    @Override
    public @Nullable Resource<Model> itemPiglinSpawnEgg() {
        return get("models/item/piglin_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemPillagerSpawnEgg() {
        return get("models/item/pillager_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkBanner() {
        return get("models/item/pink_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkBed() {
        return get("models/item/pink_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkCandle() {
        return get("models/item/pink_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkCarpet() {
        return get("models/item/pink_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkConcrete() {
        return get("models/item/pink_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkConcretePowder() {
        return get("models/item/pink_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkDye() {
        return get("models/item/pink_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkGlazedTerracotta() {
        return get("models/item/pink_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkPetals() {
        return get("models/item/pink_petals.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkShulkerBox() {
        return get("models/item/pink_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkStainedGlass() {
        return get("models/item/pink_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkStainedGlassPane() {
        return get("models/item/pink_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkTerracotta() {
        return get("models/item/pink_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkTulip() {
        return get("models/item/pink_tulip.json");
    }

    @Override
    public @Nullable Resource<Model> itemPinkWool() {
        return get("models/item/pink_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemPiston() {
        return get("models/item/piston.json");
    }

    @Override
    public @Nullable Resource<Model> itemPitcherPlant() {
        return get("models/item/pitcher_plant.json");
    }

    @Override
    public @Nullable Resource<Model> itemPitcherPod() {
        return get("models/item/pitcher_pod.json");
    }

    @Override
    public @Nullable Resource<Model> itemPlayerHead() {
        return get("models/item/player_head.json");
    }

    @Override
    public @Nullable Resource<Model> itemPlentyPotterySherd() {
        return get("models/item/plenty_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemPodzol() {
        return get("models/item/podzol.json");
    }

    @Override
    public @Nullable Resource<Model> itemPointedDripstone() {
        return get("models/item/pointed_dripstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemPoisonousPotato() {
        return get("models/item/poisonous_potato.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolarBearSpawnEgg() {
        return get("models/item/polar_bear_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedAndesite() {
        return get("models/item/polished_andesite.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedAndesiteSlab() {
        return get("models/item/polished_andesite_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedAndesiteStairs() {
        return get("models/item/polished_andesite_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedBasalt() {
        return get("models/item/polished_basalt.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedBlackstone() {
        return get("models/item/polished_blackstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedBlackstoneBrickSlab() {
        return get("models/item/polished_blackstone_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedBlackstoneBrickStairs() {
        return get("models/item/polished_blackstone_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedBlackstoneBrickWall() {
        return get("models/item/polished_blackstone_brick_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedBlackstoneBricks() {
        return get("models/item/polished_blackstone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedBlackstoneButton() {
        return get("models/item/polished_blackstone_button.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedBlackstonePressurePlate() {
        return get("models/item/polished_blackstone_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedBlackstoneSlab() {
        return get("models/item/polished_blackstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedBlackstoneStairs() {
        return get("models/item/polished_blackstone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedBlackstoneWall() {
        return get("models/item/polished_blackstone_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedDeepslate() {
        return get("models/item/polished_deepslate.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedDeepslateSlab() {
        return get("models/item/polished_deepslate_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedDeepslateStairs() {
        return get("models/item/polished_deepslate_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedDeepslateWall() {
        return get("models/item/polished_deepslate_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedDiorite() {
        return get("models/item/polished_diorite.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedDioriteSlab() {
        return get("models/item/polished_diorite_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedDioriteStairs() {
        return get("models/item/polished_diorite_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedGranite() {
        return get("models/item/polished_granite.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedGraniteSlab() {
        return get("models/item/polished_granite_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedGraniteStairs() {
        return get("models/item/polished_granite_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedTuff() {
        return get("models/item/polished_tuff.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedTuffSlab() {
        return get("models/item/polished_tuff_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedTuffStairs() {
        return get("models/item/polished_tuff_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemPolishedTuffWall() {
        return get("models/item/polished_tuff_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemPoppedChorusFruit() {
        return get("models/item/popped_chorus_fruit.json");
    }

    @Override
    public @Nullable Resource<Model> itemPoppy() {
        return get("models/item/poppy.json");
    }

    @Override
    public @Nullable Resource<Model> itemPorkchop() {
        return get("models/item/porkchop.json");
    }

    @Override
    public @Nullable Resource<Model> itemPotato() {
        return get("models/item/potato.json");
    }

    @Override
    public @Nullable Resource<Model> itemPotion() {
        return get("models/item/potion.json");
    }

    @Override
    public @Nullable Resource<Model> itemPowderSnowBucket() {
        return get("models/item/powder_snow_bucket.json");
    }

    @Override
    public @Nullable Resource<Model> itemPoweredRail() {
        return get("models/item/powered_rail.json");
    }

    @Override
    public @Nullable Resource<Model> itemPrismarine() {
        return get("models/item/prismarine.json");
    }

    @Override
    public @Nullable Resource<Model> itemPrismarineBrickSlab() {
        return get("models/item/prismarine_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemPrismarineBrickStairs() {
        return get("models/item/prismarine_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemPrismarineBricks() {
        return get("models/item/prismarine_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemPrismarineCrystals() {
        return get("models/item/prismarine_crystals.json");
    }

    @Override
    public @Nullable Resource<Model> itemPrismarineShard() {
        return get("models/item/prismarine_shard.json");
    }

    @Override
    public @Nullable Resource<Model> itemPrismarineSlab() {
        return get("models/item/prismarine_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemPrismarineStairs() {
        return get("models/item/prismarine_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemPrismarineWall() {
        return get("models/item/prismarine_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemPrizePotterySherd() {
        return get("models/item/prize_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemPufferfish() {
        return get("models/item/pufferfish.json");
    }

    @Override
    public @Nullable Resource<Model> itemPufferfishBucket() {
        return get("models/item/pufferfish_bucket.json");
    }

    @Override
    public @Nullable Resource<Model> itemPufferfishSpawnEgg() {
        return get("models/item/pufferfish_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemPumpkin() {
        return get("models/item/pumpkin.json");
    }

    @Override
    public @Nullable Resource<Model> itemPumpkinPie() {
        return get("models/item/pumpkin_pie.json");
    }

    @Override
    public @Nullable Resource<Model> itemPumpkinSeeds() {
        return get("models/item/pumpkin_seeds.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpleBanner() {
        return get("models/item/purple_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpleBed() {
        return get("models/item/purple_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpleCandle() {
        return get("models/item/purple_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpleCarpet() {
        return get("models/item/purple_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpleConcrete() {
        return get("models/item/purple_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpleConcretePowder() {
        return get("models/item/purple_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpleDye() {
        return get("models/item/purple_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpleGlazedTerracotta() {
        return get("models/item/purple_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpleShulkerBox() {
        return get("models/item/purple_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpleStainedGlass() {
        return get("models/item/purple_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpleStainedGlassPane() {
        return get("models/item/purple_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpleTerracotta() {
        return get("models/item/purple_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpleWool() {
        return get("models/item/purple_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpurBlock() {
        return get("models/item/purpur_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpurPillar() {
        return get("models/item/purpur_pillar.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpurSlab() {
        return get("models/item/purpur_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemPurpurStairs() {
        return get("models/item/purpur_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemQuartz() {
        return get("models/item/quartz.json");
    }

    @Override
    public @Nullable Resource<Model> itemQuartzBlock() {
        return get("models/item/quartz_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemQuartzBricks() {
        return get("models/item/quartz_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemQuartzPillar() {
        return get("models/item/quartz_pillar.json");
    }

    @Override
    public @Nullable Resource<Model> itemQuartzSlab() {
        return get("models/item/quartz_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemQuartzStairs() {
        return get("models/item/quartz_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemRabbit() {
        return get("models/item/rabbit.json");
    }

    @Override
    public @Nullable Resource<Model> itemRabbitFoot() {
        return get("models/item/rabbit_foot.json");
    }

    @Override
    public @Nullable Resource<Model> itemRabbitHide() {
        return get("models/item/rabbit_hide.json");
    }

    @Override
    public @Nullable Resource<Model> itemRabbitSpawnEgg() {
        return get("models/item/rabbit_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemRabbitStew() {
        return get("models/item/rabbit_stew.json");
    }

    @Override
    public @Nullable Resource<Model> itemRail() {
        return get("models/item/rail.json");
    }

    @Override
    public @Nullable Resource<Model> itemRaiserArmorTrimSmithingTemplate() {
        return get("models/item/raiser_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemRavagerSpawnEgg() {
        return get("models/item/ravager_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemRawCopper() {
        return get("models/item/raw_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemRawCopperBlock() {
        return get("models/item/raw_copper_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemRawGold() {
        return get("models/item/raw_gold.json");
    }

    @Override
    public @Nullable Resource<Model> itemRawGoldBlock() {
        return get("models/item/raw_gold_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemRawIron() {
        return get("models/item/raw_iron.json");
    }

    @Override
    public @Nullable Resource<Model> itemRawIronBlock() {
        return get("models/item/raw_iron_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass() {
        return get("models/item/recovery_compass.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass00() {
        return get("models/item/recovery_compass_00.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass01() {
        return get("models/item/recovery_compass_01.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass02() {
        return get("models/item/recovery_compass_02.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass03() {
        return get("models/item/recovery_compass_03.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass04() {
        return get("models/item/recovery_compass_04.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass05() {
        return get("models/item/recovery_compass_05.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass06() {
        return get("models/item/recovery_compass_06.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass07() {
        return get("models/item/recovery_compass_07.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass08() {
        return get("models/item/recovery_compass_08.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass09() {
        return get("models/item/recovery_compass_09.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass10() {
        return get("models/item/recovery_compass_10.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass11() {
        return get("models/item/recovery_compass_11.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass12() {
        return get("models/item/recovery_compass_12.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass13() {
        return get("models/item/recovery_compass_13.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass14() {
        return get("models/item/recovery_compass_14.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass15() {
        return get("models/item/recovery_compass_15.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass17() {
        return get("models/item/recovery_compass_17.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass18() {
        return get("models/item/recovery_compass_18.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass19() {
        return get("models/item/recovery_compass_19.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass20() {
        return get("models/item/recovery_compass_20.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass21() {
        return get("models/item/recovery_compass_21.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass22() {
        return get("models/item/recovery_compass_22.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass23() {
        return get("models/item/recovery_compass_23.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass24() {
        return get("models/item/recovery_compass_24.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass25() {
        return get("models/item/recovery_compass_25.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass26() {
        return get("models/item/recovery_compass_26.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass27() {
        return get("models/item/recovery_compass_27.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass28() {
        return get("models/item/recovery_compass_28.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass29() {
        return get("models/item/recovery_compass_29.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass30() {
        return get("models/item/recovery_compass_30.json");
    }

    @Override
    public @Nullable Resource<Model> itemRecoveryCompass31() {
        return get("models/item/recovery_compass_31.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedBanner() {
        return get("models/item/red_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedBed() {
        return get("models/item/red_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedCandle() {
        return get("models/item/red_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedCarpet() {
        return get("models/item/red_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedConcrete() {
        return get("models/item/red_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedConcretePowder() {
        return get("models/item/red_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedDye() {
        return get("models/item/red_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedGlazedTerracotta() {
        return get("models/item/red_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedMushroom() {
        return get("models/item/red_mushroom.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedMushroomBlock() {
        return get("models/item/red_mushroom_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedNetherBrickSlab() {
        return get("models/item/red_nether_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedNetherBrickStairs() {
        return get("models/item/red_nether_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedNetherBrickWall() {
        return get("models/item/red_nether_brick_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedNetherBricks() {
        return get("models/item/red_nether_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedSand() {
        return get("models/item/red_sand.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedSandstone() {
        return get("models/item/red_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedSandstoneSlab() {
        return get("models/item/red_sandstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedSandstoneStairs() {
        return get("models/item/red_sandstone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedSandstoneWall() {
        return get("models/item/red_sandstone_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedShulkerBox() {
        return get("models/item/red_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedStainedGlass() {
        return get("models/item/red_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedStainedGlassPane() {
        return get("models/item/red_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedTerracotta() {
        return get("models/item/red_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedTulip() {
        return get("models/item/red_tulip.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedWool() {
        return get("models/item/red_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedstone() {
        return get("models/item/redstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedstoneBlock() {
        return get("models/item/redstone_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedstoneLamp() {
        return get("models/item/redstone_lamp.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedstoneOre() {
        return get("models/item/redstone_ore.json");
    }

    @Override
    public @Nullable Resource<Model> itemRedstoneTorch() {
        return get("models/item/redstone_torch.json");
    }

    @Override
    public @Nullable Resource<Model> itemReinforcedDeepslate() {
        return get("models/item/reinforced_deepslate.json");
    }

    @Override
    public @Nullable Resource<Model> itemRepeater() {
        return get("models/item/repeater.json");
    }

    @Override
    public @Nullable Resource<Model> itemRepeatingCommandBlock() {
        return get("models/item/repeating_command_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemRespawnAnchor() {
        return get("models/item/respawn_anchor.json");
    }

    @Override
    public @Nullable Resource<Model> itemRibArmorTrimSmithingTemplate() {
        return get("models/item/rib_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemRootedDirt() {
        return get("models/item/rooted_dirt.json");
    }

    @Override
    public @Nullable Resource<Model> itemRoseBush() {
        return get("models/item/rose_bush.json");
    }

    @Override
    public @Nullable Resource<Model> itemRottenFlesh() {
        return get("models/item/rotten_flesh.json");
    }

    @Override
    public @Nullable Resource<Model> itemSaddle() {
        return get("models/item/saddle.json");
    }

    @Override
    public @Nullable Resource<Model> itemSalmon() {
        return get("models/item/salmon.json");
    }

    @Override
    public @Nullable Resource<Model> itemSalmonBucket() {
        return get("models/item/salmon_bucket.json");
    }

    @Override
    public @Nullable Resource<Model> itemSalmonSpawnEgg() {
        return get("models/item/salmon_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemSand() {
        return get("models/item/sand.json");
    }

    @Override
    public @Nullable Resource<Model> itemSandstone() {
        return get("models/item/sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemSandstoneSlab() {
        return get("models/item/sandstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemSandstoneStairs() {
        return get("models/item/sandstone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemSandstoneWall() {
        return get("models/item/sandstone_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemScaffolding() {
        return get("models/item/scaffolding.json");
    }

    @Override
    public @Nullable Resource<Model> itemScrapePotterySherd() {
        return get("models/item/scrape_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemSculk() {
        return get("models/item/sculk.json");
    }

    @Override
    public @Nullable Resource<Model> itemSculkCatalyst() {
        return get("models/item/sculk_catalyst.json");
    }

    @Override
    public @Nullable Resource<Model> itemSculkSensor() {
        return get("models/item/sculk_sensor.json");
    }

    @Override
    public @Nullable Resource<Model> itemSculkShrieker() {
        return get("models/item/sculk_shrieker.json");
    }

    @Override
    public @Nullable Resource<Model> itemSculkVein() {
        return get("models/item/sculk_vein.json");
    }

    @Override
    public @Nullable Resource<Model> itemSeaLantern() {
        return get("models/item/sea_lantern.json");
    }

    @Override
    public @Nullable Resource<Model> itemSeaPickle() {
        return get("models/item/sea_pickle.json");
    }

    @Override
    public @Nullable Resource<Model> itemSeagrass() {
        return get("models/item/seagrass.json");
    }

    @Override
    public @Nullable Resource<Model> itemSentryArmorTrimSmithingTemplate() {
        return get("models/item/sentry_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemShaperArmorTrimSmithingTemplate() {
        return get("models/item/shaper_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemSheafPotterySherd() {
        return get("models/item/sheaf_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemShears() {
        return get("models/item/shears.json");
    }

    @Override
    public @Nullable Resource<Model> itemSheepSpawnEgg() {
        return get("models/item/sheep_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemShelterPotterySherd() {
        return get("models/item/shelter_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemShield() {
        return get("models/item/shield.json");
    }

    @Override
    public @Nullable Resource<Model> itemShieldBlocking() {
        return get("models/item/shield_blocking.json");
    }

    @Override
    public @Nullable Resource<Model> itemShortGrass() {
        return get("models/item/short_grass.json");
    }

    @Override
    public @Nullable Resource<Model> itemShroomlight() {
        return get("models/item/shroomlight.json");
    }

    @Override
    public @Nullable Resource<Model> itemShulkerBox() {
        return get("models/item/shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemShulkerShell() {
        return get("models/item/shulker_shell.json");
    }

    @Override
    public @Nullable Resource<Model> itemShulkerSpawnEgg() {
        return get("models/item/shulker_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemSilenceArmorTrimSmithingTemplate() {
        return get("models/item/silence_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemSilverfishSpawnEgg() {
        return get("models/item/silverfish_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemSkeletonHorseSpawnEgg() {
        return get("models/item/skeleton_horse_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemSkeletonSkull() {
        return get("models/item/skeleton_skull.json");
    }

    @Override
    public @Nullable Resource<Model> itemSkeletonSpawnEgg() {
        return get("models/item/skeleton_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemSkullBannerPattern() {
        return get("models/item/skull_banner_pattern.json");
    }

    @Override
    public @Nullable Resource<Model> itemSkullPotterySherd() {
        return get("models/item/skull_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemSlimeBall() {
        return get("models/item/slime_ball.json");
    }

    @Override
    public @Nullable Resource<Model> itemSlimeBlock() {
        return get("models/item/slime_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemSlimeSpawnEgg() {
        return get("models/item/slime_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmallAmethystBud() {
        return get("models/item/small_amethyst_bud.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmallDripleaf() {
        return get("models/item/small_dripleaf.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmithingTable() {
        return get("models/item/smithing_table.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmoker() {
        return get("models/item/smoker.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmoothBasalt() {
        return get("models/item/smooth_basalt.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmoothQuartz() {
        return get("models/item/smooth_quartz.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmoothQuartzSlab() {
        return get("models/item/smooth_quartz_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmoothQuartzStairs() {
        return get("models/item/smooth_quartz_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmoothRedSandstone() {
        return get("models/item/smooth_red_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmoothRedSandstoneSlab() {
        return get("models/item/smooth_red_sandstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmoothRedSandstoneStairs() {
        return get("models/item/smooth_red_sandstone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmoothSandstone() {
        return get("models/item/smooth_sandstone.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmoothSandstoneSlab() {
        return get("models/item/smooth_sandstone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmoothSandstoneStairs() {
        return get("models/item/smooth_sandstone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmoothStone() {
        return get("models/item/smooth_stone.json");
    }

    @Override
    public @Nullable Resource<Model> itemSmoothStoneSlab() {
        return get("models/item/smooth_stone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemSnifferEgg() {
        return get("models/item/sniffer_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemSnifferSpawnEgg() {
        return get("models/item/sniffer_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemSnortPotterySherd() {
        return get("models/item/snort_pottery_sherd.json");
    }

    @Override
    public @Nullable Resource<Model> itemSnoutArmorTrimSmithingTemplate() {
        return get("models/item/snout_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemSnow() {
        return get("models/item/snow.json");
    }

    @Override
    public @Nullable Resource<Model> itemSnowBlock() {
        return get("models/item/snow_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemSnowGolemSpawnEgg() {
        return get("models/item/snow_golem_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemSnowball() {
        return get("models/item/snowball.json");
    }

    @Override
    public @Nullable Resource<Model> itemSoulCampfire() {
        return get("models/item/soul_campfire.json");
    }

    @Override
    public @Nullable Resource<Model> itemSoulLantern() {
        return get("models/item/soul_lantern.json");
    }

    @Override
    public @Nullable Resource<Model> itemSoulSand() {
        return get("models/item/soul_sand.json");
    }

    @Override
    public @Nullable Resource<Model> itemSoulSoil() {
        return get("models/item/soul_soil.json");
    }

    @Override
    public @Nullable Resource<Model> itemSoulTorch() {
        return get("models/item/soul_torch.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpawner() {
        return get("models/item/spawner.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpectralArrow() {
        return get("models/item/spectral_arrow.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpiderEye() {
        return get("models/item/spider_eye.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpiderSpawnEgg() {
        return get("models/item/spider_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpireArmorTrimSmithingTemplate() {
        return get("models/item/spire_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemSplashPotion() {
        return get("models/item/splash_potion.json");
    }

    @Override
    public @Nullable Resource<Model> itemSponge() {
        return get("models/item/sponge.json");
    }

    @Override
    public @Nullable Resource<Model> itemSporeBlossom() {
        return get("models/item/spore_blossom.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceBoat() {
        return get("models/item/spruce_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceButton() {
        return get("models/item/spruce_button.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceChestBoat() {
        return get("models/item/spruce_chest_boat.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceDoor() {
        return get("models/item/spruce_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceFence() {
        return get("models/item/spruce_fence.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceFenceGate() {
        return get("models/item/spruce_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceHangingSign() {
        return get("models/item/spruce_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceLeaves() {
        return get("models/item/spruce_leaves.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceLog() {
        return get("models/item/spruce_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemSprucePlanks() {
        return get("models/item/spruce_planks.json");
    }

    @Override
    public @Nullable Resource<Model> itemSprucePressurePlate() {
        return get("models/item/spruce_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceSapling() {
        return get("models/item/spruce_sapling.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceSign() {
        return get("models/item/spruce_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceSlab() {
        return get("models/item/spruce_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceStairs() {
        return get("models/item/spruce_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceTrapdoor() {
        return get("models/item/spruce_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpruceWood() {
        return get("models/item/spruce_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpyglass() {
        return get("models/item/spyglass.json");
    }

    @Override
    public @Nullable Resource<Model> itemSpyglassInHand() {
        return get("models/item/spyglass_in_hand.json");
    }

    @Override
    public @Nullable Resource<Model> itemSquidSpawnEgg() {
        return get("models/item/squid_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemStick() {
        return get("models/item/stick.json");
    }

    @Override
    public @Nullable Resource<Model> itemStickyPiston() {
        return get("models/item/sticky_piston.json");
    }

    @Override
    public @Nullable Resource<Model> itemStone() {
        return get("models/item/stone.json");
    }

    @Override
    public @Nullable Resource<Model> itemStoneAxe() {
        return get("models/item/stone_axe.json");
    }

    @Override
    public @Nullable Resource<Model> itemStoneBrickSlab() {
        return get("models/item/stone_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemStoneBrickStairs() {
        return get("models/item/stone_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemStoneBrickWall() {
        return get("models/item/stone_brick_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemStoneBricks() {
        return get("models/item/stone_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemStoneButton() {
        return get("models/item/stone_button.json");
    }

    @Override
    public @Nullable Resource<Model> itemStoneHoe() {
        return get("models/item/stone_hoe.json");
    }

    @Override
    public @Nullable Resource<Model> itemStonePickaxe() {
        return get("models/item/stone_pickaxe.json");
    }

    @Override
    public @Nullable Resource<Model> itemStonePressurePlate() {
        return get("models/item/stone_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemStoneShovel() {
        return get("models/item/stone_shovel.json");
    }

    @Override
    public @Nullable Resource<Model> itemStoneSlab() {
        return get("models/item/stone_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemStoneStairs() {
        return get("models/item/stone_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemStoneSword() {
        return get("models/item/stone_sword.json");
    }

    @Override
    public @Nullable Resource<Model> itemStonecutter() {
        return get("models/item/stonecutter.json");
    }

    @Override
    public @Nullable Resource<Model> itemStraySpawnEgg() {
        return get("models/item/stray_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemStriderSpawnEgg() {
        return get("models/item/strider_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemString() {
        return get("models/item/string.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedAcaciaLog() {
        return get("models/item/stripped_acacia_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedAcaciaWood() {
        return get("models/item/stripped_acacia_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedBambooBlock() {
        return get("models/item/stripped_bamboo_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedBirchLog() {
        return get("models/item/stripped_birch_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedBirchWood() {
        return get("models/item/stripped_birch_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedCherryLog() {
        return get("models/item/stripped_cherry_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedCherryWood() {
        return get("models/item/stripped_cherry_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedCrimsonHyphae() {
        return get("models/item/stripped_crimson_hyphae.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedCrimsonStem() {
        return get("models/item/stripped_crimson_stem.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedDarkOakLog() {
        return get("models/item/stripped_dark_oak_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedDarkOakWood() {
        return get("models/item/stripped_dark_oak_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedJungleLog() {
        return get("models/item/stripped_jungle_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedJungleWood() {
        return get("models/item/stripped_jungle_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedMangroveLog() {
        return get("models/item/stripped_mangrove_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedMangroveWood() {
        return get("models/item/stripped_mangrove_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedOakLog() {
        return get("models/item/stripped_oak_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedOakWood() {
        return get("models/item/stripped_oak_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedSpruceLog() {
        return get("models/item/stripped_spruce_log.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedSpruceWood() {
        return get("models/item/stripped_spruce_wood.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedWarpedHyphae() {
        return get("models/item/stripped_warped_hyphae.json");
    }

    @Override
    public @Nullable Resource<Model> itemStrippedWarpedStem() {
        return get("models/item/stripped_warped_stem.json");
    }

    @Override
    public @Nullable Resource<Model> itemStructureBlock() {
        return get("models/item/structure_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemStructureVoid() {
        return get("models/item/structure_void.json");
    }

    @Override
    public @Nullable Resource<Model> itemSugar() {
        return get("models/item/sugar.json");
    }

    @Override
    public @Nullable Resource<Model> itemSugarCane() {
        return get("models/item/sugar_cane.json");
    }

    @Override
    public @Nullable Resource<Model> itemSunflower() {
        return get("models/item/sunflower.json");
    }

    @Override
    public @Nullable Resource<Model> itemSuspiciousGravel() {
        return get("models/item/suspicious_gravel.json");
    }

    @Override
    public @Nullable Resource<Model> itemSuspiciousSand() {
        return get("models/item/suspicious_sand.json");
    }

    @Override
    public @Nullable Resource<Model> itemSuspiciousStew() {
        return get("models/item/suspicious_stew.json");
    }

    @Override
    public @Nullable Resource<Model> itemSweetBerries() {
        return get("models/item/sweet_berries.json");
    }

    @Override
    public @Nullable Resource<Model> itemTadpoleBucket() {
        return get("models/item/tadpole_bucket.json");
    }

    @Override
    public @Nullable Resource<Model> itemTadpoleSpawnEgg() {
        return get("models/item/tadpole_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemTallGrass() {
        return get("models/item/tall_grass.json");
    }

    @Override
    public @Nullable Resource<Model> itemTarget() {
        return get("models/item/target.json");
    }

    @Override
    public @Nullable Resource<Model> itemTemplateBanner() {
        return get("models/item/template_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemTemplateBed() {
        return get("models/item/template_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemTemplateMusicDisc() {
        return get("models/item/template_music_disc.json");
    }

    @Override
    public @Nullable Resource<Model> itemTemplateShulkerBox() {
        return get("models/item/template_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemTemplateSkull() {
        return get("models/item/template_skull.json");
    }

    @Override
    public @Nullable Resource<Model> itemTemplateSpawnEgg() {
        return get("models/item/template_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemTerracotta() {
        return get("models/item/terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemTideArmorTrimSmithingTemplate() {
        return get("models/item/tide_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemTintedGlass() {
        return get("models/item/tinted_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemTippedArrow() {
        return get("models/item/tipped_arrow.json");
    }

    @Override
    public @Nullable Resource<Model> itemTnt() {
        return get("models/item/tnt.json");
    }

    @Override
    public @Nullable Resource<Model> itemTntMinecart() {
        return get("models/item/tnt_minecart.json");
    }

    @Override
    public @Nullable Resource<Model> itemTootingGoatHorn() {
        return get("models/item/tooting_goat_horn.json");
    }

    @Override
    public @Nullable Resource<Model> itemTorch() {
        return get("models/item/torch.json");
    }

    @Override
    public @Nullable Resource<Model> itemTorchflower() {
        return get("models/item/torchflower.json");
    }

    @Override
    public @Nullable Resource<Model> itemTorchflowerSeeds() {
        return get("models/item/torchflower_seeds.json");
    }

    @Override
    public @Nullable Resource<Model> itemTotemOfUndying() {
        return get("models/item/totem_of_undying.json");
    }

    @Override
    public @Nullable Resource<Model> itemTraderLlamaSpawnEgg() {
        return get("models/item/trader_llama_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemTrappedChest() {
        return get("models/item/trapped_chest.json");
    }

    @Override
    public @Nullable Resource<Model> itemTrialKey() {
        return get("models/item/trial_key.json");
    }

    @Override
    public @Nullable Resource<Model> itemTrialSpawner() {
        return get("models/item/trial_spawner.json");
    }

    @Override
    public @Nullable Resource<Model> itemTrident() {
        return get("models/item/trident.json");
    }

    @Override
    public @Nullable Resource<Model> itemTridentInHand() {
        return get("models/item/trident_in_hand.json");
    }

    @Override
    public @Nullable Resource<Model> itemTridentThrowing() {
        return get("models/item/trident_throwing.json");
    }

    @Override
    public @Nullable Resource<Model> itemTripwireHook() {
        return get("models/item/tripwire_hook.json");
    }

    @Override
    public @Nullable Resource<Model> itemTropicalFish() {
        return get("models/item/tropical_fish.json");
    }

    @Override
    public @Nullable Resource<Model> itemTropicalFishBucket() {
        return get("models/item/tropical_fish_bucket.json");
    }

    @Override
    public @Nullable Resource<Model> itemTropicalFishSpawnEgg() {
        return get("models/item/tropical_fish_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemTubeCoral() {
        return get("models/item/tube_coral.json");
    }

    @Override
    public @Nullable Resource<Model> itemTubeCoralBlock() {
        return get("models/item/tube_coral_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemTubeCoralFan() {
        return get("models/item/tube_coral_fan.json");
    }

    @Override
    public @Nullable Resource<Model> itemTuff() {
        return get("models/item/tuff.json");
    }

    @Override
    public @Nullable Resource<Model> itemTuffBrickSlab() {
        return get("models/item/tuff_brick_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemTuffBrickStairs() {
        return get("models/item/tuff_brick_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemTuffBrickWall() {
        return get("models/item/tuff_brick_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemTuffBricks() {
        return get("models/item/tuff_bricks.json");
    }

    @Override
    public @Nullable Resource<Model> itemTuffSlab() {
        return get("models/item/tuff_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemTuffStairs() {
        return get("models/item/tuff_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemTuffWall() {
        return get("models/item/tuff_wall.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleEgg() {
        return get("models/item/turtle_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleHelmet() {
        return get("models/item/turtle_helmet.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleHelmetAmethystTrim() {
        return get("models/item/turtle_helmet_amethyst_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleHelmetCopperTrim() {
        return get("models/item/turtle_helmet_copper_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleHelmetDiamondTrim() {
        return get("models/item/turtle_helmet_diamond_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleHelmetEmeraldTrim() {
        return get("models/item/turtle_helmet_emerald_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleHelmetGoldTrim() {
        return get("models/item/turtle_helmet_gold_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleHelmetIronTrim() {
        return get("models/item/turtle_helmet_iron_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleHelmetLapisTrim() {
        return get("models/item/turtle_helmet_lapis_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleHelmetNetheriteTrim() {
        return get("models/item/turtle_helmet_netherite_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleHelmetQuartzTrim() {
        return get("models/item/turtle_helmet_quartz_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleHelmetRedstoneTrim() {
        return get("models/item/turtle_helmet_redstone_trim.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleScute() {
        return get("models/item/turtle_scute.json");
    }

    @Override
    public @Nullable Resource<Model> itemTurtleSpawnEgg() {
        return get("models/item/turtle_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemTwistingVines() {
        return get("models/item/twisting_vines.json");
    }

    @Override
    public @Nullable Resource<Model> itemVault() {
        return get("models/item/vault.json");
    }

    @Override
    public @Nullable Resource<Model> itemVerdantFroglight() {
        return get("models/item/verdant_froglight.json");
    }

    @Override
    public @Nullable Resource<Model> itemVexArmorTrimSmithingTemplate() {
        return get("models/item/vex_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemVexSpawnEgg() {
        return get("models/item/vex_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemVillagerSpawnEgg() {
        return get("models/item/villager_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemVindicatorSpawnEgg() {
        return get("models/item/vindicator_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemVine() {
        return get("models/item/vine.json");
    }

    @Override
    public @Nullable Resource<Model> itemWanderingTraderSpawnEgg() {
        return get("models/item/wandering_trader_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemWardArmorTrimSmithingTemplate() {
        return get("models/item/ward_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemWardenSpawnEgg() {
        return get("models/item/warden_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedButton() {
        return get("models/item/warped_button.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedDoor() {
        return get("models/item/warped_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedFence() {
        return get("models/item/warped_fence.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedFenceGate() {
        return get("models/item/warped_fence_gate.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedFungus() {
        return get("models/item/warped_fungus.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedFungusOnAStick() {
        return get("models/item/warped_fungus_on_a_stick.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedHangingSign() {
        return get("models/item/warped_hanging_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedHyphae() {
        return get("models/item/warped_hyphae.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedNylium() {
        return get("models/item/warped_nylium.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedPlanks() {
        return get("models/item/warped_planks.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedPressurePlate() {
        return get("models/item/warped_pressure_plate.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedRoots() {
        return get("models/item/warped_roots.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedSign() {
        return get("models/item/warped_sign.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedSlab() {
        return get("models/item/warped_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedStairs() {
        return get("models/item/warped_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedStem() {
        return get("models/item/warped_stem.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedTrapdoor() {
        return get("models/item/warped_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemWarpedWartBlock() {
        return get("models/item/warped_wart_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaterBucket() {
        return get("models/item/water_bucket.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedChiseledCopper() {
        return get("models/item/waxed_chiseled_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedCopperBlock() {
        return get("models/item/waxed_copper_block.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedCopperBulb() {
        return get("models/item/waxed_copper_bulb.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedCopperDoor() {
        return get("models/item/waxed_copper_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedCopperGrate() {
        return get("models/item/waxed_copper_grate.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedCopperTrapdoor() {
        return get("models/item/waxed_copper_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedCutCopper() {
        return get("models/item/waxed_cut_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedCutCopperSlab() {
        return get("models/item/waxed_cut_copper_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedCutCopperStairs() {
        return get("models/item/waxed_cut_copper_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedExposedChiseledCopper() {
        return get("models/item/waxed_exposed_chiseled_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedExposedCopper() {
        return get("models/item/waxed_exposed_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedExposedCopperBulb() {
        return get("models/item/waxed_exposed_copper_bulb.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedExposedCopperDoor() {
        return get("models/item/waxed_exposed_copper_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedExposedCopperGrate() {
        return get("models/item/waxed_exposed_copper_grate.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedExposedCopperTrapdoor() {
        return get("models/item/waxed_exposed_copper_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedExposedCutCopper() {
        return get("models/item/waxed_exposed_cut_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedExposedCutCopperSlab() {
        return get("models/item/waxed_exposed_cut_copper_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedExposedCutCopperStairs() {
        return get("models/item/waxed_exposed_cut_copper_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedOxidizedChiseledCopper() {
        return get("models/item/waxed_oxidized_chiseled_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedOxidizedCopper() {
        return get("models/item/waxed_oxidized_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedOxidizedCopperBulb() {
        return get("models/item/waxed_oxidized_copper_bulb.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedOxidizedCopperDoor() {
        return get("models/item/waxed_oxidized_copper_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedOxidizedCopperGrate() {
        return get("models/item/waxed_oxidized_copper_grate.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedOxidizedCopperTrapdoor() {
        return get("models/item/waxed_oxidized_copper_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedOxidizedCutCopper() {
        return get("models/item/waxed_oxidized_cut_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedOxidizedCutCopperSlab() {
        return get("models/item/waxed_oxidized_cut_copper_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedOxidizedCutCopperStairs() {
        return get("models/item/waxed_oxidized_cut_copper_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedWeatheredChiseledCopper() {
        return get("models/item/waxed_weathered_chiseled_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedWeatheredCopper() {
        return get("models/item/waxed_weathered_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedWeatheredCopperBulb() {
        return get("models/item/waxed_weathered_copper_bulb.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedWeatheredCopperDoor() {
        return get("models/item/waxed_weathered_copper_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedWeatheredCopperGrate() {
        return get("models/item/waxed_weathered_copper_grate.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedWeatheredCopperTrapdoor() {
        return get("models/item/waxed_weathered_copper_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedWeatheredCutCopper() {
        return get("models/item/waxed_weathered_cut_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedWeatheredCutCopperSlab() {
        return get("models/item/waxed_weathered_cut_copper_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemWaxedWeatheredCutCopperStairs() {
        return get("models/item/waxed_weathered_cut_copper_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemWayfinderArmorTrimSmithingTemplate() {
        return get("models/item/wayfinder_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemWeatheredChiseledCopper() {
        return get("models/item/weathered_chiseled_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWeatheredCopper() {
        return get("models/item/weathered_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWeatheredCopperBulb() {
        return get("models/item/weathered_copper_bulb.json");
    }

    @Override
    public @Nullable Resource<Model> itemWeatheredCopperDoor() {
        return get("models/item/weathered_copper_door.json");
    }

    @Override
    public @Nullable Resource<Model> itemWeatheredCopperGrate() {
        return get("models/item/weathered_copper_grate.json");
    }

    @Override
    public @Nullable Resource<Model> itemWeatheredCopperTrapdoor() {
        return get("models/item/weathered_copper_trapdoor.json");
    }

    @Override
    public @Nullable Resource<Model> itemWeatheredCutCopper() {
        return get("models/item/weathered_cut_copper.json");
    }

    @Override
    public @Nullable Resource<Model> itemWeatheredCutCopperSlab() {
        return get("models/item/weathered_cut_copper_slab.json");
    }

    @Override
    public @Nullable Resource<Model> itemWeatheredCutCopperStairs() {
        return get("models/item/weathered_cut_copper_stairs.json");
    }

    @Override
    public @Nullable Resource<Model> itemWeepingVines() {
        return get("models/item/weeping_vines.json");
    }

    @Override
    public @Nullable Resource<Model> itemWetSponge() {
        return get("models/item/wet_sponge.json");
    }

    @Override
    public @Nullable Resource<Model> itemWheat() {
        return get("models/item/wheat.json");
    }

    @Override
    public @Nullable Resource<Model> itemWheatSeeds() {
        return get("models/item/wheat_seeds.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteBanner() {
        return get("models/item/white_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteBed() {
        return get("models/item/white_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteCandle() {
        return get("models/item/white_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteCarpet() {
        return get("models/item/white_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteConcrete() {
        return get("models/item/white_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteConcretePowder() {
        return get("models/item/white_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteDye() {
        return get("models/item/white_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteGlazedTerracotta() {
        return get("models/item/white_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteShulkerBox() {
        return get("models/item/white_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteStainedGlass() {
        return get("models/item/white_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteStainedGlassPane() {
        return get("models/item/white_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteTerracotta() {
        return get("models/item/white_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteTulip() {
        return get("models/item/white_tulip.json");
    }

    @Override
    public @Nullable Resource<Model> itemWhiteWool() {
        return get("models/item/white_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemWildArmorTrimSmithingTemplate() {
        return get("models/item/wild_armor_trim_smithing_template.json");
    }

    @Override
    public @Nullable Resource<Model> itemWindCharge() {
        return get("models/item/wind_charge.json");
    }

    @Override
    public @Nullable Resource<Model> itemWitchSpawnEgg() {
        return get("models/item/witch_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemWitherRose() {
        return get("models/item/wither_rose.json");
    }

    @Override
    public @Nullable Resource<Model> itemWitherSkeletonSkull() {
        return get("models/item/wither_skeleton_skull.json");
    }

    @Override
    public @Nullable Resource<Model> itemWitherSkeletonSpawnEgg() {
        return get("models/item/wither_skeleton_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemWitherSpawnEgg() {
        return get("models/item/wither_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemWolfArmor() {
        return get("models/item/wolf_armor.json");
    }

    @Override
    public @Nullable Resource<Model> itemWolfSpawnEgg() {
        return get("models/item/wolf_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemWoodenAxe() {
        return get("models/item/wooden_axe.json");
    }

    @Override
    public @Nullable Resource<Model> itemWoodenHoe() {
        return get("models/item/wooden_hoe.json");
    }

    @Override
    public @Nullable Resource<Model> itemWoodenPickaxe() {
        return get("models/item/wooden_pickaxe.json");
    }

    @Override
    public @Nullable Resource<Model> itemWoodenShovel() {
        return get("models/item/wooden_shovel.json");
    }

    @Override
    public @Nullable Resource<Model> itemWoodenSword() {
        return get("models/item/wooden_sword.json");
    }

    @Override
    public @Nullable Resource<Model> itemWritableBook() {
        return get("models/item/writable_book.json");
    }

    @Override
    public @Nullable Resource<Model> itemWrittenBook() {
        return get("models/item/written_book.json");
    }

    @Override
    public @Nullable Resource<Model> itemYellowBanner() {
        return get("models/item/yellow_banner.json");
    }

    @Override
    public @Nullable Resource<Model> itemYellowBed() {
        return get("models/item/yellow_bed.json");
    }

    @Override
    public @Nullable Resource<Model> itemYellowCandle() {
        return get("models/item/yellow_candle.json");
    }

    @Override
    public @Nullable Resource<Model> itemYellowCarpet() {
        return get("models/item/yellow_carpet.json");
    }

    @Override
    public @Nullable Resource<Model> itemYellowConcrete() {
        return get("models/item/yellow_concrete.json");
    }

    @Override
    public @Nullable Resource<Model> itemYellowConcretePowder() {
        return get("models/item/yellow_concrete_powder.json");
    }

    @Override
    public @Nullable Resource<Model> itemYellowDye() {
        return get("models/item/yellow_dye.json");
    }

    @Override
    public @Nullable Resource<Model> itemYellowGlazedTerracotta() {
        return get("models/item/yellow_glazed_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemYellowShulkerBox() {
        return get("models/item/yellow_shulker_box.json");
    }

    @Override
    public @Nullable Resource<Model> itemYellowStainedGlass() {
        return get("models/item/yellow_stained_glass.json");
    }

    @Override
    public @Nullable Resource<Model> itemYellowStainedGlassPane() {
        return get("models/item/yellow_stained_glass_pane.json");
    }

    @Override
    public @Nullable Resource<Model> itemYellowTerracotta() {
        return get("models/item/yellow_terracotta.json");
    }

    @Override
    public @Nullable Resource<Model> itemYellowWool() {
        return get("models/item/yellow_wool.json");
    }

    @Override
    public @Nullable Resource<Model> itemZoglinSpawnEgg() {
        return get("models/item/zoglin_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemZombieHead() {
        return get("models/item/zombie_head.json");
    }

    @Override
    public @Nullable Resource<Model> itemZombieHorseSpawnEgg() {
        return get("models/item/zombie_horse_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemZombieSpawnEgg() {
        return get("models/item/zombie_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemZombieVillagerSpawnEgg() {
        return get("models/item/zombie_villager_spawn_egg.json");
    }

    @Override
    public @Nullable Resource<Model> itemZombifiedPiglinSpawnEgg() {
        return get("models/item/zombified_piglin_spawn_egg.json");
    }

    private @Nullable Resource<Model> get(@NotNull String path) {
        return this.nexo.getResource(Resource.Type.MODEL, Location.of("minecraft", path));
    }

}
