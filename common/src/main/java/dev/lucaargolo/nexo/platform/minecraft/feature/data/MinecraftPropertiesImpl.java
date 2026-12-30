package dev.lucaargolo.nexo.platform.minecraft.feature.data;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.feature.MinecraftFeature;
import dev.lucaargolo.nexo.api.feature.data.DataBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.data.MinecraftProperties;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public final class MinecraftPropertiesImpl implements MinecraftProperties {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftPropertiesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaButtonFace() {
        return getConstrained("acacia_button/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaButtonFacing() {
        return getConstrained("acacia_button/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaButtonPowered() {
        return getConstrained("acacia_button/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorFacing() {
        return getConstrained("acacia_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorHalf() {
        return getConstrained("acacia_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorHinge() {
        return getConstrained("acacia_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorOpen() {
        return getConstrained("acacia_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorPowered() {
        return getConstrained("acacia_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceEast() {
        return getConstrained("acacia_fence/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceNorth() {
        return getConstrained("acacia_fence/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceSouth() {
        return getConstrained("acacia_fence/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceWaterlogged() {
        return getConstrained("acacia_fence/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceWest() {
        return getConstrained("acacia_fence/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGateFacing() {
        return getConstrained("acacia_fence_gate/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGateInWall() {
        return getConstrained("acacia_fence_gate/in_wall");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGateOpen() {
        return getConstrained("acacia_fence_gate/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGatePowered() {
        return getConstrained("acacia_fence_gate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignAttached() {
        return getConstrained("acacia_hanging_sign/attached");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignRotation() {
        return getConstrained("acacia_hanging_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignWaterlogged() {
        return getConstrained("acacia_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesDistance() {
        return getConstrained("acacia_leaves/distance");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesPersistent() {
        return getConstrained("acacia_leaves/persistent");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesWaterlogged() {
        return getConstrained("acacia_leaves/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLogAxis() {
        return getConstrained("acacia_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaPressurePlatePowered() {
        return getConstrained("acacia_pressure_plate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSaplingStage() {
        return getConstrained("acacia_sapling/stage");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSlabType() {
        return getConstrained("acacia_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSlabWaterlogged() {
        return getConstrained("acacia_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsFacing() {
        return getConstrained("acacia_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsHalf() {
        return getConstrained("acacia_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsShape() {
        return getConstrained("acacia_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsWaterlogged() {
        return getConstrained("acacia_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorFacing() {
        return getConstrained("acacia_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorHalf() {
        return getConstrained("acacia_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorOpen() {
        return getConstrained("acacia_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorPowered() {
        return getConstrained("acacia_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorWaterlogged() {
        return getConstrained("acacia_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallHangingSignFacing() {
        return getConstrained("acacia_wall_hanging_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallHangingSignWaterlogged() {
        return getConstrained("acacia_wall_hanging_sign/waterlogged");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWoodAxis() {
        return getConstrained("acacia_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailPowered() {
        return getConstrained("activator_rail/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailShape() {
        return getConstrained("activator_rail/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailWaterlogged() {
        return getConstrained("activator_rail/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> amethystClusterFacing() {
        return getConstrained("amethyst_cluster/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> amethystClusterWaterlogged() {
        return getConstrained("amethyst_cluster/waterlogged");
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
        return getConstrained("andesite_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallNorth() {
        return getConstrained("andesite_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallSouth() {
        return getConstrained("andesite_wall/south");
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
        return getConstrained("andesite_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> anvilFacing() {
        return getConstrained("anvil/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> attachedMelonStemFacing() {
        return getConstrained("attached_melon_stem/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> attachedPumpkinStemFacing() {
        return getConstrained("attached_pumpkin_stem/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> azaleaLeavesDistance() {
        return getConstrained("azalea_leaves/distance");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> azaleaLeavesPersistent() {
        return getConstrained("azalea_leaves/persistent");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> azaleaLeavesWaterlogged() {
        return getConstrained("azalea_leaves/waterlogged");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooBlockAxis() {
        return getConstrained("bamboo_block/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonFace() {
        return getConstrained("bamboo_button/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonFacing() {
        return getConstrained("bamboo_button/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonPowered() {
        return getConstrained("bamboo_button/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorFacing() {
        return getConstrained("bamboo_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorHalf() {
        return getConstrained("bamboo_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorHinge() {
        return getConstrained("bamboo_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorOpen() {
        return getConstrained("bamboo_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorPowered() {
        return getConstrained("bamboo_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceEast() {
        return getConstrained("bamboo_fence/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceNorth() {
        return getConstrained("bamboo_fence/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceSouth() {
        return getConstrained("bamboo_fence/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceWaterlogged() {
        return getConstrained("bamboo_fence/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceWest() {
        return getConstrained("bamboo_fence/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateFacing() {
        return getConstrained("bamboo_fence_gate/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateInWall() {
        return getConstrained("bamboo_fence_gate/in_wall");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateOpen() {
        return getConstrained("bamboo_fence_gate/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGatePowered() {
        return getConstrained("bamboo_fence_gate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignAttached() {
        return getConstrained("bamboo_hanging_sign/attached");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignRotation() {
        return getConstrained("bamboo_hanging_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignWaterlogged() {
        return getConstrained("bamboo_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicSlabType() {
        return getConstrained("bamboo_mosaic_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicSlabWaterlogged() {
        return getConstrained("bamboo_mosaic_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsFacing() {
        return getConstrained("bamboo_mosaic_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsHalf() {
        return getConstrained("bamboo_mosaic_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsShape() {
        return getConstrained("bamboo_mosaic_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsWaterlogged() {
        return getConstrained("bamboo_mosaic_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooPressurePlatePowered() {
        return getConstrained("bamboo_pressure_plate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSignRotation() {
        return getConstrained("bamboo_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSignWaterlogged() {
        return getConstrained("bamboo_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSlabType() {
        return getConstrained("bamboo_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSlabWaterlogged() {
        return getConstrained("bamboo_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsFacing() {
        return getConstrained("bamboo_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsHalf() {
        return getConstrained("bamboo_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsShape() {
        return getConstrained("bamboo_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsWaterlogged() {
        return getConstrained("bamboo_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorFacing() {
        return getConstrained("bamboo_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorHalf() {
        return getConstrained("bamboo_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorOpen() {
        return getConstrained("bamboo_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorPowered() {
        return getConstrained("bamboo_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorWaterlogged() {
        return getConstrained("bamboo_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallHangingSignFacing() {
        return getConstrained("bamboo_wall_hanging_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallHangingSignWaterlogged() {
        return getConstrained("bamboo_wall_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallSignFacing() {
        return getConstrained("bamboo_wall_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallSignWaterlogged() {
        return getConstrained("bamboo_wall_sign/waterlogged");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> barrierWaterlogged() {
        return getConstrained("barrier/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> basaltAxis() {
        return getConstrained("basalt/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestFacing() {
        return getConstrained("bee_nest/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestHoneyLevel() {
        return getConstrained("bee_nest/honey_level");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveFacing() {
        return getConstrained("beehive/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveHoneyLevel() {
        return getConstrained("beehive/honey_level");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> beetrootsAge() {
        return getConstrained("beetroots/age");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bellPowered() {
        return getConstrained("bell/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafFacing() {
        return getConstrained("big_dripleaf/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafTilt() {
        return getConstrained("big_dripleaf/tilt");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafWaterlogged() {
        return getConstrained("big_dripleaf/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafStemFacing() {
        return getConstrained("big_dripleaf_stem/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafStemWaterlogged() {
        return getConstrained("big_dripleaf_stem/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchButtonFace() {
        return getConstrained("birch_button/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchButtonFacing() {
        return getConstrained("birch_button/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchButtonPowered() {
        return getConstrained("birch_button/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorFacing() {
        return getConstrained("birch_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorHalf() {
        return getConstrained("birch_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorHinge() {
        return getConstrained("birch_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorOpen() {
        return getConstrained("birch_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorPowered() {
        return getConstrained("birch_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceEast() {
        return getConstrained("birch_fence/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceNorth() {
        return getConstrained("birch_fence/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceSouth() {
        return getConstrained("birch_fence/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceWaterlogged() {
        return getConstrained("birch_fence/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceWest() {
        return getConstrained("birch_fence/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGateFacing() {
        return getConstrained("birch_fence_gate/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGateInWall() {
        return getConstrained("birch_fence_gate/in_wall");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGateOpen() {
        return getConstrained("birch_fence_gate/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGatePowered() {
        return getConstrained("birch_fence_gate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignAttached() {
        return getConstrained("birch_hanging_sign/attached");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignRotation() {
        return getConstrained("birch_hanging_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignWaterlogged() {
        return getConstrained("birch_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesDistance() {
        return getConstrained("birch_leaves/distance");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesPersistent() {
        return getConstrained("birch_leaves/persistent");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesWaterlogged() {
        return getConstrained("birch_leaves/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchLogAxis() {
        return getConstrained("birch_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchPressurePlatePowered() {
        return getConstrained("birch_pressure_plate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchSaplingStage() {
        return getConstrained("birch_sapling/stage");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchSlabType() {
        return getConstrained("birch_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchSlabWaterlogged() {
        return getConstrained("birch_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsFacing() {
        return getConstrained("birch_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsHalf() {
        return getConstrained("birch_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsShape() {
        return getConstrained("birch_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsWaterlogged() {
        return getConstrained("birch_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorFacing() {
        return getConstrained("birch_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorHalf() {
        return getConstrained("birch_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorOpen() {
        return getConstrained("birch_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorPowered() {
        return getConstrained("birch_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorWaterlogged() {
        return getConstrained("birch_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallHangingSignFacing() {
        return getConstrained("birch_wall_hanging_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallHangingSignWaterlogged() {
        return getConstrained("birch_wall_hanging_sign/waterlogged");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> birchWoodAxis() {
        return getConstrained("birch_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackBannerRotation() {
        return getConstrained("black_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedFacing() {
        return getConstrained("black_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedOccupied() {
        return getConstrained("black_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedPart() {
        return getConstrained("black_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleCandles() {
        return getConstrained("black_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleLit() {
        return getConstrained("black_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleWaterlogged() {
        return getConstrained("black_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleCakeLit() {
        return getConstrained("black_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackGlazedTerracottaFacing() {
        return getConstrained("black_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackShulkerBoxFacing() {
        return getConstrained("black_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneEast() {
        return getConstrained("black_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneNorth() {
        return getConstrained("black_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneSouth() {
        return getConstrained("black_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWaterlogged() {
        return getConstrained("black_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWest() {
        return getConstrained("black_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackWallBannerFacing() {
        return getConstrained("black_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneSlabType() {
        return getConstrained("blackstone_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneSlabWaterlogged() {
        return getConstrained("blackstone_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsFacing() {
        return getConstrained("blackstone_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsHalf() {
        return getConstrained("blackstone_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsShape() {
        return getConstrained("blackstone_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsWaterlogged() {
        return getConstrained("blackstone_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallEast() {
        return getConstrained("blackstone_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallNorth() {
        return getConstrained("blackstone_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallSouth() {
        return getConstrained("blackstone_wall/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallUp() {
        return getConstrained("blackstone_wall/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallWaterlogged() {
        return getConstrained("blackstone_wall/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallWest() {
        return getConstrained("blackstone_wall/west");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueBannerRotation() {
        return getConstrained("blue_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedFacing() {
        return getConstrained("blue_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedOccupied() {
        return getConstrained("blue_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedPart() {
        return getConstrained("blue_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleCandles() {
        return getConstrained("blue_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleLit() {
        return getConstrained("blue_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleWaterlogged() {
        return getConstrained("blue_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleCakeLit() {
        return getConstrained("blue_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueGlazedTerracottaFacing() {
        return getConstrained("blue_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueShulkerBoxFacing() {
        return getConstrained("blue_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneEast() {
        return getConstrained("blue_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneNorth() {
        return getConstrained("blue_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneSouth() {
        return getConstrained("blue_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWaterlogged() {
        return getConstrained("blue_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWest() {
        return getConstrained("blue_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> blueWallBannerFacing() {
        return getConstrained("blue_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> boneBlockAxis() {
        return getConstrained("bone_block/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralWaterlogged() {
        return getConstrained("brain_coral/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralFanWaterlogged() {
        return getConstrained("brain_coral_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralWallFanFacing() {
        return getConstrained("brain_coral_wall_fan/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralWallFanWaterlogged() {
        return getConstrained("brain_coral_wall_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brewingStandHasBottle0() {
        return getConstrained("brewing_stand/has_bottle_0");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brewingStandHasBottle1() {
        return getConstrained("brewing_stand/has_bottle_1");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brewingStandHasBottle2() {
        return getConstrained("brewing_stand/has_bottle_2");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brickSlabType() {
        return getConstrained("brick_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brickSlabWaterlogged() {
        return getConstrained("brick_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsFacing() {
        return getConstrained("brick_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsHalf() {
        return getConstrained("brick_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsShape() {
        return getConstrained("brick_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsWaterlogged() {
        return getConstrained("brick_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallEast() {
        return getConstrained("brick_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallNorth() {
        return getConstrained("brick_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallSouth() {
        return getConstrained("brick_wall/south");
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
        return getConstrained("brick_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownBannerRotation() {
        return getConstrained("brown_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedFacing() {
        return getConstrained("brown_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedOccupied() {
        return getConstrained("brown_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedPart() {
        return getConstrained("brown_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleCandles() {
        return getConstrained("brown_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleLit() {
        return getConstrained("brown_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleWaterlogged() {
        return getConstrained("brown_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleCakeLit() {
        return getConstrained("brown_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownGlazedTerracottaFacing() {
        return getConstrained("brown_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockDown() {
        return getConstrained("brown_mushroom_block/down");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockEast() {
        return getConstrained("brown_mushroom_block/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockNorth() {
        return getConstrained("brown_mushroom_block/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockSouth() {
        return getConstrained("brown_mushroom_block/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockUp() {
        return getConstrained("brown_mushroom_block/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockWest() {
        return getConstrained("brown_mushroom_block/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownShulkerBoxFacing() {
        return getConstrained("brown_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneEast() {
        return getConstrained("brown_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneNorth() {
        return getConstrained("brown_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneSouth() {
        return getConstrained("brown_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneWaterlogged() {
        return getConstrained("brown_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneWest() {
        return getConstrained("brown_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> brownWallBannerFacing() {
        return getConstrained("brown_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleColumnDrag() {
        return getConstrained("bubble_column/drag");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWaterlogged() {
        return getConstrained("bubble_coral/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralFanWaterlogged() {
        return getConstrained("bubble_coral_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanFacing() {
        return getConstrained("bubble_coral_wall_fan/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanWaterlogged() {
        return getConstrained("bubble_coral_wall_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cactusAge() {
        return getConstrained("cactus/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cakeBites() {
        return getConstrained("cake/bites");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorFacing() {
        return getConstrained("calibrated_sculk_sensor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorPower() {
        return getConstrained("calibrated_sculk_sensor/power");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorSculkSensorPhase() {
        return getConstrained("calibrated_sculk_sensor/sculk_sensor_phase");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorWaterlogged() {
        return getConstrained("calibrated_sculk_sensor/waterlogged");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> candleCandles() {
        return getConstrained("candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> candleLit() {
        return getConstrained("candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> candleWaterlogged() {
        return getConstrained("candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> candleCakeLit() {
        return getConstrained("candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> carrotsAge() {
        return getConstrained("carrots/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> carvedPumpkinFacing() {
        return getConstrained("carved_pumpkin/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> caveVinesAge() {
        return getConstrained("cave_vines/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> caveVinesBerries() {
        return getConstrained("cave_vines/berries");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> caveVinesPlantBerries() {
        return getConstrained("cave_vines_plant/berries");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chainCommandBlockConditional() {
        return getConstrained("chain_command_block/conditional");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chainCommandBlockFacing() {
        return getConstrained("chain_command_block/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonFace() {
        return getConstrained("cherry_button/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonFacing() {
        return getConstrained("cherry_button/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonPowered() {
        return getConstrained("cherry_button/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorFacing() {
        return getConstrained("cherry_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorHalf() {
        return getConstrained("cherry_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorHinge() {
        return getConstrained("cherry_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorOpen() {
        return getConstrained("cherry_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorPowered() {
        return getConstrained("cherry_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceEast() {
        return getConstrained("cherry_fence/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceNorth() {
        return getConstrained("cherry_fence/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceSouth() {
        return getConstrained("cherry_fence/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceWaterlogged() {
        return getConstrained("cherry_fence/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceWest() {
        return getConstrained("cherry_fence/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateFacing() {
        return getConstrained("cherry_fence_gate/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateInWall() {
        return getConstrained("cherry_fence_gate/in_wall");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateOpen() {
        return getConstrained("cherry_fence_gate/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGatePowered() {
        return getConstrained("cherry_fence_gate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignAttached() {
        return getConstrained("cherry_hanging_sign/attached");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignRotation() {
        return getConstrained("cherry_hanging_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignWaterlogged() {
        return getConstrained("cherry_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesDistance() {
        return getConstrained("cherry_leaves/distance");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesPersistent() {
        return getConstrained("cherry_leaves/persistent");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesWaterlogged() {
        return getConstrained("cherry_leaves/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLogAxis() {
        return getConstrained("cherry_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryPressurePlatePowered() {
        return getConstrained("cherry_pressure_plate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySaplingStage() {
        return getConstrained("cherry_sapling/stage");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySignRotation() {
        return getConstrained("cherry_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySignWaterlogged() {
        return getConstrained("cherry_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySlabType() {
        return getConstrained("cherry_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySlabWaterlogged() {
        return getConstrained("cherry_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsFacing() {
        return getConstrained("cherry_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsHalf() {
        return getConstrained("cherry_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsShape() {
        return getConstrained("cherry_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsWaterlogged() {
        return getConstrained("cherry_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorFacing() {
        return getConstrained("cherry_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorHalf() {
        return getConstrained("cherry_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorOpen() {
        return getConstrained("cherry_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorPowered() {
        return getConstrained("cherry_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorWaterlogged() {
        return getConstrained("cherry_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallHangingSignFacing() {
        return getConstrained("cherry_wall_hanging_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallHangingSignWaterlogged() {
        return getConstrained("cherry_wall_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallSignFacing() {
        return getConstrained("cherry_wall_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallSignWaterlogged() {
        return getConstrained("cherry_wall_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWoodAxis() {
        return getConstrained("cherry_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chestFacing() {
        return getConstrained("chest/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chestType() {
        return getConstrained("chest/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chestWaterlogged() {
        return getConstrained("chest/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chippedAnvilFacing() {
        return getConstrained("chipped_anvil/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfFacing() {
        return getConstrained("chiseled_bookshelf/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot0Occupied() {
        return getConstrained("chiseled_bookshelf/slot_0_occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot1Occupied() {
        return getConstrained("chiseled_bookshelf/slot_1_occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot2Occupied() {
        return getConstrained("chiseled_bookshelf/slot_2_occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot3Occupied() {
        return getConstrained("chiseled_bookshelf/slot_3_occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot4Occupied() {
        return getConstrained("chiseled_bookshelf/slot_4_occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot5Occupied() {
        return getConstrained("chiseled_bookshelf/slot_5_occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusFlowerAge() {
        return getConstrained("chorus_flower/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantDown() {
        return getConstrained("chorus_plant/down");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantEast() {
        return getConstrained("chorus_plant/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantNorth() {
        return getConstrained("chorus_plant/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantSouth() {
        return getConstrained("chorus_plant/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantUp() {
        return getConstrained("chorus_plant/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantWest() {
        return getConstrained("chorus_plant/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateSlabType() {
        return getConstrained("cobbled_deepslate_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateSlabWaterlogged() {
        return getConstrained("cobbled_deepslate_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsFacing() {
        return getConstrained("cobbled_deepslate_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsHalf() {
        return getConstrained("cobbled_deepslate_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsShape() {
        return getConstrained("cobbled_deepslate_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsWaterlogged() {
        return getConstrained("cobbled_deepslate_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallEast() {
        return getConstrained("cobbled_deepslate_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallNorth() {
        return getConstrained("cobbled_deepslate_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallSouth() {
        return getConstrained("cobbled_deepslate_wall/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallUp() {
        return getConstrained("cobbled_deepslate_wall/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallWaterlogged() {
        return getConstrained("cobbled_deepslate_wall/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallWest() {
        return getConstrained("cobbled_deepslate_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneSlabType() {
        return getConstrained("cobblestone_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneSlabWaterlogged() {
        return getConstrained("cobblestone_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsFacing() {
        return getConstrained("cobblestone_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsHalf() {
        return getConstrained("cobblestone_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsShape() {
        return getConstrained("cobblestone_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsWaterlogged() {
        return getConstrained("cobblestone_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallEast() {
        return getConstrained("cobblestone_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallNorth() {
        return getConstrained("cobblestone_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallSouth() {
        return getConstrained("cobblestone_wall/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallUp() {
        return getConstrained("cobblestone_wall/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallWaterlogged() {
        return getConstrained("cobblestone_wall/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallWest() {
        return getConstrained("cobblestone_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cocoaAge() {
        return getConstrained("cocoa/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cocoaFacing() {
        return getConstrained("cocoa/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> commandBlockConditional() {
        return getConstrained("command_block/conditional");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> commandBlockFacing() {
        return getConstrained("command_block/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> comparatorFacing() {
        return getConstrained("comparator/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> comparatorMode() {
        return getConstrained("comparator/mode");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> comparatorPowered() {
        return getConstrained("comparator/powered");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbLit() {
        return getConstrained("copper_bulb/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbPowered() {
        return getConstrained("copper_bulb/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorFacing() {
        return getConstrained("copper_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHalf() {
        return getConstrained("copper_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHinge() {
        return getConstrained("copper_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorOpen() {
        return getConstrained("copper_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorPowered() {
        return getConstrained("copper_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> copperGrateWaterlogged() {
        return getConstrained("copper_grate/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorFacing() {
        return getConstrained("copper_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorHalf() {
        return getConstrained("copper_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorOpen() {
        return getConstrained("copper_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorPowered() {
        return getConstrained("copper_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorWaterlogged() {
        return getConstrained("copper_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crafterCrafting() {
        return getConstrained("crafter/crafting");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crafterOrientation() {
        return getConstrained("crafter/orientation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crafterTriggered() {
        return getConstrained("crafter/triggered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> creeperHeadPowered() {
        return getConstrained("creeper_head/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> creeperHeadRotation() {
        return getConstrained("creeper_head/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> creeperWallHeadFacing() {
        return getConstrained("creeper_wall_head/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> creeperWallHeadPowered() {
        return getConstrained("creeper_wall_head/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonButtonFace() {
        return getConstrained("crimson_button/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonButtonFacing() {
        return getConstrained("crimson_button/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonButtonPowered() {
        return getConstrained("crimson_button/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorFacing() {
        return getConstrained("crimson_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorHalf() {
        return getConstrained("crimson_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorHinge() {
        return getConstrained("crimson_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorOpen() {
        return getConstrained("crimson_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorPowered() {
        return getConstrained("crimson_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceEast() {
        return getConstrained("crimson_fence/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceNorth() {
        return getConstrained("crimson_fence/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceSouth() {
        return getConstrained("crimson_fence/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceWaterlogged() {
        return getConstrained("crimson_fence/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceWest() {
        return getConstrained("crimson_fence/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGateFacing() {
        return getConstrained("crimson_fence_gate/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGateInWall() {
        return getConstrained("crimson_fence_gate/in_wall");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGateOpen() {
        return getConstrained("crimson_fence_gate/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGatePowered() {
        return getConstrained("crimson_fence_gate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignAttached() {
        return getConstrained("crimson_hanging_sign/attached");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignRotation() {
        return getConstrained("crimson_hanging_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignWaterlogged() {
        return getConstrained("crimson_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHyphaeAxis() {
        return getConstrained("crimson_hyphae/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonPressurePlatePowered() {
        return getConstrained("crimson_pressure_plate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSignRotation() {
        return getConstrained("crimson_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSignWaterlogged() {
        return getConstrained("crimson_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSlabType() {
        return getConstrained("crimson_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSlabWaterlogged() {
        return getConstrained("crimson_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsFacing() {
        return getConstrained("crimson_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsHalf() {
        return getConstrained("crimson_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsShape() {
        return getConstrained("crimson_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsWaterlogged() {
        return getConstrained("crimson_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStemAxis() {
        return getConstrained("crimson_stem/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorFacing() {
        return getConstrained("crimson_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorHalf() {
        return getConstrained("crimson_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorOpen() {
        return getConstrained("crimson_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorPowered() {
        return getConstrained("crimson_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorWaterlogged() {
        return getConstrained("crimson_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallHangingSignFacing() {
        return getConstrained("crimson_wall_hanging_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallHangingSignWaterlogged() {
        return getConstrained("crimson_wall_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallSignFacing() {
        return getConstrained("crimson_wall_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallSignWaterlogged() {
        return getConstrained("crimson_wall_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperSlabType() {
        return getConstrained("cut_copper_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperSlabWaterlogged() {
        return getConstrained("cut_copper_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsFacing() {
        return getConstrained("cut_copper_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsHalf() {
        return getConstrained("cut_copper_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsShape() {
        return getConstrained("cut_copper_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsWaterlogged() {
        return getConstrained("cut_copper_stairs/waterlogged");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBannerRotation() {
        return getConstrained("cyan_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedFacing() {
        return getConstrained("cyan_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedOccupied() {
        return getConstrained("cyan_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedPart() {
        return getConstrained("cyan_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleCandles() {
        return getConstrained("cyan_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleLit() {
        return getConstrained("cyan_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleWaterlogged() {
        return getConstrained("cyan_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleCakeLit() {
        return getConstrained("cyan_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanGlazedTerracottaFacing() {
        return getConstrained("cyan_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanShulkerBoxFacing() {
        return getConstrained("cyan_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneEast() {
        return getConstrained("cyan_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneNorth() {
        return getConstrained("cyan_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneSouth() {
        return getConstrained("cyan_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneWaterlogged() {
        return getConstrained("cyan_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneWest() {
        return getConstrained("cyan_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWallBannerFacing() {
        return getConstrained("cyan_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> damagedAnvilFacing() {
        return getConstrained("damaged_anvil/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakButtonFace() {
        return getConstrained("dark_oak_button/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakButtonFacing() {
        return getConstrained("dark_oak_button/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakButtonPowered() {
        return getConstrained("dark_oak_button/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorFacing() {
        return getConstrained("dark_oak_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorHalf() {
        return getConstrained("dark_oak_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorHinge() {
        return getConstrained("dark_oak_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorOpen() {
        return getConstrained("dark_oak_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorPowered() {
        return getConstrained("dark_oak_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceEast() {
        return getConstrained("dark_oak_fence/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceNorth() {
        return getConstrained("dark_oak_fence/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceSouth() {
        return getConstrained("dark_oak_fence/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceWaterlogged() {
        return getConstrained("dark_oak_fence/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceWest() {
        return getConstrained("dark_oak_fence/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGateFacing() {
        return getConstrained("dark_oak_fence_gate/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGateInWall() {
        return getConstrained("dark_oak_fence_gate/in_wall");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGateOpen() {
        return getConstrained("dark_oak_fence_gate/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGatePowered() {
        return getConstrained("dark_oak_fence_gate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignAttached() {
        return getConstrained("dark_oak_hanging_sign/attached");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignRotation() {
        return getConstrained("dark_oak_hanging_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignWaterlogged() {
        return getConstrained("dark_oak_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesDistance() {
        return getConstrained("dark_oak_leaves/distance");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesPersistent() {
        return getConstrained("dark_oak_leaves/persistent");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesWaterlogged() {
        return getConstrained("dark_oak_leaves/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLogAxis() {
        return getConstrained("dark_oak_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakPressurePlatePowered() {
        return getConstrained("dark_oak_pressure_plate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSaplingStage() {
        return getConstrained("dark_oak_sapling/stage");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSlabType() {
        return getConstrained("dark_oak_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSlabWaterlogged() {
        return getConstrained("dark_oak_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsFacing() {
        return getConstrained("dark_oak_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsHalf() {
        return getConstrained("dark_oak_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsShape() {
        return getConstrained("dark_oak_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsWaterlogged() {
        return getConstrained("dark_oak_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorFacing() {
        return getConstrained("dark_oak_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorHalf() {
        return getConstrained("dark_oak_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorOpen() {
        return getConstrained("dark_oak_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorPowered() {
        return getConstrained("dark_oak_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorWaterlogged() {
        return getConstrained("dark_oak_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallHangingSignFacing() {
        return getConstrained("dark_oak_wall_hanging_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallHangingSignWaterlogged() {
        return getConstrained("dark_oak_wall_hanging_sign/waterlogged");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWoodAxis() {
        return getConstrained("dark_oak_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineSlabType() {
        return getConstrained("dark_prismarine_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineSlabWaterlogged() {
        return getConstrained("dark_prismarine_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsFacing() {
        return getConstrained("dark_prismarine_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsHalf() {
        return getConstrained("dark_prismarine_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsShape() {
        return getConstrained("dark_prismarine_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsWaterlogged() {
        return getConstrained("dark_prismarine_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> daylightDetectorInverted() {
        return getConstrained("daylight_detector/inverted");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> daylightDetectorPower() {
        return getConstrained("daylight_detector/power");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWaterlogged() {
        return getConstrained("dead_brain_coral/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralFanWaterlogged() {
        return getConstrained("dead_brain_coral_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWallFanFacing() {
        return getConstrained("dead_brain_coral_wall_fan/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWallFanWaterlogged() {
        return getConstrained("dead_brain_coral_wall_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWaterlogged() {
        return getConstrained("dead_bubble_coral/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralFanWaterlogged() {
        return getConstrained("dead_bubble_coral_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWallFanFacing() {
        return getConstrained("dead_bubble_coral_wall_fan/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWallFanWaterlogged() {
        return getConstrained("dead_bubble_coral_wall_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWaterlogged() {
        return getConstrained("dead_fire_coral/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralFanWaterlogged() {
        return getConstrained("dead_fire_coral_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWallFanFacing() {
        return getConstrained("dead_fire_coral_wall_fan/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWallFanWaterlogged() {
        return getConstrained("dead_fire_coral_wall_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWaterlogged() {
        return getConstrained("dead_horn_coral/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralFanWaterlogged() {
        return getConstrained("dead_horn_coral_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWallFanFacing() {
        return getConstrained("dead_horn_coral_wall_fan/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWallFanWaterlogged() {
        return getConstrained("dead_horn_coral_wall_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWaterlogged() {
        return getConstrained("dead_tube_coral/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralFanWaterlogged() {
        return getConstrained("dead_tube_coral_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWallFanFacing() {
        return getConstrained("dead_tube_coral_wall_fan/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWallFanWaterlogged() {
        return getConstrained("dead_tube_coral_wall_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotCracked() {
        return getConstrained("decorated_pot/cracked");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotFacing() {
        return getConstrained("decorated_pot/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotWaterlogged() {
        return getConstrained("decorated_pot/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateAxis() {
        return getConstrained("deepslate/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickSlabType() {
        return getConstrained("deepslate_brick_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickSlabWaterlogged() {
        return getConstrained("deepslate_brick_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsFacing() {
        return getConstrained("deepslate_brick_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsHalf() {
        return getConstrained("deepslate_brick_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsShape() {
        return getConstrained("deepslate_brick_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsWaterlogged() {
        return getConstrained("deepslate_brick_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallEast() {
        return getConstrained("deepslate_brick_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallNorth() {
        return getConstrained("deepslate_brick_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallSouth() {
        return getConstrained("deepslate_brick_wall/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallUp() {
        return getConstrained("deepslate_brick_wall/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallWaterlogged() {
        return getConstrained("deepslate_brick_wall/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallWest() {
        return getConstrained("deepslate_brick_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateRedstoneOreLit() {
        return getConstrained("deepslate_redstone_ore/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileSlabType() {
        return getConstrained("deepslate_tile_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileSlabWaterlogged() {
        return getConstrained("deepslate_tile_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsFacing() {
        return getConstrained("deepslate_tile_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsHalf() {
        return getConstrained("deepslate_tile_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsShape() {
        return getConstrained("deepslate_tile_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsWaterlogged() {
        return getConstrained("deepslate_tile_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallEast() {
        return getConstrained("deepslate_tile_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallNorth() {
        return getConstrained("deepslate_tile_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallSouth() {
        return getConstrained("deepslate_tile_wall/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallUp() {
        return getConstrained("deepslate_tile_wall/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallWaterlogged() {
        return getConstrained("deepslate_tile_wall/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallWest() {
        return getConstrained("deepslate_tile_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailPowered() {
        return getConstrained("detector_rail/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailShape() {
        return getConstrained("detector_rail/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailWaterlogged() {
        return getConstrained("detector_rail/waterlogged");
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
        return getConstrained("diorite_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallNorth() {
        return getConstrained("diorite_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallSouth() {
        return getConstrained("diorite_wall/south");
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
        return getConstrained("diorite_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> dispenserFacing() {
        return getConstrained("dispenser/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> dispenserTriggered() {
        return getConstrained("dispenser/triggered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> dragonHeadPowered() {
        return getConstrained("dragon_head/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> dragonHeadRotation() {
        return getConstrained("dragon_head/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> dragonWallHeadFacing() {
        return getConstrained("dragon_wall_head/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> dragonWallHeadPowered() {
        return getConstrained("dragon_wall_head/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> dropperFacing() {
        return getConstrained("dropper/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> dropperTriggered() {
        return getConstrained("dropper/triggered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> endPortalFrameEye() {
        return getConstrained("end_portal_frame/eye");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> endPortalFrameFacing() {
        return getConstrained("end_portal_frame/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> endRodFacing() {
        return getConstrained("end_rod/facing");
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
        return getConstrained("end_stone_brick_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallNorth() {
        return getConstrained("end_stone_brick_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallSouth() {
        return getConstrained("end_stone_brick_wall/south");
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
        return getConstrained("end_stone_brick_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> enderChestFacing() {
        return getConstrained("ender_chest/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> enderChestWaterlogged() {
        return getConstrained("ender_chest/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbLit() {
        return getConstrained("exposed_copper_bulb/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbPowered() {
        return getConstrained("exposed_copper_bulb/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorFacing() {
        return getConstrained("exposed_copper_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHalf() {
        return getConstrained("exposed_copper_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHinge() {
        return getConstrained("exposed_copper_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorOpen() {
        return getConstrained("exposed_copper_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorPowered() {
        return getConstrained("exposed_copper_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGrateWaterlogged() {
        return getConstrained("exposed_copper_grate/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorFacing() {
        return getConstrained("exposed_copper_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorHalf() {
        return getConstrained("exposed_copper_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorOpen() {
        return getConstrained("exposed_copper_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorPowered() {
        return getConstrained("exposed_copper_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorWaterlogged() {
        return getConstrained("exposed_copper_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperSlabType() {
        return getConstrained("exposed_cut_copper_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperSlabWaterlogged() {
        return getConstrained("exposed_cut_copper_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsFacing() {
        return getConstrained("exposed_cut_copper_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsHalf() {
        return getConstrained("exposed_cut_copper_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsShape() {
        return getConstrained("exposed_cut_copper_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsWaterlogged() {
        return getConstrained("exposed_cut_copper_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> farmlandMoisture() {
        return getConstrained("farmland/moisture");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> fireAge() {
        return getConstrained("fire/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> fireEast() {
        return getConstrained("fire/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> fireNorth() {
        return getConstrained("fire/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> fireSouth() {
        return getConstrained("fire/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> fireUp() {
        return getConstrained("fire/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> fireWest() {
        return getConstrained("fire/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWaterlogged() {
        return getConstrained("fire_coral/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralFanWaterlogged() {
        return getConstrained("fire_coral_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWallFanFacing() {
        return getConstrained("fire_coral_wall_fan/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWallFanWaterlogged() {
        return getConstrained("fire_coral_wall_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> floweringAzaleaLeavesDistance() {
        return getConstrained("flowering_azalea_leaves/distance");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> floweringAzaleaLeavesPersistent() {
        return getConstrained("flowering_azalea_leaves/persistent");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> floweringAzaleaLeavesWaterlogged() {
        return getConstrained("flowering_azalea_leaves/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> flowingLavaFalling() {
        return getConstrained("flowing_lava/falling");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> flowingLavaLevel() {
        return getConstrained("flowing_lava/level");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> flowingWaterFalling() {
        return getConstrained("flowing_water/falling");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> flowingWaterLevel() {
        return getConstrained("flowing_water/level");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> frostedIceAge() {
        return getConstrained("frosted_ice/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> furnaceFacing() {
        return getConstrained("furnace/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> furnaceLit() {
        return getConstrained("furnace/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneEast() {
        return getConstrained("glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneNorth() {
        return getConstrained("glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneSouth() {
        return getConstrained("glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneWaterlogged() {
        return getConstrained("glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneWest() {
        return getConstrained("glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenDown() {
        return getConstrained("glow_lichen/down");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenEast() {
        return getConstrained("glow_lichen/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenNorth() {
        return getConstrained("glow_lichen/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenSouth() {
        return getConstrained("glow_lichen/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenUp() {
        return getConstrained("glow_lichen/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenWaterlogged() {
        return getConstrained("glow_lichen/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenWest() {
        return getConstrained("glow_lichen/west");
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
        return getConstrained("granite_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallNorth() {
        return getConstrained("granite_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallSouth() {
        return getConstrained("granite_wall/south");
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
        return getConstrained("granite_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grassBlockSnowy() {
        return getConstrained("grass_block/snowy");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayBannerRotation() {
        return getConstrained("gray_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedFacing() {
        return getConstrained("gray_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedOccupied() {
        return getConstrained("gray_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedPart() {
        return getConstrained("gray_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleCandles() {
        return getConstrained("gray_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleLit() {
        return getConstrained("gray_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleWaterlogged() {
        return getConstrained("gray_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleCakeLit() {
        return getConstrained("gray_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayGlazedTerracottaFacing() {
        return getConstrained("gray_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayShulkerBoxFacing() {
        return getConstrained("gray_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneEast() {
        return getConstrained("gray_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneNorth() {
        return getConstrained("gray_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneSouth() {
        return getConstrained("gray_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneWaterlogged() {
        return getConstrained("gray_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneWest() {
        return getConstrained("gray_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> grayWallBannerFacing() {
        return getConstrained("gray_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenBannerRotation() {
        return getConstrained("green_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedFacing() {
        return getConstrained("green_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedOccupied() {
        return getConstrained("green_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedPart() {
        return getConstrained("green_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleCandles() {
        return getConstrained("green_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleLit() {
        return getConstrained("green_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleWaterlogged() {
        return getConstrained("green_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleCakeLit() {
        return getConstrained("green_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenGlazedTerracottaFacing() {
        return getConstrained("green_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenShulkerBoxFacing() {
        return getConstrained("green_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneEast() {
        return getConstrained("green_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneNorth() {
        return getConstrained("green_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneSouth() {
        return getConstrained("green_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWaterlogged() {
        return getConstrained("green_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWest() {
        return getConstrained("green_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> greenWallBannerFacing() {
        return getConstrained("green_wall_banner/facing");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> hangingRootsWaterlogged() {
        return getConstrained("hanging_roots/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> hayBlockAxis() {
        return getConstrained("hay_block/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> heavyCoreWaterlogged() {
        return getConstrained("heavy_core/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> heavyWeightedPressurePlatePower() {
        return getConstrained("heavy_weighted_pressure_plate/power");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> hopperEnabled() {
        return getConstrained("hopper/enabled");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> hopperFacing() {
        return getConstrained("hopper/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWaterlogged() {
        return getConstrained("horn_coral/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralFanWaterlogged() {
        return getConstrained("horn_coral_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWallFanFacing() {
        return getConstrained("horn_coral_wall_fan/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWallFanWaterlogged() {
        return getConstrained("horn_coral_wall_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> infestedDeepslateAxis() {
        return getConstrained("infested_deepslate/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsEast() {
        return getConstrained("iron_bars/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsNorth() {
        return getConstrained("iron_bars/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsSouth() {
        return getConstrained("iron_bars/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsWaterlogged() {
        return getConstrained("iron_bars/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsWest() {
        return getConstrained("iron_bars/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironChainAxis() {
        return getConstrained("chain/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironChainWaterlogged() {
        return getConstrained("chain/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorFacing() {
        return getConstrained("iron_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorHalf() {
        return getConstrained("iron_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorHinge() {
        return getConstrained("iron_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorOpen() {
        return getConstrained("iron_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorPowered() {
        return getConstrained("iron_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorFacing() {
        return getConstrained("iron_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorHalf() {
        return getConstrained("iron_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorOpen() {
        return getConstrained("iron_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorPowered() {
        return getConstrained("iron_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorWaterlogged() {
        return getConstrained("iron_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jackOLanternFacing() {
        return getConstrained("jack_o_lantern/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jigsawOrientation() {
        return getConstrained("jigsaw/orientation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jukeboxHasRecord() {
        return getConstrained("jukebox/has_record");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleButtonFace() {
        return getConstrained("jungle_button/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleButtonFacing() {
        return getConstrained("jungle_button/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleButtonPowered() {
        return getConstrained("jungle_button/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorFacing() {
        return getConstrained("jungle_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorHalf() {
        return getConstrained("jungle_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorHinge() {
        return getConstrained("jungle_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorOpen() {
        return getConstrained("jungle_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorPowered() {
        return getConstrained("jungle_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceEast() {
        return getConstrained("jungle_fence/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceNorth() {
        return getConstrained("jungle_fence/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceSouth() {
        return getConstrained("jungle_fence/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceWaterlogged() {
        return getConstrained("jungle_fence/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceWest() {
        return getConstrained("jungle_fence/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGateFacing() {
        return getConstrained("jungle_fence_gate/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGateInWall() {
        return getConstrained("jungle_fence_gate/in_wall");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGateOpen() {
        return getConstrained("jungle_fence_gate/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGatePowered() {
        return getConstrained("jungle_fence_gate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignAttached() {
        return getConstrained("jungle_hanging_sign/attached");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignRotation() {
        return getConstrained("jungle_hanging_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignWaterlogged() {
        return getConstrained("jungle_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesDistance() {
        return getConstrained("jungle_leaves/distance");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesPersistent() {
        return getConstrained("jungle_leaves/persistent");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesWaterlogged() {
        return getConstrained("jungle_leaves/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLogAxis() {
        return getConstrained("jungle_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> junglePressurePlatePowered() {
        return getConstrained("jungle_pressure_plate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSaplingStage() {
        return getConstrained("jungle_sapling/stage");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSlabType() {
        return getConstrained("jungle_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSlabWaterlogged() {
        return getConstrained("jungle_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsFacing() {
        return getConstrained("jungle_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsHalf() {
        return getConstrained("jungle_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsShape() {
        return getConstrained("jungle_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsWaterlogged() {
        return getConstrained("jungle_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorFacing() {
        return getConstrained("jungle_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorHalf() {
        return getConstrained("jungle_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorOpen() {
        return getConstrained("jungle_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorPowered() {
        return getConstrained("jungle_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorWaterlogged() {
        return getConstrained("jungle_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallHangingSignFacing() {
        return getConstrained("jungle_wall_hanging_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallHangingSignWaterlogged() {
        return getConstrained("jungle_wall_hanging_sign/waterlogged");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWoodAxis() {
        return getConstrained("jungle_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> kelpAge() {
        return getConstrained("kelp/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ladderFacing() {
        return getConstrained("ladder/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ladderWaterlogged() {
        return getConstrained("ladder/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lanternHanging() {
        return getConstrained("lantern/hanging");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lanternWaterlogged() {
        return getConstrained("lantern/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> largeAmethystBudFacing() {
        return getConstrained("large_amethyst_bud/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> largeAmethystBudWaterlogged() {
        return getConstrained("large_amethyst_bud/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> largeFernHalf() {
        return getConstrained("large_fern/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lavaFalling() {
        return getConstrained("lava/falling");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lavaLevel() {
        return getConstrained("lava/level");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> leverFace() {
        return getConstrained("lever/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> leverFacing() {
        return getConstrained("lever/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> leverPowered() {
        return getConstrained("lever/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightLevel() {
        return getConstrained("light/level");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightWaterlogged() {
        return getConstrained("light/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBannerRotation() {
        return getConstrained("light_blue_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedFacing() {
        return getConstrained("light_blue_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedOccupied() {
        return getConstrained("light_blue_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedPart() {
        return getConstrained("light_blue_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleCandles() {
        return getConstrained("light_blue_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleLit() {
        return getConstrained("light_blue_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleWaterlogged() {
        return getConstrained("light_blue_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleCakeLit() {
        return getConstrained("light_blue_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueGlazedTerracottaFacing() {
        return getConstrained("light_blue_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueShulkerBoxFacing() {
        return getConstrained("light_blue_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneEast() {
        return getConstrained("light_blue_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneNorth() {
        return getConstrained("light_blue_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneSouth() {
        return getConstrained("light_blue_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneWaterlogged() {
        return getConstrained("light_blue_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneWest() {
        return getConstrained("light_blue_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWallBannerFacing() {
        return getConstrained("light_blue_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBannerRotation() {
        return getConstrained("light_gray_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedFacing() {
        return getConstrained("light_gray_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedOccupied() {
        return getConstrained("light_gray_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedPart() {
        return getConstrained("light_gray_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleCandles() {
        return getConstrained("light_gray_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleLit() {
        return getConstrained("light_gray_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleWaterlogged() {
        return getConstrained("light_gray_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleCakeLit() {
        return getConstrained("light_gray_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayGlazedTerracottaFacing() {
        return getConstrained("light_gray_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayShulkerBoxFacing() {
        return getConstrained("light_gray_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneEast() {
        return getConstrained("light_gray_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneNorth() {
        return getConstrained("light_gray_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneSouth() {
        return getConstrained("light_gray_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWaterlogged() {
        return getConstrained("light_gray_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWest() {
        return getConstrained("light_gray_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWallBannerFacing() {
        return getConstrained("light_gray_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightWeightedPressurePlatePower() {
        return getConstrained("light_weighted_pressure_plate/power");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightningRodFacing() {
        return getConstrained("lightning_rod/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightningRodPowered() {
        return getConstrained("lightning_rod/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lightningRodWaterlogged() {
        return getConstrained("lightning_rod/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> lilacHalf() {
        return getConstrained("lilac/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeBannerRotation() {
        return getConstrained("lime_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedFacing() {
        return getConstrained("lime_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedOccupied() {
        return getConstrained("lime_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedPart() {
        return getConstrained("lime_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleCandles() {
        return getConstrained("lime_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleLit() {
        return getConstrained("lime_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleWaterlogged() {
        return getConstrained("lime_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleCakeLit() {
        return getConstrained("lime_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeGlazedTerracottaFacing() {
        return getConstrained("lime_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeShulkerBoxFacing() {
        return getConstrained("lime_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneEast() {
        return getConstrained("lime_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneNorth() {
        return getConstrained("lime_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneSouth() {
        return getConstrained("lime_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWaterlogged() {
        return getConstrained("lime_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWest() {
        return getConstrained("lime_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> limeWallBannerFacing() {
        return getConstrained("lime_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> loomFacing() {
        return getConstrained("loom/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBannerRotation() {
        return getConstrained("magenta_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedFacing() {
        return getConstrained("magenta_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedOccupied() {
        return getConstrained("magenta_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedPart() {
        return getConstrained("magenta_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleCandles() {
        return getConstrained("magenta_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleLit() {
        return getConstrained("magenta_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleWaterlogged() {
        return getConstrained("magenta_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleCakeLit() {
        return getConstrained("magenta_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaGlazedTerracottaFacing() {
        return getConstrained("magenta_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaShulkerBoxFacing() {
        return getConstrained("magenta_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneEast() {
        return getConstrained("magenta_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneNorth() {
        return getConstrained("magenta_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneSouth() {
        return getConstrained("magenta_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWaterlogged() {
        return getConstrained("magenta_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWest() {
        return getConstrained("magenta_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWallBannerFacing() {
        return getConstrained("magenta_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveButtonFace() {
        return getConstrained("mangrove_button/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveButtonFacing() {
        return getConstrained("mangrove_button/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveButtonPowered() {
        return getConstrained("mangrove_button/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorFacing() {
        return getConstrained("mangrove_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorHalf() {
        return getConstrained("mangrove_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorHinge() {
        return getConstrained("mangrove_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorOpen() {
        return getConstrained("mangrove_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorPowered() {
        return getConstrained("mangrove_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceEast() {
        return getConstrained("mangrove_fence/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceNorth() {
        return getConstrained("mangrove_fence/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceSouth() {
        return getConstrained("mangrove_fence/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceWaterlogged() {
        return getConstrained("mangrove_fence/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceWest() {
        return getConstrained("mangrove_fence/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGateFacing() {
        return getConstrained("mangrove_fence_gate/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGateInWall() {
        return getConstrained("mangrove_fence_gate/in_wall");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGateOpen() {
        return getConstrained("mangrove_fence_gate/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGatePowered() {
        return getConstrained("mangrove_fence_gate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignAttached() {
        return getConstrained("mangrove_hanging_sign/attached");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignRotation() {
        return getConstrained("mangrove_hanging_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignWaterlogged() {
        return getConstrained("mangrove_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLeavesDistance() {
        return getConstrained("mangrove_leaves/distance");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLeavesPersistent() {
        return getConstrained("mangrove_leaves/persistent");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLeavesWaterlogged() {
        return getConstrained("mangrove_leaves/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLogAxis() {
        return getConstrained("mangrove_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePressurePlatePowered() {
        return getConstrained("mangrove_pressure_plate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleAge() {
        return getConstrained("mangrove_propagule/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleHanging() {
        return getConstrained("mangrove_propagule/hanging");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleStage() {
        return getConstrained("mangrove_propagule/stage");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleWaterlogged() {
        return getConstrained("mangrove_propagule/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveRootsWaterlogged() {
        return getConstrained("mangrove_roots/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSignRotation() {
        return getConstrained("mangrove_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSignWaterlogged() {
        return getConstrained("mangrove_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSlabType() {
        return getConstrained("mangrove_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSlabWaterlogged() {
        return getConstrained("mangrove_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsFacing() {
        return getConstrained("mangrove_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsHalf() {
        return getConstrained("mangrove_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsShape() {
        return getConstrained("mangrove_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsWaterlogged() {
        return getConstrained("mangrove_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorFacing() {
        return getConstrained("mangrove_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorHalf() {
        return getConstrained("mangrove_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorOpen() {
        return getConstrained("mangrove_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorPowered() {
        return getConstrained("mangrove_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorWaterlogged() {
        return getConstrained("mangrove_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallHangingSignFacing() {
        return getConstrained("mangrove_wall_hanging_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallHangingSignWaterlogged() {
        return getConstrained("mangrove_wall_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallSignFacing() {
        return getConstrained("mangrove_wall_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallSignWaterlogged() {
        return getConstrained("mangrove_wall_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWoodAxis() {
        return getConstrained("mangrove_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mediumAmethystBudFacing() {
        return getConstrained("medium_amethyst_bud/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mediumAmethystBudWaterlogged() {
        return getConstrained("medium_amethyst_bud/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> melonStemAge() {
        return getConstrained("melon_stem/age");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallEast() {
        return getConstrained("mossy_cobblestone_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallNorth() {
        return getConstrained("mossy_cobblestone_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallSouth() {
        return getConstrained("mossy_cobblestone_wall/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallUp() {
        return getConstrained("mossy_cobblestone_wall/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallWaterlogged() {
        return getConstrained("mossy_cobblestone_wall/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallWest() {
        return getConstrained("mossy_cobblestone_wall/west");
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
        return getConstrained("mossy_stone_brick_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallNorth() {
        return getConstrained("mossy_stone_brick_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallSouth() {
        return getConstrained("mossy_stone_brick_wall/south");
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
        return getConstrained("mossy_stone_brick_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> movingPistonFacing() {
        return getConstrained("moving_piston/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> movingPistonType() {
        return getConstrained("moving_piston/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickSlabType() {
        return getConstrained("mud_brick_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickSlabWaterlogged() {
        return getConstrained("mud_brick_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsFacing() {
        return getConstrained("mud_brick_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsHalf() {
        return getConstrained("mud_brick_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsShape() {
        return getConstrained("mud_brick_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsWaterlogged() {
        return getConstrained("mud_brick_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallEast() {
        return getConstrained("mud_brick_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallNorth() {
        return getConstrained("mud_brick_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallSouth() {
        return getConstrained("mud_brick_wall/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallUp() {
        return getConstrained("mud_brick_wall/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallWaterlogged() {
        return getConstrained("mud_brick_wall/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallWest() {
        return getConstrained("mud_brick_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> muddyMangroveRootsAxis() {
        return getConstrained("muddy_mangrove_roots/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemDown() {
        return getConstrained("mushroom_stem/down");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemEast() {
        return getConstrained("mushroom_stem/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemNorth() {
        return getConstrained("mushroom_stem/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemSouth() {
        return getConstrained("mushroom_stem/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemUp() {
        return getConstrained("mushroom_stem/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemWest() {
        return getConstrained("mushroom_stem/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> myceliumSnowy() {
        return getConstrained("mycelium/snowy");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceEast() {
        return getConstrained("nether_brick_fence/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceNorth() {
        return getConstrained("nether_brick_fence/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceSouth() {
        return getConstrained("nether_brick_fence/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceWaterlogged() {
        return getConstrained("nether_brick_fence/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceWest() {
        return getConstrained("nether_brick_fence/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickSlabType() {
        return getConstrained("nether_brick_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickSlabWaterlogged() {
        return getConstrained("nether_brick_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsFacing() {
        return getConstrained("nether_brick_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsHalf() {
        return getConstrained("nether_brick_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsShape() {
        return getConstrained("nether_brick_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsWaterlogged() {
        return getConstrained("nether_brick_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallEast() {
        return getConstrained("nether_brick_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallNorth() {
        return getConstrained("nether_brick_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallSouth() {
        return getConstrained("nether_brick_wall/south");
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
        return getConstrained("nether_brick_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherPortalAxis() {
        return getConstrained("nether_portal/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> netherWartAge() {
        return getConstrained("nether_wart/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> noteBlockInstrument() {
        return getConstrained("note_block/instrument");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> noteBlockNote() {
        return getConstrained("note_block/note");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> noteBlockPowered() {
        return getConstrained("note_block/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakButtonFace() {
        return getConstrained("oak_button/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakButtonFacing() {
        return getConstrained("oak_button/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakButtonPowered() {
        return getConstrained("oak_button/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorFacing() {
        return getConstrained("oak_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorHalf() {
        return getConstrained("oak_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorHinge() {
        return getConstrained("oak_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorOpen() {
        return getConstrained("oak_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorPowered() {
        return getConstrained("oak_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceEast() {
        return getConstrained("oak_fence/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceNorth() {
        return getConstrained("oak_fence/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceSouth() {
        return getConstrained("oak_fence/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceWaterlogged() {
        return getConstrained("oak_fence/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceWest() {
        return getConstrained("oak_fence/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGateFacing() {
        return getConstrained("oak_fence_gate/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGateInWall() {
        return getConstrained("oak_fence_gate/in_wall");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGateOpen() {
        return getConstrained("oak_fence_gate/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGatePowered() {
        return getConstrained("oak_fence_gate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignAttached() {
        return getConstrained("oak_hanging_sign/attached");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignRotation() {
        return getConstrained("oak_hanging_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignWaterlogged() {
        return getConstrained("oak_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesDistance() {
        return getConstrained("oak_leaves/distance");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesPersistent() {
        return getConstrained("oak_leaves/persistent");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesWaterlogged() {
        return getConstrained("oak_leaves/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakLogAxis() {
        return getConstrained("oak_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakPressurePlatePowered() {
        return getConstrained("oak_pressure_plate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakSaplingStage() {
        return getConstrained("oak_sapling/stage");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakSlabType() {
        return getConstrained("oak_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakSlabWaterlogged() {
        return getConstrained("oak_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsFacing() {
        return getConstrained("oak_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsHalf() {
        return getConstrained("oak_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsShape() {
        return getConstrained("oak_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsWaterlogged() {
        return getConstrained("oak_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorFacing() {
        return getConstrained("oak_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorHalf() {
        return getConstrained("oak_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorOpen() {
        return getConstrained("oak_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorPowered() {
        return getConstrained("oak_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorWaterlogged() {
        return getConstrained("oak_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallHangingSignFacing() {
        return getConstrained("oak_wall_hanging_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallHangingSignWaterlogged() {
        return getConstrained("oak_wall_hanging_sign/waterlogged");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oakWoodAxis() {
        return getConstrained("oak_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> observerFacing() {
        return getConstrained("observer/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> observerPowered() {
        return getConstrained("observer/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> ochreFroglightAxis() {
        return getConstrained("ochre_froglight/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBannerRotation() {
        return getConstrained("orange_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedFacing() {
        return getConstrained("orange_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedOccupied() {
        return getConstrained("orange_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedPart() {
        return getConstrained("orange_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleCandles() {
        return getConstrained("orange_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleLit() {
        return getConstrained("orange_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleWaterlogged() {
        return getConstrained("orange_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleCakeLit() {
        return getConstrained("orange_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeGlazedTerracottaFacing() {
        return getConstrained("orange_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeShulkerBoxFacing() {
        return getConstrained("orange_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneEast() {
        return getConstrained("orange_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneNorth() {
        return getConstrained("orange_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneSouth() {
        return getConstrained("orange_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWaterlogged() {
        return getConstrained("orange_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWest() {
        return getConstrained("orange_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWallBannerFacing() {
        return getConstrained("orange_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbLit() {
        return getConstrained("oxidized_copper_bulb/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbPowered() {
        return getConstrained("oxidized_copper_bulb/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorFacing() {
        return getConstrained("oxidized_copper_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHalf() {
        return getConstrained("oxidized_copper_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHinge() {
        return getConstrained("oxidized_copper_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorOpen() {
        return getConstrained("oxidized_copper_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorPowered() {
        return getConstrained("oxidized_copper_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGrateWaterlogged() {
        return getConstrained("oxidized_copper_grate/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorFacing() {
        return getConstrained("oxidized_copper_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorHalf() {
        return getConstrained("oxidized_copper_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorOpen() {
        return getConstrained("oxidized_copper_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorPowered() {
        return getConstrained("oxidized_copper_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorWaterlogged() {
        return getConstrained("oxidized_copper_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperSlabType() {
        return getConstrained("oxidized_cut_copper_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperSlabWaterlogged() {
        return getConstrained("oxidized_cut_copper_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsFacing() {
        return getConstrained("oxidized_cut_copper_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsHalf() {
        return getConstrained("oxidized_cut_copper_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsShape() {
        return getConstrained("oxidized_cut_copper_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsWaterlogged() {
        return getConstrained("oxidized_cut_copper_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pearlescentFroglightAxis() {
        return getConstrained("pearlescent_froglight/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> peonyHalf() {
        return getConstrained("peony/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> petrifiedOakSlabType() {
        return getConstrained("petrified_oak_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> petrifiedOakSlabWaterlogged() {
        return getConstrained("petrified_oak_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> piglinHeadPowered() {
        return getConstrained("piglin_head/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> piglinHeadRotation() {
        return getConstrained("piglin_head/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> piglinWallHeadFacing() {
        return getConstrained("piglin_wall_head/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> piglinWallHeadPowered() {
        return getConstrained("piglin_wall_head/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBannerRotation() {
        return getConstrained("pink_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedFacing() {
        return getConstrained("pink_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedOccupied() {
        return getConstrained("pink_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedPart() {
        return getConstrained("pink_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleCandles() {
        return getConstrained("pink_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleLit() {
        return getConstrained("pink_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleWaterlogged() {
        return getConstrained("pink_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleCakeLit() {
        return getConstrained("pink_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkGlazedTerracottaFacing() {
        return getConstrained("pink_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkPetalsFacing() {
        return getConstrained("pink_petals/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkPetalsFlowerAmount() {
        return getConstrained("pink_petals/flower_amount");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkShulkerBoxFacing() {
        return getConstrained("pink_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneEast() {
        return getConstrained("pink_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneNorth() {
        return getConstrained("pink_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneSouth() {
        return getConstrained("pink_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneWaterlogged() {
        return getConstrained("pink_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneWest() {
        return getConstrained("pink_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWallBannerFacing() {
        return getConstrained("pink_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pistonExtended() {
        return getConstrained("piston/extended");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pistonFacing() {
        return getConstrained("piston/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pistonHeadFacing() {
        return getConstrained("piston_head/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pistonHeadShort() {
        return getConstrained("piston_head/short");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pistonHeadType() {
        return getConstrained("piston_head/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherCropAge() {
        return getConstrained("pitcher_crop/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherCropHalf() {
        return getConstrained("pitcher_crop/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherPlantHalf() {
        return getConstrained("pitcher_plant/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> playerHeadPowered() {
        return getConstrained("player_head/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> playerHeadRotation() {
        return getConstrained("player_head/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> playerWallHeadFacing() {
        return getConstrained("player_wall_head/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> playerWallHeadPowered() {
        return getConstrained("player_wall_head/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> podzolSnowy() {
        return getConstrained("podzol/snowy");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pointedDripstoneThickness() {
        return getConstrained("pointed_dripstone/thickness");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pointedDripstoneVerticalDirection() {
        return getConstrained("pointed_dripstone/vertical_direction");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pointedDripstoneWaterlogged() {
        return getConstrained("pointed_dripstone/waterlogged");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBasaltAxis() {
        return getConstrained("polished_basalt/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickSlabType() {
        return getConstrained("polished_blackstone_brick_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickSlabWaterlogged() {
        return getConstrained("polished_blackstone_brick_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsFacing() {
        return getConstrained("polished_blackstone_brick_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsHalf() {
        return getConstrained("polished_blackstone_brick_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsShape() {
        return getConstrained("polished_blackstone_brick_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsWaterlogged() {
        return getConstrained("polished_blackstone_brick_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallEast() {
        return getConstrained("polished_blackstone_brick_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallNorth() {
        return getConstrained("polished_blackstone_brick_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallSouth() {
        return getConstrained("polished_blackstone_brick_wall/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallUp() {
        return getConstrained("polished_blackstone_brick_wall/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallWaterlogged() {
        return getConstrained("polished_blackstone_brick_wall/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallWest() {
        return getConstrained("polished_blackstone_brick_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneButtonFace() {
        return getConstrained("polished_blackstone_button/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneButtonFacing() {
        return getConstrained("polished_blackstone_button/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneButtonPowered() {
        return getConstrained("polished_blackstone_button/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstonePressurePlatePowered() {
        return getConstrained("polished_blackstone_pressure_plate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneSlabType() {
        return getConstrained("polished_blackstone_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneSlabWaterlogged() {
        return getConstrained("polished_blackstone_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsFacing() {
        return getConstrained("polished_blackstone_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsHalf() {
        return getConstrained("polished_blackstone_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsShape() {
        return getConstrained("polished_blackstone_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsWaterlogged() {
        return getConstrained("polished_blackstone_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallEast() {
        return getConstrained("polished_blackstone_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallNorth() {
        return getConstrained("polished_blackstone_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallSouth() {
        return getConstrained("polished_blackstone_wall/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallUp() {
        return getConstrained("polished_blackstone_wall/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallWaterlogged() {
        return getConstrained("polished_blackstone_wall/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallWest() {
        return getConstrained("polished_blackstone_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateSlabType() {
        return getConstrained("polished_deepslate_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateSlabWaterlogged() {
        return getConstrained("polished_deepslate_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsFacing() {
        return getConstrained("polished_deepslate_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsHalf() {
        return getConstrained("polished_deepslate_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsShape() {
        return getConstrained("polished_deepslate_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsWaterlogged() {
        return getConstrained("polished_deepslate_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallEast() {
        return getConstrained("polished_deepslate_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallNorth() {
        return getConstrained("polished_deepslate_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallSouth() {
        return getConstrained("polished_deepslate_wall/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallUp() {
        return getConstrained("polished_deepslate_wall/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallWaterlogged() {
        return getConstrained("polished_deepslate_wall/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallWest() {
        return getConstrained("polished_deepslate_wall/west");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffSlabType() {
        return getConstrained("polished_tuff_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffSlabWaterlogged() {
        return getConstrained("polished_tuff_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsFacing() {
        return getConstrained("polished_tuff_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsHalf() {
        return getConstrained("polished_tuff_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsShape() {
        return getConstrained("polished_tuff_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsWaterlogged() {
        return getConstrained("polished_tuff_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallEast() {
        return getConstrained("polished_tuff_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallNorth() {
        return getConstrained("polished_tuff_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallSouth() {
        return getConstrained("polished_tuff_wall/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallUp() {
        return getConstrained("polished_tuff_wall/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallWaterlogged() {
        return getConstrained("polished_tuff_wall/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallWest() {
        return getConstrained("polished_tuff_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> potatoesAge() {
        return getConstrained("potatoes/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> powderSnowCauldronLevel() {
        return getConstrained("powder_snow_cauldron/level");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailPowered() {
        return getConstrained("powered_rail/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailShape() {
        return getConstrained("powered_rail/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailWaterlogged() {
        return getConstrained("powered_rail/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickSlabType() {
        return getConstrained("prismarine_brick_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickSlabWaterlogged() {
        return getConstrained("prismarine_brick_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsFacing() {
        return getConstrained("prismarine_brick_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsHalf() {
        return getConstrained("prismarine_brick_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsShape() {
        return getConstrained("prismarine_brick_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsWaterlogged() {
        return getConstrained("prismarine_brick_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineSlabType() {
        return getConstrained("prismarine_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineSlabWaterlogged() {
        return getConstrained("prismarine_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsFacing() {
        return getConstrained("prismarine_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsHalf() {
        return getConstrained("prismarine_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsShape() {
        return getConstrained("prismarine_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsWaterlogged() {
        return getConstrained("prismarine_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallEast() {
        return getConstrained("prismarine_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallNorth() {
        return getConstrained("prismarine_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallSouth() {
        return getConstrained("prismarine_wall/south");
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
        return getConstrained("prismarine_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> pumpkinStemAge() {
        return getConstrained("pumpkin_stem/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBannerRotation() {
        return getConstrained("purple_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedFacing() {
        return getConstrained("purple_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedOccupied() {
        return getConstrained("purple_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedPart() {
        return getConstrained("purple_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleCandles() {
        return getConstrained("purple_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleLit() {
        return getConstrained("purple_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleWaterlogged() {
        return getConstrained("purple_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleCakeLit() {
        return getConstrained("purple_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleGlazedTerracottaFacing() {
        return getConstrained("purple_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleShulkerBoxFacing() {
        return getConstrained("purple_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneEast() {
        return getConstrained("purple_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneNorth() {
        return getConstrained("purple_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneSouth() {
        return getConstrained("purple_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneWaterlogged() {
        return getConstrained("purple_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneWest() {
        return getConstrained("purple_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWallBannerFacing() {
        return getConstrained("purple_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurPillarAxis() {
        return getConstrained("purpur_pillar/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurSlabType() {
        return getConstrained("purpur_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurSlabWaterlogged() {
        return getConstrained("purpur_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsFacing() {
        return getConstrained("purpur_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsHalf() {
        return getConstrained("purpur_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsShape() {
        return getConstrained("purpur_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsWaterlogged() {
        return getConstrained("purpur_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzPillarAxis() {
        return getConstrained("quartz_pillar/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzSlabType() {
        return getConstrained("quartz_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzSlabWaterlogged() {
        return getConstrained("quartz_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsFacing() {
        return getConstrained("quartz_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsHalf() {
        return getConstrained("quartz_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsShape() {
        return getConstrained("quartz_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsWaterlogged() {
        return getConstrained("quartz_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> railShape() {
        return getConstrained("rail/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> railWaterlogged() {
        return getConstrained("rail/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redBannerRotation() {
        return getConstrained("red_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redBedFacing() {
        return getConstrained("red_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redBedOccupied() {
        return getConstrained("red_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redBedPart() {
        return getConstrained("red_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleCandles() {
        return getConstrained("red_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleLit() {
        return getConstrained("red_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleWaterlogged() {
        return getConstrained("red_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleCakeLit() {
        return getConstrained("red_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redGlazedTerracottaFacing() {
        return getConstrained("red_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockDown() {
        return getConstrained("red_mushroom_block/down");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockEast() {
        return getConstrained("red_mushroom_block/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockNorth() {
        return getConstrained("red_mushroom_block/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockSouth() {
        return getConstrained("red_mushroom_block/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockUp() {
        return getConstrained("red_mushroom_block/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockWest() {
        return getConstrained("red_mushroom_block/west");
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
        return getConstrained("red_nether_brick_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallNorth() {
        return getConstrained("red_nether_brick_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallSouth() {
        return getConstrained("red_nether_brick_wall/south");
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
        return getConstrained("red_nether_brick_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneSlabType() {
        return getConstrained("red_sandstone_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneSlabWaterlogged() {
        return getConstrained("red_sandstone_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsFacing() {
        return getConstrained("red_sandstone_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsHalf() {
        return getConstrained("red_sandstone_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsShape() {
        return getConstrained("red_sandstone_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsWaterlogged() {
        return getConstrained("red_sandstone_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallEast() {
        return getConstrained("red_sandstone_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallNorth() {
        return getConstrained("red_sandstone_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallSouth() {
        return getConstrained("red_sandstone_wall/south");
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
        return getConstrained("red_sandstone_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redShulkerBoxFacing() {
        return getConstrained("red_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneEast() {
        return getConstrained("red_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneNorth() {
        return getConstrained("red_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneSouth() {
        return getConstrained("red_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneWaterlogged() {
        return getConstrained("red_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneWest() {
        return getConstrained("red_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redWallBannerFacing() {
        return getConstrained("red_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneLampLit() {
        return getConstrained("redstone_lamp/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneOreLit() {
        return getConstrained("redstone_ore/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneTorchLit() {
        return getConstrained("redstone_torch/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWallTorchFacing() {
        return getConstrained("redstone_wall_torch/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWallTorchLit() {
        return getConstrained("redstone_wall_torch/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireEast() {
        return getConstrained("redstone_wire/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireNorth() {
        return getConstrained("redstone_wire/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWirePower() {
        return getConstrained("redstone_wire/power");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireSouth() {
        return getConstrained("redstone_wire/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireWest() {
        return getConstrained("redstone_wire/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterDelay() {
        return getConstrained("repeater/delay");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterFacing() {
        return getConstrained("repeater/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterLocked() {
        return getConstrained("repeater/locked");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterPowered() {
        return getConstrained("repeater/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> repeatingCommandBlockConditional() {
        return getConstrained("repeating_command_block/conditional");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> repeatingCommandBlockFacing() {
        return getConstrained("repeating_command_block/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> respawnAnchorCharges() {
        return getConstrained("respawn_anchor/charges");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> roseBushHalf() {
        return getConstrained("rose_bush/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneSlabType() {
        return getConstrained("sandstone_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneSlabWaterlogged() {
        return getConstrained("sandstone_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsFacing() {
        return getConstrained("sandstone_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsHalf() {
        return getConstrained("sandstone_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsShape() {
        return getConstrained("sandstone_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsWaterlogged() {
        return getConstrained("sandstone_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallEast() {
        return getConstrained("sandstone_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallNorth() {
        return getConstrained("sandstone_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallSouth() {
        return getConstrained("sandstone_wall/south");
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
        return getConstrained("sandstone_wall/west");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkCatalystBloom() {
        return getConstrained("sculk_catalyst/bloom");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorPower() {
        return getConstrained("sculk_sensor/power");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorSculkSensorPhase() {
        return getConstrained("sculk_sensor/sculk_sensor_phase");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorWaterlogged() {
        return getConstrained("sculk_sensor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkShriekerCanSummon() {
        return getConstrained("sculk_shrieker/can_summon");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkShriekerShrieking() {
        return getConstrained("sculk_shrieker/shrieking");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkShriekerWaterlogged() {
        return getConstrained("sculk_shrieker/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinDown() {
        return getConstrained("sculk_vein/down");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinEast() {
        return getConstrained("sculk_vein/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinNorth() {
        return getConstrained("sculk_vein/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinSouth() {
        return getConstrained("sculk_vein/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinUp() {
        return getConstrained("sculk_vein/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinWaterlogged() {
        return getConstrained("sculk_vein/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinWest() {
        return getConstrained("sculk_vein/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> seaPicklePickles() {
        return getConstrained("sea_pickle/pickles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> seaPickleWaterlogged() {
        return getConstrained("sea_pickle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> shulkerBoxFacing() {
        return getConstrained("shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonSkullPowered() {
        return getConstrained("skeleton_skull/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonSkullRotation() {
        return getConstrained("skeleton_skull/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonWallSkullFacing() {
        return getConstrained("skeleton_wall_skull/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonWallSkullPowered() {
        return getConstrained("skeleton_wall_skull/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> smallAmethystBudFacing() {
        return getConstrained("small_amethyst_bud/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> smallAmethystBudWaterlogged() {
        return getConstrained("small_amethyst_bud/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> smallDripleafFacing() {
        return getConstrained("small_dripleaf/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> smallDripleafHalf() {
        return getConstrained("small_dripleaf/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> smallDripleafWaterlogged() {
        return getConstrained("small_dripleaf/waterlogged");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> snifferEggHatch() {
        return getConstrained("sniffer_egg/hatch");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> snowLayers() {
        return getConstrained("snow/layers");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireFacing() {
        return getConstrained("soul_campfire/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireLit() {
        return getConstrained("soul_campfire/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireSignalFire() {
        return getConstrained("soul_campfire/signal_fire");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireWaterlogged() {
        return getConstrained("soul_campfire/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> soulLanternHanging() {
        return getConstrained("soul_lantern/hanging");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> soulLanternWaterlogged() {
        return getConstrained("soul_lantern/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> soulWallTorchFacing() {
        return getConstrained("soul_wall_torch/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceButtonFace() {
        return getConstrained("spruce_button/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceButtonFacing() {
        return getConstrained("spruce_button/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceButtonPowered() {
        return getConstrained("spruce_button/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorFacing() {
        return getConstrained("spruce_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorHalf() {
        return getConstrained("spruce_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorHinge() {
        return getConstrained("spruce_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorOpen() {
        return getConstrained("spruce_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorPowered() {
        return getConstrained("spruce_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceEast() {
        return getConstrained("spruce_fence/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceNorth() {
        return getConstrained("spruce_fence/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceSouth() {
        return getConstrained("spruce_fence/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceWaterlogged() {
        return getConstrained("spruce_fence/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceWest() {
        return getConstrained("spruce_fence/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGateFacing() {
        return getConstrained("spruce_fence_gate/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGateInWall() {
        return getConstrained("spruce_fence_gate/in_wall");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGateOpen() {
        return getConstrained("spruce_fence_gate/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGatePowered() {
        return getConstrained("spruce_fence_gate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignAttached() {
        return getConstrained("spruce_hanging_sign/attached");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignRotation() {
        return getConstrained("spruce_hanging_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignWaterlogged() {
        return getConstrained("spruce_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesDistance() {
        return getConstrained("spruce_leaves/distance");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesPersistent() {
        return getConstrained("spruce_leaves/persistent");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesWaterlogged() {
        return getConstrained("spruce_leaves/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLogAxis() {
        return getConstrained("spruce_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sprucePressurePlatePowered() {
        return getConstrained("spruce_pressure_plate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSaplingStage() {
        return getConstrained("spruce_sapling/stage");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSlabType() {
        return getConstrained("spruce_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSlabWaterlogged() {
        return getConstrained("spruce_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsFacing() {
        return getConstrained("spruce_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsHalf() {
        return getConstrained("spruce_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsShape() {
        return getConstrained("spruce_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsWaterlogged() {
        return getConstrained("spruce_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorFacing() {
        return getConstrained("spruce_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorHalf() {
        return getConstrained("spruce_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorOpen() {
        return getConstrained("spruce_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorPowered() {
        return getConstrained("spruce_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorWaterlogged() {
        return getConstrained("spruce_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallHangingSignFacing() {
        return getConstrained("spruce_wall_hanging_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallHangingSignWaterlogged() {
        return getConstrained("spruce_wall_hanging_sign/waterlogged");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWoodAxis() {
        return getConstrained("spruce_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stickyPistonExtended() {
        return getConstrained("sticky_piston/extended");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stickyPistonFacing() {
        return getConstrained("sticky_piston/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickSlabType() {
        return getConstrained("stone_brick_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickSlabWaterlogged() {
        return getConstrained("stone_brick_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsFacing() {
        return getConstrained("stone_brick_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsHalf() {
        return getConstrained("stone_brick_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsShape() {
        return getConstrained("stone_brick_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsWaterlogged() {
        return getConstrained("stone_brick_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallEast() {
        return getConstrained("stone_brick_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallNorth() {
        return getConstrained("stone_brick_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallSouth() {
        return getConstrained("stone_brick_wall/south");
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
        return getConstrained("stone_brick_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonFace() {
        return getConstrained("stone_button/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonFacing() {
        return getConstrained("stone_button/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonPowered() {
        return getConstrained("stone_button/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stonePressurePlatePowered() {
        return getConstrained("stone_pressure_plate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneSlabType() {
        return getConstrained("stone_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> stoneSlabWaterlogged() {
        return getConstrained("stone_slab/waterlogged");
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
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedAcaciaLogAxis() {
        return getConstrained("stripped_acacia_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedAcaciaWoodAxis() {
        return getConstrained("stripped_acacia_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBambooBlockAxis() {
        return getConstrained("stripped_bamboo_block/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBirchLogAxis() {
        return getConstrained("stripped_birch_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBirchWoodAxis() {
        return getConstrained("stripped_birch_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCherryLogAxis() {
        return getConstrained("stripped_cherry_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCherryWoodAxis() {
        return getConstrained("stripped_cherry_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCrimsonHyphaeAxis() {
        return getConstrained("stripped_crimson_hyphae/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCrimsonStemAxis() {
        return getConstrained("stripped_crimson_stem/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedDarkOakLogAxis() {
        return getConstrained("stripped_dark_oak_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedDarkOakWoodAxis() {
        return getConstrained("stripped_dark_oak_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedJungleLogAxis() {
        return getConstrained("stripped_jungle_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedJungleWoodAxis() {
        return getConstrained("stripped_jungle_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedMangroveLogAxis() {
        return getConstrained("stripped_mangrove_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedMangroveWoodAxis() {
        return getConstrained("stripped_mangrove_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedOakLogAxis() {
        return getConstrained("stripped_oak_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedOakWoodAxis() {
        return getConstrained("stripped_oak_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceLogAxis() {
        return getConstrained("stripped_spruce_log/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceWoodAxis() {
        return getConstrained("stripped_spruce_wood/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedHyphaeAxis() {
        return getConstrained("stripped_warped_hyphae/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedStemAxis() {
        return getConstrained("stripped_warped_stem/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> structureBlockMode() {
        return getConstrained("structure_block/mode");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sugarCaneAge() {
        return getConstrained("sugar_cane/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sunflowerHalf() {
        return getConstrained("sunflower/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> suspiciousGravelDusted() {
        return getConstrained("suspicious_gravel/dusted");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> suspiciousSandDusted() {
        return getConstrained("suspicious_sand/dusted");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> sweetBerryBushAge() {
        return getConstrained("sweet_berry_bush/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tallGrassHalf() {
        return getConstrained("tall_grass/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tallSeagrassHalf() {
        return getConstrained("tall_seagrass/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> targetPower() {
        return getConstrained("target/power");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tntUnstable() {
        return getConstrained("tnt/unstable");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> torchflowerCropAge() {
        return getConstrained("torchflower_crop/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestFacing() {
        return getConstrained("trapped_chest/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestType() {
        return getConstrained("trapped_chest/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestWaterlogged() {
        return getConstrained("trapped_chest/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> trialSpawnerOminous() {
        return getConstrained("trial_spawner/ominous");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> trialSpawnerTrialSpawnerState() {
        return getConstrained("trial_spawner/trial_spawner_state");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireAttached() {
        return getConstrained("tripwire/attached");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireDisarmed() {
        return getConstrained("tripwire/disarmed");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireEast() {
        return getConstrained("tripwire/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireNorth() {
        return getConstrained("tripwire/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwirePowered() {
        return getConstrained("tripwire/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireSouth() {
        return getConstrained("tripwire/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireWest() {
        return getConstrained("tripwire/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireHookAttached() {
        return getConstrained("tripwire_hook/attached");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireHookFacing() {
        return getConstrained("tripwire_hook/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireHookPowered() {
        return getConstrained("tripwire_hook/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWaterlogged() {
        return getConstrained("tube_coral/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralFanWaterlogged() {
        return getConstrained("tube_coral_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWallFanFacing() {
        return getConstrained("tube_coral_wall_fan/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWallFanWaterlogged() {
        return getConstrained("tube_coral_wall_fan/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickSlabType() {
        return getConstrained("tuff_brick_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickSlabWaterlogged() {
        return getConstrained("tuff_brick_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsFacing() {
        return getConstrained("tuff_brick_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsHalf() {
        return getConstrained("tuff_brick_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsShape() {
        return getConstrained("tuff_brick_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsWaterlogged() {
        return getConstrained("tuff_brick_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallEast() {
        return getConstrained("tuff_brick_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallNorth() {
        return getConstrained("tuff_brick_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallSouth() {
        return getConstrained("tuff_brick_wall/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallUp() {
        return getConstrained("tuff_brick_wall/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallWaterlogged() {
        return getConstrained("tuff_brick_wall/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallWest() {
        return getConstrained("tuff_brick_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffSlabType() {
        return getConstrained("tuff_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffSlabWaterlogged() {
        return getConstrained("tuff_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsFacing() {
        return getConstrained("tuff_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsHalf() {
        return getConstrained("tuff_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsShape() {
        return getConstrained("tuff_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsWaterlogged() {
        return getConstrained("tuff_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallEast() {
        return getConstrained("tuff_wall/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallNorth() {
        return getConstrained("tuff_wall/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallSouth() {
        return getConstrained("tuff_wall/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallUp() {
        return getConstrained("tuff_wall/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallWaterlogged() {
        return getConstrained("tuff_wall/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallWest() {
        return getConstrained("tuff_wall/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> turtleEggEggs() {
        return getConstrained("turtle_egg/eggs");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> turtleEggHatch() {
        return getConstrained("turtle_egg/hatch");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> twistingVinesAge() {
        return getConstrained("twisting_vines/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> vaultFacing() {
        return getConstrained("vault/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> vaultOminous() {
        return getConstrained("vault/ominous");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> vaultVaultState() {
        return getConstrained("vault/vault_state");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> verdantFroglightAxis() {
        return getConstrained("verdant_froglight/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> vineEast() {
        return getConstrained("vine/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> vineNorth() {
        return getConstrained("vine/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> vineSouth() {
        return getConstrained("vine/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> vineUp() {
        return getConstrained("vine/up");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> vineWest() {
        return getConstrained("vine/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> wallTorchFacing() {
        return getConstrained("wall_torch/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedButtonFace() {
        return getConstrained("warped_button/face");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedButtonFacing() {
        return getConstrained("warped_button/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedButtonPowered() {
        return getConstrained("warped_button/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorFacing() {
        return getConstrained("warped_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorHalf() {
        return getConstrained("warped_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorHinge() {
        return getConstrained("warped_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorOpen() {
        return getConstrained("warped_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorPowered() {
        return getConstrained("warped_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceEast() {
        return getConstrained("warped_fence/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceNorth() {
        return getConstrained("warped_fence/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceSouth() {
        return getConstrained("warped_fence/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceWaterlogged() {
        return getConstrained("warped_fence/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceWest() {
        return getConstrained("warped_fence/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGateFacing() {
        return getConstrained("warped_fence_gate/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGateInWall() {
        return getConstrained("warped_fence_gate/in_wall");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGateOpen() {
        return getConstrained("warped_fence_gate/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGatePowered() {
        return getConstrained("warped_fence_gate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignAttached() {
        return getConstrained("warped_hanging_sign/attached");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignRotation() {
        return getConstrained("warped_hanging_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignWaterlogged() {
        return getConstrained("warped_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHyphaeAxis() {
        return getConstrained("warped_hyphae/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedPressurePlatePowered() {
        return getConstrained("warped_pressure_plate/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSignRotation() {
        return getConstrained("warped_sign/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSignWaterlogged() {
        return getConstrained("warped_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSlabType() {
        return getConstrained("warped_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSlabWaterlogged() {
        return getConstrained("warped_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsFacing() {
        return getConstrained("warped_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsHalf() {
        return getConstrained("warped_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsShape() {
        return getConstrained("warped_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsWaterlogged() {
        return getConstrained("warped_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStemAxis() {
        return getConstrained("warped_stem/axis");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorFacing() {
        return getConstrained("warped_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorHalf() {
        return getConstrained("warped_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorOpen() {
        return getConstrained("warped_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorPowered() {
        return getConstrained("warped_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorWaterlogged() {
        return getConstrained("warped_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallHangingSignFacing() {
        return getConstrained("warped_wall_hanging_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallHangingSignWaterlogged() {
        return getConstrained("warped_wall_hanging_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallSignFacing() {
        return getConstrained("warped_wall_sign/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallSignWaterlogged() {
        return getConstrained("warped_wall_sign/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waterFalling() {
        return getConstrained("water/falling");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waterLevel() {
        return getConstrained("water/level");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waterCauldronLevel() {
        return getConstrained("water_cauldron/level");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbLit() {
        return getConstrained("waxed_copper_bulb/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbPowered() {
        return getConstrained("waxed_copper_bulb/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorFacing() {
        return getConstrained("waxed_copper_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHalf() {
        return getConstrained("waxed_copper_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHinge() {
        return getConstrained("waxed_copper_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorOpen() {
        return getConstrained("waxed_copper_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorPowered() {
        return getConstrained("waxed_copper_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGrateWaterlogged() {
        return getConstrained("waxed_copper_grate/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorFacing() {
        return getConstrained("waxed_copper_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorHalf() {
        return getConstrained("waxed_copper_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorOpen() {
        return getConstrained("waxed_copper_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorPowered() {
        return getConstrained("waxed_copper_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorWaterlogged() {
        return getConstrained("waxed_copper_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperSlabType() {
        return getConstrained("waxed_cut_copper_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperSlabWaterlogged() {
        return getConstrained("waxed_cut_copper_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsFacing() {
        return getConstrained("waxed_cut_copper_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsHalf() {
        return getConstrained("waxed_cut_copper_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsShape() {
        return getConstrained("waxed_cut_copper_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsWaterlogged() {
        return getConstrained("waxed_cut_copper_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbLit() {
        return getConstrained("waxed_exposed_copper_bulb/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbPowered() {
        return getConstrained("waxed_exposed_copper_bulb/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorFacing() {
        return getConstrained("waxed_exposed_copper_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHalf() {
        return getConstrained("waxed_exposed_copper_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHinge() {
        return getConstrained("waxed_exposed_copper_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorOpen() {
        return getConstrained("waxed_exposed_copper_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorPowered() {
        return getConstrained("waxed_exposed_copper_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGrateWaterlogged() {
        return getConstrained("waxed_exposed_copper_grate/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorFacing() {
        return getConstrained("waxed_exposed_copper_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorHalf() {
        return getConstrained("waxed_exposed_copper_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorOpen() {
        return getConstrained("waxed_exposed_copper_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorPowered() {
        return getConstrained("waxed_exposed_copper_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorWaterlogged() {
        return getConstrained("waxed_exposed_copper_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperSlabType() {
        return getConstrained("waxed_exposed_cut_copper_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperSlabWaterlogged() {
        return getConstrained("waxed_exposed_cut_copper_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsFacing() {
        return getConstrained("waxed_exposed_cut_copper_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsHalf() {
        return getConstrained("waxed_exposed_cut_copper_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsShape() {
        return getConstrained("waxed_exposed_cut_copper_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsWaterlogged() {
        return getConstrained("waxed_exposed_cut_copper_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbLit() {
        return getConstrained("waxed_oxidized_copper_bulb/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbPowered() {
        return getConstrained("waxed_oxidized_copper_bulb/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorFacing() {
        return getConstrained("waxed_oxidized_copper_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHalf() {
        return getConstrained("waxed_oxidized_copper_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHinge() {
        return getConstrained("waxed_oxidized_copper_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorOpen() {
        return getConstrained("waxed_oxidized_copper_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorPowered() {
        return getConstrained("waxed_oxidized_copper_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGrateWaterlogged() {
        return getConstrained("waxed_oxidized_copper_grate/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorFacing() {
        return getConstrained("waxed_oxidized_copper_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorHalf() {
        return getConstrained("waxed_oxidized_copper_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorOpen() {
        return getConstrained("waxed_oxidized_copper_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorPowered() {
        return getConstrained("waxed_oxidized_copper_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorWaterlogged() {
        return getConstrained("waxed_oxidized_copper_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperSlabType() {
        return getConstrained("waxed_oxidized_cut_copper_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperSlabWaterlogged() {
        return getConstrained("waxed_oxidized_cut_copper_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsFacing() {
        return getConstrained("waxed_oxidized_cut_copper_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsHalf() {
        return getConstrained("waxed_oxidized_cut_copper_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsShape() {
        return getConstrained("waxed_oxidized_cut_copper_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsWaterlogged() {
        return getConstrained("waxed_oxidized_cut_copper_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbLit() {
        return getConstrained("waxed_weathered_copper_bulb/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbPowered() {
        return getConstrained("waxed_weathered_copper_bulb/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorFacing() {
        return getConstrained("waxed_weathered_copper_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHalf() {
        return getConstrained("waxed_weathered_copper_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHinge() {
        return getConstrained("waxed_weathered_copper_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorOpen() {
        return getConstrained("waxed_weathered_copper_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorPowered() {
        return getConstrained("waxed_weathered_copper_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGrateWaterlogged() {
        return getConstrained("waxed_weathered_copper_grate/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorFacing() {
        return getConstrained("waxed_weathered_copper_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorHalf() {
        return getConstrained("waxed_weathered_copper_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorOpen() {
        return getConstrained("waxed_weathered_copper_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorPowered() {
        return getConstrained("waxed_weathered_copper_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorWaterlogged() {
        return getConstrained("waxed_weathered_copper_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperSlabType() {
        return getConstrained("waxed_weathered_cut_copper_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperSlabWaterlogged() {
        return getConstrained("waxed_weathered_cut_copper_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsFacing() {
        return getConstrained("waxed_weathered_cut_copper_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsHalf() {
        return getConstrained("waxed_weathered_cut_copper_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsShape() {
        return getConstrained("waxed_weathered_cut_copper_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsWaterlogged() {
        return getConstrained("waxed_weathered_cut_copper_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbLit() {
        return getConstrained("weathered_copper_bulb/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbPowered() {
        return getConstrained("weathered_copper_bulb/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorFacing() {
        return getConstrained("weathered_copper_door/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHalf() {
        return getConstrained("weathered_copper_door/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHinge() {
        return getConstrained("weathered_copper_door/hinge");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorOpen() {
        return getConstrained("weathered_copper_door/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorPowered() {
        return getConstrained("weathered_copper_door/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGrateWaterlogged() {
        return getConstrained("weathered_copper_grate/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorFacing() {
        return getConstrained("weathered_copper_trapdoor/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorHalf() {
        return getConstrained("weathered_copper_trapdoor/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorOpen() {
        return getConstrained("weathered_copper_trapdoor/open");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorPowered() {
        return getConstrained("weathered_copper_trapdoor/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorWaterlogged() {
        return getConstrained("weathered_copper_trapdoor/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperSlabType() {
        return getConstrained("weathered_cut_copper_slab/type");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperSlabWaterlogged() {
        return getConstrained("weathered_cut_copper_slab/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsFacing() {
        return getConstrained("weathered_cut_copper_stairs/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsHalf() {
        return getConstrained("weathered_cut_copper_stairs/half");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsShape() {
        return getConstrained("weathered_cut_copper_stairs/shape");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsWaterlogged() {
        return getConstrained("weathered_cut_copper_stairs/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> weepingVinesAge() {
        return getConstrained("weeping_vines/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> wheatAge() {
        return getConstrained("wheat/age");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBannerRotation() {
        return getConstrained("white_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedFacing() {
        return getConstrained("white_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedOccupied() {
        return getConstrained("white_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedPart() {
        return getConstrained("white_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleCandles() {
        return getConstrained("white_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleLit() {
        return getConstrained("white_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleWaterlogged() {
        return getConstrained("white_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleCakeLit() {
        return getConstrained("white_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteGlazedTerracottaFacing() {
        return getConstrained("white_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteShulkerBoxFacing() {
        return getConstrained("white_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneEast() {
        return getConstrained("white_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneNorth() {
        return getConstrained("white_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneSouth() {
        return getConstrained("white_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneWaterlogged() {
        return getConstrained("white_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneWest() {
        return getConstrained("white_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWallBannerFacing() {
        return getConstrained("white_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonSkullPowered() {
        return getConstrained("wither_skeleton_skull/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonSkullRotation() {
        return getConstrained("wither_skeleton_skull/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonWallSkullFacing() {
        return getConstrained("wither_skeleton_wall_skull/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonWallSkullPowered() {
        return getConstrained("wither_skeleton_wall_skull/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBannerRotation() {
        return getConstrained("yellow_banner/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBedFacing() {
        return getConstrained("yellow_bed/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBedOccupied() {
        return getConstrained("yellow_bed/occupied");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBedPart() {
        return getConstrained("yellow_bed/part");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleCandles() {
        return getConstrained("yellow_candle/candles");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleLit() {
        return getConstrained("yellow_candle/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleWaterlogged() {
        return getConstrained("yellow_candle/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleCakeLit() {
        return getConstrained("yellow_candle_cake/lit");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowGlazedTerracottaFacing() {
        return getConstrained("yellow_glazed_terracotta/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowShulkerBoxFacing() {
        return getConstrained("yellow_shulker_box/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneEast() {
        return getConstrained("yellow_stained_glass_pane/east");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneNorth() {
        return getConstrained("yellow_stained_glass_pane/north");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneSouth() {
        return getConstrained("yellow_stained_glass_pane/south");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneWaterlogged() {
        return getConstrained("yellow_stained_glass_pane/waterlogged");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneWest() {
        return getConstrained("yellow_stained_glass_pane/west");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWallBannerFacing() {
        return getConstrained("yellow_wall_banner/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadPowered() {
        return getConstrained("zombie_head/powered");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadRotation() {
        return getConstrained("zombie_head/rotation");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadFacing() {
        return getConstrained("zombie_wall_head/facing");
    }

    @Override
    public @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadPowered() {
        return getConstrained("zombie_wall_head/powered");
    }

    private @NotNull Feature.Identity<DataBase.Constrained<?>> getConstrained(@NotNull String id) {
        return MinecraftFeature.filter(
                this.nexo,
                this.nexo.getFeature(Feature.Type.data(), Location.of("minecraft", id)),
                data -> data instanceof DataBase.Constrained<?> constrained ? constrained : null
        );
    }

}
