package dev.lucaargolo.nexo.platform.minecraft.feature.loot;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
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
    public @NotNull LootBase archaeologyDesertPyramid() {
        return get("archaeology/desert_pyramid");
    }

    @Override
    public @NotNull LootBase archaeologyDesertWell() {
        return get("archaeology/desert_well");
    }

    @Override
    public @NotNull LootBase archaeologyOceanRuinCold() {
        return get("archaeology/ocean_ruin_cold");
    }

    @Override
    public @NotNull LootBase archaeologyOceanRuinWarm() {
        return get("archaeology/ocean_ruin_warm");
    }

    @Override
    public @NotNull LootBase archaeologyTrailRuinsCommon() {
        return get("archaeology/trail_ruins_common");
    }

    @Override
    public @NotNull LootBase archaeologyTrailRuinsRare() {
        return get("archaeology/trail_ruins_rare");
    }

    @Override
    public @NotNull LootBase blocksAcaciaButton() {
        return get("blocks/acacia_button");
    }

    @Override
    public @NotNull LootBase blocksAcaciaDoor() {
        return get("blocks/acacia_door");
    }

    @Override
    public @NotNull LootBase blocksAcaciaFence() {
        return get("blocks/acacia_fence");
    }

    @Override
    public @NotNull LootBase blocksAcaciaFenceGate() {
        return get("blocks/acacia_fence_gate");
    }

    @Override
    public @NotNull LootBase blocksAcaciaHangingSign() {
        return get("blocks/acacia_hanging_sign");
    }

    @Override
    public @NotNull LootBase blocksAcaciaLeaves() {
        return get("blocks/acacia_leaves");
    }

    @Override
    public @NotNull LootBase blocksAcaciaLog() {
        return get("blocks/acacia_log");
    }

    @Override
    public @NotNull LootBase blocksAcaciaPlanks() {
        return get("blocks/acacia_planks");
    }

    @Override
    public @NotNull LootBase blocksAcaciaPressurePlate() {
        return get("blocks/acacia_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksAcaciaSapling() {
        return get("blocks/acacia_sapling");
    }

    @Override
    public @NotNull LootBase blocksAcaciaSign() {
        return get("blocks/acacia_sign");
    }

    @Override
    public @NotNull LootBase blocksAcaciaSlab() {
        return get("blocks/acacia_slab");
    }

    @Override
    public @NotNull LootBase blocksAcaciaStairs() {
        return get("blocks/acacia_stairs");
    }

    @Override
    public @NotNull LootBase blocksAcaciaTrapdoor() {
        return get("blocks/acacia_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksAcaciaWood() {
        return get("blocks/acacia_wood");
    }

    @Override
    public @NotNull LootBase blocksActivatorRail() {
        return get("blocks/activator_rail");
    }

    @Override
    public @NotNull LootBase blocksAllium() {
        return get("blocks/allium");
    }

    @Override
    public @NotNull LootBase blocksAmethystBlock() {
        return get("blocks/amethyst_block");
    }

    @Override
    public @NotNull LootBase blocksAmethystCluster() {
        return get("blocks/amethyst_cluster");
    }

    @Override
    public @NotNull LootBase blocksAncientDebris() {
        return get("blocks/ancient_debris");
    }

    @Override
    public @NotNull LootBase blocksAndesite() {
        return get("blocks/andesite");
    }

    @Override
    public @NotNull LootBase blocksAndesiteSlab() {
        return get("blocks/andesite_slab");
    }

    @Override
    public @NotNull LootBase blocksAndesiteStairs() {
        return get("blocks/andesite_stairs");
    }

    @Override
    public @NotNull LootBase blocksAndesiteWall() {
        return get("blocks/andesite_wall");
    }

    @Override
    public @NotNull LootBase blocksAnvil() {
        return get("blocks/anvil");
    }

    @Override
    public @NotNull LootBase blocksAttachedMelonStem() {
        return get("blocks/attached_melon_stem");
    }

    @Override
    public @NotNull LootBase blocksAttachedPumpkinStem() {
        return get("blocks/attached_pumpkin_stem");
    }

    @Override
    public @NotNull LootBase blocksAzalea() {
        return get("blocks/azalea");
    }

    @Override
    public @NotNull LootBase blocksAzaleaLeaves() {
        return get("blocks/azalea_leaves");
    }

    @Override
    public @NotNull LootBase blocksAzureBluet() {
        return get("blocks/azure_bluet");
    }

    @Override
    public @NotNull LootBase blocksBamboo() {
        return get("blocks/bamboo");
    }

    @Override
    public @NotNull LootBase blocksBambooBlock() {
        return get("blocks/bamboo_block");
    }

    @Override
    public @NotNull LootBase blocksBambooButton() {
        return get("blocks/bamboo_button");
    }

    @Override
    public @NotNull LootBase blocksBambooDoor() {
        return get("blocks/bamboo_door");
    }

    @Override
    public @NotNull LootBase blocksBambooFence() {
        return get("blocks/bamboo_fence");
    }

    @Override
    public @NotNull LootBase blocksBambooFenceGate() {
        return get("blocks/bamboo_fence_gate");
    }

    @Override
    public @NotNull LootBase blocksBambooHangingSign() {
        return get("blocks/bamboo_hanging_sign");
    }

    @Override
    public @NotNull LootBase blocksBambooMosaic() {
        return get("blocks/bamboo_mosaic");
    }

    @Override
    public @NotNull LootBase blocksBambooMosaicSlab() {
        return get("blocks/bamboo_mosaic_slab");
    }

    @Override
    public @NotNull LootBase blocksBambooMosaicStairs() {
        return get("blocks/bamboo_mosaic_stairs");
    }

    @Override
    public @NotNull LootBase blocksBambooPlanks() {
        return get("blocks/bamboo_planks");
    }

    @Override
    public @NotNull LootBase blocksBambooPressurePlate() {
        return get("blocks/bamboo_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksBambooSapling() {
        return get("blocks/bamboo_sapling");
    }

    @Override
    public @NotNull LootBase blocksBambooSign() {
        return get("blocks/bamboo_sign");
    }

    @Override
    public @NotNull LootBase blocksBambooSlab() {
        return get("blocks/bamboo_slab");
    }

    @Override
    public @NotNull LootBase blocksBambooStairs() {
        return get("blocks/bamboo_stairs");
    }

    @Override
    public @NotNull LootBase blocksBambooTrapdoor() {
        return get("blocks/bamboo_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksBarrel() {
        return get("blocks/barrel");
    }

    @Override
    public @NotNull LootBase blocksBasalt() {
        return get("blocks/basalt");
    }

    @Override
    public @NotNull LootBase blocksBeacon() {
        return get("blocks/beacon");
    }

    @Override
    public @NotNull LootBase blocksBeeNest() {
        return get("blocks/bee_nest");
    }

    @Override
    public @NotNull LootBase blocksBeehive() {
        return get("blocks/beehive");
    }

    @Override
    public @NotNull LootBase blocksBeetroots() {
        return get("blocks/beetroots");
    }

    @Override
    public @NotNull LootBase blocksBell() {
        return get("blocks/bell");
    }

    @Override
    public @NotNull LootBase blocksBigDripleaf() {
        return get("blocks/big_dripleaf");
    }

    @Override
    public @NotNull LootBase blocksBigDripleafStem() {
        return get("blocks/big_dripleaf_stem");
    }

    @Override
    public @NotNull LootBase blocksBirchButton() {
        return get("blocks/birch_button");
    }

    @Override
    public @NotNull LootBase blocksBirchDoor() {
        return get("blocks/birch_door");
    }

    @Override
    public @NotNull LootBase blocksBirchFence() {
        return get("blocks/birch_fence");
    }

    @Override
    public @NotNull LootBase blocksBirchFenceGate() {
        return get("blocks/birch_fence_gate");
    }

    @Override
    public @NotNull LootBase blocksBirchHangingSign() {
        return get("blocks/birch_hanging_sign");
    }

    @Override
    public @NotNull LootBase blocksBirchLeaves() {
        return get("blocks/birch_leaves");
    }

    @Override
    public @NotNull LootBase blocksBirchLog() {
        return get("blocks/birch_log");
    }

    @Override
    public @NotNull LootBase blocksBirchPlanks() {
        return get("blocks/birch_planks");
    }

    @Override
    public @NotNull LootBase blocksBirchPressurePlate() {
        return get("blocks/birch_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksBirchSapling() {
        return get("blocks/birch_sapling");
    }

    @Override
    public @NotNull LootBase blocksBirchSign() {
        return get("blocks/birch_sign");
    }

    @Override
    public @NotNull LootBase blocksBirchSlab() {
        return get("blocks/birch_slab");
    }

    @Override
    public @NotNull LootBase blocksBirchStairs() {
        return get("blocks/birch_stairs");
    }

    @Override
    public @NotNull LootBase blocksBirchTrapdoor() {
        return get("blocks/birch_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksBirchWood() {
        return get("blocks/birch_wood");
    }

    @Override
    public @NotNull LootBase blocksBlackBanner() {
        return get("blocks/black_banner");
    }

    @Override
    public @NotNull LootBase blocksBlackBed() {
        return get("blocks/black_bed");
    }

    @Override
    public @NotNull LootBase blocksBlackCandle() {
        return get("blocks/black_candle");
    }

    @Override
    public @NotNull LootBase blocksBlackCandleCake() {
        return get("blocks/black_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksBlackCarpet() {
        return get("blocks/black_carpet");
    }

    @Override
    public @NotNull LootBase blocksBlackConcrete() {
        return get("blocks/black_concrete");
    }

    @Override
    public @NotNull LootBase blocksBlackConcretePowder() {
        return get("blocks/black_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksBlackGlazedTerracotta() {
        return get("blocks/black_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksBlackShulkerBox() {
        return get("blocks/black_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksBlackStainedGlass() {
        return get("blocks/black_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksBlackStainedGlassPane() {
        return get("blocks/black_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksBlackTerracotta() {
        return get("blocks/black_terracotta");
    }

    @Override
    public @NotNull LootBase blocksBlackWool() {
        return get("blocks/black_wool");
    }

    @Override
    public @NotNull LootBase blocksBlackstone() {
        return get("blocks/blackstone");
    }

    @Override
    public @NotNull LootBase blocksBlackstoneSlab() {
        return get("blocks/blackstone_slab");
    }

    @Override
    public @NotNull LootBase blocksBlackstoneStairs() {
        return get("blocks/blackstone_stairs");
    }

    @Override
    public @NotNull LootBase blocksBlackstoneWall() {
        return get("blocks/blackstone_wall");
    }

    @Override
    public @NotNull LootBase blocksBlastFurnace() {
        return get("blocks/blast_furnace");
    }

    @Override
    public @NotNull LootBase blocksBlueBanner() {
        return get("blocks/blue_banner");
    }

    @Override
    public @NotNull LootBase blocksBlueBed() {
        return get("blocks/blue_bed");
    }

    @Override
    public @NotNull LootBase blocksBlueCandle() {
        return get("blocks/blue_candle");
    }

    @Override
    public @NotNull LootBase blocksBlueCandleCake() {
        return get("blocks/blue_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksBlueCarpet() {
        return get("blocks/blue_carpet");
    }

    @Override
    public @NotNull LootBase blocksBlueConcrete() {
        return get("blocks/blue_concrete");
    }

    @Override
    public @NotNull LootBase blocksBlueConcretePowder() {
        return get("blocks/blue_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksBlueGlazedTerracotta() {
        return get("blocks/blue_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksBlueIce() {
        return get("blocks/blue_ice");
    }

    @Override
    public @NotNull LootBase blocksBlueOrchid() {
        return get("blocks/blue_orchid");
    }

    @Override
    public @NotNull LootBase blocksBlueShulkerBox() {
        return get("blocks/blue_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksBlueStainedGlass() {
        return get("blocks/blue_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksBlueStainedGlassPane() {
        return get("blocks/blue_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksBlueTerracotta() {
        return get("blocks/blue_terracotta");
    }

    @Override
    public @NotNull LootBase blocksBlueWool() {
        return get("blocks/blue_wool");
    }

    @Override
    public @NotNull LootBase blocksBoneBlock() {
        return get("blocks/bone_block");
    }

    @Override
    public @NotNull LootBase blocksBookshelf() {
        return get("blocks/bookshelf");
    }

    @Override
    public @NotNull LootBase blocksBrainCoral() {
        return get("blocks/brain_coral");
    }

    @Override
    public @NotNull LootBase blocksBrainCoralBlock() {
        return get("blocks/brain_coral_block");
    }

    @Override
    public @NotNull LootBase blocksBrainCoralFan() {
        return get("blocks/brain_coral_fan");
    }

    @Override
    public @NotNull LootBase blocksBrewingStand() {
        return get("blocks/brewing_stand");
    }

    @Override
    public @NotNull LootBase blocksBrickSlab() {
        return get("blocks/brick_slab");
    }

    @Override
    public @NotNull LootBase blocksBrickStairs() {
        return get("blocks/brick_stairs");
    }

    @Override
    public @NotNull LootBase blocksBrickWall() {
        return get("blocks/brick_wall");
    }

    @Override
    public @NotNull LootBase blocksBricks() {
        return get("blocks/bricks");
    }

    @Override
    public @NotNull LootBase blocksBrownBanner() {
        return get("blocks/brown_banner");
    }

    @Override
    public @NotNull LootBase blocksBrownBed() {
        return get("blocks/brown_bed");
    }

    @Override
    public @NotNull LootBase blocksBrownCandle() {
        return get("blocks/brown_candle");
    }

    @Override
    public @NotNull LootBase blocksBrownCandleCake() {
        return get("blocks/brown_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksBrownCarpet() {
        return get("blocks/brown_carpet");
    }

    @Override
    public @NotNull LootBase blocksBrownConcrete() {
        return get("blocks/brown_concrete");
    }

    @Override
    public @NotNull LootBase blocksBrownConcretePowder() {
        return get("blocks/brown_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksBrownGlazedTerracotta() {
        return get("blocks/brown_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksBrownMushroom() {
        return get("blocks/brown_mushroom");
    }

    @Override
    public @NotNull LootBase blocksBrownMushroomBlock() {
        return get("blocks/brown_mushroom_block");
    }

    @Override
    public @NotNull LootBase blocksBrownShulkerBox() {
        return get("blocks/brown_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksBrownStainedGlass() {
        return get("blocks/brown_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksBrownStainedGlassPane() {
        return get("blocks/brown_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksBrownTerracotta() {
        return get("blocks/brown_terracotta");
    }

    @Override
    public @NotNull LootBase blocksBrownWool() {
        return get("blocks/brown_wool");
    }

    @Override
    public @NotNull LootBase blocksBubbleCoral() {
        return get("blocks/bubble_coral");
    }

    @Override
    public @NotNull LootBase blocksBubbleCoralBlock() {
        return get("blocks/bubble_coral_block");
    }

    @Override
    public @NotNull LootBase blocksBubbleCoralFan() {
        return get("blocks/bubble_coral_fan");
    }

    @Override
    public @NotNull LootBase blocksBuddingAmethyst() {
        return get("blocks/budding_amethyst");
    }

    @Override
    public @NotNull LootBase blocksCactus() {
        return get("blocks/cactus");
    }

    @Override
    public @NotNull LootBase blocksCake() {
        return get("blocks/cake");
    }

    @Override
    public @NotNull LootBase blocksCalcite() {
        return get("blocks/calcite");
    }

    @Override
    public @NotNull LootBase blocksCalibratedSculkSensor() {
        return get("blocks/calibrated_sculk_sensor");
    }

    @Override
    public @NotNull LootBase blocksCampfire() {
        return get("blocks/campfire");
    }

    @Override
    public @NotNull LootBase blocksCandle() {
        return get("blocks/candle");
    }

    @Override
    public @NotNull LootBase blocksCandleCake() {
        return get("blocks/candle_cake");
    }

    @Override
    public @NotNull LootBase blocksCarrots() {
        return get("blocks/carrots");
    }

    @Override
    public @NotNull LootBase blocksCartographyTable() {
        return get("blocks/cartography_table");
    }

    @Override
    public @NotNull LootBase blocksCarvedPumpkin() {
        return get("blocks/carved_pumpkin");
    }

    @Override
    public @NotNull LootBase blocksCauldron() {
        return get("blocks/cauldron");
    }

    @Override
    public @NotNull LootBase blocksCaveVines() {
        return get("blocks/cave_vines");
    }

    @Override
    public @NotNull LootBase blocksCaveVinesPlant() {
        return get("blocks/cave_vines_plant");
    }

    @Override
    public @NotNull LootBase blocksChain() {
        return get("blocks/chain");
    }

    @Override
    public @NotNull LootBase blocksCherryButton() {
        return get("blocks/cherry_button");
    }

    @Override
    public @NotNull LootBase blocksCherryDoor() {
        return get("blocks/cherry_door");
    }

    @Override
    public @NotNull LootBase blocksCherryFence() {
        return get("blocks/cherry_fence");
    }

    @Override
    public @NotNull LootBase blocksCherryFenceGate() {
        return get("blocks/cherry_fence_gate");
    }

    @Override
    public @NotNull LootBase blocksCherryHangingSign() {
        return get("blocks/cherry_hanging_sign");
    }

    @Override
    public @NotNull LootBase blocksCherryLeaves() {
        return get("blocks/cherry_leaves");
    }

    @Override
    public @NotNull LootBase blocksCherryLog() {
        return get("blocks/cherry_log");
    }

    @Override
    public @NotNull LootBase blocksCherryPlanks() {
        return get("blocks/cherry_planks");
    }

    @Override
    public @NotNull LootBase blocksCherryPressurePlate() {
        return get("blocks/cherry_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksCherrySapling() {
        return get("blocks/cherry_sapling");
    }

    @Override
    public @NotNull LootBase blocksCherrySign() {
        return get("blocks/cherry_sign");
    }

    @Override
    public @NotNull LootBase blocksCherrySlab() {
        return get("blocks/cherry_slab");
    }

    @Override
    public @NotNull LootBase blocksCherryStairs() {
        return get("blocks/cherry_stairs");
    }

    @Override
    public @NotNull LootBase blocksCherryTrapdoor() {
        return get("blocks/cherry_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksCherryWood() {
        return get("blocks/cherry_wood");
    }

    @Override
    public @NotNull LootBase blocksChest() {
        return get("blocks/chest");
    }

    @Override
    public @NotNull LootBase blocksChippedAnvil() {
        return get("blocks/chipped_anvil");
    }

    @Override
    public @NotNull LootBase blocksChiseledBookshelf() {
        return get("blocks/chiseled_bookshelf");
    }

    @Override
    public @NotNull LootBase blocksChiseledCopper() {
        return get("blocks/chiseled_copper");
    }

    @Override
    public @NotNull LootBase blocksChiseledDeepslate() {
        return get("blocks/chiseled_deepslate");
    }

    @Override
    public @NotNull LootBase blocksChiseledNetherBricks() {
        return get("blocks/chiseled_nether_bricks");
    }

    @Override
    public @NotNull LootBase blocksChiseledPolishedBlackstone() {
        return get("blocks/chiseled_polished_blackstone");
    }

    @Override
    public @NotNull LootBase blocksChiseledQuartzBlock() {
        return get("blocks/chiseled_quartz_block");
    }

    @Override
    public @NotNull LootBase blocksChiseledRedSandstone() {
        return get("blocks/chiseled_red_sandstone");
    }

    @Override
    public @NotNull LootBase blocksChiseledSandstone() {
        return get("blocks/chiseled_sandstone");
    }

    @Override
    public @NotNull LootBase blocksChiseledStoneBricks() {
        return get("blocks/chiseled_stone_bricks");
    }

    @Override
    public @NotNull LootBase blocksChiseledTuff() {
        return get("blocks/chiseled_tuff");
    }

    @Override
    public @NotNull LootBase blocksChiseledTuffBricks() {
        return get("blocks/chiseled_tuff_bricks");
    }

    @Override
    public @NotNull LootBase blocksChorusFlower() {
        return get("blocks/chorus_flower");
    }

    @Override
    public @NotNull LootBase blocksChorusPlant() {
        return get("blocks/chorus_plant");
    }

    @Override
    public @NotNull LootBase blocksClay() {
        return get("blocks/clay");
    }

    @Override
    public @NotNull LootBase blocksCoalBlock() {
        return get("blocks/coal_block");
    }

    @Override
    public @NotNull LootBase blocksCoalOre() {
        return get("blocks/coal_ore");
    }

    @Override
    public @NotNull LootBase blocksCoarseDirt() {
        return get("blocks/coarse_dirt");
    }

    @Override
    public @NotNull LootBase blocksCobbledDeepslate() {
        return get("blocks/cobbled_deepslate");
    }

    @Override
    public @NotNull LootBase blocksCobbledDeepslateSlab() {
        return get("blocks/cobbled_deepslate_slab");
    }

    @Override
    public @NotNull LootBase blocksCobbledDeepslateStairs() {
        return get("blocks/cobbled_deepslate_stairs");
    }

    @Override
    public @NotNull LootBase blocksCobbledDeepslateWall() {
        return get("blocks/cobbled_deepslate_wall");
    }

    @Override
    public @NotNull LootBase blocksCobblestone() {
        return get("blocks/cobblestone");
    }

    @Override
    public @NotNull LootBase blocksCobblestoneSlab() {
        return get("blocks/cobblestone_slab");
    }

    @Override
    public @NotNull LootBase blocksCobblestoneStairs() {
        return get("blocks/cobblestone_stairs");
    }

    @Override
    public @NotNull LootBase blocksCobblestoneWall() {
        return get("blocks/cobblestone_wall");
    }

    @Override
    public @NotNull LootBase blocksCobweb() {
        return get("blocks/cobweb");
    }

    @Override
    public @NotNull LootBase blocksCocoa() {
        return get("blocks/cocoa");
    }

    @Override
    public @NotNull LootBase blocksComparator() {
        return get("blocks/comparator");
    }

    @Override
    public @NotNull LootBase blocksComposter() {
        return get("blocks/composter");
    }

    @Override
    public @NotNull LootBase blocksConduit() {
        return get("blocks/conduit");
    }

    @Override
    public @NotNull LootBase blocksCopperBlock() {
        return get("blocks/copper_block");
    }

    @Override
    public @NotNull LootBase blocksCopperBulb() {
        return get("blocks/copper_bulb");
    }

    @Override
    public @NotNull LootBase blocksCopperDoor() {
        return get("blocks/copper_door");
    }

    @Override
    public @NotNull LootBase blocksCopperGrate() {
        return get("blocks/copper_grate");
    }

    @Override
    public @NotNull LootBase blocksCopperOre() {
        return get("blocks/copper_ore");
    }

    @Override
    public @NotNull LootBase blocksCopperTrapdoor() {
        return get("blocks/copper_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksCornflower() {
        return get("blocks/cornflower");
    }

    @Override
    public @NotNull LootBase blocksCrackedDeepslateBricks() {
        return get("blocks/cracked_deepslate_bricks");
    }

    @Override
    public @NotNull LootBase blocksCrackedDeepslateTiles() {
        return get("blocks/cracked_deepslate_tiles");
    }

    @Override
    public @NotNull LootBase blocksCrackedNetherBricks() {
        return get("blocks/cracked_nether_bricks");
    }

    @Override
    public @NotNull LootBase blocksCrackedPolishedBlackstoneBricks() {
        return get("blocks/cracked_polished_blackstone_bricks");
    }

    @Override
    public @NotNull LootBase blocksCrackedStoneBricks() {
        return get("blocks/cracked_stone_bricks");
    }

    @Override
    public @NotNull LootBase blocksCrafter() {
        return get("blocks/crafter");
    }

    @Override
    public @NotNull LootBase blocksCraftingTable() {
        return get("blocks/crafting_table");
    }

    @Override
    public @NotNull LootBase blocksCreeperHead() {
        return get("blocks/creeper_head");
    }

    @Override
    public @NotNull LootBase blocksCrimsonButton() {
        return get("blocks/crimson_button");
    }

    @Override
    public @NotNull LootBase blocksCrimsonDoor() {
        return get("blocks/crimson_door");
    }

    @Override
    public @NotNull LootBase blocksCrimsonFence() {
        return get("blocks/crimson_fence");
    }

    @Override
    public @NotNull LootBase blocksCrimsonFenceGate() {
        return get("blocks/crimson_fence_gate");
    }

    @Override
    public @NotNull LootBase blocksCrimsonFungus() {
        return get("blocks/crimson_fungus");
    }

    @Override
    public @NotNull LootBase blocksCrimsonHangingSign() {
        return get("blocks/crimson_hanging_sign");
    }

    @Override
    public @NotNull LootBase blocksCrimsonHyphae() {
        return get("blocks/crimson_hyphae");
    }

    @Override
    public @NotNull LootBase blocksCrimsonNylium() {
        return get("blocks/crimson_nylium");
    }

    @Override
    public @NotNull LootBase blocksCrimsonPlanks() {
        return get("blocks/crimson_planks");
    }

    @Override
    public @NotNull LootBase blocksCrimsonPressurePlate() {
        return get("blocks/crimson_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksCrimsonRoots() {
        return get("blocks/crimson_roots");
    }

    @Override
    public @NotNull LootBase blocksCrimsonSign() {
        return get("blocks/crimson_sign");
    }

    @Override
    public @NotNull LootBase blocksCrimsonSlab() {
        return get("blocks/crimson_slab");
    }

    @Override
    public @NotNull LootBase blocksCrimsonStairs() {
        return get("blocks/crimson_stairs");
    }

    @Override
    public @NotNull LootBase blocksCrimsonStem() {
        return get("blocks/crimson_stem");
    }

    @Override
    public @NotNull LootBase blocksCrimsonTrapdoor() {
        return get("blocks/crimson_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksCryingObsidian() {
        return get("blocks/crying_obsidian");
    }

    @Override
    public @NotNull LootBase blocksCutCopper() {
        return get("blocks/cut_copper");
    }

    @Override
    public @NotNull LootBase blocksCutCopperSlab() {
        return get("blocks/cut_copper_slab");
    }

    @Override
    public @NotNull LootBase blocksCutCopperStairs() {
        return get("blocks/cut_copper_stairs");
    }

    @Override
    public @NotNull LootBase blocksCutRedSandstone() {
        return get("blocks/cut_red_sandstone");
    }

    @Override
    public @NotNull LootBase blocksCutRedSandstoneSlab() {
        return get("blocks/cut_red_sandstone_slab");
    }

    @Override
    public @NotNull LootBase blocksCutSandstone() {
        return get("blocks/cut_sandstone");
    }

    @Override
    public @NotNull LootBase blocksCutSandstoneSlab() {
        return get("blocks/cut_sandstone_slab");
    }

    @Override
    public @NotNull LootBase blocksCyanBanner() {
        return get("blocks/cyan_banner");
    }

    @Override
    public @NotNull LootBase blocksCyanBed() {
        return get("blocks/cyan_bed");
    }

    @Override
    public @NotNull LootBase blocksCyanCandle() {
        return get("blocks/cyan_candle");
    }

    @Override
    public @NotNull LootBase blocksCyanCandleCake() {
        return get("blocks/cyan_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksCyanCarpet() {
        return get("blocks/cyan_carpet");
    }

    @Override
    public @NotNull LootBase blocksCyanConcrete() {
        return get("blocks/cyan_concrete");
    }

    @Override
    public @NotNull LootBase blocksCyanConcretePowder() {
        return get("blocks/cyan_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksCyanGlazedTerracotta() {
        return get("blocks/cyan_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksCyanShulkerBox() {
        return get("blocks/cyan_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksCyanStainedGlass() {
        return get("blocks/cyan_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksCyanStainedGlassPane() {
        return get("blocks/cyan_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksCyanTerracotta() {
        return get("blocks/cyan_terracotta");
    }

    @Override
    public @NotNull LootBase blocksCyanWool() {
        return get("blocks/cyan_wool");
    }

    @Override
    public @NotNull LootBase blocksDamagedAnvil() {
        return get("blocks/damaged_anvil");
    }

    @Override
    public @NotNull LootBase blocksDandelion() {
        return get("blocks/dandelion");
    }

    @Override
    public @NotNull LootBase blocksDarkOakButton() {
        return get("blocks/dark_oak_button");
    }

    @Override
    public @NotNull LootBase blocksDarkOakDoor() {
        return get("blocks/dark_oak_door");
    }

    @Override
    public @NotNull LootBase blocksDarkOakFence() {
        return get("blocks/dark_oak_fence");
    }

    @Override
    public @NotNull LootBase blocksDarkOakFenceGate() {
        return get("blocks/dark_oak_fence_gate");
    }

    @Override
    public @NotNull LootBase blocksDarkOakHangingSign() {
        return get("blocks/dark_oak_hanging_sign");
    }

    @Override
    public @NotNull LootBase blocksDarkOakLeaves() {
        return get("blocks/dark_oak_leaves");
    }

    @Override
    public @NotNull LootBase blocksDarkOakLog() {
        return get("blocks/dark_oak_log");
    }

    @Override
    public @NotNull LootBase blocksDarkOakPlanks() {
        return get("blocks/dark_oak_planks");
    }

    @Override
    public @NotNull LootBase blocksDarkOakPressurePlate() {
        return get("blocks/dark_oak_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksDarkOakSapling() {
        return get("blocks/dark_oak_sapling");
    }

    @Override
    public @NotNull LootBase blocksDarkOakSign() {
        return get("blocks/dark_oak_sign");
    }

    @Override
    public @NotNull LootBase blocksDarkOakSlab() {
        return get("blocks/dark_oak_slab");
    }

    @Override
    public @NotNull LootBase blocksDarkOakStairs() {
        return get("blocks/dark_oak_stairs");
    }

    @Override
    public @NotNull LootBase blocksDarkOakTrapdoor() {
        return get("blocks/dark_oak_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksDarkOakWood() {
        return get("blocks/dark_oak_wood");
    }

    @Override
    public @NotNull LootBase blocksDarkPrismarine() {
        return get("blocks/dark_prismarine");
    }

    @Override
    public @NotNull LootBase blocksDarkPrismarineSlab() {
        return get("blocks/dark_prismarine_slab");
    }

    @Override
    public @NotNull LootBase blocksDarkPrismarineStairs() {
        return get("blocks/dark_prismarine_stairs");
    }

    @Override
    public @NotNull LootBase blocksDaylightDetector() {
        return get("blocks/daylight_detector");
    }

    @Override
    public @NotNull LootBase blocksDeadBrainCoral() {
        return get("blocks/dead_brain_coral");
    }

    @Override
    public @NotNull LootBase blocksDeadBrainCoralBlock() {
        return get("blocks/dead_brain_coral_block");
    }

    @Override
    public @NotNull LootBase blocksDeadBrainCoralFan() {
        return get("blocks/dead_brain_coral_fan");
    }

    @Override
    public @NotNull LootBase blocksDeadBubbleCoral() {
        return get("blocks/dead_bubble_coral");
    }

    @Override
    public @NotNull LootBase blocksDeadBubbleCoralBlock() {
        return get("blocks/dead_bubble_coral_block");
    }

    @Override
    public @NotNull LootBase blocksDeadBubbleCoralFan() {
        return get("blocks/dead_bubble_coral_fan");
    }

    @Override
    public @NotNull LootBase blocksDeadBush() {
        return get("blocks/dead_bush");
    }

    @Override
    public @NotNull LootBase blocksDeadFireCoral() {
        return get("blocks/dead_fire_coral");
    }

    @Override
    public @NotNull LootBase blocksDeadFireCoralBlock() {
        return get("blocks/dead_fire_coral_block");
    }

    @Override
    public @NotNull LootBase blocksDeadFireCoralFan() {
        return get("blocks/dead_fire_coral_fan");
    }

    @Override
    public @NotNull LootBase blocksDeadHornCoral() {
        return get("blocks/dead_horn_coral");
    }

    @Override
    public @NotNull LootBase blocksDeadHornCoralBlock() {
        return get("blocks/dead_horn_coral_block");
    }

    @Override
    public @NotNull LootBase blocksDeadHornCoralFan() {
        return get("blocks/dead_horn_coral_fan");
    }

    @Override
    public @NotNull LootBase blocksDeadTubeCoral() {
        return get("blocks/dead_tube_coral");
    }

    @Override
    public @NotNull LootBase blocksDeadTubeCoralBlock() {
        return get("blocks/dead_tube_coral_block");
    }

    @Override
    public @NotNull LootBase blocksDeadTubeCoralFan() {
        return get("blocks/dead_tube_coral_fan");
    }

    @Override
    public @NotNull LootBase blocksDecoratedPot() {
        return get("blocks/decorated_pot");
    }

    @Override
    public @NotNull LootBase blocksDeepslate() {
        return get("blocks/deepslate");
    }

    @Override
    public @NotNull LootBase blocksDeepslateBrickSlab() {
        return get("blocks/deepslate_brick_slab");
    }

    @Override
    public @NotNull LootBase blocksDeepslateBrickStairs() {
        return get("blocks/deepslate_brick_stairs");
    }

    @Override
    public @NotNull LootBase blocksDeepslateBrickWall() {
        return get("blocks/deepslate_brick_wall");
    }

    @Override
    public @NotNull LootBase blocksDeepslateBricks() {
        return get("blocks/deepslate_bricks");
    }

    @Override
    public @NotNull LootBase blocksDeepslateCoalOre() {
        return get("blocks/deepslate_coal_ore");
    }

    @Override
    public @NotNull LootBase blocksDeepslateCopperOre() {
        return get("blocks/deepslate_copper_ore");
    }

    @Override
    public @NotNull LootBase blocksDeepslateDiamondOre() {
        return get("blocks/deepslate_diamond_ore");
    }

    @Override
    public @NotNull LootBase blocksDeepslateEmeraldOre() {
        return get("blocks/deepslate_emerald_ore");
    }

    @Override
    public @NotNull LootBase blocksDeepslateGoldOre() {
        return get("blocks/deepslate_gold_ore");
    }

    @Override
    public @NotNull LootBase blocksDeepslateIronOre() {
        return get("blocks/deepslate_iron_ore");
    }

    @Override
    public @NotNull LootBase blocksDeepslateLapisOre() {
        return get("blocks/deepslate_lapis_ore");
    }

    @Override
    public @NotNull LootBase blocksDeepslateRedstoneOre() {
        return get("blocks/deepslate_redstone_ore");
    }

    @Override
    public @NotNull LootBase blocksDeepslateTileSlab() {
        return get("blocks/deepslate_tile_slab");
    }

    @Override
    public @NotNull LootBase blocksDeepslateTileStairs() {
        return get("blocks/deepslate_tile_stairs");
    }

    @Override
    public @NotNull LootBase blocksDeepslateTileWall() {
        return get("blocks/deepslate_tile_wall");
    }

    @Override
    public @NotNull LootBase blocksDeepslateTiles() {
        return get("blocks/deepslate_tiles");
    }

    @Override
    public @NotNull LootBase blocksDetectorRail() {
        return get("blocks/detector_rail");
    }

    @Override
    public @NotNull LootBase blocksDiamondBlock() {
        return get("blocks/diamond_block");
    }

    @Override
    public @NotNull LootBase blocksDiamondOre() {
        return get("blocks/diamond_ore");
    }

    @Override
    public @NotNull LootBase blocksDiorite() {
        return get("blocks/diorite");
    }

    @Override
    public @NotNull LootBase blocksDioriteSlab() {
        return get("blocks/diorite_slab");
    }

    @Override
    public @NotNull LootBase blocksDioriteStairs() {
        return get("blocks/diorite_stairs");
    }

    @Override
    public @NotNull LootBase blocksDioriteWall() {
        return get("blocks/diorite_wall");
    }

    @Override
    public @NotNull LootBase blocksDirt() {
        return get("blocks/dirt");
    }

    @Override
    public @NotNull LootBase blocksDirtPath() {
        return get("blocks/dirt_path");
    }

    @Override
    public @NotNull LootBase blocksDispenser() {
        return get("blocks/dispenser");
    }

    @Override
    public @NotNull LootBase blocksDragonEgg() {
        return get("blocks/dragon_egg");
    }

    @Override
    public @NotNull LootBase blocksDragonHead() {
        return get("blocks/dragon_head");
    }

    @Override
    public @NotNull LootBase blocksDriedKelpBlock() {
        return get("blocks/dried_kelp_block");
    }

    @Override
    public @NotNull LootBase blocksDripstoneBlock() {
        return get("blocks/dripstone_block");
    }

    @Override
    public @NotNull LootBase blocksDropper() {
        return get("blocks/dropper");
    }

    @Override
    public @NotNull LootBase blocksEmeraldBlock() {
        return get("blocks/emerald_block");
    }

    @Override
    public @NotNull LootBase blocksEmeraldOre() {
        return get("blocks/emerald_ore");
    }

    @Override
    public @NotNull LootBase blocksEnchantingTable() {
        return get("blocks/enchanting_table");
    }

    @Override
    public @NotNull LootBase blocksEndRod() {
        return get("blocks/end_rod");
    }

    @Override
    public @NotNull LootBase blocksEndStone() {
        return get("blocks/end_stone");
    }

    @Override
    public @NotNull LootBase blocksEndStoneBrickSlab() {
        return get("blocks/end_stone_brick_slab");
    }

    @Override
    public @NotNull LootBase blocksEndStoneBrickStairs() {
        return get("blocks/end_stone_brick_stairs");
    }

    @Override
    public @NotNull LootBase blocksEndStoneBrickWall() {
        return get("blocks/end_stone_brick_wall");
    }

    @Override
    public @NotNull LootBase blocksEndStoneBricks() {
        return get("blocks/end_stone_bricks");
    }

    @Override
    public @NotNull LootBase blocksEnderChest() {
        return get("blocks/ender_chest");
    }

    @Override
    public @NotNull LootBase blocksExposedChiseledCopper() {
        return get("blocks/exposed_chiseled_copper");
    }

    @Override
    public @NotNull LootBase blocksExposedCopper() {
        return get("blocks/exposed_copper");
    }

    @Override
    public @NotNull LootBase blocksExposedCopperBulb() {
        return get("blocks/exposed_copper_bulb");
    }

    @Override
    public @NotNull LootBase blocksExposedCopperDoor() {
        return get("blocks/exposed_copper_door");
    }

    @Override
    public @NotNull LootBase blocksExposedCopperGrate() {
        return get("blocks/exposed_copper_grate");
    }

    @Override
    public @NotNull LootBase blocksExposedCopperTrapdoor() {
        return get("blocks/exposed_copper_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksExposedCutCopper() {
        return get("blocks/exposed_cut_copper");
    }

    @Override
    public @NotNull LootBase blocksExposedCutCopperSlab() {
        return get("blocks/exposed_cut_copper_slab");
    }

    @Override
    public @NotNull LootBase blocksExposedCutCopperStairs() {
        return get("blocks/exposed_cut_copper_stairs");
    }

    @Override
    public @NotNull LootBase blocksFarmland() {
        return get("blocks/farmland");
    }

    @Override
    public @NotNull LootBase blocksFern() {
        return get("blocks/fern");
    }

    @Override
    public @NotNull LootBase blocksFire() {
        return get("blocks/fire");
    }

    @Override
    public @NotNull LootBase blocksFireCoral() {
        return get("blocks/fire_coral");
    }

    @Override
    public @NotNull LootBase blocksFireCoralBlock() {
        return get("blocks/fire_coral_block");
    }

    @Override
    public @NotNull LootBase blocksFireCoralFan() {
        return get("blocks/fire_coral_fan");
    }

    @Override
    public @NotNull LootBase blocksFletchingTable() {
        return get("blocks/fletching_table");
    }

    @Override
    public @NotNull LootBase blocksFlowerPot() {
        return get("blocks/flower_pot");
    }

    @Override
    public @NotNull LootBase blocksFloweringAzalea() {
        return get("blocks/flowering_azalea");
    }

    @Override
    public @NotNull LootBase blocksFloweringAzaleaLeaves() {
        return get("blocks/flowering_azalea_leaves");
    }

    @Override
    public @NotNull LootBase blocksFrogspawn() {
        return get("blocks/frogspawn");
    }

    @Override
    public @NotNull LootBase blocksFrostedIce() {
        return get("blocks/frosted_ice");
    }

    @Override
    public @NotNull LootBase blocksFurnace() {
        return get("blocks/furnace");
    }

    @Override
    public @NotNull LootBase blocksGildedBlackstone() {
        return get("blocks/gilded_blackstone");
    }

    @Override
    public @NotNull LootBase blocksGlass() {
        return get("blocks/glass");
    }

    @Override
    public @NotNull LootBase blocksGlassPane() {
        return get("blocks/glass_pane");
    }

    @Override
    public @NotNull LootBase blocksGlowLichen() {
        return get("blocks/glow_lichen");
    }

    @Override
    public @NotNull LootBase blocksGlowstone() {
        return get("blocks/glowstone");
    }

    @Override
    public @NotNull LootBase blocksGoldBlock() {
        return get("blocks/gold_block");
    }

    @Override
    public @NotNull LootBase blocksGoldOre() {
        return get("blocks/gold_ore");
    }

    @Override
    public @NotNull LootBase blocksGranite() {
        return get("blocks/granite");
    }

    @Override
    public @NotNull LootBase blocksGraniteSlab() {
        return get("blocks/granite_slab");
    }

    @Override
    public @NotNull LootBase blocksGraniteStairs() {
        return get("blocks/granite_stairs");
    }

    @Override
    public @NotNull LootBase blocksGraniteWall() {
        return get("blocks/granite_wall");
    }

    @Override
    public @NotNull LootBase blocksGrassBlock() {
        return get("blocks/grass_block");
    }

    @Override
    public @NotNull LootBase blocksGravel() {
        return get("blocks/gravel");
    }

    @Override
    public @NotNull LootBase blocksGrayBanner() {
        return get("blocks/gray_banner");
    }

    @Override
    public @NotNull LootBase blocksGrayBed() {
        return get("blocks/gray_bed");
    }

    @Override
    public @NotNull LootBase blocksGrayCandle() {
        return get("blocks/gray_candle");
    }

    @Override
    public @NotNull LootBase blocksGrayCandleCake() {
        return get("blocks/gray_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksGrayCarpet() {
        return get("blocks/gray_carpet");
    }

    @Override
    public @NotNull LootBase blocksGrayConcrete() {
        return get("blocks/gray_concrete");
    }

    @Override
    public @NotNull LootBase blocksGrayConcretePowder() {
        return get("blocks/gray_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksGrayGlazedTerracotta() {
        return get("blocks/gray_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksGrayShulkerBox() {
        return get("blocks/gray_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksGrayStainedGlass() {
        return get("blocks/gray_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksGrayStainedGlassPane() {
        return get("blocks/gray_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksGrayTerracotta() {
        return get("blocks/gray_terracotta");
    }

    @Override
    public @NotNull LootBase blocksGrayWool() {
        return get("blocks/gray_wool");
    }

    @Override
    public @NotNull LootBase blocksGreenBanner() {
        return get("blocks/green_banner");
    }

    @Override
    public @NotNull LootBase blocksGreenBed() {
        return get("blocks/green_bed");
    }

    @Override
    public @NotNull LootBase blocksGreenCandle() {
        return get("blocks/green_candle");
    }

    @Override
    public @NotNull LootBase blocksGreenCandleCake() {
        return get("blocks/green_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksGreenCarpet() {
        return get("blocks/green_carpet");
    }

    @Override
    public @NotNull LootBase blocksGreenConcrete() {
        return get("blocks/green_concrete");
    }

    @Override
    public @NotNull LootBase blocksGreenConcretePowder() {
        return get("blocks/green_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksGreenGlazedTerracotta() {
        return get("blocks/green_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksGreenShulkerBox() {
        return get("blocks/green_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksGreenStainedGlass() {
        return get("blocks/green_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksGreenStainedGlassPane() {
        return get("blocks/green_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksGreenTerracotta() {
        return get("blocks/green_terracotta");
    }

    @Override
    public @NotNull LootBase blocksGreenWool() {
        return get("blocks/green_wool");
    }

    @Override
    public @NotNull LootBase blocksGrindstone() {
        return get("blocks/grindstone");
    }

    @Override
    public @NotNull LootBase blocksHangingRoots() {
        return get("blocks/hanging_roots");
    }

    @Override
    public @NotNull LootBase blocksHayBlock() {
        return get("blocks/hay_block");
    }

    @Override
    public @NotNull LootBase blocksHeavyCore() {
        return get("blocks/heavy_core");
    }

    @Override
    public @NotNull LootBase blocksHeavyWeightedPressurePlate() {
        return get("blocks/heavy_weighted_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksHoneyBlock() {
        return get("blocks/honey_block");
    }

    @Override
    public @NotNull LootBase blocksHoneycombBlock() {
        return get("blocks/honeycomb_block");
    }

    @Override
    public @NotNull LootBase blocksHopper() {
        return get("blocks/hopper");
    }

    @Override
    public @NotNull LootBase blocksHornCoral() {
        return get("blocks/horn_coral");
    }

    @Override
    public @NotNull LootBase blocksHornCoralBlock() {
        return get("blocks/horn_coral_block");
    }

    @Override
    public @NotNull LootBase blocksHornCoralFan() {
        return get("blocks/horn_coral_fan");
    }

    @Override
    public @NotNull LootBase blocksIce() {
        return get("blocks/ice");
    }

    @Override
    public @NotNull LootBase blocksInfestedChiseledStoneBricks() {
        return get("blocks/infested_chiseled_stone_bricks");
    }

    @Override
    public @NotNull LootBase blocksInfestedCobblestone() {
        return get("blocks/infested_cobblestone");
    }

    @Override
    public @NotNull LootBase blocksInfestedCrackedStoneBricks() {
        return get("blocks/infested_cracked_stone_bricks");
    }

    @Override
    public @NotNull LootBase blocksInfestedDeepslate() {
        return get("blocks/infested_deepslate");
    }

    @Override
    public @NotNull LootBase blocksInfestedMossyStoneBricks() {
        return get("blocks/infested_mossy_stone_bricks");
    }

    @Override
    public @NotNull LootBase blocksInfestedStone() {
        return get("blocks/infested_stone");
    }

    @Override
    public @NotNull LootBase blocksInfestedStoneBricks() {
        return get("blocks/infested_stone_bricks");
    }

    @Override
    public @NotNull LootBase blocksIronBars() {
        return get("blocks/iron_bars");
    }

    @Override
    public @NotNull LootBase blocksIronBlock() {
        return get("blocks/iron_block");
    }

    @Override
    public @NotNull LootBase blocksIronDoor() {
        return get("blocks/iron_door");
    }

    @Override
    public @NotNull LootBase blocksIronOre() {
        return get("blocks/iron_ore");
    }

    @Override
    public @NotNull LootBase blocksIronTrapdoor() {
        return get("blocks/iron_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksJackOLantern() {
        return get("blocks/jack_o_lantern");
    }

    @Override
    public @NotNull LootBase blocksJukebox() {
        return get("blocks/jukebox");
    }

    @Override
    public @NotNull LootBase blocksJungleButton() {
        return get("blocks/jungle_button");
    }

    @Override
    public @NotNull LootBase blocksJungleDoor() {
        return get("blocks/jungle_door");
    }

    @Override
    public @NotNull LootBase blocksJungleFence() {
        return get("blocks/jungle_fence");
    }

    @Override
    public @NotNull LootBase blocksJungleFenceGate() {
        return get("blocks/jungle_fence_gate");
    }

    @Override
    public @NotNull LootBase blocksJungleHangingSign() {
        return get("blocks/jungle_hanging_sign");
    }

    @Override
    public @NotNull LootBase blocksJungleLeaves() {
        return get("blocks/jungle_leaves");
    }

    @Override
    public @NotNull LootBase blocksJungleLog() {
        return get("blocks/jungle_log");
    }

    @Override
    public @NotNull LootBase blocksJunglePlanks() {
        return get("blocks/jungle_planks");
    }

    @Override
    public @NotNull LootBase blocksJunglePressurePlate() {
        return get("blocks/jungle_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksJungleSapling() {
        return get("blocks/jungle_sapling");
    }

    @Override
    public @NotNull LootBase blocksJungleSign() {
        return get("blocks/jungle_sign");
    }

    @Override
    public @NotNull LootBase blocksJungleSlab() {
        return get("blocks/jungle_slab");
    }

    @Override
    public @NotNull LootBase blocksJungleStairs() {
        return get("blocks/jungle_stairs");
    }

    @Override
    public @NotNull LootBase blocksJungleTrapdoor() {
        return get("blocks/jungle_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksJungleWood() {
        return get("blocks/jungle_wood");
    }

    @Override
    public @NotNull LootBase blocksKelp() {
        return get("blocks/kelp");
    }

    @Override
    public @NotNull LootBase blocksKelpPlant() {
        return get("blocks/kelp_plant");
    }

    @Override
    public @NotNull LootBase blocksLadder() {
        return get("blocks/ladder");
    }

    @Override
    public @NotNull LootBase blocksLantern() {
        return get("blocks/lantern");
    }

    @Override
    public @NotNull LootBase blocksLapisBlock() {
        return get("blocks/lapis_block");
    }

    @Override
    public @NotNull LootBase blocksLapisOre() {
        return get("blocks/lapis_ore");
    }

    @Override
    public @NotNull LootBase blocksLargeAmethystBud() {
        return get("blocks/large_amethyst_bud");
    }

    @Override
    public @NotNull LootBase blocksLargeFern() {
        return get("blocks/large_fern");
    }

    @Override
    public @NotNull LootBase blocksLavaCauldron() {
        return get("blocks/lava_cauldron");
    }

    @Override
    public @NotNull LootBase blocksLectern() {
        return get("blocks/lectern");
    }

    @Override
    public @NotNull LootBase blocksLever() {
        return get("blocks/lever");
    }

    @Override
    public @NotNull LootBase blocksLightBlueBanner() {
        return get("blocks/light_blue_banner");
    }

    @Override
    public @NotNull LootBase blocksLightBlueBed() {
        return get("blocks/light_blue_bed");
    }

    @Override
    public @NotNull LootBase blocksLightBlueCandle() {
        return get("blocks/light_blue_candle");
    }

    @Override
    public @NotNull LootBase blocksLightBlueCandleCake() {
        return get("blocks/light_blue_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksLightBlueCarpet() {
        return get("blocks/light_blue_carpet");
    }

    @Override
    public @NotNull LootBase blocksLightBlueConcrete() {
        return get("blocks/light_blue_concrete");
    }

    @Override
    public @NotNull LootBase blocksLightBlueConcretePowder() {
        return get("blocks/light_blue_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksLightBlueGlazedTerracotta() {
        return get("blocks/light_blue_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksLightBlueShulkerBox() {
        return get("blocks/light_blue_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksLightBlueStainedGlass() {
        return get("blocks/light_blue_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksLightBlueStainedGlassPane() {
        return get("blocks/light_blue_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksLightBlueTerracotta() {
        return get("blocks/light_blue_terracotta");
    }

    @Override
    public @NotNull LootBase blocksLightBlueWool() {
        return get("blocks/light_blue_wool");
    }

    @Override
    public @NotNull LootBase blocksLightGrayBanner() {
        return get("blocks/light_gray_banner");
    }

    @Override
    public @NotNull LootBase blocksLightGrayBed() {
        return get("blocks/light_gray_bed");
    }

    @Override
    public @NotNull LootBase blocksLightGrayCandle() {
        return get("blocks/light_gray_candle");
    }

    @Override
    public @NotNull LootBase blocksLightGrayCandleCake() {
        return get("blocks/light_gray_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksLightGrayCarpet() {
        return get("blocks/light_gray_carpet");
    }

    @Override
    public @NotNull LootBase blocksLightGrayConcrete() {
        return get("blocks/light_gray_concrete");
    }

    @Override
    public @NotNull LootBase blocksLightGrayConcretePowder() {
        return get("blocks/light_gray_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksLightGrayGlazedTerracotta() {
        return get("blocks/light_gray_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksLightGrayShulkerBox() {
        return get("blocks/light_gray_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksLightGrayStainedGlass() {
        return get("blocks/light_gray_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksLightGrayStainedGlassPane() {
        return get("blocks/light_gray_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksLightGrayTerracotta() {
        return get("blocks/light_gray_terracotta");
    }

    @Override
    public @NotNull LootBase blocksLightGrayWool() {
        return get("blocks/light_gray_wool");
    }

    @Override
    public @NotNull LootBase blocksLightWeightedPressurePlate() {
        return get("blocks/light_weighted_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksLightningRod() {
        return get("blocks/lightning_rod");
    }

    @Override
    public @NotNull LootBase blocksLilac() {
        return get("blocks/lilac");
    }

    @Override
    public @NotNull LootBase blocksLilyOfTheValley() {
        return get("blocks/lily_of_the_valley");
    }

    @Override
    public @NotNull LootBase blocksLilyPad() {
        return get("blocks/lily_pad");
    }

    @Override
    public @NotNull LootBase blocksLimeBanner() {
        return get("blocks/lime_banner");
    }

    @Override
    public @NotNull LootBase blocksLimeBed() {
        return get("blocks/lime_bed");
    }

    @Override
    public @NotNull LootBase blocksLimeCandle() {
        return get("blocks/lime_candle");
    }

    @Override
    public @NotNull LootBase blocksLimeCandleCake() {
        return get("blocks/lime_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksLimeCarpet() {
        return get("blocks/lime_carpet");
    }

    @Override
    public @NotNull LootBase blocksLimeConcrete() {
        return get("blocks/lime_concrete");
    }

    @Override
    public @NotNull LootBase blocksLimeConcretePowder() {
        return get("blocks/lime_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksLimeGlazedTerracotta() {
        return get("blocks/lime_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksLimeShulkerBox() {
        return get("blocks/lime_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksLimeStainedGlass() {
        return get("blocks/lime_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksLimeStainedGlassPane() {
        return get("blocks/lime_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksLimeTerracotta() {
        return get("blocks/lime_terracotta");
    }

    @Override
    public @NotNull LootBase blocksLimeWool() {
        return get("blocks/lime_wool");
    }

    @Override
    public @NotNull LootBase blocksLodestone() {
        return get("blocks/lodestone");
    }

    @Override
    public @NotNull LootBase blocksLoom() {
        return get("blocks/loom");
    }

    @Override
    public @NotNull LootBase blocksMagentaBanner() {
        return get("blocks/magenta_banner");
    }

    @Override
    public @NotNull LootBase blocksMagentaBed() {
        return get("blocks/magenta_bed");
    }

    @Override
    public @NotNull LootBase blocksMagentaCandle() {
        return get("blocks/magenta_candle");
    }

    @Override
    public @NotNull LootBase blocksMagentaCandleCake() {
        return get("blocks/magenta_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksMagentaCarpet() {
        return get("blocks/magenta_carpet");
    }

    @Override
    public @NotNull LootBase blocksMagentaConcrete() {
        return get("blocks/magenta_concrete");
    }

    @Override
    public @NotNull LootBase blocksMagentaConcretePowder() {
        return get("blocks/magenta_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksMagentaGlazedTerracotta() {
        return get("blocks/magenta_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksMagentaShulkerBox() {
        return get("blocks/magenta_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksMagentaStainedGlass() {
        return get("blocks/magenta_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksMagentaStainedGlassPane() {
        return get("blocks/magenta_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksMagentaTerracotta() {
        return get("blocks/magenta_terracotta");
    }

    @Override
    public @NotNull LootBase blocksMagentaWool() {
        return get("blocks/magenta_wool");
    }

    @Override
    public @NotNull LootBase blocksMagmaBlock() {
        return get("blocks/magma_block");
    }

    @Override
    public @NotNull LootBase blocksMangroveButton() {
        return get("blocks/mangrove_button");
    }

    @Override
    public @NotNull LootBase blocksMangroveDoor() {
        return get("blocks/mangrove_door");
    }

    @Override
    public @NotNull LootBase blocksMangroveFence() {
        return get("blocks/mangrove_fence");
    }

    @Override
    public @NotNull LootBase blocksMangroveFenceGate() {
        return get("blocks/mangrove_fence_gate");
    }

    @Override
    public @NotNull LootBase blocksMangroveHangingSign() {
        return get("blocks/mangrove_hanging_sign");
    }

    @Override
    public @NotNull LootBase blocksMangroveLeaves() {
        return get("blocks/mangrove_leaves");
    }

    @Override
    public @NotNull LootBase blocksMangroveLog() {
        return get("blocks/mangrove_log");
    }

    @Override
    public @NotNull LootBase blocksMangrovePlanks() {
        return get("blocks/mangrove_planks");
    }

    @Override
    public @NotNull LootBase blocksMangrovePressurePlate() {
        return get("blocks/mangrove_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksMangrovePropagule() {
        return get("blocks/mangrove_propagule");
    }

    @Override
    public @NotNull LootBase blocksMangroveRoots() {
        return get("blocks/mangrove_roots");
    }

    @Override
    public @NotNull LootBase blocksMangroveSign() {
        return get("blocks/mangrove_sign");
    }

    @Override
    public @NotNull LootBase blocksMangroveSlab() {
        return get("blocks/mangrove_slab");
    }

    @Override
    public @NotNull LootBase blocksMangroveStairs() {
        return get("blocks/mangrove_stairs");
    }

    @Override
    public @NotNull LootBase blocksMangroveTrapdoor() {
        return get("blocks/mangrove_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksMangroveWood() {
        return get("blocks/mangrove_wood");
    }

    @Override
    public @NotNull LootBase blocksMediumAmethystBud() {
        return get("blocks/medium_amethyst_bud");
    }

    @Override
    public @NotNull LootBase blocksMelon() {
        return get("blocks/melon");
    }

    @Override
    public @NotNull LootBase blocksMelonStem() {
        return get("blocks/melon_stem");
    }

    @Override
    public @NotNull LootBase blocksMossBlock() {
        return get("blocks/moss_block");
    }

    @Override
    public @NotNull LootBase blocksMossCarpet() {
        return get("blocks/moss_carpet");
    }

    @Override
    public @NotNull LootBase blocksMossyCobblestone() {
        return get("blocks/mossy_cobblestone");
    }

    @Override
    public @NotNull LootBase blocksMossyCobblestoneSlab() {
        return get("blocks/mossy_cobblestone_slab");
    }

    @Override
    public @NotNull LootBase blocksMossyCobblestoneStairs() {
        return get("blocks/mossy_cobblestone_stairs");
    }

    @Override
    public @NotNull LootBase blocksMossyCobblestoneWall() {
        return get("blocks/mossy_cobblestone_wall");
    }

    @Override
    public @NotNull LootBase blocksMossyStoneBrickSlab() {
        return get("blocks/mossy_stone_brick_slab");
    }

    @Override
    public @NotNull LootBase blocksMossyStoneBrickStairs() {
        return get("blocks/mossy_stone_brick_stairs");
    }

    @Override
    public @NotNull LootBase blocksMossyStoneBrickWall() {
        return get("blocks/mossy_stone_brick_wall");
    }

    @Override
    public @NotNull LootBase blocksMossyStoneBricks() {
        return get("blocks/mossy_stone_bricks");
    }

    @Override
    public @NotNull LootBase blocksMud() {
        return get("blocks/mud");
    }

    @Override
    public @NotNull LootBase blocksMudBrickSlab() {
        return get("blocks/mud_brick_slab");
    }

    @Override
    public @NotNull LootBase blocksMudBrickStairs() {
        return get("blocks/mud_brick_stairs");
    }

    @Override
    public @NotNull LootBase blocksMudBrickWall() {
        return get("blocks/mud_brick_wall");
    }

    @Override
    public @NotNull LootBase blocksMudBricks() {
        return get("blocks/mud_bricks");
    }

    @Override
    public @NotNull LootBase blocksMuddyMangroveRoots() {
        return get("blocks/muddy_mangrove_roots");
    }

    @Override
    public @NotNull LootBase blocksMushroomStem() {
        return get("blocks/mushroom_stem");
    }

    @Override
    public @NotNull LootBase blocksMycelium() {
        return get("blocks/mycelium");
    }

    @Override
    public @NotNull LootBase blocksNetherBrickFence() {
        return get("blocks/nether_brick_fence");
    }

    @Override
    public @NotNull LootBase blocksNetherBrickSlab() {
        return get("blocks/nether_brick_slab");
    }

    @Override
    public @NotNull LootBase blocksNetherBrickStairs() {
        return get("blocks/nether_brick_stairs");
    }

    @Override
    public @NotNull LootBase blocksNetherBrickWall() {
        return get("blocks/nether_brick_wall");
    }

    @Override
    public @NotNull LootBase blocksNetherBricks() {
        return get("blocks/nether_bricks");
    }

    @Override
    public @NotNull LootBase blocksNetherGoldOre() {
        return get("blocks/nether_gold_ore");
    }

    @Override
    public @NotNull LootBase blocksNetherPortal() {
        return get("blocks/nether_portal");
    }

    @Override
    public @NotNull LootBase blocksNetherQuartzOre() {
        return get("blocks/nether_quartz_ore");
    }

    @Override
    public @NotNull LootBase blocksNetherSprouts() {
        return get("blocks/nether_sprouts");
    }

    @Override
    public @NotNull LootBase blocksNetherWart() {
        return get("blocks/nether_wart");
    }

    @Override
    public @NotNull LootBase blocksNetherWartBlock() {
        return get("blocks/nether_wart_block");
    }

    @Override
    public @NotNull LootBase blocksNetheriteBlock() {
        return get("blocks/netherite_block");
    }

    @Override
    public @NotNull LootBase blocksNetherrack() {
        return get("blocks/netherrack");
    }

    @Override
    public @NotNull LootBase blocksNoteBlock() {
        return get("blocks/note_block");
    }

    @Override
    public @NotNull LootBase blocksOakButton() {
        return get("blocks/oak_button");
    }

    @Override
    public @NotNull LootBase blocksOakDoor() {
        return get("blocks/oak_door");
    }

    @Override
    public @NotNull LootBase blocksOakFence() {
        return get("blocks/oak_fence");
    }

    @Override
    public @NotNull LootBase blocksOakFenceGate() {
        return get("blocks/oak_fence_gate");
    }

    @Override
    public @NotNull LootBase blocksOakHangingSign() {
        return get("blocks/oak_hanging_sign");
    }

    @Override
    public @NotNull LootBase blocksOakLeaves() {
        return get("blocks/oak_leaves");
    }

    @Override
    public @NotNull LootBase blocksOakLog() {
        return get("blocks/oak_log");
    }

    @Override
    public @NotNull LootBase blocksOakPlanks() {
        return get("blocks/oak_planks");
    }

    @Override
    public @NotNull LootBase blocksOakPressurePlate() {
        return get("blocks/oak_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksOakSapling() {
        return get("blocks/oak_sapling");
    }

    @Override
    public @NotNull LootBase blocksOakSign() {
        return get("blocks/oak_sign");
    }

    @Override
    public @NotNull LootBase blocksOakSlab() {
        return get("blocks/oak_slab");
    }

    @Override
    public @NotNull LootBase blocksOakStairs() {
        return get("blocks/oak_stairs");
    }

    @Override
    public @NotNull LootBase blocksOakTrapdoor() {
        return get("blocks/oak_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksOakWood() {
        return get("blocks/oak_wood");
    }

    @Override
    public @NotNull LootBase blocksObserver() {
        return get("blocks/observer");
    }

    @Override
    public @NotNull LootBase blocksObsidian() {
        return get("blocks/obsidian");
    }

    @Override
    public @NotNull LootBase blocksOchreFroglight() {
        return get("blocks/ochre_froglight");
    }

    @Override
    public @NotNull LootBase blocksOrangeBanner() {
        return get("blocks/orange_banner");
    }

    @Override
    public @NotNull LootBase blocksOrangeBed() {
        return get("blocks/orange_bed");
    }

    @Override
    public @NotNull LootBase blocksOrangeCandle() {
        return get("blocks/orange_candle");
    }

    @Override
    public @NotNull LootBase blocksOrangeCandleCake() {
        return get("blocks/orange_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksOrangeCarpet() {
        return get("blocks/orange_carpet");
    }

    @Override
    public @NotNull LootBase blocksOrangeConcrete() {
        return get("blocks/orange_concrete");
    }

    @Override
    public @NotNull LootBase blocksOrangeConcretePowder() {
        return get("blocks/orange_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksOrangeGlazedTerracotta() {
        return get("blocks/orange_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksOrangeShulkerBox() {
        return get("blocks/orange_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksOrangeStainedGlass() {
        return get("blocks/orange_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksOrangeStainedGlassPane() {
        return get("blocks/orange_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksOrangeTerracotta() {
        return get("blocks/orange_terracotta");
    }

    @Override
    public @NotNull LootBase blocksOrangeTulip() {
        return get("blocks/orange_tulip");
    }

    @Override
    public @NotNull LootBase blocksOrangeWool() {
        return get("blocks/orange_wool");
    }

    @Override
    public @NotNull LootBase blocksOxeyeDaisy() {
        return get("blocks/oxeye_daisy");
    }

    @Override
    public @NotNull LootBase blocksOxidizedChiseledCopper() {
        return get("blocks/oxidized_chiseled_copper");
    }

    @Override
    public @NotNull LootBase blocksOxidizedCopper() {
        return get("blocks/oxidized_copper");
    }

    @Override
    public @NotNull LootBase blocksOxidizedCopperBulb() {
        return get("blocks/oxidized_copper_bulb");
    }

    @Override
    public @NotNull LootBase blocksOxidizedCopperDoor() {
        return get("blocks/oxidized_copper_door");
    }

    @Override
    public @NotNull LootBase blocksOxidizedCopperGrate() {
        return get("blocks/oxidized_copper_grate");
    }

    @Override
    public @NotNull LootBase blocksOxidizedCopperTrapdoor() {
        return get("blocks/oxidized_copper_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksOxidizedCutCopper() {
        return get("blocks/oxidized_cut_copper");
    }

    @Override
    public @NotNull LootBase blocksOxidizedCutCopperSlab() {
        return get("blocks/oxidized_cut_copper_slab");
    }

    @Override
    public @NotNull LootBase blocksOxidizedCutCopperStairs() {
        return get("blocks/oxidized_cut_copper_stairs");
    }

    @Override
    public @NotNull LootBase blocksPackedIce() {
        return get("blocks/packed_ice");
    }

    @Override
    public @NotNull LootBase blocksPackedMud() {
        return get("blocks/packed_mud");
    }

    @Override
    public @NotNull LootBase blocksPearlescentFroglight() {
        return get("blocks/pearlescent_froglight");
    }

    @Override
    public @NotNull LootBase blocksPeony() {
        return get("blocks/peony");
    }

    @Override
    public @NotNull LootBase blocksPetrifiedOakSlab() {
        return get("blocks/petrified_oak_slab");
    }

    @Override
    public @NotNull LootBase blocksPiglinHead() {
        return get("blocks/piglin_head");
    }

    @Override
    public @NotNull LootBase blocksPinkBanner() {
        return get("blocks/pink_banner");
    }

    @Override
    public @NotNull LootBase blocksPinkBed() {
        return get("blocks/pink_bed");
    }

    @Override
    public @NotNull LootBase blocksPinkCandle() {
        return get("blocks/pink_candle");
    }

    @Override
    public @NotNull LootBase blocksPinkCandleCake() {
        return get("blocks/pink_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksPinkCarpet() {
        return get("blocks/pink_carpet");
    }

    @Override
    public @NotNull LootBase blocksPinkConcrete() {
        return get("blocks/pink_concrete");
    }

    @Override
    public @NotNull LootBase blocksPinkConcretePowder() {
        return get("blocks/pink_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksPinkGlazedTerracotta() {
        return get("blocks/pink_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksPinkPetals() {
        return get("blocks/pink_petals");
    }

    @Override
    public @NotNull LootBase blocksPinkShulkerBox() {
        return get("blocks/pink_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksPinkStainedGlass() {
        return get("blocks/pink_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksPinkStainedGlassPane() {
        return get("blocks/pink_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksPinkTerracotta() {
        return get("blocks/pink_terracotta");
    }

    @Override
    public @NotNull LootBase blocksPinkTulip() {
        return get("blocks/pink_tulip");
    }

    @Override
    public @NotNull LootBase blocksPinkWool() {
        return get("blocks/pink_wool");
    }

    @Override
    public @NotNull LootBase blocksPiston() {
        return get("blocks/piston");
    }

    @Override
    public @NotNull LootBase blocksPitcherCrop() {
        return get("blocks/pitcher_crop");
    }

    @Override
    public @NotNull LootBase blocksPitcherPlant() {
        return get("blocks/pitcher_plant");
    }

    @Override
    public @NotNull LootBase blocksPlayerHead() {
        return get("blocks/player_head");
    }

    @Override
    public @NotNull LootBase blocksPodzol() {
        return get("blocks/podzol");
    }

    @Override
    public @NotNull LootBase blocksPointedDripstone() {
        return get("blocks/pointed_dripstone");
    }

    @Override
    public @NotNull LootBase blocksPolishedAndesite() {
        return get("blocks/polished_andesite");
    }

    @Override
    public @NotNull LootBase blocksPolishedAndesiteSlab() {
        return get("blocks/polished_andesite_slab");
    }

    @Override
    public @NotNull LootBase blocksPolishedAndesiteStairs() {
        return get("blocks/polished_andesite_stairs");
    }

    @Override
    public @NotNull LootBase blocksPolishedBasalt() {
        return get("blocks/polished_basalt");
    }

    @Override
    public @NotNull LootBase blocksPolishedBlackstone() {
        return get("blocks/polished_blackstone");
    }

    @Override
    public @NotNull LootBase blocksPolishedBlackstoneBrickSlab() {
        return get("blocks/polished_blackstone_brick_slab");
    }

    @Override
    public @NotNull LootBase blocksPolishedBlackstoneBrickStairs() {
        return get("blocks/polished_blackstone_brick_stairs");
    }

    @Override
    public @NotNull LootBase blocksPolishedBlackstoneBrickWall() {
        return get("blocks/polished_blackstone_brick_wall");
    }

    @Override
    public @NotNull LootBase blocksPolishedBlackstoneBricks() {
        return get("blocks/polished_blackstone_bricks");
    }

    @Override
    public @NotNull LootBase blocksPolishedBlackstoneButton() {
        return get("blocks/polished_blackstone_button");
    }

    @Override
    public @NotNull LootBase blocksPolishedBlackstonePressurePlate() {
        return get("blocks/polished_blackstone_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksPolishedBlackstoneSlab() {
        return get("blocks/polished_blackstone_slab");
    }

    @Override
    public @NotNull LootBase blocksPolishedBlackstoneStairs() {
        return get("blocks/polished_blackstone_stairs");
    }

    @Override
    public @NotNull LootBase blocksPolishedBlackstoneWall() {
        return get("blocks/polished_blackstone_wall");
    }

    @Override
    public @NotNull LootBase blocksPolishedDeepslate() {
        return get("blocks/polished_deepslate");
    }

    @Override
    public @NotNull LootBase blocksPolishedDeepslateSlab() {
        return get("blocks/polished_deepslate_slab");
    }

    @Override
    public @NotNull LootBase blocksPolishedDeepslateStairs() {
        return get("blocks/polished_deepslate_stairs");
    }

    @Override
    public @NotNull LootBase blocksPolishedDeepslateWall() {
        return get("blocks/polished_deepslate_wall");
    }

    @Override
    public @NotNull LootBase blocksPolishedDiorite() {
        return get("blocks/polished_diorite");
    }

    @Override
    public @NotNull LootBase blocksPolishedDioriteSlab() {
        return get("blocks/polished_diorite_slab");
    }

    @Override
    public @NotNull LootBase blocksPolishedDioriteStairs() {
        return get("blocks/polished_diorite_stairs");
    }

    @Override
    public @NotNull LootBase blocksPolishedGranite() {
        return get("blocks/polished_granite");
    }

    @Override
    public @NotNull LootBase blocksPolishedGraniteSlab() {
        return get("blocks/polished_granite_slab");
    }

    @Override
    public @NotNull LootBase blocksPolishedGraniteStairs() {
        return get("blocks/polished_granite_stairs");
    }

    @Override
    public @NotNull LootBase blocksPolishedTuff() {
        return get("blocks/polished_tuff");
    }

    @Override
    public @NotNull LootBase blocksPolishedTuffSlab() {
        return get("blocks/polished_tuff_slab");
    }

    @Override
    public @NotNull LootBase blocksPolishedTuffStairs() {
        return get("blocks/polished_tuff_stairs");
    }

    @Override
    public @NotNull LootBase blocksPolishedTuffWall() {
        return get("blocks/polished_tuff_wall");
    }

    @Override
    public @NotNull LootBase blocksPoppy() {
        return get("blocks/poppy");
    }

    @Override
    public @NotNull LootBase blocksPotatoes() {
        return get("blocks/potatoes");
    }

    @Override
    public @NotNull LootBase blocksPottedAcaciaSapling() {
        return get("blocks/potted_acacia_sapling");
    }

    @Override
    public @NotNull LootBase blocksPottedAllium() {
        return get("blocks/potted_allium");
    }

    @Override
    public @NotNull LootBase blocksPottedAzaleaBush() {
        return get("blocks/potted_azalea_bush");
    }

    @Override
    public @NotNull LootBase blocksPottedAzureBluet() {
        return get("blocks/potted_azure_bluet");
    }

    @Override
    public @NotNull LootBase blocksPottedBamboo() {
        return get("blocks/potted_bamboo");
    }

    @Override
    public @NotNull LootBase blocksPottedBirchSapling() {
        return get("blocks/potted_birch_sapling");
    }

    @Override
    public @NotNull LootBase blocksPottedBlueOrchid() {
        return get("blocks/potted_blue_orchid");
    }

    @Override
    public @NotNull LootBase blocksPottedBrownMushroom() {
        return get("blocks/potted_brown_mushroom");
    }

    @Override
    public @NotNull LootBase blocksPottedCactus() {
        return get("blocks/potted_cactus");
    }

    @Override
    public @NotNull LootBase blocksPottedCherrySapling() {
        return get("blocks/potted_cherry_sapling");
    }

    @Override
    public @NotNull LootBase blocksPottedCornflower() {
        return get("blocks/potted_cornflower");
    }

    @Override
    public @NotNull LootBase blocksPottedCrimsonFungus() {
        return get("blocks/potted_crimson_fungus");
    }

    @Override
    public @NotNull LootBase blocksPottedCrimsonRoots() {
        return get("blocks/potted_crimson_roots");
    }

    @Override
    public @NotNull LootBase blocksPottedDandelion() {
        return get("blocks/potted_dandelion");
    }

    @Override
    public @NotNull LootBase blocksPottedDarkOakSapling() {
        return get("blocks/potted_dark_oak_sapling");
    }

    @Override
    public @NotNull LootBase blocksPottedDeadBush() {
        return get("blocks/potted_dead_bush");
    }

    @Override
    public @NotNull LootBase blocksPottedFern() {
        return get("blocks/potted_fern");
    }

    @Override
    public @NotNull LootBase blocksPottedFloweringAzaleaBush() {
        return get("blocks/potted_flowering_azalea_bush");
    }

    @Override
    public @NotNull LootBase blocksPottedJungleSapling() {
        return get("blocks/potted_jungle_sapling");
    }

    @Override
    public @NotNull LootBase blocksPottedLilyOfTheValley() {
        return get("blocks/potted_lily_of_the_valley");
    }

    @Override
    public @NotNull LootBase blocksPottedMangrovePropagule() {
        return get("blocks/potted_mangrove_propagule");
    }

    @Override
    public @NotNull LootBase blocksPottedOakSapling() {
        return get("blocks/potted_oak_sapling");
    }

    @Override
    public @NotNull LootBase blocksPottedOrangeTulip() {
        return get("blocks/potted_orange_tulip");
    }

    @Override
    public @NotNull LootBase blocksPottedOxeyeDaisy() {
        return get("blocks/potted_oxeye_daisy");
    }

    @Override
    public @NotNull LootBase blocksPottedPinkTulip() {
        return get("blocks/potted_pink_tulip");
    }

    @Override
    public @NotNull LootBase blocksPottedPoppy() {
        return get("blocks/potted_poppy");
    }

    @Override
    public @NotNull LootBase blocksPottedRedMushroom() {
        return get("blocks/potted_red_mushroom");
    }

    @Override
    public @NotNull LootBase blocksPottedRedTulip() {
        return get("blocks/potted_red_tulip");
    }

    @Override
    public @NotNull LootBase blocksPottedSpruceSapling() {
        return get("blocks/potted_spruce_sapling");
    }

    @Override
    public @NotNull LootBase blocksPottedTorchflower() {
        return get("blocks/potted_torchflower");
    }

    @Override
    public @NotNull LootBase blocksPottedWarpedFungus() {
        return get("blocks/potted_warped_fungus");
    }

    @Override
    public @NotNull LootBase blocksPottedWarpedRoots() {
        return get("blocks/potted_warped_roots");
    }

    @Override
    public @NotNull LootBase blocksPottedWhiteTulip() {
        return get("blocks/potted_white_tulip");
    }

    @Override
    public @NotNull LootBase blocksPottedWitherRose() {
        return get("blocks/potted_wither_rose");
    }

    @Override
    public @NotNull LootBase blocksPowderSnow() {
        return get("blocks/powder_snow");
    }

    @Override
    public @NotNull LootBase blocksPowderSnowCauldron() {
        return get("blocks/powder_snow_cauldron");
    }

    @Override
    public @NotNull LootBase blocksPoweredRail() {
        return get("blocks/powered_rail");
    }

    @Override
    public @NotNull LootBase blocksPrismarine() {
        return get("blocks/prismarine");
    }

    @Override
    public @NotNull LootBase blocksPrismarineBrickSlab() {
        return get("blocks/prismarine_brick_slab");
    }

    @Override
    public @NotNull LootBase blocksPrismarineBrickStairs() {
        return get("blocks/prismarine_brick_stairs");
    }

    @Override
    public @NotNull LootBase blocksPrismarineBricks() {
        return get("blocks/prismarine_bricks");
    }

    @Override
    public @NotNull LootBase blocksPrismarineSlab() {
        return get("blocks/prismarine_slab");
    }

    @Override
    public @NotNull LootBase blocksPrismarineStairs() {
        return get("blocks/prismarine_stairs");
    }

    @Override
    public @NotNull LootBase blocksPrismarineWall() {
        return get("blocks/prismarine_wall");
    }

    @Override
    public @NotNull LootBase blocksPumpkin() {
        return get("blocks/pumpkin");
    }

    @Override
    public @NotNull LootBase blocksPumpkinStem() {
        return get("blocks/pumpkin_stem");
    }

    @Override
    public @NotNull LootBase blocksPurpleBanner() {
        return get("blocks/purple_banner");
    }

    @Override
    public @NotNull LootBase blocksPurpleBed() {
        return get("blocks/purple_bed");
    }

    @Override
    public @NotNull LootBase blocksPurpleCandle() {
        return get("blocks/purple_candle");
    }

    @Override
    public @NotNull LootBase blocksPurpleCandleCake() {
        return get("blocks/purple_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksPurpleCarpet() {
        return get("blocks/purple_carpet");
    }

    @Override
    public @NotNull LootBase blocksPurpleConcrete() {
        return get("blocks/purple_concrete");
    }

    @Override
    public @NotNull LootBase blocksPurpleConcretePowder() {
        return get("blocks/purple_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksPurpleGlazedTerracotta() {
        return get("blocks/purple_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksPurpleShulkerBox() {
        return get("blocks/purple_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksPurpleStainedGlass() {
        return get("blocks/purple_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksPurpleStainedGlassPane() {
        return get("blocks/purple_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksPurpleTerracotta() {
        return get("blocks/purple_terracotta");
    }

    @Override
    public @NotNull LootBase blocksPurpleWool() {
        return get("blocks/purple_wool");
    }

    @Override
    public @NotNull LootBase blocksPurpurBlock() {
        return get("blocks/purpur_block");
    }

    @Override
    public @NotNull LootBase blocksPurpurPillar() {
        return get("blocks/purpur_pillar");
    }

    @Override
    public @NotNull LootBase blocksPurpurSlab() {
        return get("blocks/purpur_slab");
    }

    @Override
    public @NotNull LootBase blocksPurpurStairs() {
        return get("blocks/purpur_stairs");
    }

    @Override
    public @NotNull LootBase blocksQuartzBlock() {
        return get("blocks/quartz_block");
    }

    @Override
    public @NotNull LootBase blocksQuartzBricks() {
        return get("blocks/quartz_bricks");
    }

    @Override
    public @NotNull LootBase blocksQuartzPillar() {
        return get("blocks/quartz_pillar");
    }

    @Override
    public @NotNull LootBase blocksQuartzSlab() {
        return get("blocks/quartz_slab");
    }

    @Override
    public @NotNull LootBase blocksQuartzStairs() {
        return get("blocks/quartz_stairs");
    }

    @Override
    public @NotNull LootBase blocksRail() {
        return get("blocks/rail");
    }

    @Override
    public @NotNull LootBase blocksRawCopperBlock() {
        return get("blocks/raw_copper_block");
    }

    @Override
    public @NotNull LootBase blocksRawGoldBlock() {
        return get("blocks/raw_gold_block");
    }

    @Override
    public @NotNull LootBase blocksRawIronBlock() {
        return get("blocks/raw_iron_block");
    }

    @Override
    public @NotNull LootBase blocksRedBanner() {
        return get("blocks/red_banner");
    }

    @Override
    public @NotNull LootBase blocksRedBed() {
        return get("blocks/red_bed");
    }

    @Override
    public @NotNull LootBase blocksRedCandle() {
        return get("blocks/red_candle");
    }

    @Override
    public @NotNull LootBase blocksRedCandleCake() {
        return get("blocks/red_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksRedCarpet() {
        return get("blocks/red_carpet");
    }

    @Override
    public @NotNull LootBase blocksRedConcrete() {
        return get("blocks/red_concrete");
    }

    @Override
    public @NotNull LootBase blocksRedConcretePowder() {
        return get("blocks/red_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksRedGlazedTerracotta() {
        return get("blocks/red_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksRedMushroom() {
        return get("blocks/red_mushroom");
    }

    @Override
    public @NotNull LootBase blocksRedMushroomBlock() {
        return get("blocks/red_mushroom_block");
    }

    @Override
    public @NotNull LootBase blocksRedNetherBrickSlab() {
        return get("blocks/red_nether_brick_slab");
    }

    @Override
    public @NotNull LootBase blocksRedNetherBrickStairs() {
        return get("blocks/red_nether_brick_stairs");
    }

    @Override
    public @NotNull LootBase blocksRedNetherBrickWall() {
        return get("blocks/red_nether_brick_wall");
    }

    @Override
    public @NotNull LootBase blocksRedNetherBricks() {
        return get("blocks/red_nether_bricks");
    }

    @Override
    public @NotNull LootBase blocksRedSand() {
        return get("blocks/red_sand");
    }

    @Override
    public @NotNull LootBase blocksRedSandstone() {
        return get("blocks/red_sandstone");
    }

    @Override
    public @NotNull LootBase blocksRedSandstoneSlab() {
        return get("blocks/red_sandstone_slab");
    }

    @Override
    public @NotNull LootBase blocksRedSandstoneStairs() {
        return get("blocks/red_sandstone_stairs");
    }

    @Override
    public @NotNull LootBase blocksRedSandstoneWall() {
        return get("blocks/red_sandstone_wall");
    }

    @Override
    public @NotNull LootBase blocksRedShulkerBox() {
        return get("blocks/red_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksRedStainedGlass() {
        return get("blocks/red_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksRedStainedGlassPane() {
        return get("blocks/red_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksRedTerracotta() {
        return get("blocks/red_terracotta");
    }

    @Override
    public @NotNull LootBase blocksRedTulip() {
        return get("blocks/red_tulip");
    }

    @Override
    public @NotNull LootBase blocksRedWool() {
        return get("blocks/red_wool");
    }

    @Override
    public @NotNull LootBase blocksRedstoneBlock() {
        return get("blocks/redstone_block");
    }

    @Override
    public @NotNull LootBase blocksRedstoneLamp() {
        return get("blocks/redstone_lamp");
    }

    @Override
    public @NotNull LootBase blocksRedstoneOre() {
        return get("blocks/redstone_ore");
    }

    @Override
    public @NotNull LootBase blocksRedstoneTorch() {
        return get("blocks/redstone_torch");
    }

    @Override
    public @NotNull LootBase blocksRedstoneWire() {
        return get("blocks/redstone_wire");
    }

    @Override
    public @NotNull LootBase blocksReinforcedDeepslate() {
        return get("blocks/reinforced_deepslate");
    }

    @Override
    public @NotNull LootBase blocksRepeater() {
        return get("blocks/repeater");
    }

    @Override
    public @NotNull LootBase blocksRespawnAnchor() {
        return get("blocks/respawn_anchor");
    }

    @Override
    public @NotNull LootBase blocksRootedDirt() {
        return get("blocks/rooted_dirt");
    }

    @Override
    public @NotNull LootBase blocksRoseBush() {
        return get("blocks/rose_bush");
    }

    @Override
    public @NotNull LootBase blocksSand() {
        return get("blocks/sand");
    }

    @Override
    public @NotNull LootBase blocksSandstone() {
        return get("blocks/sandstone");
    }

    @Override
    public @NotNull LootBase blocksSandstoneSlab() {
        return get("blocks/sandstone_slab");
    }

    @Override
    public @NotNull LootBase blocksSandstoneStairs() {
        return get("blocks/sandstone_stairs");
    }

    @Override
    public @NotNull LootBase blocksSandstoneWall() {
        return get("blocks/sandstone_wall");
    }

    @Override
    public @NotNull LootBase blocksScaffolding() {
        return get("blocks/scaffolding");
    }

    @Override
    public @NotNull LootBase blocksSculk() {
        return get("blocks/sculk");
    }

    @Override
    public @NotNull LootBase blocksSculkCatalyst() {
        return get("blocks/sculk_catalyst");
    }

    @Override
    public @NotNull LootBase blocksSculkSensor() {
        return get("blocks/sculk_sensor");
    }

    @Override
    public @NotNull LootBase blocksSculkShrieker() {
        return get("blocks/sculk_shrieker");
    }

    @Override
    public @NotNull LootBase blocksSculkVein() {
        return get("blocks/sculk_vein");
    }

    @Override
    public @NotNull LootBase blocksSeaLantern() {
        return get("blocks/sea_lantern");
    }

    @Override
    public @NotNull LootBase blocksSeaPickle() {
        return get("blocks/sea_pickle");
    }

    @Override
    public @NotNull LootBase blocksSeagrass() {
        return get("blocks/seagrass");
    }

    @Override
    public @NotNull LootBase blocksShortGrass() {
        return get("blocks/short_grass");
    }

    @Override
    public @NotNull LootBase blocksShroomlight() {
        return get("blocks/shroomlight");
    }

    @Override
    public @NotNull LootBase blocksShulkerBox() {
        return get("blocks/shulker_box");
    }

    @Override
    public @NotNull LootBase blocksSkeletonSkull() {
        return get("blocks/skeleton_skull");
    }

    @Override
    public @NotNull LootBase blocksSlimeBlock() {
        return get("blocks/slime_block");
    }

    @Override
    public @NotNull LootBase blocksSmallAmethystBud() {
        return get("blocks/small_amethyst_bud");
    }

    @Override
    public @NotNull LootBase blocksSmallDripleaf() {
        return get("blocks/small_dripleaf");
    }

    @Override
    public @NotNull LootBase blocksSmithingTable() {
        return get("blocks/smithing_table");
    }

    @Override
    public @NotNull LootBase blocksSmoker() {
        return get("blocks/smoker");
    }

    @Override
    public @NotNull LootBase blocksSmoothBasalt() {
        return get("blocks/smooth_basalt");
    }

    @Override
    public @NotNull LootBase blocksSmoothQuartz() {
        return get("blocks/smooth_quartz");
    }

    @Override
    public @NotNull LootBase blocksSmoothQuartzSlab() {
        return get("blocks/smooth_quartz_slab");
    }

    @Override
    public @NotNull LootBase blocksSmoothQuartzStairs() {
        return get("blocks/smooth_quartz_stairs");
    }

    @Override
    public @NotNull LootBase blocksSmoothRedSandstone() {
        return get("blocks/smooth_red_sandstone");
    }

    @Override
    public @NotNull LootBase blocksSmoothRedSandstoneSlab() {
        return get("blocks/smooth_red_sandstone_slab");
    }

    @Override
    public @NotNull LootBase blocksSmoothRedSandstoneStairs() {
        return get("blocks/smooth_red_sandstone_stairs");
    }

    @Override
    public @NotNull LootBase blocksSmoothSandstone() {
        return get("blocks/smooth_sandstone");
    }

    @Override
    public @NotNull LootBase blocksSmoothSandstoneSlab() {
        return get("blocks/smooth_sandstone_slab");
    }

    @Override
    public @NotNull LootBase blocksSmoothSandstoneStairs() {
        return get("blocks/smooth_sandstone_stairs");
    }

    @Override
    public @NotNull LootBase blocksSmoothStone() {
        return get("blocks/smooth_stone");
    }

    @Override
    public @NotNull LootBase blocksSmoothStoneSlab() {
        return get("blocks/smooth_stone_slab");
    }

    @Override
    public @NotNull LootBase blocksSnifferEgg() {
        return get("blocks/sniffer_egg");
    }

    @Override
    public @NotNull LootBase blocksSnow() {
        return get("blocks/snow");
    }

    @Override
    public @NotNull LootBase blocksSnowBlock() {
        return get("blocks/snow_block");
    }

    @Override
    public @NotNull LootBase blocksSoulCampfire() {
        return get("blocks/soul_campfire");
    }

    @Override
    public @NotNull LootBase blocksSoulFire() {
        return get("blocks/soul_fire");
    }

    @Override
    public @NotNull LootBase blocksSoulLantern() {
        return get("blocks/soul_lantern");
    }

    @Override
    public @NotNull LootBase blocksSoulSand() {
        return get("blocks/soul_sand");
    }

    @Override
    public @NotNull LootBase blocksSoulSoil() {
        return get("blocks/soul_soil");
    }

    @Override
    public @NotNull LootBase blocksSoulTorch() {
        return get("blocks/soul_torch");
    }

    @Override
    public @NotNull LootBase blocksSpawner() {
        return get("blocks/spawner");
    }

    @Override
    public @NotNull LootBase blocksSponge() {
        return get("blocks/sponge");
    }

    @Override
    public @NotNull LootBase blocksSporeBlossom() {
        return get("blocks/spore_blossom");
    }

    @Override
    public @NotNull LootBase blocksSpruceButton() {
        return get("blocks/spruce_button");
    }

    @Override
    public @NotNull LootBase blocksSpruceDoor() {
        return get("blocks/spruce_door");
    }

    @Override
    public @NotNull LootBase blocksSpruceFence() {
        return get("blocks/spruce_fence");
    }

    @Override
    public @NotNull LootBase blocksSpruceFenceGate() {
        return get("blocks/spruce_fence_gate");
    }

    @Override
    public @NotNull LootBase blocksSpruceHangingSign() {
        return get("blocks/spruce_hanging_sign");
    }

    @Override
    public @NotNull LootBase blocksSpruceLeaves() {
        return get("blocks/spruce_leaves");
    }

    @Override
    public @NotNull LootBase blocksSpruceLog() {
        return get("blocks/spruce_log");
    }

    @Override
    public @NotNull LootBase blocksSprucePlanks() {
        return get("blocks/spruce_planks");
    }

    @Override
    public @NotNull LootBase blocksSprucePressurePlate() {
        return get("blocks/spruce_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksSpruceSapling() {
        return get("blocks/spruce_sapling");
    }

    @Override
    public @NotNull LootBase blocksSpruceSign() {
        return get("blocks/spruce_sign");
    }

    @Override
    public @NotNull LootBase blocksSpruceSlab() {
        return get("blocks/spruce_slab");
    }

    @Override
    public @NotNull LootBase blocksSpruceStairs() {
        return get("blocks/spruce_stairs");
    }

    @Override
    public @NotNull LootBase blocksSpruceTrapdoor() {
        return get("blocks/spruce_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksSpruceWood() {
        return get("blocks/spruce_wood");
    }

    @Override
    public @NotNull LootBase blocksStickyPiston() {
        return get("blocks/sticky_piston");
    }

    @Override
    public @NotNull LootBase blocksStone() {
        return get("blocks/stone");
    }

    @Override
    public @NotNull LootBase blocksStoneBrickSlab() {
        return get("blocks/stone_brick_slab");
    }

    @Override
    public @NotNull LootBase blocksStoneBrickStairs() {
        return get("blocks/stone_brick_stairs");
    }

    @Override
    public @NotNull LootBase blocksStoneBrickWall() {
        return get("blocks/stone_brick_wall");
    }

    @Override
    public @NotNull LootBase blocksStoneBricks() {
        return get("blocks/stone_bricks");
    }

    @Override
    public @NotNull LootBase blocksStoneButton() {
        return get("blocks/stone_button");
    }

    @Override
    public @NotNull LootBase blocksStonePressurePlate() {
        return get("blocks/stone_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksStoneSlab() {
        return get("blocks/stone_slab");
    }

    @Override
    public @NotNull LootBase blocksStoneStairs() {
        return get("blocks/stone_stairs");
    }

    @Override
    public @NotNull LootBase blocksStonecutter() {
        return get("blocks/stonecutter");
    }

    @Override
    public @NotNull LootBase blocksStrippedAcaciaLog() {
        return get("blocks/stripped_acacia_log");
    }

    @Override
    public @NotNull LootBase blocksStrippedAcaciaWood() {
        return get("blocks/stripped_acacia_wood");
    }

    @Override
    public @NotNull LootBase blocksStrippedBambooBlock() {
        return get("blocks/stripped_bamboo_block");
    }

    @Override
    public @NotNull LootBase blocksStrippedBirchLog() {
        return get("blocks/stripped_birch_log");
    }

    @Override
    public @NotNull LootBase blocksStrippedBirchWood() {
        return get("blocks/stripped_birch_wood");
    }

    @Override
    public @NotNull LootBase blocksStrippedCherryLog() {
        return get("blocks/stripped_cherry_log");
    }

    @Override
    public @NotNull LootBase blocksStrippedCherryWood() {
        return get("blocks/stripped_cherry_wood");
    }

    @Override
    public @NotNull LootBase blocksStrippedCrimsonHyphae() {
        return get("blocks/stripped_crimson_hyphae");
    }

    @Override
    public @NotNull LootBase blocksStrippedCrimsonStem() {
        return get("blocks/stripped_crimson_stem");
    }

    @Override
    public @NotNull LootBase blocksStrippedDarkOakLog() {
        return get("blocks/stripped_dark_oak_log");
    }

    @Override
    public @NotNull LootBase blocksStrippedDarkOakWood() {
        return get("blocks/stripped_dark_oak_wood");
    }

    @Override
    public @NotNull LootBase blocksStrippedJungleLog() {
        return get("blocks/stripped_jungle_log");
    }

    @Override
    public @NotNull LootBase blocksStrippedJungleWood() {
        return get("blocks/stripped_jungle_wood");
    }

    @Override
    public @NotNull LootBase blocksStrippedMangroveLog() {
        return get("blocks/stripped_mangrove_log");
    }

    @Override
    public @NotNull LootBase blocksStrippedMangroveWood() {
        return get("blocks/stripped_mangrove_wood");
    }

    @Override
    public @NotNull LootBase blocksStrippedOakLog() {
        return get("blocks/stripped_oak_log");
    }

    @Override
    public @NotNull LootBase blocksStrippedOakWood() {
        return get("blocks/stripped_oak_wood");
    }

    @Override
    public @NotNull LootBase blocksStrippedSpruceLog() {
        return get("blocks/stripped_spruce_log");
    }

    @Override
    public @NotNull LootBase blocksStrippedSpruceWood() {
        return get("blocks/stripped_spruce_wood");
    }

    @Override
    public @NotNull LootBase blocksStrippedWarpedHyphae() {
        return get("blocks/stripped_warped_hyphae");
    }

    @Override
    public @NotNull LootBase blocksStrippedWarpedStem() {
        return get("blocks/stripped_warped_stem");
    }

    @Override
    public @NotNull LootBase blocksSugarCane() {
        return get("blocks/sugar_cane");
    }

    @Override
    public @NotNull LootBase blocksSunflower() {
        return get("blocks/sunflower");
    }

    @Override
    public @NotNull LootBase blocksSuspiciousGravel() {
        return get("blocks/suspicious_gravel");
    }

    @Override
    public @NotNull LootBase blocksSuspiciousSand() {
        return get("blocks/suspicious_sand");
    }

    @Override
    public @NotNull LootBase blocksSweetBerryBush() {
        return get("blocks/sweet_berry_bush");
    }

    @Override
    public @NotNull LootBase blocksTallGrass() {
        return get("blocks/tall_grass");
    }

    @Override
    public @NotNull LootBase blocksTallSeagrass() {
        return get("blocks/tall_seagrass");
    }

    @Override
    public @NotNull LootBase blocksTarget() {
        return get("blocks/target");
    }

    @Override
    public @NotNull LootBase blocksTerracotta() {
        return get("blocks/terracotta");
    }

    @Override
    public @NotNull LootBase blocksTintedGlass() {
        return get("blocks/tinted_glass");
    }

    @Override
    public @NotNull LootBase blocksTnt() {
        return get("blocks/tnt");
    }

    @Override
    public @NotNull LootBase blocksTorch() {
        return get("blocks/torch");
    }

    @Override
    public @NotNull LootBase blocksTorchflower() {
        return get("blocks/torchflower");
    }

    @Override
    public @NotNull LootBase blocksTorchflowerCrop() {
        return get("blocks/torchflower_crop");
    }

    @Override
    public @NotNull LootBase blocksTrappedChest() {
        return get("blocks/trapped_chest");
    }

    @Override
    public @NotNull LootBase blocksTrialSpawner() {
        return get("blocks/trial_spawner");
    }

    @Override
    public @NotNull LootBase blocksTripwire() {
        return get("blocks/tripwire");
    }

    @Override
    public @NotNull LootBase blocksTripwireHook() {
        return get("blocks/tripwire_hook");
    }

    @Override
    public @NotNull LootBase blocksTubeCoral() {
        return get("blocks/tube_coral");
    }

    @Override
    public @NotNull LootBase blocksTubeCoralBlock() {
        return get("blocks/tube_coral_block");
    }

    @Override
    public @NotNull LootBase blocksTubeCoralFan() {
        return get("blocks/tube_coral_fan");
    }

    @Override
    public @NotNull LootBase blocksTuff() {
        return get("blocks/tuff");
    }

    @Override
    public @NotNull LootBase blocksTuffBrickSlab() {
        return get("blocks/tuff_brick_slab");
    }

    @Override
    public @NotNull LootBase blocksTuffBrickStairs() {
        return get("blocks/tuff_brick_stairs");
    }

    @Override
    public @NotNull LootBase blocksTuffBrickWall() {
        return get("blocks/tuff_brick_wall");
    }

    @Override
    public @NotNull LootBase blocksTuffBricks() {
        return get("blocks/tuff_bricks");
    }

    @Override
    public @NotNull LootBase blocksTuffSlab() {
        return get("blocks/tuff_slab");
    }

    @Override
    public @NotNull LootBase blocksTuffStairs() {
        return get("blocks/tuff_stairs");
    }

    @Override
    public @NotNull LootBase blocksTuffWall() {
        return get("blocks/tuff_wall");
    }

    @Override
    public @NotNull LootBase blocksTurtleEgg() {
        return get("blocks/turtle_egg");
    }

    @Override
    public @NotNull LootBase blocksTwistingVines() {
        return get("blocks/twisting_vines");
    }

    @Override
    public @NotNull LootBase blocksTwistingVinesPlant() {
        return get("blocks/twisting_vines_plant");
    }

    @Override
    public @NotNull LootBase blocksVault() {
        return get("blocks/vault");
    }

    @Override
    public @NotNull LootBase blocksVerdantFroglight() {
        return get("blocks/verdant_froglight");
    }

    @Override
    public @NotNull LootBase blocksVine() {
        return get("blocks/vine");
    }

    @Override
    public @NotNull LootBase blocksWarpedButton() {
        return get("blocks/warped_button");
    }

    @Override
    public @NotNull LootBase blocksWarpedDoor() {
        return get("blocks/warped_door");
    }

    @Override
    public @NotNull LootBase blocksWarpedFence() {
        return get("blocks/warped_fence");
    }

    @Override
    public @NotNull LootBase blocksWarpedFenceGate() {
        return get("blocks/warped_fence_gate");
    }

    @Override
    public @NotNull LootBase blocksWarpedFungus() {
        return get("blocks/warped_fungus");
    }

    @Override
    public @NotNull LootBase blocksWarpedHangingSign() {
        return get("blocks/warped_hanging_sign");
    }

    @Override
    public @NotNull LootBase blocksWarpedHyphae() {
        return get("blocks/warped_hyphae");
    }

    @Override
    public @NotNull LootBase blocksWarpedNylium() {
        return get("blocks/warped_nylium");
    }

    @Override
    public @NotNull LootBase blocksWarpedPlanks() {
        return get("blocks/warped_planks");
    }

    @Override
    public @NotNull LootBase blocksWarpedPressurePlate() {
        return get("blocks/warped_pressure_plate");
    }

    @Override
    public @NotNull LootBase blocksWarpedRoots() {
        return get("blocks/warped_roots");
    }

    @Override
    public @NotNull LootBase blocksWarpedSign() {
        return get("blocks/warped_sign");
    }

    @Override
    public @NotNull LootBase blocksWarpedSlab() {
        return get("blocks/warped_slab");
    }

    @Override
    public @NotNull LootBase blocksWarpedStairs() {
        return get("blocks/warped_stairs");
    }

    @Override
    public @NotNull LootBase blocksWarpedStem() {
        return get("blocks/warped_stem");
    }

    @Override
    public @NotNull LootBase blocksWarpedTrapdoor() {
        return get("blocks/warped_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksWarpedWartBlock() {
        return get("blocks/warped_wart_block");
    }

    @Override
    public @NotNull LootBase blocksWaterCauldron() {
        return get("blocks/water_cauldron");
    }

    @Override
    public @NotNull LootBase blocksWaxedChiseledCopper() {
        return get("blocks/waxed_chiseled_copper");
    }

    @Override
    public @NotNull LootBase blocksWaxedCopperBlock() {
        return get("blocks/waxed_copper_block");
    }

    @Override
    public @NotNull LootBase blocksWaxedCopperBulb() {
        return get("blocks/waxed_copper_bulb");
    }

    @Override
    public @NotNull LootBase blocksWaxedCopperDoor() {
        return get("blocks/waxed_copper_door");
    }

    @Override
    public @NotNull LootBase blocksWaxedCopperGrate() {
        return get("blocks/waxed_copper_grate");
    }

    @Override
    public @NotNull LootBase blocksWaxedCopperTrapdoor() {
        return get("blocks/waxed_copper_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksWaxedCutCopper() {
        return get("blocks/waxed_cut_copper");
    }

    @Override
    public @NotNull LootBase blocksWaxedCutCopperSlab() {
        return get("blocks/waxed_cut_copper_slab");
    }

    @Override
    public @NotNull LootBase blocksWaxedCutCopperStairs() {
        return get("blocks/waxed_cut_copper_stairs");
    }

    @Override
    public @NotNull LootBase blocksWaxedExposedChiseledCopper() {
        return get("blocks/waxed_exposed_chiseled_copper");
    }

    @Override
    public @NotNull LootBase blocksWaxedExposedCopper() {
        return get("blocks/waxed_exposed_copper");
    }

    @Override
    public @NotNull LootBase blocksWaxedExposedCopperBulb() {
        return get("blocks/waxed_exposed_copper_bulb");
    }

    @Override
    public @NotNull LootBase blocksWaxedExposedCopperDoor() {
        return get("blocks/waxed_exposed_copper_door");
    }

    @Override
    public @NotNull LootBase blocksWaxedExposedCopperGrate() {
        return get("blocks/waxed_exposed_copper_grate");
    }

    @Override
    public @NotNull LootBase blocksWaxedExposedCopperTrapdoor() {
        return get("blocks/waxed_exposed_copper_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksWaxedExposedCutCopper() {
        return get("blocks/waxed_exposed_cut_copper");
    }

    @Override
    public @NotNull LootBase blocksWaxedExposedCutCopperSlab() {
        return get("blocks/waxed_exposed_cut_copper_slab");
    }

    @Override
    public @NotNull LootBase blocksWaxedExposedCutCopperStairs() {
        return get("blocks/waxed_exposed_cut_copper_stairs");
    }

    @Override
    public @NotNull LootBase blocksWaxedOxidizedChiseledCopper() {
        return get("blocks/waxed_oxidized_chiseled_copper");
    }

    @Override
    public @NotNull LootBase blocksWaxedOxidizedCopper() {
        return get("blocks/waxed_oxidized_copper");
    }

    @Override
    public @NotNull LootBase blocksWaxedOxidizedCopperBulb() {
        return get("blocks/waxed_oxidized_copper_bulb");
    }

    @Override
    public @NotNull LootBase blocksWaxedOxidizedCopperDoor() {
        return get("blocks/waxed_oxidized_copper_door");
    }

    @Override
    public @NotNull LootBase blocksWaxedOxidizedCopperGrate() {
        return get("blocks/waxed_oxidized_copper_grate");
    }

    @Override
    public @NotNull LootBase blocksWaxedOxidizedCopperTrapdoor() {
        return get("blocks/waxed_oxidized_copper_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksWaxedOxidizedCutCopper() {
        return get("blocks/waxed_oxidized_cut_copper");
    }

    @Override
    public @NotNull LootBase blocksWaxedOxidizedCutCopperSlab() {
        return get("blocks/waxed_oxidized_cut_copper_slab");
    }

    @Override
    public @NotNull LootBase blocksWaxedOxidizedCutCopperStairs() {
        return get("blocks/waxed_oxidized_cut_copper_stairs");
    }

    @Override
    public @NotNull LootBase blocksWaxedWeatheredChiseledCopper() {
        return get("blocks/waxed_weathered_chiseled_copper");
    }

    @Override
    public @NotNull LootBase blocksWaxedWeatheredCopper() {
        return get("blocks/waxed_weathered_copper");
    }

    @Override
    public @NotNull LootBase blocksWaxedWeatheredCopperBulb() {
        return get("blocks/waxed_weathered_copper_bulb");
    }

    @Override
    public @NotNull LootBase blocksWaxedWeatheredCopperDoor() {
        return get("blocks/waxed_weathered_copper_door");
    }

    @Override
    public @NotNull LootBase blocksWaxedWeatheredCopperGrate() {
        return get("blocks/waxed_weathered_copper_grate");
    }

    @Override
    public @NotNull LootBase blocksWaxedWeatheredCopperTrapdoor() {
        return get("blocks/waxed_weathered_copper_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksWaxedWeatheredCutCopper() {
        return get("blocks/waxed_weathered_cut_copper");
    }

    @Override
    public @NotNull LootBase blocksWaxedWeatheredCutCopperSlab() {
        return get("blocks/waxed_weathered_cut_copper_slab");
    }

    @Override
    public @NotNull LootBase blocksWaxedWeatheredCutCopperStairs() {
        return get("blocks/waxed_weathered_cut_copper_stairs");
    }

    @Override
    public @NotNull LootBase blocksWeatheredChiseledCopper() {
        return get("blocks/weathered_chiseled_copper");
    }

    @Override
    public @NotNull LootBase blocksWeatheredCopper() {
        return get("blocks/weathered_copper");
    }

    @Override
    public @NotNull LootBase blocksWeatheredCopperBulb() {
        return get("blocks/weathered_copper_bulb");
    }

    @Override
    public @NotNull LootBase blocksWeatheredCopperDoor() {
        return get("blocks/weathered_copper_door");
    }

    @Override
    public @NotNull LootBase blocksWeatheredCopperGrate() {
        return get("blocks/weathered_copper_grate");
    }

    @Override
    public @NotNull LootBase blocksWeatheredCopperTrapdoor() {
        return get("blocks/weathered_copper_trapdoor");
    }

    @Override
    public @NotNull LootBase blocksWeatheredCutCopper() {
        return get("blocks/weathered_cut_copper");
    }

    @Override
    public @NotNull LootBase blocksWeatheredCutCopperSlab() {
        return get("blocks/weathered_cut_copper_slab");
    }

    @Override
    public @NotNull LootBase blocksWeatheredCutCopperStairs() {
        return get("blocks/weathered_cut_copper_stairs");
    }

    @Override
    public @NotNull LootBase blocksWeepingVines() {
        return get("blocks/weeping_vines");
    }

    @Override
    public @NotNull LootBase blocksWeepingVinesPlant() {
        return get("blocks/weeping_vines_plant");
    }

    @Override
    public @NotNull LootBase blocksWetSponge() {
        return get("blocks/wet_sponge");
    }

    @Override
    public @NotNull LootBase blocksWheat() {
        return get("blocks/wheat");
    }

    @Override
    public @NotNull LootBase blocksWhiteBanner() {
        return get("blocks/white_banner");
    }

    @Override
    public @NotNull LootBase blocksWhiteBed() {
        return get("blocks/white_bed");
    }

    @Override
    public @NotNull LootBase blocksWhiteCandle() {
        return get("blocks/white_candle");
    }

    @Override
    public @NotNull LootBase blocksWhiteCandleCake() {
        return get("blocks/white_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksWhiteCarpet() {
        return get("blocks/white_carpet");
    }

    @Override
    public @NotNull LootBase blocksWhiteConcrete() {
        return get("blocks/white_concrete");
    }

    @Override
    public @NotNull LootBase blocksWhiteConcretePowder() {
        return get("blocks/white_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksWhiteGlazedTerracotta() {
        return get("blocks/white_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksWhiteShulkerBox() {
        return get("blocks/white_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksWhiteStainedGlass() {
        return get("blocks/white_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksWhiteStainedGlassPane() {
        return get("blocks/white_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksWhiteTerracotta() {
        return get("blocks/white_terracotta");
    }

    @Override
    public @NotNull LootBase blocksWhiteTulip() {
        return get("blocks/white_tulip");
    }

    @Override
    public @NotNull LootBase blocksWhiteWool() {
        return get("blocks/white_wool");
    }

    @Override
    public @NotNull LootBase blocksWitherRose() {
        return get("blocks/wither_rose");
    }

    @Override
    public @NotNull LootBase blocksWitherSkeletonSkull() {
        return get("blocks/wither_skeleton_skull");
    }

    @Override
    public @NotNull LootBase blocksYellowBanner() {
        return get("blocks/yellow_banner");
    }

    @Override
    public @NotNull LootBase blocksYellowBed() {
        return get("blocks/yellow_bed");
    }

    @Override
    public @NotNull LootBase blocksYellowCandle() {
        return get("blocks/yellow_candle");
    }

    @Override
    public @NotNull LootBase blocksYellowCandleCake() {
        return get("blocks/yellow_candle_cake");
    }

    @Override
    public @NotNull LootBase blocksYellowCarpet() {
        return get("blocks/yellow_carpet");
    }

    @Override
    public @NotNull LootBase blocksYellowConcrete() {
        return get("blocks/yellow_concrete");
    }

    @Override
    public @NotNull LootBase blocksYellowConcretePowder() {
        return get("blocks/yellow_concrete_powder");
    }

    @Override
    public @NotNull LootBase blocksYellowGlazedTerracotta() {
        return get("blocks/yellow_glazed_terracotta");
    }

    @Override
    public @NotNull LootBase blocksYellowShulkerBox() {
        return get("blocks/yellow_shulker_box");
    }

    @Override
    public @NotNull LootBase blocksYellowStainedGlass() {
        return get("blocks/yellow_stained_glass");
    }

    @Override
    public @NotNull LootBase blocksYellowStainedGlassPane() {
        return get("blocks/yellow_stained_glass_pane");
    }

    @Override
    public @NotNull LootBase blocksYellowTerracotta() {
        return get("blocks/yellow_terracotta");
    }

    @Override
    public @NotNull LootBase blocksYellowWool() {
        return get("blocks/yellow_wool");
    }

    @Override
    public @NotNull LootBase blocksZombieHead() {
        return get("blocks/zombie_head");
    }

    @Override
    public @NotNull LootBase chestsAbandonedMineshaft() {
        return get("chests/abandoned_mineshaft");
    }

    @Override
    public @NotNull LootBase chestsAncientCity() {
        return get("chests/ancient_city");
    }

    @Override
    public @NotNull LootBase chestsAncientCityIceBox() {
        return get("chests/ancient_city_ice_box");
    }

    @Override
    public @NotNull LootBase chestsBastionBridge() {
        return get("chests/bastion_bridge");
    }

    @Override
    public @NotNull LootBase chestsBastionHoglinStable() {
        return get("chests/bastion_hoglin_stable");
    }

    @Override
    public @NotNull LootBase chestsBastionOther() {
        return get("chests/bastion_other");
    }

    @Override
    public @NotNull LootBase chestsBastionTreasure() {
        return get("chests/bastion_treasure");
    }

    @Override
    public @NotNull LootBase chestsBuriedTreasure() {
        return get("chests/buried_treasure");
    }

    @Override
    public @NotNull LootBase chestsDesertPyramid() {
        return get("chests/desert_pyramid");
    }

    @Override
    public @NotNull LootBase chestsEndCityTreasure() {
        return get("chests/end_city_treasure");
    }

    @Override
    public @NotNull LootBase chestsIglooChest() {
        return get("chests/igloo_chest");
    }

    @Override
    public @NotNull LootBase chestsJungleTemple() {
        return get("chests/jungle_temple");
    }

    @Override
    public @NotNull LootBase chestsJungleTempleDispenser() {
        return get("chests/jungle_temple_dispenser");
    }

    @Override
    public @NotNull LootBase chestsNetherBridge() {
        return get("chests/nether_bridge");
    }

    @Override
    public @NotNull LootBase chestsPillagerOutpost() {
        return get("chests/pillager_outpost");
    }

    @Override
    public @NotNull LootBase chestsRuinedPortal() {
        return get("chests/ruined_portal");
    }

    @Override
    public @NotNull LootBase chestsShipwreckMap() {
        return get("chests/shipwreck_map");
    }

    @Override
    public @NotNull LootBase chestsShipwreckSupply() {
        return get("chests/shipwreck_supply");
    }

    @Override
    public @NotNull LootBase chestsShipwreckTreasure() {
        return get("chests/shipwreck_treasure");
    }

    @Override
    public @NotNull LootBase chestsSimpleDungeon() {
        return get("chests/simple_dungeon");
    }

    @Override
    public @NotNull LootBase chestsSpawnBonusChest() {
        return get("chests/spawn_bonus_chest");
    }

    @Override
    public @NotNull LootBase chestsStrongholdCorridor() {
        return get("chests/stronghold_corridor");
    }

    @Override
    public @NotNull LootBase chestsStrongholdCrossing() {
        return get("chests/stronghold_crossing");
    }

    @Override
    public @NotNull LootBase chestsStrongholdLibrary() {
        return get("chests/stronghold_library");
    }

    @Override
    public @NotNull LootBase chestsTrialChambersCorridor() {
        return get("chests/trial_chambers/corridor");
    }

    @Override
    public @NotNull LootBase chestsTrialChambersEntrance() {
        return get("chests/trial_chambers/entrance");
    }

    @Override
    public @NotNull LootBase chestsTrialChambersIntersection() {
        return get("chests/trial_chambers/intersection");
    }

    @Override
    public @NotNull LootBase chestsTrialChambersIntersectionBarrel() {
        return get("chests/trial_chambers/intersection_barrel");
    }

    @Override
    public @NotNull LootBase chestsTrialChambersReward() {
        return get("chests/trial_chambers/reward");
    }

    @Override
    public @NotNull LootBase chestsTrialChambersRewardCommon() {
        return get("chests/trial_chambers/reward_common");
    }

    @Override
    public @NotNull LootBase chestsTrialChambersRewardOminous() {
        return get("chests/trial_chambers/reward_ominous");
    }

    @Override
    public @NotNull LootBase chestsTrialChambersRewardOminousCommon() {
        return get("chests/trial_chambers/reward_ominous_common");
    }

    @Override
    public @NotNull LootBase chestsTrialChambersRewardOminousRare() {
        return get("chests/trial_chambers/reward_ominous_rare");
    }

    @Override
    public @NotNull LootBase chestsTrialChambersRewardOminousUnique() {
        return get("chests/trial_chambers/reward_ominous_unique");
    }

    @Override
    public @NotNull LootBase chestsTrialChambersRewardRare() {
        return get("chests/trial_chambers/reward_rare");
    }

    @Override
    public @NotNull LootBase chestsTrialChambersRewardUnique() {
        return get("chests/trial_chambers/reward_unique");
    }

    @Override
    public @NotNull LootBase chestsTrialChambersSupply() {
        return get("chests/trial_chambers/supply");
    }

    @Override
    public @NotNull LootBase chestsUnderwaterRuinBig() {
        return get("chests/underwater_ruin_big");
    }

    @Override
    public @NotNull LootBase chestsUnderwaterRuinSmall() {
        return get("chests/underwater_ruin_small");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageArmorer() {
        return get("chests/village/village_armorer");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageButcher() {
        return get("chests/village/village_butcher");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageCartographer() {
        return get("chests/village/village_cartographer");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageDesertHouse() {
        return get("chests/village/village_desert_house");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageFisher() {
        return get("chests/village/village_fisher");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageFletcher() {
        return get("chests/village/village_fletcher");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageMason() {
        return get("chests/village/village_mason");
    }

    @Override
    public @NotNull LootBase chestsVillageVillagePlainsHouse() {
        return get("chests/village/village_plains_house");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageSavannaHouse() {
        return get("chests/village/village_savanna_house");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageShepherd() {
        return get("chests/village/village_shepherd");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageSnowyHouse() {
        return get("chests/village/village_snowy_house");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageTaigaHouse() {
        return get("chests/village/village_taiga_house");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageTannery() {
        return get("chests/village/village_tannery");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageTemple() {
        return get("chests/village/village_temple");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageToolsmith() {
        return get("chests/village/village_toolsmith");
    }

    @Override
    public @NotNull LootBase chestsVillageVillageWeaponsmith() {
        return get("chests/village/village_weaponsmith");
    }

    @Override
    public @NotNull LootBase chestsWoodlandMansion() {
        return get("chests/woodland_mansion");
    }

    @Override
    public @NotNull LootBase dispensersTrialChambersChamber() {
        return get("dispensers/trial_chambers/chamber");
    }

    @Override
    public @NotNull LootBase dispensersTrialChambersCorridor() {
        return get("dispensers/trial_chambers/corridor");
    }

    @Override
    public @NotNull LootBase dispensersTrialChambersWater() {
        return get("dispensers/trial_chambers/water");
    }

    @Override
    public @NotNull LootBase entitiesAllay() {
        return get("entities/allay");
    }

    @Override
    public @NotNull LootBase entitiesArmadillo() {
        return get("entities/armadillo");
    }

    @Override
    public @NotNull LootBase entitiesArmorStand() {
        return get("entities/armor_stand");
    }

    @Override
    public @NotNull LootBase entitiesAxolotl() {
        return get("entities/axolotl");
    }

    @Override
    public @NotNull LootBase entitiesBat() {
        return get("entities/bat");
    }

    @Override
    public @NotNull LootBase entitiesBee() {
        return get("entities/bee");
    }

    @Override
    public @NotNull LootBase entitiesBlaze() {
        return get("entities/blaze");
    }

    @Override
    public @NotNull LootBase entitiesBogged() {
        return get("entities/bogged");
    }

    @Override
    public @NotNull LootBase entitiesBreeze() {
        return get("entities/breeze");
    }

    @Override
    public @NotNull LootBase entitiesCamel() {
        return get("entities/camel");
    }

    @Override
    public @NotNull LootBase entitiesCat() {
        return get("entities/cat");
    }

    @Override
    public @NotNull LootBase entitiesCaveSpider() {
        return get("entities/cave_spider");
    }

    @Override
    public @NotNull LootBase entitiesChicken() {
        return get("entities/chicken");
    }

    @Override
    public @NotNull LootBase entitiesCod() {
        return get("entities/cod");
    }

    @Override
    public @NotNull LootBase entitiesCow() {
        return get("entities/cow");
    }

    @Override
    public @NotNull LootBase entitiesCreeper() {
        return get("entities/creeper");
    }

    @Override
    public @NotNull LootBase entitiesDolphin() {
        return get("entities/dolphin");
    }

    @Override
    public @NotNull LootBase entitiesDonkey() {
        return get("entities/donkey");
    }

    @Override
    public @NotNull LootBase entitiesDrowned() {
        return get("entities/drowned");
    }

    @Override
    public @NotNull LootBase entitiesElderGuardian() {
        return get("entities/elder_guardian");
    }

    @Override
    public @NotNull LootBase entitiesEnderDragon() {
        return get("entities/ender_dragon");
    }

    @Override
    public @NotNull LootBase entitiesEnderman() {
        return get("entities/enderman");
    }

    @Override
    public @NotNull LootBase entitiesEndermite() {
        return get("entities/endermite");
    }

    @Override
    public @NotNull LootBase entitiesEvoker() {
        return get("entities/evoker");
    }

    @Override
    public @NotNull LootBase entitiesFox() {
        return get("entities/fox");
    }

    @Override
    public @NotNull LootBase entitiesFrog() {
        return get("entities/frog");
    }

    @Override
    public @NotNull LootBase entitiesGhast() {
        return get("entities/ghast");
    }

    @Override
    public @NotNull LootBase entitiesGiant() {
        return get("entities/giant");
    }

    @Override
    public @NotNull LootBase entitiesGlowSquid() {
        return get("entities/glow_squid");
    }

    @Override
    public @NotNull LootBase entitiesGoat() {
        return get("entities/goat");
    }

    @Override
    public @NotNull LootBase entitiesGuardian() {
        return get("entities/guardian");
    }

    @Override
    public @NotNull LootBase entitiesHoglin() {
        return get("entities/hoglin");
    }

    @Override
    public @NotNull LootBase entitiesHorse() {
        return get("entities/horse");
    }

    @Override
    public @NotNull LootBase entitiesHusk() {
        return get("entities/husk");
    }

    @Override
    public @NotNull LootBase entitiesIllusioner() {
        return get("entities/illusioner");
    }

    @Override
    public @NotNull LootBase entitiesIronGolem() {
        return get("entities/iron_golem");
    }

    @Override
    public @NotNull LootBase entitiesLlama() {
        return get("entities/llama");
    }

    @Override
    public @NotNull LootBase entitiesMagmaCube() {
        return get("entities/magma_cube");
    }

    @Override
    public @NotNull LootBase entitiesMooshroom() {
        return get("entities/mooshroom");
    }

    @Override
    public @NotNull LootBase entitiesMule() {
        return get("entities/mule");
    }

    @Override
    public @NotNull LootBase entitiesOcelot() {
        return get("entities/ocelot");
    }

    @Override
    public @NotNull LootBase entitiesPanda() {
        return get("entities/panda");
    }

    @Override
    public @NotNull LootBase entitiesParrot() {
        return get("entities/parrot");
    }

    @Override
    public @NotNull LootBase entitiesPhantom() {
        return get("entities/phantom");
    }

    @Override
    public @NotNull LootBase entitiesPig() {
        return get("entities/pig");
    }

    @Override
    public @NotNull LootBase entitiesPiglin() {
        return get("entities/piglin");
    }

    @Override
    public @NotNull LootBase entitiesPiglinBrute() {
        return get("entities/piglin_brute");
    }

    @Override
    public @NotNull LootBase entitiesPillager() {
        return get("entities/pillager");
    }

    @Override
    public @NotNull LootBase entitiesPlayer() {
        return get("entities/player");
    }

    @Override
    public @NotNull LootBase entitiesPolarBear() {
        return get("entities/polar_bear");
    }

    @Override
    public @NotNull LootBase entitiesPufferfish() {
        return get("entities/pufferfish");
    }

    @Override
    public @NotNull LootBase entitiesRabbit() {
        return get("entities/rabbit");
    }

    @Override
    public @NotNull LootBase entitiesRavager() {
        return get("entities/ravager");
    }

    @Override
    public @NotNull LootBase entitiesSalmon() {
        return get("entities/salmon");
    }

    @Override
    public @NotNull LootBase entitiesSheep() {
        return get("entities/sheep");
    }

    @Override
    public @NotNull LootBase entitiesSheepBlack() {
        return get("entities/sheep/black");
    }

    @Override
    public @NotNull LootBase entitiesSheepBlue() {
        return get("entities/sheep/blue");
    }

    @Override
    public @NotNull LootBase entitiesSheepBrown() {
        return get("entities/sheep/brown");
    }

    @Override
    public @NotNull LootBase entitiesSheepCyan() {
        return get("entities/sheep/cyan");
    }

    @Override
    public @NotNull LootBase entitiesSheepGray() {
        return get("entities/sheep/gray");
    }

    @Override
    public @NotNull LootBase entitiesSheepGreen() {
        return get("entities/sheep/green");
    }

    @Override
    public @NotNull LootBase entitiesSheepLightBlue() {
        return get("entities/sheep/light_blue");
    }

    @Override
    public @NotNull LootBase entitiesSheepLightGray() {
        return get("entities/sheep/light_gray");
    }

    @Override
    public @NotNull LootBase entitiesSheepLime() {
        return get("entities/sheep/lime");
    }

    @Override
    public @NotNull LootBase entitiesSheepMagenta() {
        return get("entities/sheep/magenta");
    }

    @Override
    public @NotNull LootBase entitiesSheepOrange() {
        return get("entities/sheep/orange");
    }

    @Override
    public @NotNull LootBase entitiesSheepPink() {
        return get("entities/sheep/pink");
    }

    @Override
    public @NotNull LootBase entitiesSheepPurple() {
        return get("entities/sheep/purple");
    }

    @Override
    public @NotNull LootBase entitiesSheepRed() {
        return get("entities/sheep/red");
    }

    @Override
    public @NotNull LootBase entitiesSheepWhite() {
        return get("entities/sheep/white");
    }

    @Override
    public @NotNull LootBase entitiesSheepYellow() {
        return get("entities/sheep/yellow");
    }

    @Override
    public @NotNull LootBase entitiesShulker() {
        return get("entities/shulker");
    }

    @Override
    public @NotNull LootBase entitiesSilverfish() {
        return get("entities/silverfish");
    }

    @Override
    public @NotNull LootBase entitiesSkeleton() {
        return get("entities/skeleton");
    }

    @Override
    public @NotNull LootBase entitiesSkeletonHorse() {
        return get("entities/skeleton_horse");
    }

    @Override
    public @NotNull LootBase entitiesSlime() {
        return get("entities/slime");
    }

    @Override
    public @NotNull LootBase entitiesSniffer() {
        return get("entities/sniffer");
    }

    @Override
    public @NotNull LootBase entitiesSnowGolem() {
        return get("entities/snow_golem");
    }

    @Override
    public @NotNull LootBase entitiesSpider() {
        return get("entities/spider");
    }

    @Override
    public @NotNull LootBase entitiesSquid() {
        return get("entities/squid");
    }

    @Override
    public @NotNull LootBase entitiesStray() {
        return get("entities/stray");
    }

    @Override
    public @NotNull LootBase entitiesStrider() {
        return get("entities/strider");
    }

    @Override
    public @NotNull LootBase entitiesTadpole() {
        return get("entities/tadpole");
    }

    @Override
    public @NotNull LootBase entitiesTraderLlama() {
        return get("entities/trader_llama");
    }

    @Override
    public @NotNull LootBase entitiesTropicalFish() {
        return get("entities/tropical_fish");
    }

    @Override
    public @NotNull LootBase entitiesTurtle() {
        return get("entities/turtle");
    }

    @Override
    public @NotNull LootBase entitiesVex() {
        return get("entities/vex");
    }

    @Override
    public @NotNull LootBase entitiesVillager() {
        return get("entities/villager");
    }

    @Override
    public @NotNull LootBase entitiesVindicator() {
        return get("entities/vindicator");
    }

    @Override
    public @NotNull LootBase entitiesWanderingTrader() {
        return get("entities/wandering_trader");
    }

    @Override
    public @NotNull LootBase entitiesWarden() {
        return get("entities/warden");
    }

    @Override
    public @NotNull LootBase entitiesWitch() {
        return get("entities/witch");
    }

    @Override
    public @NotNull LootBase entitiesWither() {
        return get("entities/wither");
    }

    @Override
    public @NotNull LootBase entitiesWitherSkeleton() {
        return get("entities/wither_skeleton");
    }

    @Override
    public @NotNull LootBase entitiesWolf() {
        return get("entities/wolf");
    }

    @Override
    public @NotNull LootBase entitiesZoglin() {
        return get("entities/zoglin");
    }

    @Override
    public @NotNull LootBase entitiesZombie() {
        return get("entities/zombie");
    }

    @Override
    public @NotNull LootBase entitiesZombieHorse() {
        return get("entities/zombie_horse");
    }

    @Override
    public @NotNull LootBase entitiesZombieVillager() {
        return get("entities/zombie_villager");
    }

    @Override
    public @NotNull LootBase entitiesZombifiedPiglin() {
        return get("entities/zombified_piglin");
    }

    @Override
    public @NotNull LootBase equipmentTrialChamber() {
        return get("equipment/trial_chamber");
    }

    @Override
    public @NotNull LootBase equipmentTrialChamberMelee() {
        return get("equipment/trial_chamber_melee");
    }

    @Override
    public @NotNull LootBase equipmentTrialChamberRanged() {
        return get("equipment/trial_chamber_ranged");
    }

    @Override
    public @NotNull LootBase gameplayCatMorningGift() {
        return get("gameplay/cat_morning_gift");
    }

    @Override
    public @NotNull LootBase gameplayFishing() {
        return get("gameplay/fishing");
    }

    @Override
    public @NotNull LootBase gameplayFishingFish() {
        return get("gameplay/fishing/fish");
    }

    @Override
    public @NotNull LootBase gameplayFishingJunk() {
        return get("gameplay/fishing/junk");
    }

    @Override
    public @NotNull LootBase gameplayFishingTreasure() {
        return get("gameplay/fishing/treasure");
    }

    @Override
    public @NotNull LootBase gameplayHeroOfTheVillageArmorerGift() {
        return get("gameplay/hero_of_the_village/armorer_gift");
    }

    @Override
    public @NotNull LootBase gameplayHeroOfTheVillageButcherGift() {
        return get("gameplay/hero_of_the_village/butcher_gift");
    }

    @Override
    public @NotNull LootBase gameplayHeroOfTheVillageCartographerGift() {
        return get("gameplay/hero_of_the_village/cartographer_gift");
    }

    @Override
    public @NotNull LootBase gameplayHeroOfTheVillageClericGift() {
        return get("gameplay/hero_of_the_village/cleric_gift");
    }

    @Override
    public @NotNull LootBase gameplayHeroOfTheVillageFarmerGift() {
        return get("gameplay/hero_of_the_village/farmer_gift");
    }

    @Override
    public @NotNull LootBase gameplayHeroOfTheVillageFishermanGift() {
        return get("gameplay/hero_of_the_village/fisherman_gift");
    }

    @Override
    public @NotNull LootBase gameplayHeroOfTheVillageFletcherGift() {
        return get("gameplay/hero_of_the_village/fletcher_gift");
    }

    @Override
    public @NotNull LootBase gameplayHeroOfTheVillageLeatherworkerGift() {
        return get("gameplay/hero_of_the_village/leatherworker_gift");
    }

    @Override
    public @NotNull LootBase gameplayHeroOfTheVillageLibrarianGift() {
        return get("gameplay/hero_of_the_village/librarian_gift");
    }

    @Override
    public @NotNull LootBase gameplayHeroOfTheVillageMasonGift() {
        return get("gameplay/hero_of_the_village/mason_gift");
    }

    @Override
    public @NotNull LootBase gameplayHeroOfTheVillageShepherdGift() {
        return get("gameplay/hero_of_the_village/shepherd_gift");
    }

    @Override
    public @NotNull LootBase gameplayHeroOfTheVillageToolsmithGift() {
        return get("gameplay/hero_of_the_village/toolsmith_gift");
    }

    @Override
    public @NotNull LootBase gameplayHeroOfTheVillageWeaponsmithGift() {
        return get("gameplay/hero_of_the_village/weaponsmith_gift");
    }

    @Override
    public @NotNull LootBase gameplayPandaSneeze() {
        return get("gameplay/panda_sneeze");
    }

    @Override
    public @NotNull LootBase gameplayPiglinBartering() {
        return get("gameplay/piglin_bartering");
    }

    @Override
    public @NotNull LootBase gameplaySnifferDigging() {
        return get("gameplay/sniffer_digging");
    }

    @Override
    public @NotNull LootBase potsTrialChambersCorridor() {
        return get("pots/trial_chambers/corridor");
    }

    @Override
    public @NotNull LootBase shearingBogged() {
        return get("shearing/bogged");
    }

    @Override
    public @NotNull LootBase spawnersOminousTrialChamberConsumables() {
        return get("spawners/ominous/trial_chamber/consumables");
    }

    @Override
    public @NotNull LootBase spawnersOminousTrialChamberKey() {
        return get("spawners/ominous/trial_chamber/key");
    }

    @Override
    public @NotNull LootBase spawnersTrialChamberConsumables() {
        return get("spawners/trial_chamber/consumables");
    }

    @Override
    public @NotNull LootBase spawnersTrialChamberItemsToDropWhenOminous() {
        return get("spawners/trial_chamber/items_to_drop_when_ominous");
    }

    @Override
    public @NotNull LootBase spawnersTrialChamberKey() {
        return get("spawners/trial_chamber/key");
    }

    private @NotNull LootBase get(@NotNull String id) {
        return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null);
    }

}
