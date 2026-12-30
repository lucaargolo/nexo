package dev.lucaargolo.nexo.api.platform.minecraft.feature.data;

import dev.lucaargolo.nexo.api.feature.data.DataBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftProperties {

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_button/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_button/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_button/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_fence/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_fence/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_fence/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_fence/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_fence/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGateFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_fence_gate/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGateInWall() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_fence_gate/in_wall"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_fence_gate/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaFenceGatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_fence_gate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_hanging_sign/attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_hanging_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_leaves/distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_leaves/persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_leaves/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaPressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_pressure_plate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSaplingStage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_sapling/stage"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_shelf_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_shelf_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfSideChain() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_shelf_side_chain"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaShelfWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_shelf_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallHangingSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_wall_hanging_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_wall_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_wall_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWallSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_wall_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> acaciaWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "acacia_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "activator_rail/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "activator_rail/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> activatorRailWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "activator_rail/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> amethystClusterFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "amethyst_cluster/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> amethystClusterWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "amethyst_cluster/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> andesiteWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "andesite_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> anvilFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "anvil/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> attachedMelonStemFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "attached_melon_stem/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> attachedPumpkinStemFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "attached_pumpkin_stem/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> azaleaLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "azalea_leaves/distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> azaleaLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "azalea_leaves/persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> azaleaLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "azalea_leaves/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooLeaves() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo/leaves"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo/stage"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooBlockAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_block/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_button/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_button/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_button/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_fence/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_fence/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_fence/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_fence/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_fence/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_fence_gate/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateInWall() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_fence_gate/in_wall"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_fence_gate/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooFenceGatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_fence_gate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_hanging_sign/attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_hanging_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_mosaic_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_mosaic_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_mosaic_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_mosaic_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_mosaic_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooMosaicStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_mosaic_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooPressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_pressure_plate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_shelf_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_shelf_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfSideChain() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_shelf_side_chain"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooShelfWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_shelf_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallHangingSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_wall_hanging_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_wall_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_wall_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bambooWallSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bamboo_wall_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> barrelFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "barrel/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> barrelOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "barrel/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> barrierWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "barrier/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> basaltAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "basalt/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bee_nest/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> beeNestHoneyLevel() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bee_nest/honey_level"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "beehive/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> beehiveHoneyLevel() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "beehive/honey_level"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> beetrootsAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "beetroots/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bellAttachment() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bell/attachment"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bellFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bell/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bellPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bell/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "big_dripleaf/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafTilt() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "big_dripleaf/tilt"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "big_dripleaf/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafStemFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "big_dripleaf_stem/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bigDripleafStemWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "big_dripleaf_stem/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_button/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_button/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_button/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_fence/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_fence/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_fence/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_fence/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_fence/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGateFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_fence_gate/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGateInWall() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_fence_gate/in_wall"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_fence_gate/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchFenceGatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_fence_gate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_hanging_sign/attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_hanging_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_leaves/distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_leaves/persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_leaves/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchPressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_pressure_plate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchSaplingStage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_sapling/stage"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_shelf_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_shelf_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfSideChain() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_shelf_side_chain"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchShelfWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_shelf_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallHangingSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_wall_hanging_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_wall_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_wall_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchWallSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_wall_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> birchWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "birch_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "black_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blackstone_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blackstone_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blackstone_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blackstone_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blackstone_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blackstone_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blackstone_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blackstone_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blackstone_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blackstone_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blackstone_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blackstoneWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blackstone_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blastFurnaceFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blast_furnace/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blastFurnaceLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blast_furnace/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> blueWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "blue_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> boneBlockAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bone_block/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brain_coral/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brain_coral_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralWallFanFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brain_coral_wall_fan/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brainCoralWallFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brain_coral_wall_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brewingStandHasBottle0() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brewing_stand/has_bottle_0"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brewingStandHasBottle1() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brewing_stand/has_bottle_1"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brewingStandHasBottle2() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brewing_stand/has_bottle_2"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brick_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brittleIceAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brittle_ice_age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockDown() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_mushroom_block/down"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_mushroom_block/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_mushroom_block/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_mushroom_block/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_mushroom_block/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownMushroomBlockWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_mushroom_block/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> brownWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "brown_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleColumnDrag() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bubble_column/drag"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bubble_coral/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bubble_coral_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bubble_coral_wall_fan/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> bubbleCoralWallFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "bubble_coral_wall_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cactusAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cactus/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cakeBites() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cake/bites"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calcitePillarAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_pillar_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calciteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calciteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calciteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall_up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calciteWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calcite_wall_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calibrated_sculk_sensor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorPower() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calibrated_sculk_sensor/power"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorSculkSensorPhase() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calibrated_sculk_sensor/sculk_sensor_phase"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> calibratedSculkSensorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "calibrated_sculk_sensor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> campfireFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "campfire/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> campfireLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "campfire/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> campfireSignalFire() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "campfire/signal_fire"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> campfireWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "campfire/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> candleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> candleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> candleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> candleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> carrotsAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "carrots/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> carvedPumpkinFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "carved_pumpkin/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> caveVinesAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cave_vines/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> caveVinesBerries() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cave_vines/berries"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> caveVinesPlantBerries() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cave_vines_plant/berries"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chainCommandBlockConditional() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chain_command_block/conditional"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chainCommandBlockFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chain_command_block/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_button/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_button/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_button/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_fence/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_fence/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_fence/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_fence/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_fence/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_fence_gate/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateInWall() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_fence_gate/in_wall"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_fence_gate/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryFenceGatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_fence_gate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_hanging_sign/attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_hanging_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_leaves/distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_leaves/persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_leaves/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryPressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_pressure_plate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySaplingStage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_sapling/stage"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_shelf_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_shelf_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfSideChain() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_shelf_side_chain"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryShelfWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_shelf_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherrySlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallHangingSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_wall_hanging_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_wall_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_wall_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWallSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_wall_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cherryWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cherry_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chestFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chest/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chestType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chest/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chestWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chest/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chippedAnvilFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chipped_anvil/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chiseled_bookshelf/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot0Occupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chiseled_bookshelf/slot_0_occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot1Occupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chiseled_bookshelf/slot_1_occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot2Occupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chiseled_bookshelf/slot_2_occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot3Occupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chiseled_bookshelf/slot_3_occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot4Occupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chiseled_bookshelf/slot_4_occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chiseledBookshelfSlot5Occupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chiseled_bookshelf/slot_5_occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chorusFlowerAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chorus_flower/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantDown() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chorus_plant/down"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chorus_plant/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chorus_plant/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chorus_plant/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chorus_plant/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> chorusPlantWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chorus_plant/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall_up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_brick_wall_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall_up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cinnabarWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cinnabar_wall_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobbled_deepslate_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobbled_deepslate_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobbled_deepslate_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobbled_deepslate_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobbled_deepslate_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobbled_deepslate_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobbled_deepslate_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobbled_deepslate_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobbled_deepslate_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobbled_deepslate_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobbled_deepslate_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobbledDeepslateWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobbled_deepslate_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cobblestoneWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cobblestone_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cocoaAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cocoa/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cocoaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cocoa/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> commandBlockConditional() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "command_block/conditional"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> commandBlockFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "command_block/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> comparatorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "comparator/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> comparatorMode() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "comparator/mode"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> comparatorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "comparator/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> composterLevel() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "composter/level"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> conduitWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "conduit/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperBarsWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bars_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bulb/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperBulbPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_bulb/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperChainAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chain_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperChainWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chain_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chest_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chest_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperChestWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_chest_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueCopperGolemPose() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_golem_statue_copper_golem_pose"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_golem_statue_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperGolemStatueWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_golem_statue_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperGrateWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_grate/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperLanternHanging() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_lantern_hanging"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperLanternWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_lantern_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> copperWallTorchFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "copper_wall_torch_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crafterCrafting() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crafter/crafting"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crafterOrientation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crafter/orientation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crafterTriggered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crafter/triggered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creaking_heart_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartCreakingHeartState() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creaking_heart_creaking_heart_state"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> creakingHeartNatural() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creaking_heart_natural"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> creeperHeadPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creeper_head/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> creeperHeadRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creeper_head/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> creeperWallHeadFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creeper_wall_head/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> creeperWallHeadPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "creeper_wall_head/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_button/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_button/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_button/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_fence/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_fence/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_fence/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_fence/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_fence/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGateFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_fence_gate/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGateInWall() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_fence_gate/in_wall"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_fence_gate/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonFenceGatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_fence_gate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_hanging_sign/attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_hanging_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonHyphaeAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_hyphae/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonPressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_pressure_plate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_shelf_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_shelf_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfSideChain() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_shelf_side_chain"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonShelfWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_shelf_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonStemAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_stem/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallHangingSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_wall_hanging_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_wall_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_wall_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> crimsonWallSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "crimson_wall_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cut_copper_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cut_copper_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cut_copper_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cut_copper_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cut_copper_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cutCopperStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cut_copper_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cutRedSandstoneSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cut_red_sandstone_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cutRedSandstoneSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cut_red_sandstone_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cutSandstoneSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cut_sandstone_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cutSandstoneSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cut_sandstone_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> cyanWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "cyan_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> damagedAnvilFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "damaged_anvil/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_button/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_button/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_button/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_fence/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_fence/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_fence/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_fence/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_fence/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGateFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_fence_gate/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGateInWall() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_fence_gate/in_wall"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_fence_gate/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakFenceGatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_fence_gate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_hanging_sign/attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_hanging_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_leaves/distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_leaves/persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_leaves/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakPressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_pressure_plate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSaplingStage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_sapling/stage"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_shelf_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_shelf_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfSideChain() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_shelf_side_chain"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakShelfWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_shelf_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallHangingSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_wall_hanging_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_wall_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_wall_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWallSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_wall_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkOakWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_oak_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_prismarine_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_prismarine_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_prismarine_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_prismarine_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_prismarine_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> darkPrismarineStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dark_prismarine_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> daylightDetectorInverted() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "daylight_detector/inverted"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> daylightDetectorPower() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "daylight_detector/power"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_brain_coral/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_brain_coral_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWallFanFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_brain_coral_wall_fan/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadBrainCoralWallFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_brain_coral_wall_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_bubble_coral/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_bubble_coral_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWallFanFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_bubble_coral_wall_fan/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadBubbleCoralWallFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_bubble_coral_wall_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_fire_coral/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_fire_coral_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWallFanFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_fire_coral_wall_fan/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadFireCoralWallFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_fire_coral_wall_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_horn_coral/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_horn_coral_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWallFanFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_horn_coral_wall_fan/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadHornCoralWallFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_horn_coral_wall_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_tube_coral/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_tube_coral_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWallFanFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_tube_coral_wall_fan/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deadTubeCoralWallFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dead_tube_coral_wall_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotCracked() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "decorated_pot/cracked"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "decorated_pot/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> decoratedPotWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "decorated_pot/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_brick_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_brick_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_brick_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_brick_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_brick_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_brick_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_brick_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_brick_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_brick_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_brick_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_brick_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_brick_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateRedstoneOreLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_redstone_ore/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_tile_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_tile_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_tile_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_tile_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_tile_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_tile_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_tile_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_tile_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_tile_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_tile_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_tile_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> deepslateTileWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "deepslate_tile_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "detector_rail/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "detector_rail/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> detectorRailWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "detector_rail/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dioriteWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "diorite_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dispenserFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dispenser/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dispenserTriggered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dispenser/triggered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dragonHeadPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dragon_head/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dragonHeadRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dragon_head/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dragonWallHeadFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dragon_wall_head/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dragonWallHeadPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dragon_wall_head/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dried_ghast_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastHydration() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dried_ghast_hydration"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> driedGhastWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dried_ghast_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dropperFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dropper/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> dropperTriggered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "dropper/triggered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endPortalFrameEye() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_portal_frame/eye"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endPortalFrameFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_portal_frame/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endRodFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_rod/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> endStoneBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "end_stone_brick_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> enderChestFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "ender_chest/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> enderChestWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "ender_chest/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBarsWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bars_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bulb/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperBulbPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_bulb/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChainAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chain_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChainWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chain_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chest_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chest_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperChestWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_chest_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueCopperGolemPose() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_golem_statue_copper_golem_pose"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_golem_statue_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGolemStatueWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_golem_statue_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperGrateWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_grate/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperLanternHanging() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_lantern_hanging"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperLanternWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_lantern_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCopperTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_copper_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_cut_copper_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_cut_copper_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_cut_copper_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_cut_copper_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_cut_copper_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedCutCopperStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_cut_copper_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_lightning_rod_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_lightning_rod_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> exposedLightningRodWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "exposed_lightning_rod_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> farmlandMoisture() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "farmland/moisture"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> fireAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fire/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> fireEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fire/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> fireNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fire/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> fireSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fire/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> fireUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fire/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> fireWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fire/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fire_coral/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fire_coral_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWallFanFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fire_coral_wall_fan/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> fireCoralWallFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "fire_coral_wall_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> floweringAzaleaLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "flowering_azalea_leaves/distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> floweringAzaleaLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "flowering_azalea_leaves/persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> floweringAzaleaLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "flowering_azalea_leaves/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> flowingLavaFalling() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "flowing_lava/falling"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> flowingLavaLevel() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "flowing_lava/level"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> flowingWaterFalling() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "flowing_water/falling"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> flowingWaterLevel() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "flowing_water/level"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> frostedIceAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "frosted_ice/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> furnaceFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "furnace/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> furnaceLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "furnace/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> glassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenDown() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glow_lichen/down"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glow_lichen/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glow_lichen/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glow_lichen/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glow_lichen/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glow_lichen/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> glowLichenWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "glow_lichen/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> graniteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> graniteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> graniteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> graniteWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "granite_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grassBlockSnowy() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "grass_block/snowy"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grayWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "gray_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> greenWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "green_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grindstoneFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "grindstone/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> grindstoneFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "grindstone/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> hangingRootsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "hanging_roots/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> hayBlockAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "hay_block/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> heavyCoreWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "heavy_core/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> heavyWeightedPressurePlatePower() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "heavy_weighted_pressure_plate/power"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> hopperEnabled() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "hopper/enabled"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> hopperFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "hopper/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "horn_coral/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "horn_coral_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWallFanFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "horn_coral_wall_fan/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> hornCoralWallFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "horn_coral_wall_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> iceCrystalFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "ice_crystal_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> iceCrystalWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "ice_crystal_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> icicleAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "icicle_attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> icicleThickness() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "icicle_thickness"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> icicleVerticalDirection() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "icicle_vertical_direction"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> icicleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "icicle_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> infestedDeepslateAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "infested_deepslate/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_bars/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_bars/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_bars/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_bars/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironBarsWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_bars/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironChainAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chain/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironChainWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "chain/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ironTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "iron_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jackOLanternFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jack_o_lantern/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jigsawOrientation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jigsaw/orientation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jukeboxHasRecord() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jukebox/has_record"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jukeboxPlaylistMode() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jukebox_playlist_mode"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_button/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_button/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_button/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_fence/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_fence/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_fence/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_fence/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_fence/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGateFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_fence_gate/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGateInWall() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_fence_gate/in_wall"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_fence_gate/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleFenceGatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_fence_gate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_hanging_sign/attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_hanging_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_leaves/distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_leaves/persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_leaves/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> junglePressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_pressure_plate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSaplingStage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_sapling/stage"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_shelf_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_shelf_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfSideChain() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_shelf_side_chain"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleShelfWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_shelf_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallHangingSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_wall_hanging_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_wall_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_wall_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWallSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_wall_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> jungleWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "jungle_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> kelpAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "kelp/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ladderFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "ladder/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ladderWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "ladder/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lanternHanging() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lantern/hanging"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lanternWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lantern/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> largeAmethystBudFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "large_amethyst_bud/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> largeAmethystBudWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "large_amethyst_bud/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> largeFernHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "large_fern/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lavaFalling() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lava/falling"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lavaLevel() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lava/level"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> leafLitterFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "leaf_litter_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> leafLitterSegmentAmount() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "leaf_litter_segment_amount"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lecternFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lectern/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lecternHasBook() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lectern/has_book"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lecternPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lectern/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> leverFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lever/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> leverFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lever/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> leverPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lever/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightLevel() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light/level"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightBlueWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_blue_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightGrayWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_gray_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightWeightedPressurePlatePower() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "light_weighted_pressure_plate/power"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightningRodFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lightning_rod/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightningRodPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lightning_rod/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lightningRodWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lightning_rod/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> lilacHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lilac/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> limeWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "lime_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> loomFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "loom/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> magentaWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "magenta_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_button/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_button/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_button/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_fence/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_fence/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_fence/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_fence/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_fence/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGateFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_fence_gate/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGateInWall() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_fence_gate/in_wall"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_fence_gate/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveFenceGatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_fence_gate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_hanging_sign/attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_hanging_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_leaves/distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_leaves/persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_leaves/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_pressure_plate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_propagule/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleHanging() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_propagule/hanging"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleStage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_propagule/stage"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangrovePropaguleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_propagule/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveRootsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_roots/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_shelf_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_shelf_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfSideChain() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_shelf_side_chain"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveShelfWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_shelf_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallHangingSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_wall_hanging_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_wall_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_wall_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWallSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_wall_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mangroveWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mangrove_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mediumAmethystBudFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "medium_amethyst_bud/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mediumAmethystBudWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "medium_amethyst_bud/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> melonStemAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "melon_stem/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyCobblestoneWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_cobblestone_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mossyStoneBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mossy_stone_brick_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> movingPistonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "moving_piston/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> movingPistonType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "moving_piston/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mud_brick_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mud_brick_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mud_brick_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mud_brick_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mud_brick_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mud_brick_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mud_brick_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mud_brick_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mud_brick_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mud_brick_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mud_brick_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mudBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mud_brick_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> muddyMangroveRootsAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "muddy_mangrove_roots/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemDown() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mushroom_stem/down"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mushroom_stem/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mushroom_stem/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mushroom_stem/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mushroom_stem/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> mushroomStemWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mushroom_stem/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> myceliumSnowy() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "mycelium/snowy"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_fence/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_fence/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_fence/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_fence/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_fence/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_brick_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherPortalAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_portal/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> netherWartAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "nether_wart/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> noteBlockInstrument() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "note_block/instrument"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> noteBlockNote() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "note_block/note"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> noteBlockPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "note_block/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_button/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_button/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_button/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_fence/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_fence/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_fence/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_fence/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_fence/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGateFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_fence_gate/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGateInWall() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_fence_gate/in_wall"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_fence_gate/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakFenceGatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_fence_gate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_hanging_sign/attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_hanging_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_leaves/distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_leaves/persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_leaves/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakPressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_pressure_plate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakSaplingStage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_sapling/stage"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_shelf_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_shelf_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfSideChain() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_shelf_side_chain"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakShelfWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_shelf_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallHangingSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_wall_hanging_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_wall_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_wall_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakWallSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_wall_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oakWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oak_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> observerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "observer/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> observerPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "observer/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> ochreFroglightAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "ochre_froglight/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_poplar_leaves_distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_poplar_leaves_persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangePoplarLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_poplar_leaves_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> orangeWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "orange_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBarsWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bars_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bulb/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperBulbPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_bulb/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChainAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chain_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChainWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chain_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chest_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chest_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperChestWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_chest_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueCopperGolemPose() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_golem_statue_copper_golem_pose"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_golem_statue_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGolemStatueWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_golem_statue_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperGrateWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_grate/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperLanternHanging() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_lantern_hanging"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperLanternWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_lantern_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCopperTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_copper_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_cut_copper_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_cut_copper_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_cut_copper_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_cut_copper_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_cut_copper_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedCutCopperStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_cut_copper_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_lightning_rod_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_lightning_rod_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> oxidizedLightningRodWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "oxidized_lightning_rod_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall_up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> packedIceBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "packed_ice_brick_wall_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleHangingMossTip() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_hanging_moss_tip"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetBottom() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet_bottom"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleMossCarpetWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_moss_carpet_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_button_face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_button_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_button_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door_hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door_open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_door_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGateFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_gate_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGateInWall() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_gate_in_wall"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_gate_open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakFenceGatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_fence_gate_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakHangingSignAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_hanging_sign_attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakHangingSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_hanging_sign_rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_hanging_sign_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_leaves_distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_leaves_persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_leaves_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_log_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakPressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_pressure_plate_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSaplingStage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_sapling_stage"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_shelf_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_shelf_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfSideChain() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_shelf_side_chain"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakShelfWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_shelf_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_sign_rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_sign_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor_open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_trapdoor_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallHangingSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wall_hanging_sign_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wall_hanging_sign_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wall_sign_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWallSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wall_sign_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> paleOakWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pale_oak_wood_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pearlescentFroglightAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pearlescent_froglight/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> peonyHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "peony/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> petrifiedOakSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "petrified_oak_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> petrifiedOakSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "petrified_oak_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> piglinHeadPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "piglin_head/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> piglinHeadRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "piglin_head/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> piglinWallHeadFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "piglin_wall_head/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> piglinWallHeadPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "piglin_wall_head/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkPetalsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_petals/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkPetalsFlowerAmount() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_petals/flower_amount"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pinkWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pink_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pistonExtended() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "piston/extended"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pistonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "piston/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pistonHeadFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "piston_head/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pistonHeadShort() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "piston_head/short"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pistonHeadType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "piston_head/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherCropAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pitcher_crop/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherCropHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pitcher_crop/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pitcherPlantHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pitcher_plant/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> playerHeadPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "player_head/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> playerHeadRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "player_head/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> playerWallHeadFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "player_wall_head/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> playerWallHeadPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "player_wall_head/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> podzolSnowy() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "podzol/snowy"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pointedDripstoneThickness() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pointed_dripstone/thickness"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pointedDripstoneVerticalDirection() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pointed_dripstone/vertical_direction"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pointedDripstoneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pointed_dripstone/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_andesite_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_andesite_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_andesite_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_andesite_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_andesite_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedAndesiteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_andesite_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBasaltAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_basalt/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_brick_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_brick_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_brick_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_brick_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_brick_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_brick_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_brick_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_brick_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_brick_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_brick_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_brick_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_brick_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_button/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_button/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_button/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstonePressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_pressure_plate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedBlackstoneWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_blackstone_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall_up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_brick_wall_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall_up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCalciteWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_calcite_wall_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall_up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedCinnabarWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_cinnabar_wall_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_deepslate_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_deepslate_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_deepslate_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_deepslate_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_deepslate_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_deepslate_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_deepslate_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_deepslate_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_deepslate_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_deepslate_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_deepslate_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDeepslateWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_deepslate_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_diorite_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_diorite_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_diorite_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_diorite_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_diorite_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedDioriteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_diorite_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_granite_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_granite_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_granite_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_granite_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_granite_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedGraniteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_granite_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall_up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedSulfurWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_sulfur_wall_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_tuff_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_tuff_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_tuff_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_tuff_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_tuff_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_tuff_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_tuff_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_tuff_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_tuff_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_tuff_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_tuff_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> polishedTuffWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "polished_tuff_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_button_face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_button_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_button_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door_hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door_open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_door_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_gate_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateInWall() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_gate_in_wall"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_gate_open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarFenceGatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_fence_gate_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_hanging_sign_attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_hanging_sign_rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_hanging_sign_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_log_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarPressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_pressure_plate_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSaplingStage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_sapling_stage"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_shelf_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_shelf_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfSideChain() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_shelf_side_chain"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarShelfWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_shelf_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_sign_rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_sign_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor_open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_trapdoor_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallHangingSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wall_hanging_sign_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wall_hanging_sign_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wall_sign_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWallSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wall_sign_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poplarWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "poplar_wood_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> potatoesAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "potatoes/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> potentSulfurPotentSulfurState() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "potent_sulfur_potent_sulfur_state"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> powderSnowCauldronLevel() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "powder_snow_cauldron/level"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "powered_rail/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "powered_rail/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> poweredRailWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "powered_rail/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_brick_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_brick_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_brick_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_brick_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_brick_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_brick_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> prismarineWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "prismarine_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> pumpkinStemAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "pumpkin_stem/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpleWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purple_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpurPillarAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purpur_pillar/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpurSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purpur_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpurSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purpur_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purpur_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purpur_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purpur_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> purpurStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "purpur_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> quartzPillarAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "quartz_pillar/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> quartzSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "quartz_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> quartzSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "quartz_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "quartz_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "quartz_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "quartz_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> quartzStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "quartz_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> railShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "rail/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> railWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "rail/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockDown() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_mushroom_block/down"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_mushroom_block/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_mushroom_block/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_mushroom_block/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_mushroom_block/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redMushroomBlockWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_mushroom_block/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redNetherBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_nether_brick_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_poplar_leaves_distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_poplar_leaves_persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redPoplarLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_poplar_leaves_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redSandstoneWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_sandstone_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "red_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneLampLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "redstone_lamp/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneOreLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "redstone_ore/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneTorchLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "redstone_torch/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWallTorchFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "redstone_wall_torch/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWallTorchLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "redstone_wall_torch/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "redstone_wire/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "redstone_wire/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWirePower() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "redstone_wire/power"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "redstone_wire/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> redstoneWireWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "redstone_wire/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterDelay() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "repeater/delay"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "repeater/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterLocked() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "repeater/locked"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> repeaterPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "repeater/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> repeatingCommandBlockConditional() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "repeating_command_block/conditional"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> repeatingCommandBlockFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "repeating_command_block/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall_up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_brick_wall_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpDown() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump_down"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump_up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> resinClumpWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "resin_clump_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> respawnAnchorCharges() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "respawn_anchor/charges"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> roseBushHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "rose_bush/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sandstoneWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sandstone_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> scaffoldingBottom() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "scaffolding/bottom"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> scaffoldingDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "scaffolding/distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> scaffoldingWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "scaffolding/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkCatalystBloom() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_catalyst/bloom"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorPower() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_sensor/power"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorSculkSensorPhase() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_sensor/sculk_sensor_phase"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkSensorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_sensor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkShriekerCanSummon() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_shrieker/can_summon"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkShriekerShrieking() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_shrieker/shrieking"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkShriekerWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_shrieker/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinDown() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_vein/down"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_vein/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_vein/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_vein/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_vein/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_vein/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sculkVeinWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sculk_vein/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> seaPicklePickles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sea_pickle/pickles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> seaPickleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sea_pickle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> shelfMushroomAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "shelf_mushroom_age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> shelfMushroomFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "shelf_mushroom_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> shulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonSkullPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "skeleton_skull/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonSkullRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "skeleton_skull/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonWallSkullFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "skeleton_wall_skull/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> skeletonWallSkullPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "skeleton_wall_skull/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smallAmethystBudFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "small_amethyst_bud/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smallAmethystBudWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "small_amethyst_bud/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smallDripleafFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "small_dripleaf/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smallDripleafHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "small_dripleaf/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smallDripleafWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "small_dripleaf/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smokerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smoker/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smokerLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smoker/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_quartz_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_quartz_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_quartz_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_quartz_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_quartz_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothQuartzStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_quartz_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_red_sandstone_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_red_sandstone_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_red_sandstone_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_red_sandstone_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_red_sandstone_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothRedSandstoneStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_red_sandstone_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_sandstone_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_sandstone_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_sandstone_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_sandstone_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_sandstone_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothSandstoneStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_sandstone_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothStoneSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_stone_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> smoothStoneSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "smooth_stone_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snifferEggHatch() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sniffer_egg/hatch"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snowLayers() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow/layers"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall_up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> snowBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "snow_brick_wall_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "soul_campfire/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "soul_campfire/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireSignalFire() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "soul_campfire/signal_fire"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> soulCampfireWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "soul_campfire/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> soulLanternHanging() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "soul_lantern/hanging"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> soulLanternWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "soul_lantern/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> soulWallTorchFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "soul_wall_torch/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_button/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_button/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_button/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_fence/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_fence/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_fence/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_fence/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_fence/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGateFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_fence_gate/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGateInWall() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_fence_gate/in_wall"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_fence_gate/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceFenceGatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_fence_gate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_hanging_sign/attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_hanging_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_leaves/distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_leaves/persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_leaves/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sprucePressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_pressure_plate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSaplingStage() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_sapling/stage"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_shelf_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_shelf_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfSideChain() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_shelf_side_chain"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceShelfWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_shelf_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallHangingSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_wall_hanging_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_wall_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_wall_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWallSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_wall_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> spruceWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "spruce_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stickyPistonExtended() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sticky_piston/extended"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stickyPistonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sticky_piston/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_brick_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_button/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_button/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_button/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stonePressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_pressure_plate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stoneStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stone_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> stonecutterFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stonecutter/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "straw_bed_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "straw_bed_occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strawBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "straw_bed_part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedAcaciaLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_acacia_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedAcaciaWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_acacia_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBambooBlockAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_bamboo_block/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBirchLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_birch_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedBirchWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_birch_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCherryLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_cherry_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCherryWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_cherry_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCrimsonHyphaeAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_crimson_hyphae/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedCrimsonStemAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_crimson_stem/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedDarkOakLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_dark_oak_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedDarkOakWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_dark_oak_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedJungleLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_jungle_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedJungleWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_jungle_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedMangroveLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_mangrove_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedMangroveWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_mangrove_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedOakLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_oak_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedOakWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_oak_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPaleOakLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_pale_oak_log_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPaleOakWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_pale_oak_wood_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPoplarLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_poplar_log_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedPoplarWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_poplar_wood_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceLogAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_spruce_log/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedSpruceWoodAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_spruce_wood/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedHyphaeAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_warped_hyphae/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> strippedWarpedStemAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "stripped_warped_stem/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> structureBlockMode() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "structure_block/mode"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sugarCaneAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sugar_cane/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall_up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_brick_wall_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeThickness() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_spike_thickness"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeVerticalDirection() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_spike_vertical_direction"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurSpikeWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_spike_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall_up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sulfurWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sulfur_wall_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sunflowerHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sunflower/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> suspiciousGravelDusted() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "suspicious_gravel/dusted"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> suspiciousSandDusted() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "suspicious_sand/dusted"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> sweetBerryBushAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "sweet_berry_bush/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tallGrassHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tall_grass/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tallSeagrassHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tall_seagrass/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> targetPower() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "target/power"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> testBlockMode() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "test_block_mode"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tntUnstable() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tnt/unstable"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> torchflowerCropAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "torchflower_crop/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "trapped_chest/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "trapped_chest/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> trappedChestWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "trapped_chest/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> trialSpawnerOminous() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "trial_spawner/ominous"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> trialSpawnerTrialSpawnerState() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "trial_spawner/trial_spawner_state"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tripwire/attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireDisarmed() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tripwire/disarmed"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tripwire/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tripwire/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tripwirePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tripwire/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tripwire/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tripwire/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireHookAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tripwire_hook/attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireHookFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tripwire_hook/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tripwireHookPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tripwire_hook/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tube_coral/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tube_coral_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWallFanFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tube_coral_wall_fan/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tubeCoralWallFanWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tube_coral_wall_fan/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_brick_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_brick_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_brick_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_brick_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_brick_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_brick_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_brick_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_brick_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_brick_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_brick_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_brick_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffBrickWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_brick_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_wall/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_wall/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_wall/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_wall/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_wall/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> tuffWallWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "tuff_wall/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> turtleEggEggs() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "turtle_egg/eggs"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> turtleEggHatch() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "turtle_egg/hatch"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> twistingVinesAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "twisting_vines/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> vaultFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "vault/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> vaultOminous() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "vault/ominous"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> vaultVaultState() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "vault/vault_state"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> verdantFroglightAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "verdant_froglight/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> vineEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "vine/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> vineNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "vine/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> vineSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "vine/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> vineUp() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "vine/up"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> vineWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "vine/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> wallTorchFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wall_torch/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedButtonFace() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_button/face"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedButtonFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_button/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedButtonPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_button/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_fence/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_fence/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_fence/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_fence/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_fence/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGateFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_fence_gate/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGateInWall() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_fence_gate/in_wall"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_fence_gate/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedFenceGatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_fence_gate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignAttached() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_hanging_sign/attached"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_hanging_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedHyphaeAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_hyphae/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedPressurePlatePowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_pressure_plate/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_shelf_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_shelf_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfSideChain() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_shelf_side_chain"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedShelfWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_shelf_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSignRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_sign/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedStemAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_stem/axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallHangingSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_wall_hanging_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallHangingSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_wall_hanging_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallSignFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_wall_sign/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> warpedWallSignWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "warped_wall_sign/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waterFalling() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "water/falling"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waterLevel() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "water/level"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waterCauldronLevel() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "water_cauldron/level"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBarsWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bars_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bulb/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperBulbPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_bulb/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChainAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chain_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChainWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chain_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chest_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chest_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperChestWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_chest_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueCopperGolemPose() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_golem_statue_copper_golem_pose"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_golem_statue_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGolemStatueWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_golem_statue_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperGrateWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_grate/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperLanternHanging() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_lantern_hanging"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperLanternWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_lantern_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCopperTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_copper_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_cut_copper_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_cut_copper_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_cut_copper_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_cut_copper_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_cut_copper_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedCutCopperStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_cut_copper_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBarsWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bars_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bulb/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperBulbPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_bulb/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChainAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chain_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChainWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chain_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chest_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chest_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperChestWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_chest_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueCopperGolemPose() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_golem_statue_copper_golem_pose"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_golem_statue_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGolemStatueWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_golem_statue_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperGrateWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_grate/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperLanternHanging() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_lantern_hanging"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperLanternWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_lantern_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCopperTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_copper_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_cut_copper_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_cut_copper_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_cut_copper_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_cut_copper_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_cut_copper_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedCutCopperStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_cut_copper_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_lightning_rod_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_lightning_rod_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedExposedLightningRodWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_exposed_lightning_rod_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_lightning_rod_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_lightning_rod_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedLightningRodWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_lightning_rod_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBarsWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bars_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bulb/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperBulbPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_bulb/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChainAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chain_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChainWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chain_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chest_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chest_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperChestWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_chest_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueCopperGolemPose() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_golem_statue_copper_golem_pose"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_golem_statue_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGolemStatueWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_golem_statue_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperGrateWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_grate/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperLanternHanging() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_lantern_hanging"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperLanternWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_lantern_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCopperTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_copper_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_cut_copper_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_cut_copper_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_cut_copper_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_cut_copper_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_cut_copper_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedCutCopperStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_cut_copper_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_lightning_rod_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_lightning_rod_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedOxidizedLightningRodWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_oxidized_lightning_rod_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBarsWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bars_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bulb/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperBulbPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_bulb/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChainAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chain_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChainWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chain_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chest_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chest_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperChestWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_chest_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueCopperGolemPose() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_golem_statue_copper_golem_pose"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_golem_statue_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGolemStatueWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_golem_statue_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperGrateWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_grate/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperLanternHanging() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_lantern_hanging"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperLanternWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_lantern_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCopperTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_copper_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_cut_copper_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_cut_copper_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_cut_copper_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_cut_copper_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_cut_copper_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredCutCopperStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_cut_copper_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_lightning_rod_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_lightning_rod_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> waxedWeatheredLightningRodWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "waxed_weathered_lightning_rod_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars_east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars_north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars_south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBarsWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bars_west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bulb/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperBulbPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_bulb/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChainAxis() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chain_axis"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChainWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chain_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chest_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chest_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperChestWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_chest_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_door/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_door/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorHinge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_door/hinge"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_door/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperDoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_door/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueCopperGolemPose() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_golem_statue_copper_golem_pose"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_golem_statue_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGolemStatueWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_golem_statue_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperGrateWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_grate/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperLanternHanging() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_lantern_hanging"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperLanternWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_lantern_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_trapdoor/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_trapdoor/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_trapdoor/open"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_trapdoor/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCopperTrapdoorWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_copper_trapdoor/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_cut_copper_slab/type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_cut_copper_slab/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_cut_copper_stairs/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_cut_copper_stairs/half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_cut_copper_stairs/shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredCutCopperStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_cut_copper_stairs/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_lightning_rod_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_lightning_rod_powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weatheredLightningRodWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weathered_lightning_rod_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> weepingVinesAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "weeping_vines/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> wheatAge() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wheat/age"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> whiteWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "white_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> wildflowersFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wildflowers_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> wildflowersFlowerAmount() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wildflowers_flower_amount"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonSkullPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wither_skeleton_skull/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonSkullRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wither_skeleton_skull/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonWallSkullFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wither_skeleton_wall_skull/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> witherSkeletonWallSkullPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "wither_skeleton_wall_skull/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBannerRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_banner/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBedFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_bed/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBedOccupied() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_bed/occupied"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowBedPart() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_bed/part"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleCandles() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_candle/candles"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_candle/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_candle/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowCandleCakeLit() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_candle_cake/lit"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowConcreteStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_concrete_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowGlazedTerracottaFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_glazed_terracotta/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesDistance() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_poplar_leaves_distance"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesPersistent() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_poplar_leaves_persistent"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowPoplarLeavesWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_poplar_leaves_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowShulkerBoxFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_shulker_box/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneEast() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_stained_glass_pane/east"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneNorth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_stained_glass_pane/north"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneSouth() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_stained_glass_pane/south"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_stained_glass_pane/waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowStainedGlassPaneWest() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_stained_glass_pane/west"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWallBannerFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wall_banner/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolSlabType() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_slab_type"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolSlabWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_slab_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_stairs_facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsHalf() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_stairs_half"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsShape() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_stairs_shape"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> yellowWoolStairsWaterlogged() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "yellow_wool_stairs_waterlogged"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "zombie_head/powered"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> zombieHeadRotation() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "zombie_head/rotation"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadFacing() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "zombie_wall_head/facing"));
    }

    default @NotNull Feature.Identity<DataBase.Constrained<?>> zombieWallHeadPowered() {
        return Feature.Identity.unbound(Feature.Type.data(), Location.of("minecraft", "zombie_wall_head/powered"));
    }

}
