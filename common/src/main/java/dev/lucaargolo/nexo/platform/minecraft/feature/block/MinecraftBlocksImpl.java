package dev.lucaargolo.nexo.platform.minecraft.feature.block;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.block.BlockBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.block.MinecraftBlocks;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftBlocksImpl implements MinecraftBlocks {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftBlocksImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable BlockBase acaciaButton() {
        return get("acacia_button");
    }

    @Override
    public @Nullable BlockBase acaciaDoor() {
        return get("acacia_door");
    }

    @Override
    public @Nullable BlockBase acaciaFence() {
        return get("acacia_fence");
    }

    @Override
    public @Nullable BlockBase acaciaFenceGate() {
        return get("acacia_fence_gate");
    }

    @Override
    public @Nullable BlockBase acaciaHangingSign() {
        return get("acacia_hanging_sign");
    }

    @Override
    public @Nullable BlockBase acaciaLeaves() {
        return get("acacia_leaves");
    }

    @Override
    public @Nullable BlockBase acaciaLog() {
        return get("acacia_log");
    }

    @Override
    public @Nullable BlockBase acaciaPlanks() {
        return get("acacia_planks");
    }

    @Override
    public @Nullable BlockBase acaciaPressurePlate() {
        return get("acacia_pressure_plate");
    }

    @Override
    public @Nullable BlockBase acaciaSapling() {
        return get("acacia_sapling");
    }

    @Override
    public @Nullable BlockBase acaciaSign() {
        return get("acacia_sign");
    }

    @Override
    public @Nullable BlockBase acaciaSlab() {
        return get("acacia_slab");
    }

    @Override
    public @Nullable BlockBase acaciaStairs() {
        return get("acacia_stairs");
    }

    @Override
    public @Nullable BlockBase acaciaTrapdoor() {
        return get("acacia_trapdoor");
    }

    @Override
    public @Nullable BlockBase acaciaWallHangingSign() {
        return get("acacia_wall_hanging_sign");
    }

    @Override
    public @Nullable BlockBase acaciaWallSign() {
        return get("acacia_wall_sign");
    }

    @Override
    public @Nullable BlockBase acaciaWood() {
        return get("acacia_wood");
    }

    @Override
    public @Nullable BlockBase activatorRail() {
        return get("activator_rail");
    }

    @Override
    public @Nullable BlockBase air() {
        return get("air");
    }

    @Override
    public @Nullable BlockBase allium() {
        return get("allium");
    }

    @Override
    public @Nullable BlockBase amethystBlock() {
        return get("amethyst_block");
    }

    @Override
    public @Nullable BlockBase amethystCluster() {
        return get("amethyst_cluster");
    }

    @Override
    public @Nullable BlockBase ancientDebris() {
        return get("ancient_debris");
    }

    @Override
    public @Nullable BlockBase andesite() {
        return get("andesite");
    }

    @Override
    public @Nullable BlockBase andesiteSlab() {
        return get("andesite_slab");
    }

    @Override
    public @Nullable BlockBase andesiteStairs() {
        return get("andesite_stairs");
    }

    @Override
    public @Nullable BlockBase andesiteWall() {
        return get("andesite_wall");
    }

    @Override
    public @Nullable BlockBase anvil() {
        return get("anvil");
    }

    @Override
    public @Nullable BlockBase attachedMelonStem() {
        return get("attached_melon_stem");
    }

    @Override
    public @Nullable BlockBase attachedPumpkinStem() {
        return get("attached_pumpkin_stem");
    }

    @Override
    public @Nullable BlockBase azalea() {
        return get("azalea");
    }

    @Override
    public @Nullable BlockBase azaleaLeaves() {
        return get("azalea_leaves");
    }

    @Override
    public @Nullable BlockBase azureBluet() {
        return get("azure_bluet");
    }

    @Override
    public @Nullable BlockBase bamboo() {
        return get("bamboo");
    }

    @Override
    public @Nullable BlockBase bambooBlock() {
        return get("bamboo_block");
    }

    @Override
    public @Nullable BlockBase bambooButton() {
        return get("bamboo_button");
    }

    @Override
    public @Nullable BlockBase bambooDoor() {
        return get("bamboo_door");
    }

    @Override
    public @Nullable BlockBase bambooFence() {
        return get("bamboo_fence");
    }

    @Override
    public @Nullable BlockBase bambooFenceGate() {
        return get("bamboo_fence_gate");
    }

    @Override
    public @Nullable BlockBase bambooHangingSign() {
        return get("bamboo_hanging_sign");
    }

    @Override
    public @Nullable BlockBase bambooMosaic() {
        return get("bamboo_mosaic");
    }

    @Override
    public @Nullable BlockBase bambooMosaicSlab() {
        return get("bamboo_mosaic_slab");
    }

    @Override
    public @Nullable BlockBase bambooMosaicStairs() {
        return get("bamboo_mosaic_stairs");
    }

    @Override
    public @Nullable BlockBase bambooPlanks() {
        return get("bamboo_planks");
    }

    @Override
    public @Nullable BlockBase bambooPressurePlate() {
        return get("bamboo_pressure_plate");
    }

    @Override
    public @Nullable BlockBase bambooSapling() {
        return get("bamboo_sapling");
    }

    @Override
    public @Nullable BlockBase bambooSign() {
        return get("bamboo_sign");
    }

    @Override
    public @Nullable BlockBase bambooSlab() {
        return get("bamboo_slab");
    }

    @Override
    public @Nullable BlockBase bambooStairs() {
        return get("bamboo_stairs");
    }

    @Override
    public @Nullable BlockBase bambooTrapdoor() {
        return get("bamboo_trapdoor");
    }

    @Override
    public @Nullable BlockBase bambooWallHangingSign() {
        return get("bamboo_wall_hanging_sign");
    }

    @Override
    public @Nullable BlockBase bambooWallSign() {
        return get("bamboo_wall_sign");
    }

    @Override
    public @Nullable BlockBase barrel() {
        return get("barrel");
    }

    @Override
    public @Nullable BlockBase barrier() {
        return get("barrier");
    }

    @Override
    public @Nullable BlockBase basalt() {
        return get("basalt");
    }

    @Override
    public @Nullable BlockBase beacon() {
        return get("beacon");
    }

    @Override
    public @Nullable BlockBase bedrock() {
        return get("bedrock");
    }

    @Override
    public @Nullable BlockBase beeNest() {
        return get("bee_nest");
    }

    @Override
    public @Nullable BlockBase beehive() {
        return get("beehive");
    }

    @Override
    public @Nullable BlockBase beetroots() {
        return get("beetroots");
    }

    @Override
    public @Nullable BlockBase bell() {
        return get("bell");
    }

    @Override
    public @Nullable BlockBase bigDripleaf() {
        return get("big_dripleaf");
    }

    @Override
    public @Nullable BlockBase bigDripleafStem() {
        return get("big_dripleaf_stem");
    }

    @Override
    public @Nullable BlockBase birchButton() {
        return get("birch_button");
    }

    @Override
    public @Nullable BlockBase birchDoor() {
        return get("birch_door");
    }

    @Override
    public @Nullable BlockBase birchFence() {
        return get("birch_fence");
    }

    @Override
    public @Nullable BlockBase birchFenceGate() {
        return get("birch_fence_gate");
    }

    @Override
    public @Nullable BlockBase birchHangingSign() {
        return get("birch_hanging_sign");
    }

    @Override
    public @Nullable BlockBase birchLeaves() {
        return get("birch_leaves");
    }

    @Override
    public @Nullable BlockBase birchLog() {
        return get("birch_log");
    }

    @Override
    public @Nullable BlockBase birchPlanks() {
        return get("birch_planks");
    }

    @Override
    public @Nullable BlockBase birchPressurePlate() {
        return get("birch_pressure_plate");
    }

    @Override
    public @Nullable BlockBase birchSapling() {
        return get("birch_sapling");
    }

    @Override
    public @Nullable BlockBase birchSign() {
        return get("birch_sign");
    }

    @Override
    public @Nullable BlockBase birchSlab() {
        return get("birch_slab");
    }

    @Override
    public @Nullable BlockBase birchStairs() {
        return get("birch_stairs");
    }

    @Override
    public @Nullable BlockBase birchTrapdoor() {
        return get("birch_trapdoor");
    }

    @Override
    public @Nullable BlockBase birchWallHangingSign() {
        return get("birch_wall_hanging_sign");
    }

    @Override
    public @Nullable BlockBase birchWallSign() {
        return get("birch_wall_sign");
    }

    @Override
    public @Nullable BlockBase birchWood() {
        return get("birch_wood");
    }

    @Override
    public @Nullable BlockBase blackBanner() {
        return get("black_banner");
    }

    @Override
    public @Nullable BlockBase blackBed() {
        return get("black_bed");
    }

    @Override
    public @Nullable BlockBase blackCandle() {
        return get("black_candle");
    }

    @Override
    public @Nullable BlockBase blackCandleCake() {
        return get("black_candle_cake");
    }

    @Override
    public @Nullable BlockBase blackCarpet() {
        return get("black_carpet");
    }

    @Override
    public @Nullable BlockBase blackConcrete() {
        return get("black_concrete");
    }

    @Override
    public @Nullable BlockBase blackConcretePowder() {
        return get("black_concrete_powder");
    }

    @Override
    public @Nullable BlockBase blackGlazedTerracotta() {
        return get("black_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase blackShulkerBox() {
        return get("black_shulker_box");
    }

    @Override
    public @Nullable BlockBase blackStainedGlass() {
        return get("black_stained_glass");
    }

    @Override
    public @Nullable BlockBase blackStainedGlassPane() {
        return get("black_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase blackTerracotta() {
        return get("black_terracotta");
    }

    @Override
    public @Nullable BlockBase blackWallBanner() {
        return get("black_wall_banner");
    }

    @Override
    public @Nullable BlockBase blackWool() {
        return get("black_wool");
    }

    @Override
    public @Nullable BlockBase blackstone() {
        return get("blackstone");
    }

    @Override
    public @Nullable BlockBase blackstoneSlab() {
        return get("blackstone_slab");
    }

    @Override
    public @Nullable BlockBase blackstoneStairs() {
        return get("blackstone_stairs");
    }

    @Override
    public @Nullable BlockBase blackstoneWall() {
        return get("blackstone_wall");
    }

    @Override
    public @Nullable BlockBase blastFurnace() {
        return get("blast_furnace");
    }

    @Override
    public @Nullable BlockBase blueBanner() {
        return get("blue_banner");
    }

    @Override
    public @Nullable BlockBase blueBed() {
        return get("blue_bed");
    }

    @Override
    public @Nullable BlockBase blueCandle() {
        return get("blue_candle");
    }

    @Override
    public @Nullable BlockBase blueCandleCake() {
        return get("blue_candle_cake");
    }

    @Override
    public @Nullable BlockBase blueCarpet() {
        return get("blue_carpet");
    }

    @Override
    public @Nullable BlockBase blueConcrete() {
        return get("blue_concrete");
    }

    @Override
    public @Nullable BlockBase blueConcretePowder() {
        return get("blue_concrete_powder");
    }

    @Override
    public @Nullable BlockBase blueGlazedTerracotta() {
        return get("blue_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase blueIce() {
        return get("blue_ice");
    }

    @Override
    public @Nullable BlockBase blueOrchid() {
        return get("blue_orchid");
    }

    @Override
    public @Nullable BlockBase blueShulkerBox() {
        return get("blue_shulker_box");
    }

    @Override
    public @Nullable BlockBase blueStainedGlass() {
        return get("blue_stained_glass");
    }

    @Override
    public @Nullable BlockBase blueStainedGlassPane() {
        return get("blue_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase blueTerracotta() {
        return get("blue_terracotta");
    }

    @Override
    public @Nullable BlockBase blueWallBanner() {
        return get("blue_wall_banner");
    }

    @Override
    public @Nullable BlockBase blueWool() {
        return get("blue_wool");
    }

    @Override
    public @Nullable BlockBase boneBlock() {
        return get("bone_block");
    }

    @Override
    public @Nullable BlockBase bookshelf() {
        return get("bookshelf");
    }

    @Override
    public @Nullable BlockBase brainCoral() {
        return get("brain_coral");
    }

    @Override
    public @Nullable BlockBase brainCoralBlock() {
        return get("brain_coral_block");
    }

    @Override
    public @Nullable BlockBase brainCoralFan() {
        return get("brain_coral_fan");
    }

    @Override
    public @Nullable BlockBase brainCoralWallFan() {
        return get("brain_coral_wall_fan");
    }

    @Override
    public @Nullable BlockBase brewingStand() {
        return get("brewing_stand");
    }

    @Override
    public @Nullable BlockBase brickSlab() {
        return get("brick_slab");
    }

    @Override
    public @Nullable BlockBase brickStairs() {
        return get("brick_stairs");
    }

    @Override
    public @Nullable BlockBase brickWall() {
        return get("brick_wall");
    }

    @Override
    public @Nullable BlockBase bricks() {
        return get("bricks");
    }

    @Override
    public @Nullable BlockBase brownBanner() {
        return get("brown_banner");
    }

    @Override
    public @Nullable BlockBase brownBed() {
        return get("brown_bed");
    }

    @Override
    public @Nullable BlockBase brownCandle() {
        return get("brown_candle");
    }

    @Override
    public @Nullable BlockBase brownCandleCake() {
        return get("brown_candle_cake");
    }

    @Override
    public @Nullable BlockBase brownCarpet() {
        return get("brown_carpet");
    }

    @Override
    public @Nullable BlockBase brownConcrete() {
        return get("brown_concrete");
    }

    @Override
    public @Nullable BlockBase brownConcretePowder() {
        return get("brown_concrete_powder");
    }

    @Override
    public @Nullable BlockBase brownGlazedTerracotta() {
        return get("brown_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase brownMushroom() {
        return get("brown_mushroom");
    }

    @Override
    public @Nullable BlockBase brownMushroomBlock() {
        return get("brown_mushroom_block");
    }

    @Override
    public @Nullable BlockBase brownShulkerBox() {
        return get("brown_shulker_box");
    }

    @Override
    public @Nullable BlockBase brownStainedGlass() {
        return get("brown_stained_glass");
    }

    @Override
    public @Nullable BlockBase brownStainedGlassPane() {
        return get("brown_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase brownTerracotta() {
        return get("brown_terracotta");
    }

    @Override
    public @Nullable BlockBase brownWallBanner() {
        return get("brown_wall_banner");
    }

    @Override
    public @Nullable BlockBase brownWool() {
        return get("brown_wool");
    }

    @Override
    public @Nullable BlockBase bubbleColumn() {
        return get("bubble_column");
    }

    @Override
    public @Nullable BlockBase bubbleCoral() {
        return get("bubble_coral");
    }

    @Override
    public @Nullable BlockBase bubbleCoralBlock() {
        return get("bubble_coral_block");
    }

    @Override
    public @Nullable BlockBase bubbleCoralFan() {
        return get("bubble_coral_fan");
    }

    @Override
    public @Nullable BlockBase bubbleCoralWallFan() {
        return get("bubble_coral_wall_fan");
    }

    @Override
    public @Nullable BlockBase buddingAmethyst() {
        return get("budding_amethyst");
    }

    @Override
    public @Nullable BlockBase cactus() {
        return get("cactus");
    }

    @Override
    public @Nullable BlockBase cake() {
        return get("cake");
    }

    @Override
    public @Nullable BlockBase calcite() {
        return get("calcite");
    }

    @Override
    public @Nullable BlockBase calibratedSculkSensor() {
        return get("calibrated_sculk_sensor");
    }

    @Override
    public @Nullable BlockBase campfire() {
        return get("campfire");
    }

    @Override
    public @Nullable BlockBase candle() {
        return get("candle");
    }

    @Override
    public @Nullable BlockBase candleCake() {
        return get("candle_cake");
    }

    @Override
    public @Nullable BlockBase carrots() {
        return get("carrots");
    }

    @Override
    public @Nullable BlockBase cartographyTable() {
        return get("cartography_table");
    }

    @Override
    public @Nullable BlockBase carvedPumpkin() {
        return get("carved_pumpkin");
    }

    @Override
    public @Nullable BlockBase cauldron() {
        return get("cauldron");
    }

    @Override
    public @Nullable BlockBase caveAir() {
        return get("cave_air");
    }

    @Override
    public @Nullable BlockBase caveVines() {
        return get("cave_vines");
    }

    @Override
    public @Nullable BlockBase caveVinesPlant() {
        return get("cave_vines_plant");
    }

    @Override
    public @Nullable BlockBase chainCommandBlock() {
        return get("chain_command_block");
    }

    @Override
    public @Nullable BlockBase cherryButton() {
        return get("cherry_button");
    }

    @Override
    public @Nullable BlockBase cherryDoor() {
        return get("cherry_door");
    }

    @Override
    public @Nullable BlockBase cherryFence() {
        return get("cherry_fence");
    }

    @Override
    public @Nullable BlockBase cherryFenceGate() {
        return get("cherry_fence_gate");
    }

    @Override
    public @Nullable BlockBase cherryHangingSign() {
        return get("cherry_hanging_sign");
    }

    @Override
    public @Nullable BlockBase cherryLeaves() {
        return get("cherry_leaves");
    }

    @Override
    public @Nullable BlockBase cherryLog() {
        return get("cherry_log");
    }

    @Override
    public @Nullable BlockBase cherryPlanks() {
        return get("cherry_planks");
    }

    @Override
    public @Nullable BlockBase cherryPressurePlate() {
        return get("cherry_pressure_plate");
    }

    @Override
    public @Nullable BlockBase cherrySapling() {
        return get("cherry_sapling");
    }

    @Override
    public @Nullable BlockBase cherrySign() {
        return get("cherry_sign");
    }

    @Override
    public @Nullable BlockBase cherrySlab() {
        return get("cherry_slab");
    }

    @Override
    public @Nullable BlockBase cherryStairs() {
        return get("cherry_stairs");
    }

    @Override
    public @Nullable BlockBase cherryTrapdoor() {
        return get("cherry_trapdoor");
    }

    @Override
    public @Nullable BlockBase cherryWallHangingSign() {
        return get("cherry_wall_hanging_sign");
    }

    @Override
    public @Nullable BlockBase cherryWallSign() {
        return get("cherry_wall_sign");
    }

    @Override
    public @Nullable BlockBase cherryWood() {
        return get("cherry_wood");
    }

    @Override
    public @Nullable BlockBase chest() {
        return get("chest");
    }

    @Override
    public @Nullable BlockBase chippedAnvil() {
        return get("chipped_anvil");
    }

    @Override
    public @Nullable BlockBase chiseledBookshelf() {
        return get("chiseled_bookshelf");
    }

    @Override
    public @Nullable BlockBase chiseledCopper() {
        return get("chiseled_copper");
    }

    @Override
    public @Nullable BlockBase chiseledDeepslate() {
        return get("chiseled_deepslate");
    }

    @Override
    public @Nullable BlockBase chiseledNetherBricks() {
        return get("chiseled_nether_bricks");
    }

    @Override
    public @Nullable BlockBase chiseledPolishedBlackstone() {
        return get("chiseled_polished_blackstone");
    }

    @Override
    public @Nullable BlockBase chiseledQuartzBlock() {
        return get("chiseled_quartz_block");
    }

    @Override
    public @Nullable BlockBase chiseledRedSandstone() {
        return get("chiseled_red_sandstone");
    }

    @Override
    public @Nullable BlockBase chiseledSandstone() {
        return get("chiseled_sandstone");
    }

    @Override
    public @Nullable BlockBase chiseledStoneBricks() {
        return get("chiseled_stone_bricks");
    }

    @Override
    public @Nullable BlockBase chiseledTuff() {
        return get("chiseled_tuff");
    }

    @Override
    public @Nullable BlockBase chiseledTuffBricks() {
        return get("chiseled_tuff_bricks");
    }

    @Override
    public @Nullable BlockBase chorusFlower() {
        return get("chorus_flower");
    }

    @Override
    public @Nullable BlockBase chorusPlant() {
        return get("chorus_plant");
    }

    @Override
    public @Nullable BlockBase clay() {
        return get("clay");
    }

    @Override
    public @Nullable BlockBase coalBlock() {
        return get("coal_block");
    }

    @Override
    public @Nullable BlockBase coalOre() {
        return get("coal_ore");
    }

    @Override
    public @Nullable BlockBase coarseDirt() {
        return get("coarse_dirt");
    }

    @Override
    public @Nullable BlockBase cobbledDeepslate() {
        return get("cobbled_deepslate");
    }

    @Override
    public @Nullable BlockBase cobbledDeepslateSlab() {
        return get("cobbled_deepslate_slab");
    }

    @Override
    public @Nullable BlockBase cobbledDeepslateStairs() {
        return get("cobbled_deepslate_stairs");
    }

    @Override
    public @Nullable BlockBase cobbledDeepslateWall() {
        return get("cobbled_deepslate_wall");
    }

    @Override
    public @Nullable BlockBase cobblestone() {
        return get("cobblestone");
    }

    @Override
    public @Nullable BlockBase cobblestoneSlab() {
        return get("cobblestone_slab");
    }

    @Override
    public @Nullable BlockBase cobblestoneStairs() {
        return get("cobblestone_stairs");
    }

    @Override
    public @Nullable BlockBase cobblestoneWall() {
        return get("cobblestone_wall");
    }

    @Override
    public @Nullable BlockBase cobweb() {
        return get("cobweb");
    }

    @Override
    public @Nullable BlockBase cocoa() {
        return get("cocoa");
    }

    @Override
    public @Nullable BlockBase commandBlock() {
        return get("command_block");
    }

    @Override
    public @Nullable BlockBase comparator() {
        return get("comparator");
    }

    @Override
    public @Nullable BlockBase composter() {
        return get("composter");
    }

    @Override
    public @Nullable BlockBase conduit() {
        return get("conduit");
    }

    @Override
    public @Nullable BlockBase copperBlock() {
        return get("copper_block");
    }

    @Override
    public @Nullable BlockBase copperBulb() {
        return get("copper_bulb");
    }

    @Override
    public @Nullable BlockBase copperDoor() {
        return get("copper_door");
    }

    @Override
    public @Nullable BlockBase copperGrate() {
        return get("copper_grate");
    }

    @Override
    public @Nullable BlockBase copperOre() {
        return get("copper_ore");
    }

    @Override
    public @Nullable BlockBase copperTrapdoor() {
        return get("copper_trapdoor");
    }

    @Override
    public @Nullable BlockBase cornflower() {
        return get("cornflower");
    }

    @Override
    public @Nullable BlockBase crackedDeepslateBricks() {
        return get("cracked_deepslate_bricks");
    }

    @Override
    public @Nullable BlockBase crackedDeepslateTiles() {
        return get("cracked_deepslate_tiles");
    }

    @Override
    public @Nullable BlockBase crackedNetherBricks() {
        return get("cracked_nether_bricks");
    }

    @Override
    public @Nullable BlockBase crackedPolishedBlackstoneBricks() {
        return get("cracked_polished_blackstone_bricks");
    }

    @Override
    public @Nullable BlockBase crackedStoneBricks() {
        return get("cracked_stone_bricks");
    }

    @Override
    public @Nullable BlockBase crafter() {
        return get("crafter");
    }

    @Override
    public @Nullable BlockBase craftingTable() {
        return get("crafting_table");
    }

    @Override
    public @Nullable BlockBase creeperHead() {
        return get("creeper_head");
    }

    @Override
    public @Nullable BlockBase creeperWallHead() {
        return get("creeper_wall_head");
    }

    @Override
    public @Nullable BlockBase crimsonButton() {
        return get("crimson_button");
    }

    @Override
    public @Nullable BlockBase crimsonDoor() {
        return get("crimson_door");
    }

    @Override
    public @Nullable BlockBase crimsonFence() {
        return get("crimson_fence");
    }

    @Override
    public @Nullable BlockBase crimsonFenceGate() {
        return get("crimson_fence_gate");
    }

    @Override
    public @Nullable BlockBase crimsonFungus() {
        return get("crimson_fungus");
    }

    @Override
    public @Nullable BlockBase crimsonHangingSign() {
        return get("crimson_hanging_sign");
    }

    @Override
    public @Nullable BlockBase crimsonHyphae() {
        return get("crimson_hyphae");
    }

    @Override
    public @Nullable BlockBase crimsonNylium() {
        return get("crimson_nylium");
    }

    @Override
    public @Nullable BlockBase crimsonPlanks() {
        return get("crimson_planks");
    }

    @Override
    public @Nullable BlockBase crimsonPressurePlate() {
        return get("crimson_pressure_plate");
    }

    @Override
    public @Nullable BlockBase crimsonRoots() {
        return get("crimson_roots");
    }

    @Override
    public @Nullable BlockBase crimsonSign() {
        return get("crimson_sign");
    }

    @Override
    public @Nullable BlockBase crimsonSlab() {
        return get("crimson_slab");
    }

    @Override
    public @Nullable BlockBase crimsonStairs() {
        return get("crimson_stairs");
    }

    @Override
    public @Nullable BlockBase crimsonStem() {
        return get("crimson_stem");
    }

    @Override
    public @Nullable BlockBase crimsonTrapdoor() {
        return get("crimson_trapdoor");
    }

    @Override
    public @Nullable BlockBase crimsonWallHangingSign() {
        return get("crimson_wall_hanging_sign");
    }

    @Override
    public @Nullable BlockBase crimsonWallSign() {
        return get("crimson_wall_sign");
    }

    @Override
    public @Nullable BlockBase cryingObsidian() {
        return get("crying_obsidian");
    }

    @Override
    public @Nullable BlockBase cutCopper() {
        return get("cut_copper");
    }

    @Override
    public @Nullable BlockBase cutCopperSlab() {
        return get("cut_copper_slab");
    }

    @Override
    public @Nullable BlockBase cutCopperStairs() {
        return get("cut_copper_stairs");
    }

    @Override
    public @Nullable BlockBase cutRedSandstone() {
        return get("cut_red_sandstone");
    }

    @Override
    public @Nullable BlockBase cutRedSandstoneSlab() {
        return get("cut_red_sandstone_slab");
    }

    @Override
    public @Nullable BlockBase cutSandstone() {
        return get("cut_sandstone");
    }

    @Override
    public @Nullable BlockBase cutSandstoneSlab() {
        return get("cut_sandstone_slab");
    }

    @Override
    public @Nullable BlockBase cyanBanner() {
        return get("cyan_banner");
    }

    @Override
    public @Nullable BlockBase cyanBed() {
        return get("cyan_bed");
    }

    @Override
    public @Nullable BlockBase cyanCandle() {
        return get("cyan_candle");
    }

    @Override
    public @Nullable BlockBase cyanCandleCake() {
        return get("cyan_candle_cake");
    }

    @Override
    public @Nullable BlockBase cyanCarpet() {
        return get("cyan_carpet");
    }

    @Override
    public @Nullable BlockBase cyanConcrete() {
        return get("cyan_concrete");
    }

    @Override
    public @Nullable BlockBase cyanConcretePowder() {
        return get("cyan_concrete_powder");
    }

    @Override
    public @Nullable BlockBase cyanGlazedTerracotta() {
        return get("cyan_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase cyanShulkerBox() {
        return get("cyan_shulker_box");
    }

    @Override
    public @Nullable BlockBase cyanStainedGlass() {
        return get("cyan_stained_glass");
    }

    @Override
    public @Nullable BlockBase cyanStainedGlassPane() {
        return get("cyan_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase cyanTerracotta() {
        return get("cyan_terracotta");
    }

    @Override
    public @Nullable BlockBase cyanWallBanner() {
        return get("cyan_wall_banner");
    }

    @Override
    public @Nullable BlockBase cyanWool() {
        return get("cyan_wool");
    }

    @Override
    public @Nullable BlockBase damagedAnvil() {
        return get("damaged_anvil");
    }

    @Override
    public @Nullable BlockBase dandelion() {
        return get("dandelion");
    }

    @Override
    public @Nullable BlockBase darkOakButton() {
        return get("dark_oak_button");
    }

    @Override
    public @Nullable BlockBase darkOakDoor() {
        return get("dark_oak_door");
    }

    @Override
    public @Nullable BlockBase darkOakFence() {
        return get("dark_oak_fence");
    }

    @Override
    public @Nullable BlockBase darkOakFenceGate() {
        return get("dark_oak_fence_gate");
    }

    @Override
    public @Nullable BlockBase darkOakHangingSign() {
        return get("dark_oak_hanging_sign");
    }

    @Override
    public @Nullable BlockBase darkOakLeaves() {
        return get("dark_oak_leaves");
    }

    @Override
    public @Nullable BlockBase darkOakLog() {
        return get("dark_oak_log");
    }

    @Override
    public @Nullable BlockBase darkOakPlanks() {
        return get("dark_oak_planks");
    }

    @Override
    public @Nullable BlockBase darkOakPressurePlate() {
        return get("dark_oak_pressure_plate");
    }

    @Override
    public @Nullable BlockBase darkOakSapling() {
        return get("dark_oak_sapling");
    }

    @Override
    public @Nullable BlockBase darkOakSign() {
        return get("dark_oak_sign");
    }

    @Override
    public @Nullable BlockBase darkOakSlab() {
        return get("dark_oak_slab");
    }

    @Override
    public @Nullable BlockBase darkOakStairs() {
        return get("dark_oak_stairs");
    }

    @Override
    public @Nullable BlockBase darkOakTrapdoor() {
        return get("dark_oak_trapdoor");
    }

    @Override
    public @Nullable BlockBase darkOakWallHangingSign() {
        return get("dark_oak_wall_hanging_sign");
    }

    @Override
    public @Nullable BlockBase darkOakWallSign() {
        return get("dark_oak_wall_sign");
    }

    @Override
    public @Nullable BlockBase darkOakWood() {
        return get("dark_oak_wood");
    }

    @Override
    public @Nullable BlockBase darkPrismarine() {
        return get("dark_prismarine");
    }

    @Override
    public @Nullable BlockBase darkPrismarineSlab() {
        return get("dark_prismarine_slab");
    }

    @Override
    public @Nullable BlockBase darkPrismarineStairs() {
        return get("dark_prismarine_stairs");
    }

    @Override
    public @Nullable BlockBase daylightDetector() {
        return get("daylight_detector");
    }

    @Override
    public @Nullable BlockBase deadBrainCoral() {
        return get("dead_brain_coral");
    }

    @Override
    public @Nullable BlockBase deadBrainCoralBlock() {
        return get("dead_brain_coral_block");
    }

    @Override
    public @Nullable BlockBase deadBrainCoralFan() {
        return get("dead_brain_coral_fan");
    }

    @Override
    public @Nullable BlockBase deadBrainCoralWallFan() {
        return get("dead_brain_coral_wall_fan");
    }

    @Override
    public @Nullable BlockBase deadBubbleCoral() {
        return get("dead_bubble_coral");
    }

    @Override
    public @Nullable BlockBase deadBubbleCoralBlock() {
        return get("dead_bubble_coral_block");
    }

    @Override
    public @Nullable BlockBase deadBubbleCoralFan() {
        return get("dead_bubble_coral_fan");
    }

    @Override
    public @Nullable BlockBase deadBubbleCoralWallFan() {
        return get("dead_bubble_coral_wall_fan");
    }

    @Override
    public @Nullable BlockBase deadBush() {
        return get("dead_bush");
    }

    @Override
    public @Nullable BlockBase deadFireCoral() {
        return get("dead_fire_coral");
    }

    @Override
    public @Nullable BlockBase deadFireCoralBlock() {
        return get("dead_fire_coral_block");
    }

    @Override
    public @Nullable BlockBase deadFireCoralFan() {
        return get("dead_fire_coral_fan");
    }

    @Override
    public @Nullable BlockBase deadFireCoralWallFan() {
        return get("dead_fire_coral_wall_fan");
    }

    @Override
    public @Nullable BlockBase deadHornCoral() {
        return get("dead_horn_coral");
    }

    @Override
    public @Nullable BlockBase deadHornCoralBlock() {
        return get("dead_horn_coral_block");
    }

    @Override
    public @Nullable BlockBase deadHornCoralFan() {
        return get("dead_horn_coral_fan");
    }

    @Override
    public @Nullable BlockBase deadHornCoralWallFan() {
        return get("dead_horn_coral_wall_fan");
    }

    @Override
    public @Nullable BlockBase deadTubeCoral() {
        return get("dead_tube_coral");
    }

    @Override
    public @Nullable BlockBase deadTubeCoralBlock() {
        return get("dead_tube_coral_block");
    }

    @Override
    public @Nullable BlockBase deadTubeCoralFan() {
        return get("dead_tube_coral_fan");
    }

    @Override
    public @Nullable BlockBase deadTubeCoralWallFan() {
        return get("dead_tube_coral_wall_fan");
    }

    @Override
    public @Nullable BlockBase decoratedPot() {
        return get("decorated_pot");
    }

    @Override
    public @Nullable BlockBase deepslate() {
        return get("deepslate");
    }

    @Override
    public @Nullable BlockBase deepslateBrickSlab() {
        return get("deepslate_brick_slab");
    }

    @Override
    public @Nullable BlockBase deepslateBrickStairs() {
        return get("deepslate_brick_stairs");
    }

    @Override
    public @Nullable BlockBase deepslateBrickWall() {
        return get("deepslate_brick_wall");
    }

    @Override
    public @Nullable BlockBase deepslateBricks() {
        return get("deepslate_bricks");
    }

    @Override
    public @Nullable BlockBase deepslateCoalOre() {
        return get("deepslate_coal_ore");
    }

    @Override
    public @Nullable BlockBase deepslateCopperOre() {
        return get("deepslate_copper_ore");
    }

    @Override
    public @Nullable BlockBase deepslateDiamondOre() {
        return get("deepslate_diamond_ore");
    }

    @Override
    public @Nullable BlockBase deepslateEmeraldOre() {
        return get("deepslate_emerald_ore");
    }

    @Override
    public @Nullable BlockBase deepslateGoldOre() {
        return get("deepslate_gold_ore");
    }

    @Override
    public @Nullable BlockBase deepslateIronOre() {
        return get("deepslate_iron_ore");
    }

    @Override
    public @Nullable BlockBase deepslateLapisOre() {
        return get("deepslate_lapis_ore");
    }

    @Override
    public @Nullable BlockBase deepslateRedstoneOre() {
        return get("deepslate_redstone_ore");
    }

    @Override
    public @Nullable BlockBase deepslateTileSlab() {
        return get("deepslate_tile_slab");
    }

    @Override
    public @Nullable BlockBase deepslateTileStairs() {
        return get("deepslate_tile_stairs");
    }

    @Override
    public @Nullable BlockBase deepslateTileWall() {
        return get("deepslate_tile_wall");
    }

    @Override
    public @Nullable BlockBase deepslateTiles() {
        return get("deepslate_tiles");
    }

    @Override
    public @Nullable BlockBase detectorRail() {
        return get("detector_rail");
    }

    @Override
    public @Nullable BlockBase diamondBlock() {
        return get("diamond_block");
    }

    @Override
    public @Nullable BlockBase diamondOre() {
        return get("diamond_ore");
    }

    @Override
    public @Nullable BlockBase diorite() {
        return get("diorite");
    }

    @Override
    public @Nullable BlockBase dioriteSlab() {
        return get("diorite_slab");
    }

    @Override
    public @Nullable BlockBase dioriteStairs() {
        return get("diorite_stairs");
    }

    @Override
    public @Nullable BlockBase dioriteWall() {
        return get("diorite_wall");
    }

    @Override
    public @Nullable BlockBase dirt() {
        return get("dirt");
    }

    @Override
    public @Nullable BlockBase dirtPath() {
        return get("dirt_path");
    }

    @Override
    public @Nullable BlockBase dispenser() {
        return get("dispenser");
    }

    @Override
    public @Nullable BlockBase dragonEgg() {
        return get("dragon_egg");
    }

    @Override
    public @Nullable BlockBase dragonHead() {
        return get("dragon_head");
    }

    @Override
    public @Nullable BlockBase dragonWallHead() {
        return get("dragon_wall_head");
    }

    @Override
    public @Nullable BlockBase driedKelpBlock() {
        return get("dried_kelp_block");
    }

    @Override
    public @Nullable BlockBase dripstoneBlock() {
        return get("dripstone_block");
    }

    @Override
    public @Nullable BlockBase dropper() {
        return get("dropper");
    }

    @Override
    public @Nullable BlockBase emeraldBlock() {
        return get("emerald_block");
    }

    @Override
    public @Nullable BlockBase emeraldOre() {
        return get("emerald_ore");
    }

    @Override
    public @Nullable BlockBase enchantingTable() {
        return get("enchanting_table");
    }

    @Override
    public @Nullable BlockBase endGateway() {
        return get("end_gateway");
    }

    @Override
    public @Nullable BlockBase endPortal() {
        return get("end_portal");
    }

    @Override
    public @Nullable BlockBase endPortalFrame() {
        return get("end_portal_frame");
    }

    @Override
    public @Nullable BlockBase endRod() {
        return get("end_rod");
    }

    @Override
    public @Nullable BlockBase endStone() {
        return get("end_stone");
    }

    @Override
    public @Nullable BlockBase endStoneBrickSlab() {
        return get("end_stone_brick_slab");
    }

    @Override
    public @Nullable BlockBase endStoneBrickStairs() {
        return get("end_stone_brick_stairs");
    }

    @Override
    public @Nullable BlockBase endStoneBrickWall() {
        return get("end_stone_brick_wall");
    }

    @Override
    public @Nullable BlockBase endStoneBricks() {
        return get("end_stone_bricks");
    }

    @Override
    public @Nullable BlockBase enderChest() {
        return get("ender_chest");
    }

    @Override
    public @Nullable BlockBase exposedChiseledCopper() {
        return get("exposed_chiseled_copper");
    }

    @Override
    public @Nullable BlockBase exposedCopper() {
        return get("exposed_copper");
    }

    @Override
    public @Nullable BlockBase exposedCopperBulb() {
        return get("exposed_copper_bulb");
    }

    @Override
    public @Nullable BlockBase exposedCopperDoor() {
        return get("exposed_copper_door");
    }

    @Override
    public @Nullable BlockBase exposedCopperGrate() {
        return get("exposed_copper_grate");
    }

    @Override
    public @Nullable BlockBase exposedCopperTrapdoor() {
        return get("exposed_copper_trapdoor");
    }

    @Override
    public @Nullable BlockBase exposedCutCopper() {
        return get("exposed_cut_copper");
    }

    @Override
    public @Nullable BlockBase exposedCutCopperSlab() {
        return get("exposed_cut_copper_slab");
    }

    @Override
    public @Nullable BlockBase exposedCutCopperStairs() {
        return get("exposed_cut_copper_stairs");
    }

    @Override
    public @Nullable BlockBase farmland() {
        return get("farmland");
    }

    @Override
    public @Nullable BlockBase fern() {
        return get("fern");
    }

    @Override
    public @Nullable BlockBase fire() {
        return get("fire");
    }

    @Override
    public @Nullable BlockBase fireCoral() {
        return get("fire_coral");
    }

    @Override
    public @Nullable BlockBase fireCoralBlock() {
        return get("fire_coral_block");
    }

    @Override
    public @Nullable BlockBase fireCoralFan() {
        return get("fire_coral_fan");
    }

    @Override
    public @Nullable BlockBase fireCoralWallFan() {
        return get("fire_coral_wall_fan");
    }

    @Override
    public @Nullable BlockBase fletchingTable() {
        return get("fletching_table");
    }

    @Override
    public @Nullable BlockBase flowerPot() {
        return get("flower_pot");
    }

    @Override
    public @Nullable BlockBase floweringAzalea() {
        return get("flowering_azalea");
    }

    @Override
    public @Nullable BlockBase floweringAzaleaLeaves() {
        return get("flowering_azalea_leaves");
    }

    @Override
    public @Nullable BlockBase frogspawn() {
        return get("frogspawn");
    }

    @Override
    public @Nullable BlockBase frostedIce() {
        return get("frosted_ice");
    }

    @Override
    public @Nullable BlockBase furnace() {
        return get("furnace");
    }

    @Override
    public @Nullable BlockBase gildedBlackstone() {
        return get("gilded_blackstone");
    }

    @Override
    public @Nullable BlockBase glass() {
        return get("glass");
    }

    @Override
    public @Nullable BlockBase glassPane() {
        return get("glass_pane");
    }

    @Override
    public @Nullable BlockBase glowLichen() {
        return get("glow_lichen");
    }

    @Override
    public @Nullable BlockBase glowstone() {
        return get("glowstone");
    }

    @Override
    public @Nullable BlockBase goldBlock() {
        return get("gold_block");
    }

    @Override
    public @Nullable BlockBase goldOre() {
        return get("gold_ore");
    }

    @Override
    public @Nullable BlockBase granite() {
        return get("granite");
    }

    @Override
    public @Nullable BlockBase graniteSlab() {
        return get("granite_slab");
    }

    @Override
    public @Nullable BlockBase graniteStairs() {
        return get("granite_stairs");
    }

    @Override
    public @Nullable BlockBase graniteWall() {
        return get("granite_wall");
    }

    @Override
    public @Nullable BlockBase grassBlock() {
        return get("grass_block");
    }

    @Override
    public @Nullable BlockBase gravel() {
        return get("gravel");
    }

    @Override
    public @Nullable BlockBase grayBanner() {
        return get("gray_banner");
    }

    @Override
    public @Nullable BlockBase grayBed() {
        return get("gray_bed");
    }

    @Override
    public @Nullable BlockBase grayCandle() {
        return get("gray_candle");
    }

    @Override
    public @Nullable BlockBase grayCandleCake() {
        return get("gray_candle_cake");
    }

    @Override
    public @Nullable BlockBase grayCarpet() {
        return get("gray_carpet");
    }

    @Override
    public @Nullable BlockBase grayConcrete() {
        return get("gray_concrete");
    }

    @Override
    public @Nullable BlockBase grayConcretePowder() {
        return get("gray_concrete_powder");
    }

    @Override
    public @Nullable BlockBase grayGlazedTerracotta() {
        return get("gray_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase grayShulkerBox() {
        return get("gray_shulker_box");
    }

    @Override
    public @Nullable BlockBase grayStainedGlass() {
        return get("gray_stained_glass");
    }

    @Override
    public @Nullable BlockBase grayStainedGlassPane() {
        return get("gray_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase grayTerracotta() {
        return get("gray_terracotta");
    }

    @Override
    public @Nullable BlockBase grayWallBanner() {
        return get("gray_wall_banner");
    }

    @Override
    public @Nullable BlockBase grayWool() {
        return get("gray_wool");
    }

    @Override
    public @Nullable BlockBase greenBanner() {
        return get("green_banner");
    }

    @Override
    public @Nullable BlockBase greenBed() {
        return get("green_bed");
    }

    @Override
    public @Nullable BlockBase greenCandle() {
        return get("green_candle");
    }

    @Override
    public @Nullable BlockBase greenCandleCake() {
        return get("green_candle_cake");
    }

    @Override
    public @Nullable BlockBase greenCarpet() {
        return get("green_carpet");
    }

    @Override
    public @Nullable BlockBase greenConcrete() {
        return get("green_concrete");
    }

    @Override
    public @Nullable BlockBase greenConcretePowder() {
        return get("green_concrete_powder");
    }

    @Override
    public @Nullable BlockBase greenGlazedTerracotta() {
        return get("green_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase greenShulkerBox() {
        return get("green_shulker_box");
    }

    @Override
    public @Nullable BlockBase greenStainedGlass() {
        return get("green_stained_glass");
    }

    @Override
    public @Nullable BlockBase greenStainedGlassPane() {
        return get("green_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase greenTerracotta() {
        return get("green_terracotta");
    }

    @Override
    public @Nullable BlockBase greenWallBanner() {
        return get("green_wall_banner");
    }

    @Override
    public @Nullable BlockBase greenWool() {
        return get("green_wool");
    }

    @Override
    public @Nullable BlockBase grindstone() {
        return get("grindstone");
    }

    @Override
    public @Nullable BlockBase hangingRoots() {
        return get("hanging_roots");
    }

    @Override
    public @Nullable BlockBase hayBlock() {
        return get("hay_block");
    }

    @Override
    public @Nullable BlockBase heavyCore() {
        return get("heavy_core");
    }

    @Override
    public @Nullable BlockBase heavyWeightedPressurePlate() {
        return get("heavy_weighted_pressure_plate");
    }

    @Override
    public @Nullable BlockBase honeyBlock() {
        return get("honey_block");
    }

    @Override
    public @Nullable BlockBase honeycombBlock() {
        return get("honeycomb_block");
    }

    @Override
    public @Nullable BlockBase hopper() {
        return get("hopper");
    }

    @Override
    public @Nullable BlockBase hornCoral() {
        return get("horn_coral");
    }

    @Override
    public @Nullable BlockBase hornCoralBlock() {
        return get("horn_coral_block");
    }

    @Override
    public @Nullable BlockBase hornCoralFan() {
        return get("horn_coral_fan");
    }

    @Override
    public @Nullable BlockBase hornCoralWallFan() {
        return get("horn_coral_wall_fan");
    }

    @Override
    public @Nullable BlockBase ice() {
        return get("ice");
    }

    @Override
    public @Nullable BlockBase infestedChiseledStoneBricks() {
        return get("infested_chiseled_stone_bricks");
    }

    @Override
    public @Nullable BlockBase infestedCobblestone() {
        return get("infested_cobblestone");
    }

    @Override
    public @Nullable BlockBase infestedCrackedStoneBricks() {
        return get("infested_cracked_stone_bricks");
    }

    @Override
    public @Nullable BlockBase infestedDeepslate() {
        return get("infested_deepslate");
    }

    @Override
    public @Nullable BlockBase infestedMossyStoneBricks() {
        return get("infested_mossy_stone_bricks");
    }

    @Override
    public @Nullable BlockBase infestedStone() {
        return get("infested_stone");
    }

    @Override
    public @Nullable BlockBase infestedStoneBricks() {
        return get("infested_stone_bricks");
    }

    @Override
    public @Nullable BlockBase ironBars() {
        return get("iron_bars");
    }

    @Override
    public @Nullable BlockBase ironBlock() {
        return get("iron_block");
    }

    @Override
    public @Nullable BlockBase ironChain() {
        return get("chain");
    }

    @Override
    public @Nullable BlockBase ironDoor() {
        return get("iron_door");
    }

    @Override
    public @Nullable BlockBase ironOre() {
        return get("iron_ore");
    }

    @Override
    public @Nullable BlockBase ironTrapdoor() {
        return get("iron_trapdoor");
    }

    @Override
    public @Nullable BlockBase jackOLantern() {
        return get("jack_o_lantern");
    }

    @Override
    public @Nullable BlockBase jigsaw() {
        return get("jigsaw");
    }

    @Override
    public @Nullable BlockBase jukebox() {
        return get("jukebox");
    }

    @Override
    public @Nullable BlockBase jungleButton() {
        return get("jungle_button");
    }

    @Override
    public @Nullable BlockBase jungleDoor() {
        return get("jungle_door");
    }

    @Override
    public @Nullable BlockBase jungleFence() {
        return get("jungle_fence");
    }

    @Override
    public @Nullable BlockBase jungleFenceGate() {
        return get("jungle_fence_gate");
    }

    @Override
    public @Nullable BlockBase jungleHangingSign() {
        return get("jungle_hanging_sign");
    }

    @Override
    public @Nullable BlockBase jungleLeaves() {
        return get("jungle_leaves");
    }

    @Override
    public @Nullable BlockBase jungleLog() {
        return get("jungle_log");
    }

    @Override
    public @Nullable BlockBase junglePlanks() {
        return get("jungle_planks");
    }

    @Override
    public @Nullable BlockBase junglePressurePlate() {
        return get("jungle_pressure_plate");
    }

    @Override
    public @Nullable BlockBase jungleSapling() {
        return get("jungle_sapling");
    }

    @Override
    public @Nullable BlockBase jungleSign() {
        return get("jungle_sign");
    }

    @Override
    public @Nullable BlockBase jungleSlab() {
        return get("jungle_slab");
    }

    @Override
    public @Nullable BlockBase jungleStairs() {
        return get("jungle_stairs");
    }

    @Override
    public @Nullable BlockBase jungleTrapdoor() {
        return get("jungle_trapdoor");
    }

    @Override
    public @Nullable BlockBase jungleWallHangingSign() {
        return get("jungle_wall_hanging_sign");
    }

    @Override
    public @Nullable BlockBase jungleWallSign() {
        return get("jungle_wall_sign");
    }

    @Override
    public @Nullable BlockBase jungleWood() {
        return get("jungle_wood");
    }

    @Override
    public @Nullable BlockBase kelp() {
        return get("kelp");
    }

    @Override
    public @Nullable BlockBase kelpPlant() {
        return get("kelp_plant");
    }

    @Override
    public @Nullable BlockBase ladder() {
        return get("ladder");
    }

    @Override
    public @Nullable BlockBase lantern() {
        return get("lantern");
    }

    @Override
    public @Nullable BlockBase lapisBlock() {
        return get("lapis_block");
    }

    @Override
    public @Nullable BlockBase lapisOre() {
        return get("lapis_ore");
    }

    @Override
    public @Nullable BlockBase largeAmethystBud() {
        return get("large_amethyst_bud");
    }

    @Override
    public @Nullable BlockBase largeFern() {
        return get("large_fern");
    }

    @Override
    public @Nullable BlockBase lava() {
        return get("lava");
    }

    @Override
    public @Nullable BlockBase lavaCauldron() {
        return get("lava_cauldron");
    }

    @Override
    public @Nullable BlockBase lectern() {
        return get("lectern");
    }

    @Override
    public @Nullable BlockBase lever() {
        return get("lever");
    }

    @Override
    public @Nullable BlockBase light() {
        return get("light");
    }

    @Override
    public @Nullable BlockBase lightBlueBanner() {
        return get("light_blue_banner");
    }

    @Override
    public @Nullable BlockBase lightBlueBed() {
        return get("light_blue_bed");
    }

    @Override
    public @Nullable BlockBase lightBlueCandle() {
        return get("light_blue_candle");
    }

    @Override
    public @Nullable BlockBase lightBlueCandleCake() {
        return get("light_blue_candle_cake");
    }

    @Override
    public @Nullable BlockBase lightBlueCarpet() {
        return get("light_blue_carpet");
    }

    @Override
    public @Nullable BlockBase lightBlueConcrete() {
        return get("light_blue_concrete");
    }

    @Override
    public @Nullable BlockBase lightBlueConcretePowder() {
        return get("light_blue_concrete_powder");
    }

    @Override
    public @Nullable BlockBase lightBlueGlazedTerracotta() {
        return get("light_blue_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase lightBlueShulkerBox() {
        return get("light_blue_shulker_box");
    }

    @Override
    public @Nullable BlockBase lightBlueStainedGlass() {
        return get("light_blue_stained_glass");
    }

    @Override
    public @Nullable BlockBase lightBlueStainedGlassPane() {
        return get("light_blue_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase lightBlueTerracotta() {
        return get("light_blue_terracotta");
    }

    @Override
    public @Nullable BlockBase lightBlueWallBanner() {
        return get("light_blue_wall_banner");
    }

    @Override
    public @Nullable BlockBase lightBlueWool() {
        return get("light_blue_wool");
    }

    @Override
    public @Nullable BlockBase lightGrayBanner() {
        return get("light_gray_banner");
    }

    @Override
    public @Nullable BlockBase lightGrayBed() {
        return get("light_gray_bed");
    }

    @Override
    public @Nullable BlockBase lightGrayCandle() {
        return get("light_gray_candle");
    }

    @Override
    public @Nullable BlockBase lightGrayCandleCake() {
        return get("light_gray_candle_cake");
    }

    @Override
    public @Nullable BlockBase lightGrayCarpet() {
        return get("light_gray_carpet");
    }

    @Override
    public @Nullable BlockBase lightGrayConcrete() {
        return get("light_gray_concrete");
    }

    @Override
    public @Nullable BlockBase lightGrayConcretePowder() {
        return get("light_gray_concrete_powder");
    }

    @Override
    public @Nullable BlockBase lightGrayGlazedTerracotta() {
        return get("light_gray_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase lightGrayShulkerBox() {
        return get("light_gray_shulker_box");
    }

    @Override
    public @Nullable BlockBase lightGrayStainedGlass() {
        return get("light_gray_stained_glass");
    }

    @Override
    public @Nullable BlockBase lightGrayStainedGlassPane() {
        return get("light_gray_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase lightGrayTerracotta() {
        return get("light_gray_terracotta");
    }

    @Override
    public @Nullable BlockBase lightGrayWallBanner() {
        return get("light_gray_wall_banner");
    }

    @Override
    public @Nullable BlockBase lightGrayWool() {
        return get("light_gray_wool");
    }

    @Override
    public @Nullable BlockBase lightWeightedPressurePlate() {
        return get("light_weighted_pressure_plate");
    }

    @Override
    public @Nullable BlockBase lightningRod() {
        return get("lightning_rod");
    }

    @Override
    public @Nullable BlockBase lilac() {
        return get("lilac");
    }

    @Override
    public @Nullable BlockBase lilyOfTheValley() {
        return get("lily_of_the_valley");
    }

    @Override
    public @Nullable BlockBase lilyPad() {
        return get("lily_pad");
    }

    @Override
    public @Nullable BlockBase limeBanner() {
        return get("lime_banner");
    }

    @Override
    public @Nullable BlockBase limeBed() {
        return get("lime_bed");
    }

    @Override
    public @Nullable BlockBase limeCandle() {
        return get("lime_candle");
    }

    @Override
    public @Nullable BlockBase limeCandleCake() {
        return get("lime_candle_cake");
    }

    @Override
    public @Nullable BlockBase limeCarpet() {
        return get("lime_carpet");
    }

    @Override
    public @Nullable BlockBase limeConcrete() {
        return get("lime_concrete");
    }

    @Override
    public @Nullable BlockBase limeConcretePowder() {
        return get("lime_concrete_powder");
    }

    @Override
    public @Nullable BlockBase limeGlazedTerracotta() {
        return get("lime_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase limeShulkerBox() {
        return get("lime_shulker_box");
    }

    @Override
    public @Nullable BlockBase limeStainedGlass() {
        return get("lime_stained_glass");
    }

    @Override
    public @Nullable BlockBase limeStainedGlassPane() {
        return get("lime_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase limeTerracotta() {
        return get("lime_terracotta");
    }

    @Override
    public @Nullable BlockBase limeWallBanner() {
        return get("lime_wall_banner");
    }

    @Override
    public @Nullable BlockBase limeWool() {
        return get("lime_wool");
    }

    @Override
    public @Nullable BlockBase lodestone() {
        return get("lodestone");
    }

    @Override
    public @Nullable BlockBase loom() {
        return get("loom");
    }

    @Override
    public @Nullable BlockBase magentaBanner() {
        return get("magenta_banner");
    }

    @Override
    public @Nullable BlockBase magentaBed() {
        return get("magenta_bed");
    }

    @Override
    public @Nullable BlockBase magentaCandle() {
        return get("magenta_candle");
    }

    @Override
    public @Nullable BlockBase magentaCandleCake() {
        return get("magenta_candle_cake");
    }

    @Override
    public @Nullable BlockBase magentaCarpet() {
        return get("magenta_carpet");
    }

    @Override
    public @Nullable BlockBase magentaConcrete() {
        return get("magenta_concrete");
    }

    @Override
    public @Nullable BlockBase magentaConcretePowder() {
        return get("magenta_concrete_powder");
    }

    @Override
    public @Nullable BlockBase magentaGlazedTerracotta() {
        return get("magenta_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase magentaShulkerBox() {
        return get("magenta_shulker_box");
    }

    @Override
    public @Nullable BlockBase magentaStainedGlass() {
        return get("magenta_stained_glass");
    }

    @Override
    public @Nullable BlockBase magentaStainedGlassPane() {
        return get("magenta_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase magentaTerracotta() {
        return get("magenta_terracotta");
    }

    @Override
    public @Nullable BlockBase magentaWallBanner() {
        return get("magenta_wall_banner");
    }

    @Override
    public @Nullable BlockBase magentaWool() {
        return get("magenta_wool");
    }

    @Override
    public @Nullable BlockBase magmaBlock() {
        return get("magma_block");
    }

    @Override
    public @Nullable BlockBase mangroveButton() {
        return get("mangrove_button");
    }

    @Override
    public @Nullable BlockBase mangroveDoor() {
        return get("mangrove_door");
    }

    @Override
    public @Nullable BlockBase mangroveFence() {
        return get("mangrove_fence");
    }

    @Override
    public @Nullable BlockBase mangroveFenceGate() {
        return get("mangrove_fence_gate");
    }

    @Override
    public @Nullable BlockBase mangroveHangingSign() {
        return get("mangrove_hanging_sign");
    }

    @Override
    public @Nullable BlockBase mangroveLeaves() {
        return get("mangrove_leaves");
    }

    @Override
    public @Nullable BlockBase mangroveLog() {
        return get("mangrove_log");
    }

    @Override
    public @Nullable BlockBase mangrovePlanks() {
        return get("mangrove_planks");
    }

    @Override
    public @Nullable BlockBase mangrovePressurePlate() {
        return get("mangrove_pressure_plate");
    }

    @Override
    public @Nullable BlockBase mangrovePropagule() {
        return get("mangrove_propagule");
    }

    @Override
    public @Nullable BlockBase mangroveRoots() {
        return get("mangrove_roots");
    }

    @Override
    public @Nullable BlockBase mangroveSign() {
        return get("mangrove_sign");
    }

    @Override
    public @Nullable BlockBase mangroveSlab() {
        return get("mangrove_slab");
    }

    @Override
    public @Nullable BlockBase mangroveStairs() {
        return get("mangrove_stairs");
    }

    @Override
    public @Nullable BlockBase mangroveTrapdoor() {
        return get("mangrove_trapdoor");
    }

    @Override
    public @Nullable BlockBase mangroveWallHangingSign() {
        return get("mangrove_wall_hanging_sign");
    }

    @Override
    public @Nullable BlockBase mangroveWallSign() {
        return get("mangrove_wall_sign");
    }

    @Override
    public @Nullable BlockBase mangroveWood() {
        return get("mangrove_wood");
    }

    @Override
    public @Nullable BlockBase mediumAmethystBud() {
        return get("medium_amethyst_bud");
    }

    @Override
    public @Nullable BlockBase melon() {
        return get("melon");
    }

    @Override
    public @Nullable BlockBase melonStem() {
        return get("melon_stem");
    }

    @Override
    public @Nullable BlockBase mossBlock() {
        return get("moss_block");
    }

    @Override
    public @Nullable BlockBase mossCarpet() {
        return get("moss_carpet");
    }

    @Override
    public @Nullable BlockBase mossyCobblestone() {
        return get("mossy_cobblestone");
    }

    @Override
    public @Nullable BlockBase mossyCobblestoneSlab() {
        return get("mossy_cobblestone_slab");
    }

    @Override
    public @Nullable BlockBase mossyCobblestoneStairs() {
        return get("mossy_cobblestone_stairs");
    }

    @Override
    public @Nullable BlockBase mossyCobblestoneWall() {
        return get("mossy_cobblestone_wall");
    }

    @Override
    public @Nullable BlockBase mossyStoneBrickSlab() {
        return get("mossy_stone_brick_slab");
    }

    @Override
    public @Nullable BlockBase mossyStoneBrickStairs() {
        return get("mossy_stone_brick_stairs");
    }

    @Override
    public @Nullable BlockBase mossyStoneBrickWall() {
        return get("mossy_stone_brick_wall");
    }

    @Override
    public @Nullable BlockBase mossyStoneBricks() {
        return get("mossy_stone_bricks");
    }

    @Override
    public @Nullable BlockBase movingPiston() {
        return get("moving_piston");
    }

    @Override
    public @Nullable BlockBase mud() {
        return get("mud");
    }

    @Override
    public @Nullable BlockBase mudBrickSlab() {
        return get("mud_brick_slab");
    }

    @Override
    public @Nullable BlockBase mudBrickStairs() {
        return get("mud_brick_stairs");
    }

    @Override
    public @Nullable BlockBase mudBrickWall() {
        return get("mud_brick_wall");
    }

    @Override
    public @Nullable BlockBase mudBricks() {
        return get("mud_bricks");
    }

    @Override
    public @Nullable BlockBase muddyMangroveRoots() {
        return get("muddy_mangrove_roots");
    }

    @Override
    public @Nullable BlockBase mushroomStem() {
        return get("mushroom_stem");
    }

    @Override
    public @Nullable BlockBase mycelium() {
        return get("mycelium");
    }

    @Override
    public @Nullable BlockBase netherBrickFence() {
        return get("nether_brick_fence");
    }

    @Override
    public @Nullable BlockBase netherBrickSlab() {
        return get("nether_brick_slab");
    }

    @Override
    public @Nullable BlockBase netherBrickStairs() {
        return get("nether_brick_stairs");
    }

    @Override
    public @Nullable BlockBase netherBrickWall() {
        return get("nether_brick_wall");
    }

    @Override
    public @Nullable BlockBase netherBricks() {
        return get("nether_bricks");
    }

    @Override
    public @Nullable BlockBase netherGoldOre() {
        return get("nether_gold_ore");
    }

    @Override
    public @Nullable BlockBase netherPortal() {
        return get("nether_portal");
    }

    @Override
    public @Nullable BlockBase netherQuartzOre() {
        return get("nether_quartz_ore");
    }

    @Override
    public @Nullable BlockBase netherSprouts() {
        return get("nether_sprouts");
    }

    @Override
    public @Nullable BlockBase netherWart() {
        return get("nether_wart");
    }

    @Override
    public @Nullable BlockBase netherWartBlock() {
        return get("nether_wart_block");
    }

    @Override
    public @Nullable BlockBase netheriteBlock() {
        return get("netherite_block");
    }

    @Override
    public @Nullable BlockBase netherrack() {
        return get("netherrack");
    }

    @Override
    public @Nullable BlockBase noteBlock() {
        return get("note_block");
    }

    @Override
    public @Nullable BlockBase oakButton() {
        return get("oak_button");
    }

    @Override
    public @Nullable BlockBase oakDoor() {
        return get("oak_door");
    }

    @Override
    public @Nullable BlockBase oakFence() {
        return get("oak_fence");
    }

    @Override
    public @Nullable BlockBase oakFenceGate() {
        return get("oak_fence_gate");
    }

    @Override
    public @Nullable BlockBase oakHangingSign() {
        return get("oak_hanging_sign");
    }

    @Override
    public @Nullable BlockBase oakLeaves() {
        return get("oak_leaves");
    }

    @Override
    public @Nullable BlockBase oakLog() {
        return get("oak_log");
    }

    @Override
    public @Nullable BlockBase oakPlanks() {
        return get("oak_planks");
    }

    @Override
    public @Nullable BlockBase oakPressurePlate() {
        return get("oak_pressure_plate");
    }

    @Override
    public @Nullable BlockBase oakSapling() {
        return get("oak_sapling");
    }

    @Override
    public @Nullable BlockBase oakSign() {
        return get("oak_sign");
    }

    @Override
    public @Nullable BlockBase oakSlab() {
        return get("oak_slab");
    }

    @Override
    public @Nullable BlockBase oakStairs() {
        return get("oak_stairs");
    }

    @Override
    public @Nullable BlockBase oakTrapdoor() {
        return get("oak_trapdoor");
    }

    @Override
    public @Nullable BlockBase oakWallHangingSign() {
        return get("oak_wall_hanging_sign");
    }

    @Override
    public @Nullable BlockBase oakWallSign() {
        return get("oak_wall_sign");
    }

    @Override
    public @Nullable BlockBase oakWood() {
        return get("oak_wood");
    }

    @Override
    public @Nullable BlockBase observer() {
        return get("observer");
    }

    @Override
    public @Nullable BlockBase obsidian() {
        return get("obsidian");
    }

    @Override
    public @Nullable BlockBase ochreFroglight() {
        return get("ochre_froglight");
    }

    @Override
    public @Nullable BlockBase orangeBanner() {
        return get("orange_banner");
    }

    @Override
    public @Nullable BlockBase orangeBed() {
        return get("orange_bed");
    }

    @Override
    public @Nullable BlockBase orangeCandle() {
        return get("orange_candle");
    }

    @Override
    public @Nullable BlockBase orangeCandleCake() {
        return get("orange_candle_cake");
    }

    @Override
    public @Nullable BlockBase orangeCarpet() {
        return get("orange_carpet");
    }

    @Override
    public @Nullable BlockBase orangeConcrete() {
        return get("orange_concrete");
    }

    @Override
    public @Nullable BlockBase orangeConcretePowder() {
        return get("orange_concrete_powder");
    }

    @Override
    public @Nullable BlockBase orangeGlazedTerracotta() {
        return get("orange_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase orangeShulkerBox() {
        return get("orange_shulker_box");
    }

    @Override
    public @Nullable BlockBase orangeStainedGlass() {
        return get("orange_stained_glass");
    }

    @Override
    public @Nullable BlockBase orangeStainedGlassPane() {
        return get("orange_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase orangeTerracotta() {
        return get("orange_terracotta");
    }

    @Override
    public @Nullable BlockBase orangeTulip() {
        return get("orange_tulip");
    }

    @Override
    public @Nullable BlockBase orangeWallBanner() {
        return get("orange_wall_banner");
    }

    @Override
    public @Nullable BlockBase orangeWool() {
        return get("orange_wool");
    }

    @Override
    public @Nullable BlockBase oxeyeDaisy() {
        return get("oxeye_daisy");
    }

    @Override
    public @Nullable BlockBase oxidizedChiseledCopper() {
        return get("oxidized_chiseled_copper");
    }

    @Override
    public @Nullable BlockBase oxidizedCopper() {
        return get("oxidized_copper");
    }

    @Override
    public @Nullable BlockBase oxidizedCopperBulb() {
        return get("oxidized_copper_bulb");
    }

    @Override
    public @Nullable BlockBase oxidizedCopperDoor() {
        return get("oxidized_copper_door");
    }

    @Override
    public @Nullable BlockBase oxidizedCopperGrate() {
        return get("oxidized_copper_grate");
    }

    @Override
    public @Nullable BlockBase oxidizedCopperTrapdoor() {
        return get("oxidized_copper_trapdoor");
    }

    @Override
    public @Nullable BlockBase oxidizedCutCopper() {
        return get("oxidized_cut_copper");
    }

    @Override
    public @Nullable BlockBase oxidizedCutCopperSlab() {
        return get("oxidized_cut_copper_slab");
    }

    @Override
    public @Nullable BlockBase oxidizedCutCopperStairs() {
        return get("oxidized_cut_copper_stairs");
    }

    @Override
    public @Nullable BlockBase packedIce() {
        return get("packed_ice");
    }

    @Override
    public @Nullable BlockBase packedMud() {
        return get("packed_mud");
    }

    @Override
    public @Nullable BlockBase pearlescentFroglight() {
        return get("pearlescent_froglight");
    }

    @Override
    public @Nullable BlockBase peony() {
        return get("peony");
    }

    @Override
    public @Nullable BlockBase petrifiedOakSlab() {
        return get("petrified_oak_slab");
    }

    @Override
    public @Nullable BlockBase piglinHead() {
        return get("piglin_head");
    }

    @Override
    public @Nullable BlockBase piglinWallHead() {
        return get("piglin_wall_head");
    }

    @Override
    public @Nullable BlockBase pinkBanner() {
        return get("pink_banner");
    }

    @Override
    public @Nullable BlockBase pinkBed() {
        return get("pink_bed");
    }

    @Override
    public @Nullable BlockBase pinkCandle() {
        return get("pink_candle");
    }

    @Override
    public @Nullable BlockBase pinkCandleCake() {
        return get("pink_candle_cake");
    }

    @Override
    public @Nullable BlockBase pinkCarpet() {
        return get("pink_carpet");
    }

    @Override
    public @Nullable BlockBase pinkConcrete() {
        return get("pink_concrete");
    }

    @Override
    public @Nullable BlockBase pinkConcretePowder() {
        return get("pink_concrete_powder");
    }

    @Override
    public @Nullable BlockBase pinkGlazedTerracotta() {
        return get("pink_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase pinkPetals() {
        return get("pink_petals");
    }

    @Override
    public @Nullable BlockBase pinkShulkerBox() {
        return get("pink_shulker_box");
    }

    @Override
    public @Nullable BlockBase pinkStainedGlass() {
        return get("pink_stained_glass");
    }

    @Override
    public @Nullable BlockBase pinkStainedGlassPane() {
        return get("pink_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase pinkTerracotta() {
        return get("pink_terracotta");
    }

    @Override
    public @Nullable BlockBase pinkTulip() {
        return get("pink_tulip");
    }

    @Override
    public @Nullable BlockBase pinkWallBanner() {
        return get("pink_wall_banner");
    }

    @Override
    public @Nullable BlockBase pinkWool() {
        return get("pink_wool");
    }

    @Override
    public @Nullable BlockBase piston() {
        return get("piston");
    }

    @Override
    public @Nullable BlockBase pistonHead() {
        return get("piston_head");
    }

    @Override
    public @Nullable BlockBase pitcherCrop() {
        return get("pitcher_crop");
    }

    @Override
    public @Nullable BlockBase pitcherPlant() {
        return get("pitcher_plant");
    }

    @Override
    public @Nullable BlockBase playerHead() {
        return get("player_head");
    }

    @Override
    public @Nullable BlockBase playerWallHead() {
        return get("player_wall_head");
    }

    @Override
    public @Nullable BlockBase podzol() {
        return get("podzol");
    }

    @Override
    public @Nullable BlockBase pointedDripstone() {
        return get("pointed_dripstone");
    }

    @Override
    public @Nullable BlockBase polishedAndesite() {
        return get("polished_andesite");
    }

    @Override
    public @Nullable BlockBase polishedAndesiteSlab() {
        return get("polished_andesite_slab");
    }

    @Override
    public @Nullable BlockBase polishedAndesiteStairs() {
        return get("polished_andesite_stairs");
    }

    @Override
    public @Nullable BlockBase polishedBasalt() {
        return get("polished_basalt");
    }

    @Override
    public @Nullable BlockBase polishedBlackstone() {
        return get("polished_blackstone");
    }

    @Override
    public @Nullable BlockBase polishedBlackstoneBrickSlab() {
        return get("polished_blackstone_brick_slab");
    }

    @Override
    public @Nullable BlockBase polishedBlackstoneBrickStairs() {
        return get("polished_blackstone_brick_stairs");
    }

    @Override
    public @Nullable BlockBase polishedBlackstoneBrickWall() {
        return get("polished_blackstone_brick_wall");
    }

    @Override
    public @Nullable BlockBase polishedBlackstoneBricks() {
        return get("polished_blackstone_bricks");
    }

    @Override
    public @Nullable BlockBase polishedBlackstoneButton() {
        return get("polished_blackstone_button");
    }

    @Override
    public @Nullable BlockBase polishedBlackstonePressurePlate() {
        return get("polished_blackstone_pressure_plate");
    }

    @Override
    public @Nullable BlockBase polishedBlackstoneSlab() {
        return get("polished_blackstone_slab");
    }

    @Override
    public @Nullable BlockBase polishedBlackstoneStairs() {
        return get("polished_blackstone_stairs");
    }

    @Override
    public @Nullable BlockBase polishedBlackstoneWall() {
        return get("polished_blackstone_wall");
    }

    @Override
    public @Nullable BlockBase polishedDeepslate() {
        return get("polished_deepslate");
    }

    @Override
    public @Nullable BlockBase polishedDeepslateSlab() {
        return get("polished_deepslate_slab");
    }

    @Override
    public @Nullable BlockBase polishedDeepslateStairs() {
        return get("polished_deepslate_stairs");
    }

    @Override
    public @Nullable BlockBase polishedDeepslateWall() {
        return get("polished_deepslate_wall");
    }

    @Override
    public @Nullable BlockBase polishedDiorite() {
        return get("polished_diorite");
    }

    @Override
    public @Nullable BlockBase polishedDioriteSlab() {
        return get("polished_diorite_slab");
    }

    @Override
    public @Nullable BlockBase polishedDioriteStairs() {
        return get("polished_diorite_stairs");
    }

    @Override
    public @Nullable BlockBase polishedGranite() {
        return get("polished_granite");
    }

    @Override
    public @Nullable BlockBase polishedGraniteSlab() {
        return get("polished_granite_slab");
    }

    @Override
    public @Nullable BlockBase polishedGraniteStairs() {
        return get("polished_granite_stairs");
    }

    @Override
    public @Nullable BlockBase polishedTuff() {
        return get("polished_tuff");
    }

    @Override
    public @Nullable BlockBase polishedTuffSlab() {
        return get("polished_tuff_slab");
    }

    @Override
    public @Nullable BlockBase polishedTuffStairs() {
        return get("polished_tuff_stairs");
    }

    @Override
    public @Nullable BlockBase polishedTuffWall() {
        return get("polished_tuff_wall");
    }

    @Override
    public @Nullable BlockBase poppy() {
        return get("poppy");
    }

    @Override
    public @Nullable BlockBase potatoes() {
        return get("potatoes");
    }

    @Override
    public @Nullable BlockBase pottedAcaciaSapling() {
        return get("potted_acacia_sapling");
    }

    @Override
    public @Nullable BlockBase pottedAllium() {
        return get("potted_allium");
    }

    @Override
    public @Nullable BlockBase pottedAzaleaBush() {
        return get("potted_azalea_bush");
    }

    @Override
    public @Nullable BlockBase pottedAzureBluet() {
        return get("potted_azure_bluet");
    }

    @Override
    public @Nullable BlockBase pottedBamboo() {
        return get("potted_bamboo");
    }

    @Override
    public @Nullable BlockBase pottedBirchSapling() {
        return get("potted_birch_sapling");
    }

    @Override
    public @Nullable BlockBase pottedBlueOrchid() {
        return get("potted_blue_orchid");
    }

    @Override
    public @Nullable BlockBase pottedBrownMushroom() {
        return get("potted_brown_mushroom");
    }

    @Override
    public @Nullable BlockBase pottedCactus() {
        return get("potted_cactus");
    }

    @Override
    public @Nullable BlockBase pottedCherrySapling() {
        return get("potted_cherry_sapling");
    }

    @Override
    public @Nullable BlockBase pottedCornflower() {
        return get("potted_cornflower");
    }

    @Override
    public @Nullable BlockBase pottedCrimsonFungus() {
        return get("potted_crimson_fungus");
    }

    @Override
    public @Nullable BlockBase pottedCrimsonRoots() {
        return get("potted_crimson_roots");
    }

    @Override
    public @Nullable BlockBase pottedDandelion() {
        return get("potted_dandelion");
    }

    @Override
    public @Nullable BlockBase pottedDarkOakSapling() {
        return get("potted_dark_oak_sapling");
    }

    @Override
    public @Nullable BlockBase pottedDeadBush() {
        return get("potted_dead_bush");
    }

    @Override
    public @Nullable BlockBase pottedFern() {
        return get("potted_fern");
    }

    @Override
    public @Nullable BlockBase pottedFloweringAzaleaBush() {
        return get("potted_flowering_azalea_bush");
    }

    @Override
    public @Nullable BlockBase pottedJungleSapling() {
        return get("potted_jungle_sapling");
    }

    @Override
    public @Nullable BlockBase pottedLilyOfTheValley() {
        return get("potted_lily_of_the_valley");
    }

    @Override
    public @Nullable BlockBase pottedMangrovePropagule() {
        return get("potted_mangrove_propagule");
    }

    @Override
    public @Nullable BlockBase pottedOakSapling() {
        return get("potted_oak_sapling");
    }

    @Override
    public @Nullable BlockBase pottedOrangeTulip() {
        return get("potted_orange_tulip");
    }

    @Override
    public @Nullable BlockBase pottedOxeyeDaisy() {
        return get("potted_oxeye_daisy");
    }

    @Override
    public @Nullable BlockBase pottedPinkTulip() {
        return get("potted_pink_tulip");
    }

    @Override
    public @Nullable BlockBase pottedPoppy() {
        return get("potted_poppy");
    }

    @Override
    public @Nullable BlockBase pottedRedMushroom() {
        return get("potted_red_mushroom");
    }

    @Override
    public @Nullable BlockBase pottedRedTulip() {
        return get("potted_red_tulip");
    }

    @Override
    public @Nullable BlockBase pottedSpruceSapling() {
        return get("potted_spruce_sapling");
    }

    @Override
    public @Nullable BlockBase pottedTorchflower() {
        return get("potted_torchflower");
    }

    @Override
    public @Nullable BlockBase pottedWarpedFungus() {
        return get("potted_warped_fungus");
    }

    @Override
    public @Nullable BlockBase pottedWarpedRoots() {
        return get("potted_warped_roots");
    }

    @Override
    public @Nullable BlockBase pottedWhiteTulip() {
        return get("potted_white_tulip");
    }

    @Override
    public @Nullable BlockBase pottedWitherRose() {
        return get("potted_wither_rose");
    }

    @Override
    public @Nullable BlockBase powderSnow() {
        return get("powder_snow");
    }

    @Override
    public @Nullable BlockBase powderSnowCauldron() {
        return get("powder_snow_cauldron");
    }

    @Override
    public @Nullable BlockBase poweredRail() {
        return get("powered_rail");
    }

    @Override
    public @Nullable BlockBase prismarine() {
        return get("prismarine");
    }

    @Override
    public @Nullable BlockBase prismarineBrickSlab() {
        return get("prismarine_brick_slab");
    }

    @Override
    public @Nullable BlockBase prismarineBrickStairs() {
        return get("prismarine_brick_stairs");
    }

    @Override
    public @Nullable BlockBase prismarineBricks() {
        return get("prismarine_bricks");
    }

    @Override
    public @Nullable BlockBase prismarineSlab() {
        return get("prismarine_slab");
    }

    @Override
    public @Nullable BlockBase prismarineStairs() {
        return get("prismarine_stairs");
    }

    @Override
    public @Nullable BlockBase prismarineWall() {
        return get("prismarine_wall");
    }

    @Override
    public @Nullable BlockBase pumpkin() {
        return get("pumpkin");
    }

    @Override
    public @Nullable BlockBase pumpkinStem() {
        return get("pumpkin_stem");
    }

    @Override
    public @Nullable BlockBase purpleBanner() {
        return get("purple_banner");
    }

    @Override
    public @Nullable BlockBase purpleBed() {
        return get("purple_bed");
    }

    @Override
    public @Nullable BlockBase purpleCandle() {
        return get("purple_candle");
    }

    @Override
    public @Nullable BlockBase purpleCandleCake() {
        return get("purple_candle_cake");
    }

    @Override
    public @Nullable BlockBase purpleCarpet() {
        return get("purple_carpet");
    }

    @Override
    public @Nullable BlockBase purpleConcrete() {
        return get("purple_concrete");
    }

    @Override
    public @Nullable BlockBase purpleConcretePowder() {
        return get("purple_concrete_powder");
    }

    @Override
    public @Nullable BlockBase purpleGlazedTerracotta() {
        return get("purple_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase purpleShulkerBox() {
        return get("purple_shulker_box");
    }

    @Override
    public @Nullable BlockBase purpleStainedGlass() {
        return get("purple_stained_glass");
    }

    @Override
    public @Nullable BlockBase purpleStainedGlassPane() {
        return get("purple_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase purpleTerracotta() {
        return get("purple_terracotta");
    }

    @Override
    public @Nullable BlockBase purpleWallBanner() {
        return get("purple_wall_banner");
    }

    @Override
    public @Nullable BlockBase purpleWool() {
        return get("purple_wool");
    }

    @Override
    public @Nullable BlockBase purpurBlock() {
        return get("purpur_block");
    }

    @Override
    public @Nullable BlockBase purpurPillar() {
        return get("purpur_pillar");
    }

    @Override
    public @Nullable BlockBase purpurSlab() {
        return get("purpur_slab");
    }

    @Override
    public @Nullable BlockBase purpurStairs() {
        return get("purpur_stairs");
    }

    @Override
    public @Nullable BlockBase quartzBlock() {
        return get("quartz_block");
    }

    @Override
    public @Nullable BlockBase quartzBricks() {
        return get("quartz_bricks");
    }

    @Override
    public @Nullable BlockBase quartzPillar() {
        return get("quartz_pillar");
    }

    @Override
    public @Nullable BlockBase quartzSlab() {
        return get("quartz_slab");
    }

    @Override
    public @Nullable BlockBase quartzStairs() {
        return get("quartz_stairs");
    }

    @Override
    public @Nullable BlockBase rail() {
        return get("rail");
    }

    @Override
    public @Nullable BlockBase rawCopperBlock() {
        return get("raw_copper_block");
    }

    @Override
    public @Nullable BlockBase rawGoldBlock() {
        return get("raw_gold_block");
    }

    @Override
    public @Nullable BlockBase rawIronBlock() {
        return get("raw_iron_block");
    }

    @Override
    public @Nullable BlockBase redBanner() {
        return get("red_banner");
    }

    @Override
    public @Nullable BlockBase redBed() {
        return get("red_bed");
    }

    @Override
    public @Nullable BlockBase redCandle() {
        return get("red_candle");
    }

    @Override
    public @Nullable BlockBase redCandleCake() {
        return get("red_candle_cake");
    }

    @Override
    public @Nullable BlockBase redCarpet() {
        return get("red_carpet");
    }

    @Override
    public @Nullable BlockBase redConcrete() {
        return get("red_concrete");
    }

    @Override
    public @Nullable BlockBase redConcretePowder() {
        return get("red_concrete_powder");
    }

    @Override
    public @Nullable BlockBase redGlazedTerracotta() {
        return get("red_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase redMushroom() {
        return get("red_mushroom");
    }

    @Override
    public @Nullable BlockBase redMushroomBlock() {
        return get("red_mushroom_block");
    }

    @Override
    public @Nullable BlockBase redNetherBrickSlab() {
        return get("red_nether_brick_slab");
    }

    @Override
    public @Nullable BlockBase redNetherBrickStairs() {
        return get("red_nether_brick_stairs");
    }

    @Override
    public @Nullable BlockBase redNetherBrickWall() {
        return get("red_nether_brick_wall");
    }

    @Override
    public @Nullable BlockBase redNetherBricks() {
        return get("red_nether_bricks");
    }

    @Override
    public @Nullable BlockBase redSand() {
        return get("red_sand");
    }

    @Override
    public @Nullable BlockBase redSandstone() {
        return get("red_sandstone");
    }

    @Override
    public @Nullable BlockBase redSandstoneSlab() {
        return get("red_sandstone_slab");
    }

    @Override
    public @Nullable BlockBase redSandstoneStairs() {
        return get("red_sandstone_stairs");
    }

    @Override
    public @Nullable BlockBase redSandstoneWall() {
        return get("red_sandstone_wall");
    }

    @Override
    public @Nullable BlockBase redShulkerBox() {
        return get("red_shulker_box");
    }

    @Override
    public @Nullable BlockBase redStainedGlass() {
        return get("red_stained_glass");
    }

    @Override
    public @Nullable BlockBase redStainedGlassPane() {
        return get("red_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase redTerracotta() {
        return get("red_terracotta");
    }

    @Override
    public @Nullable BlockBase redTulip() {
        return get("red_tulip");
    }

    @Override
    public @Nullable BlockBase redWallBanner() {
        return get("red_wall_banner");
    }

    @Override
    public @Nullable BlockBase redWool() {
        return get("red_wool");
    }

    @Override
    public @Nullable BlockBase redstoneBlock() {
        return get("redstone_block");
    }

    @Override
    public @Nullable BlockBase redstoneLamp() {
        return get("redstone_lamp");
    }

    @Override
    public @Nullable BlockBase redstoneOre() {
        return get("redstone_ore");
    }

    @Override
    public @Nullable BlockBase redstoneTorch() {
        return get("redstone_torch");
    }

    @Override
    public @Nullable BlockBase redstoneWallTorch() {
        return get("redstone_wall_torch");
    }

    @Override
    public @Nullable BlockBase redstoneWire() {
        return get("redstone_wire");
    }

    @Override
    public @Nullable BlockBase reinforcedDeepslate() {
        return get("reinforced_deepslate");
    }

    @Override
    public @Nullable BlockBase repeater() {
        return get("repeater");
    }

    @Override
    public @Nullable BlockBase repeatingCommandBlock() {
        return get("repeating_command_block");
    }

    @Override
    public @Nullable BlockBase respawnAnchor() {
        return get("respawn_anchor");
    }

    @Override
    public @Nullable BlockBase rootedDirt() {
        return get("rooted_dirt");
    }

    @Override
    public @Nullable BlockBase roseBush() {
        return get("rose_bush");
    }

    @Override
    public @Nullable BlockBase sand() {
        return get("sand");
    }

    @Override
    public @Nullable BlockBase sandstone() {
        return get("sandstone");
    }

    @Override
    public @Nullable BlockBase sandstoneSlab() {
        return get("sandstone_slab");
    }

    @Override
    public @Nullable BlockBase sandstoneStairs() {
        return get("sandstone_stairs");
    }

    @Override
    public @Nullable BlockBase sandstoneWall() {
        return get("sandstone_wall");
    }

    @Override
    public @Nullable BlockBase scaffolding() {
        return get("scaffolding");
    }

    @Override
    public @Nullable BlockBase sculk() {
        return get("sculk");
    }

    @Override
    public @Nullable BlockBase sculkCatalyst() {
        return get("sculk_catalyst");
    }

    @Override
    public @Nullable BlockBase sculkSensor() {
        return get("sculk_sensor");
    }

    @Override
    public @Nullable BlockBase sculkShrieker() {
        return get("sculk_shrieker");
    }

    @Override
    public @Nullable BlockBase sculkVein() {
        return get("sculk_vein");
    }

    @Override
    public @Nullable BlockBase seaLantern() {
        return get("sea_lantern");
    }

    @Override
    public @Nullable BlockBase seaPickle() {
        return get("sea_pickle");
    }

    @Override
    public @Nullable BlockBase seagrass() {
        return get("seagrass");
    }

    @Override
    public @Nullable BlockBase shortGrass() {
        return get("short_grass");
    }

    @Override
    public @Nullable BlockBase shroomlight() {
        return get("shroomlight");
    }

    @Override
    public @Nullable BlockBase shulkerBox() {
        return get("shulker_box");
    }

    @Override
    public @Nullable BlockBase skeletonSkull() {
        return get("skeleton_skull");
    }

    @Override
    public @Nullable BlockBase skeletonWallSkull() {
        return get("skeleton_wall_skull");
    }

    @Override
    public @Nullable BlockBase slimeBlock() {
        return get("slime_block");
    }

    @Override
    public @Nullable BlockBase smallAmethystBud() {
        return get("small_amethyst_bud");
    }

    @Override
    public @Nullable BlockBase smallDripleaf() {
        return get("small_dripleaf");
    }

    @Override
    public @Nullable BlockBase smithingTable() {
        return get("smithing_table");
    }

    @Override
    public @Nullable BlockBase smoker() {
        return get("smoker");
    }

    @Override
    public @Nullable BlockBase smoothBasalt() {
        return get("smooth_basalt");
    }

    @Override
    public @Nullable BlockBase smoothQuartz() {
        return get("smooth_quartz");
    }

    @Override
    public @Nullable BlockBase smoothQuartzSlab() {
        return get("smooth_quartz_slab");
    }

    @Override
    public @Nullable BlockBase smoothQuartzStairs() {
        return get("smooth_quartz_stairs");
    }

    @Override
    public @Nullable BlockBase smoothRedSandstone() {
        return get("smooth_red_sandstone");
    }

    @Override
    public @Nullable BlockBase smoothRedSandstoneSlab() {
        return get("smooth_red_sandstone_slab");
    }

    @Override
    public @Nullable BlockBase smoothRedSandstoneStairs() {
        return get("smooth_red_sandstone_stairs");
    }

    @Override
    public @Nullable BlockBase smoothSandstone() {
        return get("smooth_sandstone");
    }

    @Override
    public @Nullable BlockBase smoothSandstoneSlab() {
        return get("smooth_sandstone_slab");
    }

    @Override
    public @Nullable BlockBase smoothSandstoneStairs() {
        return get("smooth_sandstone_stairs");
    }

    @Override
    public @Nullable BlockBase smoothStone() {
        return get("smooth_stone");
    }

    @Override
    public @Nullable BlockBase smoothStoneSlab() {
        return get("smooth_stone_slab");
    }

    @Override
    public @Nullable BlockBase snifferEgg() {
        return get("sniffer_egg");
    }

    @Override
    public @Nullable BlockBase snow() {
        return get("snow");
    }

    @Override
    public @Nullable BlockBase snowBlock() {
        return get("snow_block");
    }

    @Override
    public @Nullable BlockBase soulCampfire() {
        return get("soul_campfire");
    }

    @Override
    public @Nullable BlockBase soulFire() {
        return get("soul_fire");
    }

    @Override
    public @Nullable BlockBase soulLantern() {
        return get("soul_lantern");
    }

    @Override
    public @Nullable BlockBase soulSand() {
        return get("soul_sand");
    }

    @Override
    public @Nullable BlockBase soulSoil() {
        return get("soul_soil");
    }

    @Override
    public @Nullable BlockBase soulTorch() {
        return get("soul_torch");
    }

    @Override
    public @Nullable BlockBase soulWallTorch() {
        return get("soul_wall_torch");
    }

    @Override
    public @Nullable BlockBase spawner() {
        return get("spawner");
    }

    @Override
    public @Nullable BlockBase sponge() {
        return get("sponge");
    }

    @Override
    public @Nullable BlockBase sporeBlossom() {
        return get("spore_blossom");
    }

    @Override
    public @Nullable BlockBase spruceButton() {
        return get("spruce_button");
    }

    @Override
    public @Nullable BlockBase spruceDoor() {
        return get("spruce_door");
    }

    @Override
    public @Nullable BlockBase spruceFence() {
        return get("spruce_fence");
    }

    @Override
    public @Nullable BlockBase spruceFenceGate() {
        return get("spruce_fence_gate");
    }

    @Override
    public @Nullable BlockBase spruceHangingSign() {
        return get("spruce_hanging_sign");
    }

    @Override
    public @Nullable BlockBase spruceLeaves() {
        return get("spruce_leaves");
    }

    @Override
    public @Nullable BlockBase spruceLog() {
        return get("spruce_log");
    }

    @Override
    public @Nullable BlockBase sprucePlanks() {
        return get("spruce_planks");
    }

    @Override
    public @Nullable BlockBase sprucePressurePlate() {
        return get("spruce_pressure_plate");
    }

    @Override
    public @Nullable BlockBase spruceSapling() {
        return get("spruce_sapling");
    }

    @Override
    public @Nullable BlockBase spruceSign() {
        return get("spruce_sign");
    }

    @Override
    public @Nullable BlockBase spruceSlab() {
        return get("spruce_slab");
    }

    @Override
    public @Nullable BlockBase spruceStairs() {
        return get("spruce_stairs");
    }

    @Override
    public @Nullable BlockBase spruceTrapdoor() {
        return get("spruce_trapdoor");
    }

    @Override
    public @Nullable BlockBase spruceWallHangingSign() {
        return get("spruce_wall_hanging_sign");
    }

    @Override
    public @Nullable BlockBase spruceWallSign() {
        return get("spruce_wall_sign");
    }

    @Override
    public @Nullable BlockBase spruceWood() {
        return get("spruce_wood");
    }

    @Override
    public @Nullable BlockBase stickyPiston() {
        return get("sticky_piston");
    }

    @Override
    public @Nullable BlockBase stone() {
        return get("stone");
    }

    @Override
    public @Nullable BlockBase stoneBrickSlab() {
        return get("stone_brick_slab");
    }

    @Override
    public @Nullable BlockBase stoneBrickStairs() {
        return get("stone_brick_stairs");
    }

    @Override
    public @Nullable BlockBase stoneBrickWall() {
        return get("stone_brick_wall");
    }

    @Override
    public @Nullable BlockBase stoneBricks() {
        return get("stone_bricks");
    }

    @Override
    public @Nullable BlockBase stoneButton() {
        return get("stone_button");
    }

    @Override
    public @Nullable BlockBase stonePressurePlate() {
        return get("stone_pressure_plate");
    }

    @Override
    public @Nullable BlockBase stoneSlab() {
        return get("stone_slab");
    }

    @Override
    public @Nullable BlockBase stoneStairs() {
        return get("stone_stairs");
    }

    @Override
    public @Nullable BlockBase stonecutter() {
        return get("stonecutter");
    }

    @Override
    public @Nullable BlockBase strippedAcaciaLog() {
        return get("stripped_acacia_log");
    }

    @Override
    public @Nullable BlockBase strippedAcaciaWood() {
        return get("stripped_acacia_wood");
    }

    @Override
    public @Nullable BlockBase strippedBambooBlock() {
        return get("stripped_bamboo_block");
    }

    @Override
    public @Nullable BlockBase strippedBirchLog() {
        return get("stripped_birch_log");
    }

    @Override
    public @Nullable BlockBase strippedBirchWood() {
        return get("stripped_birch_wood");
    }

    @Override
    public @Nullable BlockBase strippedCherryLog() {
        return get("stripped_cherry_log");
    }

    @Override
    public @Nullable BlockBase strippedCherryWood() {
        return get("stripped_cherry_wood");
    }

    @Override
    public @Nullable BlockBase strippedCrimsonHyphae() {
        return get("stripped_crimson_hyphae");
    }

    @Override
    public @Nullable BlockBase strippedCrimsonStem() {
        return get("stripped_crimson_stem");
    }

    @Override
    public @Nullable BlockBase strippedDarkOakLog() {
        return get("stripped_dark_oak_log");
    }

    @Override
    public @Nullable BlockBase strippedDarkOakWood() {
        return get("stripped_dark_oak_wood");
    }

    @Override
    public @Nullable BlockBase strippedJungleLog() {
        return get("stripped_jungle_log");
    }

    @Override
    public @Nullable BlockBase strippedJungleWood() {
        return get("stripped_jungle_wood");
    }

    @Override
    public @Nullable BlockBase strippedMangroveLog() {
        return get("stripped_mangrove_log");
    }

    @Override
    public @Nullable BlockBase strippedMangroveWood() {
        return get("stripped_mangrove_wood");
    }

    @Override
    public @Nullable BlockBase strippedOakLog() {
        return get("stripped_oak_log");
    }

    @Override
    public @Nullable BlockBase strippedOakWood() {
        return get("stripped_oak_wood");
    }

    @Override
    public @Nullable BlockBase strippedSpruceLog() {
        return get("stripped_spruce_log");
    }

    @Override
    public @Nullable BlockBase strippedSpruceWood() {
        return get("stripped_spruce_wood");
    }

    @Override
    public @Nullable BlockBase strippedWarpedHyphae() {
        return get("stripped_warped_hyphae");
    }

    @Override
    public @Nullable BlockBase strippedWarpedStem() {
        return get("stripped_warped_stem");
    }

    @Override
    public @Nullable BlockBase structureBlock() {
        return get("structure_block");
    }

    @Override
    public @Nullable BlockBase structureVoid() {
        return get("structure_void");
    }

    @Override
    public @Nullable BlockBase sugarCane() {
        return get("sugar_cane");
    }

    @Override
    public @Nullable BlockBase sunflower() {
        return get("sunflower");
    }

    @Override
    public @Nullable BlockBase suspiciousGravel() {
        return get("suspicious_gravel");
    }

    @Override
    public @Nullable BlockBase suspiciousSand() {
        return get("suspicious_sand");
    }

    @Override
    public @Nullable BlockBase sweetBerryBush() {
        return get("sweet_berry_bush");
    }

    @Override
    public @Nullable BlockBase tallGrass() {
        return get("tall_grass");
    }

    @Override
    public @Nullable BlockBase tallSeagrass() {
        return get("tall_seagrass");
    }

    @Override
    public @Nullable BlockBase target() {
        return get("target");
    }

    @Override
    public @Nullable BlockBase terracotta() {
        return get("terracotta");
    }

    @Override
    public @Nullable BlockBase tintedGlass() {
        return get("tinted_glass");
    }

    @Override
    public @Nullable BlockBase tnt() {
        return get("tnt");
    }

    @Override
    public @Nullable BlockBase torch() {
        return get("torch");
    }

    @Override
    public @Nullable BlockBase torchflower() {
        return get("torchflower");
    }

    @Override
    public @Nullable BlockBase torchflowerCrop() {
        return get("torchflower_crop");
    }

    @Override
    public @Nullable BlockBase trappedChest() {
        return get("trapped_chest");
    }

    @Override
    public @Nullable BlockBase trialSpawner() {
        return get("trial_spawner");
    }

    @Override
    public @Nullable BlockBase tripwire() {
        return get("tripwire");
    }

    @Override
    public @Nullable BlockBase tripwireHook() {
        return get("tripwire_hook");
    }

    @Override
    public @Nullable BlockBase tubeCoral() {
        return get("tube_coral");
    }

    @Override
    public @Nullable BlockBase tubeCoralBlock() {
        return get("tube_coral_block");
    }

    @Override
    public @Nullable BlockBase tubeCoralFan() {
        return get("tube_coral_fan");
    }

    @Override
    public @Nullable BlockBase tubeCoralWallFan() {
        return get("tube_coral_wall_fan");
    }

    @Override
    public @Nullable BlockBase tuff() {
        return get("tuff");
    }

    @Override
    public @Nullable BlockBase tuffBrickSlab() {
        return get("tuff_brick_slab");
    }

    @Override
    public @Nullable BlockBase tuffBrickStairs() {
        return get("tuff_brick_stairs");
    }

    @Override
    public @Nullable BlockBase tuffBrickWall() {
        return get("tuff_brick_wall");
    }

    @Override
    public @Nullable BlockBase tuffBricks() {
        return get("tuff_bricks");
    }

    @Override
    public @Nullable BlockBase tuffSlab() {
        return get("tuff_slab");
    }

    @Override
    public @Nullable BlockBase tuffStairs() {
        return get("tuff_stairs");
    }

    @Override
    public @Nullable BlockBase tuffWall() {
        return get("tuff_wall");
    }

    @Override
    public @Nullable BlockBase turtleEgg() {
        return get("turtle_egg");
    }

    @Override
    public @Nullable BlockBase twistingVines() {
        return get("twisting_vines");
    }

    @Override
    public @Nullable BlockBase twistingVinesPlant() {
        return get("twisting_vines_plant");
    }

    @Override
    public @Nullable BlockBase vault() {
        return get("vault");
    }

    @Override
    public @Nullable BlockBase verdantFroglight() {
        return get("verdant_froglight");
    }

    @Override
    public @Nullable BlockBase vine() {
        return get("vine");
    }

    @Override
    public @Nullable BlockBase voidAir() {
        return get("void_air");
    }

    @Override
    public @Nullable BlockBase wallTorch() {
        return get("wall_torch");
    }

    @Override
    public @Nullable BlockBase warpedButton() {
        return get("warped_button");
    }

    @Override
    public @Nullable BlockBase warpedDoor() {
        return get("warped_door");
    }

    @Override
    public @Nullable BlockBase warpedFence() {
        return get("warped_fence");
    }

    @Override
    public @Nullable BlockBase warpedFenceGate() {
        return get("warped_fence_gate");
    }

    @Override
    public @Nullable BlockBase warpedFungus() {
        return get("warped_fungus");
    }

    @Override
    public @Nullable BlockBase warpedHangingSign() {
        return get("warped_hanging_sign");
    }

    @Override
    public @Nullable BlockBase warpedHyphae() {
        return get("warped_hyphae");
    }

    @Override
    public @Nullable BlockBase warpedNylium() {
        return get("warped_nylium");
    }

    @Override
    public @Nullable BlockBase warpedPlanks() {
        return get("warped_planks");
    }

    @Override
    public @Nullable BlockBase warpedPressurePlate() {
        return get("warped_pressure_plate");
    }

    @Override
    public @Nullable BlockBase warpedRoots() {
        return get("warped_roots");
    }

    @Override
    public @Nullable BlockBase warpedSign() {
        return get("warped_sign");
    }

    @Override
    public @Nullable BlockBase warpedSlab() {
        return get("warped_slab");
    }

    @Override
    public @Nullable BlockBase warpedStairs() {
        return get("warped_stairs");
    }

    @Override
    public @Nullable BlockBase warpedStem() {
        return get("warped_stem");
    }

    @Override
    public @Nullable BlockBase warpedTrapdoor() {
        return get("warped_trapdoor");
    }

    @Override
    public @Nullable BlockBase warpedWallHangingSign() {
        return get("warped_wall_hanging_sign");
    }

    @Override
    public @Nullable BlockBase warpedWallSign() {
        return get("warped_wall_sign");
    }

    @Override
    public @Nullable BlockBase warpedWartBlock() {
        return get("warped_wart_block");
    }

    @Override
    public @Nullable BlockBase water() {
        return get("water");
    }

    @Override
    public @Nullable BlockBase waterCauldron() {
        return get("water_cauldron");
    }

    @Override
    public @Nullable BlockBase waxedChiseledCopper() {
        return get("waxed_chiseled_copper");
    }

    @Override
    public @Nullable BlockBase waxedCopperBlock() {
        return get("waxed_copper_block");
    }

    @Override
    public @Nullable BlockBase waxedCopperBulb() {
        return get("waxed_copper_bulb");
    }

    @Override
    public @Nullable BlockBase waxedCopperDoor() {
        return get("waxed_copper_door");
    }

    @Override
    public @Nullable BlockBase waxedCopperGrate() {
        return get("waxed_copper_grate");
    }

    @Override
    public @Nullable BlockBase waxedCopperTrapdoor() {
        return get("waxed_copper_trapdoor");
    }

    @Override
    public @Nullable BlockBase waxedCutCopper() {
        return get("waxed_cut_copper");
    }

    @Override
    public @Nullable BlockBase waxedCutCopperSlab() {
        return get("waxed_cut_copper_slab");
    }

    @Override
    public @Nullable BlockBase waxedCutCopperStairs() {
        return get("waxed_cut_copper_stairs");
    }

    @Override
    public @Nullable BlockBase waxedExposedChiseledCopper() {
        return get("waxed_exposed_chiseled_copper");
    }

    @Override
    public @Nullable BlockBase waxedExposedCopper() {
        return get("waxed_exposed_copper");
    }

    @Override
    public @Nullable BlockBase waxedExposedCopperBulb() {
        return get("waxed_exposed_copper_bulb");
    }

    @Override
    public @Nullable BlockBase waxedExposedCopperDoor() {
        return get("waxed_exposed_copper_door");
    }

    @Override
    public @Nullable BlockBase waxedExposedCopperGrate() {
        return get("waxed_exposed_copper_grate");
    }

    @Override
    public @Nullable BlockBase waxedExposedCopperTrapdoor() {
        return get("waxed_exposed_copper_trapdoor");
    }

    @Override
    public @Nullable BlockBase waxedExposedCutCopper() {
        return get("waxed_exposed_cut_copper");
    }

    @Override
    public @Nullable BlockBase waxedExposedCutCopperSlab() {
        return get("waxed_exposed_cut_copper_slab");
    }

    @Override
    public @Nullable BlockBase waxedExposedCutCopperStairs() {
        return get("waxed_exposed_cut_copper_stairs");
    }

    @Override
    public @Nullable BlockBase waxedOxidizedChiseledCopper() {
        return get("waxed_oxidized_chiseled_copper");
    }

    @Override
    public @Nullable BlockBase waxedOxidizedCopper() {
        return get("waxed_oxidized_copper");
    }

    @Override
    public @Nullable BlockBase waxedOxidizedCopperBulb() {
        return get("waxed_oxidized_copper_bulb");
    }

    @Override
    public @Nullable BlockBase waxedOxidizedCopperDoor() {
        return get("waxed_oxidized_copper_door");
    }

    @Override
    public @Nullable BlockBase waxedOxidizedCopperGrate() {
        return get("waxed_oxidized_copper_grate");
    }

    @Override
    public @Nullable BlockBase waxedOxidizedCopperTrapdoor() {
        return get("waxed_oxidized_copper_trapdoor");
    }

    @Override
    public @Nullable BlockBase waxedOxidizedCutCopper() {
        return get("waxed_oxidized_cut_copper");
    }

    @Override
    public @Nullable BlockBase waxedOxidizedCutCopperSlab() {
        return get("waxed_oxidized_cut_copper_slab");
    }

    @Override
    public @Nullable BlockBase waxedOxidizedCutCopperStairs() {
        return get("waxed_oxidized_cut_copper_stairs");
    }

    @Override
    public @Nullable BlockBase waxedWeatheredChiseledCopper() {
        return get("waxed_weathered_chiseled_copper");
    }

    @Override
    public @Nullable BlockBase waxedWeatheredCopper() {
        return get("waxed_weathered_copper");
    }

    @Override
    public @Nullable BlockBase waxedWeatheredCopperBulb() {
        return get("waxed_weathered_copper_bulb");
    }

    @Override
    public @Nullable BlockBase waxedWeatheredCopperDoor() {
        return get("waxed_weathered_copper_door");
    }

    @Override
    public @Nullable BlockBase waxedWeatheredCopperGrate() {
        return get("waxed_weathered_copper_grate");
    }

    @Override
    public @Nullable BlockBase waxedWeatheredCopperTrapdoor() {
        return get("waxed_weathered_copper_trapdoor");
    }

    @Override
    public @Nullable BlockBase waxedWeatheredCutCopper() {
        return get("waxed_weathered_cut_copper");
    }

    @Override
    public @Nullable BlockBase waxedWeatheredCutCopperSlab() {
        return get("waxed_weathered_cut_copper_slab");
    }

    @Override
    public @Nullable BlockBase waxedWeatheredCutCopperStairs() {
        return get("waxed_weathered_cut_copper_stairs");
    }

    @Override
    public @Nullable BlockBase weatheredChiseledCopper() {
        return get("weathered_chiseled_copper");
    }

    @Override
    public @Nullable BlockBase weatheredCopper() {
        return get("weathered_copper");
    }

    @Override
    public @Nullable BlockBase weatheredCopperBulb() {
        return get("weathered_copper_bulb");
    }

    @Override
    public @Nullable BlockBase weatheredCopperDoor() {
        return get("weathered_copper_door");
    }

    @Override
    public @Nullable BlockBase weatheredCopperGrate() {
        return get("weathered_copper_grate");
    }

    @Override
    public @Nullable BlockBase weatheredCopperTrapdoor() {
        return get("weathered_copper_trapdoor");
    }

    @Override
    public @Nullable BlockBase weatheredCutCopper() {
        return get("weathered_cut_copper");
    }

    @Override
    public @Nullable BlockBase weatheredCutCopperSlab() {
        return get("weathered_cut_copper_slab");
    }

    @Override
    public @Nullable BlockBase weatheredCutCopperStairs() {
        return get("weathered_cut_copper_stairs");
    }

    @Override
    public @Nullable BlockBase weepingVines() {
        return get("weeping_vines");
    }

    @Override
    public @Nullable BlockBase weepingVinesPlant() {
        return get("weeping_vines_plant");
    }

    @Override
    public @Nullable BlockBase wetSponge() {
        return get("wet_sponge");
    }

    @Override
    public @Nullable BlockBase wheat() {
        return get("wheat");
    }

    @Override
    public @Nullable BlockBase whiteBanner() {
        return get("white_banner");
    }

    @Override
    public @Nullable BlockBase whiteBed() {
        return get("white_bed");
    }

    @Override
    public @Nullable BlockBase whiteCandle() {
        return get("white_candle");
    }

    @Override
    public @Nullable BlockBase whiteCandleCake() {
        return get("white_candle_cake");
    }

    @Override
    public @Nullable BlockBase whiteCarpet() {
        return get("white_carpet");
    }

    @Override
    public @Nullable BlockBase whiteConcrete() {
        return get("white_concrete");
    }

    @Override
    public @Nullable BlockBase whiteConcretePowder() {
        return get("white_concrete_powder");
    }

    @Override
    public @Nullable BlockBase whiteGlazedTerracotta() {
        return get("white_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase whiteShulkerBox() {
        return get("white_shulker_box");
    }

    @Override
    public @Nullable BlockBase whiteStainedGlass() {
        return get("white_stained_glass");
    }

    @Override
    public @Nullable BlockBase whiteStainedGlassPane() {
        return get("white_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase whiteTerracotta() {
        return get("white_terracotta");
    }

    @Override
    public @Nullable BlockBase whiteTulip() {
        return get("white_tulip");
    }

    @Override
    public @Nullable BlockBase whiteWallBanner() {
        return get("white_wall_banner");
    }

    @Override
    public @Nullable BlockBase whiteWool() {
        return get("white_wool");
    }

    @Override
    public @Nullable BlockBase witherRose() {
        return get("wither_rose");
    }

    @Override
    public @Nullable BlockBase witherSkeletonSkull() {
        return get("wither_skeleton_skull");
    }

    @Override
    public @Nullable BlockBase witherSkeletonWallSkull() {
        return get("wither_skeleton_wall_skull");
    }

    @Override
    public @Nullable BlockBase yellowBanner() {
        return get("yellow_banner");
    }

    @Override
    public @Nullable BlockBase yellowBed() {
        return get("yellow_bed");
    }

    @Override
    public @Nullable BlockBase yellowCandle() {
        return get("yellow_candle");
    }

    @Override
    public @Nullable BlockBase yellowCandleCake() {
        return get("yellow_candle_cake");
    }

    @Override
    public @Nullable BlockBase yellowCarpet() {
        return get("yellow_carpet");
    }

    @Override
    public @Nullable BlockBase yellowConcrete() {
        return get("yellow_concrete");
    }

    @Override
    public @Nullable BlockBase yellowConcretePowder() {
        return get("yellow_concrete_powder");
    }

    @Override
    public @Nullable BlockBase yellowGlazedTerracotta() {
        return get("yellow_glazed_terracotta");
    }

    @Override
    public @Nullable BlockBase yellowShulkerBox() {
        return get("yellow_shulker_box");
    }

    @Override
    public @Nullable BlockBase yellowStainedGlass() {
        return get("yellow_stained_glass");
    }

    @Override
    public @Nullable BlockBase yellowStainedGlassPane() {
        return get("yellow_stained_glass_pane");
    }

    @Override
    public @Nullable BlockBase yellowTerracotta() {
        return get("yellow_terracotta");
    }

    @Override
    public @Nullable BlockBase yellowWallBanner() {
        return get("yellow_wall_banner");
    }

    @Override
    public @Nullable BlockBase yellowWool() {
        return get("yellow_wool");
    }

    @Override
    public @Nullable BlockBase zombieHead() {
        return get("zombie_head");
    }

    @Override
    public @Nullable BlockBase zombieWallHead() {
        return get("zombie_wall_head");
    }

    private @Nullable BlockBase get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.BLOCK, Location.of("minecraft", id));
    }

}
