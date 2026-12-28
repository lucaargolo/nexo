package dev.lucaargolo.nexo.platform.minecraft.feature.loot;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.loot.LootBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.loot.MinecraftLoots;
import dev.lucaargolo.nexo.feature.loot.MinecraftLoot;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftLootsImpl implements MinecraftLoots {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftLootsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable LootBase archaeologyDesertPyramid() {
        return get("archaeology/desert_pyramid");
    }

    @Override
    public @Nullable LootBase archaeologyDesertWell() {
        return get("archaeology/desert_well");
    }

    @Override
    public @Nullable LootBase archaeologyOceanRuinCold() {
        return get("archaeology/ocean_ruin_cold");
    }

    @Override
    public @Nullable LootBase archaeologyOceanRuinWarm() {
        return get("archaeology/ocean_ruin_warm");
    }

    @Override
    public @Nullable LootBase archaeologyTrailRuinsCommon() {
        return get("archaeology/trail_ruins_common");
    }

    @Override
    public @Nullable LootBase archaeologyTrailRuinsRare() {
        return get("archaeology/trail_ruins_rare");
    }

    @Override
    public @Nullable LootBase blocksAcaciaButton() {
        return get("blocks/acacia_button");
    }

    @Override
    public @Nullable LootBase blocksAcaciaDoor() {
        return get("blocks/acacia_door");
    }

    @Override
    public @Nullable LootBase blocksAcaciaFence() {
        return get("blocks/acacia_fence");
    }

    @Override
    public @Nullable LootBase blocksAcaciaFenceGate() {
        return get("blocks/acacia_fence_gate");
    }

    @Override
    public @Nullable LootBase blocksAcaciaHangingSign() {
        return get("blocks/acacia_hanging_sign");
    }

    @Override
    public @Nullable LootBase blocksAcaciaLeaves() {
        return get("blocks/acacia_leaves");
    }

    @Override
    public @Nullable LootBase blocksAcaciaLog() {
        return get("blocks/acacia_log");
    }

    @Override
    public @Nullable LootBase blocksAcaciaPlanks() {
        return get("blocks/acacia_planks");
    }

    @Override
    public @Nullable LootBase blocksAcaciaPressurePlate() {
        return get("blocks/acacia_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksAcaciaSapling() {
        return get("blocks/acacia_sapling");
    }

    @Override
    public @Nullable LootBase blocksAcaciaSign() {
        return get("blocks/acacia_sign");
    }

    @Override
    public @Nullable LootBase blocksAcaciaSlab() {
        return get("blocks/acacia_slab");
    }

    @Override
    public @Nullable LootBase blocksAcaciaStairs() {
        return get("blocks/acacia_stairs");
    }

    @Override
    public @Nullable LootBase blocksAcaciaTrapdoor() {
        return get("blocks/acacia_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksAcaciaWood() {
        return get("blocks/acacia_wood");
    }

    @Override
    public @Nullable LootBase blocksActivatorRail() {
        return get("blocks/activator_rail");
    }

    @Override
    public @Nullable LootBase blocksAllium() {
        return get("blocks/allium");
    }

    @Override
    public @Nullable LootBase blocksAmethystBlock() {
        return get("blocks/amethyst_block");
    }

    @Override
    public @Nullable LootBase blocksAmethystCluster() {
        return get("blocks/amethyst_cluster");
    }

    @Override
    public @Nullable LootBase blocksAncientDebris() {
        return get("blocks/ancient_debris");
    }

    @Override
    public @Nullable LootBase blocksAndesite() {
        return get("blocks/andesite");
    }

    @Override
    public @Nullable LootBase blocksAndesiteSlab() {
        return get("blocks/andesite_slab");
    }

    @Override
    public @Nullable LootBase blocksAndesiteStairs() {
        return get("blocks/andesite_stairs");
    }

    @Override
    public @Nullable LootBase blocksAndesiteWall() {
        return get("blocks/andesite_wall");
    }

    @Override
    public @Nullable LootBase blocksAnvil() {
        return get("blocks/anvil");
    }

    @Override
    public @Nullable LootBase blocksAttachedMelonStem() {
        return get("blocks/attached_melon_stem");
    }

    @Override
    public @Nullable LootBase blocksAttachedPumpkinStem() {
        return get("blocks/attached_pumpkin_stem");
    }

    @Override
    public @Nullable LootBase blocksAzalea() {
        return get("blocks/azalea");
    }

    @Override
    public @Nullable LootBase blocksAzaleaLeaves() {
        return get("blocks/azalea_leaves");
    }

    @Override
    public @Nullable LootBase blocksAzureBluet() {
        return get("blocks/azure_bluet");
    }

    @Override
    public @Nullable LootBase blocksBamboo() {
        return get("blocks/bamboo");
    }

    @Override
    public @Nullable LootBase blocksBambooBlock() {
        return get("blocks/bamboo_block");
    }

    @Override
    public @Nullable LootBase blocksBambooButton() {
        return get("blocks/bamboo_button");
    }

    @Override
    public @Nullable LootBase blocksBambooDoor() {
        return get("blocks/bamboo_door");
    }

    @Override
    public @Nullable LootBase blocksBambooFence() {
        return get("blocks/bamboo_fence");
    }

    @Override
    public @Nullable LootBase blocksBambooFenceGate() {
        return get("blocks/bamboo_fence_gate");
    }

    @Override
    public @Nullable LootBase blocksBambooHangingSign() {
        return get("blocks/bamboo_hanging_sign");
    }

    @Override
    public @Nullable LootBase blocksBambooMosaic() {
        return get("blocks/bamboo_mosaic");
    }

    @Override
    public @Nullable LootBase blocksBambooMosaicSlab() {
        return get("blocks/bamboo_mosaic_slab");
    }

    @Override
    public @Nullable LootBase blocksBambooMosaicStairs() {
        return get("blocks/bamboo_mosaic_stairs");
    }

    @Override
    public @Nullable LootBase blocksBambooPlanks() {
        return get("blocks/bamboo_planks");
    }

    @Override
    public @Nullable LootBase blocksBambooPressurePlate() {
        return get("blocks/bamboo_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksBambooSapling() {
        return get("blocks/bamboo_sapling");
    }

    @Override
    public @Nullable LootBase blocksBambooSign() {
        return get("blocks/bamboo_sign");
    }

    @Override
    public @Nullable LootBase blocksBambooSlab() {
        return get("blocks/bamboo_slab");
    }

    @Override
    public @Nullable LootBase blocksBambooStairs() {
        return get("blocks/bamboo_stairs");
    }

    @Override
    public @Nullable LootBase blocksBambooTrapdoor() {
        return get("blocks/bamboo_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksBarrel() {
        return get("blocks/barrel");
    }

    @Override
    public @Nullable LootBase blocksBasalt() {
        return get("blocks/basalt");
    }

    @Override
    public @Nullable LootBase blocksBeacon() {
        return get("blocks/beacon");
    }

    @Override
    public @Nullable LootBase blocksBeeNest() {
        return get("blocks/bee_nest");
    }

    @Override
    public @Nullable LootBase blocksBeehive() {
        return get("blocks/beehive");
    }

    @Override
    public @Nullable LootBase blocksBeetroots() {
        return get("blocks/beetroots");
    }

    @Override
    public @Nullable LootBase blocksBell() {
        return get("blocks/bell");
    }

    @Override
    public @Nullable LootBase blocksBigDripleaf() {
        return get("blocks/big_dripleaf");
    }

    @Override
    public @Nullable LootBase blocksBigDripleafStem() {
        return get("blocks/big_dripleaf_stem");
    }

    @Override
    public @Nullable LootBase blocksBirchButton() {
        return get("blocks/birch_button");
    }

    @Override
    public @Nullable LootBase blocksBirchDoor() {
        return get("blocks/birch_door");
    }

    @Override
    public @Nullable LootBase blocksBirchFence() {
        return get("blocks/birch_fence");
    }

    @Override
    public @Nullable LootBase blocksBirchFenceGate() {
        return get("blocks/birch_fence_gate");
    }

    @Override
    public @Nullable LootBase blocksBirchHangingSign() {
        return get("blocks/birch_hanging_sign");
    }

    @Override
    public @Nullable LootBase blocksBirchLeaves() {
        return get("blocks/birch_leaves");
    }

    @Override
    public @Nullable LootBase blocksBirchLog() {
        return get("blocks/birch_log");
    }

    @Override
    public @Nullable LootBase blocksBirchPlanks() {
        return get("blocks/birch_planks");
    }

    @Override
    public @Nullable LootBase blocksBirchPressurePlate() {
        return get("blocks/birch_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksBirchSapling() {
        return get("blocks/birch_sapling");
    }

    @Override
    public @Nullable LootBase blocksBirchSign() {
        return get("blocks/birch_sign");
    }

    @Override
    public @Nullable LootBase blocksBirchSlab() {
        return get("blocks/birch_slab");
    }

    @Override
    public @Nullable LootBase blocksBirchStairs() {
        return get("blocks/birch_stairs");
    }

    @Override
    public @Nullable LootBase blocksBirchTrapdoor() {
        return get("blocks/birch_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksBirchWood() {
        return get("blocks/birch_wood");
    }

    @Override
    public @Nullable LootBase blocksBlackBanner() {
        return get("blocks/black_banner");
    }

    @Override
    public @Nullable LootBase blocksBlackBed() {
        return get("blocks/black_bed");
    }

    @Override
    public @Nullable LootBase blocksBlackCandle() {
        return get("blocks/black_candle");
    }

    @Override
    public @Nullable LootBase blocksBlackCandleCake() {
        return get("blocks/black_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksBlackCarpet() {
        return get("blocks/black_carpet");
    }

    @Override
    public @Nullable LootBase blocksBlackConcrete() {
        return get("blocks/black_concrete");
    }

    @Override
    public @Nullable LootBase blocksBlackConcretePowder() {
        return get("blocks/black_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksBlackGlazedTerracotta() {
        return get("blocks/black_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksBlackShulkerBox() {
        return get("blocks/black_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksBlackStainedGlass() {
        return get("blocks/black_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksBlackStainedGlassPane() {
        return get("blocks/black_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksBlackTerracotta() {
        return get("blocks/black_terracotta");
    }

    @Override
    public @Nullable LootBase blocksBlackWool() {
        return get("blocks/black_wool");
    }

    @Override
    public @Nullable LootBase blocksBlackstone() {
        return get("blocks/blackstone");
    }

    @Override
    public @Nullable LootBase blocksBlackstoneSlab() {
        return get("blocks/blackstone_slab");
    }

    @Override
    public @Nullable LootBase blocksBlackstoneStairs() {
        return get("blocks/blackstone_stairs");
    }

    @Override
    public @Nullable LootBase blocksBlackstoneWall() {
        return get("blocks/blackstone_wall");
    }

    @Override
    public @Nullable LootBase blocksBlastFurnace() {
        return get("blocks/blast_furnace");
    }

    @Override
    public @Nullable LootBase blocksBlueBanner() {
        return get("blocks/blue_banner");
    }

    @Override
    public @Nullable LootBase blocksBlueBed() {
        return get("blocks/blue_bed");
    }

    @Override
    public @Nullable LootBase blocksBlueCandle() {
        return get("blocks/blue_candle");
    }

    @Override
    public @Nullable LootBase blocksBlueCandleCake() {
        return get("blocks/blue_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksBlueCarpet() {
        return get("blocks/blue_carpet");
    }

    @Override
    public @Nullable LootBase blocksBlueConcrete() {
        return get("blocks/blue_concrete");
    }

    @Override
    public @Nullable LootBase blocksBlueConcretePowder() {
        return get("blocks/blue_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksBlueGlazedTerracotta() {
        return get("blocks/blue_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksBlueIce() {
        return get("blocks/blue_ice");
    }

    @Override
    public @Nullable LootBase blocksBlueOrchid() {
        return get("blocks/blue_orchid");
    }

    @Override
    public @Nullable LootBase blocksBlueShulkerBox() {
        return get("blocks/blue_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksBlueStainedGlass() {
        return get("blocks/blue_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksBlueStainedGlassPane() {
        return get("blocks/blue_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksBlueTerracotta() {
        return get("blocks/blue_terracotta");
    }

    @Override
    public @Nullable LootBase blocksBlueWool() {
        return get("blocks/blue_wool");
    }

    @Override
    public @Nullable LootBase blocksBoneBlock() {
        return get("blocks/bone_block");
    }

    @Override
    public @Nullable LootBase blocksBookshelf() {
        return get("blocks/bookshelf");
    }

    @Override
    public @Nullable LootBase blocksBrainCoral() {
        return get("blocks/brain_coral");
    }

    @Override
    public @Nullable LootBase blocksBrainCoralBlock() {
        return get("blocks/brain_coral_block");
    }

    @Override
    public @Nullable LootBase blocksBrainCoralFan() {
        return get("blocks/brain_coral_fan");
    }

    @Override
    public @Nullable LootBase blocksBrewingStand() {
        return get("blocks/brewing_stand");
    }

    @Override
    public @Nullable LootBase blocksBrickSlab() {
        return get("blocks/brick_slab");
    }

    @Override
    public @Nullable LootBase blocksBrickStairs() {
        return get("blocks/brick_stairs");
    }

    @Override
    public @Nullable LootBase blocksBrickWall() {
        return get("blocks/brick_wall");
    }

    @Override
    public @Nullable LootBase blocksBricks() {
        return get("blocks/bricks");
    }

    @Override
    public @Nullable LootBase blocksBrownBanner() {
        return get("blocks/brown_banner");
    }

    @Override
    public @Nullable LootBase blocksBrownBed() {
        return get("blocks/brown_bed");
    }

    @Override
    public @Nullable LootBase blocksBrownCandle() {
        return get("blocks/brown_candle");
    }

    @Override
    public @Nullable LootBase blocksBrownCandleCake() {
        return get("blocks/brown_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksBrownCarpet() {
        return get("blocks/brown_carpet");
    }

    @Override
    public @Nullable LootBase blocksBrownConcrete() {
        return get("blocks/brown_concrete");
    }

    @Override
    public @Nullable LootBase blocksBrownConcretePowder() {
        return get("blocks/brown_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksBrownGlazedTerracotta() {
        return get("blocks/brown_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksBrownMushroom() {
        return get("blocks/brown_mushroom");
    }

    @Override
    public @Nullable LootBase blocksBrownMushroomBlock() {
        return get("blocks/brown_mushroom_block");
    }

    @Override
    public @Nullable LootBase blocksBrownShulkerBox() {
        return get("blocks/brown_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksBrownStainedGlass() {
        return get("blocks/brown_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksBrownStainedGlassPane() {
        return get("blocks/brown_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksBrownTerracotta() {
        return get("blocks/brown_terracotta");
    }

    @Override
    public @Nullable LootBase blocksBrownWool() {
        return get("blocks/brown_wool");
    }

    @Override
    public @Nullable LootBase blocksBubbleCoral() {
        return get("blocks/bubble_coral");
    }

    @Override
    public @Nullable LootBase blocksBubbleCoralBlock() {
        return get("blocks/bubble_coral_block");
    }

    @Override
    public @Nullable LootBase blocksBubbleCoralFan() {
        return get("blocks/bubble_coral_fan");
    }

    @Override
    public @Nullable LootBase blocksBuddingAmethyst() {
        return get("blocks/budding_amethyst");
    }

    @Override
    public @Nullable LootBase blocksCactus() {
        return get("blocks/cactus");
    }

    @Override
    public @Nullable LootBase blocksCake() {
        return get("blocks/cake");
    }

    @Override
    public @Nullable LootBase blocksCalcite() {
        return get("blocks/calcite");
    }

    @Override
    public @Nullable LootBase blocksCalibratedSculkSensor() {
        return get("blocks/calibrated_sculk_sensor");
    }

    @Override
    public @Nullable LootBase blocksCampfire() {
        return get("blocks/campfire");
    }

    @Override
    public @Nullable LootBase blocksCandle() {
        return get("blocks/candle");
    }

    @Override
    public @Nullable LootBase blocksCandleCake() {
        return get("blocks/candle_cake");
    }

    @Override
    public @Nullable LootBase blocksCarrots() {
        return get("blocks/carrots");
    }

    @Override
    public @Nullable LootBase blocksCartographyTable() {
        return get("blocks/cartography_table");
    }

    @Override
    public @Nullable LootBase blocksCarvedPumpkin() {
        return get("blocks/carved_pumpkin");
    }

    @Override
    public @Nullable LootBase blocksCauldron() {
        return get("blocks/cauldron");
    }

    @Override
    public @Nullable LootBase blocksCaveVines() {
        return get("blocks/cave_vines");
    }

    @Override
    public @Nullable LootBase blocksCaveVinesPlant() {
        return get("blocks/cave_vines_plant");
    }

    @Override
    public @Nullable LootBase blocksChain() {
        return get("blocks/chain");
    }

    @Override
    public @Nullable LootBase blocksCherryButton() {
        return get("blocks/cherry_button");
    }

    @Override
    public @Nullable LootBase blocksCherryDoor() {
        return get("blocks/cherry_door");
    }

    @Override
    public @Nullable LootBase blocksCherryFence() {
        return get("blocks/cherry_fence");
    }

    @Override
    public @Nullable LootBase blocksCherryFenceGate() {
        return get("blocks/cherry_fence_gate");
    }

    @Override
    public @Nullable LootBase blocksCherryHangingSign() {
        return get("blocks/cherry_hanging_sign");
    }

    @Override
    public @Nullable LootBase blocksCherryLeaves() {
        return get("blocks/cherry_leaves");
    }

    @Override
    public @Nullable LootBase blocksCherryLog() {
        return get("blocks/cherry_log");
    }

    @Override
    public @Nullable LootBase blocksCherryPlanks() {
        return get("blocks/cherry_planks");
    }

    @Override
    public @Nullable LootBase blocksCherryPressurePlate() {
        return get("blocks/cherry_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksCherrySapling() {
        return get("blocks/cherry_sapling");
    }

    @Override
    public @Nullable LootBase blocksCherrySign() {
        return get("blocks/cherry_sign");
    }

    @Override
    public @Nullable LootBase blocksCherrySlab() {
        return get("blocks/cherry_slab");
    }

    @Override
    public @Nullable LootBase blocksCherryStairs() {
        return get("blocks/cherry_stairs");
    }

    @Override
    public @Nullable LootBase blocksCherryTrapdoor() {
        return get("blocks/cherry_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksCherryWood() {
        return get("blocks/cherry_wood");
    }

    @Override
    public @Nullable LootBase blocksChest() {
        return get("blocks/chest");
    }

    @Override
    public @Nullable LootBase blocksChippedAnvil() {
        return get("blocks/chipped_anvil");
    }

    @Override
    public @Nullable LootBase blocksChiseledBookshelf() {
        return get("blocks/chiseled_bookshelf");
    }

    @Override
    public @Nullable LootBase blocksChiseledCopper() {
        return get("blocks/chiseled_copper");
    }

    @Override
    public @Nullable LootBase blocksChiseledDeepslate() {
        return get("blocks/chiseled_deepslate");
    }

    @Override
    public @Nullable LootBase blocksChiseledNetherBricks() {
        return get("blocks/chiseled_nether_bricks");
    }

    @Override
    public @Nullable LootBase blocksChiseledPolishedBlackstone() {
        return get("blocks/chiseled_polished_blackstone");
    }

    @Override
    public @Nullable LootBase blocksChiseledQuartzBlock() {
        return get("blocks/chiseled_quartz_block");
    }

    @Override
    public @Nullable LootBase blocksChiseledRedSandstone() {
        return get("blocks/chiseled_red_sandstone");
    }

    @Override
    public @Nullable LootBase blocksChiseledSandstone() {
        return get("blocks/chiseled_sandstone");
    }

    @Override
    public @Nullable LootBase blocksChiseledStoneBricks() {
        return get("blocks/chiseled_stone_bricks");
    }

    @Override
    public @Nullable LootBase blocksChiseledTuff() {
        return get("blocks/chiseled_tuff");
    }

    @Override
    public @Nullable LootBase blocksChiseledTuffBricks() {
        return get("blocks/chiseled_tuff_bricks");
    }

    @Override
    public @Nullable LootBase blocksChorusFlower() {
        return get("blocks/chorus_flower");
    }

    @Override
    public @Nullable LootBase blocksChorusPlant() {
        return get("blocks/chorus_plant");
    }

    @Override
    public @Nullable LootBase blocksClay() {
        return get("blocks/clay");
    }

    @Override
    public @Nullable LootBase blocksCoalBlock() {
        return get("blocks/coal_block");
    }

    @Override
    public @Nullable LootBase blocksCoalOre() {
        return get("blocks/coal_ore");
    }

    @Override
    public @Nullable LootBase blocksCoarseDirt() {
        return get("blocks/coarse_dirt");
    }

    @Override
    public @Nullable LootBase blocksCobbledDeepslate() {
        return get("blocks/cobbled_deepslate");
    }

    @Override
    public @Nullable LootBase blocksCobbledDeepslateSlab() {
        return get("blocks/cobbled_deepslate_slab");
    }

    @Override
    public @Nullable LootBase blocksCobbledDeepslateStairs() {
        return get("blocks/cobbled_deepslate_stairs");
    }

    @Override
    public @Nullable LootBase blocksCobbledDeepslateWall() {
        return get("blocks/cobbled_deepslate_wall");
    }

    @Override
    public @Nullable LootBase blocksCobblestone() {
        return get("blocks/cobblestone");
    }

    @Override
    public @Nullable LootBase blocksCobblestoneSlab() {
        return get("blocks/cobblestone_slab");
    }

    @Override
    public @Nullable LootBase blocksCobblestoneStairs() {
        return get("blocks/cobblestone_stairs");
    }

    @Override
    public @Nullable LootBase blocksCobblestoneWall() {
        return get("blocks/cobblestone_wall");
    }

    @Override
    public @Nullable LootBase blocksCobweb() {
        return get("blocks/cobweb");
    }

    @Override
    public @Nullable LootBase blocksCocoa() {
        return get("blocks/cocoa");
    }

    @Override
    public @Nullable LootBase blocksComparator() {
        return get("blocks/comparator");
    }

    @Override
    public @Nullable LootBase blocksComposter() {
        return get("blocks/composter");
    }

    @Override
    public @Nullable LootBase blocksConduit() {
        return get("blocks/conduit");
    }

    @Override
    public @Nullable LootBase blocksCopperBlock() {
        return get("blocks/copper_block");
    }

    @Override
    public @Nullable LootBase blocksCopperBulb() {
        return get("blocks/copper_bulb");
    }

    @Override
    public @Nullable LootBase blocksCopperDoor() {
        return get("blocks/copper_door");
    }

    @Override
    public @Nullable LootBase blocksCopperGrate() {
        return get("blocks/copper_grate");
    }

    @Override
    public @Nullable LootBase blocksCopperOre() {
        return get("blocks/copper_ore");
    }

    @Override
    public @Nullable LootBase blocksCopperTrapdoor() {
        return get("blocks/copper_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksCornflower() {
        return get("blocks/cornflower");
    }

    @Override
    public @Nullable LootBase blocksCrackedDeepslateBricks() {
        return get("blocks/cracked_deepslate_bricks");
    }

    @Override
    public @Nullable LootBase blocksCrackedDeepslateTiles() {
        return get("blocks/cracked_deepslate_tiles");
    }

    @Override
    public @Nullable LootBase blocksCrackedNetherBricks() {
        return get("blocks/cracked_nether_bricks");
    }

    @Override
    public @Nullable LootBase blocksCrackedPolishedBlackstoneBricks() {
        return get("blocks/cracked_polished_blackstone_bricks");
    }

    @Override
    public @Nullable LootBase blocksCrackedStoneBricks() {
        return get("blocks/cracked_stone_bricks");
    }

    @Override
    public @Nullable LootBase blocksCrafter() {
        return get("blocks/crafter");
    }

    @Override
    public @Nullable LootBase blocksCraftingTable() {
        return get("blocks/crafting_table");
    }

    @Override
    public @Nullable LootBase blocksCreeperHead() {
        return get("blocks/creeper_head");
    }

    @Override
    public @Nullable LootBase blocksCrimsonButton() {
        return get("blocks/crimson_button");
    }

    @Override
    public @Nullable LootBase blocksCrimsonDoor() {
        return get("blocks/crimson_door");
    }

    @Override
    public @Nullable LootBase blocksCrimsonFence() {
        return get("blocks/crimson_fence");
    }

    @Override
    public @Nullable LootBase blocksCrimsonFenceGate() {
        return get("blocks/crimson_fence_gate");
    }

    @Override
    public @Nullable LootBase blocksCrimsonFungus() {
        return get("blocks/crimson_fungus");
    }

    @Override
    public @Nullable LootBase blocksCrimsonHangingSign() {
        return get("blocks/crimson_hanging_sign");
    }

    @Override
    public @Nullable LootBase blocksCrimsonHyphae() {
        return get("blocks/crimson_hyphae");
    }

    @Override
    public @Nullable LootBase blocksCrimsonNylium() {
        return get("blocks/crimson_nylium");
    }

    @Override
    public @Nullable LootBase blocksCrimsonPlanks() {
        return get("blocks/crimson_planks");
    }

    @Override
    public @Nullable LootBase blocksCrimsonPressurePlate() {
        return get("blocks/crimson_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksCrimsonRoots() {
        return get("blocks/crimson_roots");
    }

    @Override
    public @Nullable LootBase blocksCrimsonSign() {
        return get("blocks/crimson_sign");
    }

    @Override
    public @Nullable LootBase blocksCrimsonSlab() {
        return get("blocks/crimson_slab");
    }

    @Override
    public @Nullable LootBase blocksCrimsonStairs() {
        return get("blocks/crimson_stairs");
    }

    @Override
    public @Nullable LootBase blocksCrimsonStem() {
        return get("blocks/crimson_stem");
    }

    @Override
    public @Nullable LootBase blocksCrimsonTrapdoor() {
        return get("blocks/crimson_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksCryingObsidian() {
        return get("blocks/crying_obsidian");
    }

    @Override
    public @Nullable LootBase blocksCutCopper() {
        return get("blocks/cut_copper");
    }

    @Override
    public @Nullable LootBase blocksCutCopperSlab() {
        return get("blocks/cut_copper_slab");
    }

    @Override
    public @Nullable LootBase blocksCutCopperStairs() {
        return get("blocks/cut_copper_stairs");
    }

    @Override
    public @Nullable LootBase blocksCutRedSandstone() {
        return get("blocks/cut_red_sandstone");
    }

    @Override
    public @Nullable LootBase blocksCutRedSandstoneSlab() {
        return get("blocks/cut_red_sandstone_slab");
    }

    @Override
    public @Nullable LootBase blocksCutSandstone() {
        return get("blocks/cut_sandstone");
    }

    @Override
    public @Nullable LootBase blocksCutSandstoneSlab() {
        return get("blocks/cut_sandstone_slab");
    }

    @Override
    public @Nullable LootBase blocksCyanBanner() {
        return get("blocks/cyan_banner");
    }

    @Override
    public @Nullable LootBase blocksCyanBed() {
        return get("blocks/cyan_bed");
    }

    @Override
    public @Nullable LootBase blocksCyanCandle() {
        return get("blocks/cyan_candle");
    }

    @Override
    public @Nullable LootBase blocksCyanCandleCake() {
        return get("blocks/cyan_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksCyanCarpet() {
        return get("blocks/cyan_carpet");
    }

    @Override
    public @Nullable LootBase blocksCyanConcrete() {
        return get("blocks/cyan_concrete");
    }

    @Override
    public @Nullable LootBase blocksCyanConcretePowder() {
        return get("blocks/cyan_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksCyanGlazedTerracotta() {
        return get("blocks/cyan_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksCyanShulkerBox() {
        return get("blocks/cyan_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksCyanStainedGlass() {
        return get("blocks/cyan_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksCyanStainedGlassPane() {
        return get("blocks/cyan_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksCyanTerracotta() {
        return get("blocks/cyan_terracotta");
    }

    @Override
    public @Nullable LootBase blocksCyanWool() {
        return get("blocks/cyan_wool");
    }

    @Override
    public @Nullable LootBase blocksDamagedAnvil() {
        return get("blocks/damaged_anvil");
    }

    @Override
    public @Nullable LootBase blocksDandelion() {
        return get("blocks/dandelion");
    }

    @Override
    public @Nullable LootBase blocksDarkOakButton() {
        return get("blocks/dark_oak_button");
    }

    @Override
    public @Nullable LootBase blocksDarkOakDoor() {
        return get("blocks/dark_oak_door");
    }

    @Override
    public @Nullable LootBase blocksDarkOakFence() {
        return get("blocks/dark_oak_fence");
    }

    @Override
    public @Nullable LootBase blocksDarkOakFenceGate() {
        return get("blocks/dark_oak_fence_gate");
    }

    @Override
    public @Nullable LootBase blocksDarkOakHangingSign() {
        return get("blocks/dark_oak_hanging_sign");
    }

    @Override
    public @Nullable LootBase blocksDarkOakLeaves() {
        return get("blocks/dark_oak_leaves");
    }

    @Override
    public @Nullable LootBase blocksDarkOakLog() {
        return get("blocks/dark_oak_log");
    }

    @Override
    public @Nullable LootBase blocksDarkOakPlanks() {
        return get("blocks/dark_oak_planks");
    }

    @Override
    public @Nullable LootBase blocksDarkOakPressurePlate() {
        return get("blocks/dark_oak_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksDarkOakSapling() {
        return get("blocks/dark_oak_sapling");
    }

    @Override
    public @Nullable LootBase blocksDarkOakSign() {
        return get("blocks/dark_oak_sign");
    }

    @Override
    public @Nullable LootBase blocksDarkOakSlab() {
        return get("blocks/dark_oak_slab");
    }

    @Override
    public @Nullable LootBase blocksDarkOakStairs() {
        return get("blocks/dark_oak_stairs");
    }

    @Override
    public @Nullable LootBase blocksDarkOakTrapdoor() {
        return get("blocks/dark_oak_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksDarkOakWood() {
        return get("blocks/dark_oak_wood");
    }

    @Override
    public @Nullable LootBase blocksDarkPrismarine() {
        return get("blocks/dark_prismarine");
    }

    @Override
    public @Nullable LootBase blocksDarkPrismarineSlab() {
        return get("blocks/dark_prismarine_slab");
    }

    @Override
    public @Nullable LootBase blocksDarkPrismarineStairs() {
        return get("blocks/dark_prismarine_stairs");
    }

    @Override
    public @Nullable LootBase blocksDaylightDetector() {
        return get("blocks/daylight_detector");
    }

    @Override
    public @Nullable LootBase blocksDeadBrainCoral() {
        return get("blocks/dead_brain_coral");
    }

    @Override
    public @Nullable LootBase blocksDeadBrainCoralBlock() {
        return get("blocks/dead_brain_coral_block");
    }

    @Override
    public @Nullable LootBase blocksDeadBrainCoralFan() {
        return get("blocks/dead_brain_coral_fan");
    }

    @Override
    public @Nullable LootBase blocksDeadBubbleCoral() {
        return get("blocks/dead_bubble_coral");
    }

    @Override
    public @Nullable LootBase blocksDeadBubbleCoralBlock() {
        return get("blocks/dead_bubble_coral_block");
    }

    @Override
    public @Nullable LootBase blocksDeadBubbleCoralFan() {
        return get("blocks/dead_bubble_coral_fan");
    }

    @Override
    public @Nullable LootBase blocksDeadBush() {
        return get("blocks/dead_bush");
    }

    @Override
    public @Nullable LootBase blocksDeadFireCoral() {
        return get("blocks/dead_fire_coral");
    }

    @Override
    public @Nullable LootBase blocksDeadFireCoralBlock() {
        return get("blocks/dead_fire_coral_block");
    }

    @Override
    public @Nullable LootBase blocksDeadFireCoralFan() {
        return get("blocks/dead_fire_coral_fan");
    }

    @Override
    public @Nullable LootBase blocksDeadHornCoral() {
        return get("blocks/dead_horn_coral");
    }

    @Override
    public @Nullable LootBase blocksDeadHornCoralBlock() {
        return get("blocks/dead_horn_coral_block");
    }

    @Override
    public @Nullable LootBase blocksDeadHornCoralFan() {
        return get("blocks/dead_horn_coral_fan");
    }

    @Override
    public @Nullable LootBase blocksDeadTubeCoral() {
        return get("blocks/dead_tube_coral");
    }

    @Override
    public @Nullable LootBase blocksDeadTubeCoralBlock() {
        return get("blocks/dead_tube_coral_block");
    }

    @Override
    public @Nullable LootBase blocksDeadTubeCoralFan() {
        return get("blocks/dead_tube_coral_fan");
    }

    @Override
    public @Nullable LootBase blocksDecoratedPot() {
        return get("blocks/decorated_pot");
    }

    @Override
    public @Nullable LootBase blocksDeepslate() {
        return get("blocks/deepslate");
    }

    @Override
    public @Nullable LootBase blocksDeepslateBrickSlab() {
        return get("blocks/deepslate_brick_slab");
    }

    @Override
    public @Nullable LootBase blocksDeepslateBrickStairs() {
        return get("blocks/deepslate_brick_stairs");
    }

    @Override
    public @Nullable LootBase blocksDeepslateBrickWall() {
        return get("blocks/deepslate_brick_wall");
    }

    @Override
    public @Nullable LootBase blocksDeepslateBricks() {
        return get("blocks/deepslate_bricks");
    }

    @Override
    public @Nullable LootBase blocksDeepslateCoalOre() {
        return get("blocks/deepslate_coal_ore");
    }

    @Override
    public @Nullable LootBase blocksDeepslateCopperOre() {
        return get("blocks/deepslate_copper_ore");
    }

    @Override
    public @Nullable LootBase blocksDeepslateDiamondOre() {
        return get("blocks/deepslate_diamond_ore");
    }

    @Override
    public @Nullable LootBase blocksDeepslateEmeraldOre() {
        return get("blocks/deepslate_emerald_ore");
    }

    @Override
    public @Nullable LootBase blocksDeepslateGoldOre() {
        return get("blocks/deepslate_gold_ore");
    }

    @Override
    public @Nullable LootBase blocksDeepslateIronOre() {
        return get("blocks/deepslate_iron_ore");
    }

    @Override
    public @Nullable LootBase blocksDeepslateLapisOre() {
        return get("blocks/deepslate_lapis_ore");
    }

    @Override
    public @Nullable LootBase blocksDeepslateRedstoneOre() {
        return get("blocks/deepslate_redstone_ore");
    }

    @Override
    public @Nullable LootBase blocksDeepslateTileSlab() {
        return get("blocks/deepslate_tile_slab");
    }

    @Override
    public @Nullable LootBase blocksDeepslateTileStairs() {
        return get("blocks/deepslate_tile_stairs");
    }

    @Override
    public @Nullable LootBase blocksDeepslateTileWall() {
        return get("blocks/deepslate_tile_wall");
    }

    @Override
    public @Nullable LootBase blocksDeepslateTiles() {
        return get("blocks/deepslate_tiles");
    }

    @Override
    public @Nullable LootBase blocksDetectorRail() {
        return get("blocks/detector_rail");
    }

    @Override
    public @Nullable LootBase blocksDiamondBlock() {
        return get("blocks/diamond_block");
    }

    @Override
    public @Nullable LootBase blocksDiamondOre() {
        return get("blocks/diamond_ore");
    }

    @Override
    public @Nullable LootBase blocksDiorite() {
        return get("blocks/diorite");
    }

    @Override
    public @Nullable LootBase blocksDioriteSlab() {
        return get("blocks/diorite_slab");
    }

    @Override
    public @Nullable LootBase blocksDioriteStairs() {
        return get("blocks/diorite_stairs");
    }

    @Override
    public @Nullable LootBase blocksDioriteWall() {
        return get("blocks/diorite_wall");
    }

    @Override
    public @Nullable LootBase blocksDirt() {
        return get("blocks/dirt");
    }

    @Override
    public @Nullable LootBase blocksDirtPath() {
        return get("blocks/dirt_path");
    }

    @Override
    public @Nullable LootBase blocksDispenser() {
        return get("blocks/dispenser");
    }

    @Override
    public @Nullable LootBase blocksDragonEgg() {
        return get("blocks/dragon_egg");
    }

    @Override
    public @Nullable LootBase blocksDragonHead() {
        return get("blocks/dragon_head");
    }

    @Override
    public @Nullable LootBase blocksDriedKelpBlock() {
        return get("blocks/dried_kelp_block");
    }

    @Override
    public @Nullable LootBase blocksDripstoneBlock() {
        return get("blocks/dripstone_block");
    }

    @Override
    public @Nullable LootBase blocksDropper() {
        return get("blocks/dropper");
    }

    @Override
    public @Nullable LootBase blocksEmeraldBlock() {
        return get("blocks/emerald_block");
    }

    @Override
    public @Nullable LootBase blocksEmeraldOre() {
        return get("blocks/emerald_ore");
    }

    @Override
    public @Nullable LootBase blocksEnchantingTable() {
        return get("blocks/enchanting_table");
    }

    @Override
    public @Nullable LootBase blocksEndRod() {
        return get("blocks/end_rod");
    }

    @Override
    public @Nullable LootBase blocksEndStone() {
        return get("blocks/end_stone");
    }

    @Override
    public @Nullable LootBase blocksEndStoneBrickSlab() {
        return get("blocks/end_stone_brick_slab");
    }

    @Override
    public @Nullable LootBase blocksEndStoneBrickStairs() {
        return get("blocks/end_stone_brick_stairs");
    }

    @Override
    public @Nullable LootBase blocksEndStoneBrickWall() {
        return get("blocks/end_stone_brick_wall");
    }

    @Override
    public @Nullable LootBase blocksEndStoneBricks() {
        return get("blocks/end_stone_bricks");
    }

    @Override
    public @Nullable LootBase blocksEnderChest() {
        return get("blocks/ender_chest");
    }

    @Override
    public @Nullable LootBase blocksExposedChiseledCopper() {
        return get("blocks/exposed_chiseled_copper");
    }

    @Override
    public @Nullable LootBase blocksExposedCopper() {
        return get("blocks/exposed_copper");
    }

    @Override
    public @Nullable LootBase blocksExposedCopperBulb() {
        return get("blocks/exposed_copper_bulb");
    }

    @Override
    public @Nullable LootBase blocksExposedCopperDoor() {
        return get("blocks/exposed_copper_door");
    }

    @Override
    public @Nullable LootBase blocksExposedCopperGrate() {
        return get("blocks/exposed_copper_grate");
    }

    @Override
    public @Nullable LootBase blocksExposedCopperTrapdoor() {
        return get("blocks/exposed_copper_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksExposedCutCopper() {
        return get("blocks/exposed_cut_copper");
    }

    @Override
    public @Nullable LootBase blocksExposedCutCopperSlab() {
        return get("blocks/exposed_cut_copper_slab");
    }

    @Override
    public @Nullable LootBase blocksExposedCutCopperStairs() {
        return get("blocks/exposed_cut_copper_stairs");
    }

    @Override
    public @Nullable LootBase blocksFarmland() {
        return get("blocks/farmland");
    }

    @Override
    public @Nullable LootBase blocksFern() {
        return get("blocks/fern");
    }

    @Override
    public @Nullable LootBase blocksFire() {
        return get("blocks/fire");
    }

    @Override
    public @Nullable LootBase blocksFireCoral() {
        return get("blocks/fire_coral");
    }

    @Override
    public @Nullable LootBase blocksFireCoralBlock() {
        return get("blocks/fire_coral_block");
    }

    @Override
    public @Nullable LootBase blocksFireCoralFan() {
        return get("blocks/fire_coral_fan");
    }

    @Override
    public @Nullable LootBase blocksFletchingTable() {
        return get("blocks/fletching_table");
    }

    @Override
    public @Nullable LootBase blocksFlowerPot() {
        return get("blocks/flower_pot");
    }

    @Override
    public @Nullable LootBase blocksFloweringAzalea() {
        return get("blocks/flowering_azalea");
    }

    @Override
    public @Nullable LootBase blocksFloweringAzaleaLeaves() {
        return get("blocks/flowering_azalea_leaves");
    }

    @Override
    public @Nullable LootBase blocksFrogspawn() {
        return get("blocks/frogspawn");
    }

    @Override
    public @Nullable LootBase blocksFrostedIce() {
        return get("blocks/frosted_ice");
    }

    @Override
    public @Nullable LootBase blocksFurnace() {
        return get("blocks/furnace");
    }

    @Override
    public @Nullable LootBase blocksGildedBlackstone() {
        return get("blocks/gilded_blackstone");
    }

    @Override
    public @Nullable LootBase blocksGlass() {
        return get("blocks/glass");
    }

    @Override
    public @Nullable LootBase blocksGlassPane() {
        return get("blocks/glass_pane");
    }

    @Override
    public @Nullable LootBase blocksGlowLichen() {
        return get("blocks/glow_lichen");
    }

    @Override
    public @Nullable LootBase blocksGlowstone() {
        return get("blocks/glowstone");
    }

    @Override
    public @Nullable LootBase blocksGoldBlock() {
        return get("blocks/gold_block");
    }

    @Override
    public @Nullable LootBase blocksGoldOre() {
        return get("blocks/gold_ore");
    }

    @Override
    public @Nullable LootBase blocksGranite() {
        return get("blocks/granite");
    }

    @Override
    public @Nullable LootBase blocksGraniteSlab() {
        return get("blocks/granite_slab");
    }

    @Override
    public @Nullable LootBase blocksGraniteStairs() {
        return get("blocks/granite_stairs");
    }

    @Override
    public @Nullable LootBase blocksGraniteWall() {
        return get("blocks/granite_wall");
    }

    @Override
    public @Nullable LootBase blocksGrassBlock() {
        return get("blocks/grass_block");
    }

    @Override
    public @Nullable LootBase blocksGravel() {
        return get("blocks/gravel");
    }

    @Override
    public @Nullable LootBase blocksGrayBanner() {
        return get("blocks/gray_banner");
    }

    @Override
    public @Nullable LootBase blocksGrayBed() {
        return get("blocks/gray_bed");
    }

    @Override
    public @Nullable LootBase blocksGrayCandle() {
        return get("blocks/gray_candle");
    }

    @Override
    public @Nullable LootBase blocksGrayCandleCake() {
        return get("blocks/gray_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksGrayCarpet() {
        return get("blocks/gray_carpet");
    }

    @Override
    public @Nullable LootBase blocksGrayConcrete() {
        return get("blocks/gray_concrete");
    }

    @Override
    public @Nullable LootBase blocksGrayConcretePowder() {
        return get("blocks/gray_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksGrayGlazedTerracotta() {
        return get("blocks/gray_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksGrayShulkerBox() {
        return get("blocks/gray_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksGrayStainedGlass() {
        return get("blocks/gray_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksGrayStainedGlassPane() {
        return get("blocks/gray_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksGrayTerracotta() {
        return get("blocks/gray_terracotta");
    }

    @Override
    public @Nullable LootBase blocksGrayWool() {
        return get("blocks/gray_wool");
    }

    @Override
    public @Nullable LootBase blocksGreenBanner() {
        return get("blocks/green_banner");
    }

    @Override
    public @Nullable LootBase blocksGreenBed() {
        return get("blocks/green_bed");
    }

    @Override
    public @Nullable LootBase blocksGreenCandle() {
        return get("blocks/green_candle");
    }

    @Override
    public @Nullable LootBase blocksGreenCandleCake() {
        return get("blocks/green_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksGreenCarpet() {
        return get("blocks/green_carpet");
    }

    @Override
    public @Nullable LootBase blocksGreenConcrete() {
        return get("blocks/green_concrete");
    }

    @Override
    public @Nullable LootBase blocksGreenConcretePowder() {
        return get("blocks/green_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksGreenGlazedTerracotta() {
        return get("blocks/green_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksGreenShulkerBox() {
        return get("blocks/green_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksGreenStainedGlass() {
        return get("blocks/green_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksGreenStainedGlassPane() {
        return get("blocks/green_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksGreenTerracotta() {
        return get("blocks/green_terracotta");
    }

    @Override
    public @Nullable LootBase blocksGreenWool() {
        return get("blocks/green_wool");
    }

    @Override
    public @Nullable LootBase blocksGrindstone() {
        return get("blocks/grindstone");
    }

    @Override
    public @Nullable LootBase blocksHangingRoots() {
        return get("blocks/hanging_roots");
    }

    @Override
    public @Nullable LootBase blocksHayBlock() {
        return get("blocks/hay_block");
    }

    @Override
    public @Nullable LootBase blocksHeavyCore() {
        return get("blocks/heavy_core");
    }

    @Override
    public @Nullable LootBase blocksHeavyWeightedPressurePlate() {
        return get("blocks/heavy_weighted_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksHoneyBlock() {
        return get("blocks/honey_block");
    }

    @Override
    public @Nullable LootBase blocksHoneycombBlock() {
        return get("blocks/honeycomb_block");
    }

    @Override
    public @Nullable LootBase blocksHopper() {
        return get("blocks/hopper");
    }

    @Override
    public @Nullable LootBase blocksHornCoral() {
        return get("blocks/horn_coral");
    }

    @Override
    public @Nullable LootBase blocksHornCoralBlock() {
        return get("blocks/horn_coral_block");
    }

    @Override
    public @Nullable LootBase blocksHornCoralFan() {
        return get("blocks/horn_coral_fan");
    }

    @Override
    public @Nullable LootBase blocksIce() {
        return get("blocks/ice");
    }

    @Override
    public @Nullable LootBase blocksInfestedChiseledStoneBricks() {
        return get("blocks/infested_chiseled_stone_bricks");
    }

    @Override
    public @Nullable LootBase blocksInfestedCobblestone() {
        return get("blocks/infested_cobblestone");
    }

    @Override
    public @Nullable LootBase blocksInfestedCrackedStoneBricks() {
        return get("blocks/infested_cracked_stone_bricks");
    }

    @Override
    public @Nullable LootBase blocksInfestedDeepslate() {
        return get("blocks/infested_deepslate");
    }

    @Override
    public @Nullable LootBase blocksInfestedMossyStoneBricks() {
        return get("blocks/infested_mossy_stone_bricks");
    }

    @Override
    public @Nullable LootBase blocksInfestedStone() {
        return get("blocks/infested_stone");
    }

    @Override
    public @Nullable LootBase blocksInfestedStoneBricks() {
        return get("blocks/infested_stone_bricks");
    }

    @Override
    public @Nullable LootBase blocksIronBars() {
        return get("blocks/iron_bars");
    }

    @Override
    public @Nullable LootBase blocksIronBlock() {
        return get("blocks/iron_block");
    }

    @Override
    public @Nullable LootBase blocksIronDoor() {
        return get("blocks/iron_door");
    }

    @Override
    public @Nullable LootBase blocksIronOre() {
        return get("blocks/iron_ore");
    }

    @Override
    public @Nullable LootBase blocksIronTrapdoor() {
        return get("blocks/iron_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksJackOLantern() {
        return get("blocks/jack_o_lantern");
    }

    @Override
    public @Nullable LootBase blocksJukebox() {
        return get("blocks/jukebox");
    }

    @Override
    public @Nullable LootBase blocksJungleButton() {
        return get("blocks/jungle_button");
    }

    @Override
    public @Nullable LootBase blocksJungleDoor() {
        return get("blocks/jungle_door");
    }

    @Override
    public @Nullable LootBase blocksJungleFence() {
        return get("blocks/jungle_fence");
    }

    @Override
    public @Nullable LootBase blocksJungleFenceGate() {
        return get("blocks/jungle_fence_gate");
    }

    @Override
    public @Nullable LootBase blocksJungleHangingSign() {
        return get("blocks/jungle_hanging_sign");
    }

    @Override
    public @Nullable LootBase blocksJungleLeaves() {
        return get("blocks/jungle_leaves");
    }

    @Override
    public @Nullable LootBase blocksJungleLog() {
        return get("blocks/jungle_log");
    }

    @Override
    public @Nullable LootBase blocksJunglePlanks() {
        return get("blocks/jungle_planks");
    }

    @Override
    public @Nullable LootBase blocksJunglePressurePlate() {
        return get("blocks/jungle_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksJungleSapling() {
        return get("blocks/jungle_sapling");
    }

    @Override
    public @Nullable LootBase blocksJungleSign() {
        return get("blocks/jungle_sign");
    }

    @Override
    public @Nullable LootBase blocksJungleSlab() {
        return get("blocks/jungle_slab");
    }

    @Override
    public @Nullable LootBase blocksJungleStairs() {
        return get("blocks/jungle_stairs");
    }

    @Override
    public @Nullable LootBase blocksJungleTrapdoor() {
        return get("blocks/jungle_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksJungleWood() {
        return get("blocks/jungle_wood");
    }

    @Override
    public @Nullable LootBase blocksKelp() {
        return get("blocks/kelp");
    }

    @Override
    public @Nullable LootBase blocksKelpPlant() {
        return get("blocks/kelp_plant");
    }

    @Override
    public @Nullable LootBase blocksLadder() {
        return get("blocks/ladder");
    }

    @Override
    public @Nullable LootBase blocksLantern() {
        return get("blocks/lantern");
    }

    @Override
    public @Nullable LootBase blocksLapisBlock() {
        return get("blocks/lapis_block");
    }

    @Override
    public @Nullable LootBase blocksLapisOre() {
        return get("blocks/lapis_ore");
    }

    @Override
    public @Nullable LootBase blocksLargeAmethystBud() {
        return get("blocks/large_amethyst_bud");
    }

    @Override
    public @Nullable LootBase blocksLargeFern() {
        return get("blocks/large_fern");
    }

    @Override
    public @Nullable LootBase blocksLavaCauldron() {
        return get("blocks/lava_cauldron");
    }

    @Override
    public @Nullable LootBase blocksLectern() {
        return get("blocks/lectern");
    }

    @Override
    public @Nullable LootBase blocksLever() {
        return get("blocks/lever");
    }

    @Override
    public @Nullable LootBase blocksLightBlueBanner() {
        return get("blocks/light_blue_banner");
    }

    @Override
    public @Nullable LootBase blocksLightBlueBed() {
        return get("blocks/light_blue_bed");
    }

    @Override
    public @Nullable LootBase blocksLightBlueCandle() {
        return get("blocks/light_blue_candle");
    }

    @Override
    public @Nullable LootBase blocksLightBlueCandleCake() {
        return get("blocks/light_blue_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksLightBlueCarpet() {
        return get("blocks/light_blue_carpet");
    }

    @Override
    public @Nullable LootBase blocksLightBlueConcrete() {
        return get("blocks/light_blue_concrete");
    }

    @Override
    public @Nullable LootBase blocksLightBlueConcretePowder() {
        return get("blocks/light_blue_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksLightBlueGlazedTerracotta() {
        return get("blocks/light_blue_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksLightBlueShulkerBox() {
        return get("blocks/light_blue_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksLightBlueStainedGlass() {
        return get("blocks/light_blue_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksLightBlueStainedGlassPane() {
        return get("blocks/light_blue_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksLightBlueTerracotta() {
        return get("blocks/light_blue_terracotta");
    }

    @Override
    public @Nullable LootBase blocksLightBlueWool() {
        return get("blocks/light_blue_wool");
    }

    @Override
    public @Nullable LootBase blocksLightGrayBanner() {
        return get("blocks/light_gray_banner");
    }

    @Override
    public @Nullable LootBase blocksLightGrayBed() {
        return get("blocks/light_gray_bed");
    }

    @Override
    public @Nullable LootBase blocksLightGrayCandle() {
        return get("blocks/light_gray_candle");
    }

    @Override
    public @Nullable LootBase blocksLightGrayCandleCake() {
        return get("blocks/light_gray_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksLightGrayCarpet() {
        return get("blocks/light_gray_carpet");
    }

    @Override
    public @Nullable LootBase blocksLightGrayConcrete() {
        return get("blocks/light_gray_concrete");
    }

    @Override
    public @Nullable LootBase blocksLightGrayConcretePowder() {
        return get("blocks/light_gray_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksLightGrayGlazedTerracotta() {
        return get("blocks/light_gray_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksLightGrayShulkerBox() {
        return get("blocks/light_gray_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksLightGrayStainedGlass() {
        return get("blocks/light_gray_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksLightGrayStainedGlassPane() {
        return get("blocks/light_gray_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksLightGrayTerracotta() {
        return get("blocks/light_gray_terracotta");
    }

    @Override
    public @Nullable LootBase blocksLightGrayWool() {
        return get("blocks/light_gray_wool");
    }

    @Override
    public @Nullable LootBase blocksLightWeightedPressurePlate() {
        return get("blocks/light_weighted_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksLightningRod() {
        return get("blocks/lightning_rod");
    }

    @Override
    public @Nullable LootBase blocksLilac() {
        return get("blocks/lilac");
    }

    @Override
    public @Nullable LootBase blocksLilyOfTheValley() {
        return get("blocks/lily_of_the_valley");
    }

    @Override
    public @Nullable LootBase blocksLilyPad() {
        return get("blocks/lily_pad");
    }

    @Override
    public @Nullable LootBase blocksLimeBanner() {
        return get("blocks/lime_banner");
    }

    @Override
    public @Nullable LootBase blocksLimeBed() {
        return get("blocks/lime_bed");
    }

    @Override
    public @Nullable LootBase blocksLimeCandle() {
        return get("blocks/lime_candle");
    }

    @Override
    public @Nullable LootBase blocksLimeCandleCake() {
        return get("blocks/lime_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksLimeCarpet() {
        return get("blocks/lime_carpet");
    }

    @Override
    public @Nullable LootBase blocksLimeConcrete() {
        return get("blocks/lime_concrete");
    }

    @Override
    public @Nullable LootBase blocksLimeConcretePowder() {
        return get("blocks/lime_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksLimeGlazedTerracotta() {
        return get("blocks/lime_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksLimeShulkerBox() {
        return get("blocks/lime_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksLimeStainedGlass() {
        return get("blocks/lime_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksLimeStainedGlassPane() {
        return get("blocks/lime_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksLimeTerracotta() {
        return get("blocks/lime_terracotta");
    }

    @Override
    public @Nullable LootBase blocksLimeWool() {
        return get("blocks/lime_wool");
    }

    @Override
    public @Nullable LootBase blocksLodestone() {
        return get("blocks/lodestone");
    }

    @Override
    public @Nullable LootBase blocksLoom() {
        return get("blocks/loom");
    }

    @Override
    public @Nullable LootBase blocksMagentaBanner() {
        return get("blocks/magenta_banner");
    }

    @Override
    public @Nullable LootBase blocksMagentaBed() {
        return get("blocks/magenta_bed");
    }

    @Override
    public @Nullable LootBase blocksMagentaCandle() {
        return get("blocks/magenta_candle");
    }

    @Override
    public @Nullable LootBase blocksMagentaCandleCake() {
        return get("blocks/magenta_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksMagentaCarpet() {
        return get("blocks/magenta_carpet");
    }

    @Override
    public @Nullable LootBase blocksMagentaConcrete() {
        return get("blocks/magenta_concrete");
    }

    @Override
    public @Nullable LootBase blocksMagentaConcretePowder() {
        return get("blocks/magenta_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksMagentaGlazedTerracotta() {
        return get("blocks/magenta_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksMagentaShulkerBox() {
        return get("blocks/magenta_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksMagentaStainedGlass() {
        return get("blocks/magenta_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksMagentaStainedGlassPane() {
        return get("blocks/magenta_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksMagentaTerracotta() {
        return get("blocks/magenta_terracotta");
    }

    @Override
    public @Nullable LootBase blocksMagentaWool() {
        return get("blocks/magenta_wool");
    }

    @Override
    public @Nullable LootBase blocksMagmaBlock() {
        return get("blocks/magma_block");
    }

    @Override
    public @Nullable LootBase blocksMangroveButton() {
        return get("blocks/mangrove_button");
    }

    @Override
    public @Nullable LootBase blocksMangroveDoor() {
        return get("blocks/mangrove_door");
    }

    @Override
    public @Nullable LootBase blocksMangroveFence() {
        return get("blocks/mangrove_fence");
    }

    @Override
    public @Nullable LootBase blocksMangroveFenceGate() {
        return get("blocks/mangrove_fence_gate");
    }

    @Override
    public @Nullable LootBase blocksMangroveHangingSign() {
        return get("blocks/mangrove_hanging_sign");
    }

    @Override
    public @Nullable LootBase blocksMangroveLeaves() {
        return get("blocks/mangrove_leaves");
    }

    @Override
    public @Nullable LootBase blocksMangroveLog() {
        return get("blocks/mangrove_log");
    }

    @Override
    public @Nullable LootBase blocksMangrovePlanks() {
        return get("blocks/mangrove_planks");
    }

    @Override
    public @Nullable LootBase blocksMangrovePressurePlate() {
        return get("blocks/mangrove_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksMangrovePropagule() {
        return get("blocks/mangrove_propagule");
    }

    @Override
    public @Nullable LootBase blocksMangroveRoots() {
        return get("blocks/mangrove_roots");
    }

    @Override
    public @Nullable LootBase blocksMangroveSign() {
        return get("blocks/mangrove_sign");
    }

    @Override
    public @Nullable LootBase blocksMangroveSlab() {
        return get("blocks/mangrove_slab");
    }

    @Override
    public @Nullable LootBase blocksMangroveStairs() {
        return get("blocks/mangrove_stairs");
    }

    @Override
    public @Nullable LootBase blocksMangroveTrapdoor() {
        return get("blocks/mangrove_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksMangroveWood() {
        return get("blocks/mangrove_wood");
    }

    @Override
    public @Nullable LootBase blocksMediumAmethystBud() {
        return get("blocks/medium_amethyst_bud");
    }

    @Override
    public @Nullable LootBase blocksMelon() {
        return get("blocks/melon");
    }

    @Override
    public @Nullable LootBase blocksMelonStem() {
        return get("blocks/melon_stem");
    }

    @Override
    public @Nullable LootBase blocksMossBlock() {
        return get("blocks/moss_block");
    }

    @Override
    public @Nullable LootBase blocksMossCarpet() {
        return get("blocks/moss_carpet");
    }

    @Override
    public @Nullable LootBase blocksMossyCobblestone() {
        return get("blocks/mossy_cobblestone");
    }

    @Override
    public @Nullable LootBase blocksMossyCobblestoneSlab() {
        return get("blocks/mossy_cobblestone_slab");
    }

    @Override
    public @Nullable LootBase blocksMossyCobblestoneStairs() {
        return get("blocks/mossy_cobblestone_stairs");
    }

    @Override
    public @Nullable LootBase blocksMossyCobblestoneWall() {
        return get("blocks/mossy_cobblestone_wall");
    }

    @Override
    public @Nullable LootBase blocksMossyStoneBrickSlab() {
        return get("blocks/mossy_stone_brick_slab");
    }

    @Override
    public @Nullable LootBase blocksMossyStoneBrickStairs() {
        return get("blocks/mossy_stone_brick_stairs");
    }

    @Override
    public @Nullable LootBase blocksMossyStoneBrickWall() {
        return get("blocks/mossy_stone_brick_wall");
    }

    @Override
    public @Nullable LootBase blocksMossyStoneBricks() {
        return get("blocks/mossy_stone_bricks");
    }

    @Override
    public @Nullable LootBase blocksMud() {
        return get("blocks/mud");
    }

    @Override
    public @Nullable LootBase blocksMudBrickSlab() {
        return get("blocks/mud_brick_slab");
    }

    @Override
    public @Nullable LootBase blocksMudBrickStairs() {
        return get("blocks/mud_brick_stairs");
    }

    @Override
    public @Nullable LootBase blocksMudBrickWall() {
        return get("blocks/mud_brick_wall");
    }

    @Override
    public @Nullable LootBase blocksMudBricks() {
        return get("blocks/mud_bricks");
    }

    @Override
    public @Nullable LootBase blocksMuddyMangroveRoots() {
        return get("blocks/muddy_mangrove_roots");
    }

    @Override
    public @Nullable LootBase blocksMushroomStem() {
        return get("blocks/mushroom_stem");
    }

    @Override
    public @Nullable LootBase blocksMycelium() {
        return get("blocks/mycelium");
    }

    @Override
    public @Nullable LootBase blocksNetherBrickFence() {
        return get("blocks/nether_brick_fence");
    }

    @Override
    public @Nullable LootBase blocksNetherBrickSlab() {
        return get("blocks/nether_brick_slab");
    }

    @Override
    public @Nullable LootBase blocksNetherBrickStairs() {
        return get("blocks/nether_brick_stairs");
    }

    @Override
    public @Nullable LootBase blocksNetherBrickWall() {
        return get("blocks/nether_brick_wall");
    }

    @Override
    public @Nullable LootBase blocksNetherBricks() {
        return get("blocks/nether_bricks");
    }

    @Override
    public @Nullable LootBase blocksNetherGoldOre() {
        return get("blocks/nether_gold_ore");
    }

    @Override
    public @Nullable LootBase blocksNetherPortal() {
        return get("blocks/nether_portal");
    }

    @Override
    public @Nullable LootBase blocksNetherQuartzOre() {
        return get("blocks/nether_quartz_ore");
    }

    @Override
    public @Nullable LootBase blocksNetherSprouts() {
        return get("blocks/nether_sprouts");
    }

    @Override
    public @Nullable LootBase blocksNetherWart() {
        return get("blocks/nether_wart");
    }

    @Override
    public @Nullable LootBase blocksNetherWartBlock() {
        return get("blocks/nether_wart_block");
    }

    @Override
    public @Nullable LootBase blocksNetheriteBlock() {
        return get("blocks/netherite_block");
    }

    @Override
    public @Nullable LootBase blocksNetherrack() {
        return get("blocks/netherrack");
    }

    @Override
    public @Nullable LootBase blocksNoteBlock() {
        return get("blocks/note_block");
    }

    @Override
    public @Nullable LootBase blocksOakButton() {
        return get("blocks/oak_button");
    }

    @Override
    public @Nullable LootBase blocksOakDoor() {
        return get("blocks/oak_door");
    }

    @Override
    public @Nullable LootBase blocksOakFence() {
        return get("blocks/oak_fence");
    }

    @Override
    public @Nullable LootBase blocksOakFenceGate() {
        return get("blocks/oak_fence_gate");
    }

    @Override
    public @Nullable LootBase blocksOakHangingSign() {
        return get("blocks/oak_hanging_sign");
    }

    @Override
    public @Nullable LootBase blocksOakLeaves() {
        return get("blocks/oak_leaves");
    }

    @Override
    public @Nullable LootBase blocksOakLog() {
        return get("blocks/oak_log");
    }

    @Override
    public @Nullable LootBase blocksOakPlanks() {
        return get("blocks/oak_planks");
    }

    @Override
    public @Nullable LootBase blocksOakPressurePlate() {
        return get("blocks/oak_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksOakSapling() {
        return get("blocks/oak_sapling");
    }

    @Override
    public @Nullable LootBase blocksOakSign() {
        return get("blocks/oak_sign");
    }

    @Override
    public @Nullable LootBase blocksOakSlab() {
        return get("blocks/oak_slab");
    }

    @Override
    public @Nullable LootBase blocksOakStairs() {
        return get("blocks/oak_stairs");
    }

    @Override
    public @Nullable LootBase blocksOakTrapdoor() {
        return get("blocks/oak_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksOakWood() {
        return get("blocks/oak_wood");
    }

    @Override
    public @Nullable LootBase blocksObserver() {
        return get("blocks/observer");
    }

    @Override
    public @Nullable LootBase blocksObsidian() {
        return get("blocks/obsidian");
    }

    @Override
    public @Nullable LootBase blocksOchreFroglight() {
        return get("blocks/ochre_froglight");
    }

    @Override
    public @Nullable LootBase blocksOrangeBanner() {
        return get("blocks/orange_banner");
    }

    @Override
    public @Nullable LootBase blocksOrangeBed() {
        return get("blocks/orange_bed");
    }

    @Override
    public @Nullable LootBase blocksOrangeCandle() {
        return get("blocks/orange_candle");
    }

    @Override
    public @Nullable LootBase blocksOrangeCandleCake() {
        return get("blocks/orange_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksOrangeCarpet() {
        return get("blocks/orange_carpet");
    }

    @Override
    public @Nullable LootBase blocksOrangeConcrete() {
        return get("blocks/orange_concrete");
    }

    @Override
    public @Nullable LootBase blocksOrangeConcretePowder() {
        return get("blocks/orange_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksOrangeGlazedTerracotta() {
        return get("blocks/orange_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksOrangeShulkerBox() {
        return get("blocks/orange_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksOrangeStainedGlass() {
        return get("blocks/orange_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksOrangeStainedGlassPane() {
        return get("blocks/orange_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksOrangeTerracotta() {
        return get("blocks/orange_terracotta");
    }

    @Override
    public @Nullable LootBase blocksOrangeTulip() {
        return get("blocks/orange_tulip");
    }

    @Override
    public @Nullable LootBase blocksOrangeWool() {
        return get("blocks/orange_wool");
    }

    @Override
    public @Nullable LootBase blocksOxeyeDaisy() {
        return get("blocks/oxeye_daisy");
    }

    @Override
    public @Nullable LootBase blocksOxidizedChiseledCopper() {
        return get("blocks/oxidized_chiseled_copper");
    }

    @Override
    public @Nullable LootBase blocksOxidizedCopper() {
        return get("blocks/oxidized_copper");
    }

    @Override
    public @Nullable LootBase blocksOxidizedCopperBulb() {
        return get("blocks/oxidized_copper_bulb");
    }

    @Override
    public @Nullable LootBase blocksOxidizedCopperDoor() {
        return get("blocks/oxidized_copper_door");
    }

    @Override
    public @Nullable LootBase blocksOxidizedCopperGrate() {
        return get("blocks/oxidized_copper_grate");
    }

    @Override
    public @Nullable LootBase blocksOxidizedCopperTrapdoor() {
        return get("blocks/oxidized_copper_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksOxidizedCutCopper() {
        return get("blocks/oxidized_cut_copper");
    }

    @Override
    public @Nullable LootBase blocksOxidizedCutCopperSlab() {
        return get("blocks/oxidized_cut_copper_slab");
    }

    @Override
    public @Nullable LootBase blocksOxidizedCutCopperStairs() {
        return get("blocks/oxidized_cut_copper_stairs");
    }

    @Override
    public @Nullable LootBase blocksPackedIce() {
        return get("blocks/packed_ice");
    }

    @Override
    public @Nullable LootBase blocksPackedMud() {
        return get("blocks/packed_mud");
    }

    @Override
    public @Nullable LootBase blocksPearlescentFroglight() {
        return get("blocks/pearlescent_froglight");
    }

    @Override
    public @Nullable LootBase blocksPeony() {
        return get("blocks/peony");
    }

    @Override
    public @Nullable LootBase blocksPetrifiedOakSlab() {
        return get("blocks/petrified_oak_slab");
    }

    @Override
    public @Nullable LootBase blocksPiglinHead() {
        return get("blocks/piglin_head");
    }

    @Override
    public @Nullable LootBase blocksPinkBanner() {
        return get("blocks/pink_banner");
    }

    @Override
    public @Nullable LootBase blocksPinkBed() {
        return get("blocks/pink_bed");
    }

    @Override
    public @Nullable LootBase blocksPinkCandle() {
        return get("blocks/pink_candle");
    }

    @Override
    public @Nullable LootBase blocksPinkCandleCake() {
        return get("blocks/pink_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksPinkCarpet() {
        return get("blocks/pink_carpet");
    }

    @Override
    public @Nullable LootBase blocksPinkConcrete() {
        return get("blocks/pink_concrete");
    }

    @Override
    public @Nullable LootBase blocksPinkConcretePowder() {
        return get("blocks/pink_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksPinkGlazedTerracotta() {
        return get("blocks/pink_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksPinkPetals() {
        return get("blocks/pink_petals");
    }

    @Override
    public @Nullable LootBase blocksPinkShulkerBox() {
        return get("blocks/pink_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksPinkStainedGlass() {
        return get("blocks/pink_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksPinkStainedGlassPane() {
        return get("blocks/pink_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksPinkTerracotta() {
        return get("blocks/pink_terracotta");
    }

    @Override
    public @Nullable LootBase blocksPinkTulip() {
        return get("blocks/pink_tulip");
    }

    @Override
    public @Nullable LootBase blocksPinkWool() {
        return get("blocks/pink_wool");
    }

    @Override
    public @Nullable LootBase blocksPiston() {
        return get("blocks/piston");
    }

    @Override
    public @Nullable LootBase blocksPitcherCrop() {
        return get("blocks/pitcher_crop");
    }

    @Override
    public @Nullable LootBase blocksPitcherPlant() {
        return get("blocks/pitcher_plant");
    }

    @Override
    public @Nullable LootBase blocksPlayerHead() {
        return get("blocks/player_head");
    }

    @Override
    public @Nullable LootBase blocksPodzol() {
        return get("blocks/podzol");
    }

    @Override
    public @Nullable LootBase blocksPointedDripstone() {
        return get("blocks/pointed_dripstone");
    }

    @Override
    public @Nullable LootBase blocksPolishedAndesite() {
        return get("blocks/polished_andesite");
    }

    @Override
    public @Nullable LootBase blocksPolishedAndesiteSlab() {
        return get("blocks/polished_andesite_slab");
    }

    @Override
    public @Nullable LootBase blocksPolishedAndesiteStairs() {
        return get("blocks/polished_andesite_stairs");
    }

    @Override
    public @Nullable LootBase blocksPolishedBasalt() {
        return get("blocks/polished_basalt");
    }

    @Override
    public @Nullable LootBase blocksPolishedBlackstone() {
        return get("blocks/polished_blackstone");
    }

    @Override
    public @Nullable LootBase blocksPolishedBlackstoneBrickSlab() {
        return get("blocks/polished_blackstone_brick_slab");
    }

    @Override
    public @Nullable LootBase blocksPolishedBlackstoneBrickStairs() {
        return get("blocks/polished_blackstone_brick_stairs");
    }

    @Override
    public @Nullable LootBase blocksPolishedBlackstoneBrickWall() {
        return get("blocks/polished_blackstone_brick_wall");
    }

    @Override
    public @Nullable LootBase blocksPolishedBlackstoneBricks() {
        return get("blocks/polished_blackstone_bricks");
    }

    @Override
    public @Nullable LootBase blocksPolishedBlackstoneButton() {
        return get("blocks/polished_blackstone_button");
    }

    @Override
    public @Nullable LootBase blocksPolishedBlackstonePressurePlate() {
        return get("blocks/polished_blackstone_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksPolishedBlackstoneSlab() {
        return get("blocks/polished_blackstone_slab");
    }

    @Override
    public @Nullable LootBase blocksPolishedBlackstoneStairs() {
        return get("blocks/polished_blackstone_stairs");
    }

    @Override
    public @Nullable LootBase blocksPolishedBlackstoneWall() {
        return get("blocks/polished_blackstone_wall");
    }

    @Override
    public @Nullable LootBase blocksPolishedDeepslate() {
        return get("blocks/polished_deepslate");
    }

    @Override
    public @Nullable LootBase blocksPolishedDeepslateSlab() {
        return get("blocks/polished_deepslate_slab");
    }

    @Override
    public @Nullable LootBase blocksPolishedDeepslateStairs() {
        return get("blocks/polished_deepslate_stairs");
    }

    @Override
    public @Nullable LootBase blocksPolishedDeepslateWall() {
        return get("blocks/polished_deepslate_wall");
    }

    @Override
    public @Nullable LootBase blocksPolishedDiorite() {
        return get("blocks/polished_diorite");
    }

    @Override
    public @Nullable LootBase blocksPolishedDioriteSlab() {
        return get("blocks/polished_diorite_slab");
    }

    @Override
    public @Nullable LootBase blocksPolishedDioriteStairs() {
        return get("blocks/polished_diorite_stairs");
    }

    @Override
    public @Nullable LootBase blocksPolishedGranite() {
        return get("blocks/polished_granite");
    }

    @Override
    public @Nullable LootBase blocksPolishedGraniteSlab() {
        return get("blocks/polished_granite_slab");
    }

    @Override
    public @Nullable LootBase blocksPolishedGraniteStairs() {
        return get("blocks/polished_granite_stairs");
    }

    @Override
    public @Nullable LootBase blocksPolishedTuff() {
        return get("blocks/polished_tuff");
    }

    @Override
    public @Nullable LootBase blocksPolishedTuffSlab() {
        return get("blocks/polished_tuff_slab");
    }

    @Override
    public @Nullable LootBase blocksPolishedTuffStairs() {
        return get("blocks/polished_tuff_stairs");
    }

    @Override
    public @Nullable LootBase blocksPolishedTuffWall() {
        return get("blocks/polished_tuff_wall");
    }

    @Override
    public @Nullable LootBase blocksPoppy() {
        return get("blocks/poppy");
    }

    @Override
    public @Nullable LootBase blocksPotatoes() {
        return get("blocks/potatoes");
    }

    @Override
    public @Nullable LootBase blocksPottedAcaciaSapling() {
        return get("blocks/potted_acacia_sapling");
    }

    @Override
    public @Nullable LootBase blocksPottedAllium() {
        return get("blocks/potted_allium");
    }

    @Override
    public @Nullable LootBase blocksPottedAzaleaBush() {
        return get("blocks/potted_azalea_bush");
    }

    @Override
    public @Nullable LootBase blocksPottedAzureBluet() {
        return get("blocks/potted_azure_bluet");
    }

    @Override
    public @Nullable LootBase blocksPottedBamboo() {
        return get("blocks/potted_bamboo");
    }

    @Override
    public @Nullable LootBase blocksPottedBirchSapling() {
        return get("blocks/potted_birch_sapling");
    }

    @Override
    public @Nullable LootBase blocksPottedBlueOrchid() {
        return get("blocks/potted_blue_orchid");
    }

    @Override
    public @Nullable LootBase blocksPottedBrownMushroom() {
        return get("blocks/potted_brown_mushroom");
    }

    @Override
    public @Nullable LootBase blocksPottedCactus() {
        return get("blocks/potted_cactus");
    }

    @Override
    public @Nullable LootBase blocksPottedCherrySapling() {
        return get("blocks/potted_cherry_sapling");
    }

    @Override
    public @Nullable LootBase blocksPottedCornflower() {
        return get("blocks/potted_cornflower");
    }

    @Override
    public @Nullable LootBase blocksPottedCrimsonFungus() {
        return get("blocks/potted_crimson_fungus");
    }

    @Override
    public @Nullable LootBase blocksPottedCrimsonRoots() {
        return get("blocks/potted_crimson_roots");
    }

    @Override
    public @Nullable LootBase blocksPottedDandelion() {
        return get("blocks/potted_dandelion");
    }

    @Override
    public @Nullable LootBase blocksPottedDarkOakSapling() {
        return get("blocks/potted_dark_oak_sapling");
    }

    @Override
    public @Nullable LootBase blocksPottedDeadBush() {
        return get("blocks/potted_dead_bush");
    }

    @Override
    public @Nullable LootBase blocksPottedFern() {
        return get("blocks/potted_fern");
    }

    @Override
    public @Nullable LootBase blocksPottedFloweringAzaleaBush() {
        return get("blocks/potted_flowering_azalea_bush");
    }

    @Override
    public @Nullable LootBase blocksPottedJungleSapling() {
        return get("blocks/potted_jungle_sapling");
    }

    @Override
    public @Nullable LootBase blocksPottedLilyOfTheValley() {
        return get("blocks/potted_lily_of_the_valley");
    }

    @Override
    public @Nullable LootBase blocksPottedMangrovePropagule() {
        return get("blocks/potted_mangrove_propagule");
    }

    @Override
    public @Nullable LootBase blocksPottedOakSapling() {
        return get("blocks/potted_oak_sapling");
    }

    @Override
    public @Nullable LootBase blocksPottedOrangeTulip() {
        return get("blocks/potted_orange_tulip");
    }

    @Override
    public @Nullable LootBase blocksPottedOxeyeDaisy() {
        return get("blocks/potted_oxeye_daisy");
    }

    @Override
    public @Nullable LootBase blocksPottedPinkTulip() {
        return get("blocks/potted_pink_tulip");
    }

    @Override
    public @Nullable LootBase blocksPottedPoppy() {
        return get("blocks/potted_poppy");
    }

    @Override
    public @Nullable LootBase blocksPottedRedMushroom() {
        return get("blocks/potted_red_mushroom");
    }

    @Override
    public @Nullable LootBase blocksPottedRedTulip() {
        return get("blocks/potted_red_tulip");
    }

    @Override
    public @Nullable LootBase blocksPottedSpruceSapling() {
        return get("blocks/potted_spruce_sapling");
    }

    @Override
    public @Nullable LootBase blocksPottedTorchflower() {
        return get("blocks/potted_torchflower");
    }

    @Override
    public @Nullable LootBase blocksPottedWarpedFungus() {
        return get("blocks/potted_warped_fungus");
    }

    @Override
    public @Nullable LootBase blocksPottedWarpedRoots() {
        return get("blocks/potted_warped_roots");
    }

    @Override
    public @Nullable LootBase blocksPottedWhiteTulip() {
        return get("blocks/potted_white_tulip");
    }

    @Override
    public @Nullable LootBase blocksPottedWitherRose() {
        return get("blocks/potted_wither_rose");
    }

    @Override
    public @Nullable LootBase blocksPowderSnow() {
        return get("blocks/powder_snow");
    }

    @Override
    public @Nullable LootBase blocksPowderSnowCauldron() {
        return get("blocks/powder_snow_cauldron");
    }

    @Override
    public @Nullable LootBase blocksPoweredRail() {
        return get("blocks/powered_rail");
    }

    @Override
    public @Nullable LootBase blocksPrismarine() {
        return get("blocks/prismarine");
    }

    @Override
    public @Nullable LootBase blocksPrismarineBrickSlab() {
        return get("blocks/prismarine_brick_slab");
    }

    @Override
    public @Nullable LootBase blocksPrismarineBrickStairs() {
        return get("blocks/prismarine_brick_stairs");
    }

    @Override
    public @Nullable LootBase blocksPrismarineBricks() {
        return get("blocks/prismarine_bricks");
    }

    @Override
    public @Nullable LootBase blocksPrismarineSlab() {
        return get("blocks/prismarine_slab");
    }

    @Override
    public @Nullable LootBase blocksPrismarineStairs() {
        return get("blocks/prismarine_stairs");
    }

    @Override
    public @Nullable LootBase blocksPrismarineWall() {
        return get("blocks/prismarine_wall");
    }

    @Override
    public @Nullable LootBase blocksPumpkin() {
        return get("blocks/pumpkin");
    }

    @Override
    public @Nullable LootBase blocksPumpkinStem() {
        return get("blocks/pumpkin_stem");
    }

    @Override
    public @Nullable LootBase blocksPurpleBanner() {
        return get("blocks/purple_banner");
    }

    @Override
    public @Nullable LootBase blocksPurpleBed() {
        return get("blocks/purple_bed");
    }

    @Override
    public @Nullable LootBase blocksPurpleCandle() {
        return get("blocks/purple_candle");
    }

    @Override
    public @Nullable LootBase blocksPurpleCandleCake() {
        return get("blocks/purple_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksPurpleCarpet() {
        return get("blocks/purple_carpet");
    }

    @Override
    public @Nullable LootBase blocksPurpleConcrete() {
        return get("blocks/purple_concrete");
    }

    @Override
    public @Nullable LootBase blocksPurpleConcretePowder() {
        return get("blocks/purple_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksPurpleGlazedTerracotta() {
        return get("blocks/purple_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksPurpleShulkerBox() {
        return get("blocks/purple_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksPurpleStainedGlass() {
        return get("blocks/purple_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksPurpleStainedGlassPane() {
        return get("blocks/purple_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksPurpleTerracotta() {
        return get("blocks/purple_terracotta");
    }

    @Override
    public @Nullable LootBase blocksPurpleWool() {
        return get("blocks/purple_wool");
    }

    @Override
    public @Nullable LootBase blocksPurpurBlock() {
        return get("blocks/purpur_block");
    }

    @Override
    public @Nullable LootBase blocksPurpurPillar() {
        return get("blocks/purpur_pillar");
    }

    @Override
    public @Nullable LootBase blocksPurpurSlab() {
        return get("blocks/purpur_slab");
    }

    @Override
    public @Nullable LootBase blocksPurpurStairs() {
        return get("blocks/purpur_stairs");
    }

    @Override
    public @Nullable LootBase blocksQuartzBlock() {
        return get("blocks/quartz_block");
    }

    @Override
    public @Nullable LootBase blocksQuartzBricks() {
        return get("blocks/quartz_bricks");
    }

    @Override
    public @Nullable LootBase blocksQuartzPillar() {
        return get("blocks/quartz_pillar");
    }

    @Override
    public @Nullable LootBase blocksQuartzSlab() {
        return get("blocks/quartz_slab");
    }

    @Override
    public @Nullable LootBase blocksQuartzStairs() {
        return get("blocks/quartz_stairs");
    }

    @Override
    public @Nullable LootBase blocksRail() {
        return get("blocks/rail");
    }

    @Override
    public @Nullable LootBase blocksRawCopperBlock() {
        return get("blocks/raw_copper_block");
    }

    @Override
    public @Nullable LootBase blocksRawGoldBlock() {
        return get("blocks/raw_gold_block");
    }

    @Override
    public @Nullable LootBase blocksRawIronBlock() {
        return get("blocks/raw_iron_block");
    }

    @Override
    public @Nullable LootBase blocksRedBanner() {
        return get("blocks/red_banner");
    }

    @Override
    public @Nullable LootBase blocksRedBed() {
        return get("blocks/red_bed");
    }

    @Override
    public @Nullable LootBase blocksRedCandle() {
        return get("blocks/red_candle");
    }

    @Override
    public @Nullable LootBase blocksRedCandleCake() {
        return get("blocks/red_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksRedCarpet() {
        return get("blocks/red_carpet");
    }

    @Override
    public @Nullable LootBase blocksRedConcrete() {
        return get("blocks/red_concrete");
    }

    @Override
    public @Nullable LootBase blocksRedConcretePowder() {
        return get("blocks/red_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksRedGlazedTerracotta() {
        return get("blocks/red_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksRedMushroom() {
        return get("blocks/red_mushroom");
    }

    @Override
    public @Nullable LootBase blocksRedMushroomBlock() {
        return get("blocks/red_mushroom_block");
    }

    @Override
    public @Nullable LootBase blocksRedNetherBrickSlab() {
        return get("blocks/red_nether_brick_slab");
    }

    @Override
    public @Nullable LootBase blocksRedNetherBrickStairs() {
        return get("blocks/red_nether_brick_stairs");
    }

    @Override
    public @Nullable LootBase blocksRedNetherBrickWall() {
        return get("blocks/red_nether_brick_wall");
    }

    @Override
    public @Nullable LootBase blocksRedNetherBricks() {
        return get("blocks/red_nether_bricks");
    }

    @Override
    public @Nullable LootBase blocksRedSand() {
        return get("blocks/red_sand");
    }

    @Override
    public @Nullable LootBase blocksRedSandstone() {
        return get("blocks/red_sandstone");
    }

    @Override
    public @Nullable LootBase blocksRedSandstoneSlab() {
        return get("blocks/red_sandstone_slab");
    }

    @Override
    public @Nullable LootBase blocksRedSandstoneStairs() {
        return get("blocks/red_sandstone_stairs");
    }

    @Override
    public @Nullable LootBase blocksRedSandstoneWall() {
        return get("blocks/red_sandstone_wall");
    }

    @Override
    public @Nullable LootBase blocksRedShulkerBox() {
        return get("blocks/red_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksRedStainedGlass() {
        return get("blocks/red_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksRedStainedGlassPane() {
        return get("blocks/red_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksRedTerracotta() {
        return get("blocks/red_terracotta");
    }

    @Override
    public @Nullable LootBase blocksRedTulip() {
        return get("blocks/red_tulip");
    }

    @Override
    public @Nullable LootBase blocksRedWool() {
        return get("blocks/red_wool");
    }

    @Override
    public @Nullable LootBase blocksRedstoneBlock() {
        return get("blocks/redstone_block");
    }

    @Override
    public @Nullable LootBase blocksRedstoneLamp() {
        return get("blocks/redstone_lamp");
    }

    @Override
    public @Nullable LootBase blocksRedstoneOre() {
        return get("blocks/redstone_ore");
    }

    @Override
    public @Nullable LootBase blocksRedstoneTorch() {
        return get("blocks/redstone_torch");
    }

    @Override
    public @Nullable LootBase blocksRedstoneWire() {
        return get("blocks/redstone_wire");
    }

    @Override
    public @Nullable LootBase blocksReinforcedDeepslate() {
        return get("blocks/reinforced_deepslate");
    }

    @Override
    public @Nullable LootBase blocksRepeater() {
        return get("blocks/repeater");
    }

    @Override
    public @Nullable LootBase blocksRespawnAnchor() {
        return get("blocks/respawn_anchor");
    }

    @Override
    public @Nullable LootBase blocksRootedDirt() {
        return get("blocks/rooted_dirt");
    }

    @Override
    public @Nullable LootBase blocksRoseBush() {
        return get("blocks/rose_bush");
    }

    @Override
    public @Nullable LootBase blocksSand() {
        return get("blocks/sand");
    }

    @Override
    public @Nullable LootBase blocksSandstone() {
        return get("blocks/sandstone");
    }

    @Override
    public @Nullable LootBase blocksSandstoneSlab() {
        return get("blocks/sandstone_slab");
    }

    @Override
    public @Nullable LootBase blocksSandstoneStairs() {
        return get("blocks/sandstone_stairs");
    }

    @Override
    public @Nullable LootBase blocksSandstoneWall() {
        return get("blocks/sandstone_wall");
    }

    @Override
    public @Nullable LootBase blocksScaffolding() {
        return get("blocks/scaffolding");
    }

    @Override
    public @Nullable LootBase blocksSculk() {
        return get("blocks/sculk");
    }

    @Override
    public @Nullable LootBase blocksSculkCatalyst() {
        return get("blocks/sculk_catalyst");
    }

    @Override
    public @Nullable LootBase blocksSculkSensor() {
        return get("blocks/sculk_sensor");
    }

    @Override
    public @Nullable LootBase blocksSculkShrieker() {
        return get("blocks/sculk_shrieker");
    }

    @Override
    public @Nullable LootBase blocksSculkVein() {
        return get("blocks/sculk_vein");
    }

    @Override
    public @Nullable LootBase blocksSeaLantern() {
        return get("blocks/sea_lantern");
    }

    @Override
    public @Nullable LootBase blocksSeaPickle() {
        return get("blocks/sea_pickle");
    }

    @Override
    public @Nullable LootBase blocksSeagrass() {
        return get("blocks/seagrass");
    }

    @Override
    public @Nullable LootBase blocksShortGrass() {
        return get("blocks/short_grass");
    }

    @Override
    public @Nullable LootBase blocksShroomlight() {
        return get("blocks/shroomlight");
    }

    @Override
    public @Nullable LootBase blocksShulkerBox() {
        return get("blocks/shulker_box");
    }

    @Override
    public @Nullable LootBase blocksSkeletonSkull() {
        return get("blocks/skeleton_skull");
    }

    @Override
    public @Nullable LootBase blocksSlimeBlock() {
        return get("blocks/slime_block");
    }

    @Override
    public @Nullable LootBase blocksSmallAmethystBud() {
        return get("blocks/small_amethyst_bud");
    }

    @Override
    public @Nullable LootBase blocksSmallDripleaf() {
        return get("blocks/small_dripleaf");
    }

    @Override
    public @Nullable LootBase blocksSmithingTable() {
        return get("blocks/smithing_table");
    }

    @Override
    public @Nullable LootBase blocksSmoker() {
        return get("blocks/smoker");
    }

    @Override
    public @Nullable LootBase blocksSmoothBasalt() {
        return get("blocks/smooth_basalt");
    }

    @Override
    public @Nullable LootBase blocksSmoothQuartz() {
        return get("blocks/smooth_quartz");
    }

    @Override
    public @Nullable LootBase blocksSmoothQuartzSlab() {
        return get("blocks/smooth_quartz_slab");
    }

    @Override
    public @Nullable LootBase blocksSmoothQuartzStairs() {
        return get("blocks/smooth_quartz_stairs");
    }

    @Override
    public @Nullable LootBase blocksSmoothRedSandstone() {
        return get("blocks/smooth_red_sandstone");
    }

    @Override
    public @Nullable LootBase blocksSmoothRedSandstoneSlab() {
        return get("blocks/smooth_red_sandstone_slab");
    }

    @Override
    public @Nullable LootBase blocksSmoothRedSandstoneStairs() {
        return get("blocks/smooth_red_sandstone_stairs");
    }

    @Override
    public @Nullable LootBase blocksSmoothSandstone() {
        return get("blocks/smooth_sandstone");
    }

    @Override
    public @Nullable LootBase blocksSmoothSandstoneSlab() {
        return get("blocks/smooth_sandstone_slab");
    }

    @Override
    public @Nullable LootBase blocksSmoothSandstoneStairs() {
        return get("blocks/smooth_sandstone_stairs");
    }

    @Override
    public @Nullable LootBase blocksSmoothStone() {
        return get("blocks/smooth_stone");
    }

    @Override
    public @Nullable LootBase blocksSmoothStoneSlab() {
        return get("blocks/smooth_stone_slab");
    }

    @Override
    public @Nullable LootBase blocksSnifferEgg() {
        return get("blocks/sniffer_egg");
    }

    @Override
    public @Nullable LootBase blocksSnow() {
        return get("blocks/snow");
    }

    @Override
    public @Nullable LootBase blocksSnowBlock() {
        return get("blocks/snow_block");
    }

    @Override
    public @Nullable LootBase blocksSoulCampfire() {
        return get("blocks/soul_campfire");
    }

    @Override
    public @Nullable LootBase blocksSoulFire() {
        return get("blocks/soul_fire");
    }

    @Override
    public @Nullable LootBase blocksSoulLantern() {
        return get("blocks/soul_lantern");
    }

    @Override
    public @Nullable LootBase blocksSoulSand() {
        return get("blocks/soul_sand");
    }

    @Override
    public @Nullable LootBase blocksSoulSoil() {
        return get("blocks/soul_soil");
    }

    @Override
    public @Nullable LootBase blocksSoulTorch() {
        return get("blocks/soul_torch");
    }

    @Override
    public @Nullable LootBase blocksSpawner() {
        return get("blocks/spawner");
    }

    @Override
    public @Nullable LootBase blocksSponge() {
        return get("blocks/sponge");
    }

    @Override
    public @Nullable LootBase blocksSporeBlossom() {
        return get("blocks/spore_blossom");
    }

    @Override
    public @Nullable LootBase blocksSpruceButton() {
        return get("blocks/spruce_button");
    }

    @Override
    public @Nullable LootBase blocksSpruceDoor() {
        return get("blocks/spruce_door");
    }

    @Override
    public @Nullable LootBase blocksSpruceFence() {
        return get("blocks/spruce_fence");
    }

    @Override
    public @Nullable LootBase blocksSpruceFenceGate() {
        return get("blocks/spruce_fence_gate");
    }

    @Override
    public @Nullable LootBase blocksSpruceHangingSign() {
        return get("blocks/spruce_hanging_sign");
    }

    @Override
    public @Nullable LootBase blocksSpruceLeaves() {
        return get("blocks/spruce_leaves");
    }

    @Override
    public @Nullable LootBase blocksSpruceLog() {
        return get("blocks/spruce_log");
    }

    @Override
    public @Nullable LootBase blocksSprucePlanks() {
        return get("blocks/spruce_planks");
    }

    @Override
    public @Nullable LootBase blocksSprucePressurePlate() {
        return get("blocks/spruce_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksSpruceSapling() {
        return get("blocks/spruce_sapling");
    }

    @Override
    public @Nullable LootBase blocksSpruceSign() {
        return get("blocks/spruce_sign");
    }

    @Override
    public @Nullable LootBase blocksSpruceSlab() {
        return get("blocks/spruce_slab");
    }

    @Override
    public @Nullable LootBase blocksSpruceStairs() {
        return get("blocks/spruce_stairs");
    }

    @Override
    public @Nullable LootBase blocksSpruceTrapdoor() {
        return get("blocks/spruce_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksSpruceWood() {
        return get("blocks/spruce_wood");
    }

    @Override
    public @Nullable LootBase blocksStickyPiston() {
        return get("blocks/sticky_piston");
    }

    @Override
    public @Nullable LootBase blocksStone() {
        return get("blocks/stone");
    }

    @Override
    public @Nullable LootBase blocksStoneBrickSlab() {
        return get("blocks/stone_brick_slab");
    }

    @Override
    public @Nullable LootBase blocksStoneBrickStairs() {
        return get("blocks/stone_brick_stairs");
    }

    @Override
    public @Nullable LootBase blocksStoneBrickWall() {
        return get("blocks/stone_brick_wall");
    }

    @Override
    public @Nullable LootBase blocksStoneBricks() {
        return get("blocks/stone_bricks");
    }

    @Override
    public @Nullable LootBase blocksStoneButton() {
        return get("blocks/stone_button");
    }

    @Override
    public @Nullable LootBase blocksStonePressurePlate() {
        return get("blocks/stone_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksStoneSlab() {
        return get("blocks/stone_slab");
    }

    @Override
    public @Nullable LootBase blocksStoneStairs() {
        return get("blocks/stone_stairs");
    }

    @Override
    public @Nullable LootBase blocksStonecutter() {
        return get("blocks/stonecutter");
    }

    @Override
    public @Nullable LootBase blocksStrippedAcaciaLog() {
        return get("blocks/stripped_acacia_log");
    }

    @Override
    public @Nullable LootBase blocksStrippedAcaciaWood() {
        return get("blocks/stripped_acacia_wood");
    }

    @Override
    public @Nullable LootBase blocksStrippedBambooBlock() {
        return get("blocks/stripped_bamboo_block");
    }

    @Override
    public @Nullable LootBase blocksStrippedBirchLog() {
        return get("blocks/stripped_birch_log");
    }

    @Override
    public @Nullable LootBase blocksStrippedBirchWood() {
        return get("blocks/stripped_birch_wood");
    }

    @Override
    public @Nullable LootBase blocksStrippedCherryLog() {
        return get("blocks/stripped_cherry_log");
    }

    @Override
    public @Nullable LootBase blocksStrippedCherryWood() {
        return get("blocks/stripped_cherry_wood");
    }

    @Override
    public @Nullable LootBase blocksStrippedCrimsonHyphae() {
        return get("blocks/stripped_crimson_hyphae");
    }

    @Override
    public @Nullable LootBase blocksStrippedCrimsonStem() {
        return get("blocks/stripped_crimson_stem");
    }

    @Override
    public @Nullable LootBase blocksStrippedDarkOakLog() {
        return get("blocks/stripped_dark_oak_log");
    }

    @Override
    public @Nullable LootBase blocksStrippedDarkOakWood() {
        return get("blocks/stripped_dark_oak_wood");
    }

    @Override
    public @Nullable LootBase blocksStrippedJungleLog() {
        return get("blocks/stripped_jungle_log");
    }

    @Override
    public @Nullable LootBase blocksStrippedJungleWood() {
        return get("blocks/stripped_jungle_wood");
    }

    @Override
    public @Nullable LootBase blocksStrippedMangroveLog() {
        return get("blocks/stripped_mangrove_log");
    }

    @Override
    public @Nullable LootBase blocksStrippedMangroveWood() {
        return get("blocks/stripped_mangrove_wood");
    }

    @Override
    public @Nullable LootBase blocksStrippedOakLog() {
        return get("blocks/stripped_oak_log");
    }

    @Override
    public @Nullable LootBase blocksStrippedOakWood() {
        return get("blocks/stripped_oak_wood");
    }

    @Override
    public @Nullable LootBase blocksStrippedSpruceLog() {
        return get("blocks/stripped_spruce_log");
    }

    @Override
    public @Nullable LootBase blocksStrippedSpruceWood() {
        return get("blocks/stripped_spruce_wood");
    }

    @Override
    public @Nullable LootBase blocksStrippedWarpedHyphae() {
        return get("blocks/stripped_warped_hyphae");
    }

    @Override
    public @Nullable LootBase blocksStrippedWarpedStem() {
        return get("blocks/stripped_warped_stem");
    }

    @Override
    public @Nullable LootBase blocksSugarCane() {
        return get("blocks/sugar_cane");
    }

    @Override
    public @Nullable LootBase blocksSunflower() {
        return get("blocks/sunflower");
    }

    @Override
    public @Nullable LootBase blocksSuspiciousGravel() {
        return get("blocks/suspicious_gravel");
    }

    @Override
    public @Nullable LootBase blocksSuspiciousSand() {
        return get("blocks/suspicious_sand");
    }

    @Override
    public @Nullable LootBase blocksSweetBerryBush() {
        return get("blocks/sweet_berry_bush");
    }

    @Override
    public @Nullable LootBase blocksTallGrass() {
        return get("blocks/tall_grass");
    }

    @Override
    public @Nullable LootBase blocksTallSeagrass() {
        return get("blocks/tall_seagrass");
    }

    @Override
    public @Nullable LootBase blocksTarget() {
        return get("blocks/target");
    }

    @Override
    public @Nullable LootBase blocksTerracotta() {
        return get("blocks/terracotta");
    }

    @Override
    public @Nullable LootBase blocksTintedGlass() {
        return get("blocks/tinted_glass");
    }

    @Override
    public @Nullable LootBase blocksTnt() {
        return get("blocks/tnt");
    }

    @Override
    public @Nullable LootBase blocksTorch() {
        return get("blocks/torch");
    }

    @Override
    public @Nullable LootBase blocksTorchflower() {
        return get("blocks/torchflower");
    }

    @Override
    public @Nullable LootBase blocksTorchflowerCrop() {
        return get("blocks/torchflower_crop");
    }

    @Override
    public @Nullable LootBase blocksTrappedChest() {
        return get("blocks/trapped_chest");
    }

    @Override
    public @Nullable LootBase blocksTrialSpawner() {
        return get("blocks/trial_spawner");
    }

    @Override
    public @Nullable LootBase blocksTripwire() {
        return get("blocks/tripwire");
    }

    @Override
    public @Nullable LootBase blocksTripwireHook() {
        return get("blocks/tripwire_hook");
    }

    @Override
    public @Nullable LootBase blocksTubeCoral() {
        return get("blocks/tube_coral");
    }

    @Override
    public @Nullable LootBase blocksTubeCoralBlock() {
        return get("blocks/tube_coral_block");
    }

    @Override
    public @Nullable LootBase blocksTubeCoralFan() {
        return get("blocks/tube_coral_fan");
    }

    @Override
    public @Nullable LootBase blocksTuff() {
        return get("blocks/tuff");
    }

    @Override
    public @Nullable LootBase blocksTuffBrickSlab() {
        return get("blocks/tuff_brick_slab");
    }

    @Override
    public @Nullable LootBase blocksTuffBrickStairs() {
        return get("blocks/tuff_brick_stairs");
    }

    @Override
    public @Nullable LootBase blocksTuffBrickWall() {
        return get("blocks/tuff_brick_wall");
    }

    @Override
    public @Nullable LootBase blocksTuffBricks() {
        return get("blocks/tuff_bricks");
    }

    @Override
    public @Nullable LootBase blocksTuffSlab() {
        return get("blocks/tuff_slab");
    }

    @Override
    public @Nullable LootBase blocksTuffStairs() {
        return get("blocks/tuff_stairs");
    }

    @Override
    public @Nullable LootBase blocksTuffWall() {
        return get("blocks/tuff_wall");
    }

    @Override
    public @Nullable LootBase blocksTurtleEgg() {
        return get("blocks/turtle_egg");
    }

    @Override
    public @Nullable LootBase blocksTwistingVines() {
        return get("blocks/twisting_vines");
    }

    @Override
    public @Nullable LootBase blocksTwistingVinesPlant() {
        return get("blocks/twisting_vines_plant");
    }

    @Override
    public @Nullable LootBase blocksVault() {
        return get("blocks/vault");
    }

    @Override
    public @Nullable LootBase blocksVerdantFroglight() {
        return get("blocks/verdant_froglight");
    }

    @Override
    public @Nullable LootBase blocksVine() {
        return get("blocks/vine");
    }

    @Override
    public @Nullable LootBase blocksWarpedButton() {
        return get("blocks/warped_button");
    }

    @Override
    public @Nullable LootBase blocksWarpedDoor() {
        return get("blocks/warped_door");
    }

    @Override
    public @Nullable LootBase blocksWarpedFence() {
        return get("blocks/warped_fence");
    }

    @Override
    public @Nullable LootBase blocksWarpedFenceGate() {
        return get("blocks/warped_fence_gate");
    }

    @Override
    public @Nullable LootBase blocksWarpedFungus() {
        return get("blocks/warped_fungus");
    }

    @Override
    public @Nullable LootBase blocksWarpedHangingSign() {
        return get("blocks/warped_hanging_sign");
    }

    @Override
    public @Nullable LootBase blocksWarpedHyphae() {
        return get("blocks/warped_hyphae");
    }

    @Override
    public @Nullable LootBase blocksWarpedNylium() {
        return get("blocks/warped_nylium");
    }

    @Override
    public @Nullable LootBase blocksWarpedPlanks() {
        return get("blocks/warped_planks");
    }

    @Override
    public @Nullable LootBase blocksWarpedPressurePlate() {
        return get("blocks/warped_pressure_plate");
    }

    @Override
    public @Nullable LootBase blocksWarpedRoots() {
        return get("blocks/warped_roots");
    }

    @Override
    public @Nullable LootBase blocksWarpedSign() {
        return get("blocks/warped_sign");
    }

    @Override
    public @Nullable LootBase blocksWarpedSlab() {
        return get("blocks/warped_slab");
    }

    @Override
    public @Nullable LootBase blocksWarpedStairs() {
        return get("blocks/warped_stairs");
    }

    @Override
    public @Nullable LootBase blocksWarpedStem() {
        return get("blocks/warped_stem");
    }

    @Override
    public @Nullable LootBase blocksWarpedTrapdoor() {
        return get("blocks/warped_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksWarpedWartBlock() {
        return get("blocks/warped_wart_block");
    }

    @Override
    public @Nullable LootBase blocksWaterCauldron() {
        return get("blocks/water_cauldron");
    }

    @Override
    public @Nullable LootBase blocksWaxedChiseledCopper() {
        return get("blocks/waxed_chiseled_copper");
    }

    @Override
    public @Nullable LootBase blocksWaxedCopperBlock() {
        return get("blocks/waxed_copper_block");
    }

    @Override
    public @Nullable LootBase blocksWaxedCopperBulb() {
        return get("blocks/waxed_copper_bulb");
    }

    @Override
    public @Nullable LootBase blocksWaxedCopperDoor() {
        return get("blocks/waxed_copper_door");
    }

    @Override
    public @Nullable LootBase blocksWaxedCopperGrate() {
        return get("blocks/waxed_copper_grate");
    }

    @Override
    public @Nullable LootBase blocksWaxedCopperTrapdoor() {
        return get("blocks/waxed_copper_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksWaxedCutCopper() {
        return get("blocks/waxed_cut_copper");
    }

    @Override
    public @Nullable LootBase blocksWaxedCutCopperSlab() {
        return get("blocks/waxed_cut_copper_slab");
    }

    @Override
    public @Nullable LootBase blocksWaxedCutCopperStairs() {
        return get("blocks/waxed_cut_copper_stairs");
    }

    @Override
    public @Nullable LootBase blocksWaxedExposedChiseledCopper() {
        return get("blocks/waxed_exposed_chiseled_copper");
    }

    @Override
    public @Nullable LootBase blocksWaxedExposedCopper() {
        return get("blocks/waxed_exposed_copper");
    }

    @Override
    public @Nullable LootBase blocksWaxedExposedCopperBulb() {
        return get("blocks/waxed_exposed_copper_bulb");
    }

    @Override
    public @Nullable LootBase blocksWaxedExposedCopperDoor() {
        return get("blocks/waxed_exposed_copper_door");
    }

    @Override
    public @Nullable LootBase blocksWaxedExposedCopperGrate() {
        return get("blocks/waxed_exposed_copper_grate");
    }

    @Override
    public @Nullable LootBase blocksWaxedExposedCopperTrapdoor() {
        return get("blocks/waxed_exposed_copper_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksWaxedExposedCutCopper() {
        return get("blocks/waxed_exposed_cut_copper");
    }

    @Override
    public @Nullable LootBase blocksWaxedExposedCutCopperSlab() {
        return get("blocks/waxed_exposed_cut_copper_slab");
    }

    @Override
    public @Nullable LootBase blocksWaxedExposedCutCopperStairs() {
        return get("blocks/waxed_exposed_cut_copper_stairs");
    }

    @Override
    public @Nullable LootBase blocksWaxedOxidizedChiseledCopper() {
        return get("blocks/waxed_oxidized_chiseled_copper");
    }

    @Override
    public @Nullable LootBase blocksWaxedOxidizedCopper() {
        return get("blocks/waxed_oxidized_copper");
    }

    @Override
    public @Nullable LootBase blocksWaxedOxidizedCopperBulb() {
        return get("blocks/waxed_oxidized_copper_bulb");
    }

    @Override
    public @Nullable LootBase blocksWaxedOxidizedCopperDoor() {
        return get("blocks/waxed_oxidized_copper_door");
    }

    @Override
    public @Nullable LootBase blocksWaxedOxidizedCopperGrate() {
        return get("blocks/waxed_oxidized_copper_grate");
    }

    @Override
    public @Nullable LootBase blocksWaxedOxidizedCopperTrapdoor() {
        return get("blocks/waxed_oxidized_copper_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksWaxedOxidizedCutCopper() {
        return get("blocks/waxed_oxidized_cut_copper");
    }

    @Override
    public @Nullable LootBase blocksWaxedOxidizedCutCopperSlab() {
        return get("blocks/waxed_oxidized_cut_copper_slab");
    }

    @Override
    public @Nullable LootBase blocksWaxedOxidizedCutCopperStairs() {
        return get("blocks/waxed_oxidized_cut_copper_stairs");
    }

    @Override
    public @Nullable LootBase blocksWaxedWeatheredChiseledCopper() {
        return get("blocks/waxed_weathered_chiseled_copper");
    }

    @Override
    public @Nullable LootBase blocksWaxedWeatheredCopper() {
        return get("blocks/waxed_weathered_copper");
    }

    @Override
    public @Nullable LootBase blocksWaxedWeatheredCopperBulb() {
        return get("blocks/waxed_weathered_copper_bulb");
    }

    @Override
    public @Nullable LootBase blocksWaxedWeatheredCopperDoor() {
        return get("blocks/waxed_weathered_copper_door");
    }

    @Override
    public @Nullable LootBase blocksWaxedWeatheredCopperGrate() {
        return get("blocks/waxed_weathered_copper_grate");
    }

    @Override
    public @Nullable LootBase blocksWaxedWeatheredCopperTrapdoor() {
        return get("blocks/waxed_weathered_copper_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksWaxedWeatheredCutCopper() {
        return get("blocks/waxed_weathered_cut_copper");
    }

    @Override
    public @Nullable LootBase blocksWaxedWeatheredCutCopperSlab() {
        return get("blocks/waxed_weathered_cut_copper_slab");
    }

    @Override
    public @Nullable LootBase blocksWaxedWeatheredCutCopperStairs() {
        return get("blocks/waxed_weathered_cut_copper_stairs");
    }

    @Override
    public @Nullable LootBase blocksWeatheredChiseledCopper() {
        return get("blocks/weathered_chiseled_copper");
    }

    @Override
    public @Nullable LootBase blocksWeatheredCopper() {
        return get("blocks/weathered_copper");
    }

    @Override
    public @Nullable LootBase blocksWeatheredCopperBulb() {
        return get("blocks/weathered_copper_bulb");
    }

    @Override
    public @Nullable LootBase blocksWeatheredCopperDoor() {
        return get("blocks/weathered_copper_door");
    }

    @Override
    public @Nullable LootBase blocksWeatheredCopperGrate() {
        return get("blocks/weathered_copper_grate");
    }

    @Override
    public @Nullable LootBase blocksWeatheredCopperTrapdoor() {
        return get("blocks/weathered_copper_trapdoor");
    }

    @Override
    public @Nullable LootBase blocksWeatheredCutCopper() {
        return get("blocks/weathered_cut_copper");
    }

    @Override
    public @Nullable LootBase blocksWeatheredCutCopperSlab() {
        return get("blocks/weathered_cut_copper_slab");
    }

    @Override
    public @Nullable LootBase blocksWeatheredCutCopperStairs() {
        return get("blocks/weathered_cut_copper_stairs");
    }

    @Override
    public @Nullable LootBase blocksWeepingVines() {
        return get("blocks/weeping_vines");
    }

    @Override
    public @Nullable LootBase blocksWeepingVinesPlant() {
        return get("blocks/weeping_vines_plant");
    }

    @Override
    public @Nullable LootBase blocksWetSponge() {
        return get("blocks/wet_sponge");
    }

    @Override
    public @Nullable LootBase blocksWheat() {
        return get("blocks/wheat");
    }

    @Override
    public @Nullable LootBase blocksWhiteBanner() {
        return get("blocks/white_banner");
    }

    @Override
    public @Nullable LootBase blocksWhiteBed() {
        return get("blocks/white_bed");
    }

    @Override
    public @Nullable LootBase blocksWhiteCandle() {
        return get("blocks/white_candle");
    }

    @Override
    public @Nullable LootBase blocksWhiteCandleCake() {
        return get("blocks/white_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksWhiteCarpet() {
        return get("blocks/white_carpet");
    }

    @Override
    public @Nullable LootBase blocksWhiteConcrete() {
        return get("blocks/white_concrete");
    }

    @Override
    public @Nullable LootBase blocksWhiteConcretePowder() {
        return get("blocks/white_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksWhiteGlazedTerracotta() {
        return get("blocks/white_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksWhiteShulkerBox() {
        return get("blocks/white_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksWhiteStainedGlass() {
        return get("blocks/white_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksWhiteStainedGlassPane() {
        return get("blocks/white_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksWhiteTerracotta() {
        return get("blocks/white_terracotta");
    }

    @Override
    public @Nullable LootBase blocksWhiteTulip() {
        return get("blocks/white_tulip");
    }

    @Override
    public @Nullable LootBase blocksWhiteWool() {
        return get("blocks/white_wool");
    }

    @Override
    public @Nullable LootBase blocksWitherRose() {
        return get("blocks/wither_rose");
    }

    @Override
    public @Nullable LootBase blocksWitherSkeletonSkull() {
        return get("blocks/wither_skeleton_skull");
    }

    @Override
    public @Nullable LootBase blocksYellowBanner() {
        return get("blocks/yellow_banner");
    }

    @Override
    public @Nullable LootBase blocksYellowBed() {
        return get("blocks/yellow_bed");
    }

    @Override
    public @Nullable LootBase blocksYellowCandle() {
        return get("blocks/yellow_candle");
    }

    @Override
    public @Nullable LootBase blocksYellowCandleCake() {
        return get("blocks/yellow_candle_cake");
    }

    @Override
    public @Nullable LootBase blocksYellowCarpet() {
        return get("blocks/yellow_carpet");
    }

    @Override
    public @Nullable LootBase blocksYellowConcrete() {
        return get("blocks/yellow_concrete");
    }

    @Override
    public @Nullable LootBase blocksYellowConcretePowder() {
        return get("blocks/yellow_concrete_powder");
    }

    @Override
    public @Nullable LootBase blocksYellowGlazedTerracotta() {
        return get("blocks/yellow_glazed_terracotta");
    }

    @Override
    public @Nullable LootBase blocksYellowShulkerBox() {
        return get("blocks/yellow_shulker_box");
    }

    @Override
    public @Nullable LootBase blocksYellowStainedGlass() {
        return get("blocks/yellow_stained_glass");
    }

    @Override
    public @Nullable LootBase blocksYellowStainedGlassPane() {
        return get("blocks/yellow_stained_glass_pane");
    }

    @Override
    public @Nullable LootBase blocksYellowTerracotta() {
        return get("blocks/yellow_terracotta");
    }

    @Override
    public @Nullable LootBase blocksYellowWool() {
        return get("blocks/yellow_wool");
    }

    @Override
    public @Nullable LootBase blocksZombieHead() {
        return get("blocks/zombie_head");
    }

    @Override
    public @Nullable LootBase chestsAbandonedMineshaft() {
        return get("chests/abandoned_mineshaft");
    }

    @Override
    public @Nullable LootBase chestsAncientCity() {
        return get("chests/ancient_city");
    }

    @Override
    public @Nullable LootBase chestsAncientCityIceBox() {
        return get("chests/ancient_city_ice_box");
    }

    @Override
    public @Nullable LootBase chestsBastionBridge() {
        return get("chests/bastion_bridge");
    }

    @Override
    public @Nullable LootBase chestsBastionHoglinStable() {
        return get("chests/bastion_hoglin_stable");
    }

    @Override
    public @Nullable LootBase chestsBastionOther() {
        return get("chests/bastion_other");
    }

    @Override
    public @Nullable LootBase chestsBastionTreasure() {
        return get("chests/bastion_treasure");
    }

    @Override
    public @Nullable LootBase chestsBuriedTreasure() {
        return get("chests/buried_treasure");
    }

    @Override
    public @Nullable LootBase chestsDesertPyramid() {
        return get("chests/desert_pyramid");
    }

    @Override
    public @Nullable LootBase chestsEndCityTreasure() {
        return get("chests/end_city_treasure");
    }

    @Override
    public @Nullable LootBase chestsIglooChest() {
        return get("chests/igloo_chest");
    }

    @Override
    public @Nullable LootBase chestsJungleTemple() {
        return get("chests/jungle_temple");
    }

    @Override
    public @Nullable LootBase chestsJungleTempleDispenser() {
        return get("chests/jungle_temple_dispenser");
    }

    @Override
    public @Nullable LootBase chestsNetherBridge() {
        return get("chests/nether_bridge");
    }

    @Override
    public @Nullable LootBase chestsPillagerOutpost() {
        return get("chests/pillager_outpost");
    }

    @Override
    public @Nullable LootBase chestsRuinedPortal() {
        return get("chests/ruined_portal");
    }

    @Override
    public @Nullable LootBase chestsShipwreckMap() {
        return get("chests/shipwreck_map");
    }

    @Override
    public @Nullable LootBase chestsShipwreckSupply() {
        return get("chests/shipwreck_supply");
    }

    @Override
    public @Nullable LootBase chestsShipwreckTreasure() {
        return get("chests/shipwreck_treasure");
    }

    @Override
    public @Nullable LootBase chestsSimpleDungeon() {
        return get("chests/simple_dungeon");
    }

    @Override
    public @Nullable LootBase chestsSpawnBonusChest() {
        return get("chests/spawn_bonus_chest");
    }

    @Override
    public @Nullable LootBase chestsStrongholdCorridor() {
        return get("chests/stronghold_corridor");
    }

    @Override
    public @Nullable LootBase chestsStrongholdCrossing() {
        return get("chests/stronghold_crossing");
    }

    @Override
    public @Nullable LootBase chestsStrongholdLibrary() {
        return get("chests/stronghold_library");
    }

    @Override
    public @Nullable LootBase chestsTrialChambersCorridor() {
        return get("chests/trial_chambers/corridor");
    }

    @Override
    public @Nullable LootBase chestsTrialChambersEntrance() {
        return get("chests/trial_chambers/entrance");
    }

    @Override
    public @Nullable LootBase chestsTrialChambersIntersection() {
        return get("chests/trial_chambers/intersection");
    }

    @Override
    public @Nullable LootBase chestsTrialChambersIntersectionBarrel() {
        return get("chests/trial_chambers/intersection_barrel");
    }

    @Override
    public @Nullable LootBase chestsTrialChambersReward() {
        return get("chests/trial_chambers/reward");
    }

    @Override
    public @Nullable LootBase chestsTrialChambersRewardCommon() {
        return get("chests/trial_chambers/reward_common");
    }

    @Override
    public @Nullable LootBase chestsTrialChambersRewardOminous() {
        return get("chests/trial_chambers/reward_ominous");
    }

    @Override
    public @Nullable LootBase chestsTrialChambersRewardOminousCommon() {
        return get("chests/trial_chambers/reward_ominous_common");
    }

    @Override
    public @Nullable LootBase chestsTrialChambersRewardOminousRare() {
        return get("chests/trial_chambers/reward_ominous_rare");
    }

    @Override
    public @Nullable LootBase chestsTrialChambersRewardOminousUnique() {
        return get("chests/trial_chambers/reward_ominous_unique");
    }

    @Override
    public @Nullable LootBase chestsTrialChambersRewardRare() {
        return get("chests/trial_chambers/reward_rare");
    }

    @Override
    public @Nullable LootBase chestsTrialChambersRewardUnique() {
        return get("chests/trial_chambers/reward_unique");
    }

    @Override
    public @Nullable LootBase chestsTrialChambersSupply() {
        return get("chests/trial_chambers/supply");
    }

    @Override
    public @Nullable LootBase chestsUnderwaterRuinBig() {
        return get("chests/underwater_ruin_big");
    }

    @Override
    public @Nullable LootBase chestsUnderwaterRuinSmall() {
        return get("chests/underwater_ruin_small");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageArmorer() {
        return get("chests/village/village_armorer");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageButcher() {
        return get("chests/village/village_butcher");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageCartographer() {
        return get("chests/village/village_cartographer");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageDesertHouse() {
        return get("chests/village/village_desert_house");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageFisher() {
        return get("chests/village/village_fisher");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageFletcher() {
        return get("chests/village/village_fletcher");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageMason() {
        return get("chests/village/village_mason");
    }

    @Override
    public @Nullable LootBase chestsVillageVillagePlainsHouse() {
        return get("chests/village/village_plains_house");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageSavannaHouse() {
        return get("chests/village/village_savanna_house");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageShepherd() {
        return get("chests/village/village_shepherd");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageSnowyHouse() {
        return get("chests/village/village_snowy_house");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageTaigaHouse() {
        return get("chests/village/village_taiga_house");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageTannery() {
        return get("chests/village/village_tannery");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageTemple() {
        return get("chests/village/village_temple");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageToolsmith() {
        return get("chests/village/village_toolsmith");
    }

    @Override
    public @Nullable LootBase chestsVillageVillageWeaponsmith() {
        return get("chests/village/village_weaponsmith");
    }

    @Override
    public @Nullable LootBase chestsWoodlandMansion() {
        return get("chests/woodland_mansion");
    }

    @Override
    public @Nullable LootBase dispensersTrialChambersChamber() {
        return get("dispensers/trial_chambers/chamber");
    }

    @Override
    public @Nullable LootBase dispensersTrialChambersCorridor() {
        return get("dispensers/trial_chambers/corridor");
    }

    @Override
    public @Nullable LootBase dispensersTrialChambersWater() {
        return get("dispensers/trial_chambers/water");
    }

    @Override
    public @Nullable LootBase entitiesAllay() {
        return get("entities/allay");
    }

    @Override
    public @Nullable LootBase entitiesArmadillo() {
        return get("entities/armadillo");
    }

    @Override
    public @Nullable LootBase entitiesArmorStand() {
        return get("entities/armor_stand");
    }

    @Override
    public @Nullable LootBase entitiesAxolotl() {
        return get("entities/axolotl");
    }

    @Override
    public @Nullable LootBase entitiesBat() {
        return get("entities/bat");
    }

    @Override
    public @Nullable LootBase entitiesBee() {
        return get("entities/bee");
    }

    @Override
    public @Nullable LootBase entitiesBlaze() {
        return get("entities/blaze");
    }

    @Override
    public @Nullable LootBase entitiesBogged() {
        return get("entities/bogged");
    }

    @Override
    public @Nullable LootBase entitiesBreeze() {
        return get("entities/breeze");
    }

    @Override
    public @Nullable LootBase entitiesCamel() {
        return get("entities/camel");
    }

    @Override
    public @Nullable LootBase entitiesCat() {
        return get("entities/cat");
    }

    @Override
    public @Nullable LootBase entitiesCaveSpider() {
        return get("entities/cave_spider");
    }

    @Override
    public @Nullable LootBase entitiesChicken() {
        return get("entities/chicken");
    }

    @Override
    public @Nullable LootBase entitiesCod() {
        return get("entities/cod");
    }

    @Override
    public @Nullable LootBase entitiesCow() {
        return get("entities/cow");
    }

    @Override
    public @Nullable LootBase entitiesCreeper() {
        return get("entities/creeper");
    }

    @Override
    public @Nullable LootBase entitiesDolphin() {
        return get("entities/dolphin");
    }

    @Override
    public @Nullable LootBase entitiesDonkey() {
        return get("entities/donkey");
    }

    @Override
    public @Nullable LootBase entitiesDrowned() {
        return get("entities/drowned");
    }

    @Override
    public @Nullable LootBase entitiesElderGuardian() {
        return get("entities/elder_guardian");
    }

    @Override
    public @Nullable LootBase entitiesEnderDragon() {
        return get("entities/ender_dragon");
    }

    @Override
    public @Nullable LootBase entitiesEnderman() {
        return get("entities/enderman");
    }

    @Override
    public @Nullable LootBase entitiesEndermite() {
        return get("entities/endermite");
    }

    @Override
    public @Nullable LootBase entitiesEvoker() {
        return get("entities/evoker");
    }

    @Override
    public @Nullable LootBase entitiesFox() {
        return get("entities/fox");
    }

    @Override
    public @Nullable LootBase entitiesFrog() {
        return get("entities/frog");
    }

    @Override
    public @Nullable LootBase entitiesGhast() {
        return get("entities/ghast");
    }

    @Override
    public @Nullable LootBase entitiesGiant() {
        return get("entities/giant");
    }

    @Override
    public @Nullable LootBase entitiesGlowSquid() {
        return get("entities/glow_squid");
    }

    @Override
    public @Nullable LootBase entitiesGoat() {
        return get("entities/goat");
    }

    @Override
    public @Nullable LootBase entitiesGuardian() {
        return get("entities/guardian");
    }

    @Override
    public @Nullable LootBase entitiesHoglin() {
        return get("entities/hoglin");
    }

    @Override
    public @Nullable LootBase entitiesHorse() {
        return get("entities/horse");
    }

    @Override
    public @Nullable LootBase entitiesHusk() {
        return get("entities/husk");
    }

    @Override
    public @Nullable LootBase entitiesIllusioner() {
        return get("entities/illusioner");
    }

    @Override
    public @Nullable LootBase entitiesIronGolem() {
        return get("entities/iron_golem");
    }

    @Override
    public @Nullable LootBase entitiesLlama() {
        return get("entities/llama");
    }

    @Override
    public @Nullable LootBase entitiesMagmaCube() {
        return get("entities/magma_cube");
    }

    @Override
    public @Nullable LootBase entitiesMooshroom() {
        return get("entities/mooshroom");
    }

    @Override
    public @Nullable LootBase entitiesMule() {
        return get("entities/mule");
    }

    @Override
    public @Nullable LootBase entitiesOcelot() {
        return get("entities/ocelot");
    }

    @Override
    public @Nullable LootBase entitiesPanda() {
        return get("entities/panda");
    }

    @Override
    public @Nullable LootBase entitiesParrot() {
        return get("entities/parrot");
    }

    @Override
    public @Nullable LootBase entitiesPhantom() {
        return get("entities/phantom");
    }

    @Override
    public @Nullable LootBase entitiesPig() {
        return get("entities/pig");
    }

    @Override
    public @Nullable LootBase entitiesPiglin() {
        return get("entities/piglin");
    }

    @Override
    public @Nullable LootBase entitiesPiglinBrute() {
        return get("entities/piglin_brute");
    }

    @Override
    public @Nullable LootBase entitiesPillager() {
        return get("entities/pillager");
    }

    @Override
    public @Nullable LootBase entitiesPlayer() {
        return get("entities/player");
    }

    @Override
    public @Nullable LootBase entitiesPolarBear() {
        return get("entities/polar_bear");
    }

    @Override
    public @Nullable LootBase entitiesPufferfish() {
        return get("entities/pufferfish");
    }

    @Override
    public @Nullable LootBase entitiesRabbit() {
        return get("entities/rabbit");
    }

    @Override
    public @Nullable LootBase entitiesRavager() {
        return get("entities/ravager");
    }

    @Override
    public @Nullable LootBase entitiesSalmon() {
        return get("entities/salmon");
    }

    @Override
    public @Nullable LootBase entitiesSheep() {
        return get("entities/sheep");
    }

    @Override
    public @Nullable LootBase entitiesSheepBlack() {
        return get("entities/sheep/black");
    }

    @Override
    public @Nullable LootBase entitiesSheepBlue() {
        return get("entities/sheep/blue");
    }

    @Override
    public @Nullable LootBase entitiesSheepBrown() {
        return get("entities/sheep/brown");
    }

    @Override
    public @Nullable LootBase entitiesSheepCyan() {
        return get("entities/sheep/cyan");
    }

    @Override
    public @Nullable LootBase entitiesSheepGray() {
        return get("entities/sheep/gray");
    }

    @Override
    public @Nullable LootBase entitiesSheepGreen() {
        return get("entities/sheep/green");
    }

    @Override
    public @Nullable LootBase entitiesSheepLightBlue() {
        return get("entities/sheep/light_blue");
    }

    @Override
    public @Nullable LootBase entitiesSheepLightGray() {
        return get("entities/sheep/light_gray");
    }

    @Override
    public @Nullable LootBase entitiesSheepLime() {
        return get("entities/sheep/lime");
    }

    @Override
    public @Nullable LootBase entitiesSheepMagenta() {
        return get("entities/sheep/magenta");
    }

    @Override
    public @Nullable LootBase entitiesSheepOrange() {
        return get("entities/sheep/orange");
    }

    @Override
    public @Nullable LootBase entitiesSheepPink() {
        return get("entities/sheep/pink");
    }

    @Override
    public @Nullable LootBase entitiesSheepPurple() {
        return get("entities/sheep/purple");
    }

    @Override
    public @Nullable LootBase entitiesSheepRed() {
        return get("entities/sheep/red");
    }

    @Override
    public @Nullable LootBase entitiesSheepWhite() {
        return get("entities/sheep/white");
    }

    @Override
    public @Nullable LootBase entitiesSheepYellow() {
        return get("entities/sheep/yellow");
    }

    @Override
    public @Nullable LootBase entitiesShulker() {
        return get("entities/shulker");
    }

    @Override
    public @Nullable LootBase entitiesSilverfish() {
        return get("entities/silverfish");
    }

    @Override
    public @Nullable LootBase entitiesSkeleton() {
        return get("entities/skeleton");
    }

    @Override
    public @Nullable LootBase entitiesSkeletonHorse() {
        return get("entities/skeleton_horse");
    }

    @Override
    public @Nullable LootBase entitiesSlime() {
        return get("entities/slime");
    }

    @Override
    public @Nullable LootBase entitiesSniffer() {
        return get("entities/sniffer");
    }

    @Override
    public @Nullable LootBase entitiesSnowGolem() {
        return get("entities/snow_golem");
    }

    @Override
    public @Nullable LootBase entitiesSpider() {
        return get("entities/spider");
    }

    @Override
    public @Nullable LootBase entitiesSquid() {
        return get("entities/squid");
    }

    @Override
    public @Nullable LootBase entitiesStray() {
        return get("entities/stray");
    }

    @Override
    public @Nullable LootBase entitiesStrider() {
        return get("entities/strider");
    }

    @Override
    public @Nullable LootBase entitiesTadpole() {
        return get("entities/tadpole");
    }

    @Override
    public @Nullable LootBase entitiesTraderLlama() {
        return get("entities/trader_llama");
    }

    @Override
    public @Nullable LootBase entitiesTropicalFish() {
        return get("entities/tropical_fish");
    }

    @Override
    public @Nullable LootBase entitiesTurtle() {
        return get("entities/turtle");
    }

    @Override
    public @Nullable LootBase entitiesVex() {
        return get("entities/vex");
    }

    @Override
    public @Nullable LootBase entitiesVillager() {
        return get("entities/villager");
    }

    @Override
    public @Nullable LootBase entitiesVindicator() {
        return get("entities/vindicator");
    }

    @Override
    public @Nullable LootBase entitiesWanderingTrader() {
        return get("entities/wandering_trader");
    }

    @Override
    public @Nullable LootBase entitiesWarden() {
        return get("entities/warden");
    }

    @Override
    public @Nullable LootBase entitiesWitch() {
        return get("entities/witch");
    }

    @Override
    public @Nullable LootBase entitiesWither() {
        return get("entities/wither");
    }

    @Override
    public @Nullable LootBase entitiesWitherSkeleton() {
        return get("entities/wither_skeleton");
    }

    @Override
    public @Nullable LootBase entitiesWolf() {
        return get("entities/wolf");
    }

    @Override
    public @Nullable LootBase entitiesZoglin() {
        return get("entities/zoglin");
    }

    @Override
    public @Nullable LootBase entitiesZombie() {
        return get("entities/zombie");
    }

    @Override
    public @Nullable LootBase entitiesZombieHorse() {
        return get("entities/zombie_horse");
    }

    @Override
    public @Nullable LootBase entitiesZombieVillager() {
        return get("entities/zombie_villager");
    }

    @Override
    public @Nullable LootBase entitiesZombifiedPiglin() {
        return get("entities/zombified_piglin");
    }

    @Override
    public @Nullable LootBase equipmentTrialChamber() {
        return get("equipment/trial_chamber");
    }

    @Override
    public @Nullable LootBase equipmentTrialChamberMelee() {
        return get("equipment/trial_chamber_melee");
    }

    @Override
    public @Nullable LootBase equipmentTrialChamberRanged() {
        return get("equipment/trial_chamber_ranged");
    }

    @Override
    public @Nullable LootBase gameplayCatMorningGift() {
        return get("gameplay/cat_morning_gift");
    }

    @Override
    public @Nullable LootBase gameplayFishing() {
        return get("gameplay/fishing");
    }

    @Override
    public @Nullable LootBase gameplayFishingFish() {
        return get("gameplay/fishing/fish");
    }

    @Override
    public @Nullable LootBase gameplayFishingJunk() {
        return get("gameplay/fishing/junk");
    }

    @Override
    public @Nullable LootBase gameplayFishingTreasure() {
        return get("gameplay/fishing/treasure");
    }

    @Override
    public @Nullable LootBase gameplayHeroOfTheVillageArmorerGift() {
        return get("gameplay/hero_of_the_village/armorer_gift");
    }

    @Override
    public @Nullable LootBase gameplayHeroOfTheVillageButcherGift() {
        return get("gameplay/hero_of_the_village/butcher_gift");
    }

    @Override
    public @Nullable LootBase gameplayHeroOfTheVillageCartographerGift() {
        return get("gameplay/hero_of_the_village/cartographer_gift");
    }

    @Override
    public @Nullable LootBase gameplayHeroOfTheVillageClericGift() {
        return get("gameplay/hero_of_the_village/cleric_gift");
    }

    @Override
    public @Nullable LootBase gameplayHeroOfTheVillageFarmerGift() {
        return get("gameplay/hero_of_the_village/farmer_gift");
    }

    @Override
    public @Nullable LootBase gameplayHeroOfTheVillageFishermanGift() {
        return get("gameplay/hero_of_the_village/fisherman_gift");
    }

    @Override
    public @Nullable LootBase gameplayHeroOfTheVillageFletcherGift() {
        return get("gameplay/hero_of_the_village/fletcher_gift");
    }

    @Override
    public @Nullable LootBase gameplayHeroOfTheVillageLeatherworkerGift() {
        return get("gameplay/hero_of_the_village/leatherworker_gift");
    }

    @Override
    public @Nullable LootBase gameplayHeroOfTheVillageLibrarianGift() {
        return get("gameplay/hero_of_the_village/librarian_gift");
    }

    @Override
    public @Nullable LootBase gameplayHeroOfTheVillageMasonGift() {
        return get("gameplay/hero_of_the_village/mason_gift");
    }

    @Override
    public @Nullable LootBase gameplayHeroOfTheVillageShepherdGift() {
        return get("gameplay/hero_of_the_village/shepherd_gift");
    }

    @Override
    public @Nullable LootBase gameplayHeroOfTheVillageToolsmithGift() {
        return get("gameplay/hero_of_the_village/toolsmith_gift");
    }

    @Override
    public @Nullable LootBase gameplayHeroOfTheVillageWeaponsmithGift() {
        return get("gameplay/hero_of_the_village/weaponsmith_gift");
    }

    @Override
    public @Nullable LootBase gameplayPandaSneeze() {
        return get("gameplay/panda_sneeze");
    }

    @Override
    public @Nullable LootBase gameplayPiglinBartering() {
        return get("gameplay/piglin_bartering");
    }

    @Override
    public @Nullable LootBase gameplaySnifferDigging() {
        return get("gameplay/sniffer_digging");
    }

    @Override
    public @Nullable LootBase potsTrialChambersCorridor() {
        return get("pots/trial_chambers/corridor");
    }

    @Override
    public @Nullable LootBase shearingBogged() {
        return get("shearing/bogged");
    }

    @Override
    public @Nullable LootBase spawnersOminousTrialChamberConsumables() {
        return get("spawners/ominous/trial_chamber/consumables");
    }

    @Override
    public @Nullable LootBase spawnersOminousTrialChamberKey() {
        return get("spawners/ominous/trial_chamber/key");
    }

    @Override
    public @Nullable LootBase spawnersTrialChamberConsumables() {
        return get("spawners/trial_chamber/consumables");
    }

    @Override
    public @Nullable LootBase spawnersTrialChamberItemsToDropWhenOminous() {
        return get("spawners/trial_chamber/items_to_drop_when_ominous");
    }

    @Override
    public @Nullable LootBase spawnersTrialChamberKey() {
        return get("spawners/trial_chamber/key");
    }

    private @Nullable LootBase get(@NotNull String id) {
        return MinecraftLoot.wrap(this.nexo, ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(id)), null);
    }

}
