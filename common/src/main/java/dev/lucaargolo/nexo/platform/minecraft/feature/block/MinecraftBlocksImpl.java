package dev.lucaargolo.nexo.platform.minecraft.feature.block;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.block.MinecraftBlocks;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public final class MinecraftBlocksImpl implements MinecraftBlocks {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftBlocksImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaButton() {
        return get("acacia_button");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaDoor() {
        return get("acacia_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaFence() {
        return get("acacia_fence");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaFenceGate() {
        return get("acacia_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaHangingSign() {
        return get("acacia_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaLeaves() {
        return get("acacia_leaves");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaLog() {
        return get("acacia_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaPlanks() {
        return get("acacia_planks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaPressurePlate() {
        return get("acacia_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaSapling() {
        return get("acacia_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaSign() {
        return get("acacia_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaSlab() {
        return get("acacia_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaStairs() {
        return get("acacia_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaTrapdoor() {
        return get("acacia_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaWallHangingSign() {
        return get("acacia_wall_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaWallSign() {
        return get("acacia_wall_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> acaciaWood() {
        return get("acacia_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> activatorRail() {
        return get("activator_rail");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> air() {
        return get("air");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> allium() {
        return get("allium");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> amethystBlock() {
        return get("amethyst_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> amethystCluster() {
        return get("amethyst_cluster");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> ancientDebris() {
        return get("ancient_debris");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> andesite() {
        return get("andesite");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> andesiteSlab() {
        return get("andesite_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> andesiteStairs() {
        return get("andesite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> andesiteWall() {
        return get("andesite_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> anvil() {
        return get("anvil");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> attachedMelonStem() {
        return get("attached_melon_stem");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> attachedPumpkinStem() {
        return get("attached_pumpkin_stem");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> azalea() {
        return get("azalea");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> azaleaLeaves() {
        return get("azalea_leaves");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> azureBluet() {
        return get("azure_bluet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bamboo() {
        return get("bamboo");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooBlock() {
        return get("bamboo_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooButton() {
        return get("bamboo_button");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooDoor() {
        return get("bamboo_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooFence() {
        return get("bamboo_fence");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooFenceGate() {
        return get("bamboo_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooHangingSign() {
        return get("bamboo_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooMosaic() {
        return get("bamboo_mosaic");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooMosaicSlab() {
        return get("bamboo_mosaic_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooMosaicStairs() {
        return get("bamboo_mosaic_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooPlanks() {
        return get("bamboo_planks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooPressurePlate() {
        return get("bamboo_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooSapling() {
        return get("bamboo_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooSign() {
        return get("bamboo_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooSlab() {
        return get("bamboo_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooStairs() {
        return get("bamboo_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooTrapdoor() {
        return get("bamboo_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooWallHangingSign() {
        return get("bamboo_wall_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bambooWallSign() {
        return get("bamboo_wall_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> barrel() {
        return get("barrel");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> barrier() {
        return get("barrier");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> basalt() {
        return get("basalt");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> beacon() {
        return get("beacon");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bedrock() {
        return get("bedrock");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> beeNest() {
        return get("bee_nest");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> beehive() {
        return get("beehive");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> beetroots() {
        return get("beetroots");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bell() {
        return get("bell");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bigDripleaf() {
        return get("big_dripleaf");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bigDripleafStem() {
        return get("big_dripleaf_stem");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchButton() {
        return get("birch_button");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchDoor() {
        return get("birch_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchFence() {
        return get("birch_fence");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchFenceGate() {
        return get("birch_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchHangingSign() {
        return get("birch_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchLeaves() {
        return get("birch_leaves");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchLog() {
        return get("birch_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchPlanks() {
        return get("birch_planks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchPressurePlate() {
        return get("birch_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchSapling() {
        return get("birch_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchSign() {
        return get("birch_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchSlab() {
        return get("birch_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchStairs() {
        return get("birch_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchTrapdoor() {
        return get("birch_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchWallHangingSign() {
        return get("birch_wall_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchWallSign() {
        return get("birch_wall_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> birchWood() {
        return get("birch_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackBanner() {
        return get("black_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackBed() {
        return get("black_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackCandle() {
        return get("black_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackCandleCake() {
        return get("black_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackCarpet() {
        return get("black_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackConcrete() {
        return get("black_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackConcretePowder() {
        return get("black_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackGlazedTerracotta() {
        return get("black_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackShulkerBox() {
        return get("black_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackStainedGlass() {
        return get("black_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackStainedGlassPane() {
        return get("black_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackTerracotta() {
        return get("black_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackWallBanner() {
        return get("black_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackWool() {
        return get("black_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackstone() {
        return get("blackstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackstoneSlab() {
        return get("blackstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackstoneStairs() {
        return get("blackstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blackstoneWall() {
        return get("blackstone_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blastFurnace() {
        return get("blast_furnace");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueBanner() {
        return get("blue_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueBed() {
        return get("blue_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueCandle() {
        return get("blue_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueCandleCake() {
        return get("blue_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueCarpet() {
        return get("blue_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueConcrete() {
        return get("blue_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueConcretePowder() {
        return get("blue_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueGlazedTerracotta() {
        return get("blue_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueIce() {
        return get("blue_ice");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueOrchid() {
        return get("blue_orchid");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueShulkerBox() {
        return get("blue_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueStainedGlass() {
        return get("blue_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueStainedGlassPane() {
        return get("blue_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueTerracotta() {
        return get("blue_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueWallBanner() {
        return get("blue_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> blueWool() {
        return get("blue_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> boneBlock() {
        return get("bone_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bookshelf() {
        return get("bookshelf");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brainCoral() {
        return get("brain_coral");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brainCoralBlock() {
        return get("brain_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brainCoralFan() {
        return get("brain_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brainCoralWallFan() {
        return get("brain_coral_wall_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brewingStand() {
        return get("brewing_stand");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brickSlab() {
        return get("brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brickStairs() {
        return get("brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brickWall() {
        return get("brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bricks() {
        return get("bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownBanner() {
        return get("brown_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownBed() {
        return get("brown_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownCandle() {
        return get("brown_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownCandleCake() {
        return get("brown_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownCarpet() {
        return get("brown_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownConcrete() {
        return get("brown_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownConcretePowder() {
        return get("brown_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownGlazedTerracotta() {
        return get("brown_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownMushroom() {
        return get("brown_mushroom");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownMushroomBlock() {
        return get("brown_mushroom_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownShulkerBox() {
        return get("brown_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownStainedGlass() {
        return get("brown_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownStainedGlassPane() {
        return get("brown_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownTerracotta() {
        return get("brown_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownWallBanner() {
        return get("brown_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> brownWool() {
        return get("brown_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bubbleColumn() {
        return get("bubble_column");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bubbleCoral() {
        return get("bubble_coral");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bubbleCoralBlock() {
        return get("bubble_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bubbleCoralFan() {
        return get("bubble_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> bubbleCoralWallFan() {
        return get("bubble_coral_wall_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> buddingAmethyst() {
        return get("budding_amethyst");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cactus() {
        return get("cactus");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cake() {
        return get("cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> calcite() {
        return get("calcite");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> calibratedSculkSensor() {
        return get("calibrated_sculk_sensor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> campfire() {
        return get("campfire");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> candle() {
        return get("candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> candleCake() {
        return get("candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> carrots() {
        return get("carrots");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cartographyTable() {
        return get("cartography_table");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> carvedPumpkin() {
        return get("carved_pumpkin");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cauldron() {
        return get("cauldron");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> caveAir() {
        return get("cave_air");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> caveVines() {
        return get("cave_vines");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> caveVinesPlant() {
        return get("cave_vines_plant");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chainCommandBlock() {
        return get("chain_command_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryButton() {
        return get("cherry_button");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryDoor() {
        return get("cherry_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryFence() {
        return get("cherry_fence");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryFenceGate() {
        return get("cherry_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryHangingSign() {
        return get("cherry_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryLeaves() {
        return get("cherry_leaves");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryLog() {
        return get("cherry_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryPlanks() {
        return get("cherry_planks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryPressurePlate() {
        return get("cherry_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherrySapling() {
        return get("cherry_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherrySign() {
        return get("cherry_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherrySlab() {
        return get("cherry_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryStairs() {
        return get("cherry_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryTrapdoor() {
        return get("cherry_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryWallHangingSign() {
        return get("cherry_wall_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryWallSign() {
        return get("cherry_wall_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cherryWood() {
        return get("cherry_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chest() {
        return get("chest");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chippedAnvil() {
        return get("chipped_anvil");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chiseledBookshelf() {
        return get("chiseled_bookshelf");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chiseledCopper() {
        return get("chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chiseledDeepslate() {
        return get("chiseled_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chiseledNetherBricks() {
        return get("chiseled_nether_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chiseledPolishedBlackstone() {
        return get("chiseled_polished_blackstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chiseledQuartzBlock() {
        return get("chiseled_quartz_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chiseledRedSandstone() {
        return get("chiseled_red_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chiseledSandstone() {
        return get("chiseled_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chiseledStoneBricks() {
        return get("chiseled_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chiseledTuff() {
        return get("chiseled_tuff");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chiseledTuffBricks() {
        return get("chiseled_tuff_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chorusFlower() {
        return get("chorus_flower");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> chorusPlant() {
        return get("chorus_plant");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> clay() {
        return get("clay");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> coalBlock() {
        return get("coal_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> coalOre() {
        return get("coal_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> coarseDirt() {
        return get("coarse_dirt");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cobbledDeepslate() {
        return get("cobbled_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cobbledDeepslateSlab() {
        return get("cobbled_deepslate_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cobbledDeepslateStairs() {
        return get("cobbled_deepslate_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cobbledDeepslateWall() {
        return get("cobbled_deepslate_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cobblestone() {
        return get("cobblestone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cobblestoneSlab() {
        return get("cobblestone_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cobblestoneStairs() {
        return get("cobblestone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cobblestoneWall() {
        return get("cobblestone_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cobweb() {
        return get("cobweb");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cocoa() {
        return get("cocoa");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> commandBlock() {
        return get("command_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> comparator() {
        return get("comparator");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> composter() {
        return get("composter");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> conduit() {
        return get("conduit");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> copperBlock() {
        return get("copper_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> copperBulb() {
        return get("copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> copperDoor() {
        return get("copper_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> copperGrate() {
        return get("copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> copperOre() {
        return get("copper_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> copperTrapdoor() {
        return get("copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cornflower() {
        return get("cornflower");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crackedDeepslateBricks() {
        return get("cracked_deepslate_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crackedDeepslateTiles() {
        return get("cracked_deepslate_tiles");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crackedNetherBricks() {
        return get("cracked_nether_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crackedPolishedBlackstoneBricks() {
        return get("cracked_polished_blackstone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crackedStoneBricks() {
        return get("cracked_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crafter() {
        return get("crafter");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> craftingTable() {
        return get("crafting_table");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> creeperHead() {
        return get("creeper_head");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> creeperWallHead() {
        return get("creeper_wall_head");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonButton() {
        return get("crimson_button");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonDoor() {
        return get("crimson_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonFence() {
        return get("crimson_fence");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonFenceGate() {
        return get("crimson_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonFungus() {
        return get("crimson_fungus");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonHangingSign() {
        return get("crimson_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonHyphae() {
        return get("crimson_hyphae");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonNylium() {
        return get("crimson_nylium");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonPlanks() {
        return get("crimson_planks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonPressurePlate() {
        return get("crimson_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonRoots() {
        return get("crimson_roots");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonSign() {
        return get("crimson_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonSlab() {
        return get("crimson_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonStairs() {
        return get("crimson_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonStem() {
        return get("crimson_stem");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonTrapdoor() {
        return get("crimson_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonWallHangingSign() {
        return get("crimson_wall_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> crimsonWallSign() {
        return get("crimson_wall_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cryingObsidian() {
        return get("crying_obsidian");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cutCopper() {
        return get("cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cutCopperSlab() {
        return get("cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cutCopperStairs() {
        return get("cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cutRedSandstone() {
        return get("cut_red_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cutRedSandstoneSlab() {
        return get("cut_red_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cutSandstone() {
        return get("cut_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cutSandstoneSlab() {
        return get("cut_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanBanner() {
        return get("cyan_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanBed() {
        return get("cyan_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanCandle() {
        return get("cyan_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanCandleCake() {
        return get("cyan_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanCarpet() {
        return get("cyan_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanConcrete() {
        return get("cyan_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanConcretePowder() {
        return get("cyan_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanGlazedTerracotta() {
        return get("cyan_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanShulkerBox() {
        return get("cyan_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanStainedGlass() {
        return get("cyan_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanStainedGlassPane() {
        return get("cyan_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanTerracotta() {
        return get("cyan_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanWallBanner() {
        return get("cyan_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> cyanWool() {
        return get("cyan_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> damagedAnvil() {
        return get("damaged_anvil");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> dandelion() {
        return get("dandelion");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakButton() {
        return get("dark_oak_button");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakDoor() {
        return get("dark_oak_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakFence() {
        return get("dark_oak_fence");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakFenceGate() {
        return get("dark_oak_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakHangingSign() {
        return get("dark_oak_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakLeaves() {
        return get("dark_oak_leaves");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakLog() {
        return get("dark_oak_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakPlanks() {
        return get("dark_oak_planks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakPressurePlate() {
        return get("dark_oak_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakSapling() {
        return get("dark_oak_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakSign() {
        return get("dark_oak_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakSlab() {
        return get("dark_oak_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakStairs() {
        return get("dark_oak_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakTrapdoor() {
        return get("dark_oak_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakWallHangingSign() {
        return get("dark_oak_wall_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakWallSign() {
        return get("dark_oak_wall_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkOakWood() {
        return get("dark_oak_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkPrismarine() {
        return get("dark_prismarine");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkPrismarineSlab() {
        return get("dark_prismarine_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> darkPrismarineStairs() {
        return get("dark_prismarine_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> daylightDetector() {
        return get("daylight_detector");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadBrainCoral() {
        return get("dead_brain_coral");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadBrainCoralBlock() {
        return get("dead_brain_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadBrainCoralFan() {
        return get("dead_brain_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadBrainCoralWallFan() {
        return get("dead_brain_coral_wall_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadBubbleCoral() {
        return get("dead_bubble_coral");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadBubbleCoralBlock() {
        return get("dead_bubble_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadBubbleCoralFan() {
        return get("dead_bubble_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadBubbleCoralWallFan() {
        return get("dead_bubble_coral_wall_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadBush() {
        return get("dead_bush");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadFireCoral() {
        return get("dead_fire_coral");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadFireCoralBlock() {
        return get("dead_fire_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadFireCoralFan() {
        return get("dead_fire_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadFireCoralWallFan() {
        return get("dead_fire_coral_wall_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadHornCoral() {
        return get("dead_horn_coral");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadHornCoralBlock() {
        return get("dead_horn_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadHornCoralFan() {
        return get("dead_horn_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadHornCoralWallFan() {
        return get("dead_horn_coral_wall_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadTubeCoral() {
        return get("dead_tube_coral");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadTubeCoralBlock() {
        return get("dead_tube_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadTubeCoralFan() {
        return get("dead_tube_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deadTubeCoralWallFan() {
        return get("dead_tube_coral_wall_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> decoratedPot() {
        return get("decorated_pot");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslate() {
        return get("deepslate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateBrickSlab() {
        return get("deepslate_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateBrickStairs() {
        return get("deepslate_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateBrickWall() {
        return get("deepslate_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateBricks() {
        return get("deepslate_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateCoalOre() {
        return get("deepslate_coal_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateCopperOre() {
        return get("deepslate_copper_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateDiamondOre() {
        return get("deepslate_diamond_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateEmeraldOre() {
        return get("deepslate_emerald_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateGoldOre() {
        return get("deepslate_gold_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateIronOre() {
        return get("deepslate_iron_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateLapisOre() {
        return get("deepslate_lapis_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateRedstoneOre() {
        return get("deepslate_redstone_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateTileSlab() {
        return get("deepslate_tile_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateTileStairs() {
        return get("deepslate_tile_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateTileWall() {
        return get("deepslate_tile_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> deepslateTiles() {
        return get("deepslate_tiles");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> detectorRail() {
        return get("detector_rail");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> diamondBlock() {
        return get("diamond_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> diamondOre() {
        return get("diamond_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> diorite() {
        return get("diorite");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> dioriteSlab() {
        return get("diorite_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> dioriteStairs() {
        return get("diorite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> dioriteWall() {
        return get("diorite_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> dirt() {
        return get("dirt");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> dirtPath() {
        return get("dirt_path");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> dispenser() {
        return get("dispenser");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> dragonEgg() {
        return get("dragon_egg");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> dragonHead() {
        return get("dragon_head");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> dragonWallHead() {
        return get("dragon_wall_head");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> driedKelpBlock() {
        return get("dried_kelp_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> dripstoneBlock() {
        return get("dripstone_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> dropper() {
        return get("dropper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> emeraldBlock() {
        return get("emerald_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> emeraldOre() {
        return get("emerald_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> enchantingTable() {
        return get("enchanting_table");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> endGateway() {
        return get("end_gateway");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> endPortal() {
        return get("end_portal");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> endPortalFrame() {
        return get("end_portal_frame");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> endRod() {
        return get("end_rod");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> endStone() {
        return get("end_stone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> endStoneBrickSlab() {
        return get("end_stone_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> endStoneBrickStairs() {
        return get("end_stone_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> endStoneBrickWall() {
        return get("end_stone_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> endStoneBricks() {
        return get("end_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> enderChest() {
        return get("ender_chest");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> exposedChiseledCopper() {
        return get("exposed_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> exposedCopper() {
        return get("exposed_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> exposedCopperBulb() {
        return get("exposed_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> exposedCopperDoor() {
        return get("exposed_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> exposedCopperGrate() {
        return get("exposed_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> exposedCopperTrapdoor() {
        return get("exposed_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> exposedCutCopper() {
        return get("exposed_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> exposedCutCopperSlab() {
        return get("exposed_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> exposedCutCopperStairs() {
        return get("exposed_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> farmland() {
        return get("farmland");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> fern() {
        return get("fern");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> fire() {
        return get("fire");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> fireCoral() {
        return get("fire_coral");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> fireCoralBlock() {
        return get("fire_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> fireCoralFan() {
        return get("fire_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> fireCoralWallFan() {
        return get("fire_coral_wall_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> fletchingTable() {
        return get("fletching_table");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> flowerPot() {
        return get("flower_pot");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> floweringAzalea() {
        return get("flowering_azalea");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> floweringAzaleaLeaves() {
        return get("flowering_azalea_leaves");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> frogspawn() {
        return get("frogspawn");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> frostedIce() {
        return get("frosted_ice");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> furnace() {
        return get("furnace");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> gildedBlackstone() {
        return get("gilded_blackstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> glass() {
        return get("glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> glassPane() {
        return get("glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> glowLichen() {
        return get("glow_lichen");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> glowstone() {
        return get("glowstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> goldBlock() {
        return get("gold_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> goldOre() {
        return get("gold_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> granite() {
        return get("granite");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> graniteSlab() {
        return get("granite_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> graniteStairs() {
        return get("granite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> graniteWall() {
        return get("granite_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grassBlock() {
        return get("grass_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> gravel() {
        return get("gravel");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayBanner() {
        return get("gray_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayBed() {
        return get("gray_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayCandle() {
        return get("gray_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayCandleCake() {
        return get("gray_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayCarpet() {
        return get("gray_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayConcrete() {
        return get("gray_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayConcretePowder() {
        return get("gray_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayGlazedTerracotta() {
        return get("gray_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayShulkerBox() {
        return get("gray_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayStainedGlass() {
        return get("gray_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayStainedGlassPane() {
        return get("gray_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayTerracotta() {
        return get("gray_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayWallBanner() {
        return get("gray_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grayWool() {
        return get("gray_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenBanner() {
        return get("green_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenBed() {
        return get("green_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenCandle() {
        return get("green_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenCandleCake() {
        return get("green_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenCarpet() {
        return get("green_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenConcrete() {
        return get("green_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenConcretePowder() {
        return get("green_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenGlazedTerracotta() {
        return get("green_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenShulkerBox() {
        return get("green_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenStainedGlass() {
        return get("green_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenStainedGlassPane() {
        return get("green_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenTerracotta() {
        return get("green_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenWallBanner() {
        return get("green_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> greenWool() {
        return get("green_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> grindstone() {
        return get("grindstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> hangingRoots() {
        return get("hanging_roots");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> hayBlock() {
        return get("hay_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> heavyCore() {
        return get("heavy_core");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> heavyWeightedPressurePlate() {
        return get("heavy_weighted_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> honeyBlock() {
        return get("honey_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> honeycombBlock() {
        return get("honeycomb_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> hopper() {
        return get("hopper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> hornCoral() {
        return get("horn_coral");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> hornCoralBlock() {
        return get("horn_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> hornCoralFan() {
        return get("horn_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> hornCoralWallFan() {
        return get("horn_coral_wall_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> ice() {
        return get("ice");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> infestedChiseledStoneBricks() {
        return get("infested_chiseled_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> infestedCobblestone() {
        return get("infested_cobblestone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> infestedCrackedStoneBricks() {
        return get("infested_cracked_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> infestedDeepslate() {
        return get("infested_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> infestedMossyStoneBricks() {
        return get("infested_mossy_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> infestedStone() {
        return get("infested_stone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> infestedStoneBricks() {
        return get("infested_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> ironBars() {
        return get("iron_bars");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> ironBlock() {
        return get("iron_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> ironChain() {
        return get("chain");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> ironDoor() {
        return get("iron_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> ironOre() {
        return get("iron_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> ironTrapdoor() {
        return get("iron_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jackOLantern() {
        return get("jack_o_lantern");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jigsaw() {
        return get("jigsaw");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jukebox() {
        return get("jukebox");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleButton() {
        return get("jungle_button");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleDoor() {
        return get("jungle_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleFence() {
        return get("jungle_fence");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleFenceGate() {
        return get("jungle_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleHangingSign() {
        return get("jungle_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleLeaves() {
        return get("jungle_leaves");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleLog() {
        return get("jungle_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> junglePlanks() {
        return get("jungle_planks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> junglePressurePlate() {
        return get("jungle_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleSapling() {
        return get("jungle_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleSign() {
        return get("jungle_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleSlab() {
        return get("jungle_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleStairs() {
        return get("jungle_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleTrapdoor() {
        return get("jungle_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleWallHangingSign() {
        return get("jungle_wall_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleWallSign() {
        return get("jungle_wall_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> jungleWood() {
        return get("jungle_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> kelp() {
        return get("kelp");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> kelpPlant() {
        return get("kelp_plant");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> ladder() {
        return get("ladder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lantern() {
        return get("lantern");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lapisBlock() {
        return get("lapis_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lapisOre() {
        return get("lapis_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> largeAmethystBud() {
        return get("large_amethyst_bud");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> largeFern() {
        return get("large_fern");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lava() {
        return get("lava");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lavaCauldron() {
        return get("lava_cauldron");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lectern() {
        return get("lectern");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lever() {
        return get("lever");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> light() {
        return get("light");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueBanner() {
        return get("light_blue_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueBed() {
        return get("light_blue_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueCandle() {
        return get("light_blue_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueCandleCake() {
        return get("light_blue_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueCarpet() {
        return get("light_blue_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueConcrete() {
        return get("light_blue_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueConcretePowder() {
        return get("light_blue_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueGlazedTerracotta() {
        return get("light_blue_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueShulkerBox() {
        return get("light_blue_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueStainedGlass() {
        return get("light_blue_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueStainedGlassPane() {
        return get("light_blue_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueTerracotta() {
        return get("light_blue_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueWallBanner() {
        return get("light_blue_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightBlueWool() {
        return get("light_blue_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayBanner() {
        return get("light_gray_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayBed() {
        return get("light_gray_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayCandle() {
        return get("light_gray_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayCandleCake() {
        return get("light_gray_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayCarpet() {
        return get("light_gray_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayConcrete() {
        return get("light_gray_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayConcretePowder() {
        return get("light_gray_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayGlazedTerracotta() {
        return get("light_gray_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayShulkerBox() {
        return get("light_gray_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayStainedGlass() {
        return get("light_gray_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayStainedGlassPane() {
        return get("light_gray_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayTerracotta() {
        return get("light_gray_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayWallBanner() {
        return get("light_gray_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightGrayWool() {
        return get("light_gray_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightWeightedPressurePlate() {
        return get("light_weighted_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lightningRod() {
        return get("lightning_rod");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lilac() {
        return get("lilac");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lilyOfTheValley() {
        return get("lily_of_the_valley");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lilyPad() {
        return get("lily_pad");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeBanner() {
        return get("lime_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeBed() {
        return get("lime_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeCandle() {
        return get("lime_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeCandleCake() {
        return get("lime_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeCarpet() {
        return get("lime_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeConcrete() {
        return get("lime_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeConcretePowder() {
        return get("lime_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeGlazedTerracotta() {
        return get("lime_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeShulkerBox() {
        return get("lime_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeStainedGlass() {
        return get("lime_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeStainedGlassPane() {
        return get("lime_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeTerracotta() {
        return get("lime_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeWallBanner() {
        return get("lime_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> limeWool() {
        return get("lime_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> lodestone() {
        return get("lodestone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> loom() {
        return get("loom");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaBanner() {
        return get("magenta_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaBed() {
        return get("magenta_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaCandle() {
        return get("magenta_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaCandleCake() {
        return get("magenta_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaCarpet() {
        return get("magenta_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaConcrete() {
        return get("magenta_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaConcretePowder() {
        return get("magenta_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaGlazedTerracotta() {
        return get("magenta_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaShulkerBox() {
        return get("magenta_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaStainedGlass() {
        return get("magenta_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaStainedGlassPane() {
        return get("magenta_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaTerracotta() {
        return get("magenta_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaWallBanner() {
        return get("magenta_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magentaWool() {
        return get("magenta_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> magmaBlock() {
        return get("magma_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveButton() {
        return get("mangrove_button");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveDoor() {
        return get("mangrove_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveFence() {
        return get("mangrove_fence");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveFenceGate() {
        return get("mangrove_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveHangingSign() {
        return get("mangrove_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveLeaves() {
        return get("mangrove_leaves");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveLog() {
        return get("mangrove_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangrovePlanks() {
        return get("mangrove_planks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangrovePressurePlate() {
        return get("mangrove_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangrovePropagule() {
        return get("mangrove_propagule");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveRoots() {
        return get("mangrove_roots");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveSign() {
        return get("mangrove_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveSlab() {
        return get("mangrove_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveStairs() {
        return get("mangrove_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveTrapdoor() {
        return get("mangrove_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveWallHangingSign() {
        return get("mangrove_wall_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveWallSign() {
        return get("mangrove_wall_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mangroveWood() {
        return get("mangrove_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mediumAmethystBud() {
        return get("medium_amethyst_bud");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> melon() {
        return get("melon");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> melonStem() {
        return get("melon_stem");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mossBlock() {
        return get("moss_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mossCarpet() {
        return get("moss_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mossyCobblestone() {
        return get("mossy_cobblestone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mossyCobblestoneSlab() {
        return get("mossy_cobblestone_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mossyCobblestoneStairs() {
        return get("mossy_cobblestone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mossyCobblestoneWall() {
        return get("mossy_cobblestone_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mossyStoneBrickSlab() {
        return get("mossy_stone_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mossyStoneBrickStairs() {
        return get("mossy_stone_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mossyStoneBrickWall() {
        return get("mossy_stone_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mossyStoneBricks() {
        return get("mossy_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> movingPiston() {
        return get("moving_piston");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mud() {
        return get("mud");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mudBrickSlab() {
        return get("mud_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mudBrickStairs() {
        return get("mud_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mudBrickWall() {
        return get("mud_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mudBricks() {
        return get("mud_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> muddyMangroveRoots() {
        return get("muddy_mangrove_roots");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mushroomStem() {
        return get("mushroom_stem");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> mycelium() {
        return get("mycelium");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> netherBrickFence() {
        return get("nether_brick_fence");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> netherBrickSlab() {
        return get("nether_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> netherBrickStairs() {
        return get("nether_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> netherBrickWall() {
        return get("nether_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> netherBricks() {
        return get("nether_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> netherGoldOre() {
        return get("nether_gold_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> netherPortal() {
        return get("nether_portal");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> netherQuartzOre() {
        return get("nether_quartz_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> netherSprouts() {
        return get("nether_sprouts");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> netherWart() {
        return get("nether_wart");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> netherWartBlock() {
        return get("nether_wart_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> netheriteBlock() {
        return get("netherite_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> netherrack() {
        return get("netherrack");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> noteBlock() {
        return get("note_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakButton() {
        return get("oak_button");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakDoor() {
        return get("oak_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakFence() {
        return get("oak_fence");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakFenceGate() {
        return get("oak_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakHangingSign() {
        return get("oak_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakLeaves() {
        return get("oak_leaves");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakLog() {
        return get("oak_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakPlanks() {
        return get("oak_planks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakPressurePlate() {
        return get("oak_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakSapling() {
        return get("oak_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakSign() {
        return get("oak_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakSlab() {
        return get("oak_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakStairs() {
        return get("oak_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakTrapdoor() {
        return get("oak_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakWallHangingSign() {
        return get("oak_wall_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakWallSign() {
        return get("oak_wall_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oakWood() {
        return get("oak_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> observer() {
        return get("observer");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> obsidian() {
        return get("obsidian");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> ochreFroglight() {
        return get("ochre_froglight");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeBanner() {
        return get("orange_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeBed() {
        return get("orange_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeCandle() {
        return get("orange_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeCandleCake() {
        return get("orange_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeCarpet() {
        return get("orange_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeConcrete() {
        return get("orange_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeConcretePowder() {
        return get("orange_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeGlazedTerracotta() {
        return get("orange_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeShulkerBox() {
        return get("orange_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeStainedGlass() {
        return get("orange_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeStainedGlassPane() {
        return get("orange_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeTerracotta() {
        return get("orange_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeTulip() {
        return get("orange_tulip");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeWallBanner() {
        return get("orange_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> orangeWool() {
        return get("orange_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oxeyeDaisy() {
        return get("oxeye_daisy");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oxidizedChiseledCopper() {
        return get("oxidized_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oxidizedCopper() {
        return get("oxidized_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oxidizedCopperBulb() {
        return get("oxidized_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oxidizedCopperDoor() {
        return get("oxidized_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oxidizedCopperGrate() {
        return get("oxidized_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oxidizedCopperTrapdoor() {
        return get("oxidized_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oxidizedCutCopper() {
        return get("oxidized_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oxidizedCutCopperSlab() {
        return get("oxidized_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> oxidizedCutCopperStairs() {
        return get("oxidized_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> packedIce() {
        return get("packed_ice");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> packedMud() {
        return get("packed_mud");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pearlescentFroglight() {
        return get("pearlescent_froglight");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> peony() {
        return get("peony");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> petrifiedOakSlab() {
        return get("petrified_oak_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> piglinHead() {
        return get("piglin_head");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> piglinWallHead() {
        return get("piglin_wall_head");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkBanner() {
        return get("pink_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkBed() {
        return get("pink_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkCandle() {
        return get("pink_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkCandleCake() {
        return get("pink_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkCarpet() {
        return get("pink_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkConcrete() {
        return get("pink_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkConcretePowder() {
        return get("pink_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkGlazedTerracotta() {
        return get("pink_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkPetals() {
        return get("pink_petals");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkShulkerBox() {
        return get("pink_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkStainedGlass() {
        return get("pink_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkStainedGlassPane() {
        return get("pink_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkTerracotta() {
        return get("pink_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkTulip() {
        return get("pink_tulip");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkWallBanner() {
        return get("pink_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pinkWool() {
        return get("pink_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> piston() {
        return get("piston");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pistonHead() {
        return get("piston_head");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pitcherCrop() {
        return get("pitcher_crop");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pitcherPlant() {
        return get("pitcher_plant");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> playerHead() {
        return get("player_head");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> playerWallHead() {
        return get("player_wall_head");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> podzol() {
        return get("podzol");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pointedDripstone() {
        return get("pointed_dripstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedAndesite() {
        return get("polished_andesite");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedAndesiteSlab() {
        return get("polished_andesite_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedAndesiteStairs() {
        return get("polished_andesite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedBasalt() {
        return get("polished_basalt");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedBlackstone() {
        return get("polished_blackstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedBlackstoneBrickSlab() {
        return get("polished_blackstone_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedBlackstoneBrickStairs() {
        return get("polished_blackstone_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedBlackstoneBrickWall() {
        return get("polished_blackstone_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedBlackstoneBricks() {
        return get("polished_blackstone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedBlackstoneButton() {
        return get("polished_blackstone_button");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedBlackstonePressurePlate() {
        return get("polished_blackstone_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedBlackstoneSlab() {
        return get("polished_blackstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedBlackstoneStairs() {
        return get("polished_blackstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedBlackstoneWall() {
        return get("polished_blackstone_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedDeepslate() {
        return get("polished_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedDeepslateSlab() {
        return get("polished_deepslate_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedDeepslateStairs() {
        return get("polished_deepslate_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedDeepslateWall() {
        return get("polished_deepslate_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedDiorite() {
        return get("polished_diorite");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedDioriteSlab() {
        return get("polished_diorite_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedDioriteStairs() {
        return get("polished_diorite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedGranite() {
        return get("polished_granite");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedGraniteSlab() {
        return get("polished_granite_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedGraniteStairs() {
        return get("polished_granite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedTuff() {
        return get("polished_tuff");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedTuffSlab() {
        return get("polished_tuff_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedTuffStairs() {
        return get("polished_tuff_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> polishedTuffWall() {
        return get("polished_tuff_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> poppy() {
        return get("poppy");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> potatoes() {
        return get("potatoes");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedAcaciaSapling() {
        return get("potted_acacia_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedAllium() {
        return get("potted_allium");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedAzaleaBush() {
        return get("potted_azalea_bush");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedAzureBluet() {
        return get("potted_azure_bluet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedBamboo() {
        return get("potted_bamboo");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedBirchSapling() {
        return get("potted_birch_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedBlueOrchid() {
        return get("potted_blue_orchid");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedBrownMushroom() {
        return get("potted_brown_mushroom");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedCactus() {
        return get("potted_cactus");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedCherrySapling() {
        return get("potted_cherry_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedCornflower() {
        return get("potted_cornflower");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedCrimsonFungus() {
        return get("potted_crimson_fungus");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedCrimsonRoots() {
        return get("potted_crimson_roots");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedDandelion() {
        return get("potted_dandelion");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedDarkOakSapling() {
        return get("potted_dark_oak_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedDeadBush() {
        return get("potted_dead_bush");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedFern() {
        return get("potted_fern");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedFloweringAzaleaBush() {
        return get("potted_flowering_azalea_bush");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedJungleSapling() {
        return get("potted_jungle_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedLilyOfTheValley() {
        return get("potted_lily_of_the_valley");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedMangrovePropagule() {
        return get("potted_mangrove_propagule");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedOakSapling() {
        return get("potted_oak_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedOrangeTulip() {
        return get("potted_orange_tulip");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedOxeyeDaisy() {
        return get("potted_oxeye_daisy");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedPinkTulip() {
        return get("potted_pink_tulip");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedPoppy() {
        return get("potted_poppy");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedRedMushroom() {
        return get("potted_red_mushroom");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedRedTulip() {
        return get("potted_red_tulip");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedSpruceSapling() {
        return get("potted_spruce_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedTorchflower() {
        return get("potted_torchflower");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedWarpedFungus() {
        return get("potted_warped_fungus");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedWarpedRoots() {
        return get("potted_warped_roots");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedWhiteTulip() {
        return get("potted_white_tulip");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pottedWitherRose() {
        return get("potted_wither_rose");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> powderSnow() {
        return get("powder_snow");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> powderSnowCauldron() {
        return get("powder_snow_cauldron");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> poweredRail() {
        return get("powered_rail");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> prismarine() {
        return get("prismarine");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> prismarineBrickSlab() {
        return get("prismarine_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> prismarineBrickStairs() {
        return get("prismarine_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> prismarineBricks() {
        return get("prismarine_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> prismarineSlab() {
        return get("prismarine_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> prismarineStairs() {
        return get("prismarine_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> prismarineWall() {
        return get("prismarine_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pumpkin() {
        return get("pumpkin");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> pumpkinStem() {
        return get("pumpkin_stem");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleBanner() {
        return get("purple_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleBed() {
        return get("purple_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleCandle() {
        return get("purple_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleCandleCake() {
        return get("purple_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleCarpet() {
        return get("purple_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleConcrete() {
        return get("purple_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleConcretePowder() {
        return get("purple_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleGlazedTerracotta() {
        return get("purple_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleShulkerBox() {
        return get("purple_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleStainedGlass() {
        return get("purple_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleStainedGlassPane() {
        return get("purple_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleTerracotta() {
        return get("purple_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleWallBanner() {
        return get("purple_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpleWool() {
        return get("purple_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpurBlock() {
        return get("purpur_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpurPillar() {
        return get("purpur_pillar");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpurSlab() {
        return get("purpur_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> purpurStairs() {
        return get("purpur_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> quartzBlock() {
        return get("quartz_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> quartzBricks() {
        return get("quartz_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> quartzPillar() {
        return get("quartz_pillar");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> quartzSlab() {
        return get("quartz_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> quartzStairs() {
        return get("quartz_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> rail() {
        return get("rail");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> rawCopperBlock() {
        return get("raw_copper_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> rawGoldBlock() {
        return get("raw_gold_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> rawIronBlock() {
        return get("raw_iron_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redBanner() {
        return get("red_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redBed() {
        return get("red_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redCandle() {
        return get("red_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redCandleCake() {
        return get("red_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redCarpet() {
        return get("red_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redConcrete() {
        return get("red_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redConcretePowder() {
        return get("red_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redGlazedTerracotta() {
        return get("red_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redMushroom() {
        return get("red_mushroom");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redMushroomBlock() {
        return get("red_mushroom_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redNetherBrickSlab() {
        return get("red_nether_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redNetherBrickStairs() {
        return get("red_nether_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redNetherBrickWall() {
        return get("red_nether_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redNetherBricks() {
        return get("red_nether_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redSand() {
        return get("red_sand");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redSandstone() {
        return get("red_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redSandstoneSlab() {
        return get("red_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redSandstoneStairs() {
        return get("red_sandstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redSandstoneWall() {
        return get("red_sandstone_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redShulkerBox() {
        return get("red_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redStainedGlass() {
        return get("red_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redStainedGlassPane() {
        return get("red_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redTerracotta() {
        return get("red_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redTulip() {
        return get("red_tulip");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redWallBanner() {
        return get("red_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redWool() {
        return get("red_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redstoneBlock() {
        return get("redstone_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redstoneLamp() {
        return get("redstone_lamp");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redstoneOre() {
        return get("redstone_ore");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redstoneTorch() {
        return get("redstone_torch");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redstoneWallTorch() {
        return get("redstone_wall_torch");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> redstoneWire() {
        return get("redstone_wire");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> reinforcedDeepslate() {
        return get("reinforced_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> repeater() {
        return get("repeater");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> repeatingCommandBlock() {
        return get("repeating_command_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> respawnAnchor() {
        return get("respawn_anchor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> rootedDirt() {
        return get("rooted_dirt");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> roseBush() {
        return get("rose_bush");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sand() {
        return get("sand");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sandstone() {
        return get("sandstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sandstoneSlab() {
        return get("sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sandstoneStairs() {
        return get("sandstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sandstoneWall() {
        return get("sandstone_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> scaffolding() {
        return get("scaffolding");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sculk() {
        return get("sculk");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sculkCatalyst() {
        return get("sculk_catalyst");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sculkSensor() {
        return get("sculk_sensor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sculkShrieker() {
        return get("sculk_shrieker");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sculkVein() {
        return get("sculk_vein");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> seaLantern() {
        return get("sea_lantern");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> seaPickle() {
        return get("sea_pickle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> seagrass() {
        return get("seagrass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> shortGrass() {
        return get("short_grass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> shroomlight() {
        return get("shroomlight");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> shulkerBox() {
        return get("shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> skeletonSkull() {
        return get("skeleton_skull");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> skeletonWallSkull() {
        return get("skeleton_wall_skull");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> slimeBlock() {
        return get("slime_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smallAmethystBud() {
        return get("small_amethyst_bud");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smallDripleaf() {
        return get("small_dripleaf");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smithingTable() {
        return get("smithing_table");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smoker() {
        return get("smoker");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smoothBasalt() {
        return get("smooth_basalt");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smoothQuartz() {
        return get("smooth_quartz");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smoothQuartzSlab() {
        return get("smooth_quartz_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smoothQuartzStairs() {
        return get("smooth_quartz_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smoothRedSandstone() {
        return get("smooth_red_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smoothRedSandstoneSlab() {
        return get("smooth_red_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smoothRedSandstoneStairs() {
        return get("smooth_red_sandstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smoothSandstone() {
        return get("smooth_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smoothSandstoneSlab() {
        return get("smooth_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smoothSandstoneStairs() {
        return get("smooth_sandstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smoothStone() {
        return get("smooth_stone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> smoothStoneSlab() {
        return get("smooth_stone_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> snifferEgg() {
        return get("sniffer_egg");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> snow() {
        return get("snow");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> snowBlock() {
        return get("snow_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> soulCampfire() {
        return get("soul_campfire");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> soulFire() {
        return get("soul_fire");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> soulLantern() {
        return get("soul_lantern");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> soulSand() {
        return get("soul_sand");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> soulSoil() {
        return get("soul_soil");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> soulTorch() {
        return get("soul_torch");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> soulWallTorch() {
        return get("soul_wall_torch");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spawner() {
        return get("spawner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sponge() {
        return get("sponge");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sporeBlossom() {
        return get("spore_blossom");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceButton() {
        return get("spruce_button");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceDoor() {
        return get("spruce_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceFence() {
        return get("spruce_fence");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceFenceGate() {
        return get("spruce_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceHangingSign() {
        return get("spruce_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceLeaves() {
        return get("spruce_leaves");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceLog() {
        return get("spruce_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sprucePlanks() {
        return get("spruce_planks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sprucePressurePlate() {
        return get("spruce_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceSapling() {
        return get("spruce_sapling");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceSign() {
        return get("spruce_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceSlab() {
        return get("spruce_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceStairs() {
        return get("spruce_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceTrapdoor() {
        return get("spruce_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceWallHangingSign() {
        return get("spruce_wall_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceWallSign() {
        return get("spruce_wall_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> spruceWood() {
        return get("spruce_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> stickyPiston() {
        return get("sticky_piston");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> stone() {
        return get("stone");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> stoneBrickSlab() {
        return get("stone_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> stoneBrickStairs() {
        return get("stone_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> stoneBrickWall() {
        return get("stone_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> stoneBricks() {
        return get("stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> stoneButton() {
        return get("stone_button");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> stonePressurePlate() {
        return get("stone_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> stoneSlab() {
        return get("stone_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> stoneStairs() {
        return get("stone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> stonecutter() {
        return get("stonecutter");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedAcaciaLog() {
        return get("stripped_acacia_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedAcaciaWood() {
        return get("stripped_acacia_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedBambooBlock() {
        return get("stripped_bamboo_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedBirchLog() {
        return get("stripped_birch_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedBirchWood() {
        return get("stripped_birch_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedCherryLog() {
        return get("stripped_cherry_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedCherryWood() {
        return get("stripped_cherry_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedCrimsonHyphae() {
        return get("stripped_crimson_hyphae");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedCrimsonStem() {
        return get("stripped_crimson_stem");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedDarkOakLog() {
        return get("stripped_dark_oak_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedDarkOakWood() {
        return get("stripped_dark_oak_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedJungleLog() {
        return get("stripped_jungle_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedJungleWood() {
        return get("stripped_jungle_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedMangroveLog() {
        return get("stripped_mangrove_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedMangroveWood() {
        return get("stripped_mangrove_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedOakLog() {
        return get("stripped_oak_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedOakWood() {
        return get("stripped_oak_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedSpruceLog() {
        return get("stripped_spruce_log");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedSpruceWood() {
        return get("stripped_spruce_wood");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedWarpedHyphae() {
        return get("stripped_warped_hyphae");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> strippedWarpedStem() {
        return get("stripped_warped_stem");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> structureBlock() {
        return get("structure_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> structureVoid() {
        return get("structure_void");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sugarCane() {
        return get("sugar_cane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sunflower() {
        return get("sunflower");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> suspiciousGravel() {
        return get("suspicious_gravel");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> suspiciousSand() {
        return get("suspicious_sand");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> sweetBerryBush() {
        return get("sweet_berry_bush");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tallGrass() {
        return get("tall_grass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tallSeagrass() {
        return get("tall_seagrass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> target() {
        return get("target");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> terracotta() {
        return get("terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tintedGlass() {
        return get("tinted_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tnt() {
        return get("tnt");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> torch() {
        return get("torch");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> torchflower() {
        return get("torchflower");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> torchflowerCrop() {
        return get("torchflower_crop");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> trappedChest() {
        return get("trapped_chest");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> trialSpawner() {
        return get("trial_spawner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tripwire() {
        return get("tripwire");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tripwireHook() {
        return get("tripwire_hook");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tubeCoral() {
        return get("tube_coral");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tubeCoralBlock() {
        return get("tube_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tubeCoralFan() {
        return get("tube_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tubeCoralWallFan() {
        return get("tube_coral_wall_fan");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tuff() {
        return get("tuff");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tuffBrickSlab() {
        return get("tuff_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tuffBrickStairs() {
        return get("tuff_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tuffBrickWall() {
        return get("tuff_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tuffBricks() {
        return get("tuff_bricks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tuffSlab() {
        return get("tuff_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tuffStairs() {
        return get("tuff_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> tuffWall() {
        return get("tuff_wall");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> turtleEgg() {
        return get("turtle_egg");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> twistingVines() {
        return get("twisting_vines");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> twistingVinesPlant() {
        return get("twisting_vines_plant");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> vault() {
        return get("vault");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> verdantFroglight() {
        return get("verdant_froglight");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> vine() {
        return get("vine");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> voidAir() {
        return get("void_air");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> wallTorch() {
        return get("wall_torch");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedButton() {
        return get("warped_button");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedDoor() {
        return get("warped_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedFence() {
        return get("warped_fence");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedFenceGate() {
        return get("warped_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedFungus() {
        return get("warped_fungus");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedHangingSign() {
        return get("warped_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedHyphae() {
        return get("warped_hyphae");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedNylium() {
        return get("warped_nylium");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedPlanks() {
        return get("warped_planks");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedPressurePlate() {
        return get("warped_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedRoots() {
        return get("warped_roots");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedSign() {
        return get("warped_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedSlab() {
        return get("warped_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedStairs() {
        return get("warped_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedStem() {
        return get("warped_stem");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedTrapdoor() {
        return get("warped_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedWallHangingSign() {
        return get("warped_wall_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedWallSign() {
        return get("warped_wall_sign");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> warpedWartBlock() {
        return get("warped_wart_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> water() {
        return get("water");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waterCauldron() {
        return get("water_cauldron");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedChiseledCopper() {
        return get("waxed_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedCopperBlock() {
        return get("waxed_copper_block");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedCopperBulb() {
        return get("waxed_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedCopperDoor() {
        return get("waxed_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedCopperGrate() {
        return get("waxed_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedCopperTrapdoor() {
        return get("waxed_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedCutCopper() {
        return get("waxed_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedCutCopperSlab() {
        return get("waxed_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedCutCopperStairs() {
        return get("waxed_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedExposedChiseledCopper() {
        return get("waxed_exposed_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedExposedCopper() {
        return get("waxed_exposed_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedExposedCopperBulb() {
        return get("waxed_exposed_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedExposedCopperDoor() {
        return get("waxed_exposed_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedExposedCopperGrate() {
        return get("waxed_exposed_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedExposedCopperTrapdoor() {
        return get("waxed_exposed_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedExposedCutCopper() {
        return get("waxed_exposed_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedExposedCutCopperSlab() {
        return get("waxed_exposed_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedExposedCutCopperStairs() {
        return get("waxed_exposed_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedOxidizedChiseledCopper() {
        return get("waxed_oxidized_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopper() {
        return get("waxed_oxidized_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperBulb() {
        return get("waxed_oxidized_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperDoor() {
        return get("waxed_oxidized_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperGrate() {
        return get("waxed_oxidized_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedOxidizedCopperTrapdoor() {
        return get("waxed_oxidized_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopper() {
        return get("waxed_oxidized_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopperSlab() {
        return get("waxed_oxidized_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedOxidizedCutCopperStairs() {
        return get("waxed_oxidized_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedWeatheredChiseledCopper() {
        return get("waxed_weathered_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopper() {
        return get("waxed_weathered_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperBulb() {
        return get("waxed_weathered_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperDoor() {
        return get("waxed_weathered_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperGrate() {
        return get("waxed_weathered_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedWeatheredCopperTrapdoor() {
        return get("waxed_weathered_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopper() {
        return get("waxed_weathered_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopperSlab() {
        return get("waxed_weathered_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> waxedWeatheredCutCopperStairs() {
        return get("waxed_weathered_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> weatheredChiseledCopper() {
        return get("weathered_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> weatheredCopper() {
        return get("weathered_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> weatheredCopperBulb() {
        return get("weathered_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> weatheredCopperDoor() {
        return get("weathered_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> weatheredCopperGrate() {
        return get("weathered_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> weatheredCopperTrapdoor() {
        return get("weathered_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> weatheredCutCopper() {
        return get("weathered_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> weatheredCutCopperSlab() {
        return get("weathered_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> weatheredCutCopperStairs() {
        return get("weathered_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> weepingVines() {
        return get("weeping_vines");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> weepingVinesPlant() {
        return get("weeping_vines_plant");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> wetSponge() {
        return get("wet_sponge");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> wheat() {
        return get("wheat");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteBanner() {
        return get("white_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteBed() {
        return get("white_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteCandle() {
        return get("white_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteCandleCake() {
        return get("white_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteCarpet() {
        return get("white_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteConcrete() {
        return get("white_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteConcretePowder() {
        return get("white_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteGlazedTerracotta() {
        return get("white_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteShulkerBox() {
        return get("white_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteStainedGlass() {
        return get("white_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteStainedGlassPane() {
        return get("white_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteTerracotta() {
        return get("white_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteTulip() {
        return get("white_tulip");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteWallBanner() {
        return get("white_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> whiteWool() {
        return get("white_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> witherRose() {
        return get("wither_rose");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> witherSkeletonSkull() {
        return get("wither_skeleton_skull");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> witherSkeletonWallSkull() {
        return get("wither_skeleton_wall_skull");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowBanner() {
        return get("yellow_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowBed() {
        return get("yellow_bed");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowCandle() {
        return get("yellow_candle");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowCandleCake() {
        return get("yellow_candle_cake");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowCarpet() {
        return get("yellow_carpet");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowConcrete() {
        return get("yellow_concrete");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowConcretePowder() {
        return get("yellow_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowGlazedTerracotta() {
        return get("yellow_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowShulkerBox() {
        return get("yellow_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowStainedGlass() {
        return get("yellow_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowStainedGlassPane() {
        return get("yellow_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowTerracotta() {
        return get("yellow_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowWallBanner() {
        return get("yellow_wall_banner");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> yellowWool() {
        return get("yellow_wool");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> zombieHead() {
        return get("zombie_head");
    }

    @Override
    public @NotNull Feature.Identity<BlockBase> zombieWallHead() {
        return get("zombie_wall_head");
    }

    private @NotNull Feature.Identity<BlockBase> get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", id));
    }

}
