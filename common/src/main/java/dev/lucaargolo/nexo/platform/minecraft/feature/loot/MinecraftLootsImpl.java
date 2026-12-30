package dev.lucaargolo.nexo.platform.minecraft.feature.loot;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.util.Location;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.loot.MinecraftLoots;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public final class MinecraftLootsImpl implements MinecraftLoots {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftLootsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull Feature.Identity<LootBase> archaeologyDesertPyramid() {
        return get("archaeology/desert_pyramid");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> archaeologyDesertWell() {
        return get("archaeology/desert_well");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> archaeologyOceanRuinCold() {
        return get("archaeology/ocean_ruin_cold");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> archaeologyOceanRuinWarm() {
        return get("archaeology/ocean_ruin_warm");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> archaeologyTrailRuinsCommon() {
        return get("archaeology/trail_ruins_common");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> archaeologyTrailRuinsRare() {
        return get("archaeology/trail_ruins_rare");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaButton() {
        return get("blocks/acacia_button");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaDoor() {
        return get("blocks/acacia_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaFence() {
        return get("blocks/acacia_fence");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaFenceGate() {
        return get("blocks/acacia_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaHangingSign() {
        return get("blocks/acacia_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaLeaves() {
        return get("blocks/acacia_leaves");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaLog() {
        return get("blocks/acacia_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaPlanks() {
        return get("blocks/acacia_planks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaPressurePlate() {
        return get("blocks/acacia_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaSapling() {
        return get("blocks/acacia_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaSign() {
        return get("blocks/acacia_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaSlab() {
        return get("blocks/acacia_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaStairs() {
        return get("blocks/acacia_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaTrapdoor() {
        return get("blocks/acacia_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAcaciaWood() {
        return get("blocks/acacia_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksActivatorRail() {
        return get("blocks/activator_rail");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAllium() {
        return get("blocks/allium");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAmethystBlock() {
        return get("blocks/amethyst_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAmethystCluster() {
        return get("blocks/amethyst_cluster");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAncientDebris() {
        return get("blocks/ancient_debris");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAndesite() {
        return get("blocks/andesite");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAndesiteSlab() {
        return get("blocks/andesite_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAndesiteStairs() {
        return get("blocks/andesite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAndesiteWall() {
        return get("blocks/andesite_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAnvil() {
        return get("blocks/anvil");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAttachedMelonStem() {
        return get("blocks/attached_melon_stem");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAttachedPumpkinStem() {
        return get("blocks/attached_pumpkin_stem");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAzalea() {
        return get("blocks/azalea");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAzaleaLeaves() {
        return get("blocks/azalea_leaves");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksAzureBluet() {
        return get("blocks/azure_bluet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBamboo() {
        return get("blocks/bamboo");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooBlock() {
        return get("blocks/bamboo_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooButton() {
        return get("blocks/bamboo_button");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooDoor() {
        return get("blocks/bamboo_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooFence() {
        return get("blocks/bamboo_fence");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooFenceGate() {
        return get("blocks/bamboo_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooHangingSign() {
        return get("blocks/bamboo_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooMosaic() {
        return get("blocks/bamboo_mosaic");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooMosaicSlab() {
        return get("blocks/bamboo_mosaic_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooMosaicStairs() {
        return get("blocks/bamboo_mosaic_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooPlanks() {
        return get("blocks/bamboo_planks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooPressurePlate() {
        return get("blocks/bamboo_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooSapling() {
        return get("blocks/bamboo_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooSign() {
        return get("blocks/bamboo_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooSlab() {
        return get("blocks/bamboo_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooStairs() {
        return get("blocks/bamboo_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBambooTrapdoor() {
        return get("blocks/bamboo_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBarrel() {
        return get("blocks/barrel");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBasalt() {
        return get("blocks/basalt");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBeacon() {
        return get("blocks/beacon");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBeeNest() {
        return get("blocks/bee_nest");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBeehive() {
        return get("blocks/beehive");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBeetroots() {
        return get("blocks/beetroots");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBell() {
        return get("blocks/bell");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBigDripleaf() {
        return get("blocks/big_dripleaf");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBigDripleafStem() {
        return get("blocks/big_dripleaf_stem");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchButton() {
        return get("blocks/birch_button");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchDoor() {
        return get("blocks/birch_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchFence() {
        return get("blocks/birch_fence");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchFenceGate() {
        return get("blocks/birch_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchHangingSign() {
        return get("blocks/birch_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchLeaves() {
        return get("blocks/birch_leaves");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchLog() {
        return get("blocks/birch_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchPlanks() {
        return get("blocks/birch_planks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchPressurePlate() {
        return get("blocks/birch_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchSapling() {
        return get("blocks/birch_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchSign() {
        return get("blocks/birch_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchSlab() {
        return get("blocks/birch_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchStairs() {
        return get("blocks/birch_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchTrapdoor() {
        return get("blocks/birch_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBirchWood() {
        return get("blocks/birch_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackBanner() {
        return get("blocks/black_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackBed() {
        return get("blocks/black_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackCandle() {
        return get("blocks/black_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackCandleCake() {
        return get("blocks/black_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackCarpet() {
        return get("blocks/black_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackConcrete() {
        return get("blocks/black_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackConcretePowder() {
        return get("blocks/black_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackGlazedTerracotta() {
        return get("blocks/black_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackShulkerBox() {
        return get("blocks/black_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackStainedGlass() {
        return get("blocks/black_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackStainedGlassPane() {
        return get("blocks/black_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackTerracotta() {
        return get("blocks/black_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackWool() {
        return get("blocks/black_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackstone() {
        return get("blocks/blackstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackstoneSlab() {
        return get("blocks/blackstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackstoneStairs() {
        return get("blocks/blackstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlackstoneWall() {
        return get("blocks/blackstone_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlastFurnace() {
        return get("blocks/blast_furnace");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueBanner() {
        return get("blocks/blue_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueBed() {
        return get("blocks/blue_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueCandle() {
        return get("blocks/blue_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueCandleCake() {
        return get("blocks/blue_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueCarpet() {
        return get("blocks/blue_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueConcrete() {
        return get("blocks/blue_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueConcretePowder() {
        return get("blocks/blue_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueGlazedTerracotta() {
        return get("blocks/blue_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueIce() {
        return get("blocks/blue_ice");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueOrchid() {
        return get("blocks/blue_orchid");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueShulkerBox() {
        return get("blocks/blue_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueStainedGlass() {
        return get("blocks/blue_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueStainedGlassPane() {
        return get("blocks/blue_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueTerracotta() {
        return get("blocks/blue_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBlueWool() {
        return get("blocks/blue_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBoneBlock() {
        return get("blocks/bone_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBookshelf() {
        return get("blocks/bookshelf");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrainCoral() {
        return get("blocks/brain_coral");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrainCoralBlock() {
        return get("blocks/brain_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrainCoralFan() {
        return get("blocks/brain_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrewingStand() {
        return get("blocks/brewing_stand");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrickSlab() {
        return get("blocks/brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrickStairs() {
        return get("blocks/brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrickWall() {
        return get("blocks/brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBricks() {
        return get("blocks/bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownBanner() {
        return get("blocks/brown_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownBed() {
        return get("blocks/brown_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownCandle() {
        return get("blocks/brown_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownCandleCake() {
        return get("blocks/brown_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownCarpet() {
        return get("blocks/brown_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownConcrete() {
        return get("blocks/brown_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownConcretePowder() {
        return get("blocks/brown_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownGlazedTerracotta() {
        return get("blocks/brown_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownMushroom() {
        return get("blocks/brown_mushroom");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownMushroomBlock() {
        return get("blocks/brown_mushroom_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownShulkerBox() {
        return get("blocks/brown_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownStainedGlass() {
        return get("blocks/brown_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownStainedGlassPane() {
        return get("blocks/brown_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownTerracotta() {
        return get("blocks/brown_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBrownWool() {
        return get("blocks/brown_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBubbleCoral() {
        return get("blocks/bubble_coral");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBubbleCoralBlock() {
        return get("blocks/bubble_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBubbleCoralFan() {
        return get("blocks/bubble_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksBuddingAmethyst() {
        return get("blocks/budding_amethyst");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCactus() {
        return get("blocks/cactus");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCake() {
        return get("blocks/cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCalcite() {
        return get("blocks/calcite");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCalibratedSculkSensor() {
        return get("blocks/calibrated_sculk_sensor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCampfire() {
        return get("blocks/campfire");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCandle() {
        return get("blocks/candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCandleCake() {
        return get("blocks/candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCarrots() {
        return get("blocks/carrots");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCartographyTable() {
        return get("blocks/cartography_table");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCarvedPumpkin() {
        return get("blocks/carved_pumpkin");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCauldron() {
        return get("blocks/cauldron");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCaveVines() {
        return get("blocks/cave_vines");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCaveVinesPlant() {
        return get("blocks/cave_vines_plant");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChain() {
        return get("blocks/chain");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherryButton() {
        return get("blocks/cherry_button");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherryDoor() {
        return get("blocks/cherry_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherryFence() {
        return get("blocks/cherry_fence");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherryFenceGate() {
        return get("blocks/cherry_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherryHangingSign() {
        return get("blocks/cherry_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherryLeaves() {
        return get("blocks/cherry_leaves");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherryLog() {
        return get("blocks/cherry_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherryPlanks() {
        return get("blocks/cherry_planks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherryPressurePlate() {
        return get("blocks/cherry_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherrySapling() {
        return get("blocks/cherry_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherrySign() {
        return get("blocks/cherry_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherrySlab() {
        return get("blocks/cherry_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherryStairs() {
        return get("blocks/cherry_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherryTrapdoor() {
        return get("blocks/cherry_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCherryWood() {
        return get("blocks/cherry_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChest() {
        return get("blocks/chest");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChippedAnvil() {
        return get("blocks/chipped_anvil");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChiseledBookshelf() {
        return get("blocks/chiseled_bookshelf");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChiseledCopper() {
        return get("blocks/chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChiseledDeepslate() {
        return get("blocks/chiseled_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChiseledNetherBricks() {
        return get("blocks/chiseled_nether_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChiseledPolishedBlackstone() {
        return get("blocks/chiseled_polished_blackstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChiseledQuartzBlock() {
        return get("blocks/chiseled_quartz_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChiseledRedSandstone() {
        return get("blocks/chiseled_red_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChiseledSandstone() {
        return get("blocks/chiseled_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChiseledStoneBricks() {
        return get("blocks/chiseled_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChiseledTuff() {
        return get("blocks/chiseled_tuff");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChiseledTuffBricks() {
        return get("blocks/chiseled_tuff_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChorusFlower() {
        return get("blocks/chorus_flower");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksChorusPlant() {
        return get("blocks/chorus_plant");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksClay() {
        return get("blocks/clay");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCoalBlock() {
        return get("blocks/coal_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCoalOre() {
        return get("blocks/coal_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCoarseDirt() {
        return get("blocks/coarse_dirt");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCobbledDeepslate() {
        return get("blocks/cobbled_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCobbledDeepslateSlab() {
        return get("blocks/cobbled_deepslate_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCobbledDeepslateStairs() {
        return get("blocks/cobbled_deepslate_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCobbledDeepslateWall() {
        return get("blocks/cobbled_deepslate_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCobblestone() {
        return get("blocks/cobblestone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCobblestoneSlab() {
        return get("blocks/cobblestone_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCobblestoneStairs() {
        return get("blocks/cobblestone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCobblestoneWall() {
        return get("blocks/cobblestone_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCobweb() {
        return get("blocks/cobweb");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCocoa() {
        return get("blocks/cocoa");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksComparator() {
        return get("blocks/comparator");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksComposter() {
        return get("blocks/composter");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksConduit() {
        return get("blocks/conduit");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCopperBlock() {
        return get("blocks/copper_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCopperBulb() {
        return get("blocks/copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCopperDoor() {
        return get("blocks/copper_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCopperGrate() {
        return get("blocks/copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCopperOre() {
        return get("blocks/copper_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCopperTrapdoor() {
        return get("blocks/copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCornflower() {
        return get("blocks/cornflower");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrackedDeepslateBricks() {
        return get("blocks/cracked_deepslate_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrackedDeepslateTiles() {
        return get("blocks/cracked_deepslate_tiles");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrackedNetherBricks() {
        return get("blocks/cracked_nether_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrackedPolishedBlackstoneBricks() {
        return get("blocks/cracked_polished_blackstone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrackedStoneBricks() {
        return get("blocks/cracked_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrafter() {
        return get("blocks/crafter");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCraftingTable() {
        return get("blocks/crafting_table");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCreeperHead() {
        return get("blocks/creeper_head");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonButton() {
        return get("blocks/crimson_button");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonDoor() {
        return get("blocks/crimson_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonFence() {
        return get("blocks/crimson_fence");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonFenceGate() {
        return get("blocks/crimson_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonFungus() {
        return get("blocks/crimson_fungus");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonHangingSign() {
        return get("blocks/crimson_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonHyphae() {
        return get("blocks/crimson_hyphae");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonNylium() {
        return get("blocks/crimson_nylium");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonPlanks() {
        return get("blocks/crimson_planks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonPressurePlate() {
        return get("blocks/crimson_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonRoots() {
        return get("blocks/crimson_roots");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonSign() {
        return get("blocks/crimson_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonSlab() {
        return get("blocks/crimson_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonStairs() {
        return get("blocks/crimson_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonStem() {
        return get("blocks/crimson_stem");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCrimsonTrapdoor() {
        return get("blocks/crimson_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCryingObsidian() {
        return get("blocks/crying_obsidian");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCutCopper() {
        return get("blocks/cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCutCopperSlab() {
        return get("blocks/cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCutCopperStairs() {
        return get("blocks/cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCutRedSandstone() {
        return get("blocks/cut_red_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCutRedSandstoneSlab() {
        return get("blocks/cut_red_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCutSandstone() {
        return get("blocks/cut_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCutSandstoneSlab() {
        return get("blocks/cut_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCyanBanner() {
        return get("blocks/cyan_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCyanBed() {
        return get("blocks/cyan_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCyanCandle() {
        return get("blocks/cyan_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCyanCandleCake() {
        return get("blocks/cyan_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCyanCarpet() {
        return get("blocks/cyan_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCyanConcrete() {
        return get("blocks/cyan_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCyanConcretePowder() {
        return get("blocks/cyan_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCyanGlazedTerracotta() {
        return get("blocks/cyan_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCyanShulkerBox() {
        return get("blocks/cyan_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCyanStainedGlass() {
        return get("blocks/cyan_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCyanStainedGlassPane() {
        return get("blocks/cyan_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCyanTerracotta() {
        return get("blocks/cyan_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksCyanWool() {
        return get("blocks/cyan_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDamagedAnvil() {
        return get("blocks/damaged_anvil");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDandelion() {
        return get("blocks/dandelion");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakButton() {
        return get("blocks/dark_oak_button");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakDoor() {
        return get("blocks/dark_oak_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakFence() {
        return get("blocks/dark_oak_fence");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakFenceGate() {
        return get("blocks/dark_oak_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakHangingSign() {
        return get("blocks/dark_oak_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakLeaves() {
        return get("blocks/dark_oak_leaves");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakLog() {
        return get("blocks/dark_oak_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakPlanks() {
        return get("blocks/dark_oak_planks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakPressurePlate() {
        return get("blocks/dark_oak_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakSapling() {
        return get("blocks/dark_oak_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakSign() {
        return get("blocks/dark_oak_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakSlab() {
        return get("blocks/dark_oak_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakStairs() {
        return get("blocks/dark_oak_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakTrapdoor() {
        return get("blocks/dark_oak_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkOakWood() {
        return get("blocks/dark_oak_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkPrismarine() {
        return get("blocks/dark_prismarine");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkPrismarineSlab() {
        return get("blocks/dark_prismarine_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDarkPrismarineStairs() {
        return get("blocks/dark_prismarine_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDaylightDetector() {
        return get("blocks/daylight_detector");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadBrainCoral() {
        return get("blocks/dead_brain_coral");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadBrainCoralBlock() {
        return get("blocks/dead_brain_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadBrainCoralFan() {
        return get("blocks/dead_brain_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoral() {
        return get("blocks/dead_bubble_coral");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoralBlock() {
        return get("blocks/dead_bubble_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadBubbleCoralFan() {
        return get("blocks/dead_bubble_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadBush() {
        return get("blocks/dead_bush");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadFireCoral() {
        return get("blocks/dead_fire_coral");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadFireCoralBlock() {
        return get("blocks/dead_fire_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadFireCoralFan() {
        return get("blocks/dead_fire_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadHornCoral() {
        return get("blocks/dead_horn_coral");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadHornCoralBlock() {
        return get("blocks/dead_horn_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadHornCoralFan() {
        return get("blocks/dead_horn_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadTubeCoral() {
        return get("blocks/dead_tube_coral");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadTubeCoralBlock() {
        return get("blocks/dead_tube_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeadTubeCoralFan() {
        return get("blocks/dead_tube_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDecoratedPot() {
        return get("blocks/decorated_pot");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslate() {
        return get("blocks/deepslate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateBrickSlab() {
        return get("blocks/deepslate_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateBrickStairs() {
        return get("blocks/deepslate_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateBrickWall() {
        return get("blocks/deepslate_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateBricks() {
        return get("blocks/deepslate_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateCoalOre() {
        return get("blocks/deepslate_coal_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateCopperOre() {
        return get("blocks/deepslate_copper_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateDiamondOre() {
        return get("blocks/deepslate_diamond_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateEmeraldOre() {
        return get("blocks/deepslate_emerald_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateGoldOre() {
        return get("blocks/deepslate_gold_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateIronOre() {
        return get("blocks/deepslate_iron_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateLapisOre() {
        return get("blocks/deepslate_lapis_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateRedstoneOre() {
        return get("blocks/deepslate_redstone_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateTileSlab() {
        return get("blocks/deepslate_tile_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateTileStairs() {
        return get("blocks/deepslate_tile_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateTileWall() {
        return get("blocks/deepslate_tile_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDeepslateTiles() {
        return get("blocks/deepslate_tiles");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDetectorRail() {
        return get("blocks/detector_rail");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDiamondBlock() {
        return get("blocks/diamond_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDiamondOre() {
        return get("blocks/diamond_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDiorite() {
        return get("blocks/diorite");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDioriteSlab() {
        return get("blocks/diorite_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDioriteStairs() {
        return get("blocks/diorite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDioriteWall() {
        return get("blocks/diorite_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDirt() {
        return get("blocks/dirt");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDirtPath() {
        return get("blocks/dirt_path");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDispenser() {
        return get("blocks/dispenser");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDragonEgg() {
        return get("blocks/dragon_egg");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDragonHead() {
        return get("blocks/dragon_head");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDriedKelpBlock() {
        return get("blocks/dried_kelp_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDripstoneBlock() {
        return get("blocks/dripstone_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksDropper() {
        return get("blocks/dropper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksEmeraldBlock() {
        return get("blocks/emerald_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksEmeraldOre() {
        return get("blocks/emerald_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksEnchantingTable() {
        return get("blocks/enchanting_table");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksEndRod() {
        return get("blocks/end_rod");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksEndStone() {
        return get("blocks/end_stone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksEndStoneBrickSlab() {
        return get("blocks/end_stone_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksEndStoneBrickStairs() {
        return get("blocks/end_stone_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksEndStoneBrickWall() {
        return get("blocks/end_stone_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksEndStoneBricks() {
        return get("blocks/end_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksEnderChest() {
        return get("blocks/ender_chest");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksExposedChiseledCopper() {
        return get("blocks/exposed_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksExposedCopper() {
        return get("blocks/exposed_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksExposedCopperBulb() {
        return get("blocks/exposed_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksExposedCopperDoor() {
        return get("blocks/exposed_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksExposedCopperGrate() {
        return get("blocks/exposed_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksExposedCopperTrapdoor() {
        return get("blocks/exposed_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksExposedCutCopper() {
        return get("blocks/exposed_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksExposedCutCopperSlab() {
        return get("blocks/exposed_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksExposedCutCopperStairs() {
        return get("blocks/exposed_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksFarmland() {
        return get("blocks/farmland");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksFern() {
        return get("blocks/fern");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksFire() {
        return get("blocks/fire");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksFireCoral() {
        return get("blocks/fire_coral");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksFireCoralBlock() {
        return get("blocks/fire_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksFireCoralFan() {
        return get("blocks/fire_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksFletchingTable() {
        return get("blocks/fletching_table");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksFlowerPot() {
        return get("blocks/flower_pot");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksFloweringAzalea() {
        return get("blocks/flowering_azalea");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksFloweringAzaleaLeaves() {
        return get("blocks/flowering_azalea_leaves");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksFrogspawn() {
        return get("blocks/frogspawn");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksFrostedIce() {
        return get("blocks/frosted_ice");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksFurnace() {
        return get("blocks/furnace");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGildedBlackstone() {
        return get("blocks/gilded_blackstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGlass() {
        return get("blocks/glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGlassPane() {
        return get("blocks/glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGlowLichen() {
        return get("blocks/glow_lichen");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGlowstone() {
        return get("blocks/glowstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGoldBlock() {
        return get("blocks/gold_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGoldOre() {
        return get("blocks/gold_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGranite() {
        return get("blocks/granite");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGraniteSlab() {
        return get("blocks/granite_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGraniteStairs() {
        return get("blocks/granite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGraniteWall() {
        return get("blocks/granite_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrassBlock() {
        return get("blocks/grass_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGravel() {
        return get("blocks/gravel");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrayBanner() {
        return get("blocks/gray_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrayBed() {
        return get("blocks/gray_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrayCandle() {
        return get("blocks/gray_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrayCandleCake() {
        return get("blocks/gray_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrayCarpet() {
        return get("blocks/gray_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrayConcrete() {
        return get("blocks/gray_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrayConcretePowder() {
        return get("blocks/gray_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrayGlazedTerracotta() {
        return get("blocks/gray_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrayShulkerBox() {
        return get("blocks/gray_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrayStainedGlass() {
        return get("blocks/gray_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrayStainedGlassPane() {
        return get("blocks/gray_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrayTerracotta() {
        return get("blocks/gray_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrayWool() {
        return get("blocks/gray_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGreenBanner() {
        return get("blocks/green_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGreenBed() {
        return get("blocks/green_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGreenCandle() {
        return get("blocks/green_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGreenCandleCake() {
        return get("blocks/green_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGreenCarpet() {
        return get("blocks/green_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGreenConcrete() {
        return get("blocks/green_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGreenConcretePowder() {
        return get("blocks/green_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGreenGlazedTerracotta() {
        return get("blocks/green_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGreenShulkerBox() {
        return get("blocks/green_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGreenStainedGlass() {
        return get("blocks/green_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGreenStainedGlassPane() {
        return get("blocks/green_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGreenTerracotta() {
        return get("blocks/green_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGreenWool() {
        return get("blocks/green_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksGrindstone() {
        return get("blocks/grindstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksHangingRoots() {
        return get("blocks/hanging_roots");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksHayBlock() {
        return get("blocks/hay_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksHeavyCore() {
        return get("blocks/heavy_core");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksHeavyWeightedPressurePlate() {
        return get("blocks/heavy_weighted_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksHoneyBlock() {
        return get("blocks/honey_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksHoneycombBlock() {
        return get("blocks/honeycomb_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksHopper() {
        return get("blocks/hopper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksHornCoral() {
        return get("blocks/horn_coral");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksHornCoralBlock() {
        return get("blocks/horn_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksHornCoralFan() {
        return get("blocks/horn_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksIce() {
        return get("blocks/ice");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksInfestedChiseledStoneBricks() {
        return get("blocks/infested_chiseled_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksInfestedCobblestone() {
        return get("blocks/infested_cobblestone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksInfestedCrackedStoneBricks() {
        return get("blocks/infested_cracked_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksInfestedDeepslate() {
        return get("blocks/infested_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksInfestedMossyStoneBricks() {
        return get("blocks/infested_mossy_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksInfestedStone() {
        return get("blocks/infested_stone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksInfestedStoneBricks() {
        return get("blocks/infested_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksIronBars() {
        return get("blocks/iron_bars");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksIronBlock() {
        return get("blocks/iron_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksIronDoor() {
        return get("blocks/iron_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksIronOre() {
        return get("blocks/iron_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksIronTrapdoor() {
        return get("blocks/iron_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJackOLantern() {
        return get("blocks/jack_o_lantern");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJukebox() {
        return get("blocks/jukebox");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJungleButton() {
        return get("blocks/jungle_button");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJungleDoor() {
        return get("blocks/jungle_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJungleFence() {
        return get("blocks/jungle_fence");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJungleFenceGate() {
        return get("blocks/jungle_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJungleHangingSign() {
        return get("blocks/jungle_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJungleLeaves() {
        return get("blocks/jungle_leaves");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJungleLog() {
        return get("blocks/jungle_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJunglePlanks() {
        return get("blocks/jungle_planks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJunglePressurePlate() {
        return get("blocks/jungle_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJungleSapling() {
        return get("blocks/jungle_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJungleSign() {
        return get("blocks/jungle_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJungleSlab() {
        return get("blocks/jungle_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJungleStairs() {
        return get("blocks/jungle_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJungleTrapdoor() {
        return get("blocks/jungle_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksJungleWood() {
        return get("blocks/jungle_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksKelp() {
        return get("blocks/kelp");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksKelpPlant() {
        return get("blocks/kelp_plant");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLadder() {
        return get("blocks/ladder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLantern() {
        return get("blocks/lantern");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLapisBlock() {
        return get("blocks/lapis_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLapisOre() {
        return get("blocks/lapis_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLargeAmethystBud() {
        return get("blocks/large_amethyst_bud");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLargeFern() {
        return get("blocks/large_fern");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLavaCauldron() {
        return get("blocks/lava_cauldron");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLectern() {
        return get("blocks/lectern");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLever() {
        return get("blocks/lever");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightBlueBanner() {
        return get("blocks/light_blue_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightBlueBed() {
        return get("blocks/light_blue_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightBlueCandle() {
        return get("blocks/light_blue_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightBlueCandleCake() {
        return get("blocks/light_blue_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightBlueCarpet() {
        return get("blocks/light_blue_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightBlueConcrete() {
        return get("blocks/light_blue_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightBlueConcretePowder() {
        return get("blocks/light_blue_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightBlueGlazedTerracotta() {
        return get("blocks/light_blue_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightBlueShulkerBox() {
        return get("blocks/light_blue_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlass() {
        return get("blocks/light_blue_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightBlueStainedGlassPane() {
        return get("blocks/light_blue_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightBlueTerracotta() {
        return get("blocks/light_blue_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightBlueWool() {
        return get("blocks/light_blue_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightGrayBanner() {
        return get("blocks/light_gray_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightGrayBed() {
        return get("blocks/light_gray_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightGrayCandle() {
        return get("blocks/light_gray_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightGrayCandleCake() {
        return get("blocks/light_gray_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightGrayCarpet() {
        return get("blocks/light_gray_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightGrayConcrete() {
        return get("blocks/light_gray_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightGrayConcretePowder() {
        return get("blocks/light_gray_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightGrayGlazedTerracotta() {
        return get("blocks/light_gray_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightGrayShulkerBox() {
        return get("blocks/light_gray_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlass() {
        return get("blocks/light_gray_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightGrayStainedGlassPane() {
        return get("blocks/light_gray_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightGrayTerracotta() {
        return get("blocks/light_gray_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightGrayWool() {
        return get("blocks/light_gray_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightWeightedPressurePlate() {
        return get("blocks/light_weighted_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLightningRod() {
        return get("blocks/lightning_rod");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLilac() {
        return get("blocks/lilac");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLilyOfTheValley() {
        return get("blocks/lily_of_the_valley");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLilyPad() {
        return get("blocks/lily_pad");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLimeBanner() {
        return get("blocks/lime_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLimeBed() {
        return get("blocks/lime_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLimeCandle() {
        return get("blocks/lime_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLimeCandleCake() {
        return get("blocks/lime_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLimeCarpet() {
        return get("blocks/lime_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLimeConcrete() {
        return get("blocks/lime_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLimeConcretePowder() {
        return get("blocks/lime_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLimeGlazedTerracotta() {
        return get("blocks/lime_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLimeShulkerBox() {
        return get("blocks/lime_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLimeStainedGlass() {
        return get("blocks/lime_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLimeStainedGlassPane() {
        return get("blocks/lime_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLimeTerracotta() {
        return get("blocks/lime_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLimeWool() {
        return get("blocks/lime_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLodestone() {
        return get("blocks/lodestone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksLoom() {
        return get("blocks/loom");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagentaBanner() {
        return get("blocks/magenta_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagentaBed() {
        return get("blocks/magenta_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagentaCandle() {
        return get("blocks/magenta_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagentaCandleCake() {
        return get("blocks/magenta_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagentaCarpet() {
        return get("blocks/magenta_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagentaConcrete() {
        return get("blocks/magenta_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagentaConcretePowder() {
        return get("blocks/magenta_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagentaGlazedTerracotta() {
        return get("blocks/magenta_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagentaShulkerBox() {
        return get("blocks/magenta_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlass() {
        return get("blocks/magenta_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagentaStainedGlassPane() {
        return get("blocks/magenta_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagentaTerracotta() {
        return get("blocks/magenta_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagentaWool() {
        return get("blocks/magenta_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMagmaBlock() {
        return get("blocks/magma_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangroveButton() {
        return get("blocks/mangrove_button");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangroveDoor() {
        return get("blocks/mangrove_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangroveFence() {
        return get("blocks/mangrove_fence");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangroveFenceGate() {
        return get("blocks/mangrove_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangroveHangingSign() {
        return get("blocks/mangrove_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangroveLeaves() {
        return get("blocks/mangrove_leaves");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangroveLog() {
        return get("blocks/mangrove_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangrovePlanks() {
        return get("blocks/mangrove_planks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangrovePressurePlate() {
        return get("blocks/mangrove_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangrovePropagule() {
        return get("blocks/mangrove_propagule");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangroveRoots() {
        return get("blocks/mangrove_roots");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangroveSign() {
        return get("blocks/mangrove_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangroveSlab() {
        return get("blocks/mangrove_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangroveStairs() {
        return get("blocks/mangrove_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangroveTrapdoor() {
        return get("blocks/mangrove_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMangroveWood() {
        return get("blocks/mangrove_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMediumAmethystBud() {
        return get("blocks/medium_amethyst_bud");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMelon() {
        return get("blocks/melon");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMelonStem() {
        return get("blocks/melon_stem");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMossBlock() {
        return get("blocks/moss_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMossCarpet() {
        return get("blocks/moss_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMossyCobblestone() {
        return get("blocks/mossy_cobblestone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneSlab() {
        return get("blocks/mossy_cobblestone_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneStairs() {
        return get("blocks/mossy_cobblestone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMossyCobblestoneWall() {
        return get("blocks/mossy_cobblestone_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMossyStoneBrickSlab() {
        return get("blocks/mossy_stone_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMossyStoneBrickStairs() {
        return get("blocks/mossy_stone_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMossyStoneBrickWall() {
        return get("blocks/mossy_stone_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMossyStoneBricks() {
        return get("blocks/mossy_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMud() {
        return get("blocks/mud");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMudBrickSlab() {
        return get("blocks/mud_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMudBrickStairs() {
        return get("blocks/mud_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMudBrickWall() {
        return get("blocks/mud_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMudBricks() {
        return get("blocks/mud_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMuddyMangroveRoots() {
        return get("blocks/muddy_mangrove_roots");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMushroomStem() {
        return get("blocks/mushroom_stem");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksMycelium() {
        return get("blocks/mycelium");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNetherBrickFence() {
        return get("blocks/nether_brick_fence");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNetherBrickSlab() {
        return get("blocks/nether_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNetherBrickStairs() {
        return get("blocks/nether_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNetherBrickWall() {
        return get("blocks/nether_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNetherBricks() {
        return get("blocks/nether_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNetherGoldOre() {
        return get("blocks/nether_gold_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNetherPortal() {
        return get("blocks/nether_portal");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNetherQuartzOre() {
        return get("blocks/nether_quartz_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNetherSprouts() {
        return get("blocks/nether_sprouts");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNetherWart() {
        return get("blocks/nether_wart");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNetherWartBlock() {
        return get("blocks/nether_wart_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNetheriteBlock() {
        return get("blocks/netherite_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNetherrack() {
        return get("blocks/netherrack");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksNoteBlock() {
        return get("blocks/note_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakButton() {
        return get("blocks/oak_button");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakDoor() {
        return get("blocks/oak_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakFence() {
        return get("blocks/oak_fence");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakFenceGate() {
        return get("blocks/oak_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakHangingSign() {
        return get("blocks/oak_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakLeaves() {
        return get("blocks/oak_leaves");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakLog() {
        return get("blocks/oak_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakPlanks() {
        return get("blocks/oak_planks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakPressurePlate() {
        return get("blocks/oak_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakSapling() {
        return get("blocks/oak_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakSign() {
        return get("blocks/oak_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakSlab() {
        return get("blocks/oak_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakStairs() {
        return get("blocks/oak_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakTrapdoor() {
        return get("blocks/oak_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOakWood() {
        return get("blocks/oak_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksObserver() {
        return get("blocks/observer");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksObsidian() {
        return get("blocks/obsidian");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOchreFroglight() {
        return get("blocks/ochre_froglight");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeBanner() {
        return get("blocks/orange_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeBed() {
        return get("blocks/orange_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeCandle() {
        return get("blocks/orange_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeCandleCake() {
        return get("blocks/orange_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeCarpet() {
        return get("blocks/orange_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeConcrete() {
        return get("blocks/orange_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeConcretePowder() {
        return get("blocks/orange_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeGlazedTerracotta() {
        return get("blocks/orange_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeShulkerBox() {
        return get("blocks/orange_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlass() {
        return get("blocks/orange_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeStainedGlassPane() {
        return get("blocks/orange_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeTerracotta() {
        return get("blocks/orange_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeTulip() {
        return get("blocks/orange_tulip");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOrangeWool() {
        return get("blocks/orange_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOxeyeDaisy() {
        return get("blocks/oxeye_daisy");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOxidizedChiseledCopper() {
        return get("blocks/oxidized_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOxidizedCopper() {
        return get("blocks/oxidized_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOxidizedCopperBulb() {
        return get("blocks/oxidized_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOxidizedCopperDoor() {
        return get("blocks/oxidized_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOxidizedCopperGrate() {
        return get("blocks/oxidized_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOxidizedCopperTrapdoor() {
        return get("blocks/oxidized_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopper() {
        return get("blocks/oxidized_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopperSlab() {
        return get("blocks/oxidized_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksOxidizedCutCopperStairs() {
        return get("blocks/oxidized_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPackedIce() {
        return get("blocks/packed_ice");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPackedMud() {
        return get("blocks/packed_mud");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPearlescentFroglight() {
        return get("blocks/pearlescent_froglight");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPeony() {
        return get("blocks/peony");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPetrifiedOakSlab() {
        return get("blocks/petrified_oak_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPiglinHead() {
        return get("blocks/piglin_head");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkBanner() {
        return get("blocks/pink_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkBed() {
        return get("blocks/pink_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkCandle() {
        return get("blocks/pink_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkCandleCake() {
        return get("blocks/pink_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkCarpet() {
        return get("blocks/pink_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkConcrete() {
        return get("blocks/pink_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkConcretePowder() {
        return get("blocks/pink_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkGlazedTerracotta() {
        return get("blocks/pink_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkPetals() {
        return get("blocks/pink_petals");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkShulkerBox() {
        return get("blocks/pink_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkStainedGlass() {
        return get("blocks/pink_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkStainedGlassPane() {
        return get("blocks/pink_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkTerracotta() {
        return get("blocks/pink_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkTulip() {
        return get("blocks/pink_tulip");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPinkWool() {
        return get("blocks/pink_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPiston() {
        return get("blocks/piston");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPitcherCrop() {
        return get("blocks/pitcher_crop");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPitcherPlant() {
        return get("blocks/pitcher_plant");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPlayerHead() {
        return get("blocks/player_head");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPodzol() {
        return get("blocks/podzol");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPointedDripstone() {
        return get("blocks/pointed_dripstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedAndesite() {
        return get("blocks/polished_andesite");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedAndesiteSlab() {
        return get("blocks/polished_andesite_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedAndesiteStairs() {
        return get("blocks/polished_andesite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedBasalt() {
        return get("blocks/polished_basalt");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstone() {
        return get("blocks/polished_blackstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBrickSlab() {
        return get("blocks/polished_blackstone_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBrickStairs() {
        return get("blocks/polished_blackstone_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBrickWall() {
        return get("blocks/polished_blackstone_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneBricks() {
        return get("blocks/polished_blackstone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneButton() {
        return get("blocks/polished_blackstone_button");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstonePressurePlate() {
        return get("blocks/polished_blackstone_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneSlab() {
        return get("blocks/polished_blackstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneStairs() {
        return get("blocks/polished_blackstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedBlackstoneWall() {
        return get("blocks/polished_blackstone_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedDeepslate() {
        return get("blocks/polished_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedDeepslateSlab() {
        return get("blocks/polished_deepslate_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedDeepslateStairs() {
        return get("blocks/polished_deepslate_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedDeepslateWall() {
        return get("blocks/polished_deepslate_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedDiorite() {
        return get("blocks/polished_diorite");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedDioriteSlab() {
        return get("blocks/polished_diorite_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedDioriteStairs() {
        return get("blocks/polished_diorite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedGranite() {
        return get("blocks/polished_granite");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedGraniteSlab() {
        return get("blocks/polished_granite_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedGraniteStairs() {
        return get("blocks/polished_granite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedTuff() {
        return get("blocks/polished_tuff");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedTuffSlab() {
        return get("blocks/polished_tuff_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedTuffStairs() {
        return get("blocks/polished_tuff_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPolishedTuffWall() {
        return get("blocks/polished_tuff_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPoppy() {
        return get("blocks/poppy");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPotatoes() {
        return get("blocks/potatoes");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedAcaciaSapling() {
        return get("blocks/potted_acacia_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedAllium() {
        return get("blocks/potted_allium");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedAzaleaBush() {
        return get("blocks/potted_azalea_bush");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedAzureBluet() {
        return get("blocks/potted_azure_bluet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedBamboo() {
        return get("blocks/potted_bamboo");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedBirchSapling() {
        return get("blocks/potted_birch_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedBlueOrchid() {
        return get("blocks/potted_blue_orchid");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedBrownMushroom() {
        return get("blocks/potted_brown_mushroom");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedCactus() {
        return get("blocks/potted_cactus");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedCherrySapling() {
        return get("blocks/potted_cherry_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedCornflower() {
        return get("blocks/potted_cornflower");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedCrimsonFungus() {
        return get("blocks/potted_crimson_fungus");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedCrimsonRoots() {
        return get("blocks/potted_crimson_roots");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedDandelion() {
        return get("blocks/potted_dandelion");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedDarkOakSapling() {
        return get("blocks/potted_dark_oak_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedDeadBush() {
        return get("blocks/potted_dead_bush");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedFern() {
        return get("blocks/potted_fern");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedFloweringAzaleaBush() {
        return get("blocks/potted_flowering_azalea_bush");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedJungleSapling() {
        return get("blocks/potted_jungle_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedLilyOfTheValley() {
        return get("blocks/potted_lily_of_the_valley");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedMangrovePropagule() {
        return get("blocks/potted_mangrove_propagule");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedOakSapling() {
        return get("blocks/potted_oak_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedOrangeTulip() {
        return get("blocks/potted_orange_tulip");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedOxeyeDaisy() {
        return get("blocks/potted_oxeye_daisy");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedPinkTulip() {
        return get("blocks/potted_pink_tulip");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedPoppy() {
        return get("blocks/potted_poppy");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedRedMushroom() {
        return get("blocks/potted_red_mushroom");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedRedTulip() {
        return get("blocks/potted_red_tulip");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedSpruceSapling() {
        return get("blocks/potted_spruce_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedTorchflower() {
        return get("blocks/potted_torchflower");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedWarpedFungus() {
        return get("blocks/potted_warped_fungus");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedWarpedRoots() {
        return get("blocks/potted_warped_roots");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedWhiteTulip() {
        return get("blocks/potted_white_tulip");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPottedWitherRose() {
        return get("blocks/potted_wither_rose");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPowderSnow() {
        return get("blocks/powder_snow");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPowderSnowCauldron() {
        return get("blocks/powder_snow_cauldron");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPoweredRail() {
        return get("blocks/powered_rail");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPrismarine() {
        return get("blocks/prismarine");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPrismarineBrickSlab() {
        return get("blocks/prismarine_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPrismarineBrickStairs() {
        return get("blocks/prismarine_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPrismarineBricks() {
        return get("blocks/prismarine_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPrismarineSlab() {
        return get("blocks/prismarine_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPrismarineStairs() {
        return get("blocks/prismarine_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPrismarineWall() {
        return get("blocks/prismarine_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPumpkin() {
        return get("blocks/pumpkin");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPumpkinStem() {
        return get("blocks/pumpkin_stem");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpleBanner() {
        return get("blocks/purple_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpleBed() {
        return get("blocks/purple_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpleCandle() {
        return get("blocks/purple_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpleCandleCake() {
        return get("blocks/purple_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpleCarpet() {
        return get("blocks/purple_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpleConcrete() {
        return get("blocks/purple_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpleConcretePowder() {
        return get("blocks/purple_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpleGlazedTerracotta() {
        return get("blocks/purple_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpleShulkerBox() {
        return get("blocks/purple_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlass() {
        return get("blocks/purple_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpleStainedGlassPane() {
        return get("blocks/purple_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpleTerracotta() {
        return get("blocks/purple_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpleWool() {
        return get("blocks/purple_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpurBlock() {
        return get("blocks/purpur_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpurPillar() {
        return get("blocks/purpur_pillar");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpurSlab() {
        return get("blocks/purpur_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksPurpurStairs() {
        return get("blocks/purpur_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksQuartzBlock() {
        return get("blocks/quartz_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksQuartzBricks() {
        return get("blocks/quartz_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksQuartzPillar() {
        return get("blocks/quartz_pillar");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksQuartzSlab() {
        return get("blocks/quartz_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksQuartzStairs() {
        return get("blocks/quartz_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRail() {
        return get("blocks/rail");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRawCopperBlock() {
        return get("blocks/raw_copper_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRawGoldBlock() {
        return get("blocks/raw_gold_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRawIronBlock() {
        return get("blocks/raw_iron_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedBanner() {
        return get("blocks/red_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedBed() {
        return get("blocks/red_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedCandle() {
        return get("blocks/red_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedCandleCake() {
        return get("blocks/red_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedCarpet() {
        return get("blocks/red_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedConcrete() {
        return get("blocks/red_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedConcretePowder() {
        return get("blocks/red_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedGlazedTerracotta() {
        return get("blocks/red_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedMushroom() {
        return get("blocks/red_mushroom");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedMushroomBlock() {
        return get("blocks/red_mushroom_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedNetherBrickSlab() {
        return get("blocks/red_nether_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedNetherBrickStairs() {
        return get("blocks/red_nether_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedNetherBrickWall() {
        return get("blocks/red_nether_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedNetherBricks() {
        return get("blocks/red_nether_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedSand() {
        return get("blocks/red_sand");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedSandstone() {
        return get("blocks/red_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedSandstoneSlab() {
        return get("blocks/red_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedSandstoneStairs() {
        return get("blocks/red_sandstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedSandstoneWall() {
        return get("blocks/red_sandstone_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedShulkerBox() {
        return get("blocks/red_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedStainedGlass() {
        return get("blocks/red_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedStainedGlassPane() {
        return get("blocks/red_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedTerracotta() {
        return get("blocks/red_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedTulip() {
        return get("blocks/red_tulip");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedWool() {
        return get("blocks/red_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedstoneBlock() {
        return get("blocks/redstone_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedstoneLamp() {
        return get("blocks/redstone_lamp");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedstoneOre() {
        return get("blocks/redstone_ore");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedstoneTorch() {
        return get("blocks/redstone_torch");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRedstoneWire() {
        return get("blocks/redstone_wire");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksReinforcedDeepslate() {
        return get("blocks/reinforced_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRepeater() {
        return get("blocks/repeater");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRespawnAnchor() {
        return get("blocks/respawn_anchor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRootedDirt() {
        return get("blocks/rooted_dirt");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksRoseBush() {
        return get("blocks/rose_bush");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSand() {
        return get("blocks/sand");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSandstone() {
        return get("blocks/sandstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSandstoneSlab() {
        return get("blocks/sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSandstoneStairs() {
        return get("blocks/sandstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSandstoneWall() {
        return get("blocks/sandstone_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksScaffolding() {
        return get("blocks/scaffolding");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSculk() {
        return get("blocks/sculk");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSculkCatalyst() {
        return get("blocks/sculk_catalyst");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSculkSensor() {
        return get("blocks/sculk_sensor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSculkShrieker() {
        return get("blocks/sculk_shrieker");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSculkVein() {
        return get("blocks/sculk_vein");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSeaLantern() {
        return get("blocks/sea_lantern");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSeaPickle() {
        return get("blocks/sea_pickle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSeagrass() {
        return get("blocks/seagrass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksShortGrass() {
        return get("blocks/short_grass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksShroomlight() {
        return get("blocks/shroomlight");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksShulkerBox() {
        return get("blocks/shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSkeletonSkull() {
        return get("blocks/skeleton_skull");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSlimeBlock() {
        return get("blocks/slime_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmallAmethystBud() {
        return get("blocks/small_amethyst_bud");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmallDripleaf() {
        return get("blocks/small_dripleaf");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmithingTable() {
        return get("blocks/smithing_table");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmoker() {
        return get("blocks/smoker");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmoothBasalt() {
        return get("blocks/smooth_basalt");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmoothQuartz() {
        return get("blocks/smooth_quartz");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmoothQuartzSlab() {
        return get("blocks/smooth_quartz_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmoothQuartzStairs() {
        return get("blocks/smooth_quartz_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstone() {
        return get("blocks/smooth_red_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstoneSlab() {
        return get("blocks/smooth_red_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmoothRedSandstoneStairs() {
        return get("blocks/smooth_red_sandstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmoothSandstone() {
        return get("blocks/smooth_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmoothSandstoneSlab() {
        return get("blocks/smooth_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmoothSandstoneStairs() {
        return get("blocks/smooth_sandstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmoothStone() {
        return get("blocks/smooth_stone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSmoothStoneSlab() {
        return get("blocks/smooth_stone_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSnifferEgg() {
        return get("blocks/sniffer_egg");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSnow() {
        return get("blocks/snow");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSnowBlock() {
        return get("blocks/snow_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSoulCampfire() {
        return get("blocks/soul_campfire");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSoulFire() {
        return get("blocks/soul_fire");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSoulLantern() {
        return get("blocks/soul_lantern");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSoulSand() {
        return get("blocks/soul_sand");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSoulSoil() {
        return get("blocks/soul_soil");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSoulTorch() {
        return get("blocks/soul_torch");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpawner() {
        return get("blocks/spawner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSponge() {
        return get("blocks/sponge");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSporeBlossom() {
        return get("blocks/spore_blossom");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpruceButton() {
        return get("blocks/spruce_button");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpruceDoor() {
        return get("blocks/spruce_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpruceFence() {
        return get("blocks/spruce_fence");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpruceFenceGate() {
        return get("blocks/spruce_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpruceHangingSign() {
        return get("blocks/spruce_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpruceLeaves() {
        return get("blocks/spruce_leaves");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpruceLog() {
        return get("blocks/spruce_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSprucePlanks() {
        return get("blocks/spruce_planks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSprucePressurePlate() {
        return get("blocks/spruce_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpruceSapling() {
        return get("blocks/spruce_sapling");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpruceSign() {
        return get("blocks/spruce_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpruceSlab() {
        return get("blocks/spruce_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpruceStairs() {
        return get("blocks/spruce_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpruceTrapdoor() {
        return get("blocks/spruce_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSpruceWood() {
        return get("blocks/spruce_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStickyPiston() {
        return get("blocks/sticky_piston");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStone() {
        return get("blocks/stone");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStoneBrickSlab() {
        return get("blocks/stone_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStoneBrickStairs() {
        return get("blocks/stone_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStoneBrickWall() {
        return get("blocks/stone_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStoneBricks() {
        return get("blocks/stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStoneButton() {
        return get("blocks/stone_button");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStonePressurePlate() {
        return get("blocks/stone_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStoneSlab() {
        return get("blocks/stone_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStoneStairs() {
        return get("blocks/stone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStonecutter() {
        return get("blocks/stonecutter");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedAcaciaLog() {
        return get("blocks/stripped_acacia_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedAcaciaWood() {
        return get("blocks/stripped_acacia_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedBambooBlock() {
        return get("blocks/stripped_bamboo_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedBirchLog() {
        return get("blocks/stripped_birch_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedBirchWood() {
        return get("blocks/stripped_birch_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedCherryLog() {
        return get("blocks/stripped_cherry_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedCherryWood() {
        return get("blocks/stripped_cherry_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedCrimsonHyphae() {
        return get("blocks/stripped_crimson_hyphae");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedCrimsonStem() {
        return get("blocks/stripped_crimson_stem");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedDarkOakLog() {
        return get("blocks/stripped_dark_oak_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedDarkOakWood() {
        return get("blocks/stripped_dark_oak_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedJungleLog() {
        return get("blocks/stripped_jungle_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedJungleWood() {
        return get("blocks/stripped_jungle_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedMangroveLog() {
        return get("blocks/stripped_mangrove_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedMangroveWood() {
        return get("blocks/stripped_mangrove_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedOakLog() {
        return get("blocks/stripped_oak_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedOakWood() {
        return get("blocks/stripped_oak_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedSpruceLog() {
        return get("blocks/stripped_spruce_log");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedSpruceWood() {
        return get("blocks/stripped_spruce_wood");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedWarpedHyphae() {
        return get("blocks/stripped_warped_hyphae");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksStrippedWarpedStem() {
        return get("blocks/stripped_warped_stem");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSugarCane() {
        return get("blocks/sugar_cane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSunflower() {
        return get("blocks/sunflower");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSuspiciousGravel() {
        return get("blocks/suspicious_gravel");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSuspiciousSand() {
        return get("blocks/suspicious_sand");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksSweetBerryBush() {
        return get("blocks/sweet_berry_bush");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTallGrass() {
        return get("blocks/tall_grass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTallSeagrass() {
        return get("blocks/tall_seagrass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTarget() {
        return get("blocks/target");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTerracotta() {
        return get("blocks/terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTintedGlass() {
        return get("blocks/tinted_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTnt() {
        return get("blocks/tnt");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTorch() {
        return get("blocks/torch");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTorchflower() {
        return get("blocks/torchflower");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTorchflowerCrop() {
        return get("blocks/torchflower_crop");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTrappedChest() {
        return get("blocks/trapped_chest");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTrialSpawner() {
        return get("blocks/trial_spawner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTripwire() {
        return get("blocks/tripwire");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTripwireHook() {
        return get("blocks/tripwire_hook");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTubeCoral() {
        return get("blocks/tube_coral");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTubeCoralBlock() {
        return get("blocks/tube_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTubeCoralFan() {
        return get("blocks/tube_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTuff() {
        return get("blocks/tuff");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTuffBrickSlab() {
        return get("blocks/tuff_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTuffBrickStairs() {
        return get("blocks/tuff_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTuffBrickWall() {
        return get("blocks/tuff_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTuffBricks() {
        return get("blocks/tuff_bricks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTuffSlab() {
        return get("blocks/tuff_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTuffStairs() {
        return get("blocks/tuff_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTuffWall() {
        return get("blocks/tuff_wall");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTurtleEgg() {
        return get("blocks/turtle_egg");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTwistingVines() {
        return get("blocks/twisting_vines");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksTwistingVinesPlant() {
        return get("blocks/twisting_vines_plant");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksVault() {
        return get("blocks/vault");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksVerdantFroglight() {
        return get("blocks/verdant_froglight");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksVine() {
        return get("blocks/vine");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedButton() {
        return get("blocks/warped_button");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedDoor() {
        return get("blocks/warped_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedFence() {
        return get("blocks/warped_fence");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedFenceGate() {
        return get("blocks/warped_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedFungus() {
        return get("blocks/warped_fungus");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedHangingSign() {
        return get("blocks/warped_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedHyphae() {
        return get("blocks/warped_hyphae");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedNylium() {
        return get("blocks/warped_nylium");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedPlanks() {
        return get("blocks/warped_planks");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedPressurePlate() {
        return get("blocks/warped_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedRoots() {
        return get("blocks/warped_roots");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedSign() {
        return get("blocks/warped_sign");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedSlab() {
        return get("blocks/warped_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedStairs() {
        return get("blocks/warped_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedStem() {
        return get("blocks/warped_stem");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedTrapdoor() {
        return get("blocks/warped_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWarpedWartBlock() {
        return get("blocks/warped_wart_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaterCauldron() {
        return get("blocks/water_cauldron");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedChiseledCopper() {
        return get("blocks/waxed_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedCopperBlock() {
        return get("blocks/waxed_copper_block");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedCopperBulb() {
        return get("blocks/waxed_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedCopperDoor() {
        return get("blocks/waxed_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedCopperGrate() {
        return get("blocks/waxed_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedCopperTrapdoor() {
        return get("blocks/waxed_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedCutCopper() {
        return get("blocks/waxed_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedCutCopperSlab() {
        return get("blocks/waxed_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedCutCopperStairs() {
        return get("blocks/waxed_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedExposedChiseledCopper() {
        return get("blocks/waxed_exposed_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopper() {
        return get("blocks/waxed_exposed_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperBulb() {
        return get("blocks/waxed_exposed_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperDoor() {
        return get("blocks/waxed_exposed_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperGrate() {
        return get("blocks/waxed_exposed_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCopperTrapdoor() {
        return get("blocks/waxed_exposed_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopper() {
        return get("blocks/waxed_exposed_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopperSlab() {
        return get("blocks/waxed_exposed_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedExposedCutCopperStairs() {
        return get("blocks/waxed_exposed_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedChiseledCopper() {
        return get("blocks/waxed_oxidized_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopper() {
        return get("blocks/waxed_oxidized_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperBulb() {
        return get("blocks/waxed_oxidized_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperDoor() {
        return get("blocks/waxed_oxidized_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperGrate() {
        return get("blocks/waxed_oxidized_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCopperTrapdoor() {
        return get("blocks/waxed_oxidized_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopper() {
        return get("blocks/waxed_oxidized_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopperSlab() {
        return get("blocks/waxed_oxidized_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedOxidizedCutCopperStairs() {
        return get("blocks/waxed_oxidized_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredChiseledCopper() {
        return get("blocks/waxed_weathered_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopper() {
        return get("blocks/waxed_weathered_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperBulb() {
        return get("blocks/waxed_weathered_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperDoor() {
        return get("blocks/waxed_weathered_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperGrate() {
        return get("blocks/waxed_weathered_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCopperTrapdoor() {
        return get("blocks/waxed_weathered_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopper() {
        return get("blocks/waxed_weathered_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopperSlab() {
        return get("blocks/waxed_weathered_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWaxedWeatheredCutCopperStairs() {
        return get("blocks/waxed_weathered_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWeatheredChiseledCopper() {
        return get("blocks/weathered_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWeatheredCopper() {
        return get("blocks/weathered_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWeatheredCopperBulb() {
        return get("blocks/weathered_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWeatheredCopperDoor() {
        return get("blocks/weathered_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWeatheredCopperGrate() {
        return get("blocks/weathered_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWeatheredCopperTrapdoor() {
        return get("blocks/weathered_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopper() {
        return get("blocks/weathered_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopperSlab() {
        return get("blocks/weathered_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWeatheredCutCopperStairs() {
        return get("blocks/weathered_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWeepingVines() {
        return get("blocks/weeping_vines");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWeepingVinesPlant() {
        return get("blocks/weeping_vines_plant");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWetSponge() {
        return get("blocks/wet_sponge");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWheat() {
        return get("blocks/wheat");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteBanner() {
        return get("blocks/white_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteBed() {
        return get("blocks/white_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteCandle() {
        return get("blocks/white_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteCandleCake() {
        return get("blocks/white_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteCarpet() {
        return get("blocks/white_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteConcrete() {
        return get("blocks/white_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteConcretePowder() {
        return get("blocks/white_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteGlazedTerracotta() {
        return get("blocks/white_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteShulkerBox() {
        return get("blocks/white_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlass() {
        return get("blocks/white_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteStainedGlassPane() {
        return get("blocks/white_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteTerracotta() {
        return get("blocks/white_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteTulip() {
        return get("blocks/white_tulip");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWhiteWool() {
        return get("blocks/white_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWitherRose() {
        return get("blocks/wither_rose");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksWitherSkeletonSkull() {
        return get("blocks/wither_skeleton_skull");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksYellowBanner() {
        return get("blocks/yellow_banner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksYellowBed() {
        return get("blocks/yellow_bed");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksYellowCandle() {
        return get("blocks/yellow_candle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksYellowCandleCake() {
        return get("blocks/yellow_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksYellowCarpet() {
        return get("blocks/yellow_carpet");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksYellowConcrete() {
        return get("blocks/yellow_concrete");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksYellowConcretePowder() {
        return get("blocks/yellow_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksYellowGlazedTerracotta() {
        return get("blocks/yellow_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksYellowShulkerBox() {
        return get("blocks/yellow_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksYellowStainedGlass() {
        return get("blocks/yellow_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksYellowStainedGlassPane() {
        return get("blocks/yellow_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksYellowTerracotta() {
        return get("blocks/yellow_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksYellowWool() {
        return get("blocks/yellow_wool");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> blocksZombieHead() {
        return get("blocks/zombie_head");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsAbandonedMineshaft() {
        return get("chests/abandoned_mineshaft");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsAncientCity() {
        return get("chests/ancient_city");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsAncientCityIceBox() {
        return get("chests/ancient_city_ice_box");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsBastionBridge() {
        return get("chests/bastion_bridge");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsBastionHoglinStable() {
        return get("chests/bastion_hoglin_stable");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsBastionOther() {
        return get("chests/bastion_other");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsBastionTreasure() {
        return get("chests/bastion_treasure");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsBuriedTreasure() {
        return get("chests/buried_treasure");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsDesertPyramid() {
        return get("chests/desert_pyramid");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsEndCityTreasure() {
        return get("chests/end_city_treasure");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsIglooChest() {
        return get("chests/igloo_chest");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsJungleTemple() {
        return get("chests/jungle_temple");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsJungleTempleDispenser() {
        return get("chests/jungle_temple_dispenser");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsNetherBridge() {
        return get("chests/nether_bridge");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsPillagerOutpost() {
        return get("chests/pillager_outpost");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsRuinedPortal() {
        return get("chests/ruined_portal");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsShipwreckMap() {
        return get("chests/shipwreck_map");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsShipwreckSupply() {
        return get("chests/shipwreck_supply");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsShipwreckTreasure() {
        return get("chests/shipwreck_treasure");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsSimpleDungeon() {
        return get("chests/simple_dungeon");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsSpawnBonusChest() {
        return get("chests/spawn_bonus_chest");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsStrongholdCorridor() {
        return get("chests/stronghold_corridor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsStrongholdCrossing() {
        return get("chests/stronghold_crossing");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsStrongholdLibrary() {
        return get("chests/stronghold_library");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsTrialChambersCorridor() {
        return get("chests/trial_chambers/corridor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsTrialChambersEntrance() {
        return get("chests/trial_chambers/entrance");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsTrialChambersIntersection() {
        return get("chests/trial_chambers/intersection");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsTrialChambersIntersectionBarrel() {
        return get("chests/trial_chambers/intersection_barrel");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsTrialChambersReward() {
        return get("chests/trial_chambers/reward");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardCommon() {
        return get("chests/trial_chambers/reward_common");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminous() {
        return get("chests/trial_chambers/reward_ominous");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousCommon() {
        return get("chests/trial_chambers/reward_ominous_common");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousRare() {
        return get("chests/trial_chambers/reward_ominous_rare");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardOminousUnique() {
        return get("chests/trial_chambers/reward_ominous_unique");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardRare() {
        return get("chests/trial_chambers/reward_rare");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsTrialChambersRewardUnique() {
        return get("chests/trial_chambers/reward_unique");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsTrialChambersSupply() {
        return get("chests/trial_chambers/supply");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsUnderwaterRuinBig() {
        return get("chests/underwater_ruin_big");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsUnderwaterRuinSmall() {
        return get("chests/underwater_ruin_small");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageArmorer() {
        return get("chests/village/village_armorer");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageButcher() {
        return get("chests/village/village_butcher");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageCartographer() {
        return get("chests/village/village_cartographer");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageDesertHouse() {
        return get("chests/village/village_desert_house");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageFisher() {
        return get("chests/village/village_fisher");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageFletcher() {
        return get("chests/village/village_fletcher");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageMason() {
        return get("chests/village/village_mason");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillagePlainsHouse() {
        return get("chests/village/village_plains_house");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageSavannaHouse() {
        return get("chests/village/village_savanna_house");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageShepherd() {
        return get("chests/village/village_shepherd");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageSnowyHouse() {
        return get("chests/village/village_snowy_house");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageTaigaHouse() {
        return get("chests/village/village_taiga_house");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageTannery() {
        return get("chests/village/village_tannery");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageTemple() {
        return get("chests/village/village_temple");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageToolsmith() {
        return get("chests/village/village_toolsmith");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsVillageVillageWeaponsmith() {
        return get("chests/village/village_weaponsmith");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> chestsWoodlandMansion() {
        return get("chests/woodland_mansion");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> dispensersTrialChambersChamber() {
        return get("dispensers/trial_chambers/chamber");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> dispensersTrialChambersCorridor() {
        return get("dispensers/trial_chambers/corridor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> dispensersTrialChambersWater() {
        return get("dispensers/trial_chambers/water");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesAllay() {
        return get("entities/allay");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesArmadillo() {
        return get("entities/armadillo");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesArmorStand() {
        return get("entities/armor_stand");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesAxolotl() {
        return get("entities/axolotl");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesBat() {
        return get("entities/bat");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesBee() {
        return get("entities/bee");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesBlaze() {
        return get("entities/blaze");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesBogged() {
        return get("entities/bogged");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesBreeze() {
        return get("entities/breeze");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesCamel() {
        return get("entities/camel");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesCat() {
        return get("entities/cat");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesCaveSpider() {
        return get("entities/cave_spider");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesChicken() {
        return get("entities/chicken");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesCod() {
        return get("entities/cod");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesCow() {
        return get("entities/cow");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesCreeper() {
        return get("entities/creeper");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesDolphin() {
        return get("entities/dolphin");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesDonkey() {
        return get("entities/donkey");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesDrowned() {
        return get("entities/drowned");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesElderGuardian() {
        return get("entities/elder_guardian");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesEnderDragon() {
        return get("entities/ender_dragon");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesEnderman() {
        return get("entities/enderman");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesEndermite() {
        return get("entities/endermite");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesEvoker() {
        return get("entities/evoker");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesFox() {
        return get("entities/fox");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesFrog() {
        return get("entities/frog");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesGhast() {
        return get("entities/ghast");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesGiant() {
        return get("entities/giant");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesGlowSquid() {
        return get("entities/glow_squid");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesGoat() {
        return get("entities/goat");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesGuardian() {
        return get("entities/guardian");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesHoglin() {
        return get("entities/hoglin");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesHorse() {
        return get("entities/horse");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesHusk() {
        return get("entities/husk");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesIllusioner() {
        return get("entities/illusioner");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesIronGolem() {
        return get("entities/iron_golem");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesLlama() {
        return get("entities/llama");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesMagmaCube() {
        return get("entities/magma_cube");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesMooshroom() {
        return get("entities/mooshroom");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesMule() {
        return get("entities/mule");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesOcelot() {
        return get("entities/ocelot");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesPanda() {
        return get("entities/panda");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesParrot() {
        return get("entities/parrot");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesPhantom() {
        return get("entities/phantom");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesPig() {
        return get("entities/pig");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesPiglin() {
        return get("entities/piglin");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesPiglinBrute() {
        return get("entities/piglin_brute");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesPillager() {
        return get("entities/pillager");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesPlayer() {
        return get("entities/player");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesPolarBear() {
        return get("entities/polar_bear");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesPufferfish() {
        return get("entities/pufferfish");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesRabbit() {
        return get("entities/rabbit");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesRavager() {
        return get("entities/ravager");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSalmon() {
        return get("entities/salmon");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheep() {
        return get("entities/sheep");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepBlack() {
        return get("entities/sheep/black");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepBlue() {
        return get("entities/sheep/blue");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepBrown() {
        return get("entities/sheep/brown");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepCyan() {
        return get("entities/sheep/cyan");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepGray() {
        return get("entities/sheep/gray");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepGreen() {
        return get("entities/sheep/green");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepLightBlue() {
        return get("entities/sheep/light_blue");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepLightGray() {
        return get("entities/sheep/light_gray");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepLime() {
        return get("entities/sheep/lime");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepMagenta() {
        return get("entities/sheep/magenta");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepOrange() {
        return get("entities/sheep/orange");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepPink() {
        return get("entities/sheep/pink");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepPurple() {
        return get("entities/sheep/purple");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepRed() {
        return get("entities/sheep/red");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepWhite() {
        return get("entities/sheep/white");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSheepYellow() {
        return get("entities/sheep/yellow");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesShulker() {
        return get("entities/shulker");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSilverfish() {
        return get("entities/silverfish");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSkeleton() {
        return get("entities/skeleton");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSkeletonHorse() {
        return get("entities/skeleton_horse");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSlime() {
        return get("entities/slime");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSniffer() {
        return get("entities/sniffer");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSnowGolem() {
        return get("entities/snow_golem");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSpider() {
        return get("entities/spider");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesSquid() {
        return get("entities/squid");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesStray() {
        return get("entities/stray");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesStrider() {
        return get("entities/strider");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesTadpole() {
        return get("entities/tadpole");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesTraderLlama() {
        return get("entities/trader_llama");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesTropicalFish() {
        return get("entities/tropical_fish");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesTurtle() {
        return get("entities/turtle");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesVex() {
        return get("entities/vex");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesVillager() {
        return get("entities/villager");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesVindicator() {
        return get("entities/vindicator");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesWanderingTrader() {
        return get("entities/wandering_trader");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesWarden() {
        return get("entities/warden");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesWitch() {
        return get("entities/witch");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesWither() {
        return get("entities/wither");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesWitherSkeleton() {
        return get("entities/wither_skeleton");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesWolf() {
        return get("entities/wolf");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesZoglin() {
        return get("entities/zoglin");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesZombie() {
        return get("entities/zombie");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesZombieHorse() {
        return get("entities/zombie_horse");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesZombieVillager() {
        return get("entities/zombie_villager");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> entitiesZombifiedPiglin() {
        return get("entities/zombified_piglin");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> equipmentTrialChamber() {
        return get("equipment/trial_chamber");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> equipmentTrialChamberMelee() {
        return get("equipment/trial_chamber_melee");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> equipmentTrialChamberRanged() {
        return get("equipment/trial_chamber_ranged");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayCatMorningGift() {
        return get("gameplay/cat_morning_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayFishing() {
        return get("gameplay/fishing");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayFishingFish() {
        return get("gameplay/fishing/fish");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayFishingJunk() {
        return get("gameplay/fishing/junk");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayFishingTreasure() {
        return get("gameplay/fishing/treasure");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageArmorerGift() {
        return get("gameplay/hero_of_the_village/armorer_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageButcherGift() {
        return get("gameplay/hero_of_the_village/butcher_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageCartographerGift() {
        return get("gameplay/hero_of_the_village/cartographer_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageClericGift() {
        return get("gameplay/hero_of_the_village/cleric_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageFarmerGift() {
        return get("gameplay/hero_of_the_village/farmer_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageFishermanGift() {
        return get("gameplay/hero_of_the_village/fisherman_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageFletcherGift() {
        return get("gameplay/hero_of_the_village/fletcher_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageLeatherworkerGift() {
        return get("gameplay/hero_of_the_village/leatherworker_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageLibrarianGift() {
        return get("gameplay/hero_of_the_village/librarian_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageMasonGift() {
        return get("gameplay/hero_of_the_village/mason_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageShepherdGift() {
        return get("gameplay/hero_of_the_village/shepherd_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageToolsmithGift() {
        return get("gameplay/hero_of_the_village/toolsmith_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayHeroOfTheVillageWeaponsmithGift() {
        return get("gameplay/hero_of_the_village/weaponsmith_gift");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayPandaSneeze() {
        return get("gameplay/panda_sneeze");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplayPiglinBartering() {
        return get("gameplay/piglin_bartering");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> gameplaySnifferDigging() {
        return get("gameplay/sniffer_digging");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> potsTrialChambersCorridor() {
        return get("pots/trial_chambers/corridor");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> shearingBogged() {
        return get("shearing/bogged");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> spawnersOminousTrialChamberConsumables() {
        return get("spawners/ominous/trial_chamber/consumables");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> spawnersOminousTrialChamberKey() {
        return get("spawners/ominous/trial_chamber/key");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> spawnersTrialChamberConsumables() {
        return get("spawners/trial_chamber/consumables");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> spawnersTrialChamberItemsToDropWhenOminous() {
        return get("spawners/trial_chamber/items_to_drop_when_ominous");
    }

    @Override
    public @NotNull Feature.Identity<LootBase> spawnersTrialChamberKey() {
        return get("spawners/trial_chamber/key");
    }

    private @NotNull Feature.Identity<LootBase> get(@NotNull String id) {
        Location location = Location.of("minecraft", id);
        MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null);
        return this.nexo.getFeature(Feature.Type.LOOT, location);
    }

}
