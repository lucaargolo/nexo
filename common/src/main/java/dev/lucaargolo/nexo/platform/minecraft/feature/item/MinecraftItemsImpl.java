package dev.lucaargolo.nexo.platform.minecraft.feature.item;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.item.MinecraftItems;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MinecraftItemsImpl implements MinecraftItems {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftItemsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @Nullable ItemBase acaciaBoat() {
        return get("acacia_boat");
    }

    @Override
    public @Nullable ItemBase acaciaButton() {
        return get("acacia_button");
    }

    @Override
    public @Nullable ItemBase acaciaChestBoat() {
        return get("acacia_chest_boat");
    }

    @Override
    public @Nullable ItemBase acaciaDoor() {
        return get("acacia_door");
    }

    @Override
    public @Nullable ItemBase acaciaFence() {
        return get("acacia_fence");
    }

    @Override
    public @Nullable ItemBase acaciaFenceGate() {
        return get("acacia_fence_gate");
    }

    @Override
    public @Nullable ItemBase acaciaHangingSign() {
        return get("acacia_hanging_sign");
    }

    @Override
    public @Nullable ItemBase acaciaLeaves() {
        return get("acacia_leaves");
    }

    @Override
    public @Nullable ItemBase acaciaLog() {
        return get("acacia_log");
    }

    @Override
    public @Nullable ItemBase acaciaPlanks() {
        return get("acacia_planks");
    }

    @Override
    public @Nullable ItemBase acaciaPressurePlate() {
        return get("acacia_pressure_plate");
    }

    @Override
    public @Nullable ItemBase acaciaSapling() {
        return get("acacia_sapling");
    }

    @Override
    public @Nullable ItemBase acaciaSign() {
        return get("acacia_sign");
    }

    @Override
    public @Nullable ItemBase acaciaSlab() {
        return get("acacia_slab");
    }

    @Override
    public @Nullable ItemBase acaciaStairs() {
        return get("acacia_stairs");
    }

    @Override
    public @Nullable ItemBase acaciaTrapdoor() {
        return get("acacia_trapdoor");
    }

    @Override
    public @Nullable ItemBase acaciaWood() {
        return get("acacia_wood");
    }

    @Override
    public @Nullable ItemBase activatorRail() {
        return get("activator_rail");
    }

    @Override
    public @Nullable ItemBase air() {
        return get("air");
    }

    @Override
    public @Nullable ItemBase allaySpawnEgg() {
        return get("allay_spawn_egg");
    }

    @Override
    public @Nullable ItemBase allium() {
        return get("allium");
    }

    @Override
    public @Nullable ItemBase amethystBlock() {
        return get("amethyst_block");
    }

    @Override
    public @Nullable ItemBase amethystCluster() {
        return get("amethyst_cluster");
    }

    @Override
    public @Nullable ItemBase amethystShard() {
        return get("amethyst_shard");
    }

    @Override
    public @Nullable ItemBase ancientDebris() {
        return get("ancient_debris");
    }

    @Override
    public @Nullable ItemBase andesite() {
        return get("andesite");
    }

    @Override
    public @Nullable ItemBase andesiteSlab() {
        return get("andesite_slab");
    }

    @Override
    public @Nullable ItemBase andesiteStairs() {
        return get("andesite_stairs");
    }

    @Override
    public @Nullable ItemBase andesiteWall() {
        return get("andesite_wall");
    }

    @Override
    public @Nullable ItemBase anglerPotterySherd() {
        return get("angler_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase anvil() {
        return get("anvil");
    }

    @Override
    public @Nullable ItemBase apple() {
        return get("apple");
    }

    @Override
    public @Nullable ItemBase archerPotterySherd() {
        return get("archer_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase armadilloScute() {
        return get("armadillo_scute");
    }

    @Override
    public @Nullable ItemBase armadilloSpawnEgg() {
        return get("armadillo_spawn_egg");
    }

    @Override
    public @Nullable ItemBase armorStand() {
        return get("armor_stand");
    }

    @Override
    public @Nullable ItemBase armsUpPotterySherd() {
        return get("arms_up_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase arrow() {
        return get("arrow");
    }

    @Override
    public @Nullable ItemBase axolotlBucket() {
        return get("axolotl_bucket");
    }

    @Override
    public @Nullable ItemBase axolotlSpawnEgg() {
        return get("axolotl_spawn_egg");
    }

    @Override
    public @Nullable ItemBase azalea() {
        return get("azalea");
    }

    @Override
    public @Nullable ItemBase azaleaLeaves() {
        return get("azalea_leaves");
    }

    @Override
    public @Nullable ItemBase azureBluet() {
        return get("azure_bluet");
    }

    @Override
    public @Nullable ItemBase bakedPotato() {
        return get("baked_potato");
    }

    @Override
    public @Nullable ItemBase bamboo() {
        return get("bamboo");
    }

    @Override
    public @Nullable ItemBase bambooBlock() {
        return get("bamboo_block");
    }

    @Override
    public @Nullable ItemBase bambooButton() {
        return get("bamboo_button");
    }

    @Override
    public @Nullable ItemBase bambooChestRaft() {
        return get("bamboo_chest_raft");
    }

    @Override
    public @Nullable ItemBase bambooDoor() {
        return get("bamboo_door");
    }

    @Override
    public @Nullable ItemBase bambooFence() {
        return get("bamboo_fence");
    }

    @Override
    public @Nullable ItemBase bambooFenceGate() {
        return get("bamboo_fence_gate");
    }

    @Override
    public @Nullable ItemBase bambooHangingSign() {
        return get("bamboo_hanging_sign");
    }

    @Override
    public @Nullable ItemBase bambooMosaic() {
        return get("bamboo_mosaic");
    }

    @Override
    public @Nullable ItemBase bambooMosaicSlab() {
        return get("bamboo_mosaic_slab");
    }

    @Override
    public @Nullable ItemBase bambooMosaicStairs() {
        return get("bamboo_mosaic_stairs");
    }

    @Override
    public @Nullable ItemBase bambooPlanks() {
        return get("bamboo_planks");
    }

    @Override
    public @Nullable ItemBase bambooPressurePlate() {
        return get("bamboo_pressure_plate");
    }

    @Override
    public @Nullable ItemBase bambooRaft() {
        return get("bamboo_raft");
    }

    @Override
    public @Nullable ItemBase bambooSign() {
        return get("bamboo_sign");
    }

    @Override
    public @Nullable ItemBase bambooSlab() {
        return get("bamboo_slab");
    }

    @Override
    public @Nullable ItemBase bambooStairs() {
        return get("bamboo_stairs");
    }

    @Override
    public @Nullable ItemBase bambooTrapdoor() {
        return get("bamboo_trapdoor");
    }

    @Override
    public @Nullable ItemBase barrel() {
        return get("barrel");
    }

    @Override
    public @Nullable ItemBase barrier() {
        return get("barrier");
    }

    @Override
    public @Nullable ItemBase basalt() {
        return get("basalt");
    }

    @Override
    public @Nullable ItemBase batSpawnEgg() {
        return get("bat_spawn_egg");
    }

    @Override
    public @Nullable ItemBase beacon() {
        return get("beacon");
    }

    @Override
    public @Nullable ItemBase bedrock() {
        return get("bedrock");
    }

    @Override
    public @Nullable ItemBase beeNest() {
        return get("bee_nest");
    }

    @Override
    public @Nullable ItemBase beeSpawnEgg() {
        return get("bee_spawn_egg");
    }

    @Override
    public @Nullable ItemBase beef() {
        return get("beef");
    }

    @Override
    public @Nullable ItemBase beehive() {
        return get("beehive");
    }

    @Override
    public @Nullable ItemBase beetroot() {
        return get("beetroot");
    }

    @Override
    public @Nullable ItemBase beetrootSeeds() {
        return get("beetroot_seeds");
    }

    @Override
    public @Nullable ItemBase beetrootSoup() {
        return get("beetroot_soup");
    }

    @Override
    public @Nullable ItemBase bell() {
        return get("bell");
    }

    @Override
    public @Nullable ItemBase bigDripleaf() {
        return get("big_dripleaf");
    }

    @Override
    public @Nullable ItemBase birchBoat() {
        return get("birch_boat");
    }

    @Override
    public @Nullable ItemBase birchButton() {
        return get("birch_button");
    }

    @Override
    public @Nullable ItemBase birchChestBoat() {
        return get("birch_chest_boat");
    }

    @Override
    public @Nullable ItemBase birchDoor() {
        return get("birch_door");
    }

    @Override
    public @Nullable ItemBase birchFence() {
        return get("birch_fence");
    }

    @Override
    public @Nullable ItemBase birchFenceGate() {
        return get("birch_fence_gate");
    }

    @Override
    public @Nullable ItemBase birchHangingSign() {
        return get("birch_hanging_sign");
    }

    @Override
    public @Nullable ItemBase birchLeaves() {
        return get("birch_leaves");
    }

    @Override
    public @Nullable ItemBase birchLog() {
        return get("birch_log");
    }

    @Override
    public @Nullable ItemBase birchPlanks() {
        return get("birch_planks");
    }

    @Override
    public @Nullable ItemBase birchPressurePlate() {
        return get("birch_pressure_plate");
    }

    @Override
    public @Nullable ItemBase birchSapling() {
        return get("birch_sapling");
    }

    @Override
    public @Nullable ItemBase birchSign() {
        return get("birch_sign");
    }

    @Override
    public @Nullable ItemBase birchSlab() {
        return get("birch_slab");
    }

    @Override
    public @Nullable ItemBase birchStairs() {
        return get("birch_stairs");
    }

    @Override
    public @Nullable ItemBase birchTrapdoor() {
        return get("birch_trapdoor");
    }

    @Override
    public @Nullable ItemBase birchWood() {
        return get("birch_wood");
    }

    @Override
    public @Nullable ItemBase blackBanner() {
        return get("black_banner");
    }

    @Override
    public @Nullable ItemBase blackBed() {
        return get("black_bed");
    }

    @Override
    public @Nullable ItemBase blackCandle() {
        return get("black_candle");
    }

    @Override
    public @Nullable ItemBase blackCarpet() {
        return get("black_carpet");
    }

    @Override
    public @Nullable ItemBase blackConcrete() {
        return get("black_concrete");
    }

    @Override
    public @Nullable ItemBase blackConcretePowder() {
        return get("black_concrete_powder");
    }

    @Override
    public @Nullable ItemBase blackDye() {
        return get("black_dye");
    }

    @Override
    public @Nullable ItemBase blackGlazedTerracotta() {
        return get("black_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase blackShulkerBox() {
        return get("black_shulker_box");
    }

    @Override
    public @Nullable ItemBase blackStainedGlass() {
        return get("black_stained_glass");
    }

    @Override
    public @Nullable ItemBase blackStainedGlassPane() {
        return get("black_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase blackTerracotta() {
        return get("black_terracotta");
    }

    @Override
    public @Nullable ItemBase blackWool() {
        return get("black_wool");
    }

    @Override
    public @Nullable ItemBase blackstone() {
        return get("blackstone");
    }

    @Override
    public @Nullable ItemBase blackstoneSlab() {
        return get("blackstone_slab");
    }

    @Override
    public @Nullable ItemBase blackstoneStairs() {
        return get("blackstone_stairs");
    }

    @Override
    public @Nullable ItemBase blackstoneWall() {
        return get("blackstone_wall");
    }

    @Override
    public @Nullable ItemBase bladePotterySherd() {
        return get("blade_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase blastFurnace() {
        return get("blast_furnace");
    }

    @Override
    public @Nullable ItemBase blazePowder() {
        return get("blaze_powder");
    }

    @Override
    public @Nullable ItemBase blazeRod() {
        return get("blaze_rod");
    }

    @Override
    public @Nullable ItemBase blazeSpawnEgg() {
        return get("blaze_spawn_egg");
    }

    @Override
    public @Nullable ItemBase blueBanner() {
        return get("blue_banner");
    }

    @Override
    public @Nullable ItemBase blueBed() {
        return get("blue_bed");
    }

    @Override
    public @Nullable ItemBase blueCandle() {
        return get("blue_candle");
    }

    @Override
    public @Nullable ItemBase blueCarpet() {
        return get("blue_carpet");
    }

    @Override
    public @Nullable ItemBase blueConcrete() {
        return get("blue_concrete");
    }

    @Override
    public @Nullable ItemBase blueConcretePowder() {
        return get("blue_concrete_powder");
    }

    @Override
    public @Nullable ItemBase blueDye() {
        return get("blue_dye");
    }

    @Override
    public @Nullable ItemBase blueGlazedTerracotta() {
        return get("blue_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase blueIce() {
        return get("blue_ice");
    }

    @Override
    public @Nullable ItemBase blueOrchid() {
        return get("blue_orchid");
    }

    @Override
    public @Nullable ItemBase blueShulkerBox() {
        return get("blue_shulker_box");
    }

    @Override
    public @Nullable ItemBase blueStainedGlass() {
        return get("blue_stained_glass");
    }

    @Override
    public @Nullable ItemBase blueStainedGlassPane() {
        return get("blue_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase blueTerracotta() {
        return get("blue_terracotta");
    }

    @Override
    public @Nullable ItemBase blueWool() {
        return get("blue_wool");
    }

    @Override
    public @Nullable ItemBase boggedSpawnEgg() {
        return get("bogged_spawn_egg");
    }

    @Override
    public @Nullable ItemBase boltArmorTrimSmithingTemplate() {
        return get("bolt_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase bone() {
        return get("bone");
    }

    @Override
    public @Nullable ItemBase boneBlock() {
        return get("bone_block");
    }

    @Override
    public @Nullable ItemBase boneMeal() {
        return get("bone_meal");
    }

    @Override
    public @Nullable ItemBase book() {
        return get("book");
    }

    @Override
    public @Nullable ItemBase bookshelf() {
        return get("bookshelf");
    }

    @Override
    public @Nullable ItemBase bow() {
        return get("bow");
    }

    @Override
    public @Nullable ItemBase bowl() {
        return get("bowl");
    }

    @Override
    public @Nullable ItemBase brainCoral() {
        return get("brain_coral");
    }

    @Override
    public @Nullable ItemBase brainCoralBlock() {
        return get("brain_coral_block");
    }

    @Override
    public @Nullable ItemBase brainCoralFan() {
        return get("brain_coral_fan");
    }

    @Override
    public @Nullable ItemBase bread() {
        return get("bread");
    }

    @Override
    public @Nullable ItemBase breezeRod() {
        return get("breeze_rod");
    }

    @Override
    public @Nullable ItemBase breezeSpawnEgg() {
        return get("breeze_spawn_egg");
    }

    @Override
    public @Nullable ItemBase brewerPotterySherd() {
        return get("brewer_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase brewingStand() {
        return get("brewing_stand");
    }

    @Override
    public @Nullable ItemBase brick() {
        return get("brick");
    }

    @Override
    public @Nullable ItemBase brickSlab() {
        return get("brick_slab");
    }

    @Override
    public @Nullable ItemBase brickStairs() {
        return get("brick_stairs");
    }

    @Override
    public @Nullable ItemBase brickWall() {
        return get("brick_wall");
    }

    @Override
    public @Nullable ItemBase bricks() {
        return get("bricks");
    }

    @Override
    public @Nullable ItemBase brownBanner() {
        return get("brown_banner");
    }

    @Override
    public @Nullable ItemBase brownBed() {
        return get("brown_bed");
    }

    @Override
    public @Nullable ItemBase brownCandle() {
        return get("brown_candle");
    }

    @Override
    public @Nullable ItemBase brownCarpet() {
        return get("brown_carpet");
    }

    @Override
    public @Nullable ItemBase brownConcrete() {
        return get("brown_concrete");
    }

    @Override
    public @Nullable ItemBase brownConcretePowder() {
        return get("brown_concrete_powder");
    }

    @Override
    public @Nullable ItemBase brownDye() {
        return get("brown_dye");
    }

    @Override
    public @Nullable ItemBase brownGlazedTerracotta() {
        return get("brown_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase brownMushroom() {
        return get("brown_mushroom");
    }

    @Override
    public @Nullable ItemBase brownMushroomBlock() {
        return get("brown_mushroom_block");
    }

    @Override
    public @Nullable ItemBase brownShulkerBox() {
        return get("brown_shulker_box");
    }

    @Override
    public @Nullable ItemBase brownStainedGlass() {
        return get("brown_stained_glass");
    }

    @Override
    public @Nullable ItemBase brownStainedGlassPane() {
        return get("brown_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase brownTerracotta() {
        return get("brown_terracotta");
    }

    @Override
    public @Nullable ItemBase brownWool() {
        return get("brown_wool");
    }

    @Override
    public @Nullable ItemBase brush() {
        return get("brush");
    }

    @Override
    public @Nullable ItemBase bubbleCoral() {
        return get("bubble_coral");
    }

    @Override
    public @Nullable ItemBase bubbleCoralBlock() {
        return get("bubble_coral_block");
    }

    @Override
    public @Nullable ItemBase bubbleCoralFan() {
        return get("bubble_coral_fan");
    }

    @Override
    public @Nullable ItemBase bucket() {
        return get("bucket");
    }

    @Override
    public @Nullable ItemBase buddingAmethyst() {
        return get("budding_amethyst");
    }

    @Override
    public @Nullable ItemBase bundle() {
        return get("bundle");
    }

    @Override
    public @Nullable ItemBase burnPotterySherd() {
        return get("burn_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase cactus() {
        return get("cactus");
    }

    @Override
    public @Nullable ItemBase cake() {
        return get("cake");
    }

    @Override
    public @Nullable ItemBase calcite() {
        return get("calcite");
    }

    @Override
    public @Nullable ItemBase calibratedSculkSensor() {
        return get("calibrated_sculk_sensor");
    }

    @Override
    public @Nullable ItemBase camelSpawnEgg() {
        return get("camel_spawn_egg");
    }

    @Override
    public @Nullable ItemBase campfire() {
        return get("campfire");
    }

    @Override
    public @Nullable ItemBase candle() {
        return get("candle");
    }

    @Override
    public @Nullable ItemBase carrot() {
        return get("carrot");
    }

    @Override
    public @Nullable ItemBase carrotOnAStick() {
        return get("carrot_on_a_stick");
    }

    @Override
    public @Nullable ItemBase cartographyTable() {
        return get("cartography_table");
    }

    @Override
    public @Nullable ItemBase carvedPumpkin() {
        return get("carved_pumpkin");
    }

    @Override
    public @Nullable ItemBase catSpawnEgg() {
        return get("cat_spawn_egg");
    }

    @Override
    public @Nullable ItemBase cauldron() {
        return get("cauldron");
    }

    @Override
    public @Nullable ItemBase caveSpiderSpawnEgg() {
        return get("cave_spider_spawn_egg");
    }

    @Override
    public @Nullable ItemBase chainCommandBlock() {
        return get("chain_command_block");
    }

    @Override
    public @Nullable ItemBase chainmailBoots() {
        return get("chainmail_boots");
    }

    @Override
    public @Nullable ItemBase chainmailChestplate() {
        return get("chainmail_chestplate");
    }

    @Override
    public @Nullable ItemBase chainmailHelmet() {
        return get("chainmail_helmet");
    }

    @Override
    public @Nullable ItemBase chainmailLeggings() {
        return get("chainmail_leggings");
    }

    @Override
    public @Nullable ItemBase charcoal() {
        return get("charcoal");
    }

    @Override
    public @Nullable ItemBase cherryBoat() {
        return get("cherry_boat");
    }

    @Override
    public @Nullable ItemBase cherryButton() {
        return get("cherry_button");
    }

    @Override
    public @Nullable ItemBase cherryChestBoat() {
        return get("cherry_chest_boat");
    }

    @Override
    public @Nullable ItemBase cherryDoor() {
        return get("cherry_door");
    }

    @Override
    public @Nullable ItemBase cherryFence() {
        return get("cherry_fence");
    }

    @Override
    public @Nullable ItemBase cherryFenceGate() {
        return get("cherry_fence_gate");
    }

    @Override
    public @Nullable ItemBase cherryHangingSign() {
        return get("cherry_hanging_sign");
    }

    @Override
    public @Nullable ItemBase cherryLeaves() {
        return get("cherry_leaves");
    }

    @Override
    public @Nullable ItemBase cherryLog() {
        return get("cherry_log");
    }

    @Override
    public @Nullable ItemBase cherryPlanks() {
        return get("cherry_planks");
    }

    @Override
    public @Nullable ItemBase cherryPressurePlate() {
        return get("cherry_pressure_plate");
    }

    @Override
    public @Nullable ItemBase cherrySapling() {
        return get("cherry_sapling");
    }

    @Override
    public @Nullable ItemBase cherrySign() {
        return get("cherry_sign");
    }

    @Override
    public @Nullable ItemBase cherrySlab() {
        return get("cherry_slab");
    }

    @Override
    public @Nullable ItemBase cherryStairs() {
        return get("cherry_stairs");
    }

    @Override
    public @Nullable ItemBase cherryTrapdoor() {
        return get("cherry_trapdoor");
    }

    @Override
    public @Nullable ItemBase cherryWood() {
        return get("cherry_wood");
    }

    @Override
    public @Nullable ItemBase chest() {
        return get("chest");
    }

    @Override
    public @Nullable ItemBase chestMinecart() {
        return get("chest_minecart");
    }

    @Override
    public @Nullable ItemBase chicken() {
        return get("chicken");
    }

    @Override
    public @Nullable ItemBase chickenSpawnEgg() {
        return get("chicken_spawn_egg");
    }

    @Override
    public @Nullable ItemBase chippedAnvil() {
        return get("chipped_anvil");
    }

    @Override
    public @Nullable ItemBase chiseledBookshelf() {
        return get("chiseled_bookshelf");
    }

    @Override
    public @Nullable ItemBase chiseledCopper() {
        return get("chiseled_copper");
    }

    @Override
    public @Nullable ItemBase chiseledDeepslate() {
        return get("chiseled_deepslate");
    }

    @Override
    public @Nullable ItemBase chiseledNetherBricks() {
        return get("chiseled_nether_bricks");
    }

    @Override
    public @Nullable ItemBase chiseledPolishedBlackstone() {
        return get("chiseled_polished_blackstone");
    }

    @Override
    public @Nullable ItemBase chiseledQuartzBlock() {
        return get("chiseled_quartz_block");
    }

    @Override
    public @Nullable ItemBase chiseledRedSandstone() {
        return get("chiseled_red_sandstone");
    }

    @Override
    public @Nullable ItemBase chiseledSandstone() {
        return get("chiseled_sandstone");
    }

    @Override
    public @Nullable ItemBase chiseledStoneBricks() {
        return get("chiseled_stone_bricks");
    }

    @Override
    public @Nullable ItemBase chiseledTuff() {
        return get("chiseled_tuff");
    }

    @Override
    public @Nullable ItemBase chiseledTuffBricks() {
        return get("chiseled_tuff_bricks");
    }

    @Override
    public @Nullable ItemBase chorusFlower() {
        return get("chorus_flower");
    }

    @Override
    public @Nullable ItemBase chorusFruit() {
        return get("chorus_fruit");
    }

    @Override
    public @Nullable ItemBase chorusPlant() {
        return get("chorus_plant");
    }

    @Override
    public @Nullable ItemBase clay() {
        return get("clay");
    }

    @Override
    public @Nullable ItemBase clayBall() {
        return get("clay_ball");
    }

    @Override
    public @Nullable ItemBase clock() {
        return get("clock");
    }

    @Override
    public @Nullable ItemBase coal() {
        return get("coal");
    }

    @Override
    public @Nullable ItemBase coalBlock() {
        return get("coal_block");
    }

    @Override
    public @Nullable ItemBase coalOre() {
        return get("coal_ore");
    }

    @Override
    public @Nullable ItemBase coarseDirt() {
        return get("coarse_dirt");
    }

    @Override
    public @Nullable ItemBase coastArmorTrimSmithingTemplate() {
        return get("coast_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase cobbledDeepslate() {
        return get("cobbled_deepslate");
    }

    @Override
    public @Nullable ItemBase cobbledDeepslateSlab() {
        return get("cobbled_deepslate_slab");
    }

    @Override
    public @Nullable ItemBase cobbledDeepslateStairs() {
        return get("cobbled_deepslate_stairs");
    }

    @Override
    public @Nullable ItemBase cobbledDeepslateWall() {
        return get("cobbled_deepslate_wall");
    }

    @Override
    public @Nullable ItemBase cobblestone() {
        return get("cobblestone");
    }

    @Override
    public @Nullable ItemBase cobblestoneSlab() {
        return get("cobblestone_slab");
    }

    @Override
    public @Nullable ItemBase cobblestoneStairs() {
        return get("cobblestone_stairs");
    }

    @Override
    public @Nullable ItemBase cobblestoneWall() {
        return get("cobblestone_wall");
    }

    @Override
    public @Nullable ItemBase cobweb() {
        return get("cobweb");
    }

    @Override
    public @Nullable ItemBase cocoaBeans() {
        return get("cocoa_beans");
    }

    @Override
    public @Nullable ItemBase cod() {
        return get("cod");
    }

    @Override
    public @Nullable ItemBase codBucket() {
        return get("cod_bucket");
    }

    @Override
    public @Nullable ItemBase codSpawnEgg() {
        return get("cod_spawn_egg");
    }

    @Override
    public @Nullable ItemBase commandBlock() {
        return get("command_block");
    }

    @Override
    public @Nullable ItemBase commandBlockMinecart() {
        return get("command_block_minecart");
    }

    @Override
    public @Nullable ItemBase comparator() {
        return get("comparator");
    }

    @Override
    public @Nullable ItemBase compass() {
        return get("compass");
    }

    @Override
    public @Nullable ItemBase composter() {
        return get("composter");
    }

    @Override
    public @Nullable ItemBase conduit() {
        return get("conduit");
    }

    @Override
    public @Nullable ItemBase cookedBeef() {
        return get("cooked_beef");
    }

    @Override
    public @Nullable ItemBase cookedChicken() {
        return get("cooked_chicken");
    }

    @Override
    public @Nullable ItemBase cookedCod() {
        return get("cooked_cod");
    }

    @Override
    public @Nullable ItemBase cookedMutton() {
        return get("cooked_mutton");
    }

    @Override
    public @Nullable ItemBase cookedPorkchop() {
        return get("cooked_porkchop");
    }

    @Override
    public @Nullable ItemBase cookedRabbit() {
        return get("cooked_rabbit");
    }

    @Override
    public @Nullable ItemBase cookedSalmon() {
        return get("cooked_salmon");
    }

    @Override
    public @Nullable ItemBase cookie() {
        return get("cookie");
    }

    @Override
    public @Nullable ItemBase copperBlock() {
        return get("copper_block");
    }

    @Override
    public @Nullable ItemBase copperBulb() {
        return get("copper_bulb");
    }

    @Override
    public @Nullable ItemBase copperDoor() {
        return get("copper_door");
    }

    @Override
    public @Nullable ItemBase copperGrate() {
        return get("copper_grate");
    }

    @Override
    public @Nullable ItemBase copperIngot() {
        return get("copper_ingot");
    }

    @Override
    public @Nullable ItemBase copperOre() {
        return get("copper_ore");
    }

    @Override
    public @Nullable ItemBase copperTrapdoor() {
        return get("copper_trapdoor");
    }

    @Override
    public @Nullable ItemBase cornflower() {
        return get("cornflower");
    }

    @Override
    public @Nullable ItemBase cowSpawnEgg() {
        return get("cow_spawn_egg");
    }

    @Override
    public @Nullable ItemBase crackedDeepslateBricks() {
        return get("cracked_deepslate_bricks");
    }

    @Override
    public @Nullable ItemBase crackedDeepslateTiles() {
        return get("cracked_deepslate_tiles");
    }

    @Override
    public @Nullable ItemBase crackedNetherBricks() {
        return get("cracked_nether_bricks");
    }

    @Override
    public @Nullable ItemBase crackedPolishedBlackstoneBricks() {
        return get("cracked_polished_blackstone_bricks");
    }

    @Override
    public @Nullable ItemBase crackedStoneBricks() {
        return get("cracked_stone_bricks");
    }

    @Override
    public @Nullable ItemBase crafter() {
        return get("crafter");
    }

    @Override
    public @Nullable ItemBase craftingTable() {
        return get("crafting_table");
    }

    @Override
    public @Nullable ItemBase creeperBannerPattern() {
        return get("creeper_banner_pattern");
    }

    @Override
    public @Nullable ItemBase creeperHead() {
        return get("creeper_head");
    }

    @Override
    public @Nullable ItemBase creeperSpawnEgg() {
        return get("creeper_spawn_egg");
    }

    @Override
    public @Nullable ItemBase crimsonButton() {
        return get("crimson_button");
    }

    @Override
    public @Nullable ItemBase crimsonDoor() {
        return get("crimson_door");
    }

    @Override
    public @Nullable ItemBase crimsonFence() {
        return get("crimson_fence");
    }

    @Override
    public @Nullable ItemBase crimsonFenceGate() {
        return get("crimson_fence_gate");
    }

    @Override
    public @Nullable ItemBase crimsonFungus() {
        return get("crimson_fungus");
    }

    @Override
    public @Nullable ItemBase crimsonHangingSign() {
        return get("crimson_hanging_sign");
    }

    @Override
    public @Nullable ItemBase crimsonHyphae() {
        return get("crimson_hyphae");
    }

    @Override
    public @Nullable ItemBase crimsonNylium() {
        return get("crimson_nylium");
    }

    @Override
    public @Nullable ItemBase crimsonPlanks() {
        return get("crimson_planks");
    }

    @Override
    public @Nullable ItemBase crimsonPressurePlate() {
        return get("crimson_pressure_plate");
    }

    @Override
    public @Nullable ItemBase crimsonRoots() {
        return get("crimson_roots");
    }

    @Override
    public @Nullable ItemBase crimsonSign() {
        return get("crimson_sign");
    }

    @Override
    public @Nullable ItemBase crimsonSlab() {
        return get("crimson_slab");
    }

    @Override
    public @Nullable ItemBase crimsonStairs() {
        return get("crimson_stairs");
    }

    @Override
    public @Nullable ItemBase crimsonStem() {
        return get("crimson_stem");
    }

    @Override
    public @Nullable ItemBase crimsonTrapdoor() {
        return get("crimson_trapdoor");
    }

    @Override
    public @Nullable ItemBase crossbow() {
        return get("crossbow");
    }

    @Override
    public @Nullable ItemBase cryingObsidian() {
        return get("crying_obsidian");
    }

    @Override
    public @Nullable ItemBase cutCopper() {
        return get("cut_copper");
    }

    @Override
    public @Nullable ItemBase cutCopperSlab() {
        return get("cut_copper_slab");
    }

    @Override
    public @Nullable ItemBase cutCopperStairs() {
        return get("cut_copper_stairs");
    }

    @Override
    public @Nullable ItemBase cutRedSandstone() {
        return get("cut_red_sandstone");
    }

    @Override
    public @Nullable ItemBase cutRedSandstoneSlab() {
        return get("cut_red_sandstone_slab");
    }

    @Override
    public @Nullable ItemBase cutSandstone() {
        return get("cut_sandstone");
    }

    @Override
    public @Nullable ItemBase cutSandstoneSlab() {
        return get("cut_sandstone_slab");
    }

    @Override
    public @Nullable ItemBase cyanBanner() {
        return get("cyan_banner");
    }

    @Override
    public @Nullable ItemBase cyanBed() {
        return get("cyan_bed");
    }

    @Override
    public @Nullable ItemBase cyanCandle() {
        return get("cyan_candle");
    }

    @Override
    public @Nullable ItemBase cyanCarpet() {
        return get("cyan_carpet");
    }

    @Override
    public @Nullable ItemBase cyanConcrete() {
        return get("cyan_concrete");
    }

    @Override
    public @Nullable ItemBase cyanConcretePowder() {
        return get("cyan_concrete_powder");
    }

    @Override
    public @Nullable ItemBase cyanDye() {
        return get("cyan_dye");
    }

    @Override
    public @Nullable ItemBase cyanGlazedTerracotta() {
        return get("cyan_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase cyanShulkerBox() {
        return get("cyan_shulker_box");
    }

    @Override
    public @Nullable ItemBase cyanStainedGlass() {
        return get("cyan_stained_glass");
    }

    @Override
    public @Nullable ItemBase cyanStainedGlassPane() {
        return get("cyan_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase cyanTerracotta() {
        return get("cyan_terracotta");
    }

    @Override
    public @Nullable ItemBase cyanWool() {
        return get("cyan_wool");
    }

    @Override
    public @Nullable ItemBase damagedAnvil() {
        return get("damaged_anvil");
    }

    @Override
    public @Nullable ItemBase dandelion() {
        return get("dandelion");
    }

    @Override
    public @Nullable ItemBase dangerPotterySherd() {
        return get("danger_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase darkOakBoat() {
        return get("dark_oak_boat");
    }

    @Override
    public @Nullable ItemBase darkOakButton() {
        return get("dark_oak_button");
    }

    @Override
    public @Nullable ItemBase darkOakChestBoat() {
        return get("dark_oak_chest_boat");
    }

    @Override
    public @Nullable ItemBase darkOakDoor() {
        return get("dark_oak_door");
    }

    @Override
    public @Nullable ItemBase darkOakFence() {
        return get("dark_oak_fence");
    }

    @Override
    public @Nullable ItemBase darkOakFenceGate() {
        return get("dark_oak_fence_gate");
    }

    @Override
    public @Nullable ItemBase darkOakHangingSign() {
        return get("dark_oak_hanging_sign");
    }

    @Override
    public @Nullable ItemBase darkOakLeaves() {
        return get("dark_oak_leaves");
    }

    @Override
    public @Nullable ItemBase darkOakLog() {
        return get("dark_oak_log");
    }

    @Override
    public @Nullable ItemBase darkOakPlanks() {
        return get("dark_oak_planks");
    }

    @Override
    public @Nullable ItemBase darkOakPressurePlate() {
        return get("dark_oak_pressure_plate");
    }

    @Override
    public @Nullable ItemBase darkOakSapling() {
        return get("dark_oak_sapling");
    }

    @Override
    public @Nullable ItemBase darkOakSign() {
        return get("dark_oak_sign");
    }

    @Override
    public @Nullable ItemBase darkOakSlab() {
        return get("dark_oak_slab");
    }

    @Override
    public @Nullable ItemBase darkOakStairs() {
        return get("dark_oak_stairs");
    }

    @Override
    public @Nullable ItemBase darkOakTrapdoor() {
        return get("dark_oak_trapdoor");
    }

    @Override
    public @Nullable ItemBase darkOakWood() {
        return get("dark_oak_wood");
    }

    @Override
    public @Nullable ItemBase darkPrismarine() {
        return get("dark_prismarine");
    }

    @Override
    public @Nullable ItemBase darkPrismarineSlab() {
        return get("dark_prismarine_slab");
    }

    @Override
    public @Nullable ItemBase darkPrismarineStairs() {
        return get("dark_prismarine_stairs");
    }

    @Override
    public @Nullable ItemBase daylightDetector() {
        return get("daylight_detector");
    }

    @Override
    public @Nullable ItemBase deadBrainCoral() {
        return get("dead_brain_coral");
    }

    @Override
    public @Nullable ItemBase deadBrainCoralBlock() {
        return get("dead_brain_coral_block");
    }

    @Override
    public @Nullable ItemBase deadBrainCoralFan() {
        return get("dead_brain_coral_fan");
    }

    @Override
    public @Nullable ItemBase deadBubbleCoral() {
        return get("dead_bubble_coral");
    }

    @Override
    public @Nullable ItemBase deadBubbleCoralBlock() {
        return get("dead_bubble_coral_block");
    }

    @Override
    public @Nullable ItemBase deadBubbleCoralFan() {
        return get("dead_bubble_coral_fan");
    }

    @Override
    public @Nullable ItemBase deadBush() {
        return get("dead_bush");
    }

    @Override
    public @Nullable ItemBase deadFireCoral() {
        return get("dead_fire_coral");
    }

    @Override
    public @Nullable ItemBase deadFireCoralBlock() {
        return get("dead_fire_coral_block");
    }

    @Override
    public @Nullable ItemBase deadFireCoralFan() {
        return get("dead_fire_coral_fan");
    }

    @Override
    public @Nullable ItemBase deadHornCoral() {
        return get("dead_horn_coral");
    }

    @Override
    public @Nullable ItemBase deadHornCoralBlock() {
        return get("dead_horn_coral_block");
    }

    @Override
    public @Nullable ItemBase deadHornCoralFan() {
        return get("dead_horn_coral_fan");
    }

    @Override
    public @Nullable ItemBase deadTubeCoral() {
        return get("dead_tube_coral");
    }

    @Override
    public @Nullable ItemBase deadTubeCoralBlock() {
        return get("dead_tube_coral_block");
    }

    @Override
    public @Nullable ItemBase deadTubeCoralFan() {
        return get("dead_tube_coral_fan");
    }

    @Override
    public @Nullable ItemBase debugStick() {
        return get("debug_stick");
    }

    @Override
    public @Nullable ItemBase decoratedPot() {
        return get("decorated_pot");
    }

    @Override
    public @Nullable ItemBase deepslate() {
        return get("deepslate");
    }

    @Override
    public @Nullable ItemBase deepslateBrickSlab() {
        return get("deepslate_brick_slab");
    }

    @Override
    public @Nullable ItemBase deepslateBrickStairs() {
        return get("deepslate_brick_stairs");
    }

    @Override
    public @Nullable ItemBase deepslateBrickWall() {
        return get("deepslate_brick_wall");
    }

    @Override
    public @Nullable ItemBase deepslateBricks() {
        return get("deepslate_bricks");
    }

    @Override
    public @Nullable ItemBase deepslateCoalOre() {
        return get("deepslate_coal_ore");
    }

    @Override
    public @Nullable ItemBase deepslateCopperOre() {
        return get("deepslate_copper_ore");
    }

    @Override
    public @Nullable ItemBase deepslateDiamondOre() {
        return get("deepslate_diamond_ore");
    }

    @Override
    public @Nullable ItemBase deepslateEmeraldOre() {
        return get("deepslate_emerald_ore");
    }

    @Override
    public @Nullable ItemBase deepslateGoldOre() {
        return get("deepslate_gold_ore");
    }

    @Override
    public @Nullable ItemBase deepslateIronOre() {
        return get("deepslate_iron_ore");
    }

    @Override
    public @Nullable ItemBase deepslateLapisOre() {
        return get("deepslate_lapis_ore");
    }

    @Override
    public @Nullable ItemBase deepslateRedstoneOre() {
        return get("deepslate_redstone_ore");
    }

    @Override
    public @Nullable ItemBase deepslateTileSlab() {
        return get("deepslate_tile_slab");
    }

    @Override
    public @Nullable ItemBase deepslateTileStairs() {
        return get("deepslate_tile_stairs");
    }

    @Override
    public @Nullable ItemBase deepslateTileWall() {
        return get("deepslate_tile_wall");
    }

    @Override
    public @Nullable ItemBase deepslateTiles() {
        return get("deepslate_tiles");
    }

    @Override
    public @Nullable ItemBase detectorRail() {
        return get("detector_rail");
    }

    @Override
    public @Nullable ItemBase diamond() {
        return get("diamond");
    }

    @Override
    public @Nullable ItemBase diamondAxe() {
        return get("diamond_axe");
    }

    @Override
    public @Nullable ItemBase diamondBlock() {
        return get("diamond_block");
    }

    @Override
    public @Nullable ItemBase diamondBoots() {
        return get("diamond_boots");
    }

    @Override
    public @Nullable ItemBase diamondChestplate() {
        return get("diamond_chestplate");
    }

    @Override
    public @Nullable ItemBase diamondHelmet() {
        return get("diamond_helmet");
    }

    @Override
    public @Nullable ItemBase diamondHoe() {
        return get("diamond_hoe");
    }

    @Override
    public @Nullable ItemBase diamondHorseArmor() {
        return get("diamond_horse_armor");
    }

    @Override
    public @Nullable ItemBase diamondLeggings() {
        return get("diamond_leggings");
    }

    @Override
    public @Nullable ItemBase diamondOre() {
        return get("diamond_ore");
    }

    @Override
    public @Nullable ItemBase diamondPickaxe() {
        return get("diamond_pickaxe");
    }

    @Override
    public @Nullable ItemBase diamondShovel() {
        return get("diamond_shovel");
    }

    @Override
    public @Nullable ItemBase diamondSword() {
        return get("diamond_sword");
    }

    @Override
    public @Nullable ItemBase diorite() {
        return get("diorite");
    }

    @Override
    public @Nullable ItemBase dioriteSlab() {
        return get("diorite_slab");
    }

    @Override
    public @Nullable ItemBase dioriteStairs() {
        return get("diorite_stairs");
    }

    @Override
    public @Nullable ItemBase dioriteWall() {
        return get("diorite_wall");
    }

    @Override
    public @Nullable ItemBase dirt() {
        return get("dirt");
    }

    @Override
    public @Nullable ItemBase dirtPath() {
        return get("dirt_path");
    }

    @Override
    public @Nullable ItemBase discFragment5() {
        return get("disc_fragment_5");
    }

    @Override
    public @Nullable ItemBase dispenser() {
        return get("dispenser");
    }

    @Override
    public @Nullable ItemBase dolphinSpawnEgg() {
        return get("dolphin_spawn_egg");
    }

    @Override
    public @Nullable ItemBase donkeySpawnEgg() {
        return get("donkey_spawn_egg");
    }

    @Override
    public @Nullable ItemBase dragonBreath() {
        return get("dragon_breath");
    }

    @Override
    public @Nullable ItemBase dragonEgg() {
        return get("dragon_egg");
    }

    @Override
    public @Nullable ItemBase dragonHead() {
        return get("dragon_head");
    }

    @Override
    public @Nullable ItemBase driedKelp() {
        return get("dried_kelp");
    }

    @Override
    public @Nullable ItemBase driedKelpBlock() {
        return get("dried_kelp_block");
    }

    @Override
    public @Nullable ItemBase dripstoneBlock() {
        return get("dripstone_block");
    }

    @Override
    public @Nullable ItemBase dropper() {
        return get("dropper");
    }

    @Override
    public @Nullable ItemBase drownedSpawnEgg() {
        return get("drowned_spawn_egg");
    }

    @Override
    public @Nullable ItemBase duneArmorTrimSmithingTemplate() {
        return get("dune_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase echoShard() {
        return get("echo_shard");
    }

    @Override
    public @Nullable ItemBase egg() {
        return get("egg");
    }

    @Override
    public @Nullable ItemBase elderGuardianSpawnEgg() {
        return get("elder_guardian_spawn_egg");
    }

    @Override
    public @Nullable ItemBase elytra() {
        return get("elytra");
    }

    @Override
    public @Nullable ItemBase emerald() {
        return get("emerald");
    }

    @Override
    public @Nullable ItemBase emeraldBlock() {
        return get("emerald_block");
    }

    @Override
    public @Nullable ItemBase emeraldOre() {
        return get("emerald_ore");
    }

    @Override
    public @Nullable ItemBase enchantedBook() {
        return get("enchanted_book");
    }

    @Override
    public @Nullable ItemBase enchantedGoldenApple() {
        return get("enchanted_golden_apple");
    }

    @Override
    public @Nullable ItemBase enchantingTable() {
        return get("enchanting_table");
    }

    @Override
    public @Nullable ItemBase endCrystal() {
        return get("end_crystal");
    }

    @Override
    public @Nullable ItemBase endPortalFrame() {
        return get("end_portal_frame");
    }

    @Override
    public @Nullable ItemBase endRod() {
        return get("end_rod");
    }

    @Override
    public @Nullable ItemBase endStone() {
        return get("end_stone");
    }

    @Override
    public @Nullable ItemBase endStoneBrickSlab() {
        return get("end_stone_brick_slab");
    }

    @Override
    public @Nullable ItemBase endStoneBrickStairs() {
        return get("end_stone_brick_stairs");
    }

    @Override
    public @Nullable ItemBase endStoneBrickWall() {
        return get("end_stone_brick_wall");
    }

    @Override
    public @Nullable ItemBase endStoneBricks() {
        return get("end_stone_bricks");
    }

    @Override
    public @Nullable ItemBase enderChest() {
        return get("ender_chest");
    }

    @Override
    public @Nullable ItemBase enderDragonSpawnEgg() {
        return get("ender_dragon_spawn_egg");
    }

    @Override
    public @Nullable ItemBase enderEye() {
        return get("ender_eye");
    }

    @Override
    public @Nullable ItemBase enderPearl() {
        return get("ender_pearl");
    }

    @Override
    public @Nullable ItemBase endermanSpawnEgg() {
        return get("enderman_spawn_egg");
    }

    @Override
    public @Nullable ItemBase endermiteSpawnEgg() {
        return get("endermite_spawn_egg");
    }

    @Override
    public @Nullable ItemBase evokerSpawnEgg() {
        return get("evoker_spawn_egg");
    }

    @Override
    public @Nullable ItemBase experienceBottle() {
        return get("experience_bottle");
    }

    @Override
    public @Nullable ItemBase explorerPotterySherd() {
        return get("explorer_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase exposedChiseledCopper() {
        return get("exposed_chiseled_copper");
    }

    @Override
    public @Nullable ItemBase exposedCopper() {
        return get("exposed_copper");
    }

    @Override
    public @Nullable ItemBase exposedCopperBulb() {
        return get("exposed_copper_bulb");
    }

    @Override
    public @Nullable ItemBase exposedCopperDoor() {
        return get("exposed_copper_door");
    }

    @Override
    public @Nullable ItemBase exposedCopperGrate() {
        return get("exposed_copper_grate");
    }

    @Override
    public @Nullable ItemBase exposedCopperTrapdoor() {
        return get("exposed_copper_trapdoor");
    }

    @Override
    public @Nullable ItemBase exposedCutCopper() {
        return get("exposed_cut_copper");
    }

    @Override
    public @Nullable ItemBase exposedCutCopperSlab() {
        return get("exposed_cut_copper_slab");
    }

    @Override
    public @Nullable ItemBase exposedCutCopperStairs() {
        return get("exposed_cut_copper_stairs");
    }

    @Override
    public @Nullable ItemBase eyeArmorTrimSmithingTemplate() {
        return get("eye_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase farmland() {
        return get("farmland");
    }

    @Override
    public @Nullable ItemBase feather() {
        return get("feather");
    }

    @Override
    public @Nullable ItemBase fermentedSpiderEye() {
        return get("fermented_spider_eye");
    }

    @Override
    public @Nullable ItemBase fern() {
        return get("fern");
    }

    @Override
    public @Nullable ItemBase filledMap() {
        return get("filled_map");
    }

    @Override
    public @Nullable ItemBase fireCharge() {
        return get("fire_charge");
    }

    @Override
    public @Nullable ItemBase fireCoral() {
        return get("fire_coral");
    }

    @Override
    public @Nullable ItemBase fireCoralBlock() {
        return get("fire_coral_block");
    }

    @Override
    public @Nullable ItemBase fireCoralFan() {
        return get("fire_coral_fan");
    }

    @Override
    public @Nullable ItemBase fireworkRocket() {
        return get("firework_rocket");
    }

    @Override
    public @Nullable ItemBase fireworkStar() {
        return get("firework_star");
    }

    @Override
    public @Nullable ItemBase fishingRod() {
        return get("fishing_rod");
    }

    @Override
    public @Nullable ItemBase fletchingTable() {
        return get("fletching_table");
    }

    @Override
    public @Nullable ItemBase flint() {
        return get("flint");
    }

    @Override
    public @Nullable ItemBase flintAndSteel() {
        return get("flint_and_steel");
    }

    @Override
    public @Nullable ItemBase flowArmorTrimSmithingTemplate() {
        return get("flow_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase flowBannerPattern() {
        return get("flow_banner_pattern");
    }

    @Override
    public @Nullable ItemBase flowPotterySherd() {
        return get("flow_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase flowerBannerPattern() {
        return get("flower_banner_pattern");
    }

    @Override
    public @Nullable ItemBase flowerPot() {
        return get("flower_pot");
    }

    @Override
    public @Nullable ItemBase floweringAzalea() {
        return get("flowering_azalea");
    }

    @Override
    public @Nullable ItemBase floweringAzaleaLeaves() {
        return get("flowering_azalea_leaves");
    }

    @Override
    public @Nullable ItemBase foxSpawnEgg() {
        return get("fox_spawn_egg");
    }

    @Override
    public @Nullable ItemBase friendPotterySherd() {
        return get("friend_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase frogSpawnEgg() {
        return get("frog_spawn_egg");
    }

    @Override
    public @Nullable ItemBase frogspawn() {
        return get("frogspawn");
    }

    @Override
    public @Nullable ItemBase furnace() {
        return get("furnace");
    }

    @Override
    public @Nullable ItemBase furnaceMinecart() {
        return get("furnace_minecart");
    }

    @Override
    public @Nullable ItemBase ghastSpawnEgg() {
        return get("ghast_spawn_egg");
    }

    @Override
    public @Nullable ItemBase ghastTear() {
        return get("ghast_tear");
    }

    @Override
    public @Nullable ItemBase gildedBlackstone() {
        return get("gilded_blackstone");
    }

    @Override
    public @Nullable ItemBase glass() {
        return get("glass");
    }

    @Override
    public @Nullable ItemBase glassBottle() {
        return get("glass_bottle");
    }

    @Override
    public @Nullable ItemBase glassPane() {
        return get("glass_pane");
    }

    @Override
    public @Nullable ItemBase glisteringMelonSlice() {
        return get("glistering_melon_slice");
    }

    @Override
    public @Nullable ItemBase globeBannerPattern() {
        return get("globe_banner_pattern");
    }

    @Override
    public @Nullable ItemBase glowBerries() {
        return get("glow_berries");
    }

    @Override
    public @Nullable ItemBase glowInkSac() {
        return get("glow_ink_sac");
    }

    @Override
    public @Nullable ItemBase glowItemFrame() {
        return get("glow_item_frame");
    }

    @Override
    public @Nullable ItemBase glowLichen() {
        return get("glow_lichen");
    }

    @Override
    public @Nullable ItemBase glowSquidSpawnEgg() {
        return get("glow_squid_spawn_egg");
    }

    @Override
    public @Nullable ItemBase glowstone() {
        return get("glowstone");
    }

    @Override
    public @Nullable ItemBase glowstoneDust() {
        return get("glowstone_dust");
    }

    @Override
    public @Nullable ItemBase goatHorn() {
        return get("goat_horn");
    }

    @Override
    public @Nullable ItemBase goatSpawnEgg() {
        return get("goat_spawn_egg");
    }

    @Override
    public @Nullable ItemBase goldBlock() {
        return get("gold_block");
    }

    @Override
    public @Nullable ItemBase goldIngot() {
        return get("gold_ingot");
    }

    @Override
    public @Nullable ItemBase goldNugget() {
        return get("gold_nugget");
    }

    @Override
    public @Nullable ItemBase goldOre() {
        return get("gold_ore");
    }

    @Override
    public @Nullable ItemBase goldenApple() {
        return get("golden_apple");
    }

    @Override
    public @Nullable ItemBase goldenAxe() {
        return get("golden_axe");
    }

    @Override
    public @Nullable ItemBase goldenBoots() {
        return get("golden_boots");
    }

    @Override
    public @Nullable ItemBase goldenCarrot() {
        return get("golden_carrot");
    }

    @Override
    public @Nullable ItemBase goldenChestplate() {
        return get("golden_chestplate");
    }

    @Override
    public @Nullable ItemBase goldenHelmet() {
        return get("golden_helmet");
    }

    @Override
    public @Nullable ItemBase goldenHoe() {
        return get("golden_hoe");
    }

    @Override
    public @Nullable ItemBase goldenHorseArmor() {
        return get("golden_horse_armor");
    }

    @Override
    public @Nullable ItemBase goldenLeggings() {
        return get("golden_leggings");
    }

    @Override
    public @Nullable ItemBase goldenPickaxe() {
        return get("golden_pickaxe");
    }

    @Override
    public @Nullable ItemBase goldenShovel() {
        return get("golden_shovel");
    }

    @Override
    public @Nullable ItemBase goldenSword() {
        return get("golden_sword");
    }

    @Override
    public @Nullable ItemBase granite() {
        return get("granite");
    }

    @Override
    public @Nullable ItemBase graniteSlab() {
        return get("granite_slab");
    }

    @Override
    public @Nullable ItemBase graniteStairs() {
        return get("granite_stairs");
    }

    @Override
    public @Nullable ItemBase graniteWall() {
        return get("granite_wall");
    }

    @Override
    public @Nullable ItemBase grassBlock() {
        return get("grass_block");
    }

    @Override
    public @Nullable ItemBase gravel() {
        return get("gravel");
    }

    @Override
    public @Nullable ItemBase grayBanner() {
        return get("gray_banner");
    }

    @Override
    public @Nullable ItemBase grayBed() {
        return get("gray_bed");
    }

    @Override
    public @Nullable ItemBase grayCandle() {
        return get("gray_candle");
    }

    @Override
    public @Nullable ItemBase grayCarpet() {
        return get("gray_carpet");
    }

    @Override
    public @Nullable ItemBase grayConcrete() {
        return get("gray_concrete");
    }

    @Override
    public @Nullable ItemBase grayConcretePowder() {
        return get("gray_concrete_powder");
    }

    @Override
    public @Nullable ItemBase grayDye() {
        return get("gray_dye");
    }

    @Override
    public @Nullable ItemBase grayGlazedTerracotta() {
        return get("gray_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase grayShulkerBox() {
        return get("gray_shulker_box");
    }

    @Override
    public @Nullable ItemBase grayStainedGlass() {
        return get("gray_stained_glass");
    }

    @Override
    public @Nullable ItemBase grayStainedGlassPane() {
        return get("gray_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase grayTerracotta() {
        return get("gray_terracotta");
    }

    @Override
    public @Nullable ItemBase grayWool() {
        return get("gray_wool");
    }

    @Override
    public @Nullable ItemBase greenBanner() {
        return get("green_banner");
    }

    @Override
    public @Nullable ItemBase greenBed() {
        return get("green_bed");
    }

    @Override
    public @Nullable ItemBase greenCandle() {
        return get("green_candle");
    }

    @Override
    public @Nullable ItemBase greenCarpet() {
        return get("green_carpet");
    }

    @Override
    public @Nullable ItemBase greenConcrete() {
        return get("green_concrete");
    }

    @Override
    public @Nullable ItemBase greenConcretePowder() {
        return get("green_concrete_powder");
    }

    @Override
    public @Nullable ItemBase greenDye() {
        return get("green_dye");
    }

    @Override
    public @Nullable ItemBase greenGlazedTerracotta() {
        return get("green_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase greenShulkerBox() {
        return get("green_shulker_box");
    }

    @Override
    public @Nullable ItemBase greenStainedGlass() {
        return get("green_stained_glass");
    }

    @Override
    public @Nullable ItemBase greenStainedGlassPane() {
        return get("green_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase greenTerracotta() {
        return get("green_terracotta");
    }

    @Override
    public @Nullable ItemBase greenWool() {
        return get("green_wool");
    }

    @Override
    public @Nullable ItemBase grindstone() {
        return get("grindstone");
    }

    @Override
    public @Nullable ItemBase guardianSpawnEgg() {
        return get("guardian_spawn_egg");
    }

    @Override
    public @Nullable ItemBase gunpowder() {
        return get("gunpowder");
    }

    @Override
    public @Nullable ItemBase gusterBannerPattern() {
        return get("guster_banner_pattern");
    }

    @Override
    public @Nullable ItemBase gusterPotterySherd() {
        return get("guster_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase hangingRoots() {
        return get("hanging_roots");
    }

    @Override
    public @Nullable ItemBase hayBlock() {
        return get("hay_block");
    }

    @Override
    public @Nullable ItemBase heartOfTheSea() {
        return get("heart_of_the_sea");
    }

    @Override
    public @Nullable ItemBase heartPotterySherd() {
        return get("heart_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase heartbreakPotterySherd() {
        return get("heartbreak_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase heavyCore() {
        return get("heavy_core");
    }

    @Override
    public @Nullable ItemBase heavyWeightedPressurePlate() {
        return get("heavy_weighted_pressure_plate");
    }

    @Override
    public @Nullable ItemBase hoglinSpawnEgg() {
        return get("hoglin_spawn_egg");
    }

    @Override
    public @Nullable ItemBase honeyBlock() {
        return get("honey_block");
    }

    @Override
    public @Nullable ItemBase honeyBottle() {
        return get("honey_bottle");
    }

    @Override
    public @Nullable ItemBase honeycomb() {
        return get("honeycomb");
    }

    @Override
    public @Nullable ItemBase honeycombBlock() {
        return get("honeycomb_block");
    }

    @Override
    public @Nullable ItemBase hopper() {
        return get("hopper");
    }

    @Override
    public @Nullable ItemBase hopperMinecart() {
        return get("hopper_minecart");
    }

    @Override
    public @Nullable ItemBase hornCoral() {
        return get("horn_coral");
    }

    @Override
    public @Nullable ItemBase hornCoralBlock() {
        return get("horn_coral_block");
    }

    @Override
    public @Nullable ItemBase hornCoralFan() {
        return get("horn_coral_fan");
    }

    @Override
    public @Nullable ItemBase horseSpawnEgg() {
        return get("horse_spawn_egg");
    }

    @Override
    public @Nullable ItemBase hostArmorTrimSmithingTemplate() {
        return get("host_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase howlPotterySherd() {
        return get("howl_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase huskSpawnEgg() {
        return get("husk_spawn_egg");
    }

    @Override
    public @Nullable ItemBase ice() {
        return get("ice");
    }

    @Override
    public @Nullable ItemBase infestedChiseledStoneBricks() {
        return get("infested_chiseled_stone_bricks");
    }

    @Override
    public @Nullable ItemBase infestedCobblestone() {
        return get("infested_cobblestone");
    }

    @Override
    public @Nullable ItemBase infestedCrackedStoneBricks() {
        return get("infested_cracked_stone_bricks");
    }

    @Override
    public @Nullable ItemBase infestedDeepslate() {
        return get("infested_deepslate");
    }

    @Override
    public @Nullable ItemBase infestedMossyStoneBricks() {
        return get("infested_mossy_stone_bricks");
    }

    @Override
    public @Nullable ItemBase infestedStone() {
        return get("infested_stone");
    }

    @Override
    public @Nullable ItemBase infestedStoneBricks() {
        return get("infested_stone_bricks");
    }

    @Override
    public @Nullable ItemBase inkSac() {
        return get("ink_sac");
    }

    @Override
    public @Nullable ItemBase ironAxe() {
        return get("iron_axe");
    }

    @Override
    public @Nullable ItemBase ironBars() {
        return get("iron_bars");
    }

    @Override
    public @Nullable ItemBase ironBlock() {
        return get("iron_block");
    }

    @Override
    public @Nullable ItemBase ironBoots() {
        return get("iron_boots");
    }

    @Override
    public @Nullable ItemBase ironChain() {
        return get("chain");
    }

    @Override
    public @Nullable ItemBase ironChestplate() {
        return get("iron_chestplate");
    }

    @Override
    public @Nullable ItemBase ironDoor() {
        return get("iron_door");
    }

    @Override
    public @Nullable ItemBase ironGolemSpawnEgg() {
        return get("iron_golem_spawn_egg");
    }

    @Override
    public @Nullable ItemBase ironHelmet() {
        return get("iron_helmet");
    }

    @Override
    public @Nullable ItemBase ironHoe() {
        return get("iron_hoe");
    }

    @Override
    public @Nullable ItemBase ironHorseArmor() {
        return get("iron_horse_armor");
    }

    @Override
    public @Nullable ItemBase ironIngot() {
        return get("iron_ingot");
    }

    @Override
    public @Nullable ItemBase ironLeggings() {
        return get("iron_leggings");
    }

    @Override
    public @Nullable ItemBase ironNugget() {
        return get("iron_nugget");
    }

    @Override
    public @Nullable ItemBase ironOre() {
        return get("iron_ore");
    }

    @Override
    public @Nullable ItemBase ironPickaxe() {
        return get("iron_pickaxe");
    }

    @Override
    public @Nullable ItemBase ironShovel() {
        return get("iron_shovel");
    }

    @Override
    public @Nullable ItemBase ironSword() {
        return get("iron_sword");
    }

    @Override
    public @Nullable ItemBase ironTrapdoor() {
        return get("iron_trapdoor");
    }

    @Override
    public @Nullable ItemBase itemFrame() {
        return get("item_frame");
    }

    @Override
    public @Nullable ItemBase jackOLantern() {
        return get("jack_o_lantern");
    }

    @Override
    public @Nullable ItemBase jigsaw() {
        return get("jigsaw");
    }

    @Override
    public @Nullable ItemBase jukebox() {
        return get("jukebox");
    }

    @Override
    public @Nullable ItemBase jungleBoat() {
        return get("jungle_boat");
    }

    @Override
    public @Nullable ItemBase jungleButton() {
        return get("jungle_button");
    }

    @Override
    public @Nullable ItemBase jungleChestBoat() {
        return get("jungle_chest_boat");
    }

    @Override
    public @Nullable ItemBase jungleDoor() {
        return get("jungle_door");
    }

    @Override
    public @Nullable ItemBase jungleFence() {
        return get("jungle_fence");
    }

    @Override
    public @Nullable ItemBase jungleFenceGate() {
        return get("jungle_fence_gate");
    }

    @Override
    public @Nullable ItemBase jungleHangingSign() {
        return get("jungle_hanging_sign");
    }

    @Override
    public @Nullable ItemBase jungleLeaves() {
        return get("jungle_leaves");
    }

    @Override
    public @Nullable ItemBase jungleLog() {
        return get("jungle_log");
    }

    @Override
    public @Nullable ItemBase junglePlanks() {
        return get("jungle_planks");
    }

    @Override
    public @Nullable ItemBase junglePressurePlate() {
        return get("jungle_pressure_plate");
    }

    @Override
    public @Nullable ItemBase jungleSapling() {
        return get("jungle_sapling");
    }

    @Override
    public @Nullable ItemBase jungleSign() {
        return get("jungle_sign");
    }

    @Override
    public @Nullable ItemBase jungleSlab() {
        return get("jungle_slab");
    }

    @Override
    public @Nullable ItemBase jungleStairs() {
        return get("jungle_stairs");
    }

    @Override
    public @Nullable ItemBase jungleTrapdoor() {
        return get("jungle_trapdoor");
    }

    @Override
    public @Nullable ItemBase jungleWood() {
        return get("jungle_wood");
    }

    @Override
    public @Nullable ItemBase kelp() {
        return get("kelp");
    }

    @Override
    public @Nullable ItemBase knowledgeBook() {
        return get("knowledge_book");
    }

    @Override
    public @Nullable ItemBase ladder() {
        return get("ladder");
    }

    @Override
    public @Nullable ItemBase lantern() {
        return get("lantern");
    }

    @Override
    public @Nullable ItemBase lapisBlock() {
        return get("lapis_block");
    }

    @Override
    public @Nullable ItemBase lapisLazuli() {
        return get("lapis_lazuli");
    }

    @Override
    public @Nullable ItemBase lapisOre() {
        return get("lapis_ore");
    }

    @Override
    public @Nullable ItemBase largeAmethystBud() {
        return get("large_amethyst_bud");
    }

    @Override
    public @Nullable ItemBase largeFern() {
        return get("large_fern");
    }

    @Override
    public @Nullable ItemBase lavaBucket() {
        return get("lava_bucket");
    }

    @Override
    public @Nullable ItemBase lead() {
        return get("lead");
    }

    @Override
    public @Nullable ItemBase leather() {
        return get("leather");
    }

    @Override
    public @Nullable ItemBase leatherBoots() {
        return get("leather_boots");
    }

    @Override
    public @Nullable ItemBase leatherChestplate() {
        return get("leather_chestplate");
    }

    @Override
    public @Nullable ItemBase leatherHelmet() {
        return get("leather_helmet");
    }

    @Override
    public @Nullable ItemBase leatherHorseArmor() {
        return get("leather_horse_armor");
    }

    @Override
    public @Nullable ItemBase leatherLeggings() {
        return get("leather_leggings");
    }

    @Override
    public @Nullable ItemBase lectern() {
        return get("lectern");
    }

    @Override
    public @Nullable ItemBase lever() {
        return get("lever");
    }

    @Override
    public @Nullable ItemBase light() {
        return get("light");
    }

    @Override
    public @Nullable ItemBase lightBlueBanner() {
        return get("light_blue_banner");
    }

    @Override
    public @Nullable ItemBase lightBlueBed() {
        return get("light_blue_bed");
    }

    @Override
    public @Nullable ItemBase lightBlueCandle() {
        return get("light_blue_candle");
    }

    @Override
    public @Nullable ItemBase lightBlueCarpet() {
        return get("light_blue_carpet");
    }

    @Override
    public @Nullable ItemBase lightBlueConcrete() {
        return get("light_blue_concrete");
    }

    @Override
    public @Nullable ItemBase lightBlueConcretePowder() {
        return get("light_blue_concrete_powder");
    }

    @Override
    public @Nullable ItemBase lightBlueDye() {
        return get("light_blue_dye");
    }

    @Override
    public @Nullable ItemBase lightBlueGlazedTerracotta() {
        return get("light_blue_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase lightBlueShulkerBox() {
        return get("light_blue_shulker_box");
    }

    @Override
    public @Nullable ItemBase lightBlueStainedGlass() {
        return get("light_blue_stained_glass");
    }

    @Override
    public @Nullable ItemBase lightBlueStainedGlassPane() {
        return get("light_blue_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase lightBlueTerracotta() {
        return get("light_blue_terracotta");
    }

    @Override
    public @Nullable ItemBase lightBlueWool() {
        return get("light_blue_wool");
    }

    @Override
    public @Nullable ItemBase lightGrayBanner() {
        return get("light_gray_banner");
    }

    @Override
    public @Nullable ItemBase lightGrayBed() {
        return get("light_gray_bed");
    }

    @Override
    public @Nullable ItemBase lightGrayCandle() {
        return get("light_gray_candle");
    }

    @Override
    public @Nullable ItemBase lightGrayCarpet() {
        return get("light_gray_carpet");
    }

    @Override
    public @Nullable ItemBase lightGrayConcrete() {
        return get("light_gray_concrete");
    }

    @Override
    public @Nullable ItemBase lightGrayConcretePowder() {
        return get("light_gray_concrete_powder");
    }

    @Override
    public @Nullable ItemBase lightGrayDye() {
        return get("light_gray_dye");
    }

    @Override
    public @Nullable ItemBase lightGrayGlazedTerracotta() {
        return get("light_gray_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase lightGrayShulkerBox() {
        return get("light_gray_shulker_box");
    }

    @Override
    public @Nullable ItemBase lightGrayStainedGlass() {
        return get("light_gray_stained_glass");
    }

    @Override
    public @Nullable ItemBase lightGrayStainedGlassPane() {
        return get("light_gray_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase lightGrayTerracotta() {
        return get("light_gray_terracotta");
    }

    @Override
    public @Nullable ItemBase lightGrayWool() {
        return get("light_gray_wool");
    }

    @Override
    public @Nullable ItemBase lightWeightedPressurePlate() {
        return get("light_weighted_pressure_plate");
    }

    @Override
    public @Nullable ItemBase lightningRod() {
        return get("lightning_rod");
    }

    @Override
    public @Nullable ItemBase lilac() {
        return get("lilac");
    }

    @Override
    public @Nullable ItemBase lilyOfTheValley() {
        return get("lily_of_the_valley");
    }

    @Override
    public @Nullable ItemBase lilyPad() {
        return get("lily_pad");
    }

    @Override
    public @Nullable ItemBase limeBanner() {
        return get("lime_banner");
    }

    @Override
    public @Nullable ItemBase limeBed() {
        return get("lime_bed");
    }

    @Override
    public @Nullable ItemBase limeCandle() {
        return get("lime_candle");
    }

    @Override
    public @Nullable ItemBase limeCarpet() {
        return get("lime_carpet");
    }

    @Override
    public @Nullable ItemBase limeConcrete() {
        return get("lime_concrete");
    }

    @Override
    public @Nullable ItemBase limeConcretePowder() {
        return get("lime_concrete_powder");
    }

    @Override
    public @Nullable ItemBase limeDye() {
        return get("lime_dye");
    }

    @Override
    public @Nullable ItemBase limeGlazedTerracotta() {
        return get("lime_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase limeShulkerBox() {
        return get("lime_shulker_box");
    }

    @Override
    public @Nullable ItemBase limeStainedGlass() {
        return get("lime_stained_glass");
    }

    @Override
    public @Nullable ItemBase limeStainedGlassPane() {
        return get("lime_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase limeTerracotta() {
        return get("lime_terracotta");
    }

    @Override
    public @Nullable ItemBase limeWool() {
        return get("lime_wool");
    }

    @Override
    public @Nullable ItemBase lingeringPotion() {
        return get("lingering_potion");
    }

    @Override
    public @Nullable ItemBase llamaSpawnEgg() {
        return get("llama_spawn_egg");
    }

    @Override
    public @Nullable ItemBase lodestone() {
        return get("lodestone");
    }

    @Override
    public @Nullable ItemBase loom() {
        return get("loom");
    }

    @Override
    public @Nullable ItemBase mace() {
        return get("mace");
    }

    @Override
    public @Nullable ItemBase magentaBanner() {
        return get("magenta_banner");
    }

    @Override
    public @Nullable ItemBase magentaBed() {
        return get("magenta_bed");
    }

    @Override
    public @Nullable ItemBase magentaCandle() {
        return get("magenta_candle");
    }

    @Override
    public @Nullable ItemBase magentaCarpet() {
        return get("magenta_carpet");
    }

    @Override
    public @Nullable ItemBase magentaConcrete() {
        return get("magenta_concrete");
    }

    @Override
    public @Nullable ItemBase magentaConcretePowder() {
        return get("magenta_concrete_powder");
    }

    @Override
    public @Nullable ItemBase magentaDye() {
        return get("magenta_dye");
    }

    @Override
    public @Nullable ItemBase magentaGlazedTerracotta() {
        return get("magenta_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase magentaShulkerBox() {
        return get("magenta_shulker_box");
    }

    @Override
    public @Nullable ItemBase magentaStainedGlass() {
        return get("magenta_stained_glass");
    }

    @Override
    public @Nullable ItemBase magentaStainedGlassPane() {
        return get("magenta_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase magentaTerracotta() {
        return get("magenta_terracotta");
    }

    @Override
    public @Nullable ItemBase magentaWool() {
        return get("magenta_wool");
    }

    @Override
    public @Nullable ItemBase magmaBlock() {
        return get("magma_block");
    }

    @Override
    public @Nullable ItemBase magmaCream() {
        return get("magma_cream");
    }

    @Override
    public @Nullable ItemBase magmaCubeSpawnEgg() {
        return get("magma_cube_spawn_egg");
    }

    @Override
    public @Nullable ItemBase mangroveBoat() {
        return get("mangrove_boat");
    }

    @Override
    public @Nullable ItemBase mangroveButton() {
        return get("mangrove_button");
    }

    @Override
    public @Nullable ItemBase mangroveChestBoat() {
        return get("mangrove_chest_boat");
    }

    @Override
    public @Nullable ItemBase mangroveDoor() {
        return get("mangrove_door");
    }

    @Override
    public @Nullable ItemBase mangroveFence() {
        return get("mangrove_fence");
    }

    @Override
    public @Nullable ItemBase mangroveFenceGate() {
        return get("mangrove_fence_gate");
    }

    @Override
    public @Nullable ItemBase mangroveHangingSign() {
        return get("mangrove_hanging_sign");
    }

    @Override
    public @Nullable ItemBase mangroveLeaves() {
        return get("mangrove_leaves");
    }

    @Override
    public @Nullable ItemBase mangroveLog() {
        return get("mangrove_log");
    }

    @Override
    public @Nullable ItemBase mangrovePlanks() {
        return get("mangrove_planks");
    }

    @Override
    public @Nullable ItemBase mangrovePressurePlate() {
        return get("mangrove_pressure_plate");
    }

    @Override
    public @Nullable ItemBase mangrovePropagule() {
        return get("mangrove_propagule");
    }

    @Override
    public @Nullable ItemBase mangroveRoots() {
        return get("mangrove_roots");
    }

    @Override
    public @Nullable ItemBase mangroveSign() {
        return get("mangrove_sign");
    }

    @Override
    public @Nullable ItemBase mangroveSlab() {
        return get("mangrove_slab");
    }

    @Override
    public @Nullable ItemBase mangroveStairs() {
        return get("mangrove_stairs");
    }

    @Override
    public @Nullable ItemBase mangroveTrapdoor() {
        return get("mangrove_trapdoor");
    }

    @Override
    public @Nullable ItemBase mangroveWood() {
        return get("mangrove_wood");
    }

    @Override
    public @Nullable ItemBase map() {
        return get("map");
    }

    @Override
    public @Nullable ItemBase mediumAmethystBud() {
        return get("medium_amethyst_bud");
    }

    @Override
    public @Nullable ItemBase melon() {
        return get("melon");
    }

    @Override
    public @Nullable ItemBase melonSeeds() {
        return get("melon_seeds");
    }

    @Override
    public @Nullable ItemBase melonSlice() {
        return get("melon_slice");
    }

    @Override
    public @Nullable ItemBase milkBucket() {
        return get("milk_bucket");
    }

    @Override
    public @Nullable ItemBase minecart() {
        return get("minecart");
    }

    @Override
    public @Nullable ItemBase minerPotterySherd() {
        return get("miner_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase mojangBannerPattern() {
        return get("mojang_banner_pattern");
    }

    @Override
    public @Nullable ItemBase mooshroomSpawnEgg() {
        return get("mooshroom_spawn_egg");
    }

    @Override
    public @Nullable ItemBase mossBlock() {
        return get("moss_block");
    }

    @Override
    public @Nullable ItemBase mossCarpet() {
        return get("moss_carpet");
    }

    @Override
    public @Nullable ItemBase mossyCobblestone() {
        return get("mossy_cobblestone");
    }

    @Override
    public @Nullable ItemBase mossyCobblestoneSlab() {
        return get("mossy_cobblestone_slab");
    }

    @Override
    public @Nullable ItemBase mossyCobblestoneStairs() {
        return get("mossy_cobblestone_stairs");
    }

    @Override
    public @Nullable ItemBase mossyCobblestoneWall() {
        return get("mossy_cobblestone_wall");
    }

    @Override
    public @Nullable ItemBase mossyStoneBrickSlab() {
        return get("mossy_stone_brick_slab");
    }

    @Override
    public @Nullable ItemBase mossyStoneBrickStairs() {
        return get("mossy_stone_brick_stairs");
    }

    @Override
    public @Nullable ItemBase mossyStoneBrickWall() {
        return get("mossy_stone_brick_wall");
    }

    @Override
    public @Nullable ItemBase mossyStoneBricks() {
        return get("mossy_stone_bricks");
    }

    @Override
    public @Nullable ItemBase mournerPotterySherd() {
        return get("mourner_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase mud() {
        return get("mud");
    }

    @Override
    public @Nullable ItemBase mudBrickSlab() {
        return get("mud_brick_slab");
    }

    @Override
    public @Nullable ItemBase mudBrickStairs() {
        return get("mud_brick_stairs");
    }

    @Override
    public @Nullable ItemBase mudBrickWall() {
        return get("mud_brick_wall");
    }

    @Override
    public @Nullable ItemBase mudBricks() {
        return get("mud_bricks");
    }

    @Override
    public @Nullable ItemBase muddyMangroveRoots() {
        return get("muddy_mangrove_roots");
    }

    @Override
    public @Nullable ItemBase muleSpawnEgg() {
        return get("mule_spawn_egg");
    }

    @Override
    public @Nullable ItemBase mushroomStem() {
        return get("mushroom_stem");
    }

    @Override
    public @Nullable ItemBase mushroomStew() {
        return get("mushroom_stew");
    }

    @Override
    public @Nullable ItemBase musicDisc11() {
        return get("music_disc_11");
    }

    @Override
    public @Nullable ItemBase musicDisc13() {
        return get("music_disc_13");
    }

    @Override
    public @Nullable ItemBase musicDisc5() {
        return get("music_disc_5");
    }

    @Override
    public @Nullable ItemBase musicDiscBlocks() {
        return get("music_disc_blocks");
    }

    @Override
    public @Nullable ItemBase musicDiscCat() {
        return get("music_disc_cat");
    }

    @Override
    public @Nullable ItemBase musicDiscChirp() {
        return get("music_disc_chirp");
    }

    @Override
    public @Nullable ItemBase musicDiscCreator() {
        return get("music_disc_creator");
    }

    @Override
    public @Nullable ItemBase musicDiscCreatorMusicBox() {
        return get("music_disc_creator_music_box");
    }

    @Override
    public @Nullable ItemBase musicDiscFar() {
        return get("music_disc_far");
    }

    @Override
    public @Nullable ItemBase musicDiscMall() {
        return get("music_disc_mall");
    }

    @Override
    public @Nullable ItemBase musicDiscMellohi() {
        return get("music_disc_mellohi");
    }

    @Override
    public @Nullable ItemBase musicDiscOtherside() {
        return get("music_disc_otherside");
    }

    @Override
    public @Nullable ItemBase musicDiscPigstep() {
        return get("music_disc_pigstep");
    }

    @Override
    public @Nullable ItemBase musicDiscPrecipice() {
        return get("music_disc_precipice");
    }

    @Override
    public @Nullable ItemBase musicDiscRelic() {
        return get("music_disc_relic");
    }

    @Override
    public @Nullable ItemBase musicDiscStal() {
        return get("music_disc_stal");
    }

    @Override
    public @Nullable ItemBase musicDiscStrad() {
        return get("music_disc_strad");
    }

    @Override
    public @Nullable ItemBase musicDiscWait() {
        return get("music_disc_wait");
    }

    @Override
    public @Nullable ItemBase musicDiscWard() {
        return get("music_disc_ward");
    }

    @Override
    public @Nullable ItemBase mutton() {
        return get("mutton");
    }

    @Override
    public @Nullable ItemBase mycelium() {
        return get("mycelium");
    }

    @Override
    public @Nullable ItemBase nameTag() {
        return get("name_tag");
    }

    @Override
    public @Nullable ItemBase nautilusShell() {
        return get("nautilus_shell");
    }

    @Override
    public @Nullable ItemBase netherBrick() {
        return get("nether_brick");
    }

    @Override
    public @Nullable ItemBase netherBrickFence() {
        return get("nether_brick_fence");
    }

    @Override
    public @Nullable ItemBase netherBrickSlab() {
        return get("nether_brick_slab");
    }

    @Override
    public @Nullable ItemBase netherBrickStairs() {
        return get("nether_brick_stairs");
    }

    @Override
    public @Nullable ItemBase netherBrickWall() {
        return get("nether_brick_wall");
    }

    @Override
    public @Nullable ItemBase netherBricks() {
        return get("nether_bricks");
    }

    @Override
    public @Nullable ItemBase netherGoldOre() {
        return get("nether_gold_ore");
    }

    @Override
    public @Nullable ItemBase netherQuartzOre() {
        return get("nether_quartz_ore");
    }

    @Override
    public @Nullable ItemBase netherSprouts() {
        return get("nether_sprouts");
    }

    @Override
    public @Nullable ItemBase netherStar() {
        return get("nether_star");
    }

    @Override
    public @Nullable ItemBase netherWart() {
        return get("nether_wart");
    }

    @Override
    public @Nullable ItemBase netherWartBlock() {
        return get("nether_wart_block");
    }

    @Override
    public @Nullable ItemBase netheriteAxe() {
        return get("netherite_axe");
    }

    @Override
    public @Nullable ItemBase netheriteBlock() {
        return get("netherite_block");
    }

    @Override
    public @Nullable ItemBase netheriteBoots() {
        return get("netherite_boots");
    }

    @Override
    public @Nullable ItemBase netheriteChestplate() {
        return get("netherite_chestplate");
    }

    @Override
    public @Nullable ItemBase netheriteHelmet() {
        return get("netherite_helmet");
    }

    @Override
    public @Nullable ItemBase netheriteHoe() {
        return get("netherite_hoe");
    }

    @Override
    public @Nullable ItemBase netheriteIngot() {
        return get("netherite_ingot");
    }

    @Override
    public @Nullable ItemBase netheriteLeggings() {
        return get("netherite_leggings");
    }

    @Override
    public @Nullable ItemBase netheritePickaxe() {
        return get("netherite_pickaxe");
    }

    @Override
    public @Nullable ItemBase netheriteScrap() {
        return get("netherite_scrap");
    }

    @Override
    public @Nullable ItemBase netheriteShovel() {
        return get("netherite_shovel");
    }

    @Override
    public @Nullable ItemBase netheriteSword() {
        return get("netherite_sword");
    }

    @Override
    public @Nullable ItemBase netheriteUpgradeSmithingTemplate() {
        return get("netherite_upgrade_smithing_template");
    }

    @Override
    public @Nullable ItemBase netherrack() {
        return get("netherrack");
    }

    @Override
    public @Nullable ItemBase noteBlock() {
        return get("note_block");
    }

    @Override
    public @Nullable ItemBase oakBoat() {
        return get("oak_boat");
    }

    @Override
    public @Nullable ItemBase oakButton() {
        return get("oak_button");
    }

    @Override
    public @Nullable ItemBase oakChestBoat() {
        return get("oak_chest_boat");
    }

    @Override
    public @Nullable ItemBase oakDoor() {
        return get("oak_door");
    }

    @Override
    public @Nullable ItemBase oakFence() {
        return get("oak_fence");
    }

    @Override
    public @Nullable ItemBase oakFenceGate() {
        return get("oak_fence_gate");
    }

    @Override
    public @Nullable ItemBase oakHangingSign() {
        return get("oak_hanging_sign");
    }

    @Override
    public @Nullable ItemBase oakLeaves() {
        return get("oak_leaves");
    }

    @Override
    public @Nullable ItemBase oakLog() {
        return get("oak_log");
    }

    @Override
    public @Nullable ItemBase oakPlanks() {
        return get("oak_planks");
    }

    @Override
    public @Nullable ItemBase oakPressurePlate() {
        return get("oak_pressure_plate");
    }

    @Override
    public @Nullable ItemBase oakSapling() {
        return get("oak_sapling");
    }

    @Override
    public @Nullable ItemBase oakSign() {
        return get("oak_sign");
    }

    @Override
    public @Nullable ItemBase oakSlab() {
        return get("oak_slab");
    }

    @Override
    public @Nullable ItemBase oakStairs() {
        return get("oak_stairs");
    }

    @Override
    public @Nullable ItemBase oakTrapdoor() {
        return get("oak_trapdoor");
    }

    @Override
    public @Nullable ItemBase oakWood() {
        return get("oak_wood");
    }

    @Override
    public @Nullable ItemBase observer() {
        return get("observer");
    }

    @Override
    public @Nullable ItemBase obsidian() {
        return get("obsidian");
    }

    @Override
    public @Nullable ItemBase ocelotSpawnEgg() {
        return get("ocelot_spawn_egg");
    }

    @Override
    public @Nullable ItemBase ochreFroglight() {
        return get("ochre_froglight");
    }

    @Override
    public @Nullable ItemBase ominousBottle() {
        return get("ominous_bottle");
    }

    @Override
    public @Nullable ItemBase ominousTrialKey() {
        return get("ominous_trial_key");
    }

    @Override
    public @Nullable ItemBase orangeBanner() {
        return get("orange_banner");
    }

    @Override
    public @Nullable ItemBase orangeBed() {
        return get("orange_bed");
    }

    @Override
    public @Nullable ItemBase orangeCandle() {
        return get("orange_candle");
    }

    @Override
    public @Nullable ItemBase orangeCarpet() {
        return get("orange_carpet");
    }

    @Override
    public @Nullable ItemBase orangeConcrete() {
        return get("orange_concrete");
    }

    @Override
    public @Nullable ItemBase orangeConcretePowder() {
        return get("orange_concrete_powder");
    }

    @Override
    public @Nullable ItemBase orangeDye() {
        return get("orange_dye");
    }

    @Override
    public @Nullable ItemBase orangeGlazedTerracotta() {
        return get("orange_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase orangeShulkerBox() {
        return get("orange_shulker_box");
    }

    @Override
    public @Nullable ItemBase orangeStainedGlass() {
        return get("orange_stained_glass");
    }

    @Override
    public @Nullable ItemBase orangeStainedGlassPane() {
        return get("orange_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase orangeTerracotta() {
        return get("orange_terracotta");
    }

    @Override
    public @Nullable ItemBase orangeTulip() {
        return get("orange_tulip");
    }

    @Override
    public @Nullable ItemBase orangeWool() {
        return get("orange_wool");
    }

    @Override
    public @Nullable ItemBase oxeyeDaisy() {
        return get("oxeye_daisy");
    }

    @Override
    public @Nullable ItemBase oxidizedChiseledCopper() {
        return get("oxidized_chiseled_copper");
    }

    @Override
    public @Nullable ItemBase oxidizedCopper() {
        return get("oxidized_copper");
    }

    @Override
    public @Nullable ItemBase oxidizedCopperBulb() {
        return get("oxidized_copper_bulb");
    }

    @Override
    public @Nullable ItemBase oxidizedCopperDoor() {
        return get("oxidized_copper_door");
    }

    @Override
    public @Nullable ItemBase oxidizedCopperGrate() {
        return get("oxidized_copper_grate");
    }

    @Override
    public @Nullable ItemBase oxidizedCopperTrapdoor() {
        return get("oxidized_copper_trapdoor");
    }

    @Override
    public @Nullable ItemBase oxidizedCutCopper() {
        return get("oxidized_cut_copper");
    }

    @Override
    public @Nullable ItemBase oxidizedCutCopperSlab() {
        return get("oxidized_cut_copper_slab");
    }

    @Override
    public @Nullable ItemBase oxidizedCutCopperStairs() {
        return get("oxidized_cut_copper_stairs");
    }

    @Override
    public @Nullable ItemBase packedIce() {
        return get("packed_ice");
    }

    @Override
    public @Nullable ItemBase packedMud() {
        return get("packed_mud");
    }

    @Override
    public @Nullable ItemBase painting() {
        return get("painting");
    }

    @Override
    public @Nullable ItemBase pandaSpawnEgg() {
        return get("panda_spawn_egg");
    }

    @Override
    public @Nullable ItemBase paper() {
        return get("paper");
    }

    @Override
    public @Nullable ItemBase parrotSpawnEgg() {
        return get("parrot_spawn_egg");
    }

    @Override
    public @Nullable ItemBase pearlescentFroglight() {
        return get("pearlescent_froglight");
    }

    @Override
    public @Nullable ItemBase peony() {
        return get("peony");
    }

    @Override
    public @Nullable ItemBase petrifiedOakSlab() {
        return get("petrified_oak_slab");
    }

    @Override
    public @Nullable ItemBase phantomMembrane() {
        return get("phantom_membrane");
    }

    @Override
    public @Nullable ItemBase phantomSpawnEgg() {
        return get("phantom_spawn_egg");
    }

    @Override
    public @Nullable ItemBase pigSpawnEgg() {
        return get("pig_spawn_egg");
    }

    @Override
    public @Nullable ItemBase piglinBannerPattern() {
        return get("piglin_banner_pattern");
    }

    @Override
    public @Nullable ItemBase piglinBruteSpawnEgg() {
        return get("piglin_brute_spawn_egg");
    }

    @Override
    public @Nullable ItemBase piglinHead() {
        return get("piglin_head");
    }

    @Override
    public @Nullable ItemBase piglinSpawnEgg() {
        return get("piglin_spawn_egg");
    }

    @Override
    public @Nullable ItemBase pillagerSpawnEgg() {
        return get("pillager_spawn_egg");
    }

    @Override
    public @Nullable ItemBase pinkBanner() {
        return get("pink_banner");
    }

    @Override
    public @Nullable ItemBase pinkBed() {
        return get("pink_bed");
    }

    @Override
    public @Nullable ItemBase pinkCandle() {
        return get("pink_candle");
    }

    @Override
    public @Nullable ItemBase pinkCarpet() {
        return get("pink_carpet");
    }

    @Override
    public @Nullable ItemBase pinkConcrete() {
        return get("pink_concrete");
    }

    @Override
    public @Nullable ItemBase pinkConcretePowder() {
        return get("pink_concrete_powder");
    }

    @Override
    public @Nullable ItemBase pinkDye() {
        return get("pink_dye");
    }

    @Override
    public @Nullable ItemBase pinkGlazedTerracotta() {
        return get("pink_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase pinkPetals() {
        return get("pink_petals");
    }

    @Override
    public @Nullable ItemBase pinkShulkerBox() {
        return get("pink_shulker_box");
    }

    @Override
    public @Nullable ItemBase pinkStainedGlass() {
        return get("pink_stained_glass");
    }

    @Override
    public @Nullable ItemBase pinkStainedGlassPane() {
        return get("pink_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase pinkTerracotta() {
        return get("pink_terracotta");
    }

    @Override
    public @Nullable ItemBase pinkTulip() {
        return get("pink_tulip");
    }

    @Override
    public @Nullable ItemBase pinkWool() {
        return get("pink_wool");
    }

    @Override
    public @Nullable ItemBase piston() {
        return get("piston");
    }

    @Override
    public @Nullable ItemBase pitcherPlant() {
        return get("pitcher_plant");
    }

    @Override
    public @Nullable ItemBase pitcherPod() {
        return get("pitcher_pod");
    }

    @Override
    public @Nullable ItemBase playerHead() {
        return get("player_head");
    }

    @Override
    public @Nullable ItemBase plentyPotterySherd() {
        return get("plenty_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase podzol() {
        return get("podzol");
    }

    @Override
    public @Nullable ItemBase pointedDripstone() {
        return get("pointed_dripstone");
    }

    @Override
    public @Nullable ItemBase poisonousPotato() {
        return get("poisonous_potato");
    }

    @Override
    public @Nullable ItemBase polarBearSpawnEgg() {
        return get("polar_bear_spawn_egg");
    }

    @Override
    public @Nullable ItemBase polishedAndesite() {
        return get("polished_andesite");
    }

    @Override
    public @Nullable ItemBase polishedAndesiteSlab() {
        return get("polished_andesite_slab");
    }

    @Override
    public @Nullable ItemBase polishedAndesiteStairs() {
        return get("polished_andesite_stairs");
    }

    @Override
    public @Nullable ItemBase polishedBasalt() {
        return get("polished_basalt");
    }

    @Override
    public @Nullable ItemBase polishedBlackstone() {
        return get("polished_blackstone");
    }

    @Override
    public @Nullable ItemBase polishedBlackstoneBrickSlab() {
        return get("polished_blackstone_brick_slab");
    }

    @Override
    public @Nullable ItemBase polishedBlackstoneBrickStairs() {
        return get("polished_blackstone_brick_stairs");
    }

    @Override
    public @Nullable ItemBase polishedBlackstoneBrickWall() {
        return get("polished_blackstone_brick_wall");
    }

    @Override
    public @Nullable ItemBase polishedBlackstoneBricks() {
        return get("polished_blackstone_bricks");
    }

    @Override
    public @Nullable ItemBase polishedBlackstoneButton() {
        return get("polished_blackstone_button");
    }

    @Override
    public @Nullable ItemBase polishedBlackstonePressurePlate() {
        return get("polished_blackstone_pressure_plate");
    }

    @Override
    public @Nullable ItemBase polishedBlackstoneSlab() {
        return get("polished_blackstone_slab");
    }

    @Override
    public @Nullable ItemBase polishedBlackstoneStairs() {
        return get("polished_blackstone_stairs");
    }

    @Override
    public @Nullable ItemBase polishedBlackstoneWall() {
        return get("polished_blackstone_wall");
    }

    @Override
    public @Nullable ItemBase polishedDeepslate() {
        return get("polished_deepslate");
    }

    @Override
    public @Nullable ItemBase polishedDeepslateSlab() {
        return get("polished_deepslate_slab");
    }

    @Override
    public @Nullable ItemBase polishedDeepslateStairs() {
        return get("polished_deepslate_stairs");
    }

    @Override
    public @Nullable ItemBase polishedDeepslateWall() {
        return get("polished_deepslate_wall");
    }

    @Override
    public @Nullable ItemBase polishedDiorite() {
        return get("polished_diorite");
    }

    @Override
    public @Nullable ItemBase polishedDioriteSlab() {
        return get("polished_diorite_slab");
    }

    @Override
    public @Nullable ItemBase polishedDioriteStairs() {
        return get("polished_diorite_stairs");
    }

    @Override
    public @Nullable ItemBase polishedGranite() {
        return get("polished_granite");
    }

    @Override
    public @Nullable ItemBase polishedGraniteSlab() {
        return get("polished_granite_slab");
    }

    @Override
    public @Nullable ItemBase polishedGraniteStairs() {
        return get("polished_granite_stairs");
    }

    @Override
    public @Nullable ItemBase polishedTuff() {
        return get("polished_tuff");
    }

    @Override
    public @Nullable ItemBase polishedTuffSlab() {
        return get("polished_tuff_slab");
    }

    @Override
    public @Nullable ItemBase polishedTuffStairs() {
        return get("polished_tuff_stairs");
    }

    @Override
    public @Nullable ItemBase polishedTuffWall() {
        return get("polished_tuff_wall");
    }

    @Override
    public @Nullable ItemBase poppedChorusFruit() {
        return get("popped_chorus_fruit");
    }

    @Override
    public @Nullable ItemBase poppy() {
        return get("poppy");
    }

    @Override
    public @Nullable ItemBase porkchop() {
        return get("porkchop");
    }

    @Override
    public @Nullable ItemBase potato() {
        return get("potato");
    }

    @Override
    public @Nullable ItemBase potion() {
        return get("potion");
    }

    @Override
    public @Nullable ItemBase powderSnowBucket() {
        return get("powder_snow_bucket");
    }

    @Override
    public @Nullable ItemBase poweredRail() {
        return get("powered_rail");
    }

    @Override
    public @Nullable ItemBase prismarine() {
        return get("prismarine");
    }

    @Override
    public @Nullable ItemBase prismarineBrickSlab() {
        return get("prismarine_brick_slab");
    }

    @Override
    public @Nullable ItemBase prismarineBrickStairs() {
        return get("prismarine_brick_stairs");
    }

    @Override
    public @Nullable ItemBase prismarineBricks() {
        return get("prismarine_bricks");
    }

    @Override
    public @Nullable ItemBase prismarineCrystals() {
        return get("prismarine_crystals");
    }

    @Override
    public @Nullable ItemBase prismarineShard() {
        return get("prismarine_shard");
    }

    @Override
    public @Nullable ItemBase prismarineSlab() {
        return get("prismarine_slab");
    }

    @Override
    public @Nullable ItemBase prismarineStairs() {
        return get("prismarine_stairs");
    }

    @Override
    public @Nullable ItemBase prismarineWall() {
        return get("prismarine_wall");
    }

    @Override
    public @Nullable ItemBase prizePotterySherd() {
        return get("prize_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase pufferfish() {
        return get("pufferfish");
    }

    @Override
    public @Nullable ItemBase pufferfishBucket() {
        return get("pufferfish_bucket");
    }

    @Override
    public @Nullable ItemBase pufferfishSpawnEgg() {
        return get("pufferfish_spawn_egg");
    }

    @Override
    public @Nullable ItemBase pumpkin() {
        return get("pumpkin");
    }

    @Override
    public @Nullable ItemBase pumpkinPie() {
        return get("pumpkin_pie");
    }

    @Override
    public @Nullable ItemBase pumpkinSeeds() {
        return get("pumpkin_seeds");
    }

    @Override
    public @Nullable ItemBase purpleBanner() {
        return get("purple_banner");
    }

    @Override
    public @Nullable ItemBase purpleBed() {
        return get("purple_bed");
    }

    @Override
    public @Nullable ItemBase purpleCandle() {
        return get("purple_candle");
    }

    @Override
    public @Nullable ItemBase purpleCarpet() {
        return get("purple_carpet");
    }

    @Override
    public @Nullable ItemBase purpleConcrete() {
        return get("purple_concrete");
    }

    @Override
    public @Nullable ItemBase purpleConcretePowder() {
        return get("purple_concrete_powder");
    }

    @Override
    public @Nullable ItemBase purpleDye() {
        return get("purple_dye");
    }

    @Override
    public @Nullable ItemBase purpleGlazedTerracotta() {
        return get("purple_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase purpleShulkerBox() {
        return get("purple_shulker_box");
    }

    @Override
    public @Nullable ItemBase purpleStainedGlass() {
        return get("purple_stained_glass");
    }

    @Override
    public @Nullable ItemBase purpleStainedGlassPane() {
        return get("purple_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase purpleTerracotta() {
        return get("purple_terracotta");
    }

    @Override
    public @Nullable ItemBase purpleWool() {
        return get("purple_wool");
    }

    @Override
    public @Nullable ItemBase purpurBlock() {
        return get("purpur_block");
    }

    @Override
    public @Nullable ItemBase purpurPillar() {
        return get("purpur_pillar");
    }

    @Override
    public @Nullable ItemBase purpurSlab() {
        return get("purpur_slab");
    }

    @Override
    public @Nullable ItemBase purpurStairs() {
        return get("purpur_stairs");
    }

    @Override
    public @Nullable ItemBase quartz() {
        return get("quartz");
    }

    @Override
    public @Nullable ItemBase quartzBlock() {
        return get("quartz_block");
    }

    @Override
    public @Nullable ItemBase quartzBricks() {
        return get("quartz_bricks");
    }

    @Override
    public @Nullable ItemBase quartzPillar() {
        return get("quartz_pillar");
    }

    @Override
    public @Nullable ItemBase quartzSlab() {
        return get("quartz_slab");
    }

    @Override
    public @Nullable ItemBase quartzStairs() {
        return get("quartz_stairs");
    }

    @Override
    public @Nullable ItemBase rabbit() {
        return get("rabbit");
    }

    @Override
    public @Nullable ItemBase rabbitFoot() {
        return get("rabbit_foot");
    }

    @Override
    public @Nullable ItemBase rabbitHide() {
        return get("rabbit_hide");
    }

    @Override
    public @Nullable ItemBase rabbitSpawnEgg() {
        return get("rabbit_spawn_egg");
    }

    @Override
    public @Nullable ItemBase rabbitStew() {
        return get("rabbit_stew");
    }

    @Override
    public @Nullable ItemBase rail() {
        return get("rail");
    }

    @Override
    public @Nullable ItemBase raiserArmorTrimSmithingTemplate() {
        return get("raiser_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase ravagerSpawnEgg() {
        return get("ravager_spawn_egg");
    }

    @Override
    public @Nullable ItemBase rawCopper() {
        return get("raw_copper");
    }

    @Override
    public @Nullable ItemBase rawCopperBlock() {
        return get("raw_copper_block");
    }

    @Override
    public @Nullable ItemBase rawGold() {
        return get("raw_gold");
    }

    @Override
    public @Nullable ItemBase rawGoldBlock() {
        return get("raw_gold_block");
    }

    @Override
    public @Nullable ItemBase rawIron() {
        return get("raw_iron");
    }

    @Override
    public @Nullable ItemBase rawIronBlock() {
        return get("raw_iron_block");
    }

    @Override
    public @Nullable ItemBase recoveryCompass() {
        return get("recovery_compass");
    }

    @Override
    public @Nullable ItemBase redBanner() {
        return get("red_banner");
    }

    @Override
    public @Nullable ItemBase redBed() {
        return get("red_bed");
    }

    @Override
    public @Nullable ItemBase redCandle() {
        return get("red_candle");
    }

    @Override
    public @Nullable ItemBase redCarpet() {
        return get("red_carpet");
    }

    @Override
    public @Nullable ItemBase redConcrete() {
        return get("red_concrete");
    }

    @Override
    public @Nullable ItemBase redConcretePowder() {
        return get("red_concrete_powder");
    }

    @Override
    public @Nullable ItemBase redDye() {
        return get("red_dye");
    }

    @Override
    public @Nullable ItemBase redGlazedTerracotta() {
        return get("red_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase redMushroom() {
        return get("red_mushroom");
    }

    @Override
    public @Nullable ItemBase redMushroomBlock() {
        return get("red_mushroom_block");
    }

    @Override
    public @Nullable ItemBase redNetherBrickSlab() {
        return get("red_nether_brick_slab");
    }

    @Override
    public @Nullable ItemBase redNetherBrickStairs() {
        return get("red_nether_brick_stairs");
    }

    @Override
    public @Nullable ItemBase redNetherBrickWall() {
        return get("red_nether_brick_wall");
    }

    @Override
    public @Nullable ItemBase redNetherBricks() {
        return get("red_nether_bricks");
    }

    @Override
    public @Nullable ItemBase redSand() {
        return get("red_sand");
    }

    @Override
    public @Nullable ItemBase redSandstone() {
        return get("red_sandstone");
    }

    @Override
    public @Nullable ItemBase redSandstoneSlab() {
        return get("red_sandstone_slab");
    }

    @Override
    public @Nullable ItemBase redSandstoneStairs() {
        return get("red_sandstone_stairs");
    }

    @Override
    public @Nullable ItemBase redSandstoneWall() {
        return get("red_sandstone_wall");
    }

    @Override
    public @Nullable ItemBase redShulkerBox() {
        return get("red_shulker_box");
    }

    @Override
    public @Nullable ItemBase redStainedGlass() {
        return get("red_stained_glass");
    }

    @Override
    public @Nullable ItemBase redStainedGlassPane() {
        return get("red_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase redTerracotta() {
        return get("red_terracotta");
    }

    @Override
    public @Nullable ItemBase redTulip() {
        return get("red_tulip");
    }

    @Override
    public @Nullable ItemBase redWool() {
        return get("red_wool");
    }

    @Override
    public @Nullable ItemBase redstone() {
        return get("redstone");
    }

    @Override
    public @Nullable ItemBase redstoneBlock() {
        return get("redstone_block");
    }

    @Override
    public @Nullable ItemBase redstoneLamp() {
        return get("redstone_lamp");
    }

    @Override
    public @Nullable ItemBase redstoneOre() {
        return get("redstone_ore");
    }

    @Override
    public @Nullable ItemBase redstoneTorch() {
        return get("redstone_torch");
    }

    @Override
    public @Nullable ItemBase reinforcedDeepslate() {
        return get("reinforced_deepslate");
    }

    @Override
    public @Nullable ItemBase repeater() {
        return get("repeater");
    }

    @Override
    public @Nullable ItemBase repeatingCommandBlock() {
        return get("repeating_command_block");
    }

    @Override
    public @Nullable ItemBase respawnAnchor() {
        return get("respawn_anchor");
    }

    @Override
    public @Nullable ItemBase ribArmorTrimSmithingTemplate() {
        return get("rib_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase rootedDirt() {
        return get("rooted_dirt");
    }

    @Override
    public @Nullable ItemBase roseBush() {
        return get("rose_bush");
    }

    @Override
    public @Nullable ItemBase rottenFlesh() {
        return get("rotten_flesh");
    }

    @Override
    public @Nullable ItemBase saddle() {
        return get("saddle");
    }

    @Override
    public @Nullable ItemBase salmon() {
        return get("salmon");
    }

    @Override
    public @Nullable ItemBase salmonBucket() {
        return get("salmon_bucket");
    }

    @Override
    public @Nullable ItemBase salmonSpawnEgg() {
        return get("salmon_spawn_egg");
    }

    @Override
    public @Nullable ItemBase sand() {
        return get("sand");
    }

    @Override
    public @Nullable ItemBase sandstone() {
        return get("sandstone");
    }

    @Override
    public @Nullable ItemBase sandstoneSlab() {
        return get("sandstone_slab");
    }

    @Override
    public @Nullable ItemBase sandstoneStairs() {
        return get("sandstone_stairs");
    }

    @Override
    public @Nullable ItemBase sandstoneWall() {
        return get("sandstone_wall");
    }

    @Override
    public @Nullable ItemBase scaffolding() {
        return get("scaffolding");
    }

    @Override
    public @Nullable ItemBase scrapePotterySherd() {
        return get("scrape_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase sculk() {
        return get("sculk");
    }

    @Override
    public @Nullable ItemBase sculkCatalyst() {
        return get("sculk_catalyst");
    }

    @Override
    public @Nullable ItemBase sculkSensor() {
        return get("sculk_sensor");
    }

    @Override
    public @Nullable ItemBase sculkShrieker() {
        return get("sculk_shrieker");
    }

    @Override
    public @Nullable ItemBase sculkVein() {
        return get("sculk_vein");
    }

    @Override
    public @Nullable ItemBase seaLantern() {
        return get("sea_lantern");
    }

    @Override
    public @Nullable ItemBase seaPickle() {
        return get("sea_pickle");
    }

    @Override
    public @Nullable ItemBase seagrass() {
        return get("seagrass");
    }

    @Override
    public @Nullable ItemBase sentryArmorTrimSmithingTemplate() {
        return get("sentry_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase shaperArmorTrimSmithingTemplate() {
        return get("shaper_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase sheafPotterySherd() {
        return get("sheaf_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase shears() {
        return get("shears");
    }

    @Override
    public @Nullable ItemBase sheepSpawnEgg() {
        return get("sheep_spawn_egg");
    }

    @Override
    public @Nullable ItemBase shelterPotterySherd() {
        return get("shelter_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase shield() {
        return get("shield");
    }

    @Override
    public @Nullable ItemBase shortGrass() {
        return get("short_grass");
    }

    @Override
    public @Nullable ItemBase shroomlight() {
        return get("shroomlight");
    }

    @Override
    public @Nullable ItemBase shulkerBox() {
        return get("shulker_box");
    }

    @Override
    public @Nullable ItemBase shulkerShell() {
        return get("shulker_shell");
    }

    @Override
    public @Nullable ItemBase shulkerSpawnEgg() {
        return get("shulker_spawn_egg");
    }

    @Override
    public @Nullable ItemBase silenceArmorTrimSmithingTemplate() {
        return get("silence_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase silverfishSpawnEgg() {
        return get("silverfish_spawn_egg");
    }

    @Override
    public @Nullable ItemBase skeletonHorseSpawnEgg() {
        return get("skeleton_horse_spawn_egg");
    }

    @Override
    public @Nullable ItemBase skeletonSkull() {
        return get("skeleton_skull");
    }

    @Override
    public @Nullable ItemBase skeletonSpawnEgg() {
        return get("skeleton_spawn_egg");
    }

    @Override
    public @Nullable ItemBase skullBannerPattern() {
        return get("skull_banner_pattern");
    }

    @Override
    public @Nullable ItemBase skullPotterySherd() {
        return get("skull_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase slimeBall() {
        return get("slime_ball");
    }

    @Override
    public @Nullable ItemBase slimeBlock() {
        return get("slime_block");
    }

    @Override
    public @Nullable ItemBase slimeSpawnEgg() {
        return get("slime_spawn_egg");
    }

    @Override
    public @Nullable ItemBase smallAmethystBud() {
        return get("small_amethyst_bud");
    }

    @Override
    public @Nullable ItemBase smallDripleaf() {
        return get("small_dripleaf");
    }

    @Override
    public @Nullable ItemBase smithingTable() {
        return get("smithing_table");
    }

    @Override
    public @Nullable ItemBase smoker() {
        return get("smoker");
    }

    @Override
    public @Nullable ItemBase smoothBasalt() {
        return get("smooth_basalt");
    }

    @Override
    public @Nullable ItemBase smoothQuartz() {
        return get("smooth_quartz");
    }

    @Override
    public @Nullable ItemBase smoothQuartzSlab() {
        return get("smooth_quartz_slab");
    }

    @Override
    public @Nullable ItemBase smoothQuartzStairs() {
        return get("smooth_quartz_stairs");
    }

    @Override
    public @Nullable ItemBase smoothRedSandstone() {
        return get("smooth_red_sandstone");
    }

    @Override
    public @Nullable ItemBase smoothRedSandstoneSlab() {
        return get("smooth_red_sandstone_slab");
    }

    @Override
    public @Nullable ItemBase smoothRedSandstoneStairs() {
        return get("smooth_red_sandstone_stairs");
    }

    @Override
    public @Nullable ItemBase smoothSandstone() {
        return get("smooth_sandstone");
    }

    @Override
    public @Nullable ItemBase smoothSandstoneSlab() {
        return get("smooth_sandstone_slab");
    }

    @Override
    public @Nullable ItemBase smoothSandstoneStairs() {
        return get("smooth_sandstone_stairs");
    }

    @Override
    public @Nullable ItemBase smoothStone() {
        return get("smooth_stone");
    }

    @Override
    public @Nullable ItemBase smoothStoneSlab() {
        return get("smooth_stone_slab");
    }

    @Override
    public @Nullable ItemBase snifferEgg() {
        return get("sniffer_egg");
    }

    @Override
    public @Nullable ItemBase snifferSpawnEgg() {
        return get("sniffer_spawn_egg");
    }

    @Override
    public @Nullable ItemBase snortPotterySherd() {
        return get("snort_pottery_sherd");
    }

    @Override
    public @Nullable ItemBase snoutArmorTrimSmithingTemplate() {
        return get("snout_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase snow() {
        return get("snow");
    }

    @Override
    public @Nullable ItemBase snowBlock() {
        return get("snow_block");
    }

    @Override
    public @Nullable ItemBase snowGolemSpawnEgg() {
        return get("snow_golem_spawn_egg");
    }

    @Override
    public @Nullable ItemBase snowball() {
        return get("snowball");
    }

    @Override
    public @Nullable ItemBase soulCampfire() {
        return get("soul_campfire");
    }

    @Override
    public @Nullable ItemBase soulLantern() {
        return get("soul_lantern");
    }

    @Override
    public @Nullable ItemBase soulSand() {
        return get("soul_sand");
    }

    @Override
    public @Nullable ItemBase soulSoil() {
        return get("soul_soil");
    }

    @Override
    public @Nullable ItemBase soulTorch() {
        return get("soul_torch");
    }

    @Override
    public @Nullable ItemBase spawner() {
        return get("spawner");
    }

    @Override
    public @Nullable ItemBase spectralArrow() {
        return get("spectral_arrow");
    }

    @Override
    public @Nullable ItemBase spiderEye() {
        return get("spider_eye");
    }

    @Override
    public @Nullable ItemBase spiderSpawnEgg() {
        return get("spider_spawn_egg");
    }

    @Override
    public @Nullable ItemBase spireArmorTrimSmithingTemplate() {
        return get("spire_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase splashPotion() {
        return get("splash_potion");
    }

    @Override
    public @Nullable ItemBase sponge() {
        return get("sponge");
    }

    @Override
    public @Nullable ItemBase sporeBlossom() {
        return get("spore_blossom");
    }

    @Override
    public @Nullable ItemBase spruceBoat() {
        return get("spruce_boat");
    }

    @Override
    public @Nullable ItemBase spruceButton() {
        return get("spruce_button");
    }

    @Override
    public @Nullable ItemBase spruceChestBoat() {
        return get("spruce_chest_boat");
    }

    @Override
    public @Nullable ItemBase spruceDoor() {
        return get("spruce_door");
    }

    @Override
    public @Nullable ItemBase spruceFence() {
        return get("spruce_fence");
    }

    @Override
    public @Nullable ItemBase spruceFenceGate() {
        return get("spruce_fence_gate");
    }

    @Override
    public @Nullable ItemBase spruceHangingSign() {
        return get("spruce_hanging_sign");
    }

    @Override
    public @Nullable ItemBase spruceLeaves() {
        return get("spruce_leaves");
    }

    @Override
    public @Nullable ItemBase spruceLog() {
        return get("spruce_log");
    }

    @Override
    public @Nullable ItemBase sprucePlanks() {
        return get("spruce_planks");
    }

    @Override
    public @Nullable ItemBase sprucePressurePlate() {
        return get("spruce_pressure_plate");
    }

    @Override
    public @Nullable ItemBase spruceSapling() {
        return get("spruce_sapling");
    }

    @Override
    public @Nullable ItemBase spruceSign() {
        return get("spruce_sign");
    }

    @Override
    public @Nullable ItemBase spruceSlab() {
        return get("spruce_slab");
    }

    @Override
    public @Nullable ItemBase spruceStairs() {
        return get("spruce_stairs");
    }

    @Override
    public @Nullable ItemBase spruceTrapdoor() {
        return get("spruce_trapdoor");
    }

    @Override
    public @Nullable ItemBase spruceWood() {
        return get("spruce_wood");
    }

    @Override
    public @Nullable ItemBase spyglass() {
        return get("spyglass");
    }

    @Override
    public @Nullable ItemBase squidSpawnEgg() {
        return get("squid_spawn_egg");
    }

    @Override
    public @Nullable ItemBase stick() {
        return get("stick");
    }

    @Override
    public @Nullable ItemBase stickyPiston() {
        return get("sticky_piston");
    }

    @Override
    public @Nullable ItemBase stone() {
        return get("stone");
    }

    @Override
    public @Nullable ItemBase stoneAxe() {
        return get("stone_axe");
    }

    @Override
    public @Nullable ItemBase stoneBrickSlab() {
        return get("stone_brick_slab");
    }

    @Override
    public @Nullable ItemBase stoneBrickStairs() {
        return get("stone_brick_stairs");
    }

    @Override
    public @Nullable ItemBase stoneBrickWall() {
        return get("stone_brick_wall");
    }

    @Override
    public @Nullable ItemBase stoneBricks() {
        return get("stone_bricks");
    }

    @Override
    public @Nullable ItemBase stoneButton() {
        return get("stone_button");
    }

    @Override
    public @Nullable ItemBase stoneHoe() {
        return get("stone_hoe");
    }

    @Override
    public @Nullable ItemBase stonePickaxe() {
        return get("stone_pickaxe");
    }

    @Override
    public @Nullable ItemBase stonePressurePlate() {
        return get("stone_pressure_plate");
    }

    @Override
    public @Nullable ItemBase stoneShovel() {
        return get("stone_shovel");
    }

    @Override
    public @Nullable ItemBase stoneSlab() {
        return get("stone_slab");
    }

    @Override
    public @Nullable ItemBase stoneStairs() {
        return get("stone_stairs");
    }

    @Override
    public @Nullable ItemBase stoneSword() {
        return get("stone_sword");
    }

    @Override
    public @Nullable ItemBase stonecutter() {
        return get("stonecutter");
    }

    @Override
    public @Nullable ItemBase straySpawnEgg() {
        return get("stray_spawn_egg");
    }

    @Override
    public @Nullable ItemBase striderSpawnEgg() {
        return get("strider_spawn_egg");
    }

    @Override
    public @Nullable ItemBase string() {
        return get("string");
    }

    @Override
    public @Nullable ItemBase strippedAcaciaLog() {
        return get("stripped_acacia_log");
    }

    @Override
    public @Nullable ItemBase strippedAcaciaWood() {
        return get("stripped_acacia_wood");
    }

    @Override
    public @Nullable ItemBase strippedBambooBlock() {
        return get("stripped_bamboo_block");
    }

    @Override
    public @Nullable ItemBase strippedBirchLog() {
        return get("stripped_birch_log");
    }

    @Override
    public @Nullable ItemBase strippedBirchWood() {
        return get("stripped_birch_wood");
    }

    @Override
    public @Nullable ItemBase strippedCherryLog() {
        return get("stripped_cherry_log");
    }

    @Override
    public @Nullable ItemBase strippedCherryWood() {
        return get("stripped_cherry_wood");
    }

    @Override
    public @Nullable ItemBase strippedCrimsonHyphae() {
        return get("stripped_crimson_hyphae");
    }

    @Override
    public @Nullable ItemBase strippedCrimsonStem() {
        return get("stripped_crimson_stem");
    }

    @Override
    public @Nullable ItemBase strippedDarkOakLog() {
        return get("stripped_dark_oak_log");
    }

    @Override
    public @Nullable ItemBase strippedDarkOakWood() {
        return get("stripped_dark_oak_wood");
    }

    @Override
    public @Nullable ItemBase strippedJungleLog() {
        return get("stripped_jungle_log");
    }

    @Override
    public @Nullable ItemBase strippedJungleWood() {
        return get("stripped_jungle_wood");
    }

    @Override
    public @Nullable ItemBase strippedMangroveLog() {
        return get("stripped_mangrove_log");
    }

    @Override
    public @Nullable ItemBase strippedMangroveWood() {
        return get("stripped_mangrove_wood");
    }

    @Override
    public @Nullable ItemBase strippedOakLog() {
        return get("stripped_oak_log");
    }

    @Override
    public @Nullable ItemBase strippedOakWood() {
        return get("stripped_oak_wood");
    }

    @Override
    public @Nullable ItemBase strippedSpruceLog() {
        return get("stripped_spruce_log");
    }

    @Override
    public @Nullable ItemBase strippedSpruceWood() {
        return get("stripped_spruce_wood");
    }

    @Override
    public @Nullable ItemBase strippedWarpedHyphae() {
        return get("stripped_warped_hyphae");
    }

    @Override
    public @Nullable ItemBase strippedWarpedStem() {
        return get("stripped_warped_stem");
    }

    @Override
    public @Nullable ItemBase structureBlock() {
        return get("structure_block");
    }

    @Override
    public @Nullable ItemBase structureVoid() {
        return get("structure_void");
    }

    @Override
    public @Nullable ItemBase sugar() {
        return get("sugar");
    }

    @Override
    public @Nullable ItemBase sugarCane() {
        return get("sugar_cane");
    }

    @Override
    public @Nullable ItemBase sunflower() {
        return get("sunflower");
    }

    @Override
    public @Nullable ItemBase suspiciousGravel() {
        return get("suspicious_gravel");
    }

    @Override
    public @Nullable ItemBase suspiciousSand() {
        return get("suspicious_sand");
    }

    @Override
    public @Nullable ItemBase suspiciousStew() {
        return get("suspicious_stew");
    }

    @Override
    public @Nullable ItemBase sweetBerries() {
        return get("sweet_berries");
    }

    @Override
    public @Nullable ItemBase tadpoleBucket() {
        return get("tadpole_bucket");
    }

    @Override
    public @Nullable ItemBase tadpoleSpawnEgg() {
        return get("tadpole_spawn_egg");
    }

    @Override
    public @Nullable ItemBase tallGrass() {
        return get("tall_grass");
    }

    @Override
    public @Nullable ItemBase target() {
        return get("target");
    }

    @Override
    public @Nullable ItemBase terracotta() {
        return get("terracotta");
    }

    @Override
    public @Nullable ItemBase tideArmorTrimSmithingTemplate() {
        return get("tide_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase tintedGlass() {
        return get("tinted_glass");
    }

    @Override
    public @Nullable ItemBase tippedArrow() {
        return get("tipped_arrow");
    }

    @Override
    public @Nullable ItemBase tnt() {
        return get("tnt");
    }

    @Override
    public @Nullable ItemBase tntMinecart() {
        return get("tnt_minecart");
    }

    @Override
    public @Nullable ItemBase torch() {
        return get("torch");
    }

    @Override
    public @Nullable ItemBase torchflower() {
        return get("torchflower");
    }

    @Override
    public @Nullable ItemBase torchflowerSeeds() {
        return get("torchflower_seeds");
    }

    @Override
    public @Nullable ItemBase totemOfUndying() {
        return get("totem_of_undying");
    }

    @Override
    public @Nullable ItemBase traderLlamaSpawnEgg() {
        return get("trader_llama_spawn_egg");
    }

    @Override
    public @Nullable ItemBase trappedChest() {
        return get("trapped_chest");
    }

    @Override
    public @Nullable ItemBase trialKey() {
        return get("trial_key");
    }

    @Override
    public @Nullable ItemBase trialSpawner() {
        return get("trial_spawner");
    }

    @Override
    public @Nullable ItemBase trident() {
        return get("trident");
    }

    @Override
    public @Nullable ItemBase tripwireHook() {
        return get("tripwire_hook");
    }

    @Override
    public @Nullable ItemBase tropicalFish() {
        return get("tropical_fish");
    }

    @Override
    public @Nullable ItemBase tropicalFishBucket() {
        return get("tropical_fish_bucket");
    }

    @Override
    public @Nullable ItemBase tropicalFishSpawnEgg() {
        return get("tropical_fish_spawn_egg");
    }

    @Override
    public @Nullable ItemBase tubeCoral() {
        return get("tube_coral");
    }

    @Override
    public @Nullable ItemBase tubeCoralBlock() {
        return get("tube_coral_block");
    }

    @Override
    public @Nullable ItemBase tubeCoralFan() {
        return get("tube_coral_fan");
    }

    @Override
    public @Nullable ItemBase tuff() {
        return get("tuff");
    }

    @Override
    public @Nullable ItemBase tuffBrickSlab() {
        return get("tuff_brick_slab");
    }

    @Override
    public @Nullable ItemBase tuffBrickStairs() {
        return get("tuff_brick_stairs");
    }

    @Override
    public @Nullable ItemBase tuffBrickWall() {
        return get("tuff_brick_wall");
    }

    @Override
    public @Nullable ItemBase tuffBricks() {
        return get("tuff_bricks");
    }

    @Override
    public @Nullable ItemBase tuffSlab() {
        return get("tuff_slab");
    }

    @Override
    public @Nullable ItemBase tuffStairs() {
        return get("tuff_stairs");
    }

    @Override
    public @Nullable ItemBase tuffWall() {
        return get("tuff_wall");
    }

    @Override
    public @Nullable ItemBase turtleEgg() {
        return get("turtle_egg");
    }

    @Override
    public @Nullable ItemBase turtleHelmet() {
        return get("turtle_helmet");
    }

    @Override
    public @Nullable ItemBase turtleScute() {
        return get("turtle_scute");
    }

    @Override
    public @Nullable ItemBase turtleSpawnEgg() {
        return get("turtle_spawn_egg");
    }

    @Override
    public @Nullable ItemBase twistingVines() {
        return get("twisting_vines");
    }

    @Override
    public @Nullable ItemBase vault() {
        return get("vault");
    }

    @Override
    public @Nullable ItemBase verdantFroglight() {
        return get("verdant_froglight");
    }

    @Override
    public @Nullable ItemBase vexArmorTrimSmithingTemplate() {
        return get("vex_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase vexSpawnEgg() {
        return get("vex_spawn_egg");
    }

    @Override
    public @Nullable ItemBase villagerSpawnEgg() {
        return get("villager_spawn_egg");
    }

    @Override
    public @Nullable ItemBase vindicatorSpawnEgg() {
        return get("vindicator_spawn_egg");
    }

    @Override
    public @Nullable ItemBase vine() {
        return get("vine");
    }

    @Override
    public @Nullable ItemBase wanderingTraderSpawnEgg() {
        return get("wandering_trader_spawn_egg");
    }

    @Override
    public @Nullable ItemBase wardArmorTrimSmithingTemplate() {
        return get("ward_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase wardenSpawnEgg() {
        return get("warden_spawn_egg");
    }

    @Override
    public @Nullable ItemBase warpedButton() {
        return get("warped_button");
    }

    @Override
    public @Nullable ItemBase warpedDoor() {
        return get("warped_door");
    }

    @Override
    public @Nullable ItemBase warpedFence() {
        return get("warped_fence");
    }

    @Override
    public @Nullable ItemBase warpedFenceGate() {
        return get("warped_fence_gate");
    }

    @Override
    public @Nullable ItemBase warpedFungus() {
        return get("warped_fungus");
    }

    @Override
    public @Nullable ItemBase warpedFungusOnAStick() {
        return get("warped_fungus_on_a_stick");
    }

    @Override
    public @Nullable ItemBase warpedHangingSign() {
        return get("warped_hanging_sign");
    }

    @Override
    public @Nullable ItemBase warpedHyphae() {
        return get("warped_hyphae");
    }

    @Override
    public @Nullable ItemBase warpedNylium() {
        return get("warped_nylium");
    }

    @Override
    public @Nullable ItemBase warpedPlanks() {
        return get("warped_planks");
    }

    @Override
    public @Nullable ItemBase warpedPressurePlate() {
        return get("warped_pressure_plate");
    }

    @Override
    public @Nullable ItemBase warpedRoots() {
        return get("warped_roots");
    }

    @Override
    public @Nullable ItemBase warpedSign() {
        return get("warped_sign");
    }

    @Override
    public @Nullable ItemBase warpedSlab() {
        return get("warped_slab");
    }

    @Override
    public @Nullable ItemBase warpedStairs() {
        return get("warped_stairs");
    }

    @Override
    public @Nullable ItemBase warpedStem() {
        return get("warped_stem");
    }

    @Override
    public @Nullable ItemBase warpedTrapdoor() {
        return get("warped_trapdoor");
    }

    @Override
    public @Nullable ItemBase warpedWartBlock() {
        return get("warped_wart_block");
    }

    @Override
    public @Nullable ItemBase waterBucket() {
        return get("water_bucket");
    }

    @Override
    public @Nullable ItemBase waxedChiseledCopper() {
        return get("waxed_chiseled_copper");
    }

    @Override
    public @Nullable ItemBase waxedCopperBlock() {
        return get("waxed_copper_block");
    }

    @Override
    public @Nullable ItemBase waxedCopperBulb() {
        return get("waxed_copper_bulb");
    }

    @Override
    public @Nullable ItemBase waxedCopperDoor() {
        return get("waxed_copper_door");
    }

    @Override
    public @Nullable ItemBase waxedCopperGrate() {
        return get("waxed_copper_grate");
    }

    @Override
    public @Nullable ItemBase waxedCopperTrapdoor() {
        return get("waxed_copper_trapdoor");
    }

    @Override
    public @Nullable ItemBase waxedCutCopper() {
        return get("waxed_cut_copper");
    }

    @Override
    public @Nullable ItemBase waxedCutCopperSlab() {
        return get("waxed_cut_copper_slab");
    }

    @Override
    public @Nullable ItemBase waxedCutCopperStairs() {
        return get("waxed_cut_copper_stairs");
    }

    @Override
    public @Nullable ItemBase waxedExposedChiseledCopper() {
        return get("waxed_exposed_chiseled_copper");
    }

    @Override
    public @Nullable ItemBase waxedExposedCopper() {
        return get("waxed_exposed_copper");
    }

    @Override
    public @Nullable ItemBase waxedExposedCopperBulb() {
        return get("waxed_exposed_copper_bulb");
    }

    @Override
    public @Nullable ItemBase waxedExposedCopperDoor() {
        return get("waxed_exposed_copper_door");
    }

    @Override
    public @Nullable ItemBase waxedExposedCopperGrate() {
        return get("waxed_exposed_copper_grate");
    }

    @Override
    public @Nullable ItemBase waxedExposedCopperTrapdoor() {
        return get("waxed_exposed_copper_trapdoor");
    }

    @Override
    public @Nullable ItemBase waxedExposedCutCopper() {
        return get("waxed_exposed_cut_copper");
    }

    @Override
    public @Nullable ItemBase waxedExposedCutCopperSlab() {
        return get("waxed_exposed_cut_copper_slab");
    }

    @Override
    public @Nullable ItemBase waxedExposedCutCopperStairs() {
        return get("waxed_exposed_cut_copper_stairs");
    }

    @Override
    public @Nullable ItemBase waxedOxidizedChiseledCopper() {
        return get("waxed_oxidized_chiseled_copper");
    }

    @Override
    public @Nullable ItemBase waxedOxidizedCopper() {
        return get("waxed_oxidized_copper");
    }

    @Override
    public @Nullable ItemBase waxedOxidizedCopperBulb() {
        return get("waxed_oxidized_copper_bulb");
    }

    @Override
    public @Nullable ItemBase waxedOxidizedCopperDoor() {
        return get("waxed_oxidized_copper_door");
    }

    @Override
    public @Nullable ItemBase waxedOxidizedCopperGrate() {
        return get("waxed_oxidized_copper_grate");
    }

    @Override
    public @Nullable ItemBase waxedOxidizedCopperTrapdoor() {
        return get("waxed_oxidized_copper_trapdoor");
    }

    @Override
    public @Nullable ItemBase waxedOxidizedCutCopper() {
        return get("waxed_oxidized_cut_copper");
    }

    @Override
    public @Nullable ItemBase waxedOxidizedCutCopperSlab() {
        return get("waxed_oxidized_cut_copper_slab");
    }

    @Override
    public @Nullable ItemBase waxedOxidizedCutCopperStairs() {
        return get("waxed_oxidized_cut_copper_stairs");
    }

    @Override
    public @Nullable ItemBase waxedWeatheredChiseledCopper() {
        return get("waxed_weathered_chiseled_copper");
    }

    @Override
    public @Nullable ItemBase waxedWeatheredCopper() {
        return get("waxed_weathered_copper");
    }

    @Override
    public @Nullable ItemBase waxedWeatheredCopperBulb() {
        return get("waxed_weathered_copper_bulb");
    }

    @Override
    public @Nullable ItemBase waxedWeatheredCopperDoor() {
        return get("waxed_weathered_copper_door");
    }

    @Override
    public @Nullable ItemBase waxedWeatheredCopperGrate() {
        return get("waxed_weathered_copper_grate");
    }

    @Override
    public @Nullable ItemBase waxedWeatheredCopperTrapdoor() {
        return get("waxed_weathered_copper_trapdoor");
    }

    @Override
    public @Nullable ItemBase waxedWeatheredCutCopper() {
        return get("waxed_weathered_cut_copper");
    }

    @Override
    public @Nullable ItemBase waxedWeatheredCutCopperSlab() {
        return get("waxed_weathered_cut_copper_slab");
    }

    @Override
    public @Nullable ItemBase waxedWeatheredCutCopperStairs() {
        return get("waxed_weathered_cut_copper_stairs");
    }

    @Override
    public @Nullable ItemBase wayfinderArmorTrimSmithingTemplate() {
        return get("wayfinder_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase weatheredChiseledCopper() {
        return get("weathered_chiseled_copper");
    }

    @Override
    public @Nullable ItemBase weatheredCopper() {
        return get("weathered_copper");
    }

    @Override
    public @Nullable ItemBase weatheredCopperBulb() {
        return get("weathered_copper_bulb");
    }

    @Override
    public @Nullable ItemBase weatheredCopperDoor() {
        return get("weathered_copper_door");
    }

    @Override
    public @Nullable ItemBase weatheredCopperGrate() {
        return get("weathered_copper_grate");
    }

    @Override
    public @Nullable ItemBase weatheredCopperTrapdoor() {
        return get("weathered_copper_trapdoor");
    }

    @Override
    public @Nullable ItemBase weatheredCutCopper() {
        return get("weathered_cut_copper");
    }

    @Override
    public @Nullable ItemBase weatheredCutCopperSlab() {
        return get("weathered_cut_copper_slab");
    }

    @Override
    public @Nullable ItemBase weatheredCutCopperStairs() {
        return get("weathered_cut_copper_stairs");
    }

    @Override
    public @Nullable ItemBase weepingVines() {
        return get("weeping_vines");
    }

    @Override
    public @Nullable ItemBase wetSponge() {
        return get("wet_sponge");
    }

    @Override
    public @Nullable ItemBase wheat() {
        return get("wheat");
    }

    @Override
    public @Nullable ItemBase wheatSeeds() {
        return get("wheat_seeds");
    }

    @Override
    public @Nullable ItemBase whiteBanner() {
        return get("white_banner");
    }

    @Override
    public @Nullable ItemBase whiteBed() {
        return get("white_bed");
    }

    @Override
    public @Nullable ItemBase whiteCandle() {
        return get("white_candle");
    }

    @Override
    public @Nullable ItemBase whiteCarpet() {
        return get("white_carpet");
    }

    @Override
    public @Nullable ItemBase whiteConcrete() {
        return get("white_concrete");
    }

    @Override
    public @Nullable ItemBase whiteConcretePowder() {
        return get("white_concrete_powder");
    }

    @Override
    public @Nullable ItemBase whiteDye() {
        return get("white_dye");
    }

    @Override
    public @Nullable ItemBase whiteGlazedTerracotta() {
        return get("white_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase whiteShulkerBox() {
        return get("white_shulker_box");
    }

    @Override
    public @Nullable ItemBase whiteStainedGlass() {
        return get("white_stained_glass");
    }

    @Override
    public @Nullable ItemBase whiteStainedGlassPane() {
        return get("white_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase whiteTerracotta() {
        return get("white_terracotta");
    }

    @Override
    public @Nullable ItemBase whiteTulip() {
        return get("white_tulip");
    }

    @Override
    public @Nullable ItemBase whiteWool() {
        return get("white_wool");
    }

    @Override
    public @Nullable ItemBase wildArmorTrimSmithingTemplate() {
        return get("wild_armor_trim_smithing_template");
    }

    @Override
    public @Nullable ItemBase windCharge() {
        return get("wind_charge");
    }

    @Override
    public @Nullable ItemBase witchSpawnEgg() {
        return get("witch_spawn_egg");
    }

    @Override
    public @Nullable ItemBase witherRose() {
        return get("wither_rose");
    }

    @Override
    public @Nullable ItemBase witherSkeletonSkull() {
        return get("wither_skeleton_skull");
    }

    @Override
    public @Nullable ItemBase witherSkeletonSpawnEgg() {
        return get("wither_skeleton_spawn_egg");
    }

    @Override
    public @Nullable ItemBase witherSpawnEgg() {
        return get("wither_spawn_egg");
    }

    @Override
    public @Nullable ItemBase wolfArmor() {
        return get("wolf_armor");
    }

    @Override
    public @Nullable ItemBase wolfSpawnEgg() {
        return get("wolf_spawn_egg");
    }

    @Override
    public @Nullable ItemBase woodenAxe() {
        return get("wooden_axe");
    }

    @Override
    public @Nullable ItemBase woodenHoe() {
        return get("wooden_hoe");
    }

    @Override
    public @Nullable ItemBase woodenPickaxe() {
        return get("wooden_pickaxe");
    }

    @Override
    public @Nullable ItemBase woodenShovel() {
        return get("wooden_shovel");
    }

    @Override
    public @Nullable ItemBase woodenSword() {
        return get("wooden_sword");
    }

    @Override
    public @Nullable ItemBase writableBook() {
        return get("writable_book");
    }

    @Override
    public @Nullable ItemBase writtenBook() {
        return get("written_book");
    }

    @Override
    public @Nullable ItemBase yellowBanner() {
        return get("yellow_banner");
    }

    @Override
    public @Nullable ItemBase yellowBed() {
        return get("yellow_bed");
    }

    @Override
    public @Nullable ItemBase yellowCandle() {
        return get("yellow_candle");
    }

    @Override
    public @Nullable ItemBase yellowCarpet() {
        return get("yellow_carpet");
    }

    @Override
    public @Nullable ItemBase yellowConcrete() {
        return get("yellow_concrete");
    }

    @Override
    public @Nullable ItemBase yellowConcretePowder() {
        return get("yellow_concrete_powder");
    }

    @Override
    public @Nullable ItemBase yellowDye() {
        return get("yellow_dye");
    }

    @Override
    public @Nullable ItemBase yellowGlazedTerracotta() {
        return get("yellow_glazed_terracotta");
    }

    @Override
    public @Nullable ItemBase yellowShulkerBox() {
        return get("yellow_shulker_box");
    }

    @Override
    public @Nullable ItemBase yellowStainedGlass() {
        return get("yellow_stained_glass");
    }

    @Override
    public @Nullable ItemBase yellowStainedGlassPane() {
        return get("yellow_stained_glass_pane");
    }

    @Override
    public @Nullable ItemBase yellowTerracotta() {
        return get("yellow_terracotta");
    }

    @Override
    public @Nullable ItemBase yellowWool() {
        return get("yellow_wool");
    }

    @Override
    public @Nullable ItemBase zoglinSpawnEgg() {
        return get("zoglin_spawn_egg");
    }

    @Override
    public @Nullable ItemBase zombieHead() {
        return get("zombie_head");
    }

    @Override
    public @Nullable ItemBase zombieHorseSpawnEgg() {
        return get("zombie_horse_spawn_egg");
    }

    @Override
    public @Nullable ItemBase zombieSpawnEgg() {
        return get("zombie_spawn_egg");
    }

    @Override
    public @Nullable ItemBase zombieVillagerSpawnEgg() {
        return get("zombie_villager_spawn_egg");
    }

    @Override
    public @Nullable ItemBase zombifiedPiglinSpawnEgg() {
        return get("zombified_piglin_spawn_egg");
    }

    private @Nullable ItemBase get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", id));
    }

}
