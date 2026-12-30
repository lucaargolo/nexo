package dev.lucaargolo.nexo.platform.minecraft.feature.item;

import dev.lucaargolo.nexo.NexoMinecraft;
import dev.lucaargolo.nexo.api.feature.Feature;
import dev.lucaargolo.nexo.api.feature.item.ItemBase;
import dev.lucaargolo.nexo.api.platform.minecraft.feature.item.MinecraftItems;
import dev.lucaargolo.nexo.api.util.Location;
import org.jetbrains.annotations.NotNull;

public final class MinecraftItemsImpl implements MinecraftItems {

    private final @NotNull NexoMinecraft nexo;

    public MinecraftItemsImpl(@NotNull NexoMinecraft nexo) {
        this.nexo = nexo;
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaBoat() {
        return get("acacia_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaButton() {
        return get("acacia_button");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaChestBoat() {
        return get("acacia_chest_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaDoor() {
        return get("acacia_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaFence() {
        return get("acacia_fence");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaFenceGate() {
        return get("acacia_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaHangingSign() {
        return get("acacia_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaLeaves() {
        return get("acacia_leaves");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaLog() {
        return get("acacia_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaPlanks() {
        return get("acacia_planks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaPressurePlate() {
        return get("acacia_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaSapling() {
        return get("acacia_sapling");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaSign() {
        return get("acacia_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaSlab() {
        return get("acacia_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaStairs() {
        return get("acacia_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaTrapdoor() {
        return get("acacia_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> acaciaWood() {
        return get("acacia_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> activatorRail() {
        return get("activator_rail");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> air() {
        return get("air");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> allaySpawnEgg() {
        return get("allay_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> allium() {
        return get("allium");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> amethystBlock() {
        return get("amethyst_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> amethystCluster() {
        return get("amethyst_cluster");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> amethystShard() {
        return get("amethyst_shard");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ancientDebris() {
        return get("ancient_debris");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> andesite() {
        return get("andesite");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> andesiteSlab() {
        return get("andesite_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> andesiteStairs() {
        return get("andesite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> andesiteWall() {
        return get("andesite_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> anglerPotterySherd() {
        return get("angler_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> anvil() {
        return get("anvil");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> apple() {
        return get("apple");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> archerPotterySherd() {
        return get("archer_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> armadilloScute() {
        return get("armadillo_scute");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> armadilloSpawnEgg() {
        return get("armadillo_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> armorStand() {
        return get("armor_stand");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> armsUpPotterySherd() {
        return get("arms_up_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> arrow() {
        return get("arrow");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> axolotlBucket() {
        return get("axolotl_bucket");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> axolotlSpawnEgg() {
        return get("axolotl_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> azalea() {
        return get("azalea");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> azaleaLeaves() {
        return get("azalea_leaves");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> azureBluet() {
        return get("azure_bluet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bakedPotato() {
        return get("baked_potato");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bamboo() {
        return get("bamboo");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooBlock() {
        return get("bamboo_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooButton() {
        return get("bamboo_button");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooChestRaft() {
        return get("bamboo_chest_raft");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooDoor() {
        return get("bamboo_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooFence() {
        return get("bamboo_fence");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooFenceGate() {
        return get("bamboo_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooHangingSign() {
        return get("bamboo_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooMosaic() {
        return get("bamboo_mosaic");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooMosaicSlab() {
        return get("bamboo_mosaic_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooMosaicStairs() {
        return get("bamboo_mosaic_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooPlanks() {
        return get("bamboo_planks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooPressurePlate() {
        return get("bamboo_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooRaft() {
        return get("bamboo_raft");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooSign() {
        return get("bamboo_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooSlab() {
        return get("bamboo_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooStairs() {
        return get("bamboo_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bambooTrapdoor() {
        return get("bamboo_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> barrel() {
        return get("barrel");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> barrier() {
        return get("barrier");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> basalt() {
        return get("basalt");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> batSpawnEgg() {
        return get("bat_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> beacon() {
        return get("beacon");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bedrock() {
        return get("bedrock");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> beeNest() {
        return get("bee_nest");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> beeSpawnEgg() {
        return get("bee_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> beef() {
        return get("beef");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> beehive() {
        return get("beehive");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> beetroot() {
        return get("beetroot");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> beetrootSeeds() {
        return get("beetroot_seeds");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> beetrootSoup() {
        return get("beetroot_soup");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bell() {
        return get("bell");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bigDripleaf() {
        return get("big_dripleaf");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchBoat() {
        return get("birch_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchButton() {
        return get("birch_button");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchChestBoat() {
        return get("birch_chest_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchDoor() {
        return get("birch_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchFence() {
        return get("birch_fence");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchFenceGate() {
        return get("birch_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchHangingSign() {
        return get("birch_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchLeaves() {
        return get("birch_leaves");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchLog() {
        return get("birch_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchPlanks() {
        return get("birch_planks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchPressurePlate() {
        return get("birch_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchSapling() {
        return get("birch_sapling");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchSign() {
        return get("birch_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchSlab() {
        return get("birch_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchStairs() {
        return get("birch_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchTrapdoor() {
        return get("birch_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> birchWood() {
        return get("birch_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackBanner() {
        return get("black_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackBed() {
        return get("black_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackCandle() {
        return get("black_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackCarpet() {
        return get("black_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackConcrete() {
        return get("black_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackConcretePowder() {
        return get("black_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackDye() {
        return get("black_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackGlazedTerracotta() {
        return get("black_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackShulkerBox() {
        return get("black_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackStainedGlass() {
        return get("black_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackStainedGlassPane() {
        return get("black_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackTerracotta() {
        return get("black_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackWool() {
        return get("black_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackstone() {
        return get("blackstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackstoneSlab() {
        return get("blackstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackstoneStairs() {
        return get("blackstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blackstoneWall() {
        return get("blackstone_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bladePotterySherd() {
        return get("blade_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blastFurnace() {
        return get("blast_furnace");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blazePowder() {
        return get("blaze_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blazeRod() {
        return get("blaze_rod");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blazeSpawnEgg() {
        return get("blaze_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueBanner() {
        return get("blue_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueBed() {
        return get("blue_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueCandle() {
        return get("blue_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueCarpet() {
        return get("blue_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueConcrete() {
        return get("blue_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueConcretePowder() {
        return get("blue_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueDye() {
        return get("blue_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueGlazedTerracotta() {
        return get("blue_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueIce() {
        return get("blue_ice");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueOrchid() {
        return get("blue_orchid");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueShulkerBox() {
        return get("blue_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueStainedGlass() {
        return get("blue_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueStainedGlassPane() {
        return get("blue_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueTerracotta() {
        return get("blue_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> blueWool() {
        return get("blue_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> boggedSpawnEgg() {
        return get("bogged_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> boltArmorTrimSmithingTemplate() {
        return get("bolt_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bone() {
        return get("bone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> boneBlock() {
        return get("bone_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> boneMeal() {
        return get("bone_meal");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> book() {
        return get("book");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bookshelf() {
        return get("bookshelf");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bow() {
        return get("bow");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bowl() {
        return get("bowl");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brainCoral() {
        return get("brain_coral");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brainCoralBlock() {
        return get("brain_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brainCoralFan() {
        return get("brain_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bread() {
        return get("bread");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> breezeRod() {
        return get("breeze_rod");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> breezeSpawnEgg() {
        return get("breeze_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brewerPotterySherd() {
        return get("brewer_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brewingStand() {
        return get("brewing_stand");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brick() {
        return get("brick");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brickSlab() {
        return get("brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brickStairs() {
        return get("brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brickWall() {
        return get("brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bricks() {
        return get("bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownBanner() {
        return get("brown_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownBed() {
        return get("brown_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownCandle() {
        return get("brown_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownCarpet() {
        return get("brown_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownConcrete() {
        return get("brown_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownConcretePowder() {
        return get("brown_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownDye() {
        return get("brown_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownGlazedTerracotta() {
        return get("brown_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownMushroom() {
        return get("brown_mushroom");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownMushroomBlock() {
        return get("brown_mushroom_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownShulkerBox() {
        return get("brown_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownStainedGlass() {
        return get("brown_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownStainedGlassPane() {
        return get("brown_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownTerracotta() {
        return get("brown_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brownWool() {
        return get("brown_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> brush() {
        return get("brush");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bubbleCoral() {
        return get("bubble_coral");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bubbleCoralBlock() {
        return get("bubble_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bubbleCoralFan() {
        return get("bubble_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bucket() {
        return get("bucket");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> buddingAmethyst() {
        return get("budding_amethyst");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> bundle() {
        return get("bundle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> burnPotterySherd() {
        return get("burn_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cactus() {
        return get("cactus");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cake() {
        return get("cake");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> calcite() {
        return get("calcite");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> calibratedSculkSensor() {
        return get("calibrated_sculk_sensor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> camelSpawnEgg() {
        return get("camel_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> campfire() {
        return get("campfire");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> candle() {
        return get("candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> carrot() {
        return get("carrot");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> carrotOnAStick() {
        return get("carrot_on_a_stick");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cartographyTable() {
        return get("cartography_table");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> carvedPumpkin() {
        return get("carved_pumpkin");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> catSpawnEgg() {
        return get("cat_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cauldron() {
        return get("cauldron");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> caveSpiderSpawnEgg() {
        return get("cave_spider_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chainCommandBlock() {
        return get("chain_command_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chainmailBoots() {
        return get("chainmail_boots");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chainmailChestplate() {
        return get("chainmail_chestplate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chainmailHelmet() {
        return get("chainmail_helmet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chainmailLeggings() {
        return get("chainmail_leggings");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> charcoal() {
        return get("charcoal");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryBoat() {
        return get("cherry_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryButton() {
        return get("cherry_button");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryChestBoat() {
        return get("cherry_chest_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryDoor() {
        return get("cherry_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryFence() {
        return get("cherry_fence");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryFenceGate() {
        return get("cherry_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryHangingSign() {
        return get("cherry_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryLeaves() {
        return get("cherry_leaves");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryLog() {
        return get("cherry_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryPlanks() {
        return get("cherry_planks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryPressurePlate() {
        return get("cherry_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherrySapling() {
        return get("cherry_sapling");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherrySign() {
        return get("cherry_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherrySlab() {
        return get("cherry_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryStairs() {
        return get("cherry_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryTrapdoor() {
        return get("cherry_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cherryWood() {
        return get("cherry_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chest() {
        return get("chest");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chestMinecart() {
        return get("chest_minecart");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chicken() {
        return get("chicken");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chickenSpawnEgg() {
        return get("chicken_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chippedAnvil() {
        return get("chipped_anvil");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chiseledBookshelf() {
        return get("chiseled_bookshelf");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chiseledCopper() {
        return get("chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chiseledDeepslate() {
        return get("chiseled_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chiseledNetherBricks() {
        return get("chiseled_nether_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chiseledPolishedBlackstone() {
        return get("chiseled_polished_blackstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chiseledQuartzBlock() {
        return get("chiseled_quartz_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chiseledRedSandstone() {
        return get("chiseled_red_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chiseledSandstone() {
        return get("chiseled_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chiseledStoneBricks() {
        return get("chiseled_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chiseledTuff() {
        return get("chiseled_tuff");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chiseledTuffBricks() {
        return get("chiseled_tuff_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chorusFlower() {
        return get("chorus_flower");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chorusFruit() {
        return get("chorus_fruit");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> chorusPlant() {
        return get("chorus_plant");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> clay() {
        return get("clay");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> clayBall() {
        return get("clay_ball");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> clock() {
        return get("clock");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> coal() {
        return get("coal");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> coalBlock() {
        return get("coal_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> coalOre() {
        return get("coal_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> coarseDirt() {
        return get("coarse_dirt");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> coastArmorTrimSmithingTemplate() {
        return get("coast_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cobbledDeepslate() {
        return get("cobbled_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cobbledDeepslateSlab() {
        return get("cobbled_deepslate_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cobbledDeepslateStairs() {
        return get("cobbled_deepslate_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cobbledDeepslateWall() {
        return get("cobbled_deepslate_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cobblestone() {
        return get("cobblestone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cobblestoneSlab() {
        return get("cobblestone_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cobblestoneStairs() {
        return get("cobblestone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cobblestoneWall() {
        return get("cobblestone_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cobweb() {
        return get("cobweb");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cocoaBeans() {
        return get("cocoa_beans");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cod() {
        return get("cod");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> codBucket() {
        return get("cod_bucket");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> codSpawnEgg() {
        return get("cod_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> commandBlock() {
        return get("command_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> commandBlockMinecart() {
        return get("command_block_minecart");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> comparator() {
        return get("comparator");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> compass() {
        return get("compass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> composter() {
        return get("composter");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> conduit() {
        return get("conduit");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cookedBeef() {
        return get("cooked_beef");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cookedChicken() {
        return get("cooked_chicken");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cookedCod() {
        return get("cooked_cod");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cookedMutton() {
        return get("cooked_mutton");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cookedPorkchop() {
        return get("cooked_porkchop");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cookedRabbit() {
        return get("cooked_rabbit");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cookedSalmon() {
        return get("cooked_salmon");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cookie() {
        return get("cookie");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> copperBlock() {
        return get("copper_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> copperBulb() {
        return get("copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> copperDoor() {
        return get("copper_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> copperGrate() {
        return get("copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> copperIngot() {
        return get("copper_ingot");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> copperOre() {
        return get("copper_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> copperTrapdoor() {
        return get("copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cornflower() {
        return get("cornflower");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cowSpawnEgg() {
        return get("cow_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crackedDeepslateBricks() {
        return get("cracked_deepslate_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crackedDeepslateTiles() {
        return get("cracked_deepslate_tiles");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crackedNetherBricks() {
        return get("cracked_nether_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crackedPolishedBlackstoneBricks() {
        return get("cracked_polished_blackstone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crackedStoneBricks() {
        return get("cracked_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crafter() {
        return get("crafter");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> craftingTable() {
        return get("crafting_table");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> creeperBannerPattern() {
        return get("creeper_banner_pattern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> creeperHead() {
        return get("creeper_head");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> creeperSpawnEgg() {
        return get("creeper_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonButton() {
        return get("crimson_button");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonDoor() {
        return get("crimson_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonFence() {
        return get("crimson_fence");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonFenceGate() {
        return get("crimson_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonFungus() {
        return get("crimson_fungus");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonHangingSign() {
        return get("crimson_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonHyphae() {
        return get("crimson_hyphae");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonNylium() {
        return get("crimson_nylium");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonPlanks() {
        return get("crimson_planks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonPressurePlate() {
        return get("crimson_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonRoots() {
        return get("crimson_roots");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonSign() {
        return get("crimson_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonSlab() {
        return get("crimson_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonStairs() {
        return get("crimson_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonStem() {
        return get("crimson_stem");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crimsonTrapdoor() {
        return get("crimson_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> crossbow() {
        return get("crossbow");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cryingObsidian() {
        return get("crying_obsidian");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cutCopper() {
        return get("cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cutCopperSlab() {
        return get("cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cutCopperStairs() {
        return get("cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cutRedSandstone() {
        return get("cut_red_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cutRedSandstoneSlab() {
        return get("cut_red_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cutSandstone() {
        return get("cut_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cutSandstoneSlab() {
        return get("cut_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cyanBanner() {
        return get("cyan_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cyanBed() {
        return get("cyan_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cyanCandle() {
        return get("cyan_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cyanCarpet() {
        return get("cyan_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cyanConcrete() {
        return get("cyan_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cyanConcretePowder() {
        return get("cyan_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cyanDye() {
        return get("cyan_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cyanGlazedTerracotta() {
        return get("cyan_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cyanShulkerBox() {
        return get("cyan_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cyanStainedGlass() {
        return get("cyan_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cyanStainedGlassPane() {
        return get("cyan_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cyanTerracotta() {
        return get("cyan_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> cyanWool() {
        return get("cyan_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> damagedAnvil() {
        return get("damaged_anvil");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dandelion() {
        return get("dandelion");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dangerPotterySherd() {
        return get("danger_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakBoat() {
        return get("dark_oak_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakButton() {
        return get("dark_oak_button");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakChestBoat() {
        return get("dark_oak_chest_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakDoor() {
        return get("dark_oak_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakFence() {
        return get("dark_oak_fence");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakFenceGate() {
        return get("dark_oak_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakHangingSign() {
        return get("dark_oak_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakLeaves() {
        return get("dark_oak_leaves");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakLog() {
        return get("dark_oak_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakPlanks() {
        return get("dark_oak_planks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakPressurePlate() {
        return get("dark_oak_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakSapling() {
        return get("dark_oak_sapling");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakSign() {
        return get("dark_oak_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakSlab() {
        return get("dark_oak_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakStairs() {
        return get("dark_oak_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakTrapdoor() {
        return get("dark_oak_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkOakWood() {
        return get("dark_oak_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkPrismarine() {
        return get("dark_prismarine");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkPrismarineSlab() {
        return get("dark_prismarine_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> darkPrismarineStairs() {
        return get("dark_prismarine_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> daylightDetector() {
        return get("daylight_detector");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadBrainCoral() {
        return get("dead_brain_coral");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadBrainCoralBlock() {
        return get("dead_brain_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadBrainCoralFan() {
        return get("dead_brain_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadBubbleCoral() {
        return get("dead_bubble_coral");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadBubbleCoralBlock() {
        return get("dead_bubble_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadBubbleCoralFan() {
        return get("dead_bubble_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadBush() {
        return get("dead_bush");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadFireCoral() {
        return get("dead_fire_coral");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadFireCoralBlock() {
        return get("dead_fire_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadFireCoralFan() {
        return get("dead_fire_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadHornCoral() {
        return get("dead_horn_coral");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadHornCoralBlock() {
        return get("dead_horn_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadHornCoralFan() {
        return get("dead_horn_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadTubeCoral() {
        return get("dead_tube_coral");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadTubeCoralBlock() {
        return get("dead_tube_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deadTubeCoralFan() {
        return get("dead_tube_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> debugStick() {
        return get("debug_stick");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> decoratedPot() {
        return get("decorated_pot");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslate() {
        return get("deepslate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateBrickSlab() {
        return get("deepslate_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateBrickStairs() {
        return get("deepslate_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateBrickWall() {
        return get("deepslate_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateBricks() {
        return get("deepslate_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateCoalOre() {
        return get("deepslate_coal_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateCopperOre() {
        return get("deepslate_copper_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateDiamondOre() {
        return get("deepslate_diamond_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateEmeraldOre() {
        return get("deepslate_emerald_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateGoldOre() {
        return get("deepslate_gold_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateIronOre() {
        return get("deepslate_iron_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateLapisOre() {
        return get("deepslate_lapis_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateRedstoneOre() {
        return get("deepslate_redstone_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateTileSlab() {
        return get("deepslate_tile_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateTileStairs() {
        return get("deepslate_tile_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateTileWall() {
        return get("deepslate_tile_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> deepslateTiles() {
        return get("deepslate_tiles");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> detectorRail() {
        return get("detector_rail");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diamond() {
        return get("diamond");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diamondAxe() {
        return get("diamond_axe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diamondBlock() {
        return get("diamond_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diamondBoots() {
        return get("diamond_boots");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diamondChestplate() {
        return get("diamond_chestplate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diamondHelmet() {
        return get("diamond_helmet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diamondHoe() {
        return get("diamond_hoe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diamondHorseArmor() {
        return get("diamond_horse_armor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diamondLeggings() {
        return get("diamond_leggings");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diamondOre() {
        return get("diamond_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diamondPickaxe() {
        return get("diamond_pickaxe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diamondShovel() {
        return get("diamond_shovel");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diamondSword() {
        return get("diamond_sword");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> diorite() {
        return get("diorite");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dioriteSlab() {
        return get("diorite_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dioriteStairs() {
        return get("diorite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dioriteWall() {
        return get("diorite_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dirt() {
        return get("dirt");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dirtPath() {
        return get("dirt_path");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> discFragment5() {
        return get("disc_fragment_5");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dispenser() {
        return get("dispenser");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dolphinSpawnEgg() {
        return get("dolphin_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> donkeySpawnEgg() {
        return get("donkey_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dragonBreath() {
        return get("dragon_breath");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dragonEgg() {
        return get("dragon_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dragonHead() {
        return get("dragon_head");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> driedKelp() {
        return get("dried_kelp");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> driedKelpBlock() {
        return get("dried_kelp_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dripstoneBlock() {
        return get("dripstone_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> dropper() {
        return get("dropper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> drownedSpawnEgg() {
        return get("drowned_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> duneArmorTrimSmithingTemplate() {
        return get("dune_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> echoShard() {
        return get("echo_shard");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> egg() {
        return get("egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> elderGuardianSpawnEgg() {
        return get("elder_guardian_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> elytra() {
        return get("elytra");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> emerald() {
        return get("emerald");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> emeraldBlock() {
        return get("emerald_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> emeraldOre() {
        return get("emerald_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> enchantedBook() {
        return get("enchanted_book");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> enchantedGoldenApple() {
        return get("enchanted_golden_apple");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> enchantingTable() {
        return get("enchanting_table");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> endCrystal() {
        return get("end_crystal");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> endPortalFrame() {
        return get("end_portal_frame");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> endRod() {
        return get("end_rod");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> endStone() {
        return get("end_stone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> endStoneBrickSlab() {
        return get("end_stone_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> endStoneBrickStairs() {
        return get("end_stone_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> endStoneBrickWall() {
        return get("end_stone_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> endStoneBricks() {
        return get("end_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> enderChest() {
        return get("ender_chest");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> enderDragonSpawnEgg() {
        return get("ender_dragon_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> enderEye() {
        return get("ender_eye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> enderPearl() {
        return get("ender_pearl");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> endermanSpawnEgg() {
        return get("enderman_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> endermiteSpawnEgg() {
        return get("endermite_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> evokerSpawnEgg() {
        return get("evoker_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> experienceBottle() {
        return get("experience_bottle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> explorerPotterySherd() {
        return get("explorer_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> exposedChiseledCopper() {
        return get("exposed_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> exposedCopper() {
        return get("exposed_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> exposedCopperBulb() {
        return get("exposed_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> exposedCopperDoor() {
        return get("exposed_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> exposedCopperGrate() {
        return get("exposed_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> exposedCopperTrapdoor() {
        return get("exposed_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> exposedCutCopper() {
        return get("exposed_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> exposedCutCopperSlab() {
        return get("exposed_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> exposedCutCopperStairs() {
        return get("exposed_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> eyeArmorTrimSmithingTemplate() {
        return get("eye_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> farmland() {
        return get("farmland");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> feather() {
        return get("feather");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> fermentedSpiderEye() {
        return get("fermented_spider_eye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> fern() {
        return get("fern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> filledMap() {
        return get("filled_map");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> fireCharge() {
        return get("fire_charge");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> fireCoral() {
        return get("fire_coral");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> fireCoralBlock() {
        return get("fire_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> fireCoralFan() {
        return get("fire_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> fireworkRocket() {
        return get("firework_rocket");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> fireworkStar() {
        return get("firework_star");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> fishingRod() {
        return get("fishing_rod");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> fletchingTable() {
        return get("fletching_table");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> flint() {
        return get("flint");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> flintAndSteel() {
        return get("flint_and_steel");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> flowArmorTrimSmithingTemplate() {
        return get("flow_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> flowBannerPattern() {
        return get("flow_banner_pattern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> flowPotterySherd() {
        return get("flow_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> flowerBannerPattern() {
        return get("flower_banner_pattern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> flowerPot() {
        return get("flower_pot");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> floweringAzalea() {
        return get("flowering_azalea");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> floweringAzaleaLeaves() {
        return get("flowering_azalea_leaves");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> foxSpawnEgg() {
        return get("fox_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> friendPotterySherd() {
        return get("friend_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> frogSpawnEgg() {
        return get("frog_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> frogspawn() {
        return get("frogspawn");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> furnace() {
        return get("furnace");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> furnaceMinecart() {
        return get("furnace_minecart");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ghastSpawnEgg() {
        return get("ghast_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ghastTear() {
        return get("ghast_tear");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> gildedBlackstone() {
        return get("gilded_blackstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> glass() {
        return get("glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> glassBottle() {
        return get("glass_bottle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> glassPane() {
        return get("glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> glisteringMelonSlice() {
        return get("glistering_melon_slice");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> globeBannerPattern() {
        return get("globe_banner_pattern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> glowBerries() {
        return get("glow_berries");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> glowInkSac() {
        return get("glow_ink_sac");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> glowItemFrame() {
        return get("glow_item_frame");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> glowLichen() {
        return get("glow_lichen");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> glowSquidSpawnEgg() {
        return get("glow_squid_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> glowstone() {
        return get("glowstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> glowstoneDust() {
        return get("glowstone_dust");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goatHorn() {
        return get("goat_horn");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goatSpawnEgg() {
        return get("goat_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldBlock() {
        return get("gold_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldIngot() {
        return get("gold_ingot");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldNugget() {
        return get("gold_nugget");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldOre() {
        return get("gold_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldenApple() {
        return get("golden_apple");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldenAxe() {
        return get("golden_axe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldenBoots() {
        return get("golden_boots");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldenCarrot() {
        return get("golden_carrot");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldenChestplate() {
        return get("golden_chestplate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldenHelmet() {
        return get("golden_helmet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldenHoe() {
        return get("golden_hoe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldenHorseArmor() {
        return get("golden_horse_armor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldenLeggings() {
        return get("golden_leggings");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldenPickaxe() {
        return get("golden_pickaxe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldenShovel() {
        return get("golden_shovel");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> goldenSword() {
        return get("golden_sword");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> granite() {
        return get("granite");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> graniteSlab() {
        return get("granite_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> graniteStairs() {
        return get("granite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> graniteWall() {
        return get("granite_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grassBlock() {
        return get("grass_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> gravel() {
        return get("gravel");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grayBanner() {
        return get("gray_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grayBed() {
        return get("gray_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grayCandle() {
        return get("gray_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grayCarpet() {
        return get("gray_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grayConcrete() {
        return get("gray_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grayConcretePowder() {
        return get("gray_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grayDye() {
        return get("gray_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grayGlazedTerracotta() {
        return get("gray_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grayShulkerBox() {
        return get("gray_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grayStainedGlass() {
        return get("gray_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grayStainedGlassPane() {
        return get("gray_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grayTerracotta() {
        return get("gray_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grayWool() {
        return get("gray_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> greenBanner() {
        return get("green_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> greenBed() {
        return get("green_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> greenCandle() {
        return get("green_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> greenCarpet() {
        return get("green_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> greenConcrete() {
        return get("green_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> greenConcretePowder() {
        return get("green_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> greenDye() {
        return get("green_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> greenGlazedTerracotta() {
        return get("green_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> greenShulkerBox() {
        return get("green_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> greenStainedGlass() {
        return get("green_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> greenStainedGlassPane() {
        return get("green_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> greenTerracotta() {
        return get("green_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> greenWool() {
        return get("green_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> grindstone() {
        return get("grindstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> guardianSpawnEgg() {
        return get("guardian_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> gunpowder() {
        return get("gunpowder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> gusterBannerPattern() {
        return get("guster_banner_pattern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> gusterPotterySherd() {
        return get("guster_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> hangingRoots() {
        return get("hanging_roots");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> hayBlock() {
        return get("hay_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> heartOfTheSea() {
        return get("heart_of_the_sea");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> heartPotterySherd() {
        return get("heart_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> heartbreakPotterySherd() {
        return get("heartbreak_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> heavyCore() {
        return get("heavy_core");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> heavyWeightedPressurePlate() {
        return get("heavy_weighted_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> hoglinSpawnEgg() {
        return get("hoglin_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> honeyBlock() {
        return get("honey_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> honeyBottle() {
        return get("honey_bottle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> honeycomb() {
        return get("honeycomb");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> honeycombBlock() {
        return get("honeycomb_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> hopper() {
        return get("hopper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> hopperMinecart() {
        return get("hopper_minecart");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> hornCoral() {
        return get("horn_coral");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> hornCoralBlock() {
        return get("horn_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> hornCoralFan() {
        return get("horn_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> horseSpawnEgg() {
        return get("horse_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> hostArmorTrimSmithingTemplate() {
        return get("host_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> howlPotterySherd() {
        return get("howl_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> huskSpawnEgg() {
        return get("husk_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ice() {
        return get("ice");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> infestedChiseledStoneBricks() {
        return get("infested_chiseled_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> infestedCobblestone() {
        return get("infested_cobblestone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> infestedCrackedStoneBricks() {
        return get("infested_cracked_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> infestedDeepslate() {
        return get("infested_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> infestedMossyStoneBricks() {
        return get("infested_mossy_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> infestedStone() {
        return get("infested_stone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> infestedStoneBricks() {
        return get("infested_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> inkSac() {
        return get("ink_sac");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironAxe() {
        return get("iron_axe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironBars() {
        return get("iron_bars");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironBlock() {
        return get("iron_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironBoots() {
        return get("iron_boots");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironChain() {
        return get("chain");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironChestplate() {
        return get("iron_chestplate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironDoor() {
        return get("iron_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironGolemSpawnEgg() {
        return get("iron_golem_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironHelmet() {
        return get("iron_helmet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironHoe() {
        return get("iron_hoe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironHorseArmor() {
        return get("iron_horse_armor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironIngot() {
        return get("iron_ingot");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironLeggings() {
        return get("iron_leggings");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironNugget() {
        return get("iron_nugget");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironOre() {
        return get("iron_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironPickaxe() {
        return get("iron_pickaxe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironShovel() {
        return get("iron_shovel");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironSword() {
        return get("iron_sword");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ironTrapdoor() {
        return get("iron_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> itemFrame() {
        return get("item_frame");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jackOLantern() {
        return get("jack_o_lantern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jigsaw() {
        return get("jigsaw");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jukebox() {
        return get("jukebox");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleBoat() {
        return get("jungle_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleButton() {
        return get("jungle_button");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleChestBoat() {
        return get("jungle_chest_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleDoor() {
        return get("jungle_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleFence() {
        return get("jungle_fence");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleFenceGate() {
        return get("jungle_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleHangingSign() {
        return get("jungle_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleLeaves() {
        return get("jungle_leaves");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleLog() {
        return get("jungle_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> junglePlanks() {
        return get("jungle_planks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> junglePressurePlate() {
        return get("jungle_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleSapling() {
        return get("jungle_sapling");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleSign() {
        return get("jungle_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleSlab() {
        return get("jungle_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleStairs() {
        return get("jungle_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleTrapdoor() {
        return get("jungle_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> jungleWood() {
        return get("jungle_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> kelp() {
        return get("kelp");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> knowledgeBook() {
        return get("knowledge_book");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ladder() {
        return get("ladder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lantern() {
        return get("lantern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lapisBlock() {
        return get("lapis_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lapisLazuli() {
        return get("lapis_lazuli");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lapisOre() {
        return get("lapis_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> largeAmethystBud() {
        return get("large_amethyst_bud");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> largeFern() {
        return get("large_fern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lavaBucket() {
        return get("lava_bucket");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lead() {
        return get("lead");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> leather() {
        return get("leather");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> leatherBoots() {
        return get("leather_boots");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> leatherChestplate() {
        return get("leather_chestplate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> leatherHelmet() {
        return get("leather_helmet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> leatherHorseArmor() {
        return get("leather_horse_armor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> leatherLeggings() {
        return get("leather_leggings");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lectern() {
        return get("lectern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lever() {
        return get("lever");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> light() {
        return get("light");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightBlueBanner() {
        return get("light_blue_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightBlueBed() {
        return get("light_blue_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightBlueCandle() {
        return get("light_blue_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightBlueCarpet() {
        return get("light_blue_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightBlueConcrete() {
        return get("light_blue_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightBlueConcretePowder() {
        return get("light_blue_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightBlueDye() {
        return get("light_blue_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightBlueGlazedTerracotta() {
        return get("light_blue_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightBlueShulkerBox() {
        return get("light_blue_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightBlueStainedGlass() {
        return get("light_blue_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightBlueStainedGlassPane() {
        return get("light_blue_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightBlueTerracotta() {
        return get("light_blue_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightBlueWool() {
        return get("light_blue_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightGrayBanner() {
        return get("light_gray_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightGrayBed() {
        return get("light_gray_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightGrayCandle() {
        return get("light_gray_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightGrayCarpet() {
        return get("light_gray_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightGrayConcrete() {
        return get("light_gray_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightGrayConcretePowder() {
        return get("light_gray_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightGrayDye() {
        return get("light_gray_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightGrayGlazedTerracotta() {
        return get("light_gray_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightGrayShulkerBox() {
        return get("light_gray_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightGrayStainedGlass() {
        return get("light_gray_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightGrayStainedGlassPane() {
        return get("light_gray_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightGrayTerracotta() {
        return get("light_gray_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightGrayWool() {
        return get("light_gray_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightWeightedPressurePlate() {
        return get("light_weighted_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lightningRod() {
        return get("lightning_rod");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lilac() {
        return get("lilac");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lilyOfTheValley() {
        return get("lily_of_the_valley");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lilyPad() {
        return get("lily_pad");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> limeBanner() {
        return get("lime_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> limeBed() {
        return get("lime_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> limeCandle() {
        return get("lime_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> limeCarpet() {
        return get("lime_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> limeConcrete() {
        return get("lime_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> limeConcretePowder() {
        return get("lime_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> limeDye() {
        return get("lime_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> limeGlazedTerracotta() {
        return get("lime_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> limeShulkerBox() {
        return get("lime_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> limeStainedGlass() {
        return get("lime_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> limeStainedGlassPane() {
        return get("lime_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> limeTerracotta() {
        return get("lime_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> limeWool() {
        return get("lime_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lingeringPotion() {
        return get("lingering_potion");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> llamaSpawnEgg() {
        return get("llama_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> lodestone() {
        return get("lodestone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> loom() {
        return get("loom");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mace() {
        return get("mace");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magentaBanner() {
        return get("magenta_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magentaBed() {
        return get("magenta_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magentaCandle() {
        return get("magenta_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magentaCarpet() {
        return get("magenta_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magentaConcrete() {
        return get("magenta_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magentaConcretePowder() {
        return get("magenta_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magentaDye() {
        return get("magenta_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magentaGlazedTerracotta() {
        return get("magenta_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magentaShulkerBox() {
        return get("magenta_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magentaStainedGlass() {
        return get("magenta_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magentaStainedGlassPane() {
        return get("magenta_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magentaTerracotta() {
        return get("magenta_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magentaWool() {
        return get("magenta_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magmaBlock() {
        return get("magma_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magmaCream() {
        return get("magma_cream");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> magmaCubeSpawnEgg() {
        return get("magma_cube_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveBoat() {
        return get("mangrove_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveButton() {
        return get("mangrove_button");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveChestBoat() {
        return get("mangrove_chest_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveDoor() {
        return get("mangrove_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveFence() {
        return get("mangrove_fence");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveFenceGate() {
        return get("mangrove_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveHangingSign() {
        return get("mangrove_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveLeaves() {
        return get("mangrove_leaves");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveLog() {
        return get("mangrove_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangrovePlanks() {
        return get("mangrove_planks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangrovePressurePlate() {
        return get("mangrove_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangrovePropagule() {
        return get("mangrove_propagule");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveRoots() {
        return get("mangrove_roots");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveSign() {
        return get("mangrove_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveSlab() {
        return get("mangrove_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveStairs() {
        return get("mangrove_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveTrapdoor() {
        return get("mangrove_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mangroveWood() {
        return get("mangrove_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> map() {
        return get("map");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mediumAmethystBud() {
        return get("medium_amethyst_bud");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> melon() {
        return get("melon");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> melonSeeds() {
        return get("melon_seeds");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> melonSlice() {
        return get("melon_slice");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> milkBucket() {
        return get("milk_bucket");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> minecart() {
        return get("minecart");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> minerPotterySherd() {
        return get("miner_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mojangBannerPattern() {
        return get("mojang_banner_pattern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mooshroomSpawnEgg() {
        return get("mooshroom_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mossBlock() {
        return get("moss_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mossCarpet() {
        return get("moss_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mossyCobblestone() {
        return get("mossy_cobblestone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mossyCobblestoneSlab() {
        return get("mossy_cobblestone_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mossyCobblestoneStairs() {
        return get("mossy_cobblestone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mossyCobblestoneWall() {
        return get("mossy_cobblestone_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mossyStoneBrickSlab() {
        return get("mossy_stone_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mossyStoneBrickStairs() {
        return get("mossy_stone_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mossyStoneBrickWall() {
        return get("mossy_stone_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mossyStoneBricks() {
        return get("mossy_stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mournerPotterySherd() {
        return get("mourner_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mud() {
        return get("mud");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mudBrickSlab() {
        return get("mud_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mudBrickStairs() {
        return get("mud_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mudBrickWall() {
        return get("mud_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mudBricks() {
        return get("mud_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> muddyMangroveRoots() {
        return get("muddy_mangrove_roots");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> muleSpawnEgg() {
        return get("mule_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mushroomStem() {
        return get("mushroom_stem");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mushroomStew() {
        return get("mushroom_stew");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDisc11() {
        return get("music_disc_11");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDisc13() {
        return get("music_disc_13");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDisc5() {
        return get("music_disc_5");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscBlocks() {
        return get("music_disc_blocks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscCat() {
        return get("music_disc_cat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscChirp() {
        return get("music_disc_chirp");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscCreator() {
        return get("music_disc_creator");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscCreatorMusicBox() {
        return get("music_disc_creator_music_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscFar() {
        return get("music_disc_far");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscMall() {
        return get("music_disc_mall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscMellohi() {
        return get("music_disc_mellohi");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscOtherside() {
        return get("music_disc_otherside");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscPigstep() {
        return get("music_disc_pigstep");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscPrecipice() {
        return get("music_disc_precipice");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscRelic() {
        return get("music_disc_relic");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscStal() {
        return get("music_disc_stal");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscStrad() {
        return get("music_disc_strad");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscWait() {
        return get("music_disc_wait");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> musicDiscWard() {
        return get("music_disc_ward");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mutton() {
        return get("mutton");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> mycelium() {
        return get("mycelium");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> nameTag() {
        return get("name_tag");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> nautilusShell() {
        return get("nautilus_shell");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netherBrick() {
        return get("nether_brick");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netherBrickFence() {
        return get("nether_brick_fence");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netherBrickSlab() {
        return get("nether_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netherBrickStairs() {
        return get("nether_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netherBrickWall() {
        return get("nether_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netherBricks() {
        return get("nether_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netherGoldOre() {
        return get("nether_gold_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netherQuartzOre() {
        return get("nether_quartz_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netherSprouts() {
        return get("nether_sprouts");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netherStar() {
        return get("nether_star");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netherWart() {
        return get("nether_wart");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netherWartBlock() {
        return get("nether_wart_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netheriteAxe() {
        return get("netherite_axe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netheriteBlock() {
        return get("netherite_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netheriteBoots() {
        return get("netherite_boots");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netheriteChestplate() {
        return get("netherite_chestplate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netheriteHelmet() {
        return get("netherite_helmet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netheriteHoe() {
        return get("netherite_hoe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netheriteIngot() {
        return get("netherite_ingot");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netheriteLeggings() {
        return get("netherite_leggings");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netheritePickaxe() {
        return get("netherite_pickaxe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netheriteScrap() {
        return get("netherite_scrap");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netheriteShovel() {
        return get("netherite_shovel");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netheriteSword() {
        return get("netherite_sword");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netheriteUpgradeSmithingTemplate() {
        return get("netherite_upgrade_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> netherrack() {
        return get("netherrack");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> noteBlock() {
        return get("note_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakBoat() {
        return get("oak_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakButton() {
        return get("oak_button");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakChestBoat() {
        return get("oak_chest_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakDoor() {
        return get("oak_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakFence() {
        return get("oak_fence");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakFenceGate() {
        return get("oak_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakHangingSign() {
        return get("oak_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakLeaves() {
        return get("oak_leaves");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakLog() {
        return get("oak_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakPlanks() {
        return get("oak_planks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakPressurePlate() {
        return get("oak_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakSapling() {
        return get("oak_sapling");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakSign() {
        return get("oak_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakSlab() {
        return get("oak_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakStairs() {
        return get("oak_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakTrapdoor() {
        return get("oak_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oakWood() {
        return get("oak_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> observer() {
        return get("observer");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> obsidian() {
        return get("obsidian");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ocelotSpawnEgg() {
        return get("ocelot_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ochreFroglight() {
        return get("ochre_froglight");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ominousBottle() {
        return get("ominous_bottle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ominousTrialKey() {
        return get("ominous_trial_key");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeBanner() {
        return get("orange_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeBed() {
        return get("orange_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeCandle() {
        return get("orange_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeCarpet() {
        return get("orange_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeConcrete() {
        return get("orange_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeConcretePowder() {
        return get("orange_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeDye() {
        return get("orange_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeGlazedTerracotta() {
        return get("orange_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeShulkerBox() {
        return get("orange_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeStainedGlass() {
        return get("orange_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeStainedGlassPane() {
        return get("orange_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeTerracotta() {
        return get("orange_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeTulip() {
        return get("orange_tulip");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> orangeWool() {
        return get("orange_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oxeyeDaisy() {
        return get("oxeye_daisy");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oxidizedChiseledCopper() {
        return get("oxidized_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oxidizedCopper() {
        return get("oxidized_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oxidizedCopperBulb() {
        return get("oxidized_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oxidizedCopperDoor() {
        return get("oxidized_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oxidizedCopperGrate() {
        return get("oxidized_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oxidizedCopperTrapdoor() {
        return get("oxidized_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oxidizedCutCopper() {
        return get("oxidized_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oxidizedCutCopperSlab() {
        return get("oxidized_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> oxidizedCutCopperStairs() {
        return get("oxidized_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> packedIce() {
        return get("packed_ice");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> packedMud() {
        return get("packed_mud");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> painting() {
        return get("painting");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pandaSpawnEgg() {
        return get("panda_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> paper() {
        return get("paper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> parrotSpawnEgg() {
        return get("parrot_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pearlescentFroglight() {
        return get("pearlescent_froglight");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> peony() {
        return get("peony");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> petrifiedOakSlab() {
        return get("petrified_oak_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> phantomMembrane() {
        return get("phantom_membrane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> phantomSpawnEgg() {
        return get("phantom_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pigSpawnEgg() {
        return get("pig_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> piglinBannerPattern() {
        return get("piglin_banner_pattern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> piglinBruteSpawnEgg() {
        return get("piglin_brute_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> piglinHead() {
        return get("piglin_head");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> piglinSpawnEgg() {
        return get("piglin_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pillagerSpawnEgg() {
        return get("pillager_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkBanner() {
        return get("pink_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkBed() {
        return get("pink_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkCandle() {
        return get("pink_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkCarpet() {
        return get("pink_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkConcrete() {
        return get("pink_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkConcretePowder() {
        return get("pink_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkDye() {
        return get("pink_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkGlazedTerracotta() {
        return get("pink_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkPetals() {
        return get("pink_petals");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkShulkerBox() {
        return get("pink_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkStainedGlass() {
        return get("pink_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkStainedGlassPane() {
        return get("pink_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkTerracotta() {
        return get("pink_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkTulip() {
        return get("pink_tulip");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pinkWool() {
        return get("pink_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> piston() {
        return get("piston");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pitcherPlant() {
        return get("pitcher_plant");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pitcherPod() {
        return get("pitcher_pod");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> playerHead() {
        return get("player_head");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> plentyPotterySherd() {
        return get("plenty_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> podzol() {
        return get("podzol");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pointedDripstone() {
        return get("pointed_dripstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> poisonousPotato() {
        return get("poisonous_potato");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polarBearSpawnEgg() {
        return get("polar_bear_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedAndesite() {
        return get("polished_andesite");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedAndesiteSlab() {
        return get("polished_andesite_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedAndesiteStairs() {
        return get("polished_andesite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedBasalt() {
        return get("polished_basalt");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedBlackstone() {
        return get("polished_blackstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedBlackstoneBrickSlab() {
        return get("polished_blackstone_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedBlackstoneBrickStairs() {
        return get("polished_blackstone_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedBlackstoneBrickWall() {
        return get("polished_blackstone_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedBlackstoneBricks() {
        return get("polished_blackstone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedBlackstoneButton() {
        return get("polished_blackstone_button");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedBlackstonePressurePlate() {
        return get("polished_blackstone_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedBlackstoneSlab() {
        return get("polished_blackstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedBlackstoneStairs() {
        return get("polished_blackstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedBlackstoneWall() {
        return get("polished_blackstone_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedDeepslate() {
        return get("polished_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedDeepslateSlab() {
        return get("polished_deepslate_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedDeepslateStairs() {
        return get("polished_deepslate_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedDeepslateWall() {
        return get("polished_deepslate_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedDiorite() {
        return get("polished_diorite");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedDioriteSlab() {
        return get("polished_diorite_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedDioriteStairs() {
        return get("polished_diorite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedGranite() {
        return get("polished_granite");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedGraniteSlab() {
        return get("polished_granite_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedGraniteStairs() {
        return get("polished_granite_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedTuff() {
        return get("polished_tuff");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedTuffSlab() {
        return get("polished_tuff_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedTuffStairs() {
        return get("polished_tuff_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> polishedTuffWall() {
        return get("polished_tuff_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> poppedChorusFruit() {
        return get("popped_chorus_fruit");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> poppy() {
        return get("poppy");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> porkchop() {
        return get("porkchop");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> potato() {
        return get("potato");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> potion() {
        return get("potion");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> powderSnowBucket() {
        return get("powder_snow_bucket");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> poweredRail() {
        return get("powered_rail");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> prismarine() {
        return get("prismarine");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> prismarineBrickSlab() {
        return get("prismarine_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> prismarineBrickStairs() {
        return get("prismarine_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> prismarineBricks() {
        return get("prismarine_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> prismarineCrystals() {
        return get("prismarine_crystals");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> prismarineShard() {
        return get("prismarine_shard");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> prismarineSlab() {
        return get("prismarine_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> prismarineStairs() {
        return get("prismarine_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> prismarineWall() {
        return get("prismarine_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> prizePotterySherd() {
        return get("prize_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pufferfish() {
        return get("pufferfish");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pufferfishBucket() {
        return get("pufferfish_bucket");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pufferfishSpawnEgg() {
        return get("pufferfish_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pumpkin() {
        return get("pumpkin");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pumpkinPie() {
        return get("pumpkin_pie");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> pumpkinSeeds() {
        return get("pumpkin_seeds");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpleBanner() {
        return get("purple_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpleBed() {
        return get("purple_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpleCandle() {
        return get("purple_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpleCarpet() {
        return get("purple_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpleConcrete() {
        return get("purple_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpleConcretePowder() {
        return get("purple_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpleDye() {
        return get("purple_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpleGlazedTerracotta() {
        return get("purple_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpleShulkerBox() {
        return get("purple_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpleStainedGlass() {
        return get("purple_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpleStainedGlassPane() {
        return get("purple_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpleTerracotta() {
        return get("purple_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpleWool() {
        return get("purple_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpurBlock() {
        return get("purpur_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpurPillar() {
        return get("purpur_pillar");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpurSlab() {
        return get("purpur_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> purpurStairs() {
        return get("purpur_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> quartz() {
        return get("quartz");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> quartzBlock() {
        return get("quartz_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> quartzBricks() {
        return get("quartz_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> quartzPillar() {
        return get("quartz_pillar");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> quartzSlab() {
        return get("quartz_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> quartzStairs() {
        return get("quartz_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rabbit() {
        return get("rabbit");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rabbitFoot() {
        return get("rabbit_foot");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rabbitHide() {
        return get("rabbit_hide");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rabbitSpawnEgg() {
        return get("rabbit_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rabbitStew() {
        return get("rabbit_stew");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rail() {
        return get("rail");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> raiserArmorTrimSmithingTemplate() {
        return get("raiser_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ravagerSpawnEgg() {
        return get("ravager_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rawCopper() {
        return get("raw_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rawCopperBlock() {
        return get("raw_copper_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rawGold() {
        return get("raw_gold");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rawGoldBlock() {
        return get("raw_gold_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rawIron() {
        return get("raw_iron");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rawIronBlock() {
        return get("raw_iron_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> recoveryCompass() {
        return get("recovery_compass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redBanner() {
        return get("red_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redBed() {
        return get("red_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redCandle() {
        return get("red_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redCarpet() {
        return get("red_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redConcrete() {
        return get("red_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redConcretePowder() {
        return get("red_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redDye() {
        return get("red_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redGlazedTerracotta() {
        return get("red_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redMushroom() {
        return get("red_mushroom");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redMushroomBlock() {
        return get("red_mushroom_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redNetherBrickSlab() {
        return get("red_nether_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redNetherBrickStairs() {
        return get("red_nether_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redNetherBrickWall() {
        return get("red_nether_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redNetherBricks() {
        return get("red_nether_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redSand() {
        return get("red_sand");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redSandstone() {
        return get("red_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redSandstoneSlab() {
        return get("red_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redSandstoneStairs() {
        return get("red_sandstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redSandstoneWall() {
        return get("red_sandstone_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redShulkerBox() {
        return get("red_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redStainedGlass() {
        return get("red_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redStainedGlassPane() {
        return get("red_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redTerracotta() {
        return get("red_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redTulip() {
        return get("red_tulip");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redWool() {
        return get("red_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redstone() {
        return get("redstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redstoneBlock() {
        return get("redstone_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redstoneLamp() {
        return get("redstone_lamp");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redstoneOre() {
        return get("redstone_ore");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> redstoneTorch() {
        return get("redstone_torch");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> reinforcedDeepslate() {
        return get("reinforced_deepslate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> repeater() {
        return get("repeater");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> repeatingCommandBlock() {
        return get("repeating_command_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> respawnAnchor() {
        return get("respawn_anchor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> ribArmorTrimSmithingTemplate() {
        return get("rib_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rootedDirt() {
        return get("rooted_dirt");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> roseBush() {
        return get("rose_bush");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> rottenFlesh() {
        return get("rotten_flesh");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> saddle() {
        return get("saddle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> salmon() {
        return get("salmon");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> salmonBucket() {
        return get("salmon_bucket");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> salmonSpawnEgg() {
        return get("salmon_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sand() {
        return get("sand");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sandstone() {
        return get("sandstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sandstoneSlab() {
        return get("sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sandstoneStairs() {
        return get("sandstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sandstoneWall() {
        return get("sandstone_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> scaffolding() {
        return get("scaffolding");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> scrapePotterySherd() {
        return get("scrape_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sculk() {
        return get("sculk");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sculkCatalyst() {
        return get("sculk_catalyst");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sculkSensor() {
        return get("sculk_sensor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sculkShrieker() {
        return get("sculk_shrieker");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sculkVein() {
        return get("sculk_vein");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> seaLantern() {
        return get("sea_lantern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> seaPickle() {
        return get("sea_pickle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> seagrass() {
        return get("seagrass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sentryArmorTrimSmithingTemplate() {
        return get("sentry_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> shaperArmorTrimSmithingTemplate() {
        return get("shaper_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sheafPotterySherd() {
        return get("sheaf_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> shears() {
        return get("shears");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sheepSpawnEgg() {
        return get("sheep_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> shelterPotterySherd() {
        return get("shelter_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> shield() {
        return get("shield");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> shortGrass() {
        return get("short_grass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> shroomlight() {
        return get("shroomlight");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> shulkerBox() {
        return get("shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> shulkerShell() {
        return get("shulker_shell");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> shulkerSpawnEgg() {
        return get("shulker_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> silenceArmorTrimSmithingTemplate() {
        return get("silence_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> silverfishSpawnEgg() {
        return get("silverfish_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> skeletonHorseSpawnEgg() {
        return get("skeleton_horse_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> skeletonSkull() {
        return get("skeleton_skull");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> skeletonSpawnEgg() {
        return get("skeleton_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> skullBannerPattern() {
        return get("skull_banner_pattern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> skullPotterySherd() {
        return get("skull_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> slimeBall() {
        return get("slime_ball");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> slimeBlock() {
        return get("slime_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> slimeSpawnEgg() {
        return get("slime_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smallAmethystBud() {
        return get("small_amethyst_bud");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smallDripleaf() {
        return get("small_dripleaf");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smithingTable() {
        return get("smithing_table");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smoker() {
        return get("smoker");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smoothBasalt() {
        return get("smooth_basalt");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smoothQuartz() {
        return get("smooth_quartz");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smoothQuartzSlab() {
        return get("smooth_quartz_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smoothQuartzStairs() {
        return get("smooth_quartz_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smoothRedSandstone() {
        return get("smooth_red_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smoothRedSandstoneSlab() {
        return get("smooth_red_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smoothRedSandstoneStairs() {
        return get("smooth_red_sandstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smoothSandstone() {
        return get("smooth_sandstone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smoothSandstoneSlab() {
        return get("smooth_sandstone_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smoothSandstoneStairs() {
        return get("smooth_sandstone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smoothStone() {
        return get("smooth_stone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> smoothStoneSlab() {
        return get("smooth_stone_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> snifferEgg() {
        return get("sniffer_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> snifferSpawnEgg() {
        return get("sniffer_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> snortPotterySherd() {
        return get("snort_pottery_sherd");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> snoutArmorTrimSmithingTemplate() {
        return get("snout_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> snow() {
        return get("snow");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> snowBlock() {
        return get("snow_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> snowGolemSpawnEgg() {
        return get("snow_golem_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> snowball() {
        return get("snowball");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> soulCampfire() {
        return get("soul_campfire");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> soulLantern() {
        return get("soul_lantern");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> soulSand() {
        return get("soul_sand");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> soulSoil() {
        return get("soul_soil");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> soulTorch() {
        return get("soul_torch");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spawner() {
        return get("spawner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spectralArrow() {
        return get("spectral_arrow");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spiderEye() {
        return get("spider_eye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spiderSpawnEgg() {
        return get("spider_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spireArmorTrimSmithingTemplate() {
        return get("spire_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> splashPotion() {
        return get("splash_potion");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sponge() {
        return get("sponge");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sporeBlossom() {
        return get("spore_blossom");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceBoat() {
        return get("spruce_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceButton() {
        return get("spruce_button");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceChestBoat() {
        return get("spruce_chest_boat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceDoor() {
        return get("spruce_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceFence() {
        return get("spruce_fence");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceFenceGate() {
        return get("spruce_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceHangingSign() {
        return get("spruce_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceLeaves() {
        return get("spruce_leaves");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceLog() {
        return get("spruce_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sprucePlanks() {
        return get("spruce_planks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sprucePressurePlate() {
        return get("spruce_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceSapling() {
        return get("spruce_sapling");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceSign() {
        return get("spruce_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceSlab() {
        return get("spruce_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceStairs() {
        return get("spruce_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceTrapdoor() {
        return get("spruce_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spruceWood() {
        return get("spruce_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> spyglass() {
        return get("spyglass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> squidSpawnEgg() {
        return get("squid_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stick() {
        return get("stick");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stickyPiston() {
        return get("sticky_piston");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stone() {
        return get("stone");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stoneAxe() {
        return get("stone_axe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stoneBrickSlab() {
        return get("stone_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stoneBrickStairs() {
        return get("stone_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stoneBrickWall() {
        return get("stone_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stoneBricks() {
        return get("stone_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stoneButton() {
        return get("stone_button");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stoneHoe() {
        return get("stone_hoe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stonePickaxe() {
        return get("stone_pickaxe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stonePressurePlate() {
        return get("stone_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stoneShovel() {
        return get("stone_shovel");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stoneSlab() {
        return get("stone_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stoneStairs() {
        return get("stone_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stoneSword() {
        return get("stone_sword");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> stonecutter() {
        return get("stonecutter");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> straySpawnEgg() {
        return get("stray_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> striderSpawnEgg() {
        return get("strider_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> string() {
        return get("string");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedAcaciaLog() {
        return get("stripped_acacia_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedAcaciaWood() {
        return get("stripped_acacia_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedBambooBlock() {
        return get("stripped_bamboo_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedBirchLog() {
        return get("stripped_birch_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedBirchWood() {
        return get("stripped_birch_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedCherryLog() {
        return get("stripped_cherry_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedCherryWood() {
        return get("stripped_cherry_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedCrimsonHyphae() {
        return get("stripped_crimson_hyphae");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedCrimsonStem() {
        return get("stripped_crimson_stem");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedDarkOakLog() {
        return get("stripped_dark_oak_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedDarkOakWood() {
        return get("stripped_dark_oak_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedJungleLog() {
        return get("stripped_jungle_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedJungleWood() {
        return get("stripped_jungle_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedMangroveLog() {
        return get("stripped_mangrove_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedMangroveWood() {
        return get("stripped_mangrove_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedOakLog() {
        return get("stripped_oak_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedOakWood() {
        return get("stripped_oak_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedSpruceLog() {
        return get("stripped_spruce_log");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedSpruceWood() {
        return get("stripped_spruce_wood");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedWarpedHyphae() {
        return get("stripped_warped_hyphae");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> strippedWarpedStem() {
        return get("stripped_warped_stem");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> structureBlock() {
        return get("structure_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> structureVoid() {
        return get("structure_void");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sugar() {
        return get("sugar");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sugarCane() {
        return get("sugar_cane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sunflower() {
        return get("sunflower");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> suspiciousGravel() {
        return get("suspicious_gravel");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> suspiciousSand() {
        return get("suspicious_sand");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> suspiciousStew() {
        return get("suspicious_stew");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> sweetBerries() {
        return get("sweet_berries");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tadpoleBucket() {
        return get("tadpole_bucket");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tadpoleSpawnEgg() {
        return get("tadpole_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tallGrass() {
        return get("tall_grass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> target() {
        return get("target");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> terracotta() {
        return get("terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tideArmorTrimSmithingTemplate() {
        return get("tide_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tintedGlass() {
        return get("tinted_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tippedArrow() {
        return get("tipped_arrow");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tnt() {
        return get("tnt");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tntMinecart() {
        return get("tnt_minecart");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> torch() {
        return get("torch");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> torchflower() {
        return get("torchflower");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> torchflowerSeeds() {
        return get("torchflower_seeds");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> totemOfUndying() {
        return get("totem_of_undying");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> traderLlamaSpawnEgg() {
        return get("trader_llama_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> trappedChest() {
        return get("trapped_chest");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> trialKey() {
        return get("trial_key");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> trialSpawner() {
        return get("trial_spawner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> trident() {
        return get("trident");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tripwireHook() {
        return get("tripwire_hook");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tropicalFish() {
        return get("tropical_fish");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tropicalFishBucket() {
        return get("tropical_fish_bucket");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tropicalFishSpawnEgg() {
        return get("tropical_fish_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tubeCoral() {
        return get("tube_coral");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tubeCoralBlock() {
        return get("tube_coral_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tubeCoralFan() {
        return get("tube_coral_fan");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tuff() {
        return get("tuff");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tuffBrickSlab() {
        return get("tuff_brick_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tuffBrickStairs() {
        return get("tuff_brick_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tuffBrickWall() {
        return get("tuff_brick_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tuffBricks() {
        return get("tuff_bricks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tuffSlab() {
        return get("tuff_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tuffStairs() {
        return get("tuff_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> tuffWall() {
        return get("tuff_wall");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> turtleEgg() {
        return get("turtle_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> turtleHelmet() {
        return get("turtle_helmet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> turtleScute() {
        return get("turtle_scute");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> turtleSpawnEgg() {
        return get("turtle_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> twistingVines() {
        return get("twisting_vines");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> vault() {
        return get("vault");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> verdantFroglight() {
        return get("verdant_froglight");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> vexArmorTrimSmithingTemplate() {
        return get("vex_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> vexSpawnEgg() {
        return get("vex_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> villagerSpawnEgg() {
        return get("villager_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> vindicatorSpawnEgg() {
        return get("vindicator_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> vine() {
        return get("vine");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> wanderingTraderSpawnEgg() {
        return get("wandering_trader_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> wardArmorTrimSmithingTemplate() {
        return get("ward_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> wardenSpawnEgg() {
        return get("warden_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedButton() {
        return get("warped_button");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedDoor() {
        return get("warped_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedFence() {
        return get("warped_fence");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedFenceGate() {
        return get("warped_fence_gate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedFungus() {
        return get("warped_fungus");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedFungusOnAStick() {
        return get("warped_fungus_on_a_stick");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedHangingSign() {
        return get("warped_hanging_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedHyphae() {
        return get("warped_hyphae");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedNylium() {
        return get("warped_nylium");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedPlanks() {
        return get("warped_planks");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedPressurePlate() {
        return get("warped_pressure_plate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedRoots() {
        return get("warped_roots");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedSign() {
        return get("warped_sign");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedSlab() {
        return get("warped_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedStairs() {
        return get("warped_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedStem() {
        return get("warped_stem");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedTrapdoor() {
        return get("warped_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> warpedWartBlock() {
        return get("warped_wart_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waterBucket() {
        return get("water_bucket");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedChiseledCopper() {
        return get("waxed_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedCopperBlock() {
        return get("waxed_copper_block");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedCopperBulb() {
        return get("waxed_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedCopperDoor() {
        return get("waxed_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedCopperGrate() {
        return get("waxed_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedCopperTrapdoor() {
        return get("waxed_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedCutCopper() {
        return get("waxed_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedCutCopperSlab() {
        return get("waxed_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedCutCopperStairs() {
        return get("waxed_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedExposedChiseledCopper() {
        return get("waxed_exposed_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedExposedCopper() {
        return get("waxed_exposed_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedExposedCopperBulb() {
        return get("waxed_exposed_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedExposedCopperDoor() {
        return get("waxed_exposed_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedExposedCopperGrate() {
        return get("waxed_exposed_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedExposedCopperTrapdoor() {
        return get("waxed_exposed_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedExposedCutCopper() {
        return get("waxed_exposed_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedExposedCutCopperSlab() {
        return get("waxed_exposed_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedExposedCutCopperStairs() {
        return get("waxed_exposed_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedOxidizedChiseledCopper() {
        return get("waxed_oxidized_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopper() {
        return get("waxed_oxidized_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperBulb() {
        return get("waxed_oxidized_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperDoor() {
        return get("waxed_oxidized_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperGrate() {
        return get("waxed_oxidized_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedOxidizedCopperTrapdoor() {
        return get("waxed_oxidized_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopper() {
        return get("waxed_oxidized_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopperSlab() {
        return get("waxed_oxidized_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedOxidizedCutCopperStairs() {
        return get("waxed_oxidized_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedWeatheredChiseledCopper() {
        return get("waxed_weathered_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopper() {
        return get("waxed_weathered_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperBulb() {
        return get("waxed_weathered_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperDoor() {
        return get("waxed_weathered_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperGrate() {
        return get("waxed_weathered_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedWeatheredCopperTrapdoor() {
        return get("waxed_weathered_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopper() {
        return get("waxed_weathered_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopperSlab() {
        return get("waxed_weathered_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> waxedWeatheredCutCopperStairs() {
        return get("waxed_weathered_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> wayfinderArmorTrimSmithingTemplate() {
        return get("wayfinder_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> weatheredChiseledCopper() {
        return get("weathered_chiseled_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> weatheredCopper() {
        return get("weathered_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> weatheredCopperBulb() {
        return get("weathered_copper_bulb");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> weatheredCopperDoor() {
        return get("weathered_copper_door");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> weatheredCopperGrate() {
        return get("weathered_copper_grate");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> weatheredCopperTrapdoor() {
        return get("weathered_copper_trapdoor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> weatheredCutCopper() {
        return get("weathered_cut_copper");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> weatheredCutCopperSlab() {
        return get("weathered_cut_copper_slab");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> weatheredCutCopperStairs() {
        return get("weathered_cut_copper_stairs");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> weepingVines() {
        return get("weeping_vines");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> wetSponge() {
        return get("wet_sponge");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> wheat() {
        return get("wheat");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> wheatSeeds() {
        return get("wheat_seeds");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteBanner() {
        return get("white_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteBed() {
        return get("white_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteCandle() {
        return get("white_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteCarpet() {
        return get("white_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteConcrete() {
        return get("white_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteConcretePowder() {
        return get("white_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteDye() {
        return get("white_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteGlazedTerracotta() {
        return get("white_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteShulkerBox() {
        return get("white_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteStainedGlass() {
        return get("white_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteStainedGlassPane() {
        return get("white_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteTerracotta() {
        return get("white_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteTulip() {
        return get("white_tulip");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> whiteWool() {
        return get("white_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> wildArmorTrimSmithingTemplate() {
        return get("wild_armor_trim_smithing_template");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> windCharge() {
        return get("wind_charge");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> witchSpawnEgg() {
        return get("witch_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> witherRose() {
        return get("wither_rose");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> witherSkeletonSkull() {
        return get("wither_skeleton_skull");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> witherSkeletonSpawnEgg() {
        return get("wither_skeleton_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> witherSpawnEgg() {
        return get("wither_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> wolfArmor() {
        return get("wolf_armor");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> wolfSpawnEgg() {
        return get("wolf_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> woodenAxe() {
        return get("wooden_axe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> woodenHoe() {
        return get("wooden_hoe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> woodenPickaxe() {
        return get("wooden_pickaxe");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> woodenShovel() {
        return get("wooden_shovel");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> woodenSword() {
        return get("wooden_sword");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> writableBook() {
        return get("writable_book");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> writtenBook() {
        return get("written_book");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> yellowBanner() {
        return get("yellow_banner");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> yellowBed() {
        return get("yellow_bed");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> yellowCandle() {
        return get("yellow_candle");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> yellowCarpet() {
        return get("yellow_carpet");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> yellowConcrete() {
        return get("yellow_concrete");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> yellowConcretePowder() {
        return get("yellow_concrete_powder");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> yellowDye() {
        return get("yellow_dye");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> yellowGlazedTerracotta() {
        return get("yellow_glazed_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> yellowShulkerBox() {
        return get("yellow_shulker_box");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> yellowStainedGlass() {
        return get("yellow_stained_glass");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> yellowStainedGlassPane() {
        return get("yellow_stained_glass_pane");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> yellowTerracotta() {
        return get("yellow_terracotta");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> yellowWool() {
        return get("yellow_wool");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> zoglinSpawnEgg() {
        return get("zoglin_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> zombieHead() {
        return get("zombie_head");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> zombieHorseSpawnEgg() {
        return get("zombie_horse_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> zombieSpawnEgg() {
        return get("zombie_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> zombieVillagerSpawnEgg() {
        return get("zombie_villager_spawn_egg");
    }

    @Override
    public @NotNull Feature.Identity<ItemBase> zombifiedPiglinSpawnEgg() {
        return get("zombified_piglin_spawn_egg");
    }

    private @NotNull Feature.Identity<ItemBase> get(@NotNull String id) {
        return this.nexo.getFeature(Feature.Type.ITEM, Location.of("minecraft", id));
    }

}
