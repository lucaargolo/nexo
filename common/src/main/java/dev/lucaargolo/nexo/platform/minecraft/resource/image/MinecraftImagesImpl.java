package dev.lucaargolo.nexo.platform.minecraft.resource.image;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.platform.minecraft.resource.image.MinecraftImages;
import dev.lucaargolo.nexo.api.resource.Resource;
import dev.lucaargolo.nexo.api.resource.image.Image;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftImagesImpl implements MinecraftImages {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftImagesImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable Resource<Image> blockAcaciaDoorBottom() {
        return get("textures/block/acacia_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockAcaciaDoorTop() {
        return get("textures/block/acacia_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockAcaciaLeaves() {
        return get("textures/block/acacia_leaves.png");
    }

    @Override
    public @Nullable Resource<Image> blockAcaciaLog() {
        return get("textures/block/acacia_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockAcaciaLogTop() {
        return get("textures/block/acacia_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockAcaciaPlanks() {
        return get("textures/block/acacia_planks.png");
    }

    @Override
    public @Nullable Resource<Image> blockAcaciaSapling() {
        return get("textures/block/acacia_sapling.png");
    }

    @Override
    public @Nullable Resource<Image> blockAcaciaTrapdoor() {
        return get("textures/block/acacia_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockActivatorRail() {
        return get("textures/block/activator_rail.png");
    }

    @Override
    public @Nullable Resource<Image> blockActivatorRailOn() {
        return get("textures/block/activator_rail_on.png");
    }

    @Override
    public @Nullable Resource<Image> blockAllium() {
        return get("textures/block/allium.png");
    }

    @Override
    public @Nullable Resource<Image> blockAmethystBlock() {
        return get("textures/block/amethyst_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockAmethystCluster() {
        return get("textures/block/amethyst_cluster.png");
    }

    @Override
    public @Nullable Resource<Image> blockAncientDebrisSide() {
        return get("textures/block/ancient_debris_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockAncientDebrisTop() {
        return get("textures/block/ancient_debris_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockAndesite() {
        return get("textures/block/andesite.png");
    }

    @Override
    public @Nullable Resource<Image> blockAnvil() {
        return get("textures/block/anvil.png");
    }

    @Override
    public @Nullable Resource<Image> blockAnvilTop() {
        return get("textures/block/anvil_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockAttachedMelonStem() {
        return get("textures/block/attached_melon_stem.png");
    }

    @Override
    public @Nullable Resource<Image> blockAttachedPumpkinStem() {
        return get("textures/block/attached_pumpkin_stem.png");
    }

    @Override
    public @Nullable Resource<Image> blockAzaleaLeaves() {
        return get("textures/block/azalea_leaves.png");
    }

    @Override
    public @Nullable Resource<Image> blockAzaleaPlant() {
        return get("textures/block/azalea_plant.png");
    }

    @Override
    public @Nullable Resource<Image> blockAzaleaSide() {
        return get("textures/block/azalea_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockAzaleaTop() {
        return get("textures/block/azalea_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockAzureBluet() {
        return get("textures/block/azure_bluet.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooBlock() {
        return get("textures/block/bamboo_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooBlockTop() {
        return get("textures/block/bamboo_block_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooDoorBottom() {
        return get("textures/block/bamboo_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooDoorTop() {
        return get("textures/block/bamboo_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooFence() {
        return get("textures/block/bamboo_fence.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooFenceGate() {
        return get("textures/block/bamboo_fence_gate.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooFenceGateParticle() {
        return get("textures/block/bamboo_fence_gate_particle.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooFenceParticle() {
        return get("textures/block/bamboo_fence_particle.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooLargeLeaves() {
        return get("textures/block/bamboo_large_leaves.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooMosaic() {
        return get("textures/block/bamboo_mosaic.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooPlanks() {
        return get("textures/block/bamboo_planks.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooSingleleaf() {
        return get("textures/block/bamboo_singleleaf.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooSmallLeaves() {
        return get("textures/block/bamboo_small_leaves.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooStage0() {
        return get("textures/block/bamboo_stage0.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooStalk() {
        return get("textures/block/bamboo_stalk.png");
    }

    @Override
    public @Nullable Resource<Image> blockBambooTrapdoor() {
        return get("textures/block/bamboo_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockBarrelBottom() {
        return get("textures/block/barrel_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockBarrelSide() {
        return get("textures/block/barrel_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockBarrelTop() {
        return get("textures/block/barrel_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBarrelTopOpen() {
        return get("textures/block/barrel_top_open.png");
    }

    @Override
    public @Nullable Resource<Image> blockBasaltSide() {
        return get("textures/block/basalt_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockBasaltTop() {
        return get("textures/block/basalt_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeacon() {
        return get("textures/block/beacon.png");
    }

    @Override
    public @Nullable Resource<Image> blockBedrock() {
        return get("textures/block/bedrock.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeeNestBottom() {
        return get("textures/block/bee_nest_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeeNestFront() {
        return get("textures/block/bee_nest_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeeNestFrontHoney() {
        return get("textures/block/bee_nest_front_honey.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeeNestSide() {
        return get("textures/block/bee_nest_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeeNestTop() {
        return get("textures/block/bee_nest_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeehiveEnd() {
        return get("textures/block/beehive_end.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeehiveFront() {
        return get("textures/block/beehive_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeehiveFrontHoney() {
        return get("textures/block/beehive_front_honey.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeehiveSide() {
        return get("textures/block/beehive_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeetrootsStage0() {
        return get("textures/block/beetroots_stage0.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeetrootsStage1() {
        return get("textures/block/beetroots_stage1.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeetrootsStage2() {
        return get("textures/block/beetroots_stage2.png");
    }

    @Override
    public @Nullable Resource<Image> blockBeetrootsStage3() {
        return get("textures/block/beetroots_stage3.png");
    }

    @Override
    public @Nullable Resource<Image> blockBellBottom() {
        return get("textures/block/bell_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockBellSide() {
        return get("textures/block/bell_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockBellTop() {
        return get("textures/block/bell_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBigDripleafSide() {
        return get("textures/block/big_dripleaf_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockBigDripleafStem() {
        return get("textures/block/big_dripleaf_stem.png");
    }

    @Override
    public @Nullable Resource<Image> blockBigDripleafTip() {
        return get("textures/block/big_dripleaf_tip.png");
    }

    @Override
    public @Nullable Resource<Image> blockBigDripleafTop() {
        return get("textures/block/big_dripleaf_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBirchDoorBottom() {
        return get("textures/block/birch_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockBirchDoorTop() {
        return get("textures/block/birch_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBirchLeaves() {
        return get("textures/block/birch_leaves.png");
    }

    @Override
    public @Nullable Resource<Image> blockBirchLog() {
        return get("textures/block/birch_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockBirchLogTop() {
        return get("textures/block/birch_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBirchPlanks() {
        return get("textures/block/birch_planks.png");
    }

    @Override
    public @Nullable Resource<Image> blockBirchSapling() {
        return get("textures/block/birch_sapling.png");
    }

    @Override
    public @Nullable Resource<Image> blockBirchTrapdoor() {
        return get("textures/block/birch_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlackCandle() {
        return get("textures/block/black_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlackCandleLit() {
        return get("textures/block/black_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlackConcrete() {
        return get("textures/block/black_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlackConcretePowder() {
        return get("textures/block/black_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlackGlazedTerracotta() {
        return get("textures/block/black_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlackShulkerBox() {
        return get("textures/block/black_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlackStainedGlass() {
        return get("textures/block/black_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlackStainedGlassPaneTop() {
        return get("textures/block/black_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlackTerracotta() {
        return get("textures/block/black_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlackWool() {
        return get("textures/block/black_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlackstone() {
        return get("textures/block/blackstone.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlackstoneTop() {
        return get("textures/block/blackstone_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlastFurnaceFront() {
        return get("textures/block/blast_furnace_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlastFurnaceFrontOn() {
        return get("textures/block/blast_furnace_front_on.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlastFurnaceSide() {
        return get("textures/block/blast_furnace_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlastFurnaceTop() {
        return get("textures/block/blast_furnace_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlueCandle() {
        return get("textures/block/blue_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlueCandleLit() {
        return get("textures/block/blue_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlueConcrete() {
        return get("textures/block/blue_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlueConcretePowder() {
        return get("textures/block/blue_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlueGlazedTerracotta() {
        return get("textures/block/blue_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlueIce() {
        return get("textures/block/blue_ice.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlueOrchid() {
        return get("textures/block/blue_orchid.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlueShulkerBox() {
        return get("textures/block/blue_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlueStainedGlass() {
        return get("textures/block/blue_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlueStainedGlassPaneTop() {
        return get("textures/block/blue_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlueTerracotta() {
        return get("textures/block/blue_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockBlueWool() {
        return get("textures/block/blue_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockBoneBlockSide() {
        return get("textures/block/bone_block_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockBoneBlockTop() {
        return get("textures/block/bone_block_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBookshelf() {
        return get("textures/block/bookshelf.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrainCoral() {
        return get("textures/block/brain_coral.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrainCoralBlock() {
        return get("textures/block/brain_coral_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrainCoralFan() {
        return get("textures/block/brain_coral_fan.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrewingStand() {
        return get("textures/block/brewing_stand.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrewingStandBase() {
        return get("textures/block/brewing_stand_base.png");
    }

    @Override
    public @Nullable Resource<Image> blockBricks() {
        return get("textures/block/bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrownCandle() {
        return get("textures/block/brown_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrownCandleLit() {
        return get("textures/block/brown_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrownConcrete() {
        return get("textures/block/brown_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrownConcretePowder() {
        return get("textures/block/brown_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrownGlazedTerracotta() {
        return get("textures/block/brown_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrownMushroom() {
        return get("textures/block/brown_mushroom.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrownMushroomBlock() {
        return get("textures/block/brown_mushroom_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrownShulkerBox() {
        return get("textures/block/brown_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrownStainedGlass() {
        return get("textures/block/brown_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrownStainedGlassPaneTop() {
        return get("textures/block/brown_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrownTerracotta() {
        return get("textures/block/brown_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockBrownWool() {
        return get("textures/block/brown_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockBubbleCoral() {
        return get("textures/block/bubble_coral.png");
    }

    @Override
    public @Nullable Resource<Image> blockBubbleCoralBlock() {
        return get("textures/block/bubble_coral_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockBubbleCoralFan() {
        return get("textures/block/bubble_coral_fan.png");
    }

    @Override
    public @Nullable Resource<Image> blockBuddingAmethyst() {
        return get("textures/block/budding_amethyst.png");
    }

    @Override
    public @Nullable Resource<Image> blockCactusBottom() {
        return get("textures/block/cactus_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockCactusSide() {
        return get("textures/block/cactus_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockCactusTop() {
        return get("textures/block/cactus_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockCakeBottom() {
        return get("textures/block/cake_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockCakeInner() {
        return get("textures/block/cake_inner.png");
    }

    @Override
    public @Nullable Resource<Image> blockCakeSide() {
        return get("textures/block/cake_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockCakeTop() {
        return get("textures/block/cake_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockCalcite() {
        return get("textures/block/calcite.png");
    }

    @Override
    public @Nullable Resource<Image> blockCalibratedSculkSensorAmethyst() {
        return get("textures/block/calibrated_sculk_sensor_amethyst.png");
    }

    @Override
    public @Nullable Resource<Image> blockCalibratedSculkSensorInputSide() {
        return get("textures/block/calibrated_sculk_sensor_input_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockCalibratedSculkSensorTop() {
        return get("textures/block/calibrated_sculk_sensor_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockCampfireFire() {
        return get("textures/block/campfire_fire.png");
    }

    @Override
    public @Nullable Resource<Image> blockCampfireLog() {
        return get("textures/block/campfire_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockCampfireLogLit() {
        return get("textures/block/campfire_log_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockCandle() {
        return get("textures/block/candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockCandleLit() {
        return get("textures/block/candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockCarrotsStage0() {
        return get("textures/block/carrots_stage0.png");
    }

    @Override
    public @Nullable Resource<Image> blockCarrotsStage1() {
        return get("textures/block/carrots_stage1.png");
    }

    @Override
    public @Nullable Resource<Image> blockCarrotsStage2() {
        return get("textures/block/carrots_stage2.png");
    }

    @Override
    public @Nullable Resource<Image> blockCarrotsStage3() {
        return get("textures/block/carrots_stage3.png");
    }

    @Override
    public @Nullable Resource<Image> blockCartographyTableSide1() {
        return get("textures/block/cartography_table_side1.png");
    }

    @Override
    public @Nullable Resource<Image> blockCartographyTableSide2() {
        return get("textures/block/cartography_table_side2.png");
    }

    @Override
    public @Nullable Resource<Image> blockCartographyTableSide3() {
        return get("textures/block/cartography_table_side3.png");
    }

    @Override
    public @Nullable Resource<Image> blockCartographyTableTop() {
        return get("textures/block/cartography_table_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockCarvedPumpkin() {
        return get("textures/block/carved_pumpkin.png");
    }

    @Override
    public @Nullable Resource<Image> blockCauldronBottom() {
        return get("textures/block/cauldron_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockCauldronInner() {
        return get("textures/block/cauldron_inner.png");
    }

    @Override
    public @Nullable Resource<Image> blockCauldronSide() {
        return get("textures/block/cauldron_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockCauldronTop() {
        return get("textures/block/cauldron_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockCaveVines() {
        return get("textures/block/cave_vines.png");
    }

    @Override
    public @Nullable Resource<Image> blockCaveVinesLit() {
        return get("textures/block/cave_vines_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockCaveVinesPlant() {
        return get("textures/block/cave_vines_plant.png");
    }

    @Override
    public @Nullable Resource<Image> blockCaveVinesPlantLit() {
        return get("textures/block/cave_vines_plant_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockChain() {
        return get("textures/block/chain.png");
    }

    @Override
    public @Nullable Resource<Image> blockChainCommandBlockBack() {
        return get("textures/block/chain_command_block_back.png");
    }

    @Override
    public @Nullable Resource<Image> blockChainCommandBlockConditional() {
        return get("textures/block/chain_command_block_conditional.png");
    }

    @Override
    public @Nullable Resource<Image> blockChainCommandBlockFront() {
        return get("textures/block/chain_command_block_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockChainCommandBlockSide() {
        return get("textures/block/chain_command_block_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockCherryDoorBottom() {
        return get("textures/block/cherry_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockCherryDoorTop() {
        return get("textures/block/cherry_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockCherryLeaves() {
        return get("textures/block/cherry_leaves.png");
    }

    @Override
    public @Nullable Resource<Image> blockCherryLog() {
        return get("textures/block/cherry_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockCherryLogTop() {
        return get("textures/block/cherry_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockCherryPlanks() {
        return get("textures/block/cherry_planks.png");
    }

    @Override
    public @Nullable Resource<Image> blockCherrySapling() {
        return get("textures/block/cherry_sapling.png");
    }

    @Override
    public @Nullable Resource<Image> blockCherryTrapdoor() {
        return get("textures/block/cherry_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockChippedAnvilTop() {
        return get("textures/block/chipped_anvil_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledBookshelfEmpty() {
        return get("textures/block/chiseled_bookshelf_empty.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledBookshelfOccupied() {
        return get("textures/block/chiseled_bookshelf_occupied.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledBookshelfSide() {
        return get("textures/block/chiseled_bookshelf_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledBookshelfTop() {
        return get("textures/block/chiseled_bookshelf_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledCopper() {
        return get("textures/block/chiseled_copper.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledDeepslate() {
        return get("textures/block/chiseled_deepslate.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledNetherBricks() {
        return get("textures/block/chiseled_nether_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledPolishedBlackstone() {
        return get("textures/block/chiseled_polished_blackstone.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledQuartzBlock() {
        return get("textures/block/chiseled_quartz_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledQuartzBlockTop() {
        return get("textures/block/chiseled_quartz_block_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledRedSandstone() {
        return get("textures/block/chiseled_red_sandstone.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledSandstone() {
        return get("textures/block/chiseled_sandstone.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledStoneBricks() {
        return get("textures/block/chiseled_stone_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledTuff() {
        return get("textures/block/chiseled_tuff.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledTuffBricks() {
        return get("textures/block/chiseled_tuff_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledTuffBricksTop() {
        return get("textures/block/chiseled_tuff_bricks_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockChiseledTuffTop() {
        return get("textures/block/chiseled_tuff_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockChorusFlower() {
        return get("textures/block/chorus_flower.png");
    }

    @Override
    public @Nullable Resource<Image> blockChorusFlowerDead() {
        return get("textures/block/chorus_flower_dead.png");
    }

    @Override
    public @Nullable Resource<Image> blockChorusPlant() {
        return get("textures/block/chorus_plant.png");
    }

    @Override
    public @Nullable Resource<Image> blockClay() {
        return get("textures/block/clay.png");
    }

    @Override
    public @Nullable Resource<Image> blockCoalBlock() {
        return get("textures/block/coal_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockCoalOre() {
        return get("textures/block/coal_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockCoarseDirt() {
        return get("textures/block/coarse_dirt.png");
    }

    @Override
    public @Nullable Resource<Image> blockCobbledDeepslate() {
        return get("textures/block/cobbled_deepslate.png");
    }

    @Override
    public @Nullable Resource<Image> blockCobblestone() {
        return get("textures/block/cobblestone.png");
    }

    @Override
    public @Nullable Resource<Image> blockCobweb() {
        return get("textures/block/cobweb.png");
    }

    @Override
    public @Nullable Resource<Image> blockCocoaStage0() {
        return get("textures/block/cocoa_stage0.png");
    }

    @Override
    public @Nullable Resource<Image> blockCocoaStage1() {
        return get("textures/block/cocoa_stage1.png");
    }

    @Override
    public @Nullable Resource<Image> blockCocoaStage2() {
        return get("textures/block/cocoa_stage2.png");
    }

    @Override
    public @Nullable Resource<Image> blockCommandBlockBack() {
        return get("textures/block/command_block_back.png");
    }

    @Override
    public @Nullable Resource<Image> blockCommandBlockConditional() {
        return get("textures/block/command_block_conditional.png");
    }

    @Override
    public @Nullable Resource<Image> blockCommandBlockFront() {
        return get("textures/block/command_block_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockCommandBlockSide() {
        return get("textures/block/command_block_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockComparator() {
        return get("textures/block/comparator.png");
    }

    @Override
    public @Nullable Resource<Image> blockComparatorOn() {
        return get("textures/block/comparator_on.png");
    }

    @Override
    public @Nullable Resource<Image> blockComposterBottom() {
        return get("textures/block/composter_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockComposterCompost() {
        return get("textures/block/composter_compost.png");
    }

    @Override
    public @Nullable Resource<Image> blockComposterReady() {
        return get("textures/block/composter_ready.png");
    }

    @Override
    public @Nullable Resource<Image> blockComposterSide() {
        return get("textures/block/composter_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockComposterTop() {
        return get("textures/block/composter_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockConduit() {
        return get("textures/block/conduit.png");
    }

    @Override
    public @Nullable Resource<Image> blockCopperBlock() {
        return get("textures/block/copper_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockCopperBulb() {
        return get("textures/block/copper_bulb.png");
    }

    @Override
    public @Nullable Resource<Image> blockCopperBulbLit() {
        return get("textures/block/copper_bulb_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockCopperBulbLitPowered() {
        return get("textures/block/copper_bulb_lit_powered.png");
    }

    @Override
    public @Nullable Resource<Image> blockCopperBulbPowered() {
        return get("textures/block/copper_bulb_powered.png");
    }

    @Override
    public @Nullable Resource<Image> blockCopperDoorBottom() {
        return get("textures/block/copper_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockCopperDoorTop() {
        return get("textures/block/copper_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockCopperGrate() {
        return get("textures/block/copper_grate.png");
    }

    @Override
    public @Nullable Resource<Image> blockCopperOre() {
        return get("textures/block/copper_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockCopperTrapdoor() {
        return get("textures/block/copper_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockCornflower() {
        return get("textures/block/cornflower.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrackedDeepslateBricks() {
        return get("textures/block/cracked_deepslate_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrackedDeepslateTiles() {
        return get("textures/block/cracked_deepslate_tiles.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrackedNetherBricks() {
        return get("textures/block/cracked_nether_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrackedPolishedBlackstoneBricks() {
        return get("textures/block/cracked_polished_blackstone_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrackedStoneBricks() {
        return get("textures/block/cracked_stone_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterBottom() {
        return get("textures/block/crafter_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterEast() {
        return get("textures/block/crafter_east.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterEastCrafting() {
        return get("textures/block/crafter_east_crafting.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterEastTriggered() {
        return get("textures/block/crafter_east_triggered.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterNorth() {
        return get("textures/block/crafter_north.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterNorthCrafting() {
        return get("textures/block/crafter_north_crafting.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterSouth() {
        return get("textures/block/crafter_south.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterSouthTriggered() {
        return get("textures/block/crafter_south_triggered.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterTop() {
        return get("textures/block/crafter_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterTopCrafting() {
        return get("textures/block/crafter_top_crafting.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterTopTriggered() {
        return get("textures/block/crafter_top_triggered.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterWest() {
        return get("textures/block/crafter_west.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterWestCrafting() {
        return get("textures/block/crafter_west_crafting.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrafterWestTriggered() {
        return get("textures/block/crafter_west_triggered.png");
    }

    @Override
    public @Nullable Resource<Image> blockCraftingTableFront() {
        return get("textures/block/crafting_table_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockCraftingTableSide() {
        return get("textures/block/crafting_table_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockCraftingTableTop() {
        return get("textures/block/crafting_table_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrimsonDoorBottom() {
        return get("textures/block/crimson_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrimsonDoorTop() {
        return get("textures/block/crimson_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrimsonFungus() {
        return get("textures/block/crimson_fungus.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrimsonNylium() {
        return get("textures/block/crimson_nylium.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrimsonNyliumSide() {
        return get("textures/block/crimson_nylium_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrimsonPlanks() {
        return get("textures/block/crimson_planks.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrimsonRoots() {
        return get("textures/block/crimson_roots.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrimsonRootsPot() {
        return get("textures/block/crimson_roots_pot.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrimsonStem() {
        return get("textures/block/crimson_stem.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrimsonStemTop() {
        return get("textures/block/crimson_stem_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockCrimsonTrapdoor() {
        return get("textures/block/crimson_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockCryingObsidian() {
        return get("textures/block/crying_obsidian.png");
    }

    @Override
    public @Nullable Resource<Image> blockCutCopper() {
        return get("textures/block/cut_copper.png");
    }

    @Override
    public @Nullable Resource<Image> blockCutRedSandstone() {
        return get("textures/block/cut_red_sandstone.png");
    }

    @Override
    public @Nullable Resource<Image> blockCutSandstone() {
        return get("textures/block/cut_sandstone.png");
    }

    @Override
    public @Nullable Resource<Image> blockCyanCandle() {
        return get("textures/block/cyan_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockCyanCandleLit() {
        return get("textures/block/cyan_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockCyanConcrete() {
        return get("textures/block/cyan_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockCyanConcretePowder() {
        return get("textures/block/cyan_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockCyanGlazedTerracotta() {
        return get("textures/block/cyan_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockCyanShulkerBox() {
        return get("textures/block/cyan_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockCyanStainedGlass() {
        return get("textures/block/cyan_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockCyanStainedGlassPaneTop() {
        return get("textures/block/cyan_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockCyanTerracotta() {
        return get("textures/block/cyan_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockCyanWool() {
        return get("textures/block/cyan_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockDamagedAnvilTop() {
        return get("textures/block/damaged_anvil_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockDandelion() {
        return get("textures/block/dandelion.png");
    }

    @Override
    public @Nullable Resource<Image> blockDarkOakDoorBottom() {
        return get("textures/block/dark_oak_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockDarkOakDoorTop() {
        return get("textures/block/dark_oak_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockDarkOakLeaves() {
        return get("textures/block/dark_oak_leaves.png");
    }

    @Override
    public @Nullable Resource<Image> blockDarkOakLog() {
        return get("textures/block/dark_oak_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockDarkOakLogTop() {
        return get("textures/block/dark_oak_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockDarkOakPlanks() {
        return get("textures/block/dark_oak_planks.png");
    }

    @Override
    public @Nullable Resource<Image> blockDarkOakSapling() {
        return get("textures/block/dark_oak_sapling.png");
    }

    @Override
    public @Nullable Resource<Image> blockDarkOakTrapdoor() {
        return get("textures/block/dark_oak_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockDarkPrismarine() {
        return get("textures/block/dark_prismarine.png");
    }

    @Override
    public @Nullable Resource<Image> blockDaylightDetectorInvertedTop() {
        return get("textures/block/daylight_detector_inverted_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockDaylightDetectorSide() {
        return get("textures/block/daylight_detector_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockDaylightDetectorTop() {
        return get("textures/block/daylight_detector_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadBrainCoral() {
        return get("textures/block/dead_brain_coral.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadBrainCoralBlock() {
        return get("textures/block/dead_brain_coral_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadBrainCoralFan() {
        return get("textures/block/dead_brain_coral_fan.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadBubbleCoral() {
        return get("textures/block/dead_bubble_coral.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadBubbleCoralBlock() {
        return get("textures/block/dead_bubble_coral_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadBubbleCoralFan() {
        return get("textures/block/dead_bubble_coral_fan.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadBush() {
        return get("textures/block/dead_bush.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadFireCoral() {
        return get("textures/block/dead_fire_coral.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadFireCoralBlock() {
        return get("textures/block/dead_fire_coral_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadFireCoralFan() {
        return get("textures/block/dead_fire_coral_fan.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadHornCoral() {
        return get("textures/block/dead_horn_coral.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadHornCoralBlock() {
        return get("textures/block/dead_horn_coral_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadHornCoralFan() {
        return get("textures/block/dead_horn_coral_fan.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadTubeCoral() {
        return get("textures/block/dead_tube_coral.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadTubeCoralBlock() {
        return get("textures/block/dead_tube_coral_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeadTubeCoralFan() {
        return get("textures/block/dead_tube_coral_fan.png");
    }

    @Override
    public @Nullable Resource<Image> blockDebug() {
        return get("textures/block/debug.png");
    }

    @Override
    public @Nullable Resource<Image> blockDebug2() {
        return get("textures/block/debug2.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeepslate() {
        return get("textures/block/deepslate.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeepslateBricks() {
        return get("textures/block/deepslate_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeepslateCoalOre() {
        return get("textures/block/deepslate_coal_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeepslateCopperOre() {
        return get("textures/block/deepslate_copper_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeepslateDiamondOre() {
        return get("textures/block/deepslate_diamond_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeepslateEmeraldOre() {
        return get("textures/block/deepslate_emerald_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeepslateGoldOre() {
        return get("textures/block/deepslate_gold_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeepslateIronOre() {
        return get("textures/block/deepslate_iron_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeepslateLapisOre() {
        return get("textures/block/deepslate_lapis_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeepslateRedstoneOre() {
        return get("textures/block/deepslate_redstone_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeepslateTiles() {
        return get("textures/block/deepslate_tiles.png");
    }

    @Override
    public @Nullable Resource<Image> blockDeepslateTop() {
        return get("textures/block/deepslate_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockDestroyStage0() {
        return get("textures/block/destroy_stage_0.png");
    }

    @Override
    public @Nullable Resource<Image> blockDestroyStage1() {
        return get("textures/block/destroy_stage_1.png");
    }

    @Override
    public @Nullable Resource<Image> blockDestroyStage2() {
        return get("textures/block/destroy_stage_2.png");
    }

    @Override
    public @Nullable Resource<Image> blockDestroyStage3() {
        return get("textures/block/destroy_stage_3.png");
    }

    @Override
    public @Nullable Resource<Image> blockDestroyStage4() {
        return get("textures/block/destroy_stage_4.png");
    }

    @Override
    public @Nullable Resource<Image> blockDestroyStage5() {
        return get("textures/block/destroy_stage_5.png");
    }

    @Override
    public @Nullable Resource<Image> blockDestroyStage6() {
        return get("textures/block/destroy_stage_6.png");
    }

    @Override
    public @Nullable Resource<Image> blockDestroyStage7() {
        return get("textures/block/destroy_stage_7.png");
    }

    @Override
    public @Nullable Resource<Image> blockDestroyStage8() {
        return get("textures/block/destroy_stage_8.png");
    }

    @Override
    public @Nullable Resource<Image> blockDestroyStage9() {
        return get("textures/block/destroy_stage_9.png");
    }

    @Override
    public @Nullable Resource<Image> blockDetectorRail() {
        return get("textures/block/detector_rail.png");
    }

    @Override
    public @Nullable Resource<Image> blockDetectorRailOn() {
        return get("textures/block/detector_rail_on.png");
    }

    @Override
    public @Nullable Resource<Image> blockDiamondBlock() {
        return get("textures/block/diamond_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockDiamondOre() {
        return get("textures/block/diamond_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockDiorite() {
        return get("textures/block/diorite.png");
    }

    @Override
    public @Nullable Resource<Image> blockDirt() {
        return get("textures/block/dirt.png");
    }

    @Override
    public @Nullable Resource<Image> blockDirtPathSide() {
        return get("textures/block/dirt_path_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockDirtPathTop() {
        return get("textures/block/dirt_path_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockDispenserFront() {
        return get("textures/block/dispenser_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockDispenserFrontVertical() {
        return get("textures/block/dispenser_front_vertical.png");
    }

    @Override
    public @Nullable Resource<Image> blockDragonEgg() {
        return get("textures/block/dragon_egg.png");
    }

    @Override
    public @Nullable Resource<Image> blockDriedKelpBottom() {
        return get("textures/block/dried_kelp_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockDriedKelpSide() {
        return get("textures/block/dried_kelp_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockDriedKelpTop() {
        return get("textures/block/dried_kelp_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockDripstoneBlock() {
        return get("textures/block/dripstone_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockDropperFront() {
        return get("textures/block/dropper_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockDropperFrontVertical() {
        return get("textures/block/dropper_front_vertical.png");
    }

    @Override
    public @Nullable Resource<Image> blockEmeraldBlock() {
        return get("textures/block/emerald_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockEmeraldOre() {
        return get("textures/block/emerald_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockEnchantingTableBottom() {
        return get("textures/block/enchanting_table_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockEnchantingTableSide() {
        return get("textures/block/enchanting_table_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockEnchantingTableTop() {
        return get("textures/block/enchanting_table_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockEndPortalFrameEye() {
        return get("textures/block/end_portal_frame_eye.png");
    }

    @Override
    public @Nullable Resource<Image> blockEndPortalFrameSide() {
        return get("textures/block/end_portal_frame_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockEndPortalFrameTop() {
        return get("textures/block/end_portal_frame_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockEndRod() {
        return get("textures/block/end_rod.png");
    }

    @Override
    public @Nullable Resource<Image> blockEndStone() {
        return get("textures/block/end_stone.png");
    }

    @Override
    public @Nullable Resource<Image> blockEndStoneBricks() {
        return get("textures/block/end_stone_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockExposedChiseledCopper() {
        return get("textures/block/exposed_chiseled_copper.png");
    }

    @Override
    public @Nullable Resource<Image> blockExposedCopper() {
        return get("textures/block/exposed_copper.png");
    }

    @Override
    public @Nullable Resource<Image> blockExposedCopperBulb() {
        return get("textures/block/exposed_copper_bulb.png");
    }

    @Override
    public @Nullable Resource<Image> blockExposedCopperBulbLit() {
        return get("textures/block/exposed_copper_bulb_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockExposedCopperBulbLitPowered() {
        return get("textures/block/exposed_copper_bulb_lit_powered.png");
    }

    @Override
    public @Nullable Resource<Image> blockExposedCopperBulbPowered() {
        return get("textures/block/exposed_copper_bulb_powered.png");
    }

    @Override
    public @Nullable Resource<Image> blockExposedCopperDoorBottom() {
        return get("textures/block/exposed_copper_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockExposedCopperDoorTop() {
        return get("textures/block/exposed_copper_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockExposedCopperGrate() {
        return get("textures/block/exposed_copper_grate.png");
    }

    @Override
    public @Nullable Resource<Image> blockExposedCopperTrapdoor() {
        return get("textures/block/exposed_copper_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockExposedCutCopper() {
        return get("textures/block/exposed_cut_copper.png");
    }

    @Override
    public @Nullable Resource<Image> blockFarmland() {
        return get("textures/block/farmland.png");
    }

    @Override
    public @Nullable Resource<Image> blockFarmlandMoist() {
        return get("textures/block/farmland_moist.png");
    }

    @Override
    public @Nullable Resource<Image> blockFern() {
        return get("textures/block/fern.png");
    }

    @Override
    public @Nullable Resource<Image> blockFire0() {
        return get("textures/block/fire_0.png");
    }

    @Override
    public @Nullable Resource<Image> blockFire1() {
        return get("textures/block/fire_1.png");
    }

    @Override
    public @Nullable Resource<Image> blockFireCoral() {
        return get("textures/block/fire_coral.png");
    }

    @Override
    public @Nullable Resource<Image> blockFireCoralBlock() {
        return get("textures/block/fire_coral_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockFireCoralFan() {
        return get("textures/block/fire_coral_fan.png");
    }

    @Override
    public @Nullable Resource<Image> blockFletchingTableFront() {
        return get("textures/block/fletching_table_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockFletchingTableSide() {
        return get("textures/block/fletching_table_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockFletchingTableTop() {
        return get("textures/block/fletching_table_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockFlowerPot() {
        return get("textures/block/flower_pot.png");
    }

    @Override
    public @Nullable Resource<Image> blockFloweringAzaleaLeaves() {
        return get("textures/block/flowering_azalea_leaves.png");
    }

    @Override
    public @Nullable Resource<Image> blockFloweringAzaleaSide() {
        return get("textures/block/flowering_azalea_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockFloweringAzaleaTop() {
        return get("textures/block/flowering_azalea_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockFrogspawn() {
        return get("textures/block/frogspawn.png");
    }

    @Override
    public @Nullable Resource<Image> blockFrostedIce0() {
        return get("textures/block/frosted_ice_0.png");
    }

    @Override
    public @Nullable Resource<Image> blockFrostedIce1() {
        return get("textures/block/frosted_ice_1.png");
    }

    @Override
    public @Nullable Resource<Image> blockFrostedIce2() {
        return get("textures/block/frosted_ice_2.png");
    }

    @Override
    public @Nullable Resource<Image> blockFrostedIce3() {
        return get("textures/block/frosted_ice_3.png");
    }

    @Override
    public @Nullable Resource<Image> blockFurnaceFront() {
        return get("textures/block/furnace_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockFurnaceFrontOn() {
        return get("textures/block/furnace_front_on.png");
    }

    @Override
    public @Nullable Resource<Image> blockFurnaceSide() {
        return get("textures/block/furnace_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockFurnaceTop() {
        return get("textures/block/furnace_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockGildedBlackstone() {
        return get("textures/block/gilded_blackstone.png");
    }

    @Override
    public @Nullable Resource<Image> blockGlass() {
        return get("textures/block/glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockGlassPaneTop() {
        return get("textures/block/glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockGlowItemFrame() {
        return get("textures/block/glow_item_frame.png");
    }

    @Override
    public @Nullable Resource<Image> blockGlowLichen() {
        return get("textures/block/glow_lichen.png");
    }

    @Override
    public @Nullable Resource<Image> blockGlowstone() {
        return get("textures/block/glowstone.png");
    }

    @Override
    public @Nullable Resource<Image> blockGoldBlock() {
        return get("textures/block/gold_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockGoldOre() {
        return get("textures/block/gold_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockGranite() {
        return get("textures/block/granite.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrassBlockSide() {
        return get("textures/block/grass_block_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrassBlockSideOverlay() {
        return get("textures/block/grass_block_side_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrassBlockSnow() {
        return get("textures/block/grass_block_snow.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrassBlockTop() {
        return get("textures/block/grass_block_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockGravel() {
        return get("textures/block/gravel.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrayCandle() {
        return get("textures/block/gray_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrayCandleLit() {
        return get("textures/block/gray_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrayConcrete() {
        return get("textures/block/gray_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrayConcretePowder() {
        return get("textures/block/gray_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrayGlazedTerracotta() {
        return get("textures/block/gray_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrayShulkerBox() {
        return get("textures/block/gray_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrayStainedGlass() {
        return get("textures/block/gray_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrayStainedGlassPaneTop() {
        return get("textures/block/gray_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrayTerracotta() {
        return get("textures/block/gray_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrayWool() {
        return get("textures/block/gray_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockGreenCandle() {
        return get("textures/block/green_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockGreenCandleLit() {
        return get("textures/block/green_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockGreenConcrete() {
        return get("textures/block/green_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockGreenConcretePowder() {
        return get("textures/block/green_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockGreenGlazedTerracotta() {
        return get("textures/block/green_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockGreenShulkerBox() {
        return get("textures/block/green_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockGreenStainedGlass() {
        return get("textures/block/green_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockGreenStainedGlassPaneTop() {
        return get("textures/block/green_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockGreenTerracotta() {
        return get("textures/block/green_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockGreenWool() {
        return get("textures/block/green_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrindstonePivot() {
        return get("textures/block/grindstone_pivot.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrindstoneRound() {
        return get("textures/block/grindstone_round.png");
    }

    @Override
    public @Nullable Resource<Image> blockGrindstoneSide() {
        return get("textures/block/grindstone_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockHangingRoots() {
        return get("textures/block/hanging_roots.png");
    }

    @Override
    public @Nullable Resource<Image> blockHayBlockSide() {
        return get("textures/block/hay_block_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockHayBlockTop() {
        return get("textures/block/hay_block_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockHeavyCore() {
        return get("textures/block/heavy_core.png");
    }

    @Override
    public @Nullable Resource<Image> blockHoneyBlockBottom() {
        return get("textures/block/honey_block_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockHoneyBlockSide() {
        return get("textures/block/honey_block_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockHoneyBlockTop() {
        return get("textures/block/honey_block_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockHoneycombBlock() {
        return get("textures/block/honeycomb_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockHopperInside() {
        return get("textures/block/hopper_inside.png");
    }

    @Override
    public @Nullable Resource<Image> blockHopperOutside() {
        return get("textures/block/hopper_outside.png");
    }

    @Override
    public @Nullable Resource<Image> blockHopperTop() {
        return get("textures/block/hopper_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockHornCoral() {
        return get("textures/block/horn_coral.png");
    }

    @Override
    public @Nullable Resource<Image> blockHornCoralBlock() {
        return get("textures/block/horn_coral_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockHornCoralFan() {
        return get("textures/block/horn_coral_fan.png");
    }

    @Override
    public @Nullable Resource<Image> blockIce() {
        return get("textures/block/ice.png");
    }

    @Override
    public @Nullable Resource<Image> blockIronBars() {
        return get("textures/block/iron_bars.png");
    }

    @Override
    public @Nullable Resource<Image> blockIronBlock() {
        return get("textures/block/iron_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockIronDoorBottom() {
        return get("textures/block/iron_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockIronDoorTop() {
        return get("textures/block/iron_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockIronOre() {
        return get("textures/block/iron_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockIronTrapdoor() {
        return get("textures/block/iron_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockItemFrame() {
        return get("textures/block/item_frame.png");
    }

    @Override
    public @Nullable Resource<Image> blockJackOLantern() {
        return get("textures/block/jack_o_lantern.png");
    }

    @Override
    public @Nullable Resource<Image> blockJigsawBottom() {
        return get("textures/block/jigsaw_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockJigsawLock() {
        return get("textures/block/jigsaw_lock.png");
    }

    @Override
    public @Nullable Resource<Image> blockJigsawSide() {
        return get("textures/block/jigsaw_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockJigsawTop() {
        return get("textures/block/jigsaw_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockJukeboxSide() {
        return get("textures/block/jukebox_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockJukeboxTop() {
        return get("textures/block/jukebox_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockJungleDoorBottom() {
        return get("textures/block/jungle_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockJungleDoorTop() {
        return get("textures/block/jungle_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockJungleLeaves() {
        return get("textures/block/jungle_leaves.png");
    }

    @Override
    public @Nullable Resource<Image> blockJungleLog() {
        return get("textures/block/jungle_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockJungleLogTop() {
        return get("textures/block/jungle_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockJunglePlanks() {
        return get("textures/block/jungle_planks.png");
    }

    @Override
    public @Nullable Resource<Image> blockJungleSapling() {
        return get("textures/block/jungle_sapling.png");
    }

    @Override
    public @Nullable Resource<Image> blockJungleTrapdoor() {
        return get("textures/block/jungle_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockKelp() {
        return get("textures/block/kelp.png");
    }

    @Override
    public @Nullable Resource<Image> blockKelpPlant() {
        return get("textures/block/kelp_plant.png");
    }

    @Override
    public @Nullable Resource<Image> blockLadder() {
        return get("textures/block/ladder.png");
    }

    @Override
    public @Nullable Resource<Image> blockLantern() {
        return get("textures/block/lantern.png");
    }

    @Override
    public @Nullable Resource<Image> blockLapisBlock() {
        return get("textures/block/lapis_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockLapisOre() {
        return get("textures/block/lapis_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockLargeAmethystBud() {
        return get("textures/block/large_amethyst_bud.png");
    }

    @Override
    public @Nullable Resource<Image> blockLargeFernBottom() {
        return get("textures/block/large_fern_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockLargeFernTop() {
        return get("textures/block/large_fern_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockLavaFlow() {
        return get("textures/block/lava_flow.png");
    }

    @Override
    public @Nullable Resource<Image> blockLavaStill() {
        return get("textures/block/lava_still.png");
    }

    @Override
    public @Nullable Resource<Image> blockLecternBase() {
        return get("textures/block/lectern_base.png");
    }

    @Override
    public @Nullable Resource<Image> blockLecternFront() {
        return get("textures/block/lectern_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockLecternSides() {
        return get("textures/block/lectern_sides.png");
    }

    @Override
    public @Nullable Resource<Image> blockLecternTop() {
        return get("textures/block/lectern_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockLever() {
        return get("textures/block/lever.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightBlueCandle() {
        return get("textures/block/light_blue_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightBlueCandleLit() {
        return get("textures/block/light_blue_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightBlueConcrete() {
        return get("textures/block/light_blue_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightBlueConcretePowder() {
        return get("textures/block/light_blue_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightBlueGlazedTerracotta() {
        return get("textures/block/light_blue_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightBlueShulkerBox() {
        return get("textures/block/light_blue_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightBlueStainedGlass() {
        return get("textures/block/light_blue_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightBlueStainedGlassPaneTop() {
        return get("textures/block/light_blue_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightBlueTerracotta() {
        return get("textures/block/light_blue_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightBlueWool() {
        return get("textures/block/light_blue_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightGrayCandle() {
        return get("textures/block/light_gray_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightGrayCandleLit() {
        return get("textures/block/light_gray_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightGrayConcrete() {
        return get("textures/block/light_gray_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightGrayConcretePowder() {
        return get("textures/block/light_gray_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightGrayGlazedTerracotta() {
        return get("textures/block/light_gray_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightGrayShulkerBox() {
        return get("textures/block/light_gray_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightGrayStainedGlass() {
        return get("textures/block/light_gray_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightGrayStainedGlassPaneTop() {
        return get("textures/block/light_gray_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightGrayTerracotta() {
        return get("textures/block/light_gray_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightGrayWool() {
        return get("textures/block/light_gray_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightningRod() {
        return get("textures/block/lightning_rod.png");
    }

    @Override
    public @Nullable Resource<Image> blockLightningRodOn() {
        return get("textures/block/lightning_rod_on.png");
    }

    @Override
    public @Nullable Resource<Image> blockLilacBottom() {
        return get("textures/block/lilac_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockLilacTop() {
        return get("textures/block/lilac_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockLilyOfTheValley() {
        return get("textures/block/lily_of_the_valley.png");
    }

    @Override
    public @Nullable Resource<Image> blockLilyPad() {
        return get("textures/block/lily_pad.png");
    }

    @Override
    public @Nullable Resource<Image> blockLimeCandle() {
        return get("textures/block/lime_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockLimeCandleLit() {
        return get("textures/block/lime_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockLimeConcrete() {
        return get("textures/block/lime_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockLimeConcretePowder() {
        return get("textures/block/lime_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockLimeGlazedTerracotta() {
        return get("textures/block/lime_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockLimeShulkerBox() {
        return get("textures/block/lime_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockLimeStainedGlass() {
        return get("textures/block/lime_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockLimeStainedGlassPaneTop() {
        return get("textures/block/lime_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockLimeTerracotta() {
        return get("textures/block/lime_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockLimeWool() {
        return get("textures/block/lime_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockLodestoneSide() {
        return get("textures/block/lodestone_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockLodestoneTop() {
        return get("textures/block/lodestone_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockLoomBottom() {
        return get("textures/block/loom_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockLoomFront() {
        return get("textures/block/loom_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockLoomSide() {
        return get("textures/block/loom_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockLoomTop() {
        return get("textures/block/loom_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockMagentaCandle() {
        return get("textures/block/magenta_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockMagentaCandleLit() {
        return get("textures/block/magenta_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockMagentaConcrete() {
        return get("textures/block/magenta_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockMagentaConcretePowder() {
        return get("textures/block/magenta_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockMagentaGlazedTerracotta() {
        return get("textures/block/magenta_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockMagentaShulkerBox() {
        return get("textures/block/magenta_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockMagentaStainedGlass() {
        return get("textures/block/magenta_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockMagentaStainedGlassPaneTop() {
        return get("textures/block/magenta_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockMagentaTerracotta() {
        return get("textures/block/magenta_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockMagentaWool() {
        return get("textures/block/magenta_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockMagma() {
        return get("textures/block/magma.png");
    }

    @Override
    public @Nullable Resource<Image> blockMangroveDoorBottom() {
        return get("textures/block/mangrove_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockMangroveDoorTop() {
        return get("textures/block/mangrove_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockMangroveLeaves() {
        return get("textures/block/mangrove_leaves.png");
    }

    @Override
    public @Nullable Resource<Image> blockMangroveLog() {
        return get("textures/block/mangrove_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockMangroveLogTop() {
        return get("textures/block/mangrove_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockMangrovePlanks() {
        return get("textures/block/mangrove_planks.png");
    }

    @Override
    public @Nullable Resource<Image> blockMangrovePropagule() {
        return get("textures/block/mangrove_propagule.png");
    }

    @Override
    public @Nullable Resource<Image> blockMangrovePropaguleHanging() {
        return get("textures/block/mangrove_propagule_hanging.png");
    }

    @Override
    public @Nullable Resource<Image> blockMangroveRootsSide() {
        return get("textures/block/mangrove_roots_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockMangroveRootsTop() {
        return get("textures/block/mangrove_roots_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockMangroveTrapdoor() {
        return get("textures/block/mangrove_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockMediumAmethystBud() {
        return get("textures/block/medium_amethyst_bud.png");
    }

    @Override
    public @Nullable Resource<Image> blockMelonSide() {
        return get("textures/block/melon_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockMelonStem() {
        return get("textures/block/melon_stem.png");
    }

    @Override
    public @Nullable Resource<Image> blockMelonTop() {
        return get("textures/block/melon_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockMossBlock() {
        return get("textures/block/moss_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockMossyCobblestone() {
        return get("textures/block/mossy_cobblestone.png");
    }

    @Override
    public @Nullable Resource<Image> blockMossyStoneBricks() {
        return get("textures/block/mossy_stone_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockMud() {
        return get("textures/block/mud.png");
    }

    @Override
    public @Nullable Resource<Image> blockMudBricks() {
        return get("textures/block/mud_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockMuddyMangroveRootsSide() {
        return get("textures/block/muddy_mangrove_roots_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockMuddyMangroveRootsTop() {
        return get("textures/block/muddy_mangrove_roots_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockMushroomBlockInside() {
        return get("textures/block/mushroom_block_inside.png");
    }

    @Override
    public @Nullable Resource<Image> blockMushroomStem() {
        return get("textures/block/mushroom_stem.png");
    }

    @Override
    public @Nullable Resource<Image> blockMyceliumSide() {
        return get("textures/block/mycelium_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockMyceliumTop() {
        return get("textures/block/mycelium_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockNetherBricks() {
        return get("textures/block/nether_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockNetherGoldOre() {
        return get("textures/block/nether_gold_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockNetherPortal() {
        return get("textures/block/nether_portal.png");
    }

    @Override
    public @Nullable Resource<Image> blockNetherQuartzOre() {
        return get("textures/block/nether_quartz_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockNetherSprouts() {
        return get("textures/block/nether_sprouts.png");
    }

    @Override
    public @Nullable Resource<Image> blockNetherWartBlock() {
        return get("textures/block/nether_wart_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockNetherWartStage0() {
        return get("textures/block/nether_wart_stage0.png");
    }

    @Override
    public @Nullable Resource<Image> blockNetherWartStage1() {
        return get("textures/block/nether_wart_stage1.png");
    }

    @Override
    public @Nullable Resource<Image> blockNetherWartStage2() {
        return get("textures/block/nether_wart_stage2.png");
    }

    @Override
    public @Nullable Resource<Image> blockNetheriteBlock() {
        return get("textures/block/netherite_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockNetherrack() {
        return get("textures/block/netherrack.png");
    }

    @Override
    public @Nullable Resource<Image> blockNoteBlock() {
        return get("textures/block/note_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockOakDoorBottom() {
        return get("textures/block/oak_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockOakDoorTop() {
        return get("textures/block/oak_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockOakLeaves() {
        return get("textures/block/oak_leaves.png");
    }

    @Override
    public @Nullable Resource<Image> blockOakLog() {
        return get("textures/block/oak_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockOakLogTop() {
        return get("textures/block/oak_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockOakPlanks() {
        return get("textures/block/oak_planks.png");
    }

    @Override
    public @Nullable Resource<Image> blockOakSapling() {
        return get("textures/block/oak_sapling.png");
    }

    @Override
    public @Nullable Resource<Image> blockOakTrapdoor() {
        return get("textures/block/oak_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockObserverBack() {
        return get("textures/block/observer_back.png");
    }

    @Override
    public @Nullable Resource<Image> blockObserverBackOn() {
        return get("textures/block/observer_back_on.png");
    }

    @Override
    public @Nullable Resource<Image> blockObserverFront() {
        return get("textures/block/observer_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockObserverSide() {
        return get("textures/block/observer_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockObserverTop() {
        return get("textures/block/observer_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockObsidian() {
        return get("textures/block/obsidian.png");
    }

    @Override
    public @Nullable Resource<Image> blockOchreFroglightSide() {
        return get("textures/block/ochre_froglight_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockOchreFroglightTop() {
        return get("textures/block/ochre_froglight_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockOrangeCandle() {
        return get("textures/block/orange_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockOrangeCandleLit() {
        return get("textures/block/orange_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockOrangeConcrete() {
        return get("textures/block/orange_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockOrangeConcretePowder() {
        return get("textures/block/orange_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockOrangeGlazedTerracotta() {
        return get("textures/block/orange_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockOrangeShulkerBox() {
        return get("textures/block/orange_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockOrangeStainedGlass() {
        return get("textures/block/orange_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockOrangeStainedGlassPaneTop() {
        return get("textures/block/orange_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockOrangeTerracotta() {
        return get("textures/block/orange_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockOrangeTulip() {
        return get("textures/block/orange_tulip.png");
    }

    @Override
    public @Nullable Resource<Image> blockOrangeWool() {
        return get("textures/block/orange_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockOxeyeDaisy() {
        return get("textures/block/oxeye_daisy.png");
    }

    @Override
    public @Nullable Resource<Image> blockOxidizedChiseledCopper() {
        return get("textures/block/oxidized_chiseled_copper.png");
    }

    @Override
    public @Nullable Resource<Image> blockOxidizedCopper() {
        return get("textures/block/oxidized_copper.png");
    }

    @Override
    public @Nullable Resource<Image> blockOxidizedCopperBulb() {
        return get("textures/block/oxidized_copper_bulb.png");
    }

    @Override
    public @Nullable Resource<Image> blockOxidizedCopperBulbLit() {
        return get("textures/block/oxidized_copper_bulb_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockOxidizedCopperBulbLitPowered() {
        return get("textures/block/oxidized_copper_bulb_lit_powered.png");
    }

    @Override
    public @Nullable Resource<Image> blockOxidizedCopperBulbPowered() {
        return get("textures/block/oxidized_copper_bulb_powered.png");
    }

    @Override
    public @Nullable Resource<Image> blockOxidizedCopperDoorBottom() {
        return get("textures/block/oxidized_copper_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockOxidizedCopperDoorTop() {
        return get("textures/block/oxidized_copper_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockOxidizedCopperGrate() {
        return get("textures/block/oxidized_copper_grate.png");
    }

    @Override
    public @Nullable Resource<Image> blockOxidizedCopperTrapdoor() {
        return get("textures/block/oxidized_copper_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockOxidizedCutCopper() {
        return get("textures/block/oxidized_cut_copper.png");
    }

    @Override
    public @Nullable Resource<Image> blockPackedIce() {
        return get("textures/block/packed_ice.png");
    }

    @Override
    public @Nullable Resource<Image> blockPackedMud() {
        return get("textures/block/packed_mud.png");
    }

    @Override
    public @Nullable Resource<Image> blockPearlescentFroglightSide() {
        return get("textures/block/pearlescent_froglight_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockPearlescentFroglightTop() {
        return get("textures/block/pearlescent_froglight_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockPeonyBottom() {
        return get("textures/block/peony_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockPeonyTop() {
        return get("textures/block/peony_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockPinkCandle() {
        return get("textures/block/pink_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockPinkCandleLit() {
        return get("textures/block/pink_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockPinkConcrete() {
        return get("textures/block/pink_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockPinkConcretePowder() {
        return get("textures/block/pink_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockPinkGlazedTerracotta() {
        return get("textures/block/pink_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockPinkPetals() {
        return get("textures/block/pink_petals.png");
    }

    @Override
    public @Nullable Resource<Image> blockPinkPetalsStem() {
        return get("textures/block/pink_petals_stem.png");
    }

    @Override
    public @Nullable Resource<Image> blockPinkShulkerBox() {
        return get("textures/block/pink_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockPinkStainedGlass() {
        return get("textures/block/pink_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockPinkStainedGlassPaneTop() {
        return get("textures/block/pink_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockPinkTerracotta() {
        return get("textures/block/pink_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockPinkTulip() {
        return get("textures/block/pink_tulip.png");
    }

    @Override
    public @Nullable Resource<Image> blockPinkWool() {
        return get("textures/block/pink_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockPistonBottom() {
        return get("textures/block/piston_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockPistonInner() {
        return get("textures/block/piston_inner.png");
    }

    @Override
    public @Nullable Resource<Image> blockPistonSide() {
        return get("textures/block/piston_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockPistonTop() {
        return get("textures/block/piston_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockPistonTopSticky() {
        return get("textures/block/piston_top_sticky.png");
    }

    @Override
    public @Nullable Resource<Image> blockPitcherCropBottom() {
        return get("textures/block/pitcher_crop_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockPitcherCropBottomStage1() {
        return get("textures/block/pitcher_crop_bottom_stage_1.png");
    }

    @Override
    public @Nullable Resource<Image> blockPitcherCropBottomStage2() {
        return get("textures/block/pitcher_crop_bottom_stage_2.png");
    }

    @Override
    public @Nullable Resource<Image> blockPitcherCropBottomStage3() {
        return get("textures/block/pitcher_crop_bottom_stage_3.png");
    }

    @Override
    public @Nullable Resource<Image> blockPitcherCropBottomStage4() {
        return get("textures/block/pitcher_crop_bottom_stage_4.png");
    }

    @Override
    public @Nullable Resource<Image> blockPitcherCropSide() {
        return get("textures/block/pitcher_crop_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockPitcherCropTop() {
        return get("textures/block/pitcher_crop_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockPitcherCropTopStage3() {
        return get("textures/block/pitcher_crop_top_stage_3.png");
    }

    @Override
    public @Nullable Resource<Image> blockPitcherCropTopStage4() {
        return get("textures/block/pitcher_crop_top_stage_4.png");
    }

    @Override
    public @Nullable Resource<Image> blockPodzolSide() {
        return get("textures/block/podzol_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockPodzolTop() {
        return get("textures/block/podzol_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockPointedDripstoneDownBase() {
        return get("textures/block/pointed_dripstone_down_base.png");
    }

    @Override
    public @Nullable Resource<Image> blockPointedDripstoneDownFrustum() {
        return get("textures/block/pointed_dripstone_down_frustum.png");
    }

    @Override
    public @Nullable Resource<Image> blockPointedDripstoneDownMiddle() {
        return get("textures/block/pointed_dripstone_down_middle.png");
    }

    @Override
    public @Nullable Resource<Image> blockPointedDripstoneDownTip() {
        return get("textures/block/pointed_dripstone_down_tip.png");
    }

    @Override
    public @Nullable Resource<Image> blockPointedDripstoneDownTipMerge() {
        return get("textures/block/pointed_dripstone_down_tip_merge.png");
    }

    @Override
    public @Nullable Resource<Image> blockPointedDripstoneUpBase() {
        return get("textures/block/pointed_dripstone_up_base.png");
    }

    @Override
    public @Nullable Resource<Image> blockPointedDripstoneUpFrustum() {
        return get("textures/block/pointed_dripstone_up_frustum.png");
    }

    @Override
    public @Nullable Resource<Image> blockPointedDripstoneUpMiddle() {
        return get("textures/block/pointed_dripstone_up_middle.png");
    }

    @Override
    public @Nullable Resource<Image> blockPointedDripstoneUpTip() {
        return get("textures/block/pointed_dripstone_up_tip.png");
    }

    @Override
    public @Nullable Resource<Image> blockPointedDripstoneUpTipMerge() {
        return get("textures/block/pointed_dripstone_up_tip_merge.png");
    }

    @Override
    public @Nullable Resource<Image> blockPolishedAndesite() {
        return get("textures/block/polished_andesite.png");
    }

    @Override
    public @Nullable Resource<Image> blockPolishedBasaltSide() {
        return get("textures/block/polished_basalt_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockPolishedBasaltTop() {
        return get("textures/block/polished_basalt_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockPolishedBlackstone() {
        return get("textures/block/polished_blackstone.png");
    }

    @Override
    public @Nullable Resource<Image> blockPolishedBlackstoneBricks() {
        return get("textures/block/polished_blackstone_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockPolishedDeepslate() {
        return get("textures/block/polished_deepslate.png");
    }

    @Override
    public @Nullable Resource<Image> blockPolishedDiorite() {
        return get("textures/block/polished_diorite.png");
    }

    @Override
    public @Nullable Resource<Image> blockPolishedGranite() {
        return get("textures/block/polished_granite.png");
    }

    @Override
    public @Nullable Resource<Image> blockPolishedTuff() {
        return get("textures/block/polished_tuff.png");
    }

    @Override
    public @Nullable Resource<Image> blockPoppy() {
        return get("textures/block/poppy.png");
    }

    @Override
    public @Nullable Resource<Image> blockPotatoesStage0() {
        return get("textures/block/potatoes_stage0.png");
    }

    @Override
    public @Nullable Resource<Image> blockPotatoesStage1() {
        return get("textures/block/potatoes_stage1.png");
    }

    @Override
    public @Nullable Resource<Image> blockPotatoesStage2() {
        return get("textures/block/potatoes_stage2.png");
    }

    @Override
    public @Nullable Resource<Image> blockPotatoesStage3() {
        return get("textures/block/potatoes_stage3.png");
    }

    @Override
    public @Nullable Resource<Image> blockPottedAzaleaBushPlant() {
        return get("textures/block/potted_azalea_bush_plant.png");
    }

    @Override
    public @Nullable Resource<Image> blockPottedAzaleaBushSide() {
        return get("textures/block/potted_azalea_bush_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockPottedAzaleaBushTop() {
        return get("textures/block/potted_azalea_bush_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockPottedFloweringAzaleaBushPlant() {
        return get("textures/block/potted_flowering_azalea_bush_plant.png");
    }

    @Override
    public @Nullable Resource<Image> blockPottedFloweringAzaleaBushSide() {
        return get("textures/block/potted_flowering_azalea_bush_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockPottedFloweringAzaleaBushTop() {
        return get("textures/block/potted_flowering_azalea_bush_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockPowderSnow() {
        return get("textures/block/powder_snow.png");
    }

    @Override
    public @Nullable Resource<Image> blockPoweredRail() {
        return get("textures/block/powered_rail.png");
    }

    @Override
    public @Nullable Resource<Image> blockPoweredRailOn() {
        return get("textures/block/powered_rail_on.png");
    }

    @Override
    public @Nullable Resource<Image> blockPrismarine() {
        return get("textures/block/prismarine.png");
    }

    @Override
    public @Nullable Resource<Image> blockPrismarineBricks() {
        return get("textures/block/prismarine_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockPumpkinSide() {
        return get("textures/block/pumpkin_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockPumpkinStem() {
        return get("textures/block/pumpkin_stem.png");
    }

    @Override
    public @Nullable Resource<Image> blockPumpkinTop() {
        return get("textures/block/pumpkin_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockPurpleCandle() {
        return get("textures/block/purple_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockPurpleCandleLit() {
        return get("textures/block/purple_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockPurpleConcrete() {
        return get("textures/block/purple_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockPurpleConcretePowder() {
        return get("textures/block/purple_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockPurpleGlazedTerracotta() {
        return get("textures/block/purple_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockPurpleShulkerBox() {
        return get("textures/block/purple_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockPurpleStainedGlass() {
        return get("textures/block/purple_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockPurpleStainedGlassPaneTop() {
        return get("textures/block/purple_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockPurpleTerracotta() {
        return get("textures/block/purple_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockPurpleWool() {
        return get("textures/block/purple_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockPurpurBlock() {
        return get("textures/block/purpur_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockPurpurPillar() {
        return get("textures/block/purpur_pillar.png");
    }

    @Override
    public @Nullable Resource<Image> blockPurpurPillarTop() {
        return get("textures/block/purpur_pillar_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockQuartzBlockBottom() {
        return get("textures/block/quartz_block_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockQuartzBlockSide() {
        return get("textures/block/quartz_block_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockQuartzBlockTop() {
        return get("textures/block/quartz_block_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockQuartzBricks() {
        return get("textures/block/quartz_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockQuartzPillar() {
        return get("textures/block/quartz_pillar.png");
    }

    @Override
    public @Nullable Resource<Image> blockQuartzPillarTop() {
        return get("textures/block/quartz_pillar_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockRail() {
        return get("textures/block/rail.png");
    }

    @Override
    public @Nullable Resource<Image> blockRailCorner() {
        return get("textures/block/rail_corner.png");
    }

    @Override
    public @Nullable Resource<Image> blockRawCopperBlock() {
        return get("textures/block/raw_copper_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockRawGoldBlock() {
        return get("textures/block/raw_gold_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockRawIronBlock() {
        return get("textures/block/raw_iron_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedCandle() {
        return get("textures/block/red_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedCandleLit() {
        return get("textures/block/red_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedConcrete() {
        return get("textures/block/red_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedConcretePowder() {
        return get("textures/block/red_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedGlazedTerracotta() {
        return get("textures/block/red_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedMushroom() {
        return get("textures/block/red_mushroom.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedMushroomBlock() {
        return get("textures/block/red_mushroom_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedNetherBricks() {
        return get("textures/block/red_nether_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedSand() {
        return get("textures/block/red_sand.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedSandstone() {
        return get("textures/block/red_sandstone.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedSandstoneBottom() {
        return get("textures/block/red_sandstone_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedSandstoneTop() {
        return get("textures/block/red_sandstone_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedShulkerBox() {
        return get("textures/block/red_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedStainedGlass() {
        return get("textures/block/red_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedStainedGlassPaneTop() {
        return get("textures/block/red_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedTerracotta() {
        return get("textures/block/red_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedTulip() {
        return get("textures/block/red_tulip.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedWool() {
        return get("textures/block/red_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedstoneBlock() {
        return get("textures/block/redstone_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedstoneDustDot() {
        return get("textures/block/redstone_dust_dot.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedstoneDustLine0() {
        return get("textures/block/redstone_dust_line0.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedstoneDustLine1() {
        return get("textures/block/redstone_dust_line1.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedstoneDustOverlay() {
        return get("textures/block/redstone_dust_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedstoneLamp() {
        return get("textures/block/redstone_lamp.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedstoneLampOn() {
        return get("textures/block/redstone_lamp_on.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedstoneOre() {
        return get("textures/block/redstone_ore.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedstoneTorch() {
        return get("textures/block/redstone_torch.png");
    }

    @Override
    public @Nullable Resource<Image> blockRedstoneTorchOff() {
        return get("textures/block/redstone_torch_off.png");
    }

    @Override
    public @Nullable Resource<Image> blockReinforcedDeepslateBottom() {
        return get("textures/block/reinforced_deepslate_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockReinforcedDeepslateSide() {
        return get("textures/block/reinforced_deepslate_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockReinforcedDeepslateTop() {
        return get("textures/block/reinforced_deepslate_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockRepeater() {
        return get("textures/block/repeater.png");
    }

    @Override
    public @Nullable Resource<Image> blockRepeaterOn() {
        return get("textures/block/repeater_on.png");
    }

    @Override
    public @Nullable Resource<Image> blockRepeatingCommandBlockBack() {
        return get("textures/block/repeating_command_block_back.png");
    }

    @Override
    public @Nullable Resource<Image> blockRepeatingCommandBlockConditional() {
        return get("textures/block/repeating_command_block_conditional.png");
    }

    @Override
    public @Nullable Resource<Image> blockRepeatingCommandBlockFront() {
        return get("textures/block/repeating_command_block_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockRepeatingCommandBlockSide() {
        return get("textures/block/repeating_command_block_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockRespawnAnchorBottom() {
        return get("textures/block/respawn_anchor_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockRespawnAnchorSide0() {
        return get("textures/block/respawn_anchor_side0.png");
    }

    @Override
    public @Nullable Resource<Image> blockRespawnAnchorSide1() {
        return get("textures/block/respawn_anchor_side1.png");
    }

    @Override
    public @Nullable Resource<Image> blockRespawnAnchorSide2() {
        return get("textures/block/respawn_anchor_side2.png");
    }

    @Override
    public @Nullable Resource<Image> blockRespawnAnchorSide3() {
        return get("textures/block/respawn_anchor_side3.png");
    }

    @Override
    public @Nullable Resource<Image> blockRespawnAnchorSide4() {
        return get("textures/block/respawn_anchor_side4.png");
    }

    @Override
    public @Nullable Resource<Image> blockRespawnAnchorTop() {
        return get("textures/block/respawn_anchor_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockRespawnAnchorTopOff() {
        return get("textures/block/respawn_anchor_top_off.png");
    }

    @Override
    public @Nullable Resource<Image> blockRootedDirt() {
        return get("textures/block/rooted_dirt.png");
    }

    @Override
    public @Nullable Resource<Image> blockRoseBushBottom() {
        return get("textures/block/rose_bush_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockRoseBushTop() {
        return get("textures/block/rose_bush_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSand() {
        return get("textures/block/sand.png");
    }

    @Override
    public @Nullable Resource<Image> blockSandstone() {
        return get("textures/block/sandstone.png");
    }

    @Override
    public @Nullable Resource<Image> blockSandstoneBottom() {
        return get("textures/block/sandstone_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSandstoneTop() {
        return get("textures/block/sandstone_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockScaffoldingBottom() {
        return get("textures/block/scaffolding_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockScaffoldingSide() {
        return get("textures/block/scaffolding_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockScaffoldingTop() {
        return get("textures/block/scaffolding_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculk() {
        return get("textures/block/sculk.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkCatalystBottom() {
        return get("textures/block/sculk_catalyst_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkCatalystSide() {
        return get("textures/block/sculk_catalyst_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkCatalystSideBloom() {
        return get("textures/block/sculk_catalyst_side_bloom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkCatalystTop() {
        return get("textures/block/sculk_catalyst_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkCatalystTopBloom() {
        return get("textures/block/sculk_catalyst_top_bloom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkSensorBottom() {
        return get("textures/block/sculk_sensor_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkSensorSide() {
        return get("textures/block/sculk_sensor_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkSensorTendrilActive() {
        return get("textures/block/sculk_sensor_tendril_active.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkSensorTendrilInactive() {
        return get("textures/block/sculk_sensor_tendril_inactive.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkSensorTop() {
        return get("textures/block/sculk_sensor_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkShriekerBottom() {
        return get("textures/block/sculk_shrieker_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkShriekerCanSummonInnerTop() {
        return get("textures/block/sculk_shrieker_can_summon_inner_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkShriekerInnerTop() {
        return get("textures/block/sculk_shrieker_inner_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkShriekerSide() {
        return get("textures/block/sculk_shrieker_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkShriekerTop() {
        return get("textures/block/sculk_shrieker_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSculkVein() {
        return get("textures/block/sculk_vein.png");
    }

    @Override
    public @Nullable Resource<Image> blockSeaLantern() {
        return get("textures/block/sea_lantern.png");
    }

    @Override
    public @Nullable Resource<Image> blockSeaPickle() {
        return get("textures/block/sea_pickle.png");
    }

    @Override
    public @Nullable Resource<Image> blockSeagrass() {
        return get("textures/block/seagrass.png");
    }

    @Override
    public @Nullable Resource<Image> blockShortGrass() {
        return get("textures/block/short_grass.png");
    }

    @Override
    public @Nullable Resource<Image> blockShroomlight() {
        return get("textures/block/shroomlight.png");
    }

    @Override
    public @Nullable Resource<Image> blockShulkerBox() {
        return get("textures/block/shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockSlimeBlock() {
        return get("textures/block/slime_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmallAmethystBud() {
        return get("textures/block/small_amethyst_bud.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmallDripleafSide() {
        return get("textures/block/small_dripleaf_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmallDripleafStemBottom() {
        return get("textures/block/small_dripleaf_stem_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmallDripleafStemTop() {
        return get("textures/block/small_dripleaf_stem_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmallDripleafTop() {
        return get("textures/block/small_dripleaf_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmithingTableBottom() {
        return get("textures/block/smithing_table_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmithingTableFront() {
        return get("textures/block/smithing_table_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmithingTableSide() {
        return get("textures/block/smithing_table_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmithingTableTop() {
        return get("textures/block/smithing_table_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmokerBottom() {
        return get("textures/block/smoker_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmokerFront() {
        return get("textures/block/smoker_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmokerFrontOn() {
        return get("textures/block/smoker_front_on.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmokerSide() {
        return get("textures/block/smoker_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmokerTop() {
        return get("textures/block/smoker_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmoothBasalt() {
        return get("textures/block/smooth_basalt.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmoothStone() {
        return get("textures/block/smooth_stone.png");
    }

    @Override
    public @Nullable Resource<Image> blockSmoothStoneSlabSide() {
        return get("textures/block/smooth_stone_slab_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggNotCrackedBottom() {
        return get("textures/block/sniffer_egg_not_cracked_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggNotCrackedEast() {
        return get("textures/block/sniffer_egg_not_cracked_east.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggNotCrackedNorth() {
        return get("textures/block/sniffer_egg_not_cracked_north.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggNotCrackedSouth() {
        return get("textures/block/sniffer_egg_not_cracked_south.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggNotCrackedTop() {
        return get("textures/block/sniffer_egg_not_cracked_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggNotCrackedWest() {
        return get("textures/block/sniffer_egg_not_cracked_west.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggSlightlyCrackedBottom() {
        return get("textures/block/sniffer_egg_slightly_cracked_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggSlightlyCrackedEast() {
        return get("textures/block/sniffer_egg_slightly_cracked_east.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggSlightlyCrackedNorth() {
        return get("textures/block/sniffer_egg_slightly_cracked_north.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggSlightlyCrackedSouth() {
        return get("textures/block/sniffer_egg_slightly_cracked_south.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggSlightlyCrackedTop() {
        return get("textures/block/sniffer_egg_slightly_cracked_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggSlightlyCrackedWest() {
        return get("textures/block/sniffer_egg_slightly_cracked_west.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggVeryCrackedBottom() {
        return get("textures/block/sniffer_egg_very_cracked_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggVeryCrackedEast() {
        return get("textures/block/sniffer_egg_very_cracked_east.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggVeryCrackedNorth() {
        return get("textures/block/sniffer_egg_very_cracked_north.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggVeryCrackedSouth() {
        return get("textures/block/sniffer_egg_very_cracked_south.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggVeryCrackedTop() {
        return get("textures/block/sniffer_egg_very_cracked_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnifferEggVeryCrackedWest() {
        return get("textures/block/sniffer_egg_very_cracked_west.png");
    }

    @Override
    public @Nullable Resource<Image> blockSnow() {
        return get("textures/block/snow.png");
    }

    @Override
    public @Nullable Resource<Image> blockSoulCampfireFire() {
        return get("textures/block/soul_campfire_fire.png");
    }

    @Override
    public @Nullable Resource<Image> blockSoulCampfireLogLit() {
        return get("textures/block/soul_campfire_log_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockSoulFire0() {
        return get("textures/block/soul_fire_0.png");
    }

    @Override
    public @Nullable Resource<Image> blockSoulFire1() {
        return get("textures/block/soul_fire_1.png");
    }

    @Override
    public @Nullable Resource<Image> blockSoulLantern() {
        return get("textures/block/soul_lantern.png");
    }

    @Override
    public @Nullable Resource<Image> blockSoulSand() {
        return get("textures/block/soul_sand.png");
    }

    @Override
    public @Nullable Resource<Image> blockSoulSoil() {
        return get("textures/block/soul_soil.png");
    }

    @Override
    public @Nullable Resource<Image> blockSoulTorch() {
        return get("textures/block/soul_torch.png");
    }

    @Override
    public @Nullable Resource<Image> blockSpawner() {
        return get("textures/block/spawner.png");
    }

    @Override
    public @Nullable Resource<Image> blockSponge() {
        return get("textures/block/sponge.png");
    }

    @Override
    public @Nullable Resource<Image> blockSporeBlossom() {
        return get("textures/block/spore_blossom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSporeBlossomBase() {
        return get("textures/block/spore_blossom_base.png");
    }

    @Override
    public @Nullable Resource<Image> blockSpruceDoorBottom() {
        return get("textures/block/spruce_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSpruceDoorTop() {
        return get("textures/block/spruce_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSpruceLeaves() {
        return get("textures/block/spruce_leaves.png");
    }

    @Override
    public @Nullable Resource<Image> blockSpruceLog() {
        return get("textures/block/spruce_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockSpruceLogTop() {
        return get("textures/block/spruce_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSprucePlanks() {
        return get("textures/block/spruce_planks.png");
    }

    @Override
    public @Nullable Resource<Image> blockSpruceSapling() {
        return get("textures/block/spruce_sapling.png");
    }

    @Override
    public @Nullable Resource<Image> blockSpruceTrapdoor() {
        return get("textures/block/spruce_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockStone() {
        return get("textures/block/stone.png");
    }

    @Override
    public @Nullable Resource<Image> blockStoneBricks() {
        return get("textures/block/stone_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockStonecutterBottom() {
        return get("textures/block/stonecutter_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockStonecutterSaw() {
        return get("textures/block/stonecutter_saw.png");
    }

    @Override
    public @Nullable Resource<Image> blockStonecutterSide() {
        return get("textures/block/stonecutter_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockStonecutterTop() {
        return get("textures/block/stonecutter_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedAcaciaLog() {
        return get("textures/block/stripped_acacia_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedAcaciaLogTop() {
        return get("textures/block/stripped_acacia_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedBambooBlock() {
        return get("textures/block/stripped_bamboo_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedBambooBlockTop() {
        return get("textures/block/stripped_bamboo_block_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedBirchLog() {
        return get("textures/block/stripped_birch_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedBirchLogTop() {
        return get("textures/block/stripped_birch_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedCherryLog() {
        return get("textures/block/stripped_cherry_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedCherryLogTop() {
        return get("textures/block/stripped_cherry_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedCrimsonStem() {
        return get("textures/block/stripped_crimson_stem.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedCrimsonStemTop() {
        return get("textures/block/stripped_crimson_stem_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedDarkOakLog() {
        return get("textures/block/stripped_dark_oak_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedDarkOakLogTop() {
        return get("textures/block/stripped_dark_oak_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedJungleLog() {
        return get("textures/block/stripped_jungle_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedJungleLogTop() {
        return get("textures/block/stripped_jungle_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedMangroveLog() {
        return get("textures/block/stripped_mangrove_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedMangroveLogTop() {
        return get("textures/block/stripped_mangrove_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedOakLog() {
        return get("textures/block/stripped_oak_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedOakLogTop() {
        return get("textures/block/stripped_oak_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedSpruceLog() {
        return get("textures/block/stripped_spruce_log.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedSpruceLogTop() {
        return get("textures/block/stripped_spruce_log_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedWarpedStem() {
        return get("textures/block/stripped_warped_stem.png");
    }

    @Override
    public @Nullable Resource<Image> blockStrippedWarpedStemTop() {
        return get("textures/block/stripped_warped_stem_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockStructureBlock() {
        return get("textures/block/structure_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockStructureBlockCorner() {
        return get("textures/block/structure_block_corner.png");
    }

    @Override
    public @Nullable Resource<Image> blockStructureBlockData() {
        return get("textures/block/structure_block_data.png");
    }

    @Override
    public @Nullable Resource<Image> blockStructureBlockLoad() {
        return get("textures/block/structure_block_load.png");
    }

    @Override
    public @Nullable Resource<Image> blockStructureBlockSave() {
        return get("textures/block/structure_block_save.png");
    }

    @Override
    public @Nullable Resource<Image> blockSugarCane() {
        return get("textures/block/sugar_cane.png");
    }

    @Override
    public @Nullable Resource<Image> blockSunflowerBack() {
        return get("textures/block/sunflower_back.png");
    }

    @Override
    public @Nullable Resource<Image> blockSunflowerBottom() {
        return get("textures/block/sunflower_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockSunflowerFront() {
        return get("textures/block/sunflower_front.png");
    }

    @Override
    public @Nullable Resource<Image> blockSunflowerTop() {
        return get("textures/block/sunflower_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockSuspiciousGravel0() {
        return get("textures/block/suspicious_gravel_0.png");
    }

    @Override
    public @Nullable Resource<Image> blockSuspiciousGravel1() {
        return get("textures/block/suspicious_gravel_1.png");
    }

    @Override
    public @Nullable Resource<Image> blockSuspiciousGravel2() {
        return get("textures/block/suspicious_gravel_2.png");
    }

    @Override
    public @Nullable Resource<Image> blockSuspiciousGravel3() {
        return get("textures/block/suspicious_gravel_3.png");
    }

    @Override
    public @Nullable Resource<Image> blockSuspiciousSand0() {
        return get("textures/block/suspicious_sand_0.png");
    }

    @Override
    public @Nullable Resource<Image> blockSuspiciousSand1() {
        return get("textures/block/suspicious_sand_1.png");
    }

    @Override
    public @Nullable Resource<Image> blockSuspiciousSand2() {
        return get("textures/block/suspicious_sand_2.png");
    }

    @Override
    public @Nullable Resource<Image> blockSuspiciousSand3() {
        return get("textures/block/suspicious_sand_3.png");
    }

    @Override
    public @Nullable Resource<Image> blockSweetBerryBushStage0() {
        return get("textures/block/sweet_berry_bush_stage0.png");
    }

    @Override
    public @Nullable Resource<Image> blockSweetBerryBushStage1() {
        return get("textures/block/sweet_berry_bush_stage1.png");
    }

    @Override
    public @Nullable Resource<Image> blockSweetBerryBushStage2() {
        return get("textures/block/sweet_berry_bush_stage2.png");
    }

    @Override
    public @Nullable Resource<Image> blockSweetBerryBushStage3() {
        return get("textures/block/sweet_berry_bush_stage3.png");
    }

    @Override
    public @Nullable Resource<Image> blockTallGrassBottom() {
        return get("textures/block/tall_grass_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockTallGrassTop() {
        return get("textures/block/tall_grass_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockTallSeagrassBottom() {
        return get("textures/block/tall_seagrass_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockTallSeagrassTop() {
        return get("textures/block/tall_seagrass_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockTargetSide() {
        return get("textures/block/target_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockTargetTop() {
        return get("textures/block/target_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockTerracotta() {
        return get("textures/block/terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockTintedGlass() {
        return get("textures/block/tinted_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockTntBottom() {
        return get("textures/block/tnt_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockTntSide() {
        return get("textures/block/tnt_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockTntTop() {
        return get("textures/block/tnt_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockTorch() {
        return get("textures/block/torch.png");
    }

    @Override
    public @Nullable Resource<Image> blockTorchflower() {
        return get("textures/block/torchflower.png");
    }

    @Override
    public @Nullable Resource<Image> blockTorchflowerCropStage0() {
        return get("textures/block/torchflower_crop_stage0.png");
    }

    @Override
    public @Nullable Resource<Image> blockTorchflowerCropStage1() {
        return get("textures/block/torchflower_crop_stage1.png");
    }

    @Override
    public @Nullable Resource<Image> blockTrialSpawnerBottom() {
        return get("textures/block/trial_spawner_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockTrialSpawnerSideActive() {
        return get("textures/block/trial_spawner_side_active.png");
    }

    @Override
    public @Nullable Resource<Image> blockTrialSpawnerSideActiveOminous() {
        return get("textures/block/trial_spawner_side_active_ominous.png");
    }

    @Override
    public @Nullable Resource<Image> blockTrialSpawnerSideInactive() {
        return get("textures/block/trial_spawner_side_inactive.png");
    }

    @Override
    public @Nullable Resource<Image> blockTrialSpawnerSideInactiveOminous() {
        return get("textures/block/trial_spawner_side_inactive_ominous.png");
    }

    @Override
    public @Nullable Resource<Image> blockTrialSpawnerTopActive() {
        return get("textures/block/trial_spawner_top_active.png");
    }

    @Override
    public @Nullable Resource<Image> blockTrialSpawnerTopActiveOminous() {
        return get("textures/block/trial_spawner_top_active_ominous.png");
    }

    @Override
    public @Nullable Resource<Image> blockTrialSpawnerTopEjectingReward() {
        return get("textures/block/trial_spawner_top_ejecting_reward.png");
    }

    @Override
    public @Nullable Resource<Image> blockTrialSpawnerTopEjectingRewardOminous() {
        return get("textures/block/trial_spawner_top_ejecting_reward_ominous.png");
    }

    @Override
    public @Nullable Resource<Image> blockTrialSpawnerTopInactive() {
        return get("textures/block/trial_spawner_top_inactive.png");
    }

    @Override
    public @Nullable Resource<Image> blockTrialSpawnerTopInactiveOminous() {
        return get("textures/block/trial_spawner_top_inactive_ominous.png");
    }

    @Override
    public @Nullable Resource<Image> blockTripwire() {
        return get("textures/block/tripwire.png");
    }

    @Override
    public @Nullable Resource<Image> blockTripwireHook() {
        return get("textures/block/tripwire_hook.png");
    }

    @Override
    public @Nullable Resource<Image> blockTubeCoral() {
        return get("textures/block/tube_coral.png");
    }

    @Override
    public @Nullable Resource<Image> blockTubeCoralBlock() {
        return get("textures/block/tube_coral_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockTubeCoralFan() {
        return get("textures/block/tube_coral_fan.png");
    }

    @Override
    public @Nullable Resource<Image> blockTuff() {
        return get("textures/block/tuff.png");
    }

    @Override
    public @Nullable Resource<Image> blockTuffBricks() {
        return get("textures/block/tuff_bricks.png");
    }

    @Override
    public @Nullable Resource<Image> blockTurtleEgg() {
        return get("textures/block/turtle_egg.png");
    }

    @Override
    public @Nullable Resource<Image> blockTurtleEggSlightlyCracked() {
        return get("textures/block/turtle_egg_slightly_cracked.png");
    }

    @Override
    public @Nullable Resource<Image> blockTurtleEggVeryCracked() {
        return get("textures/block/turtle_egg_very_cracked.png");
    }

    @Override
    public @Nullable Resource<Image> blockTwistingVines() {
        return get("textures/block/twisting_vines.png");
    }

    @Override
    public @Nullable Resource<Image> blockTwistingVinesPlant() {
        return get("textures/block/twisting_vines_plant.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultBottom() {
        return get("textures/block/vault_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultBottomOminous() {
        return get("textures/block/vault_bottom_ominous.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultFrontEjecting() {
        return get("textures/block/vault_front_ejecting.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultFrontEjectingOminous() {
        return get("textures/block/vault_front_ejecting_ominous.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultFrontOff() {
        return get("textures/block/vault_front_off.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultFrontOffOminous() {
        return get("textures/block/vault_front_off_ominous.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultFrontOn() {
        return get("textures/block/vault_front_on.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultFrontOnOminous() {
        return get("textures/block/vault_front_on_ominous.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultSideOff() {
        return get("textures/block/vault_side_off.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultSideOffOminous() {
        return get("textures/block/vault_side_off_ominous.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultSideOn() {
        return get("textures/block/vault_side_on.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultSideOnOminous() {
        return get("textures/block/vault_side_on_ominous.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultTop() {
        return get("textures/block/vault_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultTopEjecting() {
        return get("textures/block/vault_top_ejecting.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultTopEjectingOminous() {
        return get("textures/block/vault_top_ejecting_ominous.png");
    }

    @Override
    public @Nullable Resource<Image> blockVaultTopOminous() {
        return get("textures/block/vault_top_ominous.png");
    }

    @Override
    public @Nullable Resource<Image> blockVerdantFroglightSide() {
        return get("textures/block/verdant_froglight_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockVerdantFroglightTop() {
        return get("textures/block/verdant_froglight_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockVine() {
        return get("textures/block/vine.png");
    }

    @Override
    public @Nullable Resource<Image> blockWarpedDoorBottom() {
        return get("textures/block/warped_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockWarpedDoorTop() {
        return get("textures/block/warped_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockWarpedFungus() {
        return get("textures/block/warped_fungus.png");
    }

    @Override
    public @Nullable Resource<Image> blockWarpedNylium() {
        return get("textures/block/warped_nylium.png");
    }

    @Override
    public @Nullable Resource<Image> blockWarpedNyliumSide() {
        return get("textures/block/warped_nylium_side.png");
    }

    @Override
    public @Nullable Resource<Image> blockWarpedPlanks() {
        return get("textures/block/warped_planks.png");
    }

    @Override
    public @Nullable Resource<Image> blockWarpedRoots() {
        return get("textures/block/warped_roots.png");
    }

    @Override
    public @Nullable Resource<Image> blockWarpedRootsPot() {
        return get("textures/block/warped_roots_pot.png");
    }

    @Override
    public @Nullable Resource<Image> blockWarpedStem() {
        return get("textures/block/warped_stem.png");
    }

    @Override
    public @Nullable Resource<Image> blockWarpedStemTop() {
        return get("textures/block/warped_stem_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockWarpedTrapdoor() {
        return get("textures/block/warped_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockWarpedWartBlock() {
        return get("textures/block/warped_wart_block.png");
    }

    @Override
    public @Nullable Resource<Image> blockWaterFlow() {
        return get("textures/block/water_flow.png");
    }

    @Override
    public @Nullable Resource<Image> blockWaterOverlay() {
        return get("textures/block/water_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> blockWaterStill() {
        return get("textures/block/water_still.png");
    }

    @Override
    public @Nullable Resource<Image> blockWeatheredChiseledCopper() {
        return get("textures/block/weathered_chiseled_copper.png");
    }

    @Override
    public @Nullable Resource<Image> blockWeatheredCopper() {
        return get("textures/block/weathered_copper.png");
    }

    @Override
    public @Nullable Resource<Image> blockWeatheredCopperBulb() {
        return get("textures/block/weathered_copper_bulb.png");
    }

    @Override
    public @Nullable Resource<Image> blockWeatheredCopperBulbLit() {
        return get("textures/block/weathered_copper_bulb_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockWeatheredCopperBulbLitPowered() {
        return get("textures/block/weathered_copper_bulb_lit_powered.png");
    }

    @Override
    public @Nullable Resource<Image> blockWeatheredCopperBulbPowered() {
        return get("textures/block/weathered_copper_bulb_powered.png");
    }

    @Override
    public @Nullable Resource<Image> blockWeatheredCopperDoorBottom() {
        return get("textures/block/weathered_copper_door_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> blockWeatheredCopperDoorTop() {
        return get("textures/block/weathered_copper_door_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockWeatheredCopperGrate() {
        return get("textures/block/weathered_copper_grate.png");
    }

    @Override
    public @Nullable Resource<Image> blockWeatheredCopperTrapdoor() {
        return get("textures/block/weathered_copper_trapdoor.png");
    }

    @Override
    public @Nullable Resource<Image> blockWeatheredCutCopper() {
        return get("textures/block/weathered_cut_copper.png");
    }

    @Override
    public @Nullable Resource<Image> blockWeepingVines() {
        return get("textures/block/weeping_vines.png");
    }

    @Override
    public @Nullable Resource<Image> blockWeepingVinesPlant() {
        return get("textures/block/weeping_vines_plant.png");
    }

    @Override
    public @Nullable Resource<Image> blockWetSponge() {
        return get("textures/block/wet_sponge.png");
    }

    @Override
    public @Nullable Resource<Image> blockWheatStage0() {
        return get("textures/block/wheat_stage0.png");
    }

    @Override
    public @Nullable Resource<Image> blockWheatStage1() {
        return get("textures/block/wheat_stage1.png");
    }

    @Override
    public @Nullable Resource<Image> blockWheatStage2() {
        return get("textures/block/wheat_stage2.png");
    }

    @Override
    public @Nullable Resource<Image> blockWheatStage3() {
        return get("textures/block/wheat_stage3.png");
    }

    @Override
    public @Nullable Resource<Image> blockWheatStage4() {
        return get("textures/block/wheat_stage4.png");
    }

    @Override
    public @Nullable Resource<Image> blockWheatStage5() {
        return get("textures/block/wheat_stage5.png");
    }

    @Override
    public @Nullable Resource<Image> blockWheatStage6() {
        return get("textures/block/wheat_stage6.png");
    }

    @Override
    public @Nullable Resource<Image> blockWheatStage7() {
        return get("textures/block/wheat_stage7.png");
    }

    @Override
    public @Nullable Resource<Image> blockWhiteCandle() {
        return get("textures/block/white_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockWhiteCandleLit() {
        return get("textures/block/white_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockWhiteConcrete() {
        return get("textures/block/white_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockWhiteConcretePowder() {
        return get("textures/block/white_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockWhiteGlazedTerracotta() {
        return get("textures/block/white_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockWhiteShulkerBox() {
        return get("textures/block/white_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockWhiteStainedGlass() {
        return get("textures/block/white_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockWhiteStainedGlassPaneTop() {
        return get("textures/block/white_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockWhiteTerracotta() {
        return get("textures/block/white_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockWhiteTulip() {
        return get("textures/block/white_tulip.png");
    }

    @Override
    public @Nullable Resource<Image> blockWhiteWool() {
        return get("textures/block/white_wool.png");
    }

    @Override
    public @Nullable Resource<Image> blockWitherRose() {
        return get("textures/block/wither_rose.png");
    }

    @Override
    public @Nullable Resource<Image> blockYellowCandle() {
        return get("textures/block/yellow_candle.png");
    }

    @Override
    public @Nullable Resource<Image> blockYellowCandleLit() {
        return get("textures/block/yellow_candle_lit.png");
    }

    @Override
    public @Nullable Resource<Image> blockYellowConcrete() {
        return get("textures/block/yellow_concrete.png");
    }

    @Override
    public @Nullable Resource<Image> blockYellowConcretePowder() {
        return get("textures/block/yellow_concrete_powder.png");
    }

    @Override
    public @Nullable Resource<Image> blockYellowGlazedTerracotta() {
        return get("textures/block/yellow_glazed_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockYellowShulkerBox() {
        return get("textures/block/yellow_shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> blockYellowStainedGlass() {
        return get("textures/block/yellow_stained_glass.png");
    }

    @Override
    public @Nullable Resource<Image> blockYellowStainedGlassPaneTop() {
        return get("textures/block/yellow_stained_glass_pane_top.png");
    }

    @Override
    public @Nullable Resource<Image> blockYellowTerracotta() {
        return get("textures/block/yellow_terracotta.png");
    }

    @Override
    public @Nullable Resource<Image> blockYellowWool() {
        return get("textures/block/yellow_wool.png");
    }

    @Override
    public @Nullable Resource<Image> colormapFoliage() {
        return get("textures/colormap/foliage.png");
    }

    @Override
    public @Nullable Resource<Image> colormapGrass() {
        return get("textures/colormap/grass.png");
    }

    @Override
    public @Nullable Resource<Image> effectDither() {
        return get("textures/effect/dither.png");
    }

    @Override
    public @Nullable Resource<Image> entityAllayAllay() {
        return get("textures/entity/allay/allay.png");
    }

    @Override
    public @Nullable Resource<Image> entityArmadillo() {
        return get("textures/entity/armadillo.png");
    }

    @Override
    public @Nullable Resource<Image> entityArmorstandWood() {
        return get("textures/entity/armorstand/wood.png");
    }

    @Override
    public @Nullable Resource<Image> entityAxolotlAxolotlBlue() {
        return get("textures/entity/axolotl/axolotl_blue.png");
    }

    @Override
    public @Nullable Resource<Image> entityAxolotlAxolotlCyan() {
        return get("textures/entity/axolotl/axolotl_cyan.png");
    }

    @Override
    public @Nullable Resource<Image> entityAxolotlAxolotlGold() {
        return get("textures/entity/axolotl/axolotl_gold.png");
    }

    @Override
    public @Nullable Resource<Image> entityAxolotlAxolotlLucy() {
        return get("textures/entity/axolotl/axolotl_lucy.png");
    }

    @Override
    public @Nullable Resource<Image> entityAxolotlAxolotlWild() {
        return get("textures/entity/axolotl/axolotl_wild.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerBase() {
        return get("textures/entity/banner/base.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerBorder() {
        return get("textures/entity/banner/border.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerBricks() {
        return get("textures/entity/banner/bricks.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerCircle() {
        return get("textures/entity/banner/circle.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerCreeper() {
        return get("textures/entity/banner/creeper.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerCross() {
        return get("textures/entity/banner/cross.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerCurlyBorder() {
        return get("textures/entity/banner/curly_border.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerDiagonalLeft() {
        return get("textures/entity/banner/diagonal_left.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerDiagonalRight() {
        return get("textures/entity/banner/diagonal_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerDiagonalUpLeft() {
        return get("textures/entity/banner/diagonal_up_left.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerDiagonalUpRight() {
        return get("textures/entity/banner/diagonal_up_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerFlow() {
        return get("textures/entity/banner/flow.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerFlower() {
        return get("textures/entity/banner/flower.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerGlobe() {
        return get("textures/entity/banner/globe.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerGradient() {
        return get("textures/entity/banner/gradient.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerGradientUp() {
        return get("textures/entity/banner/gradient_up.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerGuster() {
        return get("textures/entity/banner/guster.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerHalfHorizontal() {
        return get("textures/entity/banner/half_horizontal.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerHalfHorizontalBottom() {
        return get("textures/entity/banner/half_horizontal_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerHalfVertical() {
        return get("textures/entity/banner/half_vertical.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerHalfVerticalRight() {
        return get("textures/entity/banner/half_vertical_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerMojang() {
        return get("textures/entity/banner/mojang.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerPiglin() {
        return get("textures/entity/banner/piglin.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerRhombus() {
        return get("textures/entity/banner/rhombus.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerSkull() {
        return get("textures/entity/banner/skull.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerSmallStripes() {
        return get("textures/entity/banner/small_stripes.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerSquareBottomLeft() {
        return get("textures/entity/banner/square_bottom_left.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerSquareBottomRight() {
        return get("textures/entity/banner/square_bottom_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerSquareTopLeft() {
        return get("textures/entity/banner/square_top_left.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerSquareTopRight() {
        return get("textures/entity/banner/square_top_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerStraightCross() {
        return get("textures/entity/banner/straight_cross.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerStripeBottom() {
        return get("textures/entity/banner/stripe_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerStripeCenter() {
        return get("textures/entity/banner/stripe_center.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerStripeDownleft() {
        return get("textures/entity/banner/stripe_downleft.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerStripeDownright() {
        return get("textures/entity/banner/stripe_downright.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerStripeLeft() {
        return get("textures/entity/banner/stripe_left.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerStripeMiddle() {
        return get("textures/entity/banner/stripe_middle.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerStripeRight() {
        return get("textures/entity/banner/stripe_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerStripeTop() {
        return get("textures/entity/banner/stripe_top.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerTriangleBottom() {
        return get("textures/entity/banner/triangle_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerTriangleTop() {
        return get("textures/entity/banner/triangle_top.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerTrianglesBottom() {
        return get("textures/entity/banner/triangles_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerTrianglesTop() {
        return get("textures/entity/banner/triangles_top.png");
    }

    @Override
    public @Nullable Resource<Image> entityBannerBase_2() {
        return get("textures/entity/banner_base.png");
    }

    @Override
    public @Nullable Resource<Image> entityBat() {
        return get("textures/entity/bat.png");
    }

    @Override
    public @Nullable Resource<Image> entityBeaconBeam() {
        return get("textures/entity/beacon_beam.png");
    }

    @Override
    public @Nullable Resource<Image> entityBearPolarbear() {
        return get("textures/entity/bear/polarbear.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedBlack() {
        return get("textures/entity/bed/black.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedBlue() {
        return get("textures/entity/bed/blue.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedBrown() {
        return get("textures/entity/bed/brown.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedCyan() {
        return get("textures/entity/bed/cyan.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedGray() {
        return get("textures/entity/bed/gray.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedGreen() {
        return get("textures/entity/bed/green.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedLightBlue() {
        return get("textures/entity/bed/light_blue.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedLightGray() {
        return get("textures/entity/bed/light_gray.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedLime() {
        return get("textures/entity/bed/lime.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedMagenta() {
        return get("textures/entity/bed/magenta.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedOrange() {
        return get("textures/entity/bed/orange.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedPink() {
        return get("textures/entity/bed/pink.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedPurple() {
        return get("textures/entity/bed/purple.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedRed() {
        return get("textures/entity/bed/red.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedWhite() {
        return get("textures/entity/bed/white.png");
    }

    @Override
    public @Nullable Resource<Image> entityBedYellow() {
        return get("textures/entity/bed/yellow.png");
    }

    @Override
    public @Nullable Resource<Image> entityBeeBee() {
        return get("textures/entity/bee/bee.png");
    }

    @Override
    public @Nullable Resource<Image> entityBeeBeeAngry() {
        return get("textures/entity/bee/bee_angry.png");
    }

    @Override
    public @Nullable Resource<Image> entityBeeBeeAngryNectar() {
        return get("textures/entity/bee/bee_angry_nectar.png");
    }

    @Override
    public @Nullable Resource<Image> entityBeeBeeNectar() {
        return get("textures/entity/bee/bee_nectar.png");
    }

    @Override
    public @Nullable Resource<Image> entityBeeBeeStinger() {
        return get("textures/entity/bee/bee_stinger.png");
    }

    @Override
    public @Nullable Resource<Image> entityBellBellBody() {
        return get("textures/entity/bell/bell_body.png");
    }

    @Override
    public @Nullable Resource<Image> entityBlaze() {
        return get("textures/entity/blaze.png");
    }

    @Override
    public @Nullable Resource<Image> entityBoatAcacia() {
        return get("textures/entity/boat/acacia.png");
    }

    @Override
    public @Nullable Resource<Image> entityBoatBamboo() {
        return get("textures/entity/boat/bamboo.png");
    }

    @Override
    public @Nullable Resource<Image> entityBoatBirch() {
        return get("textures/entity/boat/birch.png");
    }

    @Override
    public @Nullable Resource<Image> entityBoatCherry() {
        return get("textures/entity/boat/cherry.png");
    }

    @Override
    public @Nullable Resource<Image> entityBoatDarkOak() {
        return get("textures/entity/boat/dark_oak.png");
    }

    @Override
    public @Nullable Resource<Image> entityBoatJungle() {
        return get("textures/entity/boat/jungle.png");
    }

    @Override
    public @Nullable Resource<Image> entityBoatMangrove() {
        return get("textures/entity/boat/mangrove.png");
    }

    @Override
    public @Nullable Resource<Image> entityBoatOak() {
        return get("textures/entity/boat/oak.png");
    }

    @Override
    public @Nullable Resource<Image> entityBoatSpruce() {
        return get("textures/entity/boat/spruce.png");
    }

    @Override
    public @Nullable Resource<Image> entityBreezeBreeze() {
        return get("textures/entity/breeze/breeze.png");
    }

    @Override
    public @Nullable Resource<Image> entityBreezeBreezeEyes() {
        return get("textures/entity/breeze/breeze_eyes.png");
    }

    @Override
    public @Nullable Resource<Image> entityBreezeBreezeWind() {
        return get("textures/entity/breeze/breeze_wind.png");
    }

    @Override
    public @Nullable Resource<Image> entityCamelCamel() {
        return get("textures/entity/camel/camel.png");
    }

    @Override
    public @Nullable Resource<Image> entityCatAllBlack() {
        return get("textures/entity/cat/all_black.png");
    }

    @Override
    public @Nullable Resource<Image> entityCatBlack() {
        return get("textures/entity/cat/black.png");
    }

    @Override
    public @Nullable Resource<Image> entityCatBritishShorthair() {
        return get("textures/entity/cat/british_shorthair.png");
    }

    @Override
    public @Nullable Resource<Image> entityCatCalico() {
        return get("textures/entity/cat/calico.png");
    }

    @Override
    public @Nullable Resource<Image> entityCatCatCollar() {
        return get("textures/entity/cat/cat_collar.png");
    }

    @Override
    public @Nullable Resource<Image> entityCatJellie() {
        return get("textures/entity/cat/jellie.png");
    }

    @Override
    public @Nullable Resource<Image> entityCatOcelot() {
        return get("textures/entity/cat/ocelot.png");
    }

    @Override
    public @Nullable Resource<Image> entityCatPersian() {
        return get("textures/entity/cat/persian.png");
    }

    @Override
    public @Nullable Resource<Image> entityCatRagdoll() {
        return get("textures/entity/cat/ragdoll.png");
    }

    @Override
    public @Nullable Resource<Image> entityCatRed() {
        return get("textures/entity/cat/red.png");
    }

    @Override
    public @Nullable Resource<Image> entityCatSiamese() {
        return get("textures/entity/cat/siamese.png");
    }

    @Override
    public @Nullable Resource<Image> entityCatTabby() {
        return get("textures/entity/cat/tabby.png");
    }

    @Override
    public @Nullable Resource<Image> entityCatWhite() {
        return get("textures/entity/cat/white.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestChristmas() {
        return get("textures/entity/chest/christmas.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestChristmasLeft() {
        return get("textures/entity/chest/christmas_left.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestChristmasRight() {
        return get("textures/entity/chest/christmas_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestEnder() {
        return get("textures/entity/chest/ender.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestNormal() {
        return get("textures/entity/chest/normal.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestNormalLeft() {
        return get("textures/entity/chest/normal_left.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestNormalRight() {
        return get("textures/entity/chest/normal_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestTrapped() {
        return get("textures/entity/chest/trapped.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestTrappedLeft() {
        return get("textures/entity/chest/trapped_left.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestTrappedRight() {
        return get("textures/entity/chest/trapped_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestBoatAcacia() {
        return get("textures/entity/chest_boat/acacia.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestBoatBamboo() {
        return get("textures/entity/chest_boat/bamboo.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestBoatBirch() {
        return get("textures/entity/chest_boat/birch.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestBoatCherry() {
        return get("textures/entity/chest_boat/cherry.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestBoatDarkOak() {
        return get("textures/entity/chest_boat/dark_oak.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestBoatJungle() {
        return get("textures/entity/chest_boat/jungle.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestBoatMangrove() {
        return get("textures/entity/chest_boat/mangrove.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestBoatOak() {
        return get("textures/entity/chest_boat/oak.png");
    }

    @Override
    public @Nullable Resource<Image> entityChestBoatSpruce() {
        return get("textures/entity/chest_boat/spruce.png");
    }

    @Override
    public @Nullable Resource<Image> entityChicken() {
        return get("textures/entity/chicken.png");
    }

    @Override
    public @Nullable Resource<Image> entityConduitBase() {
        return get("textures/entity/conduit/base.png");
    }

    @Override
    public @Nullable Resource<Image> entityConduitBreakParticle() {
        return get("textures/entity/conduit/break_particle.png");
    }

    @Override
    public @Nullable Resource<Image> entityConduitCage() {
        return get("textures/entity/conduit/cage.png");
    }

    @Override
    public @Nullable Resource<Image> entityConduitClosedEye() {
        return get("textures/entity/conduit/closed_eye.png");
    }

    @Override
    public @Nullable Resource<Image> entityConduitOpenEye() {
        return get("textures/entity/conduit/open_eye.png");
    }

    @Override
    public @Nullable Resource<Image> entityConduitWind() {
        return get("textures/entity/conduit/wind.png");
    }

    @Override
    public @Nullable Resource<Image> entityConduitWindVertical() {
        return get("textures/entity/conduit/wind_vertical.png");
    }

    @Override
    public @Nullable Resource<Image> entityCowBrownMooshroom() {
        return get("textures/entity/cow/brown_mooshroom.png");
    }

    @Override
    public @Nullable Resource<Image> entityCowCow() {
        return get("textures/entity/cow/cow.png");
    }

    @Override
    public @Nullable Resource<Image> entityCowRedMooshroom() {
        return get("textures/entity/cow/red_mooshroom.png");
    }

    @Override
    public @Nullable Resource<Image> entityCreeperCreeper() {
        return get("textures/entity/creeper/creeper.png");
    }

    @Override
    public @Nullable Resource<Image> entityCreeperCreeperArmor() {
        return get("textures/entity/creeper/creeper_armor.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotAnglerPotteryPattern() {
        return get("textures/entity/decorated_pot/angler_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotArcherPotteryPattern() {
        return get("textures/entity/decorated_pot/archer_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotArmsUpPotteryPattern() {
        return get("textures/entity/decorated_pot/arms_up_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotBladePotteryPattern() {
        return get("textures/entity/decorated_pot/blade_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotBrewerPotteryPattern() {
        return get("textures/entity/decorated_pot/brewer_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotBurnPotteryPattern() {
        return get("textures/entity/decorated_pot/burn_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotDangerPotteryPattern() {
        return get("textures/entity/decorated_pot/danger_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotDecoratedPotBase() {
        return get("textures/entity/decorated_pot/decorated_pot_base.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotDecoratedPotSide() {
        return get("textures/entity/decorated_pot/decorated_pot_side.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotExplorerPotteryPattern() {
        return get("textures/entity/decorated_pot/explorer_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotFlowPotteryPattern() {
        return get("textures/entity/decorated_pot/flow_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotFriendPotteryPattern() {
        return get("textures/entity/decorated_pot/friend_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotGusterPotteryPattern() {
        return get("textures/entity/decorated_pot/guster_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotHeartPotteryPattern() {
        return get("textures/entity/decorated_pot/heart_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotHeartbreakPotteryPattern() {
        return get("textures/entity/decorated_pot/heartbreak_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotHowlPotteryPattern() {
        return get("textures/entity/decorated_pot/howl_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotMinerPotteryPattern() {
        return get("textures/entity/decorated_pot/miner_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotMournerPotteryPattern() {
        return get("textures/entity/decorated_pot/mourner_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotPlentyPotteryPattern() {
        return get("textures/entity/decorated_pot/plenty_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotPrizePotteryPattern() {
        return get("textures/entity/decorated_pot/prize_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotScrapePotteryPattern() {
        return get("textures/entity/decorated_pot/scrape_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotSheafPotteryPattern() {
        return get("textures/entity/decorated_pot/sheaf_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotShelterPotteryPattern() {
        return get("textures/entity/decorated_pot/shelter_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotSkullPotteryPattern() {
        return get("textures/entity/decorated_pot/skull_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDecoratedPotSnortPotteryPattern() {
        return get("textures/entity/decorated_pot/snort_pottery_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityDolphin() {
        return get("textures/entity/dolphin.png");
    }

    @Override
    public @Nullable Resource<Image> entityElytra() {
        return get("textures/entity/elytra.png");
    }

    @Override
    public @Nullable Resource<Image> entityEnchantingTableBook() {
        return get("textures/entity/enchanting_table_book.png");
    }

    @Override
    public @Nullable Resource<Image> entityEndCrystalEndCrystal() {
        return get("textures/entity/end_crystal/end_crystal.png");
    }

    @Override
    public @Nullable Resource<Image> entityEndCrystalEndCrystalBeam() {
        return get("textures/entity/end_crystal/end_crystal_beam.png");
    }

    @Override
    public @Nullable Resource<Image> entityEndGatewayBeam() {
        return get("textures/entity/end_gateway_beam.png");
    }

    @Override
    public @Nullable Resource<Image> entityEndPortal() {
        return get("textures/entity/end_portal.png");
    }

    @Override
    public @Nullable Resource<Image> entityEnderdragonDragon() {
        return get("textures/entity/enderdragon/dragon.png");
    }

    @Override
    public @Nullable Resource<Image> entityEnderdragonDragonExploding() {
        return get("textures/entity/enderdragon/dragon_exploding.png");
    }

    @Override
    public @Nullable Resource<Image> entityEnderdragonDragonEyes() {
        return get("textures/entity/enderdragon/dragon_eyes.png");
    }

    @Override
    public @Nullable Resource<Image> entityEnderdragonDragonFireball() {
        return get("textures/entity/enderdragon/dragon_fireball.png");
    }

    @Override
    public @Nullable Resource<Image> entityEndermanEnderman() {
        return get("textures/entity/enderman/enderman.png");
    }

    @Override
    public @Nullable Resource<Image> entityEndermanEndermanEyes() {
        return get("textures/entity/enderman/enderman_eyes.png");
    }

    @Override
    public @Nullable Resource<Image> entityEndermite() {
        return get("textures/entity/endermite.png");
    }

    @Override
    public @Nullable Resource<Image> entityExperienceOrb() {
        return get("textures/entity/experience_orb.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishCod() {
        return get("textures/entity/fish/cod.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishPufferfish() {
        return get("textures/entity/fish/pufferfish.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishSalmon() {
        return get("textures/entity/fish/salmon.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalA() {
        return get("textures/entity/fish/tropical_a.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalAPattern1() {
        return get("textures/entity/fish/tropical_a_pattern_1.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalAPattern2() {
        return get("textures/entity/fish/tropical_a_pattern_2.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalAPattern3() {
        return get("textures/entity/fish/tropical_a_pattern_3.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalAPattern4() {
        return get("textures/entity/fish/tropical_a_pattern_4.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalAPattern5() {
        return get("textures/entity/fish/tropical_a_pattern_5.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalAPattern6() {
        return get("textures/entity/fish/tropical_a_pattern_6.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalB() {
        return get("textures/entity/fish/tropical_b.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalBPattern1() {
        return get("textures/entity/fish/tropical_b_pattern_1.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalBPattern2() {
        return get("textures/entity/fish/tropical_b_pattern_2.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalBPattern3() {
        return get("textures/entity/fish/tropical_b_pattern_3.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalBPattern4() {
        return get("textures/entity/fish/tropical_b_pattern_4.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalBPattern5() {
        return get("textures/entity/fish/tropical_b_pattern_5.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishTropicalBPattern6() {
        return get("textures/entity/fish/tropical_b_pattern_6.png");
    }

    @Override
    public @Nullable Resource<Image> entityFishingHook() {
        return get("textures/entity/fishing_hook.png");
    }

    @Override
    public @Nullable Resource<Image> entityFoxFox() {
        return get("textures/entity/fox/fox.png");
    }

    @Override
    public @Nullable Resource<Image> entityFoxFoxSleep() {
        return get("textures/entity/fox/fox_sleep.png");
    }

    @Override
    public @Nullable Resource<Image> entityFoxSnowFox() {
        return get("textures/entity/fox/snow_fox.png");
    }

    @Override
    public @Nullable Resource<Image> entityFoxSnowFoxSleep() {
        return get("textures/entity/fox/snow_fox_sleep.png");
    }

    @Override
    public @Nullable Resource<Image> entityFrogColdFrog() {
        return get("textures/entity/frog/cold_frog.png");
    }

    @Override
    public @Nullable Resource<Image> entityFrogTemperateFrog() {
        return get("textures/entity/frog/temperate_frog.png");
    }

    @Override
    public @Nullable Resource<Image> entityFrogWarmFrog() {
        return get("textures/entity/frog/warm_frog.png");
    }

    @Override
    public @Nullable Resource<Image> entityGhastGhast() {
        return get("textures/entity/ghast/ghast.png");
    }

    @Override
    public @Nullable Resource<Image> entityGhastGhastShooting() {
        return get("textures/entity/ghast/ghast_shooting.png");
    }

    @Override
    public @Nullable Resource<Image> entityGoatGoat() {
        return get("textures/entity/goat/goat.png");
    }

    @Override
    public @Nullable Resource<Image> entityGuardian() {
        return get("textures/entity/guardian.png");
    }

    @Override
    public @Nullable Resource<Image> entityGuardianBeam() {
        return get("textures/entity/guardian_beam.png");
    }

    @Override
    public @Nullable Resource<Image> entityGuardianElder() {
        return get("textures/entity/guardian_elder.png");
    }

    @Override
    public @Nullable Resource<Image> entityHoglinHoglin() {
        return get("textures/entity/hoglin/hoglin.png");
    }

    @Override
    public @Nullable Resource<Image> entityHoglinZoglin() {
        return get("textures/entity/hoglin/zoglin.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseArmorHorseArmorDiamond() {
        return get("textures/entity/horse/armor/horse_armor_diamond.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseArmorHorseArmorGold() {
        return get("textures/entity/horse/armor/horse_armor_gold.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseArmorHorseArmorIron() {
        return get("textures/entity/horse/armor/horse_armor_iron.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseArmorHorseArmorLeather() {
        return get("textures/entity/horse/armor/horse_armor_leather.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseDonkey() {
        return get("textures/entity/horse/donkey.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseHorseBlack() {
        return get("textures/entity/horse/horse_black.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseHorseBrown() {
        return get("textures/entity/horse/horse_brown.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseHorseChestnut() {
        return get("textures/entity/horse/horse_chestnut.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseHorseCreamy() {
        return get("textures/entity/horse/horse_creamy.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseHorseDarkbrown() {
        return get("textures/entity/horse/horse_darkbrown.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseHorseGray() {
        return get("textures/entity/horse/horse_gray.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseHorseMarkingsBlackdots() {
        return get("textures/entity/horse/horse_markings_blackdots.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseHorseMarkingsWhite() {
        return get("textures/entity/horse/horse_markings_white.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseHorseMarkingsWhitedots() {
        return get("textures/entity/horse/horse_markings_whitedots.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseHorseMarkingsWhitefield() {
        return get("textures/entity/horse/horse_markings_whitefield.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseHorseSkeleton() {
        return get("textures/entity/horse/horse_skeleton.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseHorseWhite() {
        return get("textures/entity/horse/horse_white.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseHorseZombie() {
        return get("textures/entity/horse/horse_zombie.png");
    }

    @Override
    public @Nullable Resource<Image> entityHorseMule() {
        return get("textures/entity/horse/mule.png");
    }

    @Override
    public @Nullable Resource<Image> entityIllagerEvoker() {
        return get("textures/entity/illager/evoker.png");
    }

    @Override
    public @Nullable Resource<Image> entityIllagerEvokerFangs() {
        return get("textures/entity/illager/evoker_fangs.png");
    }

    @Override
    public @Nullable Resource<Image> entityIllagerIllusioner() {
        return get("textures/entity/illager/illusioner.png");
    }

    @Override
    public @Nullable Resource<Image> entityIllagerPillager() {
        return get("textures/entity/illager/pillager.png");
    }

    @Override
    public @Nullable Resource<Image> entityIllagerRavager() {
        return get("textures/entity/illager/ravager.png");
    }

    @Override
    public @Nullable Resource<Image> entityIllagerVex() {
        return get("textures/entity/illager/vex.png");
    }

    @Override
    public @Nullable Resource<Image> entityIllagerVexCharging() {
        return get("textures/entity/illager/vex_charging.png");
    }

    @Override
    public @Nullable Resource<Image> entityIllagerVindicator() {
        return get("textures/entity/illager/vindicator.png");
    }

    @Override
    public @Nullable Resource<Image> entityIronGolemIronGolem() {
        return get("textures/entity/iron_golem/iron_golem.png");
    }

    @Override
    public @Nullable Resource<Image> entityIronGolemIronGolemCrackinessHigh() {
        return get("textures/entity/iron_golem/iron_golem_crackiness_high.png");
    }

    @Override
    public @Nullable Resource<Image> entityIronGolemIronGolemCrackinessLow() {
        return get("textures/entity/iron_golem/iron_golem_crackiness_low.png");
    }

    @Override
    public @Nullable Resource<Image> entityIronGolemIronGolemCrackinessMedium() {
        return get("textures/entity/iron_golem/iron_golem_crackiness_medium.png");
    }

    @Override
    public @Nullable Resource<Image> entityLeadKnot() {
        return get("textures/entity/lead_knot.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaBrown() {
        return get("textures/entity/llama/brown.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaCreamy() {
        return get("textures/entity/llama/creamy.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorBlack() {
        return get("textures/entity/llama/decor/black.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorBlue() {
        return get("textures/entity/llama/decor/blue.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorBrown() {
        return get("textures/entity/llama/decor/brown.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorCyan() {
        return get("textures/entity/llama/decor/cyan.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorGray() {
        return get("textures/entity/llama/decor/gray.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorGreen() {
        return get("textures/entity/llama/decor/green.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorLightBlue() {
        return get("textures/entity/llama/decor/light_blue.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorLightGray() {
        return get("textures/entity/llama/decor/light_gray.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorLime() {
        return get("textures/entity/llama/decor/lime.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorMagenta() {
        return get("textures/entity/llama/decor/magenta.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorOrange() {
        return get("textures/entity/llama/decor/orange.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorPink() {
        return get("textures/entity/llama/decor/pink.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorPurple() {
        return get("textures/entity/llama/decor/purple.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorRed() {
        return get("textures/entity/llama/decor/red.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorTraderLlama() {
        return get("textures/entity/llama/decor/trader_llama.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorWhite() {
        return get("textures/entity/llama/decor/white.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaDecorYellow() {
        return get("textures/entity/llama/decor/yellow.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaGray() {
        return get("textures/entity/llama/gray.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaSpit() {
        return get("textures/entity/llama/spit.png");
    }

    @Override
    public @Nullable Resource<Image> entityLlamaWhite() {
        return get("textures/entity/llama/white.png");
    }

    @Override
    public @Nullable Resource<Image> entityMinecart() {
        return get("textures/entity/minecart.png");
    }

    @Override
    public @Nullable Resource<Image> entityPandaAggressivePanda() {
        return get("textures/entity/panda/aggressive_panda.png");
    }

    @Override
    public @Nullable Resource<Image> entityPandaBrownPanda() {
        return get("textures/entity/panda/brown_panda.png");
    }

    @Override
    public @Nullable Resource<Image> entityPandaLazyPanda() {
        return get("textures/entity/panda/lazy_panda.png");
    }

    @Override
    public @Nullable Resource<Image> entityPandaPanda() {
        return get("textures/entity/panda/panda.png");
    }

    @Override
    public @Nullable Resource<Image> entityPandaPlayfulPanda() {
        return get("textures/entity/panda/playful_panda.png");
    }

    @Override
    public @Nullable Resource<Image> entityPandaWeakPanda() {
        return get("textures/entity/panda/weak_panda.png");
    }

    @Override
    public @Nullable Resource<Image> entityPandaWorriedPanda() {
        return get("textures/entity/panda/worried_panda.png");
    }

    @Override
    public @Nullable Resource<Image> entityParrotParrotBlue() {
        return get("textures/entity/parrot/parrot_blue.png");
    }

    @Override
    public @Nullable Resource<Image> entityParrotParrotGreen() {
        return get("textures/entity/parrot/parrot_green.png");
    }

    @Override
    public @Nullable Resource<Image> entityParrotParrotGrey() {
        return get("textures/entity/parrot/parrot_grey.png");
    }

    @Override
    public @Nullable Resource<Image> entityParrotParrotRedBlue() {
        return get("textures/entity/parrot/parrot_red_blue.png");
    }

    @Override
    public @Nullable Resource<Image> entityParrotParrotYellowBlue() {
        return get("textures/entity/parrot/parrot_yellow_blue.png");
    }

    @Override
    public @Nullable Resource<Image> entityPhantom() {
        return get("textures/entity/phantom.png");
    }

    @Override
    public @Nullable Resource<Image> entityPhantomEyes() {
        return get("textures/entity/phantom_eyes.png");
    }

    @Override
    public @Nullable Resource<Image> entityPigPig() {
        return get("textures/entity/pig/pig.png");
    }

    @Override
    public @Nullable Resource<Image> entityPigPigSaddle() {
        return get("textures/entity/pig/pig_saddle.png");
    }

    @Override
    public @Nullable Resource<Image> entityPiglinPiglin() {
        return get("textures/entity/piglin/piglin.png");
    }

    @Override
    public @Nullable Resource<Image> entityPiglinPiglinBrute() {
        return get("textures/entity/piglin/piglin_brute.png");
    }

    @Override
    public @Nullable Resource<Image> entityPiglinZombifiedPiglin() {
        return get("textures/entity/piglin/zombified_piglin.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerSlimAlex() {
        return get("textures/entity/player/slim/alex.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerSlimAri() {
        return get("textures/entity/player/slim/ari.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerSlimEfe() {
        return get("textures/entity/player/slim/efe.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerSlimKai() {
        return get("textures/entity/player/slim/kai.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerSlimMakena() {
        return get("textures/entity/player/slim/makena.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerSlimNoor() {
        return get("textures/entity/player/slim/noor.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerSlimSteve() {
        return get("textures/entity/player/slim/steve.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerSlimSunny() {
        return get("textures/entity/player/slim/sunny.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerSlimZuri() {
        return get("textures/entity/player/slim/zuri.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerWideAlex() {
        return get("textures/entity/player/wide/alex.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerWideAri() {
        return get("textures/entity/player/wide/ari.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerWideEfe() {
        return get("textures/entity/player/wide/efe.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerWideKai() {
        return get("textures/entity/player/wide/kai.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerWideMakena() {
        return get("textures/entity/player/wide/makena.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerWideNoor() {
        return get("textures/entity/player/wide/noor.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerWideSteve() {
        return get("textures/entity/player/wide/steve.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerWideSunny() {
        return get("textures/entity/player/wide/sunny.png");
    }

    @Override
    public @Nullable Resource<Image> entityPlayerWideZuri() {
        return get("textures/entity/player/wide/zuri.png");
    }

    @Override
    public @Nullable Resource<Image> entityProjectilesArrow() {
        return get("textures/entity/projectiles/arrow.png");
    }

    @Override
    public @Nullable Resource<Image> entityProjectilesSpectralArrow() {
        return get("textures/entity/projectiles/spectral_arrow.png");
    }

    @Override
    public @Nullable Resource<Image> entityProjectilesTippedArrow() {
        return get("textures/entity/projectiles/tipped_arrow.png");
    }

    @Override
    public @Nullable Resource<Image> entityProjectilesWindCharge() {
        return get("textures/entity/projectiles/wind_charge.png");
    }

    @Override
    public @Nullable Resource<Image> entityRabbitBlack() {
        return get("textures/entity/rabbit/black.png");
    }

    @Override
    public @Nullable Resource<Image> entityRabbitBrown() {
        return get("textures/entity/rabbit/brown.png");
    }

    @Override
    public @Nullable Resource<Image> entityRabbitCaerbannog() {
        return get("textures/entity/rabbit/caerbannog.png");
    }

    @Override
    public @Nullable Resource<Image> entityRabbitGold() {
        return get("textures/entity/rabbit/gold.png");
    }

    @Override
    public @Nullable Resource<Image> entityRabbitSalt() {
        return get("textures/entity/rabbit/salt.png");
    }

    @Override
    public @Nullable Resource<Image> entityRabbitToast() {
        return get("textures/entity/rabbit/toast.png");
    }

    @Override
    public @Nullable Resource<Image> entityRabbitWhite() {
        return get("textures/entity/rabbit/white.png");
    }

    @Override
    public @Nullable Resource<Image> entityRabbitWhiteSplotched() {
        return get("textures/entity/rabbit/white_splotched.png");
    }

    @Override
    public @Nullable Resource<Image> entitySheepSheep() {
        return get("textures/entity/sheep/sheep.png");
    }

    @Override
    public @Nullable Resource<Image> entitySheepSheepFur() {
        return get("textures/entity/sheep/sheep_fur.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldBase() {
        return get("textures/entity/shield/base.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldBorder() {
        return get("textures/entity/shield/border.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldBricks() {
        return get("textures/entity/shield/bricks.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldCircle() {
        return get("textures/entity/shield/circle.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldCreeper() {
        return get("textures/entity/shield/creeper.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldCross() {
        return get("textures/entity/shield/cross.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldCurlyBorder() {
        return get("textures/entity/shield/curly_border.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldDiagonalLeft() {
        return get("textures/entity/shield/diagonal_left.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldDiagonalRight() {
        return get("textures/entity/shield/diagonal_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldDiagonalUpLeft() {
        return get("textures/entity/shield/diagonal_up_left.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldDiagonalUpRight() {
        return get("textures/entity/shield/diagonal_up_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldFlow() {
        return get("textures/entity/shield/flow.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldFlower() {
        return get("textures/entity/shield/flower.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldGlobe() {
        return get("textures/entity/shield/globe.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldGradient() {
        return get("textures/entity/shield/gradient.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldGradientUp() {
        return get("textures/entity/shield/gradient_up.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldGuster() {
        return get("textures/entity/shield/guster.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldHalfHorizontal() {
        return get("textures/entity/shield/half_horizontal.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldHalfHorizontalBottom() {
        return get("textures/entity/shield/half_horizontal_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldHalfVertical() {
        return get("textures/entity/shield/half_vertical.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldHalfVerticalRight() {
        return get("textures/entity/shield/half_vertical_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldMojang() {
        return get("textures/entity/shield/mojang.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldPiglin() {
        return get("textures/entity/shield/piglin.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldRhombus() {
        return get("textures/entity/shield/rhombus.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldSkull() {
        return get("textures/entity/shield/skull.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldSmallStripes() {
        return get("textures/entity/shield/small_stripes.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldSquareBottomLeft() {
        return get("textures/entity/shield/square_bottom_left.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldSquareBottomRight() {
        return get("textures/entity/shield/square_bottom_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldSquareTopLeft() {
        return get("textures/entity/shield/square_top_left.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldSquareTopRight() {
        return get("textures/entity/shield/square_top_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldStraightCross() {
        return get("textures/entity/shield/straight_cross.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldStripeBottom() {
        return get("textures/entity/shield/stripe_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldStripeCenter() {
        return get("textures/entity/shield/stripe_center.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldStripeDownleft() {
        return get("textures/entity/shield/stripe_downleft.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldStripeDownright() {
        return get("textures/entity/shield/stripe_downright.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldStripeLeft() {
        return get("textures/entity/shield/stripe_left.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldStripeMiddle() {
        return get("textures/entity/shield/stripe_middle.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldStripeRight() {
        return get("textures/entity/shield/stripe_right.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldStripeTop() {
        return get("textures/entity/shield/stripe_top.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldTriangleBottom() {
        return get("textures/entity/shield/triangle_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldTriangleTop() {
        return get("textures/entity/shield/triangle_top.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldTrianglesBottom() {
        return get("textures/entity/shield/triangles_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldTrianglesTop() {
        return get("textures/entity/shield/triangles_top.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldBase_2() {
        return get("textures/entity/shield_base.png");
    }

    @Override
    public @Nullable Resource<Image> entityShieldBaseNopattern() {
        return get("textures/entity/shield_base_nopattern.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulker() {
        return get("textures/entity/shulker/shulker.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerBlack() {
        return get("textures/entity/shulker/shulker_black.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerBlue() {
        return get("textures/entity/shulker/shulker_blue.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerBrown() {
        return get("textures/entity/shulker/shulker_brown.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerCyan() {
        return get("textures/entity/shulker/shulker_cyan.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerGray() {
        return get("textures/entity/shulker/shulker_gray.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerGreen() {
        return get("textures/entity/shulker/shulker_green.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerLightBlue() {
        return get("textures/entity/shulker/shulker_light_blue.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerLightGray() {
        return get("textures/entity/shulker/shulker_light_gray.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerLime() {
        return get("textures/entity/shulker/shulker_lime.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerMagenta() {
        return get("textures/entity/shulker/shulker_magenta.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerOrange() {
        return get("textures/entity/shulker/shulker_orange.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerPink() {
        return get("textures/entity/shulker/shulker_pink.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerPurple() {
        return get("textures/entity/shulker/shulker_purple.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerRed() {
        return get("textures/entity/shulker/shulker_red.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerWhite() {
        return get("textures/entity/shulker/shulker_white.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerShulkerYellow() {
        return get("textures/entity/shulker/shulker_yellow.png");
    }

    @Override
    public @Nullable Resource<Image> entityShulkerSpark() {
        return get("textures/entity/shulker/spark.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsAcacia() {
        return get("textures/entity/signs/acacia.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsBamboo() {
        return get("textures/entity/signs/bamboo.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsBirch() {
        return get("textures/entity/signs/birch.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsCherry() {
        return get("textures/entity/signs/cherry.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsCrimson() {
        return get("textures/entity/signs/crimson.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsDarkOak() {
        return get("textures/entity/signs/dark_oak.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsHangingAcacia() {
        return get("textures/entity/signs/hanging/acacia.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsHangingBamboo() {
        return get("textures/entity/signs/hanging/bamboo.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsHangingBirch() {
        return get("textures/entity/signs/hanging/birch.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsHangingCherry() {
        return get("textures/entity/signs/hanging/cherry.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsHangingCrimson() {
        return get("textures/entity/signs/hanging/crimson.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsHangingDarkOak() {
        return get("textures/entity/signs/hanging/dark_oak.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsHangingJungle() {
        return get("textures/entity/signs/hanging/jungle.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsHangingMangrove() {
        return get("textures/entity/signs/hanging/mangrove.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsHangingOak() {
        return get("textures/entity/signs/hanging/oak.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsHangingSpruce() {
        return get("textures/entity/signs/hanging/spruce.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsHangingWarped() {
        return get("textures/entity/signs/hanging/warped.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsJungle() {
        return get("textures/entity/signs/jungle.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsMangrove() {
        return get("textures/entity/signs/mangrove.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsOak() {
        return get("textures/entity/signs/oak.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsSpruce() {
        return get("textures/entity/signs/spruce.png");
    }

    @Override
    public @Nullable Resource<Image> entitySignsWarped() {
        return get("textures/entity/signs/warped.png");
    }

    @Override
    public @Nullable Resource<Image> entitySilverfish() {
        return get("textures/entity/silverfish.png");
    }

    @Override
    public @Nullable Resource<Image> entitySkeletonBogged() {
        return get("textures/entity/skeleton/bogged.png");
    }

    @Override
    public @Nullable Resource<Image> entitySkeletonBoggedOverlay() {
        return get("textures/entity/skeleton/bogged_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> entitySkeletonSkeleton() {
        return get("textures/entity/skeleton/skeleton.png");
    }

    @Override
    public @Nullable Resource<Image> entitySkeletonStray() {
        return get("textures/entity/skeleton/stray.png");
    }

    @Override
    public @Nullable Resource<Image> entitySkeletonStrayOverlay() {
        return get("textures/entity/skeleton/stray_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> entitySkeletonWitherSkeleton() {
        return get("textures/entity/skeleton/wither_skeleton.png");
    }

    @Override
    public @Nullable Resource<Image> entitySlimeMagmacube() {
        return get("textures/entity/slime/magmacube.png");
    }

    @Override
    public @Nullable Resource<Image> entitySlimeSlime() {
        return get("textures/entity/slime/slime.png");
    }

    @Override
    public @Nullable Resource<Image> entitySnifferSniffer() {
        return get("textures/entity/sniffer/sniffer.png");
    }

    @Override
    public @Nullable Resource<Image> entitySnowGolem() {
        return get("textures/entity/snow_golem.png");
    }

    @Override
    public @Nullable Resource<Image> entitySpiderCaveSpider() {
        return get("textures/entity/spider/cave_spider.png");
    }

    @Override
    public @Nullable Resource<Image> entitySpiderSpider() {
        return get("textures/entity/spider/spider.png");
    }

    @Override
    public @Nullable Resource<Image> entitySpiderEyes() {
        return get("textures/entity/spider_eyes.png");
    }

    @Override
    public @Nullable Resource<Image> entitySquidGlowSquid() {
        return get("textures/entity/squid/glow_squid.png");
    }

    @Override
    public @Nullable Resource<Image> entitySquidSquid() {
        return get("textures/entity/squid/squid.png");
    }

    @Override
    public @Nullable Resource<Image> entityStriderStrider() {
        return get("textures/entity/strider/strider.png");
    }

    @Override
    public @Nullable Resource<Image> entityStriderStriderCold() {
        return get("textures/entity/strider/strider_cold.png");
    }

    @Override
    public @Nullable Resource<Image> entityStriderStriderSaddle() {
        return get("textures/entity/strider/strider_saddle.png");
    }

    @Override
    public @Nullable Resource<Image> entityTadpoleTadpole() {
        return get("textures/entity/tadpole/tadpole.png");
    }

    @Override
    public @Nullable Resource<Image> entityTrident() {
        return get("textures/entity/trident.png");
    }

    @Override
    public @Nullable Resource<Image> entityTridentRiptide() {
        return get("textures/entity/trident_riptide.png");
    }

    @Override
    public @Nullable Resource<Image> entityTurtleBigSeaTurtle() {
        return get("textures/entity/turtle/big_sea_turtle.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionArmorer() {
        return get("textures/entity/villager/profession/armorer.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionButcher() {
        return get("textures/entity/villager/profession/butcher.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionCartographer() {
        return get("textures/entity/villager/profession/cartographer.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionCleric() {
        return get("textures/entity/villager/profession/cleric.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionFarmer() {
        return get("textures/entity/villager/profession/farmer.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionFisherman() {
        return get("textures/entity/villager/profession/fisherman.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionFletcher() {
        return get("textures/entity/villager/profession/fletcher.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionLeatherworker() {
        return get("textures/entity/villager/profession/leatherworker.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionLibrarian() {
        return get("textures/entity/villager/profession/librarian.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionMason() {
        return get("textures/entity/villager/profession/mason.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionNitwit() {
        return get("textures/entity/villager/profession/nitwit.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionShepherd() {
        return get("textures/entity/villager/profession/shepherd.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionToolsmith() {
        return get("textures/entity/villager/profession/toolsmith.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionWeaponsmith() {
        return get("textures/entity/villager/profession/weaponsmith.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionLevelDiamond() {
        return get("textures/entity/villager/profession_level/diamond.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionLevelEmerald() {
        return get("textures/entity/villager/profession_level/emerald.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionLevelGold() {
        return get("textures/entity/villager/profession_level/gold.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionLevelIron() {
        return get("textures/entity/villager/profession_level/iron.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerProfessionLevelStone() {
        return get("textures/entity/villager/profession_level/stone.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerTypeDesert() {
        return get("textures/entity/villager/type/desert.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerTypeJungle() {
        return get("textures/entity/villager/type/jungle.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerTypePlains() {
        return get("textures/entity/villager/type/plains.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerTypeSavanna() {
        return get("textures/entity/villager/type/savanna.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerTypeSnow() {
        return get("textures/entity/villager/type/snow.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerTypeSwamp() {
        return get("textures/entity/villager/type/swamp.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerTypeTaiga() {
        return get("textures/entity/villager/type/taiga.png");
    }

    @Override
    public @Nullable Resource<Image> entityVillagerVillager() {
        return get("textures/entity/villager/villager.png");
    }

    @Override
    public @Nullable Resource<Image> entityWanderingTrader() {
        return get("textures/entity/wandering_trader.png");
    }

    @Override
    public @Nullable Resource<Image> entityWardenWarden() {
        return get("textures/entity/warden/warden.png");
    }

    @Override
    public @Nullable Resource<Image> entityWardenWardenBioluminescentLayer() {
        return get("textures/entity/warden/warden_bioluminescent_layer.png");
    }

    @Override
    public @Nullable Resource<Image> entityWardenWardenHeart() {
        return get("textures/entity/warden/warden_heart.png");
    }

    @Override
    public @Nullable Resource<Image> entityWardenWardenPulsatingSpots1() {
        return get("textures/entity/warden/warden_pulsating_spots_1.png");
    }

    @Override
    public @Nullable Resource<Image> entityWardenWardenPulsatingSpots2() {
        return get("textures/entity/warden/warden_pulsating_spots_2.png");
    }

    @Override
    public @Nullable Resource<Image> entityWitch() {
        return get("textures/entity/witch.png");
    }

    @Override
    public @Nullable Resource<Image> entityWitherWither() {
        return get("textures/entity/wither/wither.png");
    }

    @Override
    public @Nullable Resource<Image> entityWitherWitherArmor() {
        return get("textures/entity/wither/wither_armor.png");
    }

    @Override
    public @Nullable Resource<Image> entityWitherWitherInvulnerable() {
        return get("textures/entity/wither/wither_invulnerable.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolf() {
        return get("textures/entity/wolf/wolf.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfAngry() {
        return get("textures/entity/wolf/wolf_angry.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfArmor() {
        return get("textures/entity/wolf/wolf_armor.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfArmorCrackinessHigh() {
        return get("textures/entity/wolf/wolf_armor_crackiness_high.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfArmorCrackinessLow() {
        return get("textures/entity/wolf/wolf_armor_crackiness_low.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfArmorCrackinessMedium() {
        return get("textures/entity/wolf/wolf_armor_crackiness_medium.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfArmorOverlay() {
        return get("textures/entity/wolf/wolf_armor_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfAshen() {
        return get("textures/entity/wolf/wolf_ashen.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfAshenAngry() {
        return get("textures/entity/wolf/wolf_ashen_angry.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfAshenTame() {
        return get("textures/entity/wolf/wolf_ashen_tame.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfBlack() {
        return get("textures/entity/wolf/wolf_black.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfBlackAngry() {
        return get("textures/entity/wolf/wolf_black_angry.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfBlackTame() {
        return get("textures/entity/wolf/wolf_black_tame.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfChestnut() {
        return get("textures/entity/wolf/wolf_chestnut.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfChestnutAngry() {
        return get("textures/entity/wolf/wolf_chestnut_angry.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfChestnutTame() {
        return get("textures/entity/wolf/wolf_chestnut_tame.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfCollar() {
        return get("textures/entity/wolf/wolf_collar.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfRusty() {
        return get("textures/entity/wolf/wolf_rusty.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfRustyAngry() {
        return get("textures/entity/wolf/wolf_rusty_angry.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfRustyTame() {
        return get("textures/entity/wolf/wolf_rusty_tame.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfSnowy() {
        return get("textures/entity/wolf/wolf_snowy.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfSnowyAngry() {
        return get("textures/entity/wolf/wolf_snowy_angry.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfSnowyTame() {
        return get("textures/entity/wolf/wolf_snowy_tame.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfSpotted() {
        return get("textures/entity/wolf/wolf_spotted.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfSpottedAngry() {
        return get("textures/entity/wolf/wolf_spotted_angry.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfSpottedTame() {
        return get("textures/entity/wolf/wolf_spotted_tame.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfStriped() {
        return get("textures/entity/wolf/wolf_striped.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfStripedAngry() {
        return get("textures/entity/wolf/wolf_striped_angry.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfStripedTame() {
        return get("textures/entity/wolf/wolf_striped_tame.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfTame() {
        return get("textures/entity/wolf/wolf_tame.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfWoods() {
        return get("textures/entity/wolf/wolf_woods.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfWoodsAngry() {
        return get("textures/entity/wolf/wolf_woods_angry.png");
    }

    @Override
    public @Nullable Resource<Image> entityWolfWolfWoodsTame() {
        return get("textures/entity/wolf/wolf_woods_tame.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieDrowned() {
        return get("textures/entity/zombie/drowned.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieDrownedOuterLayer() {
        return get("textures/entity/zombie/drowned_outer_layer.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieHusk() {
        return get("textures/entity/zombie/husk.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieZombie() {
        return get("textures/entity/zombie/zombie.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionArmorer() {
        return get("textures/entity/zombie_villager/profession/armorer.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionButcher() {
        return get("textures/entity/zombie_villager/profession/butcher.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionCartographer() {
        return get("textures/entity/zombie_villager/profession/cartographer.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionCleric() {
        return get("textures/entity/zombie_villager/profession/cleric.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionFarmer() {
        return get("textures/entity/zombie_villager/profession/farmer.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionFisherman() {
        return get("textures/entity/zombie_villager/profession/fisherman.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionFletcher() {
        return get("textures/entity/zombie_villager/profession/fletcher.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionLeatherworker() {
        return get("textures/entity/zombie_villager/profession/leatherworker.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionLibrarian() {
        return get("textures/entity/zombie_villager/profession/librarian.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionMason() {
        return get("textures/entity/zombie_villager/profession/mason.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionNitwit() {
        return get("textures/entity/zombie_villager/profession/nitwit.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionShepherd() {
        return get("textures/entity/zombie_villager/profession/shepherd.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionToolsmith() {
        return get("textures/entity/zombie_villager/profession/toolsmith.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionWeaponsmith() {
        return get("textures/entity/zombie_villager/profession/weaponsmith.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionLevelDiamond() {
        return get("textures/entity/zombie_villager/profession_level/diamond.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionLevelEmerald() {
        return get("textures/entity/zombie_villager/profession_level/emerald.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionLevelGold() {
        return get("textures/entity/zombie_villager/profession_level/gold.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionLevelIron() {
        return get("textures/entity/zombie_villager/profession_level/iron.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerProfessionLevelStone() {
        return get("textures/entity/zombie_villager/profession_level/stone.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerTypeDesert() {
        return get("textures/entity/zombie_villager/type/desert.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerTypeJungle() {
        return get("textures/entity/zombie_villager/type/jungle.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerTypePlains() {
        return get("textures/entity/zombie_villager/type/plains.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerTypeSavanna() {
        return get("textures/entity/zombie_villager/type/savanna.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerTypeSnow() {
        return get("textures/entity/zombie_villager/type/snow.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerTypeSwamp() {
        return get("textures/entity/zombie_villager/type/swamp.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerTypeTaiga() {
        return get("textures/entity/zombie_villager/type/taiga.png");
    }

    @Override
    public @Nullable Resource<Image> entityZombieVillagerZombieVillager() {
        return get("textures/entity/zombie_villager/zombie_villager.png");
    }

    @Override
    public @Nullable Resource<Image> environmentClouds() {
        return get("textures/environment/clouds.png");
    }

    @Override
    public @Nullable Resource<Image> environmentEndSky() {
        return get("textures/environment/end_sky.png");
    }

    @Override
    public @Nullable Resource<Image> environmentMoonPhases() {
        return get("textures/environment/moon_phases.png");
    }

    @Override
    public @Nullable Resource<Image> environmentRain() {
        return get("textures/environment/rain.png");
    }

    @Override
    public @Nullable Resource<Image> environmentSnow() {
        return get("textures/environment/snow.png");
    }

    @Override
    public @Nullable Resource<Image> environmentSun() {
        return get("textures/environment/sun.png");
    }

    @Override
    public @Nullable Resource<Image> fontAccented() {
        return get("textures/font/accented.png");
    }

    @Override
    public @Nullable Resource<Image> fontAscii() {
        return get("textures/font/ascii.png");
    }

    @Override
    public @Nullable Resource<Image> fontAsciiSga() {
        return get("textures/font/ascii_sga.png");
    }

    @Override
    public @Nullable Resource<Image> fontAsciillager() {
        return get("textures/font/asciillager.png");
    }

    @Override
    public @Nullable Resource<Image> fontNonlatinEuropean() {
        return get("textures/font/nonlatin_european.png");
    }

    @Override
    public @Nullable Resource<Image> guiAdvancementsBackgroundsAdventure() {
        return get("textures/gui/advancements/backgrounds/adventure.png");
    }

    @Override
    public @Nullable Resource<Image> guiAdvancementsBackgroundsEnd() {
        return get("textures/gui/advancements/backgrounds/end.png");
    }

    @Override
    public @Nullable Resource<Image> guiAdvancementsBackgroundsHusbandry() {
        return get("textures/gui/advancements/backgrounds/husbandry.png");
    }

    @Override
    public @Nullable Resource<Image> guiAdvancementsBackgroundsNether() {
        return get("textures/gui/advancements/backgrounds/nether.png");
    }

    @Override
    public @Nullable Resource<Image> guiAdvancementsBackgroundsStone() {
        return get("textures/gui/advancements/backgrounds/stone.png");
    }

    @Override
    public @Nullable Resource<Image> guiAdvancementsWindow() {
        return get("textures/gui/advancements/window.png");
    }

    @Override
    public @Nullable Resource<Image> guiBook() {
        return get("textures/gui/book.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerAnvil() {
        return get("textures/gui/container/anvil.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerBeacon() {
        return get("textures/gui/container/beacon.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerBlastFurnace() {
        return get("textures/gui/container/blast_furnace.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerBrewingStand() {
        return get("textures/gui/container/brewing_stand.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerCartographyTable() {
        return get("textures/gui/container/cartography_table.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerCrafter() {
        return get("textures/gui/container/crafter.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerCraftingTable() {
        return get("textures/gui/container/crafting_table.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerCreativeInventoryTabInventory() {
        return get("textures/gui/container/creative_inventory/tab_inventory.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerCreativeInventoryTabItemSearch() {
        return get("textures/gui/container/creative_inventory/tab_item_search.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerCreativeInventoryTabItems() {
        return get("textures/gui/container/creative_inventory/tab_items.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerDispenser() {
        return get("textures/gui/container/dispenser.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerEnchantingTable() {
        return get("textures/gui/container/enchanting_table.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerFurnace() {
        return get("textures/gui/container/furnace.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerGamemodeSwitcher() {
        return get("textures/gui/container/gamemode_switcher.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerGeneric54() {
        return get("textures/gui/container/generic_54.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerGrindstone() {
        return get("textures/gui/container/grindstone.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerHopper() {
        return get("textures/gui/container/hopper.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerHorse() {
        return get("textures/gui/container/horse.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerInventory() {
        return get("textures/gui/container/inventory.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerLoom() {
        return get("textures/gui/container/loom.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerShulkerBox() {
        return get("textures/gui/container/shulker_box.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerSmithing() {
        return get("textures/gui/container/smithing.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerSmoker() {
        return get("textures/gui/container/smoker.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerStonecutter() {
        return get("textures/gui/container/stonecutter.png");
    }

    @Override
    public @Nullable Resource<Image> guiContainerVillager() {
        return get("textures/gui/container/villager.png");
    }

    @Override
    public @Nullable Resource<Image> guiDemoBackground() {
        return get("textures/gui/demo_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiFooterSeparator() {
        return get("textures/gui/footer_separator.png");
    }

    @Override
    public @Nullable Resource<Image> guiHangingSignsAcacia() {
        return get("textures/gui/hanging_signs/acacia.png");
    }

    @Override
    public @Nullable Resource<Image> guiHangingSignsBamboo() {
        return get("textures/gui/hanging_signs/bamboo.png");
    }

    @Override
    public @Nullable Resource<Image> guiHangingSignsBirch() {
        return get("textures/gui/hanging_signs/birch.png");
    }

    @Override
    public @Nullable Resource<Image> guiHangingSignsCherry() {
        return get("textures/gui/hanging_signs/cherry.png");
    }

    @Override
    public @Nullable Resource<Image> guiHangingSignsCrimson() {
        return get("textures/gui/hanging_signs/crimson.png");
    }

    @Override
    public @Nullable Resource<Image> guiHangingSignsDarkOak() {
        return get("textures/gui/hanging_signs/dark_oak.png");
    }

    @Override
    public @Nullable Resource<Image> guiHangingSignsJungle() {
        return get("textures/gui/hanging_signs/jungle.png");
    }

    @Override
    public @Nullable Resource<Image> guiHangingSignsMangrove() {
        return get("textures/gui/hanging_signs/mangrove.png");
    }

    @Override
    public @Nullable Resource<Image> guiHangingSignsOak() {
        return get("textures/gui/hanging_signs/oak.png");
    }

    @Override
    public @Nullable Resource<Image> guiHangingSignsSpruce() {
        return get("textures/gui/hanging_signs/spruce.png");
    }

    @Override
    public @Nullable Resource<Image> guiHangingSignsWarped() {
        return get("textures/gui/hanging_signs/warped.png");
    }

    @Override
    public @Nullable Resource<Image> guiHeaderSeparator() {
        return get("textures/gui/header_separator.png");
    }

    @Override
    public @Nullable Resource<Image> guiInworldFooterSeparator() {
        return get("textures/gui/inworld_footer_separator.png");
    }

    @Override
    public @Nullable Resource<Image> guiInworldHeaderSeparator() {
        return get("textures/gui/inworld_header_separator.png");
    }

    @Override
    public @Nullable Resource<Image> guiInworldMenuBackground() {
        return get("textures/gui/inworld_menu_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiInworldMenuListBackground() {
        return get("textures/gui/inworld_menu_list_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiMenuBackground() {
        return get("textures/gui/menu_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiMenuListBackground() {
        return get("textures/gui/menu_list_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiPresetsIsles() {
        return get("textures/gui/presets/isles.png");
    }

    @Override
    public @Nullable Resource<Image> guiRealmsAdventure() {
        return get("textures/gui/realms/adventure.png");
    }

    @Override
    public @Nullable Resource<Image> guiRealmsEmptyFrame() {
        return get("textures/gui/realms/empty_frame.png");
    }

    @Override
    public @Nullable Resource<Image> guiRealmsExperience() {
        return get("textures/gui/realms/experience.png");
    }

    @Override
    public @Nullable Resource<Image> guiRealmsInspiration() {
        return get("textures/gui/realms/inspiration.png");
    }

    @Override
    public @Nullable Resource<Image> guiRealmsNewWorld() {
        return get("textures/gui/realms/new_world.png");
    }

    @Override
    public @Nullable Resource<Image> guiRealmsNoRealms() {
        return get("textures/gui/realms/no_realms.png");
    }

    @Override
    public @Nullable Resource<Image> guiRealmsSnapshotRealms() {
        return get("textures/gui/realms/snapshot_realms.png");
    }

    @Override
    public @Nullable Resource<Image> guiRealmsSurvivalSpawn() {
        return get("textures/gui/realms/survival_spawn.png");
    }

    @Override
    public @Nullable Resource<Image> guiRealmsUpload() {
        return get("textures/gui/realms/upload.png");
    }

    @Override
    public @Nullable Resource<Image> guiRecipeBook() {
        return get("textures/gui/recipe_book.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsBoxObtained() {
        return get("textures/gui/sprites/advancements/box_obtained.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsBoxUnobtained() {
        return get("textures/gui/sprites/advancements/box_unobtained.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsChallengeFrameObtained() {
        return get("textures/gui/sprites/advancements/challenge_frame_obtained.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsChallengeFrameUnobtained() {
        return get("textures/gui/sprites/advancements/challenge_frame_unobtained.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsGoalFrameObtained() {
        return get("textures/gui/sprites/advancements/goal_frame_obtained.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsGoalFrameUnobtained() {
        return get("textures/gui/sprites/advancements/goal_frame_unobtained.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabAboveLeft() {
        return get("textures/gui/sprites/advancements/tab_above_left.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabAboveLeftSelected() {
        return get("textures/gui/sprites/advancements/tab_above_left_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabAboveMiddle() {
        return get("textures/gui/sprites/advancements/tab_above_middle.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabAboveMiddleSelected() {
        return get("textures/gui/sprites/advancements/tab_above_middle_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabAboveRight() {
        return get("textures/gui/sprites/advancements/tab_above_right.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabAboveRightSelected() {
        return get("textures/gui/sprites/advancements/tab_above_right_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabBelowLeft() {
        return get("textures/gui/sprites/advancements/tab_below_left.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabBelowLeftSelected() {
        return get("textures/gui/sprites/advancements/tab_below_left_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabBelowMiddle() {
        return get("textures/gui/sprites/advancements/tab_below_middle.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabBelowMiddleSelected() {
        return get("textures/gui/sprites/advancements/tab_below_middle_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabBelowRight() {
        return get("textures/gui/sprites/advancements/tab_below_right.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabBelowRightSelected() {
        return get("textures/gui/sprites/advancements/tab_below_right_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabLeftBottom() {
        return get("textures/gui/sprites/advancements/tab_left_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabLeftBottomSelected() {
        return get("textures/gui/sprites/advancements/tab_left_bottom_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabLeftMiddle() {
        return get("textures/gui/sprites/advancements/tab_left_middle.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabLeftMiddleSelected() {
        return get("textures/gui/sprites/advancements/tab_left_middle_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabLeftTop() {
        return get("textures/gui/sprites/advancements/tab_left_top.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabLeftTopSelected() {
        return get("textures/gui/sprites/advancements/tab_left_top_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabRightBottom() {
        return get("textures/gui/sprites/advancements/tab_right_bottom.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabRightBottomSelected() {
        return get("textures/gui/sprites/advancements/tab_right_bottom_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabRightMiddle() {
        return get("textures/gui/sprites/advancements/tab_right_middle.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabRightMiddleSelected() {
        return get("textures/gui/sprites/advancements/tab_right_middle_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabRightTop() {
        return get("textures/gui/sprites/advancements/tab_right_top.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTabRightTopSelected() {
        return get("textures/gui/sprites/advancements/tab_right_top_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTaskFrameObtained() {
        return get("textures/gui/sprites/advancements/task_frame_obtained.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTaskFrameUnobtained() {
        return get("textures/gui/sprites/advancements/task_frame_unobtained.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesAdvancementsTitleBox() {
        return get("textures/gui/sprites/advancements/title_box.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarBlueBackground() {
        return get("textures/gui/sprites/boss_bar/blue_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarBlueProgress() {
        return get("textures/gui/sprites/boss_bar/blue_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarGreenBackground() {
        return get("textures/gui/sprites/boss_bar/green_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarGreenProgress() {
        return get("textures/gui/sprites/boss_bar/green_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarNotched10Background() {
        return get("textures/gui/sprites/boss_bar/notched_10_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarNotched10Progress() {
        return get("textures/gui/sprites/boss_bar/notched_10_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarNotched12Background() {
        return get("textures/gui/sprites/boss_bar/notched_12_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarNotched12Progress() {
        return get("textures/gui/sprites/boss_bar/notched_12_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarNotched20Background() {
        return get("textures/gui/sprites/boss_bar/notched_20_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarNotched20Progress() {
        return get("textures/gui/sprites/boss_bar/notched_20_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarNotched6Background() {
        return get("textures/gui/sprites/boss_bar/notched_6_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarNotched6Progress() {
        return get("textures/gui/sprites/boss_bar/notched_6_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarPinkBackground() {
        return get("textures/gui/sprites/boss_bar/pink_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarPinkProgress() {
        return get("textures/gui/sprites/boss_bar/pink_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarPurpleBackground() {
        return get("textures/gui/sprites/boss_bar/purple_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarPurpleProgress() {
        return get("textures/gui/sprites/boss_bar/purple_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarRedBackground() {
        return get("textures/gui/sprites/boss_bar/red_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarRedProgress() {
        return get("textures/gui/sprites/boss_bar/red_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarWhiteBackground() {
        return get("textures/gui/sprites/boss_bar/white_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarWhiteProgress() {
        return get("textures/gui/sprites/boss_bar/white_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarYellowBackground() {
        return get("textures/gui/sprites/boss_bar/yellow_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesBossBarYellowProgress() {
        return get("textures/gui/sprites/boss_bar/yellow_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerAnvilError() {
        return get("textures/gui/sprites/container/anvil/error.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerAnvilTextField() {
        return get("textures/gui/sprites/container/anvil/text_field.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerAnvilTextFieldDisabled() {
        return get("textures/gui/sprites/container/anvil/text_field_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBeaconButton() {
        return get("textures/gui/sprites/container/beacon/button.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBeaconButtonDisabled() {
        return get("textures/gui/sprites/container/beacon/button_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBeaconButtonHighlighted() {
        return get("textures/gui/sprites/container/beacon/button_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBeaconButtonSelected() {
        return get("textures/gui/sprites/container/beacon/button_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBeaconCancel() {
        return get("textures/gui/sprites/container/beacon/cancel.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBeaconConfirm() {
        return get("textures/gui/sprites/container/beacon/confirm.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBlastFurnaceBurnProgress() {
        return get("textures/gui/sprites/container/blast_furnace/burn_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBlastFurnaceLitProgress() {
        return get("textures/gui/sprites/container/blast_furnace/lit_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBrewingStandBrewProgress() {
        return get("textures/gui/sprites/container/brewing_stand/brew_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBrewingStandBubbles() {
        return get("textures/gui/sprites/container/brewing_stand/bubbles.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBrewingStandFuelLength() {
        return get("textures/gui/sprites/container/brewing_stand/fuel_length.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBundleBackground() {
        return get("textures/gui/sprites/container/bundle/background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBundleBlockedSlot() {
        return get("textures/gui/sprites/container/bundle/blocked_slot.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerBundleSlot() {
        return get("textures/gui/sprites/container/bundle/slot.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCartographyTableDuplicatedMap() {
        return get("textures/gui/sprites/container/cartography_table/duplicated_map.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCartographyTableError() {
        return get("textures/gui/sprites/container/cartography_table/error.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCartographyTableLocked() {
        return get("textures/gui/sprites/container/cartography_table/locked.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCartographyTableMap() {
        return get("textures/gui/sprites/container/cartography_table/map.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCartographyTableScaledMap() {
        return get("textures/gui/sprites/container/cartography_table/scaled_map.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCrafterDisabledSlot() {
        return get("textures/gui/sprites/container/crafter/disabled_slot.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCrafterPoweredRedstone() {
        return get("textures/gui/sprites/container/crafter/powered_redstone.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCrafterUnpoweredRedstone() {
        return get("textures/gui/sprites/container/crafter/unpowered_redstone.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryScroller() {
        return get("textures/gui/sprites/container/creative_inventory/scroller.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryScrollerDisabled() {
        return get("textures/gui/sprites/container/creative_inventory/scroller_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected1() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_1.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected2() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_2.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected3() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_3.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected4() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_4.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected5() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_5.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected6() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_6.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomSelected7() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_selected_7.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected1() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_1.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected2() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_2.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected3() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_3.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected4() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_4.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected5() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_5.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected6() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_6.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabBottomUnselected7() {
        return get("textures/gui/sprites/container/creative_inventory/tab_bottom_unselected_7.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected1() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_1.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected2() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_2.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected3() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_3.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected4() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_4.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected5() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_5.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected6() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_6.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopSelected7() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_selected_7.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected1() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_1.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected2() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_2.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected3() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_3.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected4() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_4.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected5() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_5.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected6() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_6.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerCreativeInventoryTabTopUnselected7() {
        return get("textures/gui/sprites/container/creative_inventory/tab_top_unselected_7.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerEnchantingTableEnchantmentSlot() {
        return get("textures/gui/sprites/container/enchanting_table/enchantment_slot.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerEnchantingTableEnchantmentSlotDisabled() {
        return get("textures/gui/sprites/container/enchanting_table/enchantment_slot_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerEnchantingTableEnchantmentSlotHighlighted() {
        return get("textures/gui/sprites/container/enchanting_table/enchantment_slot_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel1() {
        return get("textures/gui/sprites/container/enchanting_table/level_1.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel1Disabled() {
        return get("textures/gui/sprites/container/enchanting_table/level_1_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel2() {
        return get("textures/gui/sprites/container/enchanting_table/level_2.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel2Disabled() {
        return get("textures/gui/sprites/container/enchanting_table/level_2_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel3() {
        return get("textures/gui/sprites/container/enchanting_table/level_3.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerEnchantingTableLevel3Disabled() {
        return get("textures/gui/sprites/container/enchanting_table/level_3_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerFurnaceBurnProgress() {
        return get("textures/gui/sprites/container/furnace/burn_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerFurnaceLitProgress() {
        return get("textures/gui/sprites/container/furnace/lit_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerGrindstoneError() {
        return get("textures/gui/sprites/container/grindstone/error.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerHorseArmorSlot() {
        return get("textures/gui/sprites/container/horse/armor_slot.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerHorseChestSlots() {
        return get("textures/gui/sprites/container/horse/chest_slots.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerHorseLlamaArmorSlot() {
        return get("textures/gui/sprites/container/horse/llama_armor_slot.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerHorseSaddleSlot() {
        return get("textures/gui/sprites/container/horse/saddle_slot.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerInventoryEffectBackgroundLarge() {
        return get("textures/gui/sprites/container/inventory/effect_background_large.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerInventoryEffectBackgroundSmall() {
        return get("textures/gui/sprites/container/inventory/effect_background_small.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerLoomBannerSlot() {
        return get("textures/gui/sprites/container/loom/banner_slot.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerLoomDyeSlot() {
        return get("textures/gui/sprites/container/loom/dye_slot.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerLoomError() {
        return get("textures/gui/sprites/container/loom/error.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerLoomPattern() {
        return get("textures/gui/sprites/container/loom/pattern.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerLoomPatternHighlighted() {
        return get("textures/gui/sprites/container/loom/pattern_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerLoomPatternSelected() {
        return get("textures/gui/sprites/container/loom/pattern_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerLoomPatternSlot() {
        return get("textures/gui/sprites/container/loom/pattern_slot.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerLoomScroller() {
        return get("textures/gui/sprites/container/loom/scroller.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerLoomScrollerDisabled() {
        return get("textures/gui/sprites/container/loom/scroller_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerSlot() {
        return get("textures/gui/sprites/container/slot.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerSmithingError() {
        return get("textures/gui/sprites/container/smithing/error.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerSmokerBurnProgress() {
        return get("textures/gui/sprites/container/smoker/burn_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerSmokerLitProgress() {
        return get("textures/gui/sprites/container/smoker/lit_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerStonecutterRecipe() {
        return get("textures/gui/sprites/container/stonecutter/recipe.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerStonecutterRecipeHighlighted() {
        return get("textures/gui/sprites/container/stonecutter/recipe_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerStonecutterRecipeSelected() {
        return get("textures/gui/sprites/container/stonecutter/recipe_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerStonecutterScroller() {
        return get("textures/gui/sprites/container/stonecutter/scroller.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerStonecutterScrollerDisabled() {
        return get("textures/gui/sprites/container/stonecutter/scroller_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerVillagerDiscountStrikethrough() {
        return get("textures/gui/sprites/container/villager/discount_strikethrough.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerVillagerExperienceBarBackground() {
        return get("textures/gui/sprites/container/villager/experience_bar_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerVillagerExperienceBarCurrent() {
        return get("textures/gui/sprites/container/villager/experience_bar_current.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerVillagerExperienceBarResult() {
        return get("textures/gui/sprites/container/villager/experience_bar_result.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerVillagerOutOfStock() {
        return get("textures/gui/sprites/container/villager/out_of_stock.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerVillagerScroller() {
        return get("textures/gui/sprites/container/villager/scroller.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerVillagerScrollerDisabled() {
        return get("textures/gui/sprites/container/villager/scroller_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerVillagerTradeArrow() {
        return get("textures/gui/sprites/container/villager/trade_arrow.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesContainerVillagerTradeArrowOutOfStock() {
        return get("textures/gui/sprites/container/villager/trade_arrow_out_of_stock.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesGamemodeSwitcherSelection() {
        return get("textures/gui/sprites/gamemode_switcher/selection.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesGamemodeSwitcherSlot() {
        return get("textures/gui/sprites/gamemode_switcher/slot.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudAir() {
        return get("textures/gui/sprites/hud/air.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudAirBursting() {
        return get("textures/gui/sprites/hud/air_bursting.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudArmorEmpty() {
        return get("textures/gui/sprites/hud/armor_empty.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudArmorFull() {
        return get("textures/gui/sprites/hud/armor_full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudArmorHalf() {
        return get("textures/gui/sprites/hud/armor_half.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudCrosshair() {
        return get("textures/gui/sprites/hud/crosshair.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudCrosshairAttackIndicatorBackground() {
        return get("textures/gui/sprites/hud/crosshair_attack_indicator_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudCrosshairAttackIndicatorFull() {
        return get("textures/gui/sprites/hud/crosshair_attack_indicator_full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudCrosshairAttackIndicatorProgress() {
        return get("textures/gui/sprites/hud/crosshair_attack_indicator_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudEffectBackground() {
        return get("textures/gui/sprites/hud/effect_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudEffectBackgroundAmbient() {
        return get("textures/gui/sprites/hud/effect_background_ambient.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudExperienceBarBackground() {
        return get("textures/gui/sprites/hud/experience_bar_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudExperienceBarProgress() {
        return get("textures/gui/sprites/hud/experience_bar_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudFoodEmpty() {
        return get("textures/gui/sprites/hud/food_empty.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudFoodEmptyHunger() {
        return get("textures/gui/sprites/hud/food_empty_hunger.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudFoodFull() {
        return get("textures/gui/sprites/hud/food_full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudFoodFullHunger() {
        return get("textures/gui/sprites/hud/food_full_hunger.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudFoodHalf() {
        return get("textures/gui/sprites/hud/food_half.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudFoodHalfHunger() {
        return get("textures/gui/sprites/hud/food_half_hunger.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingFull() {
        return get("textures/gui/sprites/hud/heart/absorbing_full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingFullBlinking() {
        return get("textures/gui/sprites/hud/heart/absorbing_full_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHalf() {
        return get("textures/gui/sprites/hud/heart/absorbing_half.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHalfBlinking() {
        return get("textures/gui/sprites/hud/heart/absorbing_half_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHardcoreFull() {
        return get("textures/gui/sprites/hud/heart/absorbing_hardcore_full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHardcoreFullBlinking() {
        return get("textures/gui/sprites/hud/heart/absorbing_hardcore_full_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHardcoreHalf() {
        return get("textures/gui/sprites/hud/heart/absorbing_hardcore_half.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartAbsorbingHardcoreHalfBlinking() {
        return get("textures/gui/sprites/hud/heart/absorbing_hardcore_half_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartContainer() {
        return get("textures/gui/sprites/hud/heart/container.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartContainerBlinking() {
        return get("textures/gui/sprites/hud/heart/container_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartContainerHardcore() {
        return get("textures/gui/sprites/hud/heart/container_hardcore.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartContainerHardcoreBlinking() {
        return get("textures/gui/sprites/hud/heart/container_hardcore_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartFrozenFull() {
        return get("textures/gui/sprites/hud/heart/frozen_full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartFrozenFullBlinking() {
        return get("textures/gui/sprites/hud/heart/frozen_full_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartFrozenHalf() {
        return get("textures/gui/sprites/hud/heart/frozen_half.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartFrozenHalfBlinking() {
        return get("textures/gui/sprites/hud/heart/frozen_half_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartFrozenHardcoreFull() {
        return get("textures/gui/sprites/hud/heart/frozen_hardcore_full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartFrozenHardcoreFullBlinking() {
        return get("textures/gui/sprites/hud/heart/frozen_hardcore_full_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartFrozenHardcoreHalf() {
        return get("textures/gui/sprites/hud/heart/frozen_hardcore_half.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartFrozenHardcoreHalfBlinking() {
        return get("textures/gui/sprites/hud/heart/frozen_hardcore_half_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartFull() {
        return get("textures/gui/sprites/hud/heart/full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartFullBlinking() {
        return get("textures/gui/sprites/hud/heart/full_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartHalf() {
        return get("textures/gui/sprites/hud/heart/half.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartHalfBlinking() {
        return get("textures/gui/sprites/hud/heart/half_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartHardcoreFull() {
        return get("textures/gui/sprites/hud/heart/hardcore_full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartHardcoreFullBlinking() {
        return get("textures/gui/sprites/hud/heart/hardcore_full_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartHardcoreHalf() {
        return get("textures/gui/sprites/hud/heart/hardcore_half.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartHardcoreHalfBlinking() {
        return get("textures/gui/sprites/hud/heart/hardcore_half_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartPoisonedFull() {
        return get("textures/gui/sprites/hud/heart/poisoned_full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartPoisonedFullBlinking() {
        return get("textures/gui/sprites/hud/heart/poisoned_full_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartPoisonedHalf() {
        return get("textures/gui/sprites/hud/heart/poisoned_half.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartPoisonedHalfBlinking() {
        return get("textures/gui/sprites/hud/heart/poisoned_half_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartPoisonedHardcoreFull() {
        return get("textures/gui/sprites/hud/heart/poisoned_hardcore_full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartPoisonedHardcoreFullBlinking() {
        return get("textures/gui/sprites/hud/heart/poisoned_hardcore_full_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartPoisonedHardcoreHalf() {
        return get("textures/gui/sprites/hud/heart/poisoned_hardcore_half.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartPoisonedHardcoreHalfBlinking() {
        return get("textures/gui/sprites/hud/heart/poisoned_hardcore_half_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartVehicleContainer() {
        return get("textures/gui/sprites/hud/heart/vehicle_container.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartVehicleFull() {
        return get("textures/gui/sprites/hud/heart/vehicle_full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartVehicleHalf() {
        return get("textures/gui/sprites/hud/heart/vehicle_half.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartWitheredFull() {
        return get("textures/gui/sprites/hud/heart/withered_full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartWitheredFullBlinking() {
        return get("textures/gui/sprites/hud/heart/withered_full_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartWitheredHalf() {
        return get("textures/gui/sprites/hud/heart/withered_half.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartWitheredHalfBlinking() {
        return get("textures/gui/sprites/hud/heart/withered_half_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartWitheredHardcoreFull() {
        return get("textures/gui/sprites/hud/heart/withered_hardcore_full.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartWitheredHardcoreFullBlinking() {
        return get("textures/gui/sprites/hud/heart/withered_hardcore_full_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartWitheredHardcoreHalf() {
        return get("textures/gui/sprites/hud/heart/withered_hardcore_half.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHeartWitheredHardcoreHalfBlinking() {
        return get("textures/gui/sprites/hud/heart/withered_hardcore_half_blinking.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHotbar() {
        return get("textures/gui/sprites/hud/hotbar.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHotbarAttackIndicatorBackground() {
        return get("textures/gui/sprites/hud/hotbar_attack_indicator_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHotbarAttackIndicatorProgress() {
        return get("textures/gui/sprites/hud/hotbar_attack_indicator_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHotbarOffhandLeft() {
        return get("textures/gui/sprites/hud/hotbar_offhand_left.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHotbarOffhandRight() {
        return get("textures/gui/sprites/hud/hotbar_offhand_right.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudHotbarSelection() {
        return get("textures/gui/sprites/hud/hotbar_selection.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudJumpBarBackground() {
        return get("textures/gui/sprites/hud/jump_bar_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudJumpBarCooldown() {
        return get("textures/gui/sprites/hud/jump_bar_cooldown.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesHudJumpBarProgress() {
        return get("textures/gui/sprites/hud/jump_bar_progress.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconAccessibility() {
        return get("textures/gui/sprites/icon/accessibility.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconChatModified() {
        return get("textures/gui/sprites/icon/chat_modified.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconCheckmark() {
        return get("textures/gui/sprites/icon/checkmark.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconDraftReport() {
        return get("textures/gui/sprites/icon/draft_report.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconInfo() {
        return get("textures/gui/sprites/icon/info.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconInvite() {
        return get("textures/gui/sprites/icon/invite.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconLanguage() {
        return get("textures/gui/sprites/icon/language.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconLink() {
        return get("textures/gui/sprites/icon/link.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconLinkHighlighted() {
        return get("textures/gui/sprites/icon/link_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconNewRealm() {
        return get("textures/gui/sprites/icon/new_realm.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconNews() {
        return get("textures/gui/sprites/icon/news.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconPing1() {
        return get("textures/gui/sprites/icon/ping_1.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconPing2() {
        return get("textures/gui/sprites/icon/ping_2.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconPing3() {
        return get("textures/gui/sprites/icon/ping_3.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconPing4() {
        return get("textures/gui/sprites/icon/ping_4.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconPing5() {
        return get("textures/gui/sprites/icon/ping_5.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconPingUnknown() {
        return get("textures/gui/sprites/icon/ping_unknown.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconSearch() {
        return get("textures/gui/sprites/icon/search.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconTrialAvailable() {
        return get("textures/gui/sprites/icon/trial_available.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconUnseenNotification() {
        return get("textures/gui/sprites/icon/unseen_notification.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconVideoLink() {
        return get("textures/gui/sprites/icon/video_link.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesIconVideoLinkHighlighted() {
        return get("textures/gui/sprites/icon/video_link_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesNotification1() {
        return get("textures/gui/sprites/notification/1.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesNotification2() {
        return get("textures/gui/sprites/notification/2.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesNotification3() {
        return get("textures/gui/sprites/notification/3.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesNotification4() {
        return get("textures/gui/sprites/notification/4.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesNotification5() {
        return get("textures/gui/sprites/notification/5.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesNotificationMore() {
        return get("textures/gui/sprites/notification/more.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesPendingInviteAccept() {
        return get("textures/gui/sprites/pending_invite/accept.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesPendingInviteAcceptHighlighted() {
        return get("textures/gui/sprites/pending_invite/accept_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesPendingInviteReject() {
        return get("textures/gui/sprites/pending_invite/reject.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesPendingInviteRejectHighlighted() {
        return get("textures/gui/sprites/pending_invite/reject_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesPlayerListMakeOperator() {
        return get("textures/gui/sprites/player_list/make_operator.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesPlayerListRemoveOperator() {
        return get("textures/gui/sprites/player_list/remove_operator.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesPlayerListRemovePlayer() {
        return get("textures/gui/sprites/player_list/remove_player.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesPopupBackground() {
        return get("textures/gui/sprites/popup/background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRealmStatusClosed() {
        return get("textures/gui/sprites/realm_status/closed.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRealmStatusExpired() {
        return get("textures/gui/sprites/realm_status/expired.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRealmStatusExpiresSoon() {
        return get("textures/gui/sprites/realm_status/expires_soon.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRealmStatusOpen() {
        return get("textures/gui/sprites/realm_status/open.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookButton() {
        return get("textures/gui/sprites/recipe_book/button.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookButtonHighlighted() {
        return get("textures/gui/sprites/recipe_book/button_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookCraftingOverlay() {
        return get("textures/gui/sprites/recipe_book/crafting_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookCraftingOverlayDisabled() {
        return get("textures/gui/sprites/recipe_book/crafting_overlay_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookCraftingOverlayDisabledHighlighted() {
        return get("textures/gui/sprites/recipe_book/crafting_overlay_disabled_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookCraftingOverlayHighlighted() {
        return get("textures/gui/sprites/recipe_book/crafting_overlay_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookFilterDisabled() {
        return get("textures/gui/sprites/recipe_book/filter_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookFilterDisabledHighlighted() {
        return get("textures/gui/sprites/recipe_book/filter_disabled_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookFilterEnabled() {
        return get("textures/gui/sprites/recipe_book/filter_enabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookFilterEnabledHighlighted() {
        return get("textures/gui/sprites/recipe_book/filter_enabled_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceFilterDisabled() {
        return get("textures/gui/sprites/recipe_book/furnace_filter_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceFilterDisabledHighlighted() {
        return get("textures/gui/sprites/recipe_book/furnace_filter_disabled_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceFilterEnabled() {
        return get("textures/gui/sprites/recipe_book/furnace_filter_enabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceFilterEnabledHighlighted() {
        return get("textures/gui/sprites/recipe_book/furnace_filter_enabled_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceOverlay() {
        return get("textures/gui/sprites/recipe_book/furnace_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceOverlayDisabled() {
        return get("textures/gui/sprites/recipe_book/furnace_overlay_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceOverlayDisabledHighlighted() {
        return get("textures/gui/sprites/recipe_book/furnace_overlay_disabled_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookFurnaceOverlayHighlighted() {
        return get("textures/gui/sprites/recipe_book/furnace_overlay_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookOverlayRecipe() {
        return get("textures/gui/sprites/recipe_book/overlay_recipe.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookPageBackward() {
        return get("textures/gui/sprites/recipe_book/page_backward.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookPageBackwardHighlighted() {
        return get("textures/gui/sprites/recipe_book/page_backward_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookPageForward() {
        return get("textures/gui/sprites/recipe_book/page_forward.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookPageForwardHighlighted() {
        return get("textures/gui/sprites/recipe_book/page_forward_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookSlotCraftable() {
        return get("textures/gui/sprites/recipe_book/slot_craftable.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookSlotManyCraftable() {
        return get("textures/gui/sprites/recipe_book/slot_many_craftable.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookSlotManyUncraftable() {
        return get("textures/gui/sprites/recipe_book/slot_many_uncraftable.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookSlotUncraftable() {
        return get("textures/gui/sprites/recipe_book/slot_uncraftable.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookTab() {
        return get("textures/gui/sprites/recipe_book/tab.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesRecipeBookTabSelected() {
        return get("textures/gui/sprites/recipe_book/tab_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListIncompatible() {
        return get("textures/gui/sprites/server_list/incompatible.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListJoin() {
        return get("textures/gui/sprites/server_list/join.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListJoinHighlighted() {
        return get("textures/gui/sprites/server_list/join_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListMoveDown() {
        return get("textures/gui/sprites/server_list/move_down.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListMoveDownHighlighted() {
        return get("textures/gui/sprites/server_list/move_down_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListMoveUp() {
        return get("textures/gui/sprites/server_list/move_up.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListMoveUpHighlighted() {
        return get("textures/gui/sprites/server_list/move_up_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListPing1() {
        return get("textures/gui/sprites/server_list/ping_1.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListPing2() {
        return get("textures/gui/sprites/server_list/ping_2.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListPing3() {
        return get("textures/gui/sprites/server_list/ping_3.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListPing4() {
        return get("textures/gui/sprites/server_list/ping_4.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListPing5() {
        return get("textures/gui/sprites/server_list/ping_5.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListPinging1() {
        return get("textures/gui/sprites/server_list/pinging_1.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListPinging2() {
        return get("textures/gui/sprites/server_list/pinging_2.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListPinging3() {
        return get("textures/gui/sprites/server_list/pinging_3.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListPinging4() {
        return get("textures/gui/sprites/server_list/pinging_4.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListPinging5() {
        return get("textures/gui/sprites/server_list/pinging_5.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesServerListUnreachable() {
        return get("textures/gui/sprites/server_list/unreachable.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesSocialInteractionsBackground() {
        return get("textures/gui/sprites/social_interactions/background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesSocialInteractionsMuteButton() {
        return get("textures/gui/sprites/social_interactions/mute_button.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesSocialInteractionsMuteButtonHighlighted() {
        return get("textures/gui/sprites/social_interactions/mute_button_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesSocialInteractionsReportButton() {
        return get("textures/gui/sprites/social_interactions/report_button.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesSocialInteractionsReportButtonDisabled() {
        return get("textures/gui/sprites/social_interactions/report_button_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesSocialInteractionsReportButtonHighlighted() {
        return get("textures/gui/sprites/social_interactions/report_button_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesSocialInteractionsUnmuteButton() {
        return get("textures/gui/sprites/social_interactions/unmute_button.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesSocialInteractionsUnmuteButtonHighlighted() {
        return get("textures/gui/sprites/social_interactions/unmute_button_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesSpectatorClose() {
        return get("textures/gui/sprites/spectator/close.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesSpectatorScrollLeft() {
        return get("textures/gui/sprites/spectator/scroll_left.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesSpectatorScrollRight() {
        return get("textures/gui/sprites/spectator/scroll_right.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesSpectatorTeleportToPlayer() {
        return get("textures/gui/sprites/spectator/teleport_to_player.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesSpectatorTeleportToTeam() {
        return get("textures/gui/sprites/spectator/teleport_to_team.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesStatisticsBlockMined() {
        return get("textures/gui/sprites/statistics/block_mined.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesStatisticsHeader() {
        return get("textures/gui/sprites/statistics/header.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesStatisticsItemBroken() {
        return get("textures/gui/sprites/statistics/item_broken.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesStatisticsItemCrafted() {
        return get("textures/gui/sprites/statistics/item_crafted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesStatisticsItemDropped() {
        return get("textures/gui/sprites/statistics/item_dropped.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesStatisticsItemPickedUp() {
        return get("textures/gui/sprites/statistics/item_picked_up.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesStatisticsItemUsed() {
        return get("textures/gui/sprites/statistics/item_used.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesStatisticsSortDown() {
        return get("textures/gui/sprites/statistics/sort_down.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesStatisticsSortUp() {
        return get("textures/gui/sprites/statistics/sort_up.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesToastAdvancement() {
        return get("textures/gui/sprites/toast/advancement.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesToastMouse() {
        return get("textures/gui/sprites/toast/mouse.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesToastMovementKeys() {
        return get("textures/gui/sprites/toast/movement_keys.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesToastRecipe() {
        return get("textures/gui/sprites/toast/recipe.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesToastRecipeBook() {
        return get("textures/gui/sprites/toast/recipe_book.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesToastRightClick() {
        return get("textures/gui/sprites/toast/right_click.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesToastSocialInteractions() {
        return get("textures/gui/sprites/toast/social_interactions.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesToastSystem() {
        return get("textures/gui/sprites/toast/system.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesToastTree() {
        return get("textures/gui/sprites/toast/tree.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesToastTutorial() {
        return get("textures/gui/sprites/toast/tutorial.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesToastWoodenPlanks() {
        return get("textures/gui/sprites/toast/wooden_planks.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesTransferableListMoveDown() {
        return get("textures/gui/sprites/transferable_list/move_down.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesTransferableListMoveDownHighlighted() {
        return get("textures/gui/sprites/transferable_list/move_down_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesTransferableListMoveUp() {
        return get("textures/gui/sprites/transferable_list/move_up.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesTransferableListMoveUpHighlighted() {
        return get("textures/gui/sprites/transferable_list/move_up_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesTransferableListSelect() {
        return get("textures/gui/sprites/transferable_list/select.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesTransferableListSelectHighlighted() {
        return get("textures/gui/sprites/transferable_list/select_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesTransferableListUnselect() {
        return get("textures/gui/sprites/transferable_list/unselect.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesTransferableListUnselectHighlighted() {
        return get("textures/gui/sprites/transferable_list/unselect_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetButton() {
        return get("textures/gui/sprites/widget/button.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetButtonDisabled() {
        return get("textures/gui/sprites/widget/button_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetButtonHighlighted() {
        return get("textures/gui/sprites/widget/button_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetCheckbox() {
        return get("textures/gui/sprites/widget/checkbox.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetCheckboxHighlighted() {
        return get("textures/gui/sprites/widget/checkbox_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetCheckboxSelected() {
        return get("textures/gui/sprites/widget/checkbox_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetCheckboxSelectedHighlighted() {
        return get("textures/gui/sprites/widget/checkbox_selected_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetCrossButton() {
        return get("textures/gui/sprites/widget/cross_button.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetCrossButtonHighlighted() {
        return get("textures/gui/sprites/widget/cross_button_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetLockedButton() {
        return get("textures/gui/sprites/widget/locked_button.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetLockedButtonDisabled() {
        return get("textures/gui/sprites/widget/locked_button_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetLockedButtonHighlighted() {
        return get("textures/gui/sprites/widget/locked_button_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetPageBackward() {
        return get("textures/gui/sprites/widget/page_backward.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetPageBackwardHighlighted() {
        return get("textures/gui/sprites/widget/page_backward_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetPageForward() {
        return get("textures/gui/sprites/widget/page_forward.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetPageForwardHighlighted() {
        return get("textures/gui/sprites/widget/page_forward_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetScroller() {
        return get("textures/gui/sprites/widget/scroller.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetScrollerBackground() {
        return get("textures/gui/sprites/widget/scroller_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetSlider() {
        return get("textures/gui/sprites/widget/slider.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetSliderHandle() {
        return get("textures/gui/sprites/widget/slider_handle.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetSliderHandleHighlighted() {
        return get("textures/gui/sprites/widget/slider_handle_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetSliderHighlighted() {
        return get("textures/gui/sprites/widget/slider_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetSlotFrame() {
        return get("textures/gui/sprites/widget/slot_frame.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetTab() {
        return get("textures/gui/sprites/widget/tab.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetTabHighlighted() {
        return get("textures/gui/sprites/widget/tab_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetTabSelected() {
        return get("textures/gui/sprites/widget/tab_selected.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetTabSelectedHighlighted() {
        return get("textures/gui/sprites/widget/tab_selected_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetTextField() {
        return get("textures/gui/sprites/widget/text_field.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetTextFieldHighlighted() {
        return get("textures/gui/sprites/widget/text_field_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetUnlockedButton() {
        return get("textures/gui/sprites/widget/unlocked_button.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetUnlockedButtonDisabled() {
        return get("textures/gui/sprites/widget/unlocked_button_disabled.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWidgetUnlockedButtonHighlighted() {
        return get("textures/gui/sprites/widget/unlocked_button_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWorldListError() {
        return get("textures/gui/sprites/world_list/error.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWorldListErrorHighlighted() {
        return get("textures/gui/sprites/world_list/error_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWorldListJoin() {
        return get("textures/gui/sprites/world_list/join.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWorldListJoinHighlighted() {
        return get("textures/gui/sprites/world_list/join_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWorldListMarkedJoin() {
        return get("textures/gui/sprites/world_list/marked_join.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWorldListMarkedJoinHighlighted() {
        return get("textures/gui/sprites/world_list/marked_join_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWorldListWarning() {
        return get("textures/gui/sprites/world_list/warning.png");
    }

    @Override
    public @Nullable Resource<Image> guiSpritesWorldListWarningHighlighted() {
        return get("textures/gui/sprites/world_list/warning_highlighted.png");
    }

    @Override
    public @Nullable Resource<Image> guiTabHeaderBackground() {
        return get("textures/gui/tab_header_background.png");
    }

    @Override
    public @Nullable Resource<Image> guiTitleBackgroundPanorama0() {
        return get("textures/gui/title/background/panorama_0.png");
    }

    @Override
    public @Nullable Resource<Image> guiTitleBackgroundPanorama1() {
        return get("textures/gui/title/background/panorama_1.png");
    }

    @Override
    public @Nullable Resource<Image> guiTitleBackgroundPanorama2() {
        return get("textures/gui/title/background/panorama_2.png");
    }

    @Override
    public @Nullable Resource<Image> guiTitleBackgroundPanorama3() {
        return get("textures/gui/title/background/panorama_3.png");
    }

    @Override
    public @Nullable Resource<Image> guiTitleBackgroundPanorama4() {
        return get("textures/gui/title/background/panorama_4.png");
    }

    @Override
    public @Nullable Resource<Image> guiTitleBackgroundPanorama5() {
        return get("textures/gui/title/background/panorama_5.png");
    }

    @Override
    public @Nullable Resource<Image> guiTitleBackgroundPanoramaOverlay() {
        return get("textures/gui/title/background/panorama_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> guiTitleEdition() {
        return get("textures/gui/title/edition.png");
    }

    @Override
    public @Nullable Resource<Image> guiTitleMinceraft() {
        return get("textures/gui/title/minceraft.png");
    }

    @Override
    public @Nullable Resource<Image> guiTitleMinecraft() {
        return get("textures/gui/title/minecraft.png");
    }

    @Override
    public @Nullable Resource<Image> guiTitleMojangstudios() {
        return get("textures/gui/title/mojangstudios.png");
    }

    @Override
    public @Nullable Resource<Image> guiTitleRealms() {
        return get("textures/gui/title/realms.png");
    }

    @Override
    public @Nullable Resource<Image> itemAcaciaBoat() {
        return get("textures/item/acacia_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemAcaciaChestBoat() {
        return get("textures/item/acacia_chest_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemAcaciaDoor() {
        return get("textures/item/acacia_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemAcaciaHangingSign() {
        return get("textures/item/acacia_hanging_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemAcaciaSign() {
        return get("textures/item/acacia_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemAmethystShard() {
        return get("textures/item/amethyst_shard.png");
    }

    @Override
    public @Nullable Resource<Image> itemAnglerPotterySherd() {
        return get("textures/item/angler_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemApple() {
        return get("textures/item/apple.png");
    }

    @Override
    public @Nullable Resource<Image> itemArcherPotterySherd() {
        return get("textures/item/archer_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemArmadilloScute() {
        return get("textures/item/armadillo_scute.png");
    }

    @Override
    public @Nullable Resource<Image> itemArmorStand() {
        return get("textures/item/armor_stand.png");
    }

    @Override
    public @Nullable Resource<Image> itemArmsUpPotterySherd() {
        return get("textures/item/arms_up_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemArrow() {
        return get("textures/item/arrow.png");
    }

    @Override
    public @Nullable Resource<Image> itemAxolotlBucket() {
        return get("textures/item/axolotl_bucket.png");
    }

    @Override
    public @Nullable Resource<Image> itemBakedPotato() {
        return get("textures/item/baked_potato.png");
    }

    @Override
    public @Nullable Resource<Image> itemBamboo() {
        return get("textures/item/bamboo.png");
    }

    @Override
    public @Nullable Resource<Image> itemBambooChestRaft() {
        return get("textures/item/bamboo_chest_raft.png");
    }

    @Override
    public @Nullable Resource<Image> itemBambooDoor() {
        return get("textures/item/bamboo_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemBambooHangingSign() {
        return get("textures/item/bamboo_hanging_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemBambooRaft() {
        return get("textures/item/bamboo_raft.png");
    }

    @Override
    public @Nullable Resource<Image> itemBambooSign() {
        return get("textures/item/bamboo_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemBarrier() {
        return get("textures/item/barrier.png");
    }

    @Override
    public @Nullable Resource<Image> itemBeef() {
        return get("textures/item/beef.png");
    }

    @Override
    public @Nullable Resource<Image> itemBeetroot() {
        return get("textures/item/beetroot.png");
    }

    @Override
    public @Nullable Resource<Image> itemBeetrootSeeds() {
        return get("textures/item/beetroot_seeds.png");
    }

    @Override
    public @Nullable Resource<Image> itemBeetrootSoup() {
        return get("textures/item/beetroot_soup.png");
    }

    @Override
    public @Nullable Resource<Image> itemBell() {
        return get("textures/item/bell.png");
    }

    @Override
    public @Nullable Resource<Image> itemBirchBoat() {
        return get("textures/item/birch_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemBirchChestBoat() {
        return get("textures/item/birch_chest_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemBirchDoor() {
        return get("textures/item/birch_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemBirchHangingSign() {
        return get("textures/item/birch_hanging_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemBirchSign() {
        return get("textures/item/birch_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemBlackCandle() {
        return get("textures/item/black_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemBlackDye() {
        return get("textures/item/black_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemBladePotterySherd() {
        return get("textures/item/blade_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemBlazePowder() {
        return get("textures/item/blaze_powder.png");
    }

    @Override
    public @Nullable Resource<Image> itemBlazeRod() {
        return get("textures/item/blaze_rod.png");
    }

    @Override
    public @Nullable Resource<Image> itemBlueCandle() {
        return get("textures/item/blue_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemBlueDye() {
        return get("textures/item/blue_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemBoltArmorTrimSmithingTemplate() {
        return get("textures/item/bolt_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemBone() {
        return get("textures/item/bone.png");
    }

    @Override
    public @Nullable Resource<Image> itemBoneMeal() {
        return get("textures/item/bone_meal.png");
    }

    @Override
    public @Nullable Resource<Image> itemBook() {
        return get("textures/item/book.png");
    }

    @Override
    public @Nullable Resource<Image> itemBow() {
        return get("textures/item/bow.png");
    }

    @Override
    public @Nullable Resource<Image> itemBowPulling0() {
        return get("textures/item/bow_pulling_0.png");
    }

    @Override
    public @Nullable Resource<Image> itemBowPulling1() {
        return get("textures/item/bow_pulling_1.png");
    }

    @Override
    public @Nullable Resource<Image> itemBowPulling2() {
        return get("textures/item/bow_pulling_2.png");
    }

    @Override
    public @Nullable Resource<Image> itemBowl() {
        return get("textures/item/bowl.png");
    }

    @Override
    public @Nullable Resource<Image> itemBread() {
        return get("textures/item/bread.png");
    }

    @Override
    public @Nullable Resource<Image> itemBreezeRod() {
        return get("textures/item/breeze_rod.png");
    }

    @Override
    public @Nullable Resource<Image> itemBrewerPotterySherd() {
        return get("textures/item/brewer_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemBrewingStand() {
        return get("textures/item/brewing_stand.png");
    }

    @Override
    public @Nullable Resource<Image> itemBrick() {
        return get("textures/item/brick.png");
    }

    @Override
    public @Nullable Resource<Image> itemBrokenElytra() {
        return get("textures/item/broken_elytra.png");
    }

    @Override
    public @Nullable Resource<Image> itemBrownCandle() {
        return get("textures/item/brown_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemBrownDye() {
        return get("textures/item/brown_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemBrush() {
        return get("textures/item/brush.png");
    }

    @Override
    public @Nullable Resource<Image> itemBucket() {
        return get("textures/item/bucket.png");
    }

    @Override
    public @Nullable Resource<Image> itemBundle() {
        return get("textures/item/bundle.png");
    }

    @Override
    public @Nullable Resource<Image> itemBundleFilled() {
        return get("textures/item/bundle_filled.png");
    }

    @Override
    public @Nullable Resource<Image> itemBurnPotterySherd() {
        return get("textures/item/burn_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemCake() {
        return get("textures/item/cake.png");
    }

    @Override
    public @Nullable Resource<Image> itemCampfire() {
        return get("textures/item/campfire.png");
    }

    @Override
    public @Nullable Resource<Image> itemCandle() {
        return get("textures/item/candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemCarrot() {
        return get("textures/item/carrot.png");
    }

    @Override
    public @Nullable Resource<Image> itemCarrotOnAStick() {
        return get("textures/item/carrot_on_a_stick.png");
    }

    @Override
    public @Nullable Resource<Image> itemCauldron() {
        return get("textures/item/cauldron.png");
    }

    @Override
    public @Nullable Resource<Image> itemChain() {
        return get("textures/item/chain.png");
    }

    @Override
    public @Nullable Resource<Image> itemChainmailBoots() {
        return get("textures/item/chainmail_boots.png");
    }

    @Override
    public @Nullable Resource<Image> itemChainmailChestplate() {
        return get("textures/item/chainmail_chestplate.png");
    }

    @Override
    public @Nullable Resource<Image> itemChainmailHelmet() {
        return get("textures/item/chainmail_helmet.png");
    }

    @Override
    public @Nullable Resource<Image> itemChainmailLeggings() {
        return get("textures/item/chainmail_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> itemCharcoal() {
        return get("textures/item/charcoal.png");
    }

    @Override
    public @Nullable Resource<Image> itemCherryBoat() {
        return get("textures/item/cherry_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemCherryChestBoat() {
        return get("textures/item/cherry_chest_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemCherryDoor() {
        return get("textures/item/cherry_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemCherryHangingSign() {
        return get("textures/item/cherry_hanging_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemCherrySign() {
        return get("textures/item/cherry_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemChestMinecart() {
        return get("textures/item/chest_minecart.png");
    }

    @Override
    public @Nullable Resource<Image> itemChicken() {
        return get("textures/item/chicken.png");
    }

    @Override
    public @Nullable Resource<Image> itemChorusFruit() {
        return get("textures/item/chorus_fruit.png");
    }

    @Override
    public @Nullable Resource<Image> itemClayBall() {
        return get("textures/item/clay_ball.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock00() {
        return get("textures/item/clock_00.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock01() {
        return get("textures/item/clock_01.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock02() {
        return get("textures/item/clock_02.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock03() {
        return get("textures/item/clock_03.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock04() {
        return get("textures/item/clock_04.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock05() {
        return get("textures/item/clock_05.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock06() {
        return get("textures/item/clock_06.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock07() {
        return get("textures/item/clock_07.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock08() {
        return get("textures/item/clock_08.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock09() {
        return get("textures/item/clock_09.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock10() {
        return get("textures/item/clock_10.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock11() {
        return get("textures/item/clock_11.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock12() {
        return get("textures/item/clock_12.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock13() {
        return get("textures/item/clock_13.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock14() {
        return get("textures/item/clock_14.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock15() {
        return get("textures/item/clock_15.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock16() {
        return get("textures/item/clock_16.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock17() {
        return get("textures/item/clock_17.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock18() {
        return get("textures/item/clock_18.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock19() {
        return get("textures/item/clock_19.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock20() {
        return get("textures/item/clock_20.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock21() {
        return get("textures/item/clock_21.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock22() {
        return get("textures/item/clock_22.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock23() {
        return get("textures/item/clock_23.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock24() {
        return get("textures/item/clock_24.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock25() {
        return get("textures/item/clock_25.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock26() {
        return get("textures/item/clock_26.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock27() {
        return get("textures/item/clock_27.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock28() {
        return get("textures/item/clock_28.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock29() {
        return get("textures/item/clock_29.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock30() {
        return get("textures/item/clock_30.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock31() {
        return get("textures/item/clock_31.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock32() {
        return get("textures/item/clock_32.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock33() {
        return get("textures/item/clock_33.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock34() {
        return get("textures/item/clock_34.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock35() {
        return get("textures/item/clock_35.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock36() {
        return get("textures/item/clock_36.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock37() {
        return get("textures/item/clock_37.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock38() {
        return get("textures/item/clock_38.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock39() {
        return get("textures/item/clock_39.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock40() {
        return get("textures/item/clock_40.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock41() {
        return get("textures/item/clock_41.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock42() {
        return get("textures/item/clock_42.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock43() {
        return get("textures/item/clock_43.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock44() {
        return get("textures/item/clock_44.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock45() {
        return get("textures/item/clock_45.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock46() {
        return get("textures/item/clock_46.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock47() {
        return get("textures/item/clock_47.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock48() {
        return get("textures/item/clock_48.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock49() {
        return get("textures/item/clock_49.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock50() {
        return get("textures/item/clock_50.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock51() {
        return get("textures/item/clock_51.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock52() {
        return get("textures/item/clock_52.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock53() {
        return get("textures/item/clock_53.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock54() {
        return get("textures/item/clock_54.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock55() {
        return get("textures/item/clock_55.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock56() {
        return get("textures/item/clock_56.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock57() {
        return get("textures/item/clock_57.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock58() {
        return get("textures/item/clock_58.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock59() {
        return get("textures/item/clock_59.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock60() {
        return get("textures/item/clock_60.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock61() {
        return get("textures/item/clock_61.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock62() {
        return get("textures/item/clock_62.png");
    }

    @Override
    public @Nullable Resource<Image> itemClock63() {
        return get("textures/item/clock_63.png");
    }

    @Override
    public @Nullable Resource<Image> itemCoal() {
        return get("textures/item/coal.png");
    }

    @Override
    public @Nullable Resource<Image> itemCoastArmorTrimSmithingTemplate() {
        return get("textures/item/coast_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemCocoaBeans() {
        return get("textures/item/cocoa_beans.png");
    }

    @Override
    public @Nullable Resource<Image> itemCod() {
        return get("textures/item/cod.png");
    }

    @Override
    public @Nullable Resource<Image> itemCodBucket() {
        return get("textures/item/cod_bucket.png");
    }

    @Override
    public @Nullable Resource<Image> itemCommandBlockMinecart() {
        return get("textures/item/command_block_minecart.png");
    }

    @Override
    public @Nullable Resource<Image> itemComparator() {
        return get("textures/item/comparator.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass00() {
        return get("textures/item/compass_00.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass01() {
        return get("textures/item/compass_01.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass02() {
        return get("textures/item/compass_02.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass03() {
        return get("textures/item/compass_03.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass04() {
        return get("textures/item/compass_04.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass05() {
        return get("textures/item/compass_05.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass06() {
        return get("textures/item/compass_06.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass07() {
        return get("textures/item/compass_07.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass08() {
        return get("textures/item/compass_08.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass09() {
        return get("textures/item/compass_09.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass10() {
        return get("textures/item/compass_10.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass11() {
        return get("textures/item/compass_11.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass12() {
        return get("textures/item/compass_12.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass13() {
        return get("textures/item/compass_13.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass14() {
        return get("textures/item/compass_14.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass15() {
        return get("textures/item/compass_15.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass16() {
        return get("textures/item/compass_16.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass17() {
        return get("textures/item/compass_17.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass18() {
        return get("textures/item/compass_18.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass19() {
        return get("textures/item/compass_19.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass20() {
        return get("textures/item/compass_20.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass21() {
        return get("textures/item/compass_21.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass22() {
        return get("textures/item/compass_22.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass23() {
        return get("textures/item/compass_23.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass24() {
        return get("textures/item/compass_24.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass25() {
        return get("textures/item/compass_25.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass26() {
        return get("textures/item/compass_26.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass27() {
        return get("textures/item/compass_27.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass28() {
        return get("textures/item/compass_28.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass29() {
        return get("textures/item/compass_29.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass30() {
        return get("textures/item/compass_30.png");
    }

    @Override
    public @Nullable Resource<Image> itemCompass31() {
        return get("textures/item/compass_31.png");
    }

    @Override
    public @Nullable Resource<Image> itemCookedBeef() {
        return get("textures/item/cooked_beef.png");
    }

    @Override
    public @Nullable Resource<Image> itemCookedChicken() {
        return get("textures/item/cooked_chicken.png");
    }

    @Override
    public @Nullable Resource<Image> itemCookedCod() {
        return get("textures/item/cooked_cod.png");
    }

    @Override
    public @Nullable Resource<Image> itemCookedMutton() {
        return get("textures/item/cooked_mutton.png");
    }

    @Override
    public @Nullable Resource<Image> itemCookedPorkchop() {
        return get("textures/item/cooked_porkchop.png");
    }

    @Override
    public @Nullable Resource<Image> itemCookedRabbit() {
        return get("textures/item/cooked_rabbit.png");
    }

    @Override
    public @Nullable Resource<Image> itemCookedSalmon() {
        return get("textures/item/cooked_salmon.png");
    }

    @Override
    public @Nullable Resource<Image> itemCookie() {
        return get("textures/item/cookie.png");
    }

    @Override
    public @Nullable Resource<Image> itemCopperDoor() {
        return get("textures/item/copper_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemCopperIngot() {
        return get("textures/item/copper_ingot.png");
    }

    @Override
    public @Nullable Resource<Image> itemCreeperBannerPattern() {
        return get("textures/item/creeper_banner_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> itemCrimsonDoor() {
        return get("textures/item/crimson_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemCrimsonHangingSign() {
        return get("textures/item/crimson_hanging_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemCrimsonSign() {
        return get("textures/item/crimson_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemCrossbowArrow() {
        return get("textures/item/crossbow_arrow.png");
    }

    @Override
    public @Nullable Resource<Image> itemCrossbowFirework() {
        return get("textures/item/crossbow_firework.png");
    }

    @Override
    public @Nullable Resource<Image> itemCrossbowPulling0() {
        return get("textures/item/crossbow_pulling_0.png");
    }

    @Override
    public @Nullable Resource<Image> itemCrossbowPulling1() {
        return get("textures/item/crossbow_pulling_1.png");
    }

    @Override
    public @Nullable Resource<Image> itemCrossbowPulling2() {
        return get("textures/item/crossbow_pulling_2.png");
    }

    @Override
    public @Nullable Resource<Image> itemCrossbowStandby() {
        return get("textures/item/crossbow_standby.png");
    }

    @Override
    public @Nullable Resource<Image> itemCyanCandle() {
        return get("textures/item/cyan_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemCyanDye() {
        return get("textures/item/cyan_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemDangerPotterySherd() {
        return get("textures/item/danger_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemDarkOakBoat() {
        return get("textures/item/dark_oak_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemDarkOakChestBoat() {
        return get("textures/item/dark_oak_chest_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemDarkOakDoor() {
        return get("textures/item/dark_oak_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemDarkOakHangingSign() {
        return get("textures/item/dark_oak_hanging_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemDarkOakSign() {
        return get("textures/item/dark_oak_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemDiamond() {
        return get("textures/item/diamond.png");
    }

    @Override
    public @Nullable Resource<Image> itemDiamondAxe() {
        return get("textures/item/diamond_axe.png");
    }

    @Override
    public @Nullable Resource<Image> itemDiamondBoots() {
        return get("textures/item/diamond_boots.png");
    }

    @Override
    public @Nullable Resource<Image> itemDiamondChestplate() {
        return get("textures/item/diamond_chestplate.png");
    }

    @Override
    public @Nullable Resource<Image> itemDiamondHelmet() {
        return get("textures/item/diamond_helmet.png");
    }

    @Override
    public @Nullable Resource<Image> itemDiamondHoe() {
        return get("textures/item/diamond_hoe.png");
    }

    @Override
    public @Nullable Resource<Image> itemDiamondHorseArmor() {
        return get("textures/item/diamond_horse_armor.png");
    }

    @Override
    public @Nullable Resource<Image> itemDiamondLeggings() {
        return get("textures/item/diamond_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> itemDiamondPickaxe() {
        return get("textures/item/diamond_pickaxe.png");
    }

    @Override
    public @Nullable Resource<Image> itemDiamondShovel() {
        return get("textures/item/diamond_shovel.png");
    }

    @Override
    public @Nullable Resource<Image> itemDiamondSword() {
        return get("textures/item/diamond_sword.png");
    }

    @Override
    public @Nullable Resource<Image> itemDiscFragment5() {
        return get("textures/item/disc_fragment_5.png");
    }

    @Override
    public @Nullable Resource<Image> itemDragonBreath() {
        return get("textures/item/dragon_breath.png");
    }

    @Override
    public @Nullable Resource<Image> itemDriedKelp() {
        return get("textures/item/dried_kelp.png");
    }

    @Override
    public @Nullable Resource<Image> itemDuneArmorTrimSmithingTemplate() {
        return get("textures/item/dune_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemEchoShard() {
        return get("textures/item/echo_shard.png");
    }

    @Override
    public @Nullable Resource<Image> itemEgg() {
        return get("textures/item/egg.png");
    }

    @Override
    public @Nullable Resource<Image> itemElytra() {
        return get("textures/item/elytra.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmerald() {
        return get("textures/item/emerald.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptyArmorSlotBoots() {
        return get("textures/item/empty_armor_slot_boots.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptyArmorSlotChestplate() {
        return get("textures/item/empty_armor_slot_chestplate.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptyArmorSlotHelmet() {
        return get("textures/item/empty_armor_slot_helmet.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptyArmorSlotLeggings() {
        return get("textures/item/empty_armor_slot_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptyArmorSlotShield() {
        return get("textures/item/empty_armor_slot_shield.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotAmethystShard() {
        return get("textures/item/empty_slot_amethyst_shard.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotAxe() {
        return get("textures/item/empty_slot_axe.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotDiamond() {
        return get("textures/item/empty_slot_diamond.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotEmerald() {
        return get("textures/item/empty_slot_emerald.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotHoe() {
        return get("textures/item/empty_slot_hoe.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotIngot() {
        return get("textures/item/empty_slot_ingot.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotLapisLazuli() {
        return get("textures/item/empty_slot_lapis_lazuli.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotPickaxe() {
        return get("textures/item/empty_slot_pickaxe.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotQuartz() {
        return get("textures/item/empty_slot_quartz.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotRedstoneDust() {
        return get("textures/item/empty_slot_redstone_dust.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotShovel() {
        return get("textures/item/empty_slot_shovel.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotSmithingTemplateArmorTrim() {
        return get("textures/item/empty_slot_smithing_template_armor_trim.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotSmithingTemplateNetheriteUpgrade() {
        return get("textures/item/empty_slot_smithing_template_netherite_upgrade.png");
    }

    @Override
    public @Nullable Resource<Image> itemEmptySlotSword() {
        return get("textures/item/empty_slot_sword.png");
    }

    @Override
    public @Nullable Resource<Image> itemEnchantedBook() {
        return get("textures/item/enchanted_book.png");
    }

    @Override
    public @Nullable Resource<Image> itemEndCrystal() {
        return get("textures/item/end_crystal.png");
    }

    @Override
    public @Nullable Resource<Image> itemEnderEye() {
        return get("textures/item/ender_eye.png");
    }

    @Override
    public @Nullable Resource<Image> itemEnderPearl() {
        return get("textures/item/ender_pearl.png");
    }

    @Override
    public @Nullable Resource<Image> itemExperienceBottle() {
        return get("textures/item/experience_bottle.png");
    }

    @Override
    public @Nullable Resource<Image> itemExplorerPotterySherd() {
        return get("textures/item/explorer_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemExposedCopperDoor() {
        return get("textures/item/exposed_copper_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemEyeArmorTrimSmithingTemplate() {
        return get("textures/item/eye_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemFeather() {
        return get("textures/item/feather.png");
    }

    @Override
    public @Nullable Resource<Image> itemFermentedSpiderEye() {
        return get("textures/item/fermented_spider_eye.png");
    }

    @Override
    public @Nullable Resource<Image> itemFilledMap() {
        return get("textures/item/filled_map.png");
    }

    @Override
    public @Nullable Resource<Image> itemFilledMapMarkings() {
        return get("textures/item/filled_map_markings.png");
    }

    @Override
    public @Nullable Resource<Image> itemFireCharge() {
        return get("textures/item/fire_charge.png");
    }

    @Override
    public @Nullable Resource<Image> itemFireworkRocket() {
        return get("textures/item/firework_rocket.png");
    }

    @Override
    public @Nullable Resource<Image> itemFireworkStar() {
        return get("textures/item/firework_star.png");
    }

    @Override
    public @Nullable Resource<Image> itemFireworkStarOverlay() {
        return get("textures/item/firework_star_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> itemFishingRod() {
        return get("textures/item/fishing_rod.png");
    }

    @Override
    public @Nullable Resource<Image> itemFishingRodCast() {
        return get("textures/item/fishing_rod_cast.png");
    }

    @Override
    public @Nullable Resource<Image> itemFlint() {
        return get("textures/item/flint.png");
    }

    @Override
    public @Nullable Resource<Image> itemFlintAndSteel() {
        return get("textures/item/flint_and_steel.png");
    }

    @Override
    public @Nullable Resource<Image> itemFlowArmorTrimSmithingTemplate() {
        return get("textures/item/flow_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemFlowBannerPattern() {
        return get("textures/item/flow_banner_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> itemFlowPotterySherd() {
        return get("textures/item/flow_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemFlowerBannerPattern() {
        return get("textures/item/flower_banner_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> itemFlowerPot() {
        return get("textures/item/flower_pot.png");
    }

    @Override
    public @Nullable Resource<Image> itemFriendPotterySherd() {
        return get("textures/item/friend_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemFurnaceMinecart() {
        return get("textures/item/furnace_minecart.png");
    }

    @Override
    public @Nullable Resource<Image> itemGhastTear() {
        return get("textures/item/ghast_tear.png");
    }

    @Override
    public @Nullable Resource<Image> itemGlassBottle() {
        return get("textures/item/glass_bottle.png");
    }

    @Override
    public @Nullable Resource<Image> itemGlisteringMelonSlice() {
        return get("textures/item/glistering_melon_slice.png");
    }

    @Override
    public @Nullable Resource<Image> itemGlobeBannerPattern() {
        return get("textures/item/globe_banner_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> itemGlowBerries() {
        return get("textures/item/glow_berries.png");
    }

    @Override
    public @Nullable Resource<Image> itemGlowInkSac() {
        return get("textures/item/glow_ink_sac.png");
    }

    @Override
    public @Nullable Resource<Image> itemGlowItemFrame() {
        return get("textures/item/glow_item_frame.png");
    }

    @Override
    public @Nullable Resource<Image> itemGlowstoneDust() {
        return get("textures/item/glowstone_dust.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoatHorn() {
        return get("textures/item/goat_horn.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldIngot() {
        return get("textures/item/gold_ingot.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldNugget() {
        return get("textures/item/gold_nugget.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldenApple() {
        return get("textures/item/golden_apple.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldenAxe() {
        return get("textures/item/golden_axe.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldenBoots() {
        return get("textures/item/golden_boots.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldenCarrot() {
        return get("textures/item/golden_carrot.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldenChestplate() {
        return get("textures/item/golden_chestplate.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldenHelmet() {
        return get("textures/item/golden_helmet.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldenHoe() {
        return get("textures/item/golden_hoe.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldenHorseArmor() {
        return get("textures/item/golden_horse_armor.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldenLeggings() {
        return get("textures/item/golden_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldenPickaxe() {
        return get("textures/item/golden_pickaxe.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldenShovel() {
        return get("textures/item/golden_shovel.png");
    }

    @Override
    public @Nullable Resource<Image> itemGoldenSword() {
        return get("textures/item/golden_sword.png");
    }

    @Override
    public @Nullable Resource<Image> itemGrayCandle() {
        return get("textures/item/gray_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemGrayDye() {
        return get("textures/item/gray_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemGreenCandle() {
        return get("textures/item/green_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemGreenDye() {
        return get("textures/item/green_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemGunpowder() {
        return get("textures/item/gunpowder.png");
    }

    @Override
    public @Nullable Resource<Image> itemGusterBannerPattern() {
        return get("textures/item/guster_banner_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> itemGusterPotterySherd() {
        return get("textures/item/guster_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemHeartOfTheSea() {
        return get("textures/item/heart_of_the_sea.png");
    }

    @Override
    public @Nullable Resource<Image> itemHeartPotterySherd() {
        return get("textures/item/heart_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemHeartbreakPotterySherd() {
        return get("textures/item/heartbreak_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemHoneyBottle() {
        return get("textures/item/honey_bottle.png");
    }

    @Override
    public @Nullable Resource<Image> itemHoneycomb() {
        return get("textures/item/honeycomb.png");
    }

    @Override
    public @Nullable Resource<Image> itemHopper() {
        return get("textures/item/hopper.png");
    }

    @Override
    public @Nullable Resource<Image> itemHopperMinecart() {
        return get("textures/item/hopper_minecart.png");
    }

    @Override
    public @Nullable Resource<Image> itemHostArmorTrimSmithingTemplate() {
        return get("textures/item/host_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemHowlPotterySherd() {
        return get("textures/item/howl_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemInkSac() {
        return get("textures/item/ink_sac.png");
    }

    @Override
    public @Nullable Resource<Image> itemIronAxe() {
        return get("textures/item/iron_axe.png");
    }

    @Override
    public @Nullable Resource<Image> itemIronBoots() {
        return get("textures/item/iron_boots.png");
    }

    @Override
    public @Nullable Resource<Image> itemIronChestplate() {
        return get("textures/item/iron_chestplate.png");
    }

    @Override
    public @Nullable Resource<Image> itemIronDoor() {
        return get("textures/item/iron_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemIronHelmet() {
        return get("textures/item/iron_helmet.png");
    }

    @Override
    public @Nullable Resource<Image> itemIronHoe() {
        return get("textures/item/iron_hoe.png");
    }

    @Override
    public @Nullable Resource<Image> itemIronHorseArmor() {
        return get("textures/item/iron_horse_armor.png");
    }

    @Override
    public @Nullable Resource<Image> itemIronIngot() {
        return get("textures/item/iron_ingot.png");
    }

    @Override
    public @Nullable Resource<Image> itemIronLeggings() {
        return get("textures/item/iron_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> itemIronNugget() {
        return get("textures/item/iron_nugget.png");
    }

    @Override
    public @Nullable Resource<Image> itemIronPickaxe() {
        return get("textures/item/iron_pickaxe.png");
    }

    @Override
    public @Nullable Resource<Image> itemIronShovel() {
        return get("textures/item/iron_shovel.png");
    }

    @Override
    public @Nullable Resource<Image> itemIronSword() {
        return get("textures/item/iron_sword.png");
    }

    @Override
    public @Nullable Resource<Image> itemItemFrame() {
        return get("textures/item/item_frame.png");
    }

    @Override
    public @Nullable Resource<Image> itemJungleBoat() {
        return get("textures/item/jungle_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemJungleChestBoat() {
        return get("textures/item/jungle_chest_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemJungleDoor() {
        return get("textures/item/jungle_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemJungleHangingSign() {
        return get("textures/item/jungle_hanging_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemJungleSign() {
        return get("textures/item/jungle_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemKelp() {
        return get("textures/item/kelp.png");
    }

    @Override
    public @Nullable Resource<Image> itemKnowledgeBook() {
        return get("textures/item/knowledge_book.png");
    }

    @Override
    public @Nullable Resource<Image> itemLantern() {
        return get("textures/item/lantern.png");
    }

    @Override
    public @Nullable Resource<Image> itemLapisLazuli() {
        return get("textures/item/lapis_lazuli.png");
    }

    @Override
    public @Nullable Resource<Image> itemLavaBucket() {
        return get("textures/item/lava_bucket.png");
    }

    @Override
    public @Nullable Resource<Image> itemLead() {
        return get("textures/item/lead.png");
    }

    @Override
    public @Nullable Resource<Image> itemLeather() {
        return get("textures/item/leather.png");
    }

    @Override
    public @Nullable Resource<Image> itemLeatherBoots() {
        return get("textures/item/leather_boots.png");
    }

    @Override
    public @Nullable Resource<Image> itemLeatherBootsOverlay() {
        return get("textures/item/leather_boots_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> itemLeatherChestplate() {
        return get("textures/item/leather_chestplate.png");
    }

    @Override
    public @Nullable Resource<Image> itemLeatherChestplateOverlay() {
        return get("textures/item/leather_chestplate_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> itemLeatherHelmet() {
        return get("textures/item/leather_helmet.png");
    }

    @Override
    public @Nullable Resource<Image> itemLeatherHelmetOverlay() {
        return get("textures/item/leather_helmet_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> itemLeatherHorseArmor() {
        return get("textures/item/leather_horse_armor.png");
    }

    @Override
    public @Nullable Resource<Image> itemLeatherLeggings() {
        return get("textures/item/leather_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> itemLeatherLeggingsOverlay() {
        return get("textures/item/leather_leggings_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight() {
        return get("textures/item/light.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight00() {
        return get("textures/item/light_00.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight01() {
        return get("textures/item/light_01.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight02() {
        return get("textures/item/light_02.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight03() {
        return get("textures/item/light_03.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight04() {
        return get("textures/item/light_04.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight05() {
        return get("textures/item/light_05.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight06() {
        return get("textures/item/light_06.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight07() {
        return get("textures/item/light_07.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight08() {
        return get("textures/item/light_08.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight09() {
        return get("textures/item/light_09.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight10() {
        return get("textures/item/light_10.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight11() {
        return get("textures/item/light_11.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight12() {
        return get("textures/item/light_12.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight13() {
        return get("textures/item/light_13.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight14() {
        return get("textures/item/light_14.png");
    }

    @Override
    public @Nullable Resource<Image> itemLight15() {
        return get("textures/item/light_15.png");
    }

    @Override
    public @Nullable Resource<Image> itemLightBlueCandle() {
        return get("textures/item/light_blue_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemLightBlueDye() {
        return get("textures/item/light_blue_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemLightGrayCandle() {
        return get("textures/item/light_gray_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemLightGrayDye() {
        return get("textures/item/light_gray_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemLimeCandle() {
        return get("textures/item/lime_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemLimeDye() {
        return get("textures/item/lime_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemLingeringPotion() {
        return get("textures/item/lingering_potion.png");
    }

    @Override
    public @Nullable Resource<Image> itemMace() {
        return get("textures/item/mace.png");
    }

    @Override
    public @Nullable Resource<Image> itemMagentaCandle() {
        return get("textures/item/magenta_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemMagentaDye() {
        return get("textures/item/magenta_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemMagmaCream() {
        return get("textures/item/magma_cream.png");
    }

    @Override
    public @Nullable Resource<Image> itemMangroveBoat() {
        return get("textures/item/mangrove_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemMangroveChestBoat() {
        return get("textures/item/mangrove_chest_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemMangroveDoor() {
        return get("textures/item/mangrove_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemMangroveHangingSign() {
        return get("textures/item/mangrove_hanging_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemMangrovePropagule() {
        return get("textures/item/mangrove_propagule.png");
    }

    @Override
    public @Nullable Resource<Image> itemMangroveSign() {
        return get("textures/item/mangrove_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemMap() {
        return get("textures/item/map.png");
    }

    @Override
    public @Nullable Resource<Image> itemMelonSeeds() {
        return get("textures/item/melon_seeds.png");
    }

    @Override
    public @Nullable Resource<Image> itemMelonSlice() {
        return get("textures/item/melon_slice.png");
    }

    @Override
    public @Nullable Resource<Image> itemMilkBucket() {
        return get("textures/item/milk_bucket.png");
    }

    @Override
    public @Nullable Resource<Image> itemMinecart() {
        return get("textures/item/minecart.png");
    }

    @Override
    public @Nullable Resource<Image> itemMinerPotterySherd() {
        return get("textures/item/miner_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemMojangBannerPattern() {
        return get("textures/item/mojang_banner_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> itemMournerPotterySherd() {
        return get("textures/item/mourner_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemMushroomStew() {
        return get("textures/item/mushroom_stew.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDisc11() {
        return get("textures/item/music_disc_11.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDisc13() {
        return get("textures/item/music_disc_13.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDisc5() {
        return get("textures/item/music_disc_5.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscBlocks() {
        return get("textures/item/music_disc_blocks.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscCat() {
        return get("textures/item/music_disc_cat.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscChirp() {
        return get("textures/item/music_disc_chirp.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscCreator() {
        return get("textures/item/music_disc_creator.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscCreatorMusicBox() {
        return get("textures/item/music_disc_creator_music_box.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscFar() {
        return get("textures/item/music_disc_far.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscMall() {
        return get("textures/item/music_disc_mall.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscMellohi() {
        return get("textures/item/music_disc_mellohi.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscOtherside() {
        return get("textures/item/music_disc_otherside.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscPigstep() {
        return get("textures/item/music_disc_pigstep.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscPrecipice() {
        return get("textures/item/music_disc_precipice.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscRelic() {
        return get("textures/item/music_disc_relic.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscStal() {
        return get("textures/item/music_disc_stal.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscStrad() {
        return get("textures/item/music_disc_strad.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscWait() {
        return get("textures/item/music_disc_wait.png");
    }

    @Override
    public @Nullable Resource<Image> itemMusicDiscWard() {
        return get("textures/item/music_disc_ward.png");
    }

    @Override
    public @Nullable Resource<Image> itemMutton() {
        return get("textures/item/mutton.png");
    }

    @Override
    public @Nullable Resource<Image> itemNameTag() {
        return get("textures/item/name_tag.png");
    }

    @Override
    public @Nullable Resource<Image> itemNautilusShell() {
        return get("textures/item/nautilus_shell.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetherBrick() {
        return get("textures/item/nether_brick.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetherSprouts() {
        return get("textures/item/nether_sprouts.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetherStar() {
        return get("textures/item/nether_star.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetherWart() {
        return get("textures/item/nether_wart.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetheriteAxe() {
        return get("textures/item/netherite_axe.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetheriteBoots() {
        return get("textures/item/netherite_boots.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetheriteChestplate() {
        return get("textures/item/netherite_chestplate.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetheriteHelmet() {
        return get("textures/item/netherite_helmet.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetheriteHoe() {
        return get("textures/item/netherite_hoe.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetheriteIngot() {
        return get("textures/item/netherite_ingot.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetheriteLeggings() {
        return get("textures/item/netherite_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetheritePickaxe() {
        return get("textures/item/netherite_pickaxe.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetheriteScrap() {
        return get("textures/item/netherite_scrap.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetheriteShovel() {
        return get("textures/item/netherite_shovel.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetheriteSword() {
        return get("textures/item/netherite_sword.png");
    }

    @Override
    public @Nullable Resource<Image> itemNetheriteUpgradeSmithingTemplate() {
        return get("textures/item/netherite_upgrade_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemOakBoat() {
        return get("textures/item/oak_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemOakChestBoat() {
        return get("textures/item/oak_chest_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemOakDoor() {
        return get("textures/item/oak_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemOakHangingSign() {
        return get("textures/item/oak_hanging_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemOakSign() {
        return get("textures/item/oak_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemOminousBottle() {
        return get("textures/item/ominous_bottle.png");
    }

    @Override
    public @Nullable Resource<Image> itemOminousTrialKey() {
        return get("textures/item/ominous_trial_key.png");
    }

    @Override
    public @Nullable Resource<Image> itemOrangeCandle() {
        return get("textures/item/orange_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemOrangeDye() {
        return get("textures/item/orange_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemOxidizedCopperDoor() {
        return get("textures/item/oxidized_copper_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemPainting() {
        return get("textures/item/painting.png");
    }

    @Override
    public @Nullable Resource<Image> itemPaper() {
        return get("textures/item/paper.png");
    }

    @Override
    public @Nullable Resource<Image> itemPhantomMembrane() {
        return get("textures/item/phantom_membrane.png");
    }

    @Override
    public @Nullable Resource<Image> itemPiglinBannerPattern() {
        return get("textures/item/piglin_banner_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> itemPinkCandle() {
        return get("textures/item/pink_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemPinkDye() {
        return get("textures/item/pink_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemPinkPetals() {
        return get("textures/item/pink_petals.png");
    }

    @Override
    public @Nullable Resource<Image> itemPitcherPlant() {
        return get("textures/item/pitcher_plant.png");
    }

    @Override
    public @Nullable Resource<Image> itemPitcherPod() {
        return get("textures/item/pitcher_pod.png");
    }

    @Override
    public @Nullable Resource<Image> itemPlentyPotterySherd() {
        return get("textures/item/plenty_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemPointedDripstone() {
        return get("textures/item/pointed_dripstone.png");
    }

    @Override
    public @Nullable Resource<Image> itemPoisonousPotato() {
        return get("textures/item/poisonous_potato.png");
    }

    @Override
    public @Nullable Resource<Image> itemPoppedChorusFruit() {
        return get("textures/item/popped_chorus_fruit.png");
    }

    @Override
    public @Nullable Resource<Image> itemPorkchop() {
        return get("textures/item/porkchop.png");
    }

    @Override
    public @Nullable Resource<Image> itemPotato() {
        return get("textures/item/potato.png");
    }

    @Override
    public @Nullable Resource<Image> itemPotion() {
        return get("textures/item/potion.png");
    }

    @Override
    public @Nullable Resource<Image> itemPotionOverlay() {
        return get("textures/item/potion_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> itemPowderSnowBucket() {
        return get("textures/item/powder_snow_bucket.png");
    }

    @Override
    public @Nullable Resource<Image> itemPrismarineCrystals() {
        return get("textures/item/prismarine_crystals.png");
    }

    @Override
    public @Nullable Resource<Image> itemPrismarineShard() {
        return get("textures/item/prismarine_shard.png");
    }

    @Override
    public @Nullable Resource<Image> itemPrizePotterySherd() {
        return get("textures/item/prize_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemPufferfish() {
        return get("textures/item/pufferfish.png");
    }

    @Override
    public @Nullable Resource<Image> itemPufferfishBucket() {
        return get("textures/item/pufferfish_bucket.png");
    }

    @Override
    public @Nullable Resource<Image> itemPumpkinPie() {
        return get("textures/item/pumpkin_pie.png");
    }

    @Override
    public @Nullable Resource<Image> itemPumpkinSeeds() {
        return get("textures/item/pumpkin_seeds.png");
    }

    @Override
    public @Nullable Resource<Image> itemPurpleCandle() {
        return get("textures/item/purple_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemPurpleDye() {
        return get("textures/item/purple_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemQuartz() {
        return get("textures/item/quartz.png");
    }

    @Override
    public @Nullable Resource<Image> itemRabbit() {
        return get("textures/item/rabbit.png");
    }

    @Override
    public @Nullable Resource<Image> itemRabbitFoot() {
        return get("textures/item/rabbit_foot.png");
    }

    @Override
    public @Nullable Resource<Image> itemRabbitHide() {
        return get("textures/item/rabbit_hide.png");
    }

    @Override
    public @Nullable Resource<Image> itemRabbitStew() {
        return get("textures/item/rabbit_stew.png");
    }

    @Override
    public @Nullable Resource<Image> itemRaiserArmorTrimSmithingTemplate() {
        return get("textures/item/raiser_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemRawCopper() {
        return get("textures/item/raw_copper.png");
    }

    @Override
    public @Nullable Resource<Image> itemRawGold() {
        return get("textures/item/raw_gold.png");
    }

    @Override
    public @Nullable Resource<Image> itemRawIron() {
        return get("textures/item/raw_iron.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass00() {
        return get("textures/item/recovery_compass_00.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass01() {
        return get("textures/item/recovery_compass_01.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass02() {
        return get("textures/item/recovery_compass_02.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass03() {
        return get("textures/item/recovery_compass_03.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass04() {
        return get("textures/item/recovery_compass_04.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass05() {
        return get("textures/item/recovery_compass_05.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass06() {
        return get("textures/item/recovery_compass_06.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass07() {
        return get("textures/item/recovery_compass_07.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass08() {
        return get("textures/item/recovery_compass_08.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass09() {
        return get("textures/item/recovery_compass_09.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass10() {
        return get("textures/item/recovery_compass_10.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass11() {
        return get("textures/item/recovery_compass_11.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass12() {
        return get("textures/item/recovery_compass_12.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass13() {
        return get("textures/item/recovery_compass_13.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass14() {
        return get("textures/item/recovery_compass_14.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass15() {
        return get("textures/item/recovery_compass_15.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass16() {
        return get("textures/item/recovery_compass_16.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass17() {
        return get("textures/item/recovery_compass_17.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass18() {
        return get("textures/item/recovery_compass_18.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass19() {
        return get("textures/item/recovery_compass_19.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass20() {
        return get("textures/item/recovery_compass_20.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass21() {
        return get("textures/item/recovery_compass_21.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass22() {
        return get("textures/item/recovery_compass_22.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass23() {
        return get("textures/item/recovery_compass_23.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass24() {
        return get("textures/item/recovery_compass_24.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass25() {
        return get("textures/item/recovery_compass_25.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass26() {
        return get("textures/item/recovery_compass_26.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass27() {
        return get("textures/item/recovery_compass_27.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass28() {
        return get("textures/item/recovery_compass_28.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass29() {
        return get("textures/item/recovery_compass_29.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass30() {
        return get("textures/item/recovery_compass_30.png");
    }

    @Override
    public @Nullable Resource<Image> itemRecoveryCompass31() {
        return get("textures/item/recovery_compass_31.png");
    }

    @Override
    public @Nullable Resource<Image> itemRedCandle() {
        return get("textures/item/red_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemRedDye() {
        return get("textures/item/red_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemRedstone() {
        return get("textures/item/redstone.png");
    }

    @Override
    public @Nullable Resource<Image> itemRepeater() {
        return get("textures/item/repeater.png");
    }

    @Override
    public @Nullable Resource<Image> itemRibArmorTrimSmithingTemplate() {
        return get("textures/item/rib_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemRottenFlesh() {
        return get("textures/item/rotten_flesh.png");
    }

    @Override
    public @Nullable Resource<Image> itemSaddle() {
        return get("textures/item/saddle.png");
    }

    @Override
    public @Nullable Resource<Image> itemSalmon() {
        return get("textures/item/salmon.png");
    }

    @Override
    public @Nullable Resource<Image> itemSalmonBucket() {
        return get("textures/item/salmon_bucket.png");
    }

    @Override
    public @Nullable Resource<Image> itemScrapePotterySherd() {
        return get("textures/item/scrape_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemSeaPickle() {
        return get("textures/item/sea_pickle.png");
    }

    @Override
    public @Nullable Resource<Image> itemSeagrass() {
        return get("textures/item/seagrass.png");
    }

    @Override
    public @Nullable Resource<Image> itemSentryArmorTrimSmithingTemplate() {
        return get("textures/item/sentry_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemShaperArmorTrimSmithingTemplate() {
        return get("textures/item/shaper_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemSheafPotterySherd() {
        return get("textures/item/sheaf_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemShears() {
        return get("textures/item/shears.png");
    }

    @Override
    public @Nullable Resource<Image> itemShelterPotterySherd() {
        return get("textures/item/shelter_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemShulkerShell() {
        return get("textures/item/shulker_shell.png");
    }

    @Override
    public @Nullable Resource<Image> itemSilenceArmorTrimSmithingTemplate() {
        return get("textures/item/silence_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemSkullBannerPattern() {
        return get("textures/item/skull_banner_pattern.png");
    }

    @Override
    public @Nullable Resource<Image> itemSkullPotterySherd() {
        return get("textures/item/skull_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemSlimeBall() {
        return get("textures/item/slime_ball.png");
    }

    @Override
    public @Nullable Resource<Image> itemSnifferEgg() {
        return get("textures/item/sniffer_egg.png");
    }

    @Override
    public @Nullable Resource<Image> itemSnortPotterySherd() {
        return get("textures/item/snort_pottery_sherd.png");
    }

    @Override
    public @Nullable Resource<Image> itemSnoutArmorTrimSmithingTemplate() {
        return get("textures/item/snout_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemSnowball() {
        return get("textures/item/snowball.png");
    }

    @Override
    public @Nullable Resource<Image> itemSoulCampfire() {
        return get("textures/item/soul_campfire.png");
    }

    @Override
    public @Nullable Resource<Image> itemSoulLantern() {
        return get("textures/item/soul_lantern.png");
    }

    @Override
    public @Nullable Resource<Image> itemSpawnEgg() {
        return get("textures/item/spawn_egg.png");
    }

    @Override
    public @Nullable Resource<Image> itemSpawnEggOverlay() {
        return get("textures/item/spawn_egg_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> itemSpectralArrow() {
        return get("textures/item/spectral_arrow.png");
    }

    @Override
    public @Nullable Resource<Image> itemSpiderEye() {
        return get("textures/item/spider_eye.png");
    }

    @Override
    public @Nullable Resource<Image> itemSpireArmorTrimSmithingTemplate() {
        return get("textures/item/spire_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemSplashPotion() {
        return get("textures/item/splash_potion.png");
    }

    @Override
    public @Nullable Resource<Image> itemSpruceBoat() {
        return get("textures/item/spruce_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemSpruceChestBoat() {
        return get("textures/item/spruce_chest_boat.png");
    }

    @Override
    public @Nullable Resource<Image> itemSpruceDoor() {
        return get("textures/item/spruce_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemSpruceHangingSign() {
        return get("textures/item/spruce_hanging_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemSpruceSign() {
        return get("textures/item/spruce_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemSpyglass() {
        return get("textures/item/spyglass.png");
    }

    @Override
    public @Nullable Resource<Image> itemSpyglassModel() {
        return get("textures/item/spyglass_model.png");
    }

    @Override
    public @Nullable Resource<Image> itemStick() {
        return get("textures/item/stick.png");
    }

    @Override
    public @Nullable Resource<Image> itemStoneAxe() {
        return get("textures/item/stone_axe.png");
    }

    @Override
    public @Nullable Resource<Image> itemStoneHoe() {
        return get("textures/item/stone_hoe.png");
    }

    @Override
    public @Nullable Resource<Image> itemStonePickaxe() {
        return get("textures/item/stone_pickaxe.png");
    }

    @Override
    public @Nullable Resource<Image> itemStoneShovel() {
        return get("textures/item/stone_shovel.png");
    }

    @Override
    public @Nullable Resource<Image> itemStoneSword() {
        return get("textures/item/stone_sword.png");
    }

    @Override
    public @Nullable Resource<Image> itemString() {
        return get("textures/item/string.png");
    }

    @Override
    public @Nullable Resource<Image> itemStructureVoid() {
        return get("textures/item/structure_void.png");
    }

    @Override
    public @Nullable Resource<Image> itemSugar() {
        return get("textures/item/sugar.png");
    }

    @Override
    public @Nullable Resource<Image> itemSugarCane() {
        return get("textures/item/sugar_cane.png");
    }

    @Override
    public @Nullable Resource<Image> itemSuspiciousStew() {
        return get("textures/item/suspicious_stew.png");
    }

    @Override
    public @Nullable Resource<Image> itemSweetBerries() {
        return get("textures/item/sweet_berries.png");
    }

    @Override
    public @Nullable Resource<Image> itemTadpoleBucket() {
        return get("textures/item/tadpole_bucket.png");
    }

    @Override
    public @Nullable Resource<Image> itemTideArmorTrimSmithingTemplate() {
        return get("textures/item/tide_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemTippedArrowBase() {
        return get("textures/item/tipped_arrow_base.png");
    }

    @Override
    public @Nullable Resource<Image> itemTippedArrowHead() {
        return get("textures/item/tipped_arrow_head.png");
    }

    @Override
    public @Nullable Resource<Image> itemTntMinecart() {
        return get("textures/item/tnt_minecart.png");
    }

    @Override
    public @Nullable Resource<Image> itemTorchflowerSeeds() {
        return get("textures/item/torchflower_seeds.png");
    }

    @Override
    public @Nullable Resource<Image> itemTotemOfUndying() {
        return get("textures/item/totem_of_undying.png");
    }

    @Override
    public @Nullable Resource<Image> itemTrialKey() {
        return get("textures/item/trial_key.png");
    }

    @Override
    public @Nullable Resource<Image> itemTrident() {
        return get("textures/item/trident.png");
    }

    @Override
    public @Nullable Resource<Image> itemTropicalFish() {
        return get("textures/item/tropical_fish.png");
    }

    @Override
    public @Nullable Resource<Image> itemTropicalFishBucket() {
        return get("textures/item/tropical_fish_bucket.png");
    }

    @Override
    public @Nullable Resource<Image> itemTurtleEgg() {
        return get("textures/item/turtle_egg.png");
    }

    @Override
    public @Nullable Resource<Image> itemTurtleHelmet() {
        return get("textures/item/turtle_helmet.png");
    }

    @Override
    public @Nullable Resource<Image> itemTurtleScute() {
        return get("textures/item/turtle_scute.png");
    }

    @Override
    public @Nullable Resource<Image> itemVexArmorTrimSmithingTemplate() {
        return get("textures/item/vex_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemWardArmorTrimSmithingTemplate() {
        return get("textures/item/ward_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemWarpedDoor() {
        return get("textures/item/warped_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemWarpedFungusOnAStick() {
        return get("textures/item/warped_fungus_on_a_stick.png");
    }

    @Override
    public @Nullable Resource<Image> itemWarpedHangingSign() {
        return get("textures/item/warped_hanging_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemWarpedSign() {
        return get("textures/item/warped_sign.png");
    }

    @Override
    public @Nullable Resource<Image> itemWaterBucket() {
        return get("textures/item/water_bucket.png");
    }

    @Override
    public @Nullable Resource<Image> itemWayfinderArmorTrimSmithingTemplate() {
        return get("textures/item/wayfinder_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemWeatheredCopperDoor() {
        return get("textures/item/weathered_copper_door.png");
    }

    @Override
    public @Nullable Resource<Image> itemWheat() {
        return get("textures/item/wheat.png");
    }

    @Override
    public @Nullable Resource<Image> itemWheatSeeds() {
        return get("textures/item/wheat_seeds.png");
    }

    @Override
    public @Nullable Resource<Image> itemWhiteCandle() {
        return get("textures/item/white_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemWhiteDye() {
        return get("textures/item/white_dye.png");
    }

    @Override
    public @Nullable Resource<Image> itemWildArmorTrimSmithingTemplate() {
        return get("textures/item/wild_armor_trim_smithing_template.png");
    }

    @Override
    public @Nullable Resource<Image> itemWindCharge() {
        return get("textures/item/wind_charge.png");
    }

    @Override
    public @Nullable Resource<Image> itemWolfArmor() {
        return get("textures/item/wolf_armor.png");
    }

    @Override
    public @Nullable Resource<Image> itemWolfArmorOverlay() {
        return get("textures/item/wolf_armor_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> itemWoodenAxe() {
        return get("textures/item/wooden_axe.png");
    }

    @Override
    public @Nullable Resource<Image> itemWoodenHoe() {
        return get("textures/item/wooden_hoe.png");
    }

    @Override
    public @Nullable Resource<Image> itemWoodenPickaxe() {
        return get("textures/item/wooden_pickaxe.png");
    }

    @Override
    public @Nullable Resource<Image> itemWoodenShovel() {
        return get("textures/item/wooden_shovel.png");
    }

    @Override
    public @Nullable Resource<Image> itemWoodenSword() {
        return get("textures/item/wooden_sword.png");
    }

    @Override
    public @Nullable Resource<Image> itemWritableBook() {
        return get("textures/item/writable_book.png");
    }

    @Override
    public @Nullable Resource<Image> itemWrittenBook() {
        return get("textures/item/written_book.png");
    }

    @Override
    public @Nullable Resource<Image> itemYellowCandle() {
        return get("textures/item/yellow_candle.png");
    }

    @Override
    public @Nullable Resource<Image> itemYellowDye() {
        return get("textures/item/yellow_dye.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsBlackBanner() {
        return get("textures/map/decorations/black_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsBlueBanner() {
        return get("textures/map/decorations/blue_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsBlueMarker() {
        return get("textures/map/decorations/blue_marker.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsBrownBanner() {
        return get("textures/map/decorations/brown_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsCyanBanner() {
        return get("textures/map/decorations/cyan_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsDesertVillage() {
        return get("textures/map/decorations/desert_village.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsFrame() {
        return get("textures/map/decorations/frame.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsGrayBanner() {
        return get("textures/map/decorations/gray_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsGreenBanner() {
        return get("textures/map/decorations/green_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsJungleTemple() {
        return get("textures/map/decorations/jungle_temple.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsLightBlueBanner() {
        return get("textures/map/decorations/light_blue_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsLightGrayBanner() {
        return get("textures/map/decorations/light_gray_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsLimeBanner() {
        return get("textures/map/decorations/lime_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsMagentaBanner() {
        return get("textures/map/decorations/magenta_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsOceanMonument() {
        return get("textures/map/decorations/ocean_monument.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsOrangeBanner() {
        return get("textures/map/decorations/orange_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsPinkBanner() {
        return get("textures/map/decorations/pink_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsPlainsVillage() {
        return get("textures/map/decorations/plains_village.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsPlayer() {
        return get("textures/map/decorations/player.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsPlayerOffLimits() {
        return get("textures/map/decorations/player_off_limits.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsPlayerOffMap() {
        return get("textures/map/decorations/player_off_map.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsPurpleBanner() {
        return get("textures/map/decorations/purple_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsRedBanner() {
        return get("textures/map/decorations/red_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsRedMarker() {
        return get("textures/map/decorations/red_marker.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsRedX() {
        return get("textures/map/decorations/red_x.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsSavannaVillage() {
        return get("textures/map/decorations/savanna_village.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsSnowyVillage() {
        return get("textures/map/decorations/snowy_village.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsSwampHut() {
        return get("textures/map/decorations/swamp_hut.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsTaigaVillage() {
        return get("textures/map/decorations/taiga_village.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsTargetPoint() {
        return get("textures/map/decorations/target_point.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsTargetX() {
        return get("textures/map/decorations/target_x.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsTrialChambers() {
        return get("textures/map/decorations/trial_chambers.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsWhiteBanner() {
        return get("textures/map/decorations/white_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsWoodlandMansion() {
        return get("textures/map/decorations/woodland_mansion.png");
    }

    @Override
    public @Nullable Resource<Image> mapDecorationsYellowBanner() {
        return get("textures/map/decorations/yellow_banner.png");
    }

    @Override
    public @Nullable Resource<Image> mapMapBackground() {
        return get("textures/map/map_background.png");
    }

    @Override
    public @Nullable Resource<Image> mapMapBackgroundCheckerboard() {
        return get("textures/map/map_background_checkerboard.png");
    }

    @Override
    public @Nullable Resource<Image> miscCreditsVignette() {
        return get("textures/misc/credits_vignette.png");
    }

    @Override
    public @Nullable Resource<Image> miscEnchantedGlintEntity() {
        return get("textures/misc/enchanted_glint_entity.png");
    }

    @Override
    public @Nullable Resource<Image> miscEnchantedGlintItem() {
        return get("textures/misc/enchanted_glint_item.png");
    }

    @Override
    public @Nullable Resource<Image> miscForcefield() {
        return get("textures/misc/forcefield.png");
    }

    @Override
    public @Nullable Resource<Image> miscNausea() {
        return get("textures/misc/nausea.png");
    }

    @Override
    public @Nullable Resource<Image> miscPowderSnowOutline() {
        return get("textures/misc/powder_snow_outline.png");
    }

    @Override
    public @Nullable Resource<Image> miscPumpkinblur() {
        return get("textures/misc/pumpkinblur.png");
    }

    @Override
    public @Nullable Resource<Image> miscShadow() {
        return get("textures/misc/shadow.png");
    }

    @Override
    public @Nullable Resource<Image> miscSpyglassScope() {
        return get("textures/misc/spyglass_scope.png");
    }

    @Override
    public @Nullable Resource<Image> miscUnderwater() {
        return get("textures/misc/underwater.png");
    }

    @Override
    public @Nullable Resource<Image> miscUnknownPack() {
        return get("textures/misc/unknown_pack.png");
    }

    @Override
    public @Nullable Resource<Image> miscUnknownServer() {
        return get("textures/misc/unknown_server.png");
    }

    @Override
    public @Nullable Resource<Image> miscVignette() {
        return get("textures/misc/vignette.png");
    }

    @Override
    public @Nullable Resource<Image> miscWhite() {
        return get("textures/misc/white.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectAbsorption() {
        return get("textures/mob_effect/absorption.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectBadOmen() {
        return get("textures/mob_effect/bad_omen.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectBlindness() {
        return get("textures/mob_effect/blindness.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectConduitPower() {
        return get("textures/mob_effect/conduit_power.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectDarkness() {
        return get("textures/mob_effect/darkness.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectDolphinsGrace() {
        return get("textures/mob_effect/dolphins_grace.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectFireResistance() {
        return get("textures/mob_effect/fire_resistance.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectGlowing() {
        return get("textures/mob_effect/glowing.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectHaste() {
        return get("textures/mob_effect/haste.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectHealthBoost() {
        return get("textures/mob_effect/health_boost.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectHeroOfTheVillage() {
        return get("textures/mob_effect/hero_of_the_village.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectHunger() {
        return get("textures/mob_effect/hunger.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectInfested() {
        return get("textures/mob_effect/infested.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectInstantDamage() {
        return get("textures/mob_effect/instant_damage.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectInstantHealth() {
        return get("textures/mob_effect/instant_health.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectInvisibility() {
        return get("textures/mob_effect/invisibility.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectJumpBoost() {
        return get("textures/mob_effect/jump_boost.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectLevitation() {
        return get("textures/mob_effect/levitation.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectLuck() {
        return get("textures/mob_effect/luck.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectMiningFatigue() {
        return get("textures/mob_effect/mining_fatigue.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectNausea() {
        return get("textures/mob_effect/nausea.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectNightVision() {
        return get("textures/mob_effect/night_vision.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectOozing() {
        return get("textures/mob_effect/oozing.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectPoison() {
        return get("textures/mob_effect/poison.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectRaidOmen() {
        return get("textures/mob_effect/raid_omen.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectRegeneration() {
        return get("textures/mob_effect/regeneration.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectResistance() {
        return get("textures/mob_effect/resistance.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectSaturation() {
        return get("textures/mob_effect/saturation.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectSlowFalling() {
        return get("textures/mob_effect/slow_falling.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectSlowness() {
        return get("textures/mob_effect/slowness.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectSpeed() {
        return get("textures/mob_effect/speed.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectStrength() {
        return get("textures/mob_effect/strength.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectTrialOmen() {
        return get("textures/mob_effect/trial_omen.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectUnluck() {
        return get("textures/mob_effect/unluck.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectWaterBreathing() {
        return get("textures/mob_effect/water_breathing.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectWeakness() {
        return get("textures/mob_effect/weakness.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectWeaving() {
        return get("textures/mob_effect/weaving.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectWindCharged() {
        return get("textures/mob_effect/wind_charged.png");
    }

    @Override
    public @Nullable Resource<Image> mobEffectWither() {
        return get("textures/mob_effect/wither.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorChainmailLayer1() {
        return get("textures/models/armor/chainmail_layer_1.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorChainmailLayer2() {
        return get("textures/models/armor/chainmail_layer_2.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorDiamondLayer1() {
        return get("textures/models/armor/diamond_layer_1.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorDiamondLayer2() {
        return get("textures/models/armor/diamond_layer_2.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorGoldLayer1() {
        return get("textures/models/armor/gold_layer_1.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorGoldLayer2() {
        return get("textures/models/armor/gold_layer_2.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorIronLayer1() {
        return get("textures/models/armor/iron_layer_1.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorIronLayer2() {
        return get("textures/models/armor/iron_layer_2.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorLeatherLayer1() {
        return get("textures/models/armor/leather_layer_1.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorLeatherLayer1Overlay() {
        return get("textures/models/armor/leather_layer_1_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorLeatherLayer2() {
        return get("textures/models/armor/leather_layer_2.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorLeatherLayer2Overlay() {
        return get("textures/models/armor/leather_layer_2_overlay.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorNetheriteLayer1() {
        return get("textures/models/armor/netherite_layer_1.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorNetheriteLayer2() {
        return get("textures/models/armor/netherite_layer_2.png");
    }

    @Override
    public @Nullable Resource<Image> modelsArmorTurtleLayer1() {
        return get("textures/models/armor/turtle_layer_1.png");
    }

    @Override
    public @Nullable Resource<Image> paintingAlban() {
        return get("textures/painting/alban.png");
    }

    @Override
    public @Nullable Resource<Image> paintingAztec() {
        return get("textures/painting/aztec.png");
    }

    @Override
    public @Nullable Resource<Image> paintingAztec2() {
        return get("textures/painting/aztec2.png");
    }

    @Override
    public @Nullable Resource<Image> paintingBack() {
        return get("textures/painting/back.png");
    }

    @Override
    public @Nullable Resource<Image> paintingBackyard() {
        return get("textures/painting/backyard.png");
    }

    @Override
    public @Nullable Resource<Image> paintingBaroque() {
        return get("textures/painting/baroque.png");
    }

    @Override
    public @Nullable Resource<Image> paintingBomb() {
        return get("textures/painting/bomb.png");
    }

    @Override
    public @Nullable Resource<Image> paintingBouquet() {
        return get("textures/painting/bouquet.png");
    }

    @Override
    public @Nullable Resource<Image> paintingBurningSkull() {
        return get("textures/painting/burning_skull.png");
    }

    @Override
    public @Nullable Resource<Image> paintingBust() {
        return get("textures/painting/bust.png");
    }

    @Override
    public @Nullable Resource<Image> paintingCavebird() {
        return get("textures/painting/cavebird.png");
    }

    @Override
    public @Nullable Resource<Image> paintingChanging() {
        return get("textures/painting/changing.png");
    }

    @Override
    public @Nullable Resource<Image> paintingCotan() {
        return get("textures/painting/cotan.png");
    }

    @Override
    public @Nullable Resource<Image> paintingCourbet() {
        return get("textures/painting/courbet.png");
    }

    @Override
    public @Nullable Resource<Image> paintingCreebet() {
        return get("textures/painting/creebet.png");
    }

    @Override
    public @Nullable Resource<Image> paintingDonkeyKong() {
        return get("textures/painting/donkey_kong.png");
    }

    @Override
    public @Nullable Resource<Image> paintingEarth() {
        return get("textures/painting/earth.png");
    }

    @Override
    public @Nullable Resource<Image> paintingEndboss() {
        return get("textures/painting/endboss.png");
    }

    @Override
    public @Nullable Resource<Image> paintingFern() {
        return get("textures/painting/fern.png");
    }

    @Override
    public @Nullable Resource<Image> paintingFighters() {
        return get("textures/painting/fighters.png");
    }

    @Override
    public @Nullable Resource<Image> paintingFinding() {
        return get("textures/painting/finding.png");
    }

    @Override
    public @Nullable Resource<Image> paintingFire() {
        return get("textures/painting/fire.png");
    }

    @Override
    public @Nullable Resource<Image> paintingGraham() {
        return get("textures/painting/graham.png");
    }

    @Override
    public @Nullable Resource<Image> paintingHumble() {
        return get("textures/painting/humble.png");
    }

    @Override
    public @Nullable Resource<Image> paintingKebab() {
        return get("textures/painting/kebab.png");
    }

    @Override
    public @Nullable Resource<Image> paintingLowmist() {
        return get("textures/painting/lowmist.png");
    }

    @Override
    public @Nullable Resource<Image> paintingMatch() {
        return get("textures/painting/match.png");
    }

    @Override
    public @Nullable Resource<Image> paintingMeditative() {
        return get("textures/painting/meditative.png");
    }

    @Override
    public @Nullable Resource<Image> paintingOrb() {
        return get("textures/painting/orb.png");
    }

    @Override
    public @Nullable Resource<Image> paintingOwlemons() {
        return get("textures/painting/owlemons.png");
    }

    @Override
    public @Nullable Resource<Image> paintingPassage() {
        return get("textures/painting/passage.png");
    }

    @Override
    public @Nullable Resource<Image> paintingPigscene() {
        return get("textures/painting/pigscene.png");
    }

    @Override
    public @Nullable Resource<Image> paintingPlant() {
        return get("textures/painting/plant.png");
    }

    @Override
    public @Nullable Resource<Image> paintingPointer() {
        return get("textures/painting/pointer.png");
    }

    @Override
    public @Nullable Resource<Image> paintingPond() {
        return get("textures/painting/pond.png");
    }

    @Override
    public @Nullable Resource<Image> paintingPool() {
        return get("textures/painting/pool.png");
    }

    @Override
    public @Nullable Resource<Image> paintingPrairieRide() {
        return get("textures/painting/prairie_ride.png");
    }

    @Override
    public @Nullable Resource<Image> paintingSea() {
        return get("textures/painting/sea.png");
    }

    @Override
    public @Nullable Resource<Image> paintingSkeleton() {
        return get("textures/painting/skeleton.png");
    }

    @Override
    public @Nullable Resource<Image> paintingSkullAndRoses() {
        return get("textures/painting/skull_and_roses.png");
    }

    @Override
    public @Nullable Resource<Image> paintingStage() {
        return get("textures/painting/stage.png");
    }

    @Override
    public @Nullable Resource<Image> paintingSunflowers() {
        return get("textures/painting/sunflowers.png");
    }

    @Override
    public @Nullable Resource<Image> paintingSunset() {
        return get("textures/painting/sunset.png");
    }

    @Override
    public @Nullable Resource<Image> paintingTides() {
        return get("textures/painting/tides.png");
    }

    @Override
    public @Nullable Resource<Image> paintingUnpacked() {
        return get("textures/painting/unpacked.png");
    }

    @Override
    public @Nullable Resource<Image> paintingVoid() {
        return get("textures/painting/void.png");
    }

    @Override
    public @Nullable Resource<Image> paintingWanderer() {
        return get("textures/painting/wanderer.png");
    }

    @Override
    public @Nullable Resource<Image> paintingWasteland() {
        return get("textures/painting/wasteland.png");
    }

    @Override
    public @Nullable Resource<Image> paintingWater() {
        return get("textures/painting/water.png");
    }

    @Override
    public @Nullable Resource<Image> paintingWind() {
        return get("textures/painting/wind.png");
    }

    @Override
    public @Nullable Resource<Image> paintingWither() {
        return get("textures/painting/wither.png");
    }

    @Override
    public @Nullable Resource<Image> particleAngry() {
        return get("textures/particle/angry.png");
    }

    @Override
    public @Nullable Resource<Image> particleBigSmoke0() {
        return get("textures/particle/big_smoke_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleBigSmoke1() {
        return get("textures/particle/big_smoke_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleBigSmoke10() {
        return get("textures/particle/big_smoke_10.png");
    }

    @Override
    public @Nullable Resource<Image> particleBigSmoke11() {
        return get("textures/particle/big_smoke_11.png");
    }

    @Override
    public @Nullable Resource<Image> particleBigSmoke2() {
        return get("textures/particle/big_smoke_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleBigSmoke3() {
        return get("textures/particle/big_smoke_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleBigSmoke4() {
        return get("textures/particle/big_smoke_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleBigSmoke5() {
        return get("textures/particle/big_smoke_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleBigSmoke6() {
        return get("textures/particle/big_smoke_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleBigSmoke7() {
        return get("textures/particle/big_smoke_7.png");
    }

    @Override
    public @Nullable Resource<Image> particleBigSmoke8() {
        return get("textures/particle/big_smoke_8.png");
    }

    @Override
    public @Nullable Resource<Image> particleBigSmoke9() {
        return get("textures/particle/big_smoke_9.png");
    }

    @Override
    public @Nullable Resource<Image> particleBubble() {
        return get("textures/particle/bubble.png");
    }

    @Override
    public @Nullable Resource<Image> particleBubblePop0() {
        return get("textures/particle/bubble_pop_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleBubblePop1() {
        return get("textures/particle/bubble_pop_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleBubblePop2() {
        return get("textures/particle/bubble_pop_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleBubblePop3() {
        return get("textures/particle/bubble_pop_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleBubblePop4() {
        return get("textures/particle/bubble_pop_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleCherry0() {
        return get("textures/particle/cherry_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleCherry1() {
        return get("textures/particle/cherry_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleCherry10() {
        return get("textures/particle/cherry_10.png");
    }

    @Override
    public @Nullable Resource<Image> particleCherry11() {
        return get("textures/particle/cherry_11.png");
    }

    @Override
    public @Nullable Resource<Image> particleCherry2() {
        return get("textures/particle/cherry_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleCherry3() {
        return get("textures/particle/cherry_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleCherry4() {
        return get("textures/particle/cherry_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleCherry5() {
        return get("textures/particle/cherry_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleCherry6() {
        return get("textures/particle/cherry_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleCherry7() {
        return get("textures/particle/cherry_7.png");
    }

    @Override
    public @Nullable Resource<Image> particleCherry8() {
        return get("textures/particle/cherry_8.png");
    }

    @Override
    public @Nullable Resource<Image> particleCherry9() {
        return get("textures/particle/cherry_9.png");
    }

    @Override
    public @Nullable Resource<Image> particleCriticalHit() {
        return get("textures/particle/critical_hit.png");
    }

    @Override
    public @Nullable Resource<Image> particleDamage() {
        return get("textures/particle/damage.png");
    }

    @Override
    public @Nullable Resource<Image> particleDripFall() {
        return get("textures/particle/drip_fall.png");
    }

    @Override
    public @Nullable Resource<Image> particleDripHang() {
        return get("textures/particle/drip_hang.png");
    }

    @Override
    public @Nullable Resource<Image> particleDripLand() {
        return get("textures/particle/drip_land.png");
    }

    @Override
    public @Nullable Resource<Image> particleEffect0() {
        return get("textures/particle/effect_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleEffect1() {
        return get("textures/particle/effect_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleEffect2() {
        return get("textures/particle/effect_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleEffect3() {
        return get("textures/particle/effect_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleEffect4() {
        return get("textures/particle/effect_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleEffect5() {
        return get("textures/particle/effect_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleEffect6() {
        return get("textures/particle/effect_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleEffect7() {
        return get("textures/particle/effect_7.png");
    }

    @Override
    public @Nullable Resource<Image> particleEnchantedHit() {
        return get("textures/particle/enchanted_hit.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion0() {
        return get("textures/particle/explosion_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion1() {
        return get("textures/particle/explosion_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion10() {
        return get("textures/particle/explosion_10.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion11() {
        return get("textures/particle/explosion_11.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion12() {
        return get("textures/particle/explosion_12.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion13() {
        return get("textures/particle/explosion_13.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion14() {
        return get("textures/particle/explosion_14.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion15() {
        return get("textures/particle/explosion_15.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion2() {
        return get("textures/particle/explosion_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion3() {
        return get("textures/particle/explosion_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion4() {
        return get("textures/particle/explosion_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion5() {
        return get("textures/particle/explosion_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion6() {
        return get("textures/particle/explosion_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion7() {
        return get("textures/particle/explosion_7.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion8() {
        return get("textures/particle/explosion_8.png");
    }

    @Override
    public @Nullable Resource<Image> particleExplosion9() {
        return get("textures/particle/explosion_9.png");
    }

    @Override
    public @Nullable Resource<Image> particleFlame() {
        return get("textures/particle/flame.png");
    }

    @Override
    public @Nullable Resource<Image> particleFlash() {
        return get("textures/particle/flash.png");
    }

    @Override
    public @Nullable Resource<Image> particleGeneric0() {
        return get("textures/particle/generic_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleGeneric1() {
        return get("textures/particle/generic_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleGeneric2() {
        return get("textures/particle/generic_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleGeneric3() {
        return get("textures/particle/generic_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleGeneric4() {
        return get("textures/particle/generic_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleGeneric5() {
        return get("textures/particle/generic_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleGeneric6() {
        return get("textures/particle/generic_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleGeneric7() {
        return get("textures/particle/generic_7.png");
    }

    @Override
    public @Nullable Resource<Image> particleGlint() {
        return get("textures/particle/glint.png");
    }

    @Override
    public @Nullable Resource<Image> particleGlitter0() {
        return get("textures/particle/glitter_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleGlitter1() {
        return get("textures/particle/glitter_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleGlitter2() {
        return get("textures/particle/glitter_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleGlitter3() {
        return get("textures/particle/glitter_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleGlitter4() {
        return get("textures/particle/glitter_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleGlitter5() {
        return get("textures/particle/glitter_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleGlitter6() {
        return get("textures/particle/glitter_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleGlitter7() {
        return get("textures/particle/glitter_7.png");
    }

    @Override
    public @Nullable Resource<Image> particleGlow() {
        return get("textures/particle/glow.png");
    }

    @Override
    public @Nullable Resource<Image> particleGoldheart0() {
        return get("textures/particle/goldheart_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleGoldheart1() {
        return get("textures/particle/goldheart_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleGoldheart2() {
        return get("textures/particle/goldheart_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleGust0() {
        return get("textures/particle/gust_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleGust1() {
        return get("textures/particle/gust_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleGust10() {
        return get("textures/particle/gust_10.png");
    }

    @Override
    public @Nullable Resource<Image> particleGust11() {
        return get("textures/particle/gust_11.png");
    }

    @Override
    public @Nullable Resource<Image> particleGust2() {
        return get("textures/particle/gust_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleGust3() {
        return get("textures/particle/gust_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleGust4() {
        return get("textures/particle/gust_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleGust5() {
        return get("textures/particle/gust_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleGust6() {
        return get("textures/particle/gust_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleGust7() {
        return get("textures/particle/gust_7.png");
    }

    @Override
    public @Nullable Resource<Image> particleGust8() {
        return get("textures/particle/gust_8.png");
    }

    @Override
    public @Nullable Resource<Image> particleGust9() {
        return get("textures/particle/gust_9.png");
    }

    @Override
    public @Nullable Resource<Image> particleHeart() {
        return get("textures/particle/heart.png");
    }

    @Override
    public @Nullable Resource<Image> particleInfested() {
        return get("textures/particle/infested.png");
    }

    @Override
    public @Nullable Resource<Image> particleLava() {
        return get("textures/particle/lava.png");
    }

    @Override
    public @Nullable Resource<Image> particleNautilus() {
        return get("textures/particle/nautilus.png");
    }

    @Override
    public @Nullable Resource<Image> particleNote() {
        return get("textures/particle/note.png");
    }

    @Override
    public @Nullable Resource<Image> particleOminousSpawning() {
        return get("textures/particle/ominous_spawning.png");
    }

    @Override
    public @Nullable Resource<Image> particleRaidOmen() {
        return get("textures/particle/raid_omen.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkCharge0() {
        return get("textures/particle/sculk_charge_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkCharge1() {
        return get("textures/particle/sculk_charge_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkCharge2() {
        return get("textures/particle/sculk_charge_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkCharge3() {
        return get("textures/particle/sculk_charge_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkCharge4() {
        return get("textures/particle/sculk_charge_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkCharge5() {
        return get("textures/particle/sculk_charge_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkCharge6() {
        return get("textures/particle/sculk_charge_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkChargePop0() {
        return get("textures/particle/sculk_charge_pop_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkChargePop1() {
        return get("textures/particle/sculk_charge_pop_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkChargePop2() {
        return get("textures/particle/sculk_charge_pop_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkChargePop3() {
        return get("textures/particle/sculk_charge_pop_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkSoul0() {
        return get("textures/particle/sculk_soul_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkSoul1() {
        return get("textures/particle/sculk_soul_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkSoul10() {
        return get("textures/particle/sculk_soul_10.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkSoul2() {
        return get("textures/particle/sculk_soul_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkSoul3() {
        return get("textures/particle/sculk_soul_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkSoul4() {
        return get("textures/particle/sculk_soul_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkSoul5() {
        return get("textures/particle/sculk_soul_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkSoul6() {
        return get("textures/particle/sculk_soul_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkSoul7() {
        return get("textures/particle/sculk_soul_7.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkSoul8() {
        return get("textures/particle/sculk_soul_8.png");
    }

    @Override
    public @Nullable Resource<Image> particleSculkSoul9() {
        return get("textures/particle/sculk_soul_9.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaA() {
        return get("textures/particle/sga_a.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaB() {
        return get("textures/particle/sga_b.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaC() {
        return get("textures/particle/sga_c.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaD() {
        return get("textures/particle/sga_d.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaE() {
        return get("textures/particle/sga_e.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaF() {
        return get("textures/particle/sga_f.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaG() {
        return get("textures/particle/sga_g.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaH() {
        return get("textures/particle/sga_h.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaI() {
        return get("textures/particle/sga_i.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaJ() {
        return get("textures/particle/sga_j.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaK() {
        return get("textures/particle/sga_k.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaL() {
        return get("textures/particle/sga_l.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaM() {
        return get("textures/particle/sga_m.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaN() {
        return get("textures/particle/sga_n.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaO() {
        return get("textures/particle/sga_o.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaP() {
        return get("textures/particle/sga_p.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaQ() {
        return get("textures/particle/sga_q.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaR() {
        return get("textures/particle/sga_r.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaS() {
        return get("textures/particle/sga_s.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaT() {
        return get("textures/particle/sga_t.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaU() {
        return get("textures/particle/sga_u.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaV() {
        return get("textures/particle/sga_v.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaW() {
        return get("textures/particle/sga_w.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaX() {
        return get("textures/particle/sga_x.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaY() {
        return get("textures/particle/sga_y.png");
    }

    @Override
    public @Nullable Resource<Image> particleSgaZ() {
        return get("textures/particle/sga_z.png");
    }

    @Override
    public @Nullable Resource<Image> particleShriek() {
        return get("textures/particle/shriek.png");
    }

    @Override
    public @Nullable Resource<Image> particleSmallGust0() {
        return get("textures/particle/small_gust_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleSmallGust1() {
        return get("textures/particle/small_gust_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleSmallGust2() {
        return get("textures/particle/small_gust_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleSmallGust3() {
        return get("textures/particle/small_gust_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleSmallGust4() {
        return get("textures/particle/small_gust_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleSmallGust5() {
        return get("textures/particle/small_gust_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleSmallGust6() {
        return get("textures/particle/small_gust_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom0() {
        return get("textures/particle/sonic_boom_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom1() {
        return get("textures/particle/sonic_boom_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom10() {
        return get("textures/particle/sonic_boom_10.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom11() {
        return get("textures/particle/sonic_boom_11.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom12() {
        return get("textures/particle/sonic_boom_12.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom13() {
        return get("textures/particle/sonic_boom_13.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom14() {
        return get("textures/particle/sonic_boom_14.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom15() {
        return get("textures/particle/sonic_boom_15.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom2() {
        return get("textures/particle/sonic_boom_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom3() {
        return get("textures/particle/sonic_boom_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom4() {
        return get("textures/particle/sonic_boom_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom5() {
        return get("textures/particle/sonic_boom_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom6() {
        return get("textures/particle/sonic_boom_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom7() {
        return get("textures/particle/sonic_boom_7.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom8() {
        return get("textures/particle/sonic_boom_8.png");
    }

    @Override
    public @Nullable Resource<Image> particleSonicBoom9() {
        return get("textures/particle/sonic_boom_9.png");
    }

    @Override
    public @Nullable Resource<Image> particleSoul0() {
        return get("textures/particle/soul_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleSoul1() {
        return get("textures/particle/soul_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleSoul10() {
        return get("textures/particle/soul_10.png");
    }

    @Override
    public @Nullable Resource<Image> particleSoul2() {
        return get("textures/particle/soul_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleSoul3() {
        return get("textures/particle/soul_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleSoul4() {
        return get("textures/particle/soul_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleSoul5() {
        return get("textures/particle/soul_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleSoul6() {
        return get("textures/particle/soul_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleSoul7() {
        return get("textures/particle/soul_7.png");
    }

    @Override
    public @Nullable Resource<Image> particleSoul8() {
        return get("textures/particle/soul_8.png");
    }

    @Override
    public @Nullable Resource<Image> particleSoul9() {
        return get("textures/particle/soul_9.png");
    }

    @Override
    public @Nullable Resource<Image> particleSoulFireFlame() {
        return get("textures/particle/soul_fire_flame.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpark0() {
        return get("textures/particle/spark_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpark1() {
        return get("textures/particle/spark_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpark2() {
        return get("textures/particle/spark_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpark3() {
        return get("textures/particle/spark_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpark4() {
        return get("textures/particle/spark_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpark5() {
        return get("textures/particle/spark_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpark6() {
        return get("textures/particle/spark_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpark7() {
        return get("textures/particle/spark_7.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpell0() {
        return get("textures/particle/spell_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpell1() {
        return get("textures/particle/spell_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpell2() {
        return get("textures/particle/spell_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpell3() {
        return get("textures/particle/spell_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpell4() {
        return get("textures/particle/spell_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpell5() {
        return get("textures/particle/spell_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpell6() {
        return get("textures/particle/spell_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleSpell7() {
        return get("textures/particle/spell_7.png");
    }

    @Override
    public @Nullable Resource<Image> particleSplash0() {
        return get("textures/particle/splash_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleSplash1() {
        return get("textures/particle/splash_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleSplash2() {
        return get("textures/particle/splash_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleSplash3() {
        return get("textures/particle/splash_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleSweep0() {
        return get("textures/particle/sweep_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleSweep1() {
        return get("textures/particle/sweep_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleSweep2() {
        return get("textures/particle/sweep_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleSweep3() {
        return get("textures/particle/sweep_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleSweep4() {
        return get("textures/particle/sweep_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleSweep5() {
        return get("textures/particle/sweep_5.png");
    }

    @Override
    public @Nullable Resource<Image> particleSweep6() {
        return get("textures/particle/sweep_6.png");
    }

    @Override
    public @Nullable Resource<Image> particleSweep7() {
        return get("textures/particle/sweep_7.png");
    }

    @Override
    public @Nullable Resource<Image> particleTrialOmen() {
        return get("textures/particle/trial_omen.png");
    }

    @Override
    public @Nullable Resource<Image> particleTrialSpawnerDetection0() {
        return get("textures/particle/trial_spawner_detection_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleTrialSpawnerDetection1() {
        return get("textures/particle/trial_spawner_detection_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleTrialSpawnerDetection2() {
        return get("textures/particle/trial_spawner_detection_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleTrialSpawnerDetection3() {
        return get("textures/particle/trial_spawner_detection_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleTrialSpawnerDetection4() {
        return get("textures/particle/trial_spawner_detection_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleTrialSpawnerDetectionOminous0() {
        return get("textures/particle/trial_spawner_detection_ominous_0.png");
    }

    @Override
    public @Nullable Resource<Image> particleTrialSpawnerDetectionOminous1() {
        return get("textures/particle/trial_spawner_detection_ominous_1.png");
    }

    @Override
    public @Nullable Resource<Image> particleTrialSpawnerDetectionOminous2() {
        return get("textures/particle/trial_spawner_detection_ominous_2.png");
    }

    @Override
    public @Nullable Resource<Image> particleTrialSpawnerDetectionOminous3() {
        return get("textures/particle/trial_spawner_detection_ominous_3.png");
    }

    @Override
    public @Nullable Resource<Image> particleTrialSpawnerDetectionOminous4() {
        return get("textures/particle/trial_spawner_detection_ominous_4.png");
    }

    @Override
    public @Nullable Resource<Image> particleVaultConnection() {
        return get("textures/particle/vault_connection.png");
    }

    @Override
    public @Nullable Resource<Image> particleVibration() {
        return get("textures/particle/vibration.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesAmethyst() {
        return get("textures/trims/color_palettes/amethyst.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesCopper() {
        return get("textures/trims/color_palettes/copper.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesDiamond() {
        return get("textures/trims/color_palettes/diamond.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesDiamondDarker() {
        return get("textures/trims/color_palettes/diamond_darker.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesEmerald() {
        return get("textures/trims/color_palettes/emerald.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesGold() {
        return get("textures/trims/color_palettes/gold.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesGoldDarker() {
        return get("textures/trims/color_palettes/gold_darker.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesIron() {
        return get("textures/trims/color_palettes/iron.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesIronDarker() {
        return get("textures/trims/color_palettes/iron_darker.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesLapis() {
        return get("textures/trims/color_palettes/lapis.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesNetherite() {
        return get("textures/trims/color_palettes/netherite.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesNetheriteDarker() {
        return get("textures/trims/color_palettes/netherite_darker.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesQuartz() {
        return get("textures/trims/color_palettes/quartz.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesRedstone() {
        return get("textures/trims/color_palettes/redstone.png");
    }

    @Override
    public @Nullable Resource<Image> trimsColorPalettesTrimPalette() {
        return get("textures/trims/color_palettes/trim_palette.png");
    }

    @Override
    public @Nullable Resource<Image> trimsItemsBootsTrim() {
        return get("textures/trims/items/boots_trim.png");
    }

    @Override
    public @Nullable Resource<Image> trimsItemsChestplateTrim() {
        return get("textures/trims/items/chestplate_trim.png");
    }

    @Override
    public @Nullable Resource<Image> trimsItemsHelmetTrim() {
        return get("textures/trims/items/helmet_trim.png");
    }

    @Override
    public @Nullable Resource<Image> trimsItemsLeggingsTrim() {
        return get("textures/trims/items/leggings_trim.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorBolt() {
        return get("textures/trims/models/armor/bolt.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorBoltLeggings() {
        return get("textures/trims/models/armor/bolt_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorCoast() {
        return get("textures/trims/models/armor/coast.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorCoastLeggings() {
        return get("textures/trims/models/armor/coast_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorDune() {
        return get("textures/trims/models/armor/dune.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorDuneLeggings() {
        return get("textures/trims/models/armor/dune_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorEye() {
        return get("textures/trims/models/armor/eye.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorEyeLeggings() {
        return get("textures/trims/models/armor/eye_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorFlow() {
        return get("textures/trims/models/armor/flow.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorFlowLeggings() {
        return get("textures/trims/models/armor/flow_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorHost() {
        return get("textures/trims/models/armor/host.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorHostLeggings() {
        return get("textures/trims/models/armor/host_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorRaiser() {
        return get("textures/trims/models/armor/raiser.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorRaiserLeggings() {
        return get("textures/trims/models/armor/raiser_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorRib() {
        return get("textures/trims/models/armor/rib.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorRibLeggings() {
        return get("textures/trims/models/armor/rib_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorSentry() {
        return get("textures/trims/models/armor/sentry.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorSentryLeggings() {
        return get("textures/trims/models/armor/sentry_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorShaper() {
        return get("textures/trims/models/armor/shaper.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorShaperLeggings() {
        return get("textures/trims/models/armor/shaper_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorSilence() {
        return get("textures/trims/models/armor/silence.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorSilenceLeggings() {
        return get("textures/trims/models/armor/silence_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorSnout() {
        return get("textures/trims/models/armor/snout.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorSnoutLeggings() {
        return get("textures/trims/models/armor/snout_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorSpire() {
        return get("textures/trims/models/armor/spire.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorSpireLeggings() {
        return get("textures/trims/models/armor/spire_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorTide() {
        return get("textures/trims/models/armor/tide.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorTideLeggings() {
        return get("textures/trims/models/armor/tide_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorVex() {
        return get("textures/trims/models/armor/vex.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorVexLeggings() {
        return get("textures/trims/models/armor/vex_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorWard() {
        return get("textures/trims/models/armor/ward.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorWardLeggings() {
        return get("textures/trims/models/armor/ward_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorWayfinder() {
        return get("textures/trims/models/armor/wayfinder.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorWayfinderLeggings() {
        return get("textures/trims/models/armor/wayfinder_leggings.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorWild() {
        return get("textures/trims/models/armor/wild.png");
    }

    @Override
    public @Nullable Resource<Image> trimsModelsArmorWildLeggings() {
        return get("textures/trims/models/armor/wild_leggings.png");
    }

    private @Nullable Resource<Image> get(@NotNull String path) {
        return this.nexo.getResource(Resource.Type.IMAGE, Location.of("minecraft", path));
    }

}
