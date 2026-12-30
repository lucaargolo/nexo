package dev.lucaargolo.nexo.api.platform.minecraft.feature.sound;

import dev.lucaargolo.nexo.api.feature.sound.SoundBase;
import org.jetbrains.annotations.ApiStatus;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MinecraftSounds {

    default @NotNull Feature.Identity<SoundBase> ambientBasaltDeltasAdditions() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_basalt_deltas_additions"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientBasaltDeltasLoop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_basalt_deltas_loop"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientBasaltDeltasMood() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_basalt_deltas_mood"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientCave() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_cave"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientCrimsonForestAdditions() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_crimson_forest_additions"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientCrimsonForestLoop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_crimson_forest_loop"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientCrimsonForestMood() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_crimson_forest_mood"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientNetherWastesAdditions() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_nether_wastes_additions"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientNetherWastesLoop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_nether_wastes_loop"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientNetherWastesMood() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_nether_wastes_mood"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientSoulSandValleyAdditions() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_soul_sand_valley_additions"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientSoulSandValleyLoop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_soul_sand_valley_loop"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientSoulSandValleyMood() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_soul_sand_valley_mood"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientUnderwaterEnter() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_underwater_enter"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientUnderwaterExit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_underwater_exit"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_underwater_loop"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditions() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_underwater_loop_additions"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditionsRare() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_underwater_loop_additions_rare"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientUnderwaterLoopAdditionsUltraRare() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_underwater_loop_additions_ultra_rare"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientWarpedForestAdditions() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_warped_forest_additions"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientWarpedForestLoop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_warped_forest_loop"));
    }

    default @NotNull Feature.Identity<SoundBase> ambientWarpedForestMood() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ambient_warped_forest_mood"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAmethystBlockBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_amethyst_block_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAmethystBlockChime() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_amethyst_block_chime"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAmethystBlockFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_amethyst_block_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAmethystBlockHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_amethyst_block_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAmethystBlockPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_amethyst_block_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAmethystBlockResonate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_amethyst_block_resonate"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAmethystBlockStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_amethyst_block_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAmethystClusterBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_amethyst_cluster_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAmethystClusterFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_amethyst_cluster_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAmethystClusterHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_amethyst_cluster_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAmethystClusterPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_amethyst_cluster_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAmethystClusterStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_amethyst_cluster_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAncientDebrisBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ancient_debris_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAncientDebrisFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ancient_debris_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAncientDebrisHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ancient_debris_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAncientDebrisPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ancient_debris_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAncientDebrisStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ancient_debris_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAnvilBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_anvil_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAnvilDestroy() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_anvil_destroy"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAnvilFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_anvil_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAnvilHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_anvil_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAnvilLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_anvil_land"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAnvilPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_anvil_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAnvilStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_anvil_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAnvilUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_anvil_use"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAzaleaBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_azalea_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAzaleaFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_azalea_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAzaleaHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_azalea_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAzaleaPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_azalea_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAzaleaStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_azalea_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_azalea_leaves_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_azalea_leaves_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_azalea_leaves_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_azalea_leaves_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockAzaleaLeavesStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_azalea_leaves_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooSaplingBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_sapling_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooSaplingHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_sapling_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooSaplingPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_sapling_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodButtonClickOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_button_click_off"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodButtonClickOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_button_click_on"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodDoorClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_door_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_door_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodFenceGateClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_fence_gate_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_fence_gate_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_hanging_sign_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_hanging_sign_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_hanging_sign_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_hanging_sign_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodHangingSignStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_hanging_sign_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodPressurePlateClickOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_pressure_plate_click_off"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodPressurePlateClickOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_pressure_plate_click_on"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodTrapdoorClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_trapdoor_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBambooWoodTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bamboo_wood_trapdoor_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBarrelClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_barrel_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBarrelOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_barrel_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBasaltBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_basalt_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBasaltFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_basalt_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBasaltHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_basalt_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBasaltPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_basalt_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBasaltStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_basalt_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBeaconActivate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_beacon_activate"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBeaconAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_beacon_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBeaconDeactivate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_beacon_deactivate"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBeaconPowerSelect() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_beacon_power_select"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBeehiveDrip() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_beehive_drip"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBeehiveEnter() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_beehive_enter"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBeehiveExit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_beehive_exit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBeehiveShear() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_beehive_shear"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBeehiveWork() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_beehive_work"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBellResonate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bell_resonate"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBellUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bell_use"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBigDripleafBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_big_dripleaf_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBigDripleafFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_big_dripleaf_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBigDripleafHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_big_dripleaf_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBigDripleafPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_big_dripleaf_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBigDripleafStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_big_dripleaf_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBigDripleafTiltDown() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_big_dripleaf_tilt_down"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBigDripleafTiltUp() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_big_dripleaf_tilt_up"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBlastfurnaceFireCrackle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_blastfurnace_fire_crackle"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBlueIceBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_blue_ice_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBlueIceFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_blue_ice_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBlueIceHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_blue_ice_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBlueIcePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_blue_ice_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBlueIceStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_blue_ice_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBoneBlockBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bone_block_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBoneBlockFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bone_block_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBoneBlockHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bone_block_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBoneBlockPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bone_block_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBoneBlockStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bone_block_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBrewingStandBrew() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_brewing_stand_brew"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBrittleIceBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_brittle_ice_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBrittleIceCrack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_brittle_ice_crack"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBrittleIceFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_brittle_ice_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBrittleIceHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_brittle_ice_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBrittleIcePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_brittle_ice_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBrittleIceStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_brittle_ice_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBubbleColumnBubblePop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bubble_column_bubble_pop"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBubbleColumnUpwardsAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bubble_column_upwards_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBubbleColumnUpwardsInside() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bubble_column_upwards_inside"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBubbleColumnWhirlpoolAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bubble_column_whirlpool_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockBubbleColumnWhirlpoolInside() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_bubble_column_whirlpool_inside"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCactusFlowerBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cactus_flower_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCactusFlowerPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cactus_flower_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCakeAddCandle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cake_add_candle"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCalciteBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_calcite_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCalciteFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_calcite_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCalciteHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_calcite_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCalcitePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_calcite_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCalciteStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_calcite_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCampfireCrackle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_campfire_crackle"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCandleAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_candle_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCandleBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_candle_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCandleExtinguish() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_candle_extinguish"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCandleFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_candle_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCandleHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_candle_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCandlePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_candle_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCandleStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_candle_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCaveVinesBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cave_vines_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCaveVinesFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cave_vines_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCaveVinesHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cave_vines_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCaveVinesPickBerries() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cave_vines_pick_berries"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCaveVinesPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cave_vines_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCaveVinesStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cave_vines_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChainBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chain_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChainFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chain_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChainHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chain_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChainPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chain_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChainStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chain_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryLeavesBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_leaves_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryLeavesFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_leaves_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryLeavesHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_leaves_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryLeavesPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_leaves_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryLeavesStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_leaves_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherrySaplingBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_sapling_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherrySaplingFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_sapling_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherrySaplingHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_sapling_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherrySaplingPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_sapling_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherrySaplingStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_sapling_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodButtonClickOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_button_click_off"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodButtonClickOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_button_click_on"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodDoorClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_door_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_door_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodFenceGateClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_fence_gate_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_fence_gate_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_hanging_sign_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_hanging_sign_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_hanging_sign_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_hanging_sign_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodHangingSignStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_hanging_sign_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodPressurePlateClickOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_pressure_plate_click_off"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodPressurePlateClickOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_pressure_plate_click_on"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodTrapdoorClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_trapdoor_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCherryWoodTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cherry_wood_trapdoor_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChestClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chest_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChestLocked() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chest_locked"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChestOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chest_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_bookshelf_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_bookshelf_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_bookshelf_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfInsert() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_bookshelf_insert"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfInsertEnchanted() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_bookshelf_insert_enchanted"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfPickup() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_bookshelf_pickup"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfPickupEnchanted() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_bookshelf_pickup_enchanted"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_bookshelf_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledBookshelfStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_bookshelf_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledSoulshaleBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_soulshale_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledSoulshaleFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_soulshale_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledSoulshaleHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_soulshale_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledSoulshalePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_soulshale_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChiseledSoulshaleStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chiseled_soulshale_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChorusFlowerDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chorus_flower_death"));
    }

    default @NotNull Feature.Identity<SoundBase> blockChorusFlowerGrow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_chorus_flower_grow"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCinnabarBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cinnabar_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCinnabarFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cinnabar_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCinnabarHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cinnabar_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCinnabarPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cinnabar_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCinnabarStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cinnabar_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCobwebBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cobweb_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCobwebFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cobweb_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCobwebHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cobweb_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCobwebPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cobweb_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCobwebStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_cobweb_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockComparatorClick() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_comparator_click"));
    }

    default @NotNull Feature.Identity<SoundBase> blockComposterEmpty() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_composter_empty"));
    }

    default @NotNull Feature.Identity<SoundBase> blockComposterFill() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_composter_fill"));
    }

    default @NotNull Feature.Identity<SoundBase> blockComposterFillSuccess() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_composter_fill_success"));
    }

    default @NotNull Feature.Identity<SoundBase> blockComposterReady() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_composter_ready"));
    }

    default @NotNull Feature.Identity<SoundBase> blockConduitActivate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_conduit_activate"));
    }

    default @NotNull Feature.Identity<SoundBase> blockConduitAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_conduit_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockConduitAmbientShort() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_conduit_ambient_short"));
    }

    default @NotNull Feature.Identity<SoundBase> blockConduitAttackTarget() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_conduit_attack_target"));
    }

    default @NotNull Feature.Identity<SoundBase> blockConduitDeactivate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_conduit_deactivate"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperBulbBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_bulb_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperBulbFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_bulb_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperBulbHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_bulb_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperBulbPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_bulb_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperBulbStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_bulb_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperBulbTurnOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_bulb_turn_off"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperBulbTurnOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_bulb_turn_on"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperChestClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_chest_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperChestOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_chest_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperChestOxidizedClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_chest_oxidized_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperChestOxidizedOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_chest_oxidized_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperChestWeatheredClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_chest_weathered_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperChestWeatheredOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_chest_weathered_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperDoorClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_door_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_door_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_golem_statue_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_golem_statue_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_golem_statue_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperGolemStatuePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_golem_statue_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperGolemStatueStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_golem_statue_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperGrateBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_grate_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperGrateFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_grate_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperGrateHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_grate_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperGratePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_grate_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperGrateStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_grate_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperTrapdoorClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_trapdoor_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCopperTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_copper_trapdoor_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCoralBlockBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_coral_block_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCoralBlockFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_coral_block_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCoralBlockHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_coral_block_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCoralBlockPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_coral_block_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCoralBlockStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_coral_block_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCrafterCraft() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_crafter_craft"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCrafterFail() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_crafter_fail"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCreakingHeartBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_creaking_heart_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCreakingHeartFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_creaking_heart_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCreakingHeartHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_creaking_heart_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCreakingHeartHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_creaking_heart_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCreakingHeartIdle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_creaking_heart_idle"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCreakingHeartPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_creaking_heart_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCreakingHeartSpawn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_creaking_heart_spawn"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCreakingHeartStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_creaking_heart_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockCropBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_crop_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeadbushIdle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deadbush_idle"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDecoratedPotBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_decorated_pot_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDecoratedPotFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_decorated_pot_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDecoratedPotHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_decorated_pot_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDecoratedPotInsert() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_decorated_pot_insert"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDecoratedPotInsertFail() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_decorated_pot_insert_fail"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDecoratedPotPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_decorated_pot_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDecoratedPotShatter() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_decorated_pot_shatter"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDecoratedPotStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_decorated_pot_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslatePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateBricksBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_bricks_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateBricksFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_bricks_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateBricksHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_bricks_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateBricksPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_bricks_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateBricksStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_bricks_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateTilesBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_tiles_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateTilesFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_tiles_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateTilesHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_tiles_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateTilesPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_tiles_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDeepslateTilesStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_deepslate_tiles_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDispenserDispense() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dispenser_dispense"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDispenserFail() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dispenser_fail"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDispenserLaunch() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dispenser_launch"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDriedGhastAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dried_ghast_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDriedGhastAmbientWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dried_ghast_ambient_water"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDriedGhastBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dried_ghast_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDriedGhastFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dried_ghast_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDriedGhastPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dried_ghast_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDriedGhastPlaceInWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dried_ghast_place_in_water"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDriedGhastStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dried_ghast_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDriedGhastTransition() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dried_ghast_transition"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDripstoneBlockBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dripstone_block_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDripstoneBlockFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dripstone_block_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDripstoneBlockHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dripstone_block_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDripstoneBlockPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dripstone_block_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDripstoneBlockStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dripstone_block_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockDryGrassAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_dry_grass_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockEnchantmentTableUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_enchantment_table_use"));
    }

    default @NotNull Feature.Identity<SoundBase> blockEndGatewaySpawn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_end_gateway_spawn"));
    }

    default @NotNull Feature.Identity<SoundBase> blockEndPortalSpawn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_end_portal_spawn"));
    }

    default @NotNull Feature.Identity<SoundBase> blockEndPortalFrameFill() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_end_portal_frame_fill"));
    }

    default @NotNull Feature.Identity<SoundBase> blockEnderChestClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ender_chest_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockEnderChestOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ender_chest_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockEyeblossomClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_eyeblossom_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockEyeblossomCloseLong() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_eyeblossom_close_long"));
    }

    default @NotNull Feature.Identity<SoundBase> blockEyeblossomIdle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_eyeblossom_idle"));
    }

    default @NotNull Feature.Identity<SoundBase> blockEyeblossomOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_eyeblossom_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockEyeblossomOpenLong() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_eyeblossom_open_long"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFenceGateClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_fence_gate_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_fence_gate_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFireAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_fire_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFireExtinguish() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_fire_extinguish"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFireflyBushIdle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_firefly_bush_idle"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_flowering_azalea_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_flowering_azalea_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_flowering_azalea_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_flowering_azalea_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFloweringAzaleaStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_flowering_azalea_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFroglightBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_froglight_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFroglightFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_froglight_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFroglightHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_froglight_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFroglightPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_froglight_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFroglightStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_froglight_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFrogspawnBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_frogspawn_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFrogspawnFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_frogspawn_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFrogspawnHatch() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_frogspawn_hatch"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFrogspawnHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_frogspawn_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFrogspawnPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_frogspawn_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFrogspawnStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_frogspawn_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFrostedIceBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_frosted_ice_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFrostedIceFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_frosted_ice_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFrostedIceHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_frosted_ice_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFrostedIcePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_frosted_ice_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFrostedIceStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_frosted_ice_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFungusBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_fungus_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFungusFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_fungus_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFungusHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_fungus_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFungusPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_fungus_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFungusStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_fungus_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockFurnaceFireCrackle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_furnace_fire_crackle"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_gilded_blackstone_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_gilded_blackstone_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_gilded_blackstone_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGildedBlackstonePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_gilded_blackstone_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGildedBlackstoneStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_gilded_blackstone_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGlassBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_glass_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGlassFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_glass_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGlassHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_glass_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGlassPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_glass_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGlassStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_glass_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGrassBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_grass_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGrassFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_grass_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGrassHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_grass_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGrassPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_grass_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGrassStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_grass_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGravelBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_gravel_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGravelFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_gravel_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGravelHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_gravel_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGravelPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_gravel_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGravelStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_gravel_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGrindstoneUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_grindstone_use"));
    }

    default @NotNull Feature.Identity<SoundBase> blockGrowingPlantCrop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_growing_plant_crop"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHangingRootsBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_hanging_roots_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHangingRootsFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_hanging_roots_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHangingRootsHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_hanging_roots_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHangingRootsPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_hanging_roots_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHangingRootsStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_hanging_roots_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHangingSignBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_hanging_sign_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHangingSignFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_hanging_sign_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHangingSignHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_hanging_sign_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHangingSignPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_hanging_sign_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHangingSignStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_hanging_sign_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHangingSignWaxedInteractFail() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_hanging_sign_waxed_interact_fail"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHeavyCoreBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_heavy_core_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHeavyCoreFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_heavy_core_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHeavyCoreHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_heavy_core_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHeavyCorePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_heavy_core_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHeavyCoreStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_heavy_core_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHoneyBlockBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_honey_block_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHoneyBlockFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_honey_block_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHoneyBlockHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_honey_block_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHoneyBlockPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_honey_block_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHoneyBlockSlide() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_honey_block_slide"));
    }

    default @NotNull Feature.Identity<SoundBase> blockHoneyBlockStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_honey_block_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIceAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ice_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIceBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ice_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIceFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ice_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIceHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ice_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIcePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ice_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIceStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ice_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIceCrystalAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ice_crystal_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIceCrystalBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ice_crystal_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIceCrystalFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ice_crystal_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIceCrystalHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ice_crystal_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIceCrystalPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ice_crystal_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIceCrystalStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ice_crystal_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIcicleBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_icicle_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIcicleFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_icicle_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIcicleHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_icicle_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIcicleLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_icicle_land"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIciclePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_icicle_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIcicleStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_icicle_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIronBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_iron_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIronFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_iron_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIronHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_iron_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIronPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_iron_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIronStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_iron_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIronDoorClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_iron_door_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIronDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_iron_door_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIronTrapdoorClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_iron_trapdoor_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockIronTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_iron_trapdoor_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLadderBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ladder_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLadderFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ladder_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLadderHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ladder_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLadderPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ladder_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLadderStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_ladder_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLanternBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lantern_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLanternFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lantern_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLanternHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lantern_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLanternPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lantern_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLanternStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lantern_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLargeAmethystBudBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_large_amethyst_bud_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLargeAmethystBudPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_large_amethyst_bud_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLavaAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lava_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLavaExtinguish() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lava_extinguish"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLavaPop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lava_pop"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLeafLitterBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_leaf_litter_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLeafLitterFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_leaf_litter_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLeafLitterHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_leaf_litter_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLeafLitterPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_leaf_litter_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLeafLitterStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_leaf_litter_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLeverClick() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lever_click"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLilyPadPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lily_pad_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLodestoneBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lodestone_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLodestoneFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lodestone_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLodestoneHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lodestone_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLodestonePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lodestone_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockLodestoneStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_lodestone_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMangroveRootsBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mangrove_roots_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMangroveRootsFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mangrove_roots_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMangroveRootsHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mangrove_roots_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMangroveRootsPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mangrove_roots_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMangroveRootsStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mangrove_roots_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMediumAmethystBudBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_medium_amethyst_bud_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMediumAmethystBudPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_medium_amethyst_bud_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMetalBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_metal_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMetalFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_metal_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMetalHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_metal_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMetalPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_metal_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMetalStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_metal_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMetalPressurePlateClickOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_metal_pressure_plate_click_off"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMetalPressurePlateClickOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_metal_pressure_plate_click_on"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMossBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_moss_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMossFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_moss_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMossHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_moss_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMossPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_moss_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMossStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_moss_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMossCarpetBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_moss_carpet_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMossCarpetFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_moss_carpet_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMossCarpetHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_moss_carpet_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMossCarpetPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_moss_carpet_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMossCarpetStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_moss_carpet_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMudBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mud_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMudFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mud_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMudHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mud_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMudPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mud_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMudStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mud_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMudBricksBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mud_bricks_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMudBricksFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mud_bricks_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMudBricksHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mud_bricks_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMudBricksPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mud_bricks_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMudBricksStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_mud_bricks_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_muddy_mangrove_roots_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_muddy_mangrove_roots_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_muddy_mangrove_roots_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_muddy_mangrove_roots_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockMuddyMangroveRootsStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_muddy_mangrove_roots_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherBricksBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_bricks_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherBricksFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_bricks_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherBricksHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_bricks_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherBricksPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_bricks_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherBricksStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_bricks_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherGoldOreBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_gold_ore_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherGoldOreFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_gold_ore_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherGoldOreHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_gold_ore_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherGoldOrePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_gold_ore_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherGoldOreStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_gold_ore_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherOreBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_ore_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherOreFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_ore_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherOreHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_ore_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherOrePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_ore_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherOreStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_ore_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherSproutsBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_sprouts_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherSproutsFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_sprouts_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherSproutsHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_sprouts_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherSproutsPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_sprouts_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherSproutsStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_sprouts_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWartBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wart_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodButtonClickOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_button_click_off"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodButtonClickOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_button_click_on"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodDoorClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_door_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_door_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodFenceGateClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_fence_gate_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodFenceGateOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_fence_gate_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_hanging_sign_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_hanging_sign_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_hanging_sign_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_hanging_sign_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodHangingSignStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_hanging_sign_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodPressurePlateClickOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_pressure_plate_click_off"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodPressurePlateClickOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_pressure_plate_click_on"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodTrapdoorClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_trapdoor_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherWoodTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nether_wood_trapdoor_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetheriteBlockBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_netherite_block_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetheriteBlockFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_netherite_block_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetheriteBlockHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_netherite_block_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetheriteBlockPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_netherite_block_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetheriteBlockStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_netherite_block_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherrackBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_netherrack_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherrackFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_netherrack_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherrackHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_netherrack_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherrackPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_netherrack_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNetherrackStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_netherrack_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockBanjo() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_banjo"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockBasedrum() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_basedrum"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockBass() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_bass"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockBell() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_bell"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockBit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_bit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockChime() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_chime"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockCowBell() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_cow_bell"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockDidgeridoo() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_didgeridoo"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockFlute() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_flute"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockGuitar() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_guitar"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockHarp() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_harp"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockHat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_hat"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateCreeper() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_imitate_creeper"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateEnderDragon() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_imitate_ender_dragon"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockImitatePiglin() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_imitate_piglin"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateSkeleton() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_imitate_skeleton"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateWitherSkeleton() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_imitate_wither_skeleton"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockImitateZombie() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_imitate_zombie"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockIronXylophone() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_iron_xylophone"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockPling() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_pling"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockSnare() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_snare"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockTrumpet() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_trumpet"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockTrumpetExposed() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_trumpet_exposed"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockTrumpetOxidized() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_trumpet_oxidized"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockTrumpetWeathered() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_trumpet_weathered"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNoteBlockXylophone() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_note_block_xylophone"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNyliumBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nylium_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNyliumFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nylium_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNyliumHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nylium_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNyliumPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nylium_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockNyliumStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_nylium_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPackedIceBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_packed_ice_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPackedIceFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_packed_ice_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPackedIceHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_packed_ice_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPackedIcePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_packed_ice_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPackedIceStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_packed_ice_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPackedMudBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_packed_mud_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPackedMudFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_packed_mud_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPackedMudHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_packed_mud_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPackedMudPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_packed_mud_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPackedMudStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_packed_mud_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPaleHangingMossIdle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pale_hanging_moss_idle"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPinkPetalsBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pink_petals_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPinkPetalsFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pink_petals_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPinkPetalsHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pink_petals_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPinkPetalsPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pink_petals_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPinkPetalsStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pink_petals_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPistonContract() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_piston_contract"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPistonExtend() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_piston_extend"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPointedDripstoneBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pointed_dripstone_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripLava() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pointed_dripstone_drip_lava"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripLavaIntoCauldron() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pointed_dripstone_drip_lava_into_cauldron"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pointed_dripstone_drip_water"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPointedDripstoneDripWaterIntoCauldron() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pointed_dripstone_drip_water_into_cauldron"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPointedDripstoneFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pointed_dripstone_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPointedDripstoneHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pointed_dripstone_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPointedDripstoneLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pointed_dripstone_land"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPointedDripstonePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pointed_dripstone_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPointedDripstoneStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pointed_dripstone_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_polished_deepslate_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_polished_deepslate_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_polished_deepslate_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPolishedDeepslatePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_polished_deepslate_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPolishedDeepslateStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_polished_deepslate_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPolishedTuffBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_polished_tuff_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPolishedTuffFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_polished_tuff_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPolishedTuffHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_polished_tuff_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPolishedTuffPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_polished_tuff_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPolishedTuffStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_polished_tuff_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPoplarLeavesAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_poplar_leaves_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPoplarLeavesBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_poplar_leaves_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPoplarLeavesFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_poplar_leaves_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPoplarLeavesHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_poplar_leaves_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPoplarLeavesPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_poplar_leaves_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPoplarLeavesStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_poplar_leaves_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPortalAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_portal_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPortalTravel() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_portal_travel"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPortalTrigger() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_portal_trigger"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPotentSulfurBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_potent_sulfur_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPotentSulfurFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_potent_sulfur_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPotentSulfurGeyserContinuousEruption() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_potent_sulfur_geyser_continuous_eruption"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPotentSulfurGeyserContinuousEruptionActive() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_potent_sulfur_geyser_continuous_eruption_active"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPotentSulfurGeyserEruption() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_potent_sulfur_geyser_eruption"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPotentSulfurGeyserEruptionActive() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_potent_sulfur_geyser_eruption_active"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPotentSulfurHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_potent_sulfur_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPotentSulfurNoxiousGas() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_potent_sulfur_noxious_gas"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPotentSulfurPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_potent_sulfur_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPotentSulfurStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_potent_sulfur_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPowderSnowBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_powder_snow_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPowderSnowFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_powder_snow_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPowderSnowHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_powder_snow_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPowderSnowPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_powder_snow_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPowderSnowStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_powder_snow_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockPumpkinCarve() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_pumpkin_carve"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRedShrubBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_red_shrub_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRedShrubPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_red_shrub_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRedstoneTorchBurnout() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_redstone_torch_burnout"));
    }

    default @NotNull Feature.Identity<SoundBase> blockResinBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_resin_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockResinFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_resin_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockResinPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_resin_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockResinStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_resin_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockResinBricksBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_resin_bricks_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockResinBricksFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_resin_bricks_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockResinBricksHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_resin_bricks_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockResinBricksPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_resin_bricks_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockResinBricksStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_resin_bricks_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRespawnAnchorAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_respawn_anchor_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRespawnAnchorCharge() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_respawn_anchor_charge"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRespawnAnchorDeplete() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_respawn_anchor_deplete"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRespawnAnchorSetSpawn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_respawn_anchor_set_spawn"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRootedDirtBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_rooted_dirt_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRootedDirtFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_rooted_dirt_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRootedDirtHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_rooted_dirt_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRootedDirtPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_rooted_dirt_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRootedDirtStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_rooted_dirt_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRootsBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_roots_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRootsFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_roots_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRootsHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_roots_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRootsPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_roots_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockRootsStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_roots_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSandBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sand_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSandFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sand_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSandHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sand_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSandIdle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sand_idle"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSandPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sand_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSandStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sand_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockScaffoldingBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_scaffolding_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockScaffoldingFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_scaffolding_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockScaffoldingHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_scaffolding_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockScaffoldingPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_scaffolding_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockScaffoldingStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_scaffolding_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkCharge() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_charge"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkSpread() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_spread"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkCatalystBloom() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_catalyst_bloom"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkCatalystBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_catalyst_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkCatalystFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_catalyst_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkCatalystHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_catalyst_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkCatalystPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_catalyst_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkCatalystStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_catalyst_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkSensorBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_sensor_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkSensorClicking() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_sensor_clicking"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkSensorClickingStop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_sensor_clicking_stop"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkSensorFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_sensor_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkSensorHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_sensor_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkSensorPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_sensor_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkSensorStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_sensor_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkShriekerBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_shrieker_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkShriekerFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_shrieker_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkShriekerHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_shrieker_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkShriekerPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_shrieker_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkShriekerShriek() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_shrieker_shriek"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkShriekerStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_shrieker_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkVeinBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_vein_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkVeinFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_vein_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkVeinHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_vein_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkVeinPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_vein_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSculkVeinStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sculk_vein_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfActivate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_activate"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfDeactivate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_deactivate"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfMultiSwap() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_multi_swap"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfPlaceItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_place_item"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfSingleSwap() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_single_swap"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfTakeItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_take_item"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfMushroomBounce() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_mushroom_bounce"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfMushroomBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_mushroom_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfMushroomFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_mushroom_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfMushroomPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_mushroom_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShelfMushroomStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shelf_mushroom_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShroomlightBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shroomlight_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShroomlightFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shroomlight_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShroomlightHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shroomlight_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShroomlightPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shroomlight_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShroomlightStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shroomlight_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShulkerBoxClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shulker_box_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockShulkerBoxOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_shulker_box_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSignWaxedInteractFail() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sign_waxed_interact_fail"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSlimeBlockBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_slime_block_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSlimeBlockFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_slime_block_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSlimeBlockHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_slime_block_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSlimeBlockPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_slime_block_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSlimeBlockStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_slime_block_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSmallAmethystBudBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_small_amethyst_bud_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSmallAmethystBudPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_small_amethyst_bud_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSmallDripleafBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_small_dripleaf_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSmallDripleafFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_small_dripleaf_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSmallDripleafHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_small_dripleaf_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSmallDripleafPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_small_dripleaf_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSmallDripleafStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_small_dripleaf_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSmithingTableUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_smithing_table_use"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSmokerSmoke() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_smoker_smoke"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSnifferEggCrack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sniffer_egg_crack"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSnifferEggHatch() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sniffer_egg_hatch"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSnifferEggPlop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sniffer_egg_plop"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSnowBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_snow_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSnowFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_snow_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSnowHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_snow_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSnowPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_snow_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSnowStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_snow_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSoulSandBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_soul_sand_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSoulSandFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_soul_sand_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSoulSandHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_soul_sand_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSoulSandPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_soul_sand_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSoulSandStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_soul_sand_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSoulSoilBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_soul_soil_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSoulSoilFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_soul_soil_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSoulSoilHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_soul_soil_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSoulSoilPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_soul_soil_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSoulSoilStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_soul_soil_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSpawnerBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_spawner_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSpawnerFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_spawner_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSpawnerHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_spawner_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSpawnerPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_spawner_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSpawnerStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_spawner_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSpongeAbsorb() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sponge_absorb"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSpongeBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sponge_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSpongeFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sponge_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSpongeHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sponge_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSpongePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sponge_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSpongeStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sponge_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSporeBlossomBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_spore_blossom_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSporeBlossomFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_spore_blossom_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSporeBlossomHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_spore_blossom_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSporeBlossomPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_spore_blossom_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSporeBlossomStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_spore_blossom_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStemBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stem_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStemFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stem_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStemHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stem_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStemPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stem_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStemStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stem_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStoneBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stone_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStoneFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stone_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStoneHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stone_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStonePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stone_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStoneStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stone_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStoneButtonClickOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stone_button_click_off"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStoneButtonClickOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stone_button_click_on"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStonePressurePlateClickOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stone_pressure_plate_click_off"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStonePressurePlateClickOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_stone_pressure_plate_click_on"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStrawBedBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_straw_bed_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStrawBedBreakLeave() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_straw_bed_break_leave"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStrawBedFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_straw_bed_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStrawBedHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_straw_bed_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStrawBedPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_straw_bed_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockStrawBedStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_straw_bed_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSulfurBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sulfur_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSulfurFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sulfur_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSulfurHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sulfur_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSulfurPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sulfur_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSulfurStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sulfur_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSulfurSpikeBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sulfur_spike_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSulfurSpikeFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sulfur_spike_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSulfurSpikeHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sulfur_spike_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSulfurSpikeLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sulfur_spike_land"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSulfurSpikePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sulfur_spike_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSulfurSpikeStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sulfur_spike_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_suspicious_gravel_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_suspicious_gravel_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_suspicious_gravel_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_suspicious_gravel_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSuspiciousGravelStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_suspicious_gravel_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSuspiciousSandBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_suspicious_sand_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSuspiciousSandFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_suspicious_sand_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSuspiciousSandHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_suspicious_sand_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSuspiciousSandPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_suspicious_sand_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSuspiciousSandStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_suspicious_sand_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSweetBerryBushBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sweet_berry_bush_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSweetBerryBushPickBerries() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sweet_berry_bush_pick_berries"));
    }

    default @NotNull Feature.Identity<SoundBase> blockSweetBerryBushPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_sweet_berry_bush_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAboutToSpawnItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_about_to_spawn_item"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerAmbientOminous() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_ambient_ominous"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerCloseShutter() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_close_shutter"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerDetectPlayer() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_detect_player"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerEjectItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_eject_item"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerOminousActivate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_ominous_activate"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerOpenShutter() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_open_shutter"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerSpawnItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_spawn_item"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerSpawnItemBegin() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_spawn_item_begin"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerSpawnMob() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_spawn_mob"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTrialSpawnerStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_trial_spawner_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTripwireAttach() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tripwire_attach"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTripwireClickOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tripwire_click_off"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTripwireClickOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tripwire_click_on"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTripwireDetach() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tripwire_detach"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTuffBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tuff_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTuffFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tuff_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTuffHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tuff_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTuffPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tuff_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTuffStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tuff_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTuffBricksBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tuff_bricks_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTuffBricksFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tuff_bricks_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTuffBricksHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tuff_bricks_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTuffBricksPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tuff_bricks_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockTuffBricksStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_tuff_bricks_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultActivate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_activate"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultCloseShutter() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_close_shutter"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultDeactivate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_deactivate"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultEjectItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_eject_item"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultInsertItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_insert_item"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultInsertItemFail() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_insert_item_fail"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultOpenShutter() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_open_shutter"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultRejectRewardedPlayer() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_reject_rewarded_player"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVaultStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vault_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVineBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vine_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVineFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vine_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVineHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vine_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVinePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vine_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockVineStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_vine_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWartBlockBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wart_block_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWartBlockFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wart_block_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWartBlockHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wart_block_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWartBlockPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wart_block_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWartBlockStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wart_block_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWaterAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_water_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWeepingVinesBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_weeping_vines_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWeepingVinesFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_weeping_vines_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWeepingVinesHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_weeping_vines_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWeepingVinesPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_weeping_vines_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWeepingVinesStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_weeping_vines_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWetGrassBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wet_grass_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWetGrassFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wet_grass_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWetGrassHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wet_grass_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWetGrassPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wet_grass_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWetGrassStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wet_grass_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWetSpongeBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wet_sponge_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWetSpongeDries() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wet_sponge_dries"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWetSpongeFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wet_sponge_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWetSpongeHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wet_sponge_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWetSpongePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wet_sponge_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWetSpongeStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wet_sponge_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoodBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wood_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoodFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wood_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoodHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wood_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoodPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wood_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoodStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wood_step"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoodenButtonClickOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wooden_button_click_off"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoodenButtonClickOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wooden_button_click_on"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoodenDoorClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wooden_door_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoodenDoorOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wooden_door_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoodenPressurePlateClickOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wooden_pressure_plate_click_off"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoodenPressurePlateClickOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wooden_pressure_plate_click_on"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoodenTrapdoorClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wooden_trapdoor_close"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoodenTrapdoorOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wooden_trapdoor_open"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoolBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wool_break"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoolFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wool_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoolHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wool_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoolPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wool_place"));
    }

    default @NotNull Feature.Identity<SoundBase> blockWoolStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "block_wool_step"));
    }

    default @NotNull Feature.Identity<SoundBase> enchantThornsHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "enchant_thorns_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAllayAmbientWithItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_allay_ambient_with_item"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAllayAmbientWithoutItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_allay_ambient_without_item"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAllayDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_allay_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAllayHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_allay_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAllayItemGiven() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_allay_item_given"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAllayItemTaken() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_allay_item_taken"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAllayItemThrown() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_allay_item_thrown"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmadilloAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armadillo_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmadilloBrush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armadillo_brush"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmadilloDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armadillo_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmadilloEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armadillo_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmadilloHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armadillo_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmadilloHurtReduced() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armadillo_hurt_reduced"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmadilloLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armadillo_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmadilloPeek() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armadillo_peek"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmadilloRoll() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armadillo_roll"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmadilloScuteDrop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armadillo_scute_drop"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmadilloStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armadillo_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmadilloUnrollFinish() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armadillo_unroll_finish"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmadilloUnrollStart() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armadillo_unroll_start"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmorStandBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armor_stand_break"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmorStandFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armor_stand_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmorStandHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armor_stand_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArmorStandPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_armor_stand_place"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArrowHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_arrow_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArrowHitPlayer() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_arrow_hit_player"));
    }

    default @NotNull Feature.Identity<SoundBase> entityArrowShoot() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_arrow_shoot"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAxolotlAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_axolotl_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAxolotlDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_axolotl_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAxolotlHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_axolotl_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAxolotlIdleAir() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_axolotl_idle_air"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAxolotlIdleWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_axolotl_idle_water"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAxolotlSplash() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_axolotl_splash"));
    }

    default @NotNull Feature.Identity<SoundBase> entityAxolotlSwim() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_axolotl_swim"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyCatAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_cat_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyCatBegForFood() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_cat_beg_for_food"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyCatDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_cat_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyCatEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_cat_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyCatHiss() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_cat_hiss"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyCatHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_cat_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyCatPurr() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_cat_purr"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyCatPurreow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_cat_purreow"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyCatStrayAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_cat_stray_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyChickenAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_chicken_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyChickenDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_chicken_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyChickenHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_chicken_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyChickenStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_chicken_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyHorseAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_horse_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyHorseAngry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_horse_angry"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyHorseBreathe() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_horse_breathe"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyHorseDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_horse_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyHorseEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_horse_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyHorseHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_horse_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyHorseLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_horse_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyHorseStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_horse_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyNautilusAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_nautilus_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyNautilusAmbientLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_nautilus_ambient_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyNautilusDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_nautilus_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyNautilusDeathLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_nautilus_death_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyNautilusEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_nautilus_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyNautilusHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_nautilus_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyNautilusHurtLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_nautilus_hurt_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyNautilusSwim() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_nautilus_swim"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyPigAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_pig_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyPigDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_pig_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyPigEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_pig_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyPigHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_pig_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyPigStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_pig_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyWolfAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_wolf_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyWolfDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_wolf_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyWolfGrowl() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_wolf_growl"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyWolfHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_wolf_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyWolfPant() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_wolf_pant"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyWolfStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_wolf_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBabyWolfWhine() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_baby_wolf_whine"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBatAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bat_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBatDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bat_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBatHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bat_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBatLoop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bat_loop"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBatTakeoff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bat_takeoff"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBeeDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bee_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBeeHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bee_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBeeLoop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bee_loop"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBeeLoopAggressive() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bee_loop_aggressive"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBeePollinate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bee_pollinate"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBeeSting() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bee_sting"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBlazeAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_blaze_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBlazeBurn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_blaze_burn"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBlazeDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_blaze_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBlazeHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_blaze_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBlazeShoot() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_blaze_shoot"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBoatPaddleLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_boat_paddle_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBoatPaddleWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_boat_paddle_water"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBoggedAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bogged_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBoggedDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bogged_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBoggedHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bogged_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBoggedShear() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bogged_shear"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBoggedStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_bogged_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBreezeCharge() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_breeze_charge"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBreezeDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_breeze_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBreezeDeflect() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_breeze_deflect"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBreezeHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_breeze_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBreezeIdleAir() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_breeze_idle_air"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBreezeIdleGround() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_breeze_idle_ground"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBreezeInhale() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_breeze_inhale"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBreezeJump() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_breeze_jump"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBreezeLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_breeze_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBreezeShoot() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_breeze_shoot"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBreezeSlide() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_breeze_slide"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBreezeWhirl() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_breeze_whirl"));
    }

    default @NotNull Feature.Identity<SoundBase> entityBreezeWindBurst() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_breeze_wind_burst"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelDash() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_dash"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelDashReady() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_dash_ready"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelSaddle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_saddle"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelSit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_sit"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelStand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_stand"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelStepSand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_step_sand"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelHuskAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_husk_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelHuskDash() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_husk_dash"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelHuskDashReady() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_husk_dash_ready"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelHuskDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_husk_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelHuskEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_husk_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelHuskHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_husk_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelHuskSaddle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_husk_saddle"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelHuskSit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_husk_sit"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelHuskStand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_husk_stand"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelHuskStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_husk_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCamelHuskStepSand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_camel_husk_step_sand"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatBegForFood() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_beg_for_food"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatHiss() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_hiss"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatPurr() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_purr"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatPurreow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_purreow"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatStrayAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_stray_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatRoyalAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_royal_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatRoyalBegForFood() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_royal_beg_for_food"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatRoyalDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_royal_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatRoyalEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_royal_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatRoyalHiss() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_royal_hiss"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatRoyalHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_royal_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatRoyalPurr() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_royal_purr"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatRoyalPurreow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_royal_purreow"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCatRoyalStrayAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cat_royal_stray_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityChickenAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_chicken_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityChickenDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_chicken_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityChickenEgg() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_chicken_egg"));
    }

    default @NotNull Feature.Identity<SoundBase> entityChickenHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_chicken_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityChickenStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_chicken_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityChickenPickyAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_chicken_picky_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityChickenPickyDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_chicken_picky_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityChickenPickyHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_chicken_picky_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityChickenPickyStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_chicken_picky_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCodAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cod_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCodDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cod_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCodFlop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cod_flop"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCodHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cod_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemItemDrop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_item_drop"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemItemNoDrop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_item_no_drop"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemNoItemGet() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_no_item_get"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemNoItemNoGet() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_no_item_no_get"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemShear() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_shear"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemSpawn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_spawn"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemSpin() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_spin"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemBecomeStatue() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_become_statue"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemOxidizedDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_oxidized_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemOxidizedHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_oxidized_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemOxidizedSpin() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_oxidized_spin"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemOxidizedStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_oxidized_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemWeatheredDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_weathered_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemWeatheredHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_weathered_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemWeatheredSpin() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_weathered_spin"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCopperGolemWeatheredStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_copper_golem_weathered_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCowAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cow_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCowDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cow_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCowHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cow_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCowMilk() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cow_milk"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCowStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cow_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCowMoodyAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cow_moody_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCowMoodyDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cow_moody_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCowMoodyHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cow_moody_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCowMoodyStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cow_moody_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreakingActivate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creaking_activate"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreakingAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creaking_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreakingAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creaking_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreakingDeactivate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creaking_deactivate"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreakingDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creaking_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreakingFreeze() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creaking_freeze"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreakingSpawn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creaking_spawn"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreakingStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creaking_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreakingSway() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creaking_sway"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreakingTwitch() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creaking_twitch"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreakingUnfreeze() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creaking_unfreeze"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreeperDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creeper_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreeperHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creeper_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCreeperPrimed() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_creeper_primed"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCushionBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cushion_break"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCushionGetUp() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cushion_get_up"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCushionPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cushion_place"));
    }

    default @NotNull Feature.Identity<SoundBase> entityCushionSit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_cushion_sit"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDolphinAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_dolphin_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDolphinAmbientWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_dolphin_ambient_water"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDolphinAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_dolphin_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDolphinDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_dolphin_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDolphinEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_dolphin_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDolphinHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_dolphin_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDolphinJump() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_dolphin_jump"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDolphinPlay() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_dolphin_play"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDolphinSplash() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_dolphin_splash"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDolphinSwim() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_dolphin_swim"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDonkeyAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_donkey_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDonkeyAngry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_donkey_angry"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDonkeyChest() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_donkey_chest"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDonkeyDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_donkey_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDonkeyEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_donkey_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDonkeyHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_donkey_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDonkeyJump() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_donkey_jump"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDragonFireballExplode() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_dragon_fireball_explode"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDrownedAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_drowned_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDrownedAmbientWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_drowned_ambient_water"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDrownedConvertedToZombie() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_drowned_converted_to_zombie"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDrownedDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_drowned_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDrownedDeathWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_drowned_death_water"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDrownedHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_drowned_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDrownedHurtWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_drowned_hurt_water"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDrownedShoot() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_drowned_shoot"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDrownedStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_drowned_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityDrownedSwim() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_drowned_swim"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEggThrow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_egg_throw"));
    }

    default @NotNull Feature.Identity<SoundBase> entityElderGuardianAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_elder_guardian_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityElderGuardianAmbientLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_elder_guardian_ambient_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityElderGuardianCurse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_elder_guardian_curse"));
    }

    default @NotNull Feature.Identity<SoundBase> entityElderGuardianDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_elder_guardian_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityElderGuardianDeathLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_elder_guardian_death_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityElderGuardianFlop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_elder_guardian_flop"));
    }

    default @NotNull Feature.Identity<SoundBase> entityElderGuardianHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_elder_guardian_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityElderGuardianHurtLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_elder_guardian_hurt_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEnderDragonAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ender_dragon_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEnderDragonDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ender_dragon_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEnderDragonFlap() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ender_dragon_flap"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEnderDragonGrowl() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ender_dragon_growl"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEnderDragonHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ender_dragon_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEnderDragonShoot() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ender_dragon_shoot"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEnderEyeDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ender_eye_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEnderEyeLaunch() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ender_eye_launch"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEnderPearlThrow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ender_pearl_throw"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEndermanAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_enderman_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEndermanDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_enderman_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEndermanHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_enderman_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEndermanScream() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_enderman_scream"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEndermanStare() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_enderman_stare"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEndermanTeleport() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_enderman_teleport"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEndermiteAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_endermite_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEndermiteDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_endermite_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEndermiteHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_endermite_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEndermiteStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_endermite_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEvokerAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_evoker_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEvokerCastSpell() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_evoker_cast_spell"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEvokerCelebrate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_evoker_celebrate"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEvokerDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_evoker_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEvokerHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_evoker_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEvokerPrepareAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_evoker_prepare_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEvokerPrepareSummon() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_evoker_prepare_summon"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEvokerPrepareWololo() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_evoker_prepare_wololo"));
    }

    default @NotNull Feature.Identity<SoundBase> entityEvokerFangsAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_evoker_fangs_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> entityExperienceBottleThrow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_experience_bottle_throw"));
    }

    default @NotNull Feature.Identity<SoundBase> entityExperienceOrbPickup() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_experience_orb_pickup"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFireworkRocketBlast() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_firework_rocket_blast"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFireworkRocketBlastFar() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_firework_rocket_blast_far"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFireworkRocketLargeBlast() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_firework_rocket_large_blast"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFireworkRocketLargeBlastFar() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_firework_rocket_large_blast_far"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFireworkRocketLaunch() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_firework_rocket_launch"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFireworkRocketShoot() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_firework_rocket_shoot"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFireworkRocketTwinkle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_firework_rocket_twinkle"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFireworkRocketTwinkleFar() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_firework_rocket_twinkle_far"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFishSwim() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fish_swim"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFishingBobberRetrieve() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fishing_bobber_retrieve"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFishingBobberSplash() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fishing_bobber_splash"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFishingBobberThrow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fishing_bobber_throw"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFoxAggro() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fox_aggro"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFoxAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fox_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFoxBite() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fox_bite"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFoxDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fox_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFoxEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fox_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFoxHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fox_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFoxScreech() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fox_screech"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFoxSleep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fox_sleep"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFoxSniff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fox_sniff"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFoxSpit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fox_spit"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFoxTeleport() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_fox_teleport"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrogAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frog_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrogDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frog_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrogEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frog_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrogHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frog_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrogLaySpawn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frog_lay_spawn"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrogLongJump() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frog_long_jump"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrogStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frog_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrogTongue() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frog_tongue"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrostbiteAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frostbite_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrostbiteConvertedToZombie() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frostbite_converted_to_zombie"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrostbiteDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frostbite_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrostbiteHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frostbite_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrostbiteStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frostbite_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityFrostbiteThrow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_frostbite_throw"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGenericBigFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_generic_big_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGenericBurn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_generic_burn"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGenericDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_generic_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGenericDrink() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_generic_drink"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGenericEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_generic_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGenericExplode() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_generic_explode"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGenericExtinguishFire() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_generic_extinguish_fire"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGenericHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_generic_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGenericSmallFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_generic_small_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGenericSplash() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_generic_splash"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGenericSwim() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_generic_swim"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGhastAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ghast_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGhastDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ghast_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGhastHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ghast_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGhastScream() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ghast_scream"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGhastShoot() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ghast_shoot"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGhastWarn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ghast_warn"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGhastlingAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ghastling_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGhastlingDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ghastling_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGhastlingHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ghastling_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGhastlingSpawn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ghastling_spawn"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGlowItemFrameAddItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_glow_item_frame_add_item"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGlowItemFrameBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_glow_item_frame_break"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGlowItemFramePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_glow_item_frame_place"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGlowItemFrameRemoveItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_glow_item_frame_remove_item"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGlowItemFrameRotateItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_glow_item_frame_rotate_item"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGlowSquidAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_glow_squid_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGlowSquidDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_glow_squid_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGlowSquidHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_glow_squid_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGlowSquidSquirt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_glow_squid_squirt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatHornBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_horn_break"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatLongJump() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_long_jump"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatMilk() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_milk"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatPrepareRam() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_prepare_ram"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatRamImpact() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_ram_impact"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatScreamingAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_screaming_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatScreamingDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_screaming_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatScreamingEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_screaming_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatScreamingHornBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_screaming_horn_break"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatScreamingHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_screaming_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatScreamingLongJump() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_screaming_long_jump"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatScreamingMilk() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_screaming_milk"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatScreamingPrepareRam() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_screaming_prepare_ram"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatScreamingRamImpact() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_screaming_ram_impact"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGoatStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_goat_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGuardianAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_guardian_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGuardianAmbientLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_guardian_ambient_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGuardianAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_guardian_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGuardianDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_guardian_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGuardianDeathLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_guardian_death_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGuardianFlop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_guardian_flop"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGuardianHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_guardian_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityGuardianHurtLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_guardian_hurt_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHappyGhastAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_happy_ghast_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHappyGhastDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_happy_ghast_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHappyGhastEquip() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_happy_ghast_equip"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHappyGhastHarnessGogglesDown() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_happy_ghast_harness_goggles_down"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHappyGhastHarnessGogglesUp() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_happy_ghast_harness_goggles_up"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHappyGhastHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_happy_ghast_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHappyGhastRiding() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_happy_ghast_riding"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHappyGhastUnequip() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_happy_ghast_unequip"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHoglinAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hoglin_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHoglinAngry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hoglin_angry"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHoglinAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hoglin_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHoglinConvertedToZombified() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hoglin_converted_to_zombified"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHoglinDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hoglin_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHoglinHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hoglin_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHoglinRetreat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hoglin_retreat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHoglinStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hoglin_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHorseAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_horse_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHorseAngry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_horse_angry"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHorseArmor() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_horse_armor"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHorseBreathe() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_horse_breathe"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHorseDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_horse_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHorseEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_horse_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHorseGallop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_horse_gallop"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHorseHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_horse_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHorseJump() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_horse_jump"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHorseLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_horse_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHorseSaddle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_horse_saddle"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHorseStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_horse_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHorseStepWood() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_horse_step_wood"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHostileBigFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hostile_big_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHostileDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hostile_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHostileHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hostile_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHostileSmallFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hostile_small_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHostileSplash() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hostile_splash"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHostileSwim() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_hostile_swim"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHuskAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_husk_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHuskConvertedToZombie() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_husk_converted_to_zombie"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHuskDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_husk_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHuskHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_husk_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityHuskStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_husk_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIceBallBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ice_ball_break"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIceBallThrow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ice_ball_throw"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIllusionerAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_illusioner_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIllusionerCastSpell() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_illusioner_cast_spell"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIllusionerDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_illusioner_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIllusionerHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_illusioner_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIllusionerMirrorMove() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_illusioner_mirror_move"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIllusionerPrepareBlindness() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_illusioner_prepare_blindness"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIllusionerPrepareMirror() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_illusioner_prepare_mirror"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIronGolemAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_iron_golem_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIronGolemDamage() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_iron_golem_damage"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIronGolemDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_iron_golem_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIronGolemHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_iron_golem_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIronGolemRepair() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_iron_golem_repair"));
    }

    default @NotNull Feature.Identity<SoundBase> entityIronGolemStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_iron_golem_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityItemBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_item_break"));
    }

    default @NotNull Feature.Identity<SoundBase> entityItemPickup() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_item_pickup"));
    }

    default @NotNull Feature.Identity<SoundBase> entityItemFrameAddItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_item_frame_add_item"));
    }

    default @NotNull Feature.Identity<SoundBase> entityItemFrameBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_item_frame_break"));
    }

    default @NotNull Feature.Identity<SoundBase> entityItemFramePlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_item_frame_place"));
    }

    default @NotNull Feature.Identity<SoundBase> entityItemFrameRemoveItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_item_frame_remove_item"));
    }

    default @NotNull Feature.Identity<SoundBase> entityItemFrameRotateItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_item_frame_rotate_item"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLeashKnotBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_leash_knot_break"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLeashKnotPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_leash_knot_place"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLightningBoltImpact() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_lightning_bolt_impact"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLightningBoltThunder() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_lightning_bolt_thunder"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLingeringPotionThrow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_lingering_potion_throw"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLlamaAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_llama_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLlamaAngry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_llama_angry"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLlamaChest() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_llama_chest"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLlamaDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_llama_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLlamaEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_llama_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLlamaHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_llama_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLlamaSpit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_llama_spit"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLlamaStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_llama_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityLlamaSwag() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_llama_swag"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMagmaCubeDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_magma_cube_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMagmaCubeDeathSmall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_magma_cube_death_small"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMagmaCubeHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_magma_cube_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMagmaCubeHurtSmall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_magma_cube_hurt_small"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMagmaCubeJump() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_magma_cube_jump"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMagmaCubeSquish() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_magma_cube_squish"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMagmaCubeSquishSmall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_magma_cube_squish_small"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMinecartInside() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_minecart_inside"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMinecartInsideUnderwater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_minecart_inside_underwater"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMinecartRiding() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_minecart_riding"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMooshroomConvert() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_mooshroom_convert"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMooshroomEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_mooshroom_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMooshroomMilk() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_mooshroom_milk"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMooshroomShear() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_mooshroom_shear"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMooshroomSuspiciousMilk() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_mooshroom_suspicious_milk"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMuleAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_mule_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMuleAngry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_mule_angry"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMuleChest() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_mule_chest"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMuleDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_mule_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMuleEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_mule_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMuleHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_mule_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityMuleJump() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_mule_jump"));
    }

    default @NotNull Feature.Identity<SoundBase> entityNautilusAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_nautilus_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityNautilusAmbientLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_nautilus_ambient_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityNautilusDash() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_nautilus_dash"));
    }

    default @NotNull Feature.Identity<SoundBase> entityNautilusDashLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_nautilus_dash_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityNautilusDashReady() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_nautilus_dash_ready"));
    }

    default @NotNull Feature.Identity<SoundBase> entityNautilusDashReadyLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_nautilus_dash_ready_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityNautilusDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_nautilus_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityNautilusDeathLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_nautilus_death_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityNautilusEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_nautilus_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityNautilusHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_nautilus_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityNautilusHurtLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_nautilus_hurt_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityNautilusRiding() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_nautilus_riding"));
    }

    default @NotNull Feature.Identity<SoundBase> entityNautilusSwim() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_nautilus_swim"));
    }

    default @NotNull Feature.Identity<SoundBase> entityOcelotAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ocelot_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityOcelotDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ocelot_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityOcelotHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ocelot_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPaintingBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_painting_break"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPaintingPlace() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_painting_place"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPandaAggressiveAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_panda_aggressive_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPandaAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_panda_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPandaBite() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_panda_bite"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPandaCantBreed() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_panda_cant_breed"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPandaDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_panda_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPandaEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_panda_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPandaHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_panda_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPandaPreSneeze() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_panda_pre_sneeze"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPandaSneeze() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_panda_sneeze"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPandaStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_panda_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPandaWorriedAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_panda_worried_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParchedAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parched_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParchedDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parched_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParchedHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parched_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParchedStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parched_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotFly() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_fly"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateBlaze() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_blaze"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateBogged() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_bogged"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateBreeze() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_breeze"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateCamelHusk() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_camel_husk"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateCreaking() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_creaking"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateCreeper() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_creeper"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateDrowned() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_drowned"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateElderGuardian() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_elder_guardian"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateEnderDragon() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_ender_dragon"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateEndermite() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_endermite"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateEvoker() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_evoker"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateFrostbite() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_frostbite"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateGhast() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_ghast"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateGuardian() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_guardian"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateHoglin() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_hoglin"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateHusk() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_husk"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateIllusioner() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_illusioner"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateMagmaCube() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_magma_cube"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateParched() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_parched"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitatePhantom() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_phantom"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitatePiglin() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_piglin"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitatePiglinBrute() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_piglin_brute"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitatePillager() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_pillager"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateRavager() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_ravager"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateShulker() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_shulker"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateSilverfish() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_silverfish"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateSkeleton() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_skeleton"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateSlime() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_slime"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateSpider() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_spider"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateStray() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_stray"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateVex() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_vex"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateVindicator() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_vindicator"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateWarden() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_warden"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateWitch() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_witch"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateWither() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_wither"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateWitherSkeleton() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_wither_skeleton"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateZoglin() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_zoglin"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateZombie() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_zombie"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateZombieHorse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_zombie_horse"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateZombieNautilus() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_zombie_nautilus"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotImitateZombieVillager() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_imitate_zombie_villager"));
    }

    default @NotNull Feature.Identity<SoundBase> entityParrotStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_parrot_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPhantomAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_phantom_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPhantomBite() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_phantom_bite"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPhantomDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_phantom_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPhantomFlap() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_phantom_flap"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPhantomHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_phantom_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPhantomSwoop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_phantom_swoop"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigSaddle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_saddle"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigBigAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_big_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigBigDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_big_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigBigEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_big_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigBigHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_big_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigMiniAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_mini_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigMiniDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_mini_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigMiniEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_mini_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPigMiniHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pig_mini_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinAdmiringItem() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_admiring_item"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinAngry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_angry"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinCelebrate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_celebrate"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinConvertedToZombified() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_converted_to_zombified"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinJealous() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_jealous"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinRetreat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_retreat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinBruteAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_brute_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinBruteAngry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_brute_angry"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinBruteConvertedToZombified() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_brute_converted_to_zombified"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinBruteDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_brute_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinBruteHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_brute_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPiglinBruteStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_piglin_brute_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPillagerAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pillager_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPillagerCelebrate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pillager_celebrate"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPillagerDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pillager_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPillagerHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_pillager_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerAttackCrit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_attack_crit"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerAttackKnockback() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_attack_knockback"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerAttackNodamage() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_attack_nodamage"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerAttackStrong() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_attack_strong"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerAttackSweep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_attack_sweep"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerAttackWeak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_attack_weak"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerBigFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_big_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerBreath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_breath"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerBurp() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_burp"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerHurtDrown() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_hurt_drown"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerHurtFreeze() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_hurt_freeze"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerHurtOnFire() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_hurt_on_fire"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerHurtSweetBerryBush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_hurt_sweet_berry_bush"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerLevelup() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_levelup"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerSmallFall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_small_fall"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerSplash() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_splash"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerSplashHighSpeed() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_splash_high_speed"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerSwim() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_swim"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPlayerTeleport() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_player_teleport"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPolarBearAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_polar_bear_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPolarBearAmbientBaby() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_polar_bear_ambient_baby"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPolarBearDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_polar_bear_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPolarBearHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_polar_bear_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPolarBearStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_polar_bear_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPolarBearWarning() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_polar_bear_warning"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPufferFishAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_puffer_fish_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPufferFishBlowOut() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_puffer_fish_blow_out"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPufferFishBlowUp() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_puffer_fish_blow_up"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPufferFishDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_puffer_fish_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPufferFishFlop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_puffer_fish_flop"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPufferFishHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_puffer_fish_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityPufferFishSting() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_puffer_fish_sting"));
    }

    default @NotNull Feature.Identity<SoundBase> entityRabbitAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_rabbit_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityRabbitAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_rabbit_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> entityRabbitDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_rabbit_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityRabbitHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_rabbit_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityRabbitJump() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_rabbit_jump"));
    }

    default @NotNull Feature.Identity<SoundBase> entityRavagerAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ravager_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityRavagerAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ravager_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> entityRavagerCelebrate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ravager_celebrate"));
    }

    default @NotNull Feature.Identity<SoundBase> entityRavagerDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ravager_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityRavagerHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ravager_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityRavagerRoar() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ravager_roar"));
    }

    default @NotNull Feature.Identity<SoundBase> entityRavagerStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ravager_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityRavagerStunned() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_ravager_stunned"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySalmonAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_salmon_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySalmonDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_salmon_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySalmonFlop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_salmon_flop"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySalmonHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_salmon_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySheepAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sheep_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySheepDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sheep_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySheepHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sheep_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySheepShear() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sheep_shear"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySheepStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sheep_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityShulkerAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_shulker_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityShulkerClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_shulker_close"));
    }

    default @NotNull Feature.Identity<SoundBase> entityShulkerDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_shulker_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityShulkerHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_shulker_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityShulkerHurtClosed() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_shulker_hurt_closed"));
    }

    default @NotNull Feature.Identity<SoundBase> entityShulkerOpen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_shulker_open"));
    }

    default @NotNull Feature.Identity<SoundBase> entityShulkerShoot() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_shulker_shoot"));
    }

    default @NotNull Feature.Identity<SoundBase> entityShulkerTeleport() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_shulker_teleport"));
    }

    default @NotNull Feature.Identity<SoundBase> entityShulkerBulletHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_shulker_bullet_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entityShulkerBulletHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_shulker_bullet_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySilverfishAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_silverfish_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySilverfishDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_silverfish_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySilverfishHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_silverfish_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySilverfishStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_silverfish_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonConvertedToStray() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_converted_to_stray"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonShoot() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_shoot"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonHorseAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_horse_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonHorseAmbientWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_horse_ambient_water"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonHorseDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_horse_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonHorseGallopWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_horse_gallop_water"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonHorseHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_horse_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonHorseJumpWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_horse_jump_water"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonHorseStepWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_horse_step_water"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySkeletonHorseSwim() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_skeleton_horse_swim"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySlimeAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_slime_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySlimeDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_slime_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySlimeDeathSmall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_slime_death_small"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySlimeHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_slime_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySlimeHurtSmall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_slime_hurt_small"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySlimeJump() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_slime_jump"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySlimeJumpSmall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_slime_jump_small"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySlimeSquish() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_slime_squish"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySlimeSquishSmall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_slime_squish_small"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_small_sulfur_cube_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_small_sulfur_cube_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_small_sulfur_cube_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeJump() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_small_sulfur_cube_jump"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySmallSulfurCubeSquish() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_small_sulfur_cube_squish"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnifferDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sniffer_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnifferDigging() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sniffer_digging"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnifferDiggingStop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sniffer_digging_stop"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnifferDropSeed() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sniffer_drop_seed"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnifferEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sniffer_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnifferHappy() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sniffer_happy"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnifferHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sniffer_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnifferIdle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sniffer_idle"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnifferScenting() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sniffer_scenting"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnifferSearching() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sniffer_searching"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnifferSniffing() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sniffer_sniffing"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnifferStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sniffer_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnowGolemAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_snow_golem_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnowGolemDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_snow_golem_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnowGolemHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_snow_golem_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnowGolemShear() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_snow_golem_shear"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnowGolemShoot() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_snow_golem_shoot"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySnowballThrow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_snowball_throw"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySpiderAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_spider_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySpiderDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_spider_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySpiderHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_spider_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySpiderStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_spider_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySplashPotionBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_splash_potion_break"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySplashPotionThrow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_splash_potion_throw"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySquidAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_squid_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySquidDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_squid_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySquidHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_squid_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySquidSquirt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_squid_squirt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityStrayAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_stray_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityStrayDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_stray_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityStrayHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_stray_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityStrayStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_stray_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityStriderAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_strider_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityStriderDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_strider_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityStriderEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_strider_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityStriderHappy() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_strider_happy"));
    }

    default @NotNull Feature.Identity<SoundBase> entityStriderHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_strider_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityStriderRetreat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_strider_retreat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityStriderSaddle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_strider_saddle"));
    }

    default @NotNull Feature.Identity<SoundBase> entityStriderStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_strider_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityStriderStepLava() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_strider_step_lava"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeAbsorb() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_absorb"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeBounce() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_bounce"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeBouncyHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_bouncy_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeBouncyPush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_bouncy_push"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeEject() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_eject"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeExplosiveHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_explosive_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeExplosivePush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_explosive_push"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeFastFlatHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_fast_flat_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeFastFlatPush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_fast_flat_push"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeFastSlidingHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_fast_sliding_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeFastSlidingPush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_fast_sliding_push"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeHighResistanceHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_high_resistance_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeHighResistancePush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_high_resistance_push"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeHotHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_hot_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeHotPush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_hot_push"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeJump() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_jump"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeLightHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_light_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeLightPush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_light_push"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeRegularHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_regular_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeRegularPush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_regular_push"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowBouncyHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_slow_bouncy_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowBouncyPush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_slow_bouncy_push"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowFlatHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_slow_flat_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowFlatPush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_slow_flat_push"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowSlidingHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_slow_sliding_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeSlowSlidingPush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_slow_sliding_push"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeSquish() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_squish"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeStickyHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_sticky_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> entitySulfurCubeStickyPush() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_sulfur_cube_sticky_push"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTadpoleDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_tadpole_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTadpoleFlop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_tadpole_flop"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTadpoleGrowUp() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_tadpole_grow_up"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTadpoleHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_tadpole_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTntPrimed() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_tnt_primed"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTropicalFishAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_tropical_fish_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTropicalFishDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_tropical_fish_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTropicalFishFlop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_tropical_fish_flop"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTropicalFishHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_tropical_fish_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTurtleAmbientLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_turtle_ambient_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTurtleDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_turtle_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTurtleDeathBaby() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_turtle_death_baby"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTurtleEggBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_turtle_egg_break"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTurtleEggCrack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_turtle_egg_crack"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTurtleEggHatch() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_turtle_egg_hatch"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTurtleHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_turtle_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTurtleHurtBaby() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_turtle_hurt_baby"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTurtleLayEgg() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_turtle_lay_egg"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTurtleShamble() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_turtle_shamble"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTurtleShambleBaby() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_turtle_shamble_baby"));
    }

    default @NotNull Feature.Identity<SoundBase> entityTurtleSwim() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_turtle_swim"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVexAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_vex_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVexCharge() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_vex_charge"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVexDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_vex_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVexHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_vex_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerCelebrate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_celebrate"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerNo() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_no"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerTrade() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_trade"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerWorkArmorer() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_work_armorer"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerWorkButcher() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_work_butcher"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerWorkCartographer() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_work_cartographer"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerWorkCleric() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_work_cleric"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerWorkFarmer() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_work_farmer"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerWorkFisherman() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_work_fisherman"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerWorkFletcher() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_work_fletcher"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerWorkLeatherworker() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_work_leatherworker"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerWorkLibrarian() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_work_librarian"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerWorkMason() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_work_mason"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerWorkShepherd() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_work_shepherd"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerWorkToolsmith() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_work_toolsmith"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerWorkWeaponsmith() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_work_weaponsmith"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVillagerYes() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_villager_yes"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVindicatorAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_vindicator_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVindicatorCelebrate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_vindicator_celebrate"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVindicatorDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_vindicator_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityVindicatorHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_vindicator_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWanderingTraderAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wandering_trader_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWanderingTraderDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wandering_trader_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWanderingTraderDisappeared() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wandering_trader_disappeared"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWanderingTraderDrinkMilk() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wandering_trader_drink_milk"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWanderingTraderDrinkPotion() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wandering_trader_drink_potion"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWanderingTraderHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wandering_trader_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWanderingTraderNo() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wandering_trader_no"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWanderingTraderReappeared() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wandering_trader_reappeared"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWanderingTraderTrade() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wandering_trader_trade"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWanderingTraderYes() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wandering_trader_yes"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenAgitated() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_agitated"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenAngry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_angry"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenAttackImpact() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_attack_impact"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenDig() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_dig"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenEmerge() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_emerge"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenHeartbeat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_heartbeat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenListening() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_listening"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenListeningAngry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_listening_angry"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenNearbyClose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_nearby_close"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenNearbyCloser() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_nearby_closer"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenNearbyClosest() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_nearby_closest"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenRoar() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_roar"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenSniff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_sniff"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenSonicBoom() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_sonic_boom"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenSonicCharge() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_sonic_charge"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWardenTendrilClicks() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_warden_tendril_clicks"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWindChargeThrow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wind_charge_throw"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWindChargeWindBurst() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wind_charge_wind_burst"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitchAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_witch_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitchCelebrate() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_witch_celebrate"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitchDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_witch_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitchDrink() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_witch_drink"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitchHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_witch_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitchThrow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_witch_throw"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitherAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wither_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitherBreakBlock() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wither_break_block"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitherDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wither_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitherHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wither_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitherShoot() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wither_shoot"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitherSpawn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wither_spawn"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitherSkeletonAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wither_skeleton_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitherSkeletonDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wither_skeleton_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitherSkeletonHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wither_skeleton_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWitherSkeletonStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wither_skeleton_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfGrowl() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_growl"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfHowl() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_howl"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfPant() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_pant"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfShake() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_shake"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfWhine() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_whine"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfAngryAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_angry_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfAngryDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_angry_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfAngryGrowl() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_angry_growl"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfAngryHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_angry_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfAngryPant() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_angry_pant"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfAngryWhine() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_angry_whine"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfBigAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_big_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfBigDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_big_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfBigGrowl() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_big_growl"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfBigHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_big_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfBigPant() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_big_pant"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfBigWhine() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_big_whine"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfCuteAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_cute_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfCuteDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_cute_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfCuteGrowl() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_cute_growl"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfCuteHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_cute_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfCutePant() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_cute_pant"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfCuteWhine() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_cute_whine"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfGrumpyAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_grumpy_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfGrumpyDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_grumpy_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfGrumpyGrowl() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_grumpy_growl"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfGrumpyHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_grumpy_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfGrumpyPant() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_grumpy_pant"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfGrumpyWhine() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_grumpy_whine"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfPuglinAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_puglin_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfPuglinDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_puglin_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfPuglinGrowl() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_puglin_growl"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfPuglinHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_puglin_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfPuglinPant() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_puglin_pant"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfPuglinWhine() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_puglin_whine"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfSadAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_sad_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfSadDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_sad_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfSadGrowl() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_sad_growl"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfSadHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_sad_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfSadPant() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_sad_pant"));
    }

    default @NotNull Feature.Identity<SoundBase> entityWolfSadWhine() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_wolf_sad_whine"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZoglinAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zoglin_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZoglinAngry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zoglin_angry"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZoglinAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zoglin_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZoglinDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zoglin_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZoglinHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zoglin_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZoglinStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zoglin_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieAttackIronDoor() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_attack_iron_door"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieAttackWoodenDoor() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_attack_wooden_door"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieBreakWoodenDoor() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_break_wooden_door"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieConvertedToDrowned() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_converted_to_drowned"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieConvertedToFrostbite() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_converted_to_frostbite"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieDestroyEgg() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_destroy_egg"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieInfect() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_infect"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieHorseAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_horse_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieHorseAngry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_horse_angry"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieHorseDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_horse_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieHorseEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_horse_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieHorseHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_horse_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieNautilusAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_nautilus_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieNautilusAmbientLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_nautilus_ambient_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieNautilusDash() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_nautilus_dash"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieNautilusDashLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_nautilus_dash_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieNautilusDashReady() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_nautilus_dash_ready"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieNautilusDashReadyLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_nautilus_dash_ready_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieNautilusDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_nautilus_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieNautilusDeathLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_nautilus_death_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieNautilusEat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_nautilus_eat"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieNautilusHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_nautilus_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieNautilusHurtLand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_nautilus_hurt_land"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieNautilusRiding() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_nautilus_riding"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieNautilusSwim() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_nautilus_swim"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieVillagerAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_villager_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieVillagerConverted() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_villager_converted"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieVillagerCure() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_villager_cure"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieVillagerDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_villager_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieVillagerHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_villager_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombieVillagerStep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombie_villager_step"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinAmbient() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombified_piglin_ambient"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinAngry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombified_piglin_angry"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinDeath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombified_piglin_death"));
    }

    default @NotNull Feature.Identity<SoundBase> entityZombifiedPiglinHurt() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "entity_zombified_piglin_hurt"));
    }

    default @NotNull Feature.Identity<SoundBase> eventMobEffectBadOmen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "event_mob_effect_bad_omen"));
    }

    default @NotNull Feature.Identity<SoundBase> eventMobEffectFreezing() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "event_mob_effect_freezing"));
    }

    default @NotNull Feature.Identity<SoundBase> eventMobEffectRaidOmen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "event_mob_effect_raid_omen"));
    }

    default @NotNull Feature.Identity<SoundBase> eventMobEffectTrialOmen() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "event_mob_effect_trial_omen"));
    }

    default @NotNull Feature.Identity<SoundBase> eventRaidHorn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "event_raid_horn"));
    }

    default @NotNull Feature.Identity<SoundBase> intentionallyEmpty() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "intentionally_empty"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorEquipChain() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_equip_chain"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorEquipCopper() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_equip_copper"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorEquipDiamond() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_equip_diamond"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorEquipElytra() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_equip_elytra"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorEquipGeneric() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_equip_generic"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorEquipGold() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_equip_gold"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorEquipIron() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_equip_iron"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorEquipLeather() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_equip_leather"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorEquipNautilus() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_equip_nautilus"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorEquipNetherite() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_equip_netherite"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorEquipTurtle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_equip_turtle"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorEquipWolf() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_equip_wolf"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorUnequipNautilus() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_unequip_nautilus"));
    }

    default @NotNull Feature.Identity<SoundBase> itemArmorUnequipWolf() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_armor_unequip_wolf"));
    }

    default @NotNull Feature.Identity<SoundBase> itemAxeScrape() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_axe_scrape"));
    }

    default @NotNull Feature.Identity<SoundBase> itemAxeStrip() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_axe_strip"));
    }

    default @NotNull Feature.Identity<SoundBase> itemAxeWaxOff() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_axe_wax_off"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBoneMealUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bone_meal_use"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBookPageTurn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_book_page_turn"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBookPut() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_book_put"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBottleEmpty() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bottle_empty"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBottleFill() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bottle_fill"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBottleFillDragonbreath() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bottle_fill_dragonbreath"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBrushBrushingGeneric() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_brush_brushing_generic"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBrushBrushingGravel() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_brush_brushing_gravel"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBrushBrushingGravelComplete() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_brush_brushing_gravel_complete"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBrushBrushingSand() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_brush_brushing_sand"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBrushBrushingSandComplete() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_brush_brushing_sand_complete"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketEmpty() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_empty"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketEmptyAxolotl() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_empty_axolotl"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketEmptyFish() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_empty_fish"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketEmptyLava() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_empty_lava"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketEmptyPowderSnow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_empty_powder_snow"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketEmptySulfurCube() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_empty_sulfur_cube"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketEmptyTadpole() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_empty_tadpole"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketFill() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_fill"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketFillAxolotl() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_fill_axolotl"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketFillFish() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_fill_fish"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketFillLava() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_fill_lava"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketFillPowderSnow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_fill_powder_snow"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketFillSulfurCube() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_fill_sulfur_cube"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBucketFillTadpole() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bucket_fill_tadpole"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBundleDropContents() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bundle_drop_contents"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBundleInsert() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bundle_insert"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBundleInsertFail() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bundle_insert_fail"));
    }

    default @NotNull Feature.Identity<SoundBase> itemBundleRemoveOne() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_bundle_remove_one"));
    }

    default @NotNull Feature.Identity<SoundBase> itemChorusFruitTeleport() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_chorus_fruit_teleport"));
    }

    default @NotNull Feature.Identity<SoundBase> itemCropPlant() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_crop_plant"));
    }

    default @NotNull Feature.Identity<SoundBase> itemCrossbowHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_crossbow_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> itemCrossbowLoadingEnd() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_crossbow_loading_end"));
    }

    default @NotNull Feature.Identity<SoundBase> itemCrossbowLoadingMiddle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_crossbow_loading_middle"));
    }

    default @NotNull Feature.Identity<SoundBase> itemCrossbowLoadingStart() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_crossbow_loading_start"));
    }

    default @NotNull Feature.Identity<SoundBase> itemCrossbowQuickCharge1() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_crossbow_quick_charge1"));
    }

    default @NotNull Feature.Identity<SoundBase> itemCrossbowQuickCharge2() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_crossbow_quick_charge2"));
    }

    default @NotNull Feature.Identity<SoundBase> itemCrossbowQuickCharge3() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_crossbow_quick_charge3"));
    }

    default @NotNull Feature.Identity<SoundBase> itemCrossbowShoot() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_crossbow_shoot"));
    }

    default @NotNull Feature.Identity<SoundBase> itemDyeUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_dye_use"));
    }

    default @NotNull Feature.Identity<SoundBase> itemElytraFlying() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_elytra_flying"));
    }

    default @NotNull Feature.Identity<SoundBase> itemFirechargeUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_firecharge_use"));
    }

    default @NotNull Feature.Identity<SoundBase> itemFlintandsteelUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_flintandsteel_use"));
    }

    default @NotNull Feature.Identity<SoundBase> itemGlowInkSacUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_glow_ink_sac_use"));
    }

    default @NotNull Feature.Identity<SoundBase> itemGoatHornPlay() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_goat_horn_play"));
    }

    default @NotNull Feature.Identity<SoundBase> itemGoatHornSound0() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_goat_horn_sound0"));
    }

    default @NotNull Feature.Identity<SoundBase> itemGoatHornSound1() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_goat_horn_sound1"));
    }

    default @NotNull Feature.Identity<SoundBase> itemGoatHornSound2() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_goat_horn_sound2"));
    }

    default @NotNull Feature.Identity<SoundBase> itemGoatHornSound3() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_goat_horn_sound3"));
    }

    default @NotNull Feature.Identity<SoundBase> itemGoatHornSound4() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_goat_horn_sound4"));
    }

    default @NotNull Feature.Identity<SoundBase> itemGoatHornSound5() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_goat_horn_sound5"));
    }

    default @NotNull Feature.Identity<SoundBase> itemGoatHornSound6() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_goat_horn_sound6"));
    }

    default @NotNull Feature.Identity<SoundBase> itemGoatHornSound7() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_goat_horn_sound7"));
    }

    default @NotNull Feature.Identity<SoundBase> itemGoldenDandelionUnuse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_golden_dandelion_unuse"));
    }

    default @NotNull Feature.Identity<SoundBase> itemGoldenDandelionUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_golden_dandelion_use"));
    }

    default @NotNull Feature.Identity<SoundBase> itemHoeTill() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_hoe_till"));
    }

    default @NotNull Feature.Identity<SoundBase> itemHoneyBottleDrink() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_honey_bottle_drink"));
    }

    default @NotNull Feature.Identity<SoundBase> itemHoneycombWaxOn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_honeycomb_wax_on"));
    }

    default @NotNull Feature.Identity<SoundBase> itemHorseArmorUnequip() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_horse_armor_unequip"));
    }

    default @NotNull Feature.Identity<SoundBase> itemInkSacUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_ink_sac_use"));
    }

    default @NotNull Feature.Identity<SoundBase> itemLeadBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_lead_break"));
    }

    default @NotNull Feature.Identity<SoundBase> itemLeadTied() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_lead_tied"));
    }

    default @NotNull Feature.Identity<SoundBase> itemLeadUntied() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_lead_untied"));
    }

    default @NotNull Feature.Identity<SoundBase> itemLlamaCarpetUnequip() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_llama_carpet_unequip"));
    }

    default @NotNull Feature.Identity<SoundBase> itemLodestoneCompassLock() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_lodestone_compass_lock"));
    }

    default @NotNull Feature.Identity<SoundBase> itemMaceSmashAir() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_mace_smash_air"));
    }

    default @NotNull Feature.Identity<SoundBase> itemMaceSmashGround() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_mace_smash_ground"));
    }

    default @NotNull Feature.Identity<SoundBase> itemMaceSmashGroundHeavy() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_mace_smash_ground_heavy"));
    }

    default @NotNull Feature.Identity<SoundBase> itemNautilusSaddleEquip() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_nautilus_saddle_equip"));
    }

    default @NotNull Feature.Identity<SoundBase> itemNautilusSaddleUnderwaterEquip() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_nautilus_saddle_underwater_equip"));
    }

    default @NotNull Feature.Identity<SoundBase> itemNetherWartPlant() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_nether_wart_plant"));
    }

    default @NotNull Feature.Identity<SoundBase> itemOminousBottleDispose() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_ominous_bottle_dispose"));
    }

    default @NotNull Feature.Identity<SoundBase> itemSaddleUnequip() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_saddle_unequip"));
    }

    default @NotNull Feature.Identity<SoundBase> itemShearsSnip() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_shears_snip"));
    }

    default @NotNull Feature.Identity<SoundBase> itemShieldBlock() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_shield_block"));
    }

    default @NotNull Feature.Identity<SoundBase> itemShieldBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_shield_break"));
    }

    default @NotNull Feature.Identity<SoundBase> itemShovelFlatten() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_shovel_flatten"));
    }

    default @NotNull Feature.Identity<SoundBase> itemSpearAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_spear_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> itemSpearHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_spear_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> itemSpearLunge1() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_spear_lunge1"));
    }

    default @NotNull Feature.Identity<SoundBase> itemSpearLunge2() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_spear_lunge2"));
    }

    default @NotNull Feature.Identity<SoundBase> itemSpearLunge3() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_spear_lunge3"));
    }

    default @NotNull Feature.Identity<SoundBase> itemSpearUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_spear_use"));
    }

    default @NotNull Feature.Identity<SoundBase> itemSpearWoodAttack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_spear_wood_attack"));
    }

    default @NotNull Feature.Identity<SoundBase> itemSpearWoodHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_spear_wood_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> itemSpearWoodUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_spear_wood_use"));
    }

    default @NotNull Feature.Identity<SoundBase> itemSpyglassStopUsing() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_spyglass_stop_using"));
    }

    default @NotNull Feature.Identity<SoundBase> itemSpyglassUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_spyglass_use"));
    }

    default @NotNull Feature.Identity<SoundBase> itemTotemUse() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_totem_use"));
    }

    default @NotNull Feature.Identity<SoundBase> itemTridentHit() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_trident_hit"));
    }

    default @NotNull Feature.Identity<SoundBase> itemTridentHitGround() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_trident_hit_ground"));
    }

    default @NotNull Feature.Identity<SoundBase> itemTridentReturn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_trident_return"));
    }

    default @NotNull Feature.Identity<SoundBase> itemTridentRiptide1() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_trident_riptide1"));
    }

    default @NotNull Feature.Identity<SoundBase> itemTridentRiptide2() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_trident_riptide2"));
    }

    default @NotNull Feature.Identity<SoundBase> itemTridentRiptide3() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_trident_riptide3"));
    }

    default @NotNull Feature.Identity<SoundBase> itemTridentThrow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_trident_throw"));
    }

    default @NotNull Feature.Identity<SoundBase> itemTridentThunder() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_trident_thunder"));
    }

    default @NotNull Feature.Identity<SoundBase> itemWolfArmorBreak() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_wolf_armor_break"));
    }

    default @NotNull Feature.Identity<SoundBase> itemWolfArmorCrack() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_wolf_armor_crack"));
    }

    default @NotNull Feature.Identity<SoundBase> itemWolfArmorDamage() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_wolf_armor_damage"));
    }

    default @NotNull Feature.Identity<SoundBase> itemWolfArmorRepair() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "item_wolf_armor_repair"));
    }

    default @NotNull Feature.Identity<SoundBase> musicCreative() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_creative"));
    }

    default @NotNull Feature.Identity<SoundBase> musicCredits() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_credits"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDragon() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_dragon"));
    }

    default @NotNull Feature.Identity<SoundBase> musicEnd() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_end"));
    }

    default @NotNull Feature.Identity<SoundBase> musicGame() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_game"));
    }

    default @NotNull Feature.Identity<SoundBase> musicMenu() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_menu"));
    }

    default @NotNull Feature.Identity<SoundBase> musicNetherBasaltDeltas() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_nether_basalt_deltas"));
    }

    default @NotNull Feature.Identity<SoundBase> musicNetherCrimsonForest() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_nether_crimson_forest"));
    }

    default @NotNull Feature.Identity<SoundBase> musicNetherNetherWastes() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_nether_nether_wastes"));
    }

    default @NotNull Feature.Identity<SoundBase> musicNetherSoulSandValley() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_nether_soul_sand_valley"));
    }

    default @NotNull Feature.Identity<SoundBase> musicNetherWarpedForest() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_nether_warped_forest"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldBadlands() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_badlands"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldBambooJungle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_bamboo_jungle"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldCherryGrove() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_cherry_grove"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldDeepDark() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_deep_dark"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldDesert() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_desert"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldDripstoneCaves() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_dripstone_caves"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldFlowerForest() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_flower_forest"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldForest() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_forest"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldFrozenPeaks() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_frozen_peaks"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldGrove() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_grove"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldJaggedPeaks() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_jagged_peaks"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldJungle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_jungle"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldLushCaves() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_lush_caves"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldMeadow() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_meadow"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldOldGrowthTaiga() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_old_growth_taiga"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldSnowySlopes() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_snowy_slopes"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldSparseJungle() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_sparse_jungle"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldStonyPeaks() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_stony_peaks"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldSulfurCaves() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_sulfur_caves"));
    }

    default @NotNull Feature.Identity<SoundBase> musicOverworldSwamp() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_overworld_swamp"));
    }

    default @NotNull Feature.Identity<SoundBase> musicUnderWater() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_under_water"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDisc11() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc11"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDisc13() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc13"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDisc5() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc5"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscBlocks() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_blocks"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscBounce() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_bounce"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscCat() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_cat"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscChirp() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_chirp"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscCreator() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_creator"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscCreatorMusicBox() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_creator_music_box"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscFar() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_far"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscFlurry() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_flurry"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscLavaChicken() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_lava_chicken"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscMall() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_mall"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscMellohi() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_mellohi"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscOtherside() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_otherside"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscPigstep() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_pigstep"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscPrecipice() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_precipice"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscRelic() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_relic"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscStal() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_stal"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscStrad() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_strad"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscTears() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_tears"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscWait() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_wait"));
    }

    default @NotNull Feature.Identity<SoundBase> musicDiscWard() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "music_disc_ward"));
    }

    default @NotNull Feature.Identity<SoundBase> particleSoulEscape() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "particle_soul_escape"));
    }

    default @NotNull Feature.Identity<SoundBase> uiButtonClick() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ui_button_click"));
    }

    default @NotNull Feature.Identity<SoundBase> uiCartographyTableTakeResult() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ui_cartography_table_take_result"));
    }

    default @NotNull Feature.Identity<SoundBase> uiHudBubblePop() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ui_hud_bubble_pop"));
    }

    default @NotNull Feature.Identity<SoundBase> uiLoomSelectPattern() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ui_loom_select_pattern"));
    }

    default @NotNull Feature.Identity<SoundBase> uiLoomTakeResult() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ui_loom_take_result"));
    }

    default @NotNull Feature.Identity<SoundBase> uiStonecutterSelectRecipe() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ui_stonecutter_select_recipe"));
    }

    default @NotNull Feature.Identity<SoundBase> uiStonecutterTakeResult() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ui_stonecutter_take_result"));
    }

    default @NotNull Feature.Identity<SoundBase> uiToastChallengeComplete() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ui_toast_challenge_complete"));
    }

    default @NotNull Feature.Identity<SoundBase> uiToastIn() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ui_toast_in"));
    }

    default @NotNull Feature.Identity<SoundBase> uiToastOut() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "ui_toast_out"));
    }

    default @NotNull Feature.Identity<SoundBase> weatherEndFlash() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "weather_end_flash"));
    }

    default @NotNull Feature.Identity<SoundBase> weatherRain() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "weather_rain"));
    }

    default @NotNull Feature.Identity<SoundBase> weatherRainAbove() {
        return Feature.Identity.unbound(Feature.Type.SOUND, Location.of("minecraft", "weather_rain_above"));
    }

}
